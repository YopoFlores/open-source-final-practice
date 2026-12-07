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
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for the wine orders queue. Exposes only the write operation (POST).
 *
 * @author Juan Diego Flores Rios
 */
@RestController
@RequestMapping(value = "/api/v1/wine-orders", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Wine Orders", description = "Wine orders queue endpoints")
public class WineOrdersController {

    private final WineOrderCommandService wineOrderCommandService;
    private final WineOrderQueryService wineOrderQueryService;

    /**
     * Creates the controller.
     *
     * @param wineOrderCommandService the wine order command service
     * @param wineOrderQueryService   the wine order query service
     */
    public WineOrdersController(WineOrderCommandService wineOrderCommandService,
                                WineOrderQueryService wineOrderQueryService) {
        this.wineOrderCommandService = wineOrderCommandService;
        this.wineOrderQueryService = wineOrderQueryService;
    }

    /**
     * Places a new wine order.
     *
     * @param resource the request resource
     * @return HTTP 201 with the created wine order, or a localized problem detail
     */
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Place a wine order",
            description = "Registers a wine order for a wine batch that is READY. The id is auto-generated. "
                    + "Emits the OrderPlacedEvent processed by the winery context.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Wine order created",
                    content = @Content(schema = @Schema(implementation = WineOrderResource.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request data",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(responseCode = "404", description = "Wine batch not found",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(responseCode = "422", description = "Wine batch is still FERMENTING",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(responseCode = "500", description = "Unexpected error",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    })
    public ResponseEntity<?> createWineOrder(@RequestBody CreateWineOrderResource resource) {
        var command = CreateWineOrderCommandFromResourceAssembler.toCommandFromResource(resource);
        var result = wineOrderCommandService.handle(command)
                .flatMap(wineOrderId -> wineOrderQueryService.handle(new GetWineOrderByIdQuery(wineOrderId))
                        .<Result<WineOrder, ApplicationError>>map(Result::success)
                        .orElseGet(() -> Result.failure(ApplicationError.notFound("WineOrder", wineOrderId.toString()))));
        return ResponseEntityAssembler.toResponseEntityFromResult(
                result, WineOrderResourceFromEntityAssembler::toResourceFromEntity, HttpStatus.CREATED);
    }
}
