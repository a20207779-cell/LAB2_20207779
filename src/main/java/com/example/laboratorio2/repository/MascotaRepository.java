package com.example.laboratorio2.repository;
import com.example.laboratorio2.entity.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MascotaRepository extends JpaRepository<Mascota, String> {
    List<Mascota> findBySedeIdsede(Integer idmascota);

}
