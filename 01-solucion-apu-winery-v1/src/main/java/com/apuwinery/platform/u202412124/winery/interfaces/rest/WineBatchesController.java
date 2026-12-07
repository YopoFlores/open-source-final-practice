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
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller for wine batches. Exposes only the read operation.
 *
 * @author Juan Diego Flores Rios
 */
@RestController
@RequestMapping(value = "/api/v1/wine-batches", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Wine Batches", description = "Wine batch fermentation monitoring endpoints")
public class WineBatchesController {

    private final WineBatchQueryService wineBatchQueryService;

    /**
     * Creates the controller.
     *
     * @param wineBatchQueryService the wine batch query service
     */
    public WineBatchesController(WineBatchQueryService wineBatchQueryService) {
        this.wineBatchQueryService = wineBatchQueryService;
    }

    /**
     * Retrieves all wine batches registered in the monitoring system.
     *
     * @return HTTP 200 with the list of wine batches
     */
    @GetMapping
    @Operation(summary = "Get all wine batches",
            description = "Retrieves the complete collection of wine batches, including the calculated ripening status.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Wine batches retrieved",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = WineBatchResource.class)))),
            @ApiResponse(responseCode = "500", description = "Unexpected error")
    })
    public ResponseEntity<List<WineBatchResource>> getAllWineBatches() {
        var wineBatches = wineBatchQueryService.handle(new GetAllWineBatchesQuery());
        var resources = wineBatches.stream()
                .map(WineBatchResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(resources);
    }
}
