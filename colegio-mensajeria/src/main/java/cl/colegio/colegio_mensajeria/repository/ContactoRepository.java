package cl.colegio.colegio_mensajeria.repository;

import cl.colegio.colegio_mensajeria.model.Contacto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactoRepository extends JpaRepository<Contacto, Long> {
}