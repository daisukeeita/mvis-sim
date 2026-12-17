package com.acolyptos.mvis_simulator.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.acolyptos.mvis_simulator.domain.vehicleRecord.VehicleRecord;
import com.acolyptos.mvis_simulator.service.PortalService;

@RestController
@RequestMapping("api/v1")
public class PortalController {

  @Autowired
  PortalService portalService;

  @PostMapping("/")
  public VehicleRecord generateVehicleRecord() {

    return portalService.generateVehicleRecord();
  }
}
