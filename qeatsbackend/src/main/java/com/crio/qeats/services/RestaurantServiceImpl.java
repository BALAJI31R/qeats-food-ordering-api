
/*
 *
 *  * Copyright (c) Crio.Do 2019. All rights reserved
 *
 */

package com.crio.qeats.services;

import com.crio.qeats.dto.Restaurant;
import com.crio.qeats.exchanges.GetRestaurantsRequest;
import com.crio.qeats.exchanges.GetRestaurantsResponse;
import com.crio.qeats.repositoryservices.RestaurantRepositoryService;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.stream.Collectors;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RestaurantServiceImpl implements RestaurantService {

  private final Double peakHoursServingRadiusInKms = 3.0;
  private final Double normalHoursServingRadiusInKms = 5.0;
  @Autowired
  private RestaurantRepositoryService restaurantRepositoryService;


  // TODO: CRIO_TASK_MODULE_RESTAURANTSAPI - Implement findAllRestaurantsCloseby.
  // Check RestaurantService.java file for the interface contract.
  @Override
public GetRestaurantsResponse findAllRestaurantsCloseBy(
    GetRestaurantsRequest request, LocalTime currentTime) {

  double servingRadiusInKms = isPeakHour(currentTime)
      ? peakHoursServingRadiusInKms
      : normalHoursServingRadiusInKms;

  List<Restaurant> restaurants =
      restaurantRepositoryService.findAllRestaurantsCloseBy(
          request.getLatitude(),
          request.getLongitude(),
          currentTime,
          servingRadiusInKms);

  return new GetRestaurantsResponse(restaurants);
}
  
private boolean isPeakHour(LocalTime time) {
  return (time.isAfter(LocalTime.of(7, 59))
      && time.isBefore(LocalTime.of(10, 1)))
      || (time.isAfter(LocalTime.of(12, 59))
      && time.isBefore(LocalTime.of(14, 1)))
      || (time.isAfter(LocalTime.of(18, 59))
      && time.isBefore(LocalTime.of(21, 1)));
}


}

