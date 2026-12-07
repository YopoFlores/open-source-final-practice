package com.apuwinery.platform.u202412124.winery.interfaces.rest;

import com.apuwinery.platform.u202412124.winery.application.queries.GetAllWineBatchesQuery;
import com.apuwinery.platform.u202412124.winery.application.queryservices.WineBatchQueryService;
import com.apuwinery.platform.u202412124.winery.interfaces.rest.resources.WineBatchResource;
import com.apuwinery.platform.u202412124.winery.interfaces.rest.transform.WineBatchResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

/**
 * The {@link WineBatchesController} class defines the RESTful API endpoints for the wine batches.
 *
 * @author Juan Diego Flores Rios
 */
@RestController
@RequestMapping(value = "/api/v1/wine-batches", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Wine Batches", description = "Wine batch fermentation monitoring endpoints")
public class WineBatchesController {
    private final WineBatchQueryService wineBatchQueryService;

    /**
     * Instantiates a new {@link WineBatchesController} instance.
     *
     * @param wineBatchQueryService The {@link WineBatchQueryService} instance
     */
    public WineBatchesController(WineBatchQueryService wineBatchQueryService) {
        this.wineBatchQueryService = wineBatchQueryService;
    }

    /**
     * Get all wine batches
     *
     * @return The list of {@link WineBatchResource} resources for all the wine batches
     */
    @GetMapping
    @Operation(
        summary = "Get all wine batches",
        description = "Retrieves the complete collection of wine batches registered in the monitoring system, including the calculated ripening status."
    )
    @ApiResponses(value = {
            @ApiResponse(
                responseCode = "200",
                description = "Wine batches retrieved successfully",
                content = @Content(array = @ArraySchema(schema = @Schema(implementation = WineBatchResource.class)))
            ),
            @ApiResponse(responseCode = "500", description = "Unexpected error")
    })
    public ResponseEntity<List<WineBatchResource>> getAllWineBatches() {
        var getAllWineBatchesQuery = new GetAllWineBatchesQuery();
        var wineBatches = wineBatchQueryService.handle(getAllWineBatchesQuery);
        var wineBatchResources = wineBatches.stream()
                .map(WineBatchResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(wineBatchResources);
    }
}
