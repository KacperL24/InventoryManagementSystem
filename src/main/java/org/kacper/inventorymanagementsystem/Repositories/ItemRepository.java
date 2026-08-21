package org.kacper.inventorymanagementsystem.Repositories;

import org.kacper.inventorymanagementsystem.Entities.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<Item, Long> {}