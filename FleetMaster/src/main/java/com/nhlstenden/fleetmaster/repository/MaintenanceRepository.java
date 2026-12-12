package com.nhlstenden.fleetmaster.repository;

import com.nhlstenden.fleetmaster.table.Maintenance;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MaintenanceRepository extends CrudRepository<Maintenance, Integer>
{
}
