package com.crio.qeats.repositoryservices;

import com.crio.qeats.dto.Restaurant;
import com.crio.qeats.models.RestaurantEntity;
import com.crio.qeats.repositories.RestaurantRepository;
import com.crio.qeats.utils.GeoUtils;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;
import javax.inject.Provider;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RestaurantRepositoryServiceImpl implements RestaurantRepositoryService {

  @Autowired
  private RestaurantRepository restaurantRepository;

  @Autowired
  private Provider<ModelMapper> modelMapperProvider;

  @Override
  public List<Restaurant> findAllRestaurantsCloseBy(Double latitude,
      Double longitude, LocalTime currentTime, Double servingRadiusInKms) {

    List<RestaurantEntity> restaurantEntities = restaurantRepository.findAll();

    return restaurantEntities.stream()
        .filter(restaurantEntity -> isRestaurantCloseByAndOpen(
            restaurantEntity,
            currentTime,
            latitude,
            longitude,
            servingRadiusInKms))
        .map(restaurantEntity -> modelMapperProvider.get()
            .map(restaurantEntity, Restaurant.class))
        .collect(Collectors.toList());
  }

  private boolean isOpenNow(LocalTime time, RestaurantEntity restaurantEntity) {
    LocalTime openingTime = LocalTime.parse(restaurantEntity.getOpensAt());
    LocalTime closingTime = LocalTime.parse(restaurantEntity.getClosesAt());

    return time.isAfter(openingTime)
        && time.isBefore(closingTime);
  }

  private boolean isRestaurantCloseByAndOpen(RestaurantEntity restaurantEntity,
      LocalTime currentTime, Double latitude, Double longitude, Double servingRadiusInKms) {

    if (isOpenNow(currentTime, restaurantEntity)) {
      return GeoUtils.findDistanceInKm(
          latitude,
          longitude,
          restaurantEntity.getLatitude(),
          restaurantEntity.getLongitude()) < servingRadiusInKms;
    }

    return false;
  }
}