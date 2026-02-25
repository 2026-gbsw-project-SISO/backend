package com.siso.sisoserver;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class DangerZoneController {

    @GetMapping("/api/v1/danger-zones")
    public DangerZonesResponse getDangerZones() {
        List<DangerZoneDto> items = List.of(
                new DangerZoneDto(1, "crosswalk", 37.123, 127.456, 4, "횡단보도 주의"),
                new DangerZoneDto(2, "schoolzone", 37.124, 127.457, 5, "스쿨존 감속")
        );

        return new DangerZonesResponse(items.size(), items);
    }

    public static class DangerZonesResponse {
        public int count;
        public List<DangerZoneDto> items;

        public DangerZonesResponse(int count, List<DangerZoneDto> items) {
            this.count = count;
            this.items = items;
        }
    }
}
