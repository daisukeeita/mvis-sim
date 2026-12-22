package com.acolyptos.mvis_simulator.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.acolyptos.mvis_simulator.domain.vehicleRecord.VehicleRecord;
import com.acolyptos.mvis_simulator.service.PortalService;

@RestController
@RequestMapping("api/v1/simulation")
public class PortalController {

  @Autowired PortalService portalService;

  @PostMapping("/lookup/success")
  public VehicleRecord generateVehicleRecord() {

    return portalService.generateVehicleRecord();
  }

  @PostMapping("/lookup/not-found")
  public ResponseEntity<String> sendNotFound() {

    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
        .header("error_code", "-20104")
        .header("error_message", "ORA-20104: No motor vehicle was found in LTMS and legacy data.")
        .header("content-type", "text/html")
        .body("400 - Ouch! Bad Request - Sorry but your request seems to be incorrect.");
  }

  @PostMapping("/lookup/no-limits")
  public ResponseEntity<String> sendNoLimits() {

    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
        .header("error_code", "-20005")
        .header("error_message", "ORA-20005: No Limits set for specified vehicle classification")
        .header("content-type", "text/html")
        .body("400 - Ouch! Bad Request - Sorry but your request seems to be incorrect.");
  }

  @PostMapping("/lookup/server-maintenance")
  public ResponseEntity<String> sendServerMaintenance() {

    return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
        .header("Server", "Maintenance: LTMS is currently under maintenance.")
        .header("content-type", "text/html")
        .body("500 - LTMS is currently under maintenance.");
  }
}
