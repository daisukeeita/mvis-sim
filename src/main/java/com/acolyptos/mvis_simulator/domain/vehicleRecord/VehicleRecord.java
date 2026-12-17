package com.acolyptos.mvis_simulator.domain.vehicleRecord;

import com.fasterxml.jackson.annotation.JsonProperty;

public record VehicleRecord(
    @JsonProperty("Inspection_ID") String inspectionId,
    @JsonProperty("Purpose") String purpose,
    VehicleInformation vehicleInformation,
    TestLimits testLimits

) {
}
