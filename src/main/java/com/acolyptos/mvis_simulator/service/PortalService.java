package com.acolyptos.mvis_simulator.service;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

import org.springframework.stereotype.Service;

import com.acolyptos.mvis_simulator.domain.vehicleRecord.TestLimits;
import com.acolyptos.mvis_simulator.domain.vehicleRecord.VehicleInformation;
import com.acolyptos.mvis_simulator.domain.vehicleRecord.VehicleRecord;

@Service
public class PortalService {
  private static final String ALPHANUMERIC = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";
  private static final int LENGTH = 17;
  private static final Random RANDOM = new Random();

  public VehicleRecord generateVehicleRecord() {
    ThreadLocalRandom localRandom = ThreadLocalRandom.current();

    String inspectionId = UUID.randomUUID().toString().replace("-", "").toUpperCase();
    String purpose = "REPEATED";
    String historicVehicle = "NA";
    Integer equivalentInertia = 1234;

    String[] fuelTypes = { "Gas", "Diesel", "Hybrid" };
    String fuelType = fuelTypes[RANDOM.nextInt(fuelTypes.length)];

    String tractionType = "NA";
    Integer numberOfAxes = null;
    String modelYear = "2010";
    Integer engineCapacity = fuelType.equals("Hybrid") ? null : 2494;

    String[] categories = { "Utility Vehicle", "Motorcycle / Moped /Motorcyle without Sidecar" };
    String category = categories[RANDOM.nextInt(categories.length)];

    String categoryType = category.contains("Motorcycle") ? "Motorcycle" : category;
    StringBuilder chassis = new StringBuilder(LENGTH);
    StringBuilder engine = new StringBuilder(LENGTH);

    for (int i = 0; i < LENGTH; i++) {
      chassis.append(ALPHANUMERIC.charAt(localRandom.nextInt(ALPHANUMERIC.length())));
      engine.append(ALPHANUMERIC.charAt(localRandom.nextInt(ALPHANUMERIC.length())));
    }

    String mvFileNo = "180134000166431";
    String circulationDate = "2019-01-01T00:00:00";
    String color = "WHITE PEARL 2T";
    String licensePlate = "ABC123";
    String manufacturer = category.equals("Utility Vehicle") ? "TOYOTA" : "YAMAHA";
    String brand = category.equals("Utility Vehicle") ? "HIACE GL GRANDI" : "MIO SPORTY 40CA";
    Integer mileage = 54234;
    String vin = null;
    String turbo = "NA";
    String presenceOfCatalyticConverter = "NA";
    Integer maximumTotalWeight = category.equals("Utility Vehicle") ? 3200 : 95;
    String dateFirstRegistration = "2009-11-06T00:00:00";

    String lightIntensity = category.equals("Utility Vehicle") ? ">=10000" : ">=2000";
    String brakeServiceEff = ">=50";
    String brakeParkingEff = ">=20";
    String brakeServiceDiff = "<=10";
    String sideslipDeviation = "<=7";
    String suspensionDeviation = ">=21";
    String speedDeviation = "<=20";
    String soundLevel = "<=99";
    String emissionHc = fuelType.equals("Diesel") ? null : "<=1000";
    String emissionCo = fuelType.equals("Diesel") ? null : "<=2.5";
    String opacityK = fuelType.equals("Diesel") ? "<=2" : null;

    VehicleInformation vehicleInformation = new VehicleInformation(
        historicVehicle,
        equivalentInertia,
        fuelType,
        tractionType,
        numberOfAxes,
        modelYear,
        engineCapacity,
        category,
        categoryType,
        chassis.toString(),
        engine.toString(),
        mvFileNo,
        circulationDate,
        color,
        licensePlate,
        manufacturer,
        brand,
        mileage,
        vin,
        turbo,
        presenceOfCatalyticConverter,
        maximumTotalWeight,
        dateFirstRegistration);

    TestLimits testLimits = new TestLimits(
        lightIntensity,
        brakeServiceEff,
        brakeParkingEff,
        brakeServiceDiff,
        sideslipDeviation,
        suspensionDeviation,
        speedDeviation,
        soundLevel,
        emissionHc,
        emissionCo,
        opacityK);

    VehicleRecord vehicleRecord = new VehicleRecord(
        inspectionId,
        purpose,
        vehicleInformation,
        testLimits);

    return vehicleRecord;
  }

  public void checkResult() {

    // TODO: Update the method
  }
}
