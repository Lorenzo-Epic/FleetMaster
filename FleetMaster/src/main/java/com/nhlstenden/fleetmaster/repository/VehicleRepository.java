package com.nhlstenden.fleetmaster.repository;

import com.nhlstenden.fleetmaster.table.Vehicle;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VehicleRepository extends CrudRepository<Vehicle, Integer>
{
}
