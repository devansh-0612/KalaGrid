package com.kalagrid.city.service;

import com.kalagrid.city.dto.CityRequest;
import com.kalagrid.city.dto.CityResponse;
import com.kalagrid.city.entity.City;
import com.kalagrid.city.repository.CityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CityService {
    private final CityRepository cityRepository;

    //Add city
    @Transactional
    public CityResponse addCity(CityRequest request)
    {
        if (cityRepository.existsByNameIgnoreCase(request.getName()))
        {
            throw new RuntimeException("City already exists by name: "+request.getName());
        }

        City city=City.builder()
                .name(request.getName())
                .state(request.getState())
                .country(request.getCountry())
                .build();

        City savedCity= cityRepository.save(city);

        return mapToResponse(savedCity);


    }


    //Get all cities
    @Transactional(readOnly = true)
    public List<CityResponse> getAllCities()
    {
        return cityRepository.findAll().stream().map(this::mapToResponse).toList();
    }


    //Get city by ID
    @Transactional(readOnly = true)
    public CityResponse getCityById(Long id)
    {
        City city =  cityRepository.findById(id).orElseThrow(()->new RuntimeException("City not found with ID: " + id));

        return mapToResponse(city);
    }




    //Get city by name
    @Transactional(readOnly = true)
    public CityResponse getCityByName(String name)
    {
        City city=cityRepository.findByNameIgnoreCase(name).orElseThrow(()->new RuntimeException("City not found with name: "+name));

        return mapToResponse(city);
    }

    //Update City
    @Transactional
    public CityResponse updateCity(Long id, CityRequest request) {

        City city = cityRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "City not found with ID: " + id
                        ));

        // Check whether another city already has the new name
        if (!city.getName().equalsIgnoreCase(request.getName())
                && cityRepository.existsByNameIgnoreCase(request.getName())) {

            throw new RuntimeException(
                    "City already exists: " + request.getName()
            );
        }

        city.setName(request.getName());
        city.setState(request.getState());
        city.setCountry(request.getCountry());

        City updatedCity = cityRepository.save(city);

        return mapToResponse(updatedCity);
    }

    // Delete City
    @Transactional
    public void deleteCity(Long id) {

        City city = cityRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "City not found with ID: " + id
                        ));

        cityRepository.delete(city);
    }


    private CityResponse mapToResponse(City city) {
        return new CityResponse(
                city.getId(),
                city.getName(),
                city.getState(),
                city.getCountry()
        );
    }

}
