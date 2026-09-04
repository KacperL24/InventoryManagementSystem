package org.kacper.inventorymanagementsystem.Repositories;

import org.kacper.inventorymanagementsystem.Entities.Log;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LogRepository extends JpaRepository<Log, Long> {}