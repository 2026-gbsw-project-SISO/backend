package com.siso.sisoserver;

public class DangerZoneDto {

        public long id;
        public String type;
        public double lat;
        public double lng;
        public int riskLevel;
        public String message;

        public DangerZoneDto(long id, String type, double lat, double lng, int riskLevel, String message) {
            this.id = id;
            this.type = type;
            this.lat = lat;
            this.lng = lng;
            this.riskLevel = riskLevel;
            this.message = message;
        }
}


