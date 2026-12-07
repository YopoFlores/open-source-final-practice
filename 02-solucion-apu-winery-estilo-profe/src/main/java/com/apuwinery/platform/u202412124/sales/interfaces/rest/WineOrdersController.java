package com.apuwinery.platform.u202412124.sales.interfaces.rest;

import com.apuwinery.platform.u202412124.sales.application.commandservices.WineOrderCommandService;
import com.apuwinery.platform.u202412124.sales.application.queries.GetWineOrderByIdQuery;
import com.apuwinery.platform.u202412124.sales.application.queryservices.WineOrderQueryService;
import com.apuwinery.platform.u202412124.sales.domain.model.aggregates.WineOrder;
import com.apuwinery.platform.u202412124.sales.interfaces.rest.resources.CreateWineOrderResource;
import com.apuwinery.platform.u202412124.sales.interfaces.rest.resources.WineOrderResource;
import com.apuwinery.platform.u202412124.sales.interfaces.rest.transform.CreateWineOrderCommandFromResourceAssembler;
import com.apuwinery.platform.u202412124.sales.interfaces.rest.transform.WineOrderResourceFromEntityAssembler;
import com.apuwinery.platform.u202412124.shared.application.result.ApplicationError;
import com.apuwinery.platform.u202412124.shared.application.result.Result;
import com.apuwinery.platform.u202412124.shared.interfaces.rest.transform.ResponseEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

/**
 * The {@link WineOrdersController} class defines the RESTful API endpoints for the wine orders queue.
 *
 * @author Juan Diego Flores Rios
 */
@RestController
@RequestMapping(value = "/api/v1/wine-orders", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Wine Orders", description = "Wine orders queue endpoints")
public class WineOrdersController {
    private final WineOrderCommandService wineOrderCommandService;
    private final WineOrderQueryService wineOrderQueryService;

    /**
     * Instantiates a new {@link WineOrdersController} instance.
     *
     * @param wineOrderCommandService The {@link WineOrderCommandService} instance
     * @param wineOrderQueryService   The {@link WineOrderQueryService} instance
     */
    public WineOrdersController(WineOrderCommandService wineOrderCommandService, WineOrderQueryService wineOrderQueryService) {
        this.wineOrderCommandService = wineOrderCommandService;
        this.wineOrderQueryService = wineOrderQueryService;
    }

    /**
     * Place a new wine order
     *
     * @param resource The {@link CreateWineOrderResource} instance
     * @return The {@link WineOrderResource} resource for the created wine order, or an error response
     */
    @PostMapping
    @Operation(
        summary = "Place a new wine order",
        description = "Places a wine order for a READY wine batch. The identifier is auto-generated and the OrderPlacedEvent is published."
    )
    @ApiResponses(value = {
            @ApiResponse(
                responseCode = "201",
                description = "Wine order created successfully",
                content = @Content(schema = @Schema(implementation = WineOrderResource.class))
            ),
            @ApiResponse(responseCode = "400", description = "Invalid input data",
                content = @Content(schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(responseCode = "404", description = "Wine batch not found",
                content = @Content(schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(responseCode = "422", description = "Wine batch is still FERMENTING",
                content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    })
    public ResponseEntity<?> createWineOrder(@RequestBody CreateWineOrderResource resource) {
        var createWineOrderCommand = CreateWineOrderCommandFromResourceAssembler.toCommandFromResource(resource);
        var result = wineOrderCommandService.handle(createWineOrderCommand)
                .flatMap(wineOrderId -> wineOrderQueryService.handle(new GetWineOrderByIdQuery(wineOrderId))
                        .<Result<WineOrder, ApplicationError>>map(Result::success)
                        .orElseGet(() -> Result.failure(
                                ApplicationError.notFound("WineOrder", wineOrderId.toString())
                        )));

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                WineOrderResourceFromEntityAssembler::toResourceFromEntity,
                HttpStatus.CREATED
        );
    }
}
