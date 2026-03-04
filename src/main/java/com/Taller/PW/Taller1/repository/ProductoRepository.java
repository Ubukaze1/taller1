package com.Taller.PW.Taller1.repository;

import com.Taller.PW.Taller1.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {}