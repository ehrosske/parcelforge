package dev.parcelforge.common.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class MetaController {

    @GetMapping("/meta")
    public MetaResponse meta() {
        return new MetaResponse(
                "ParcelForge",
                "0.1.0",
                "early-development"
        );
    }

    public record MetaResponse(
            String name,
            String version,
            String status
    ) {
    }
}
