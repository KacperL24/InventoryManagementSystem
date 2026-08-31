package org.kacper.inventorymanagementsystem.Repositories;

import org.kacper.inventorymanagementsystem.Entities.Pallet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PalletRepository extends JpaRepository<Pallet, String> { }