package Biblioteca.demo.Repository;

/**
 *
 * @author Rach Ramírez
 */
import Biblioteca.demo.Domain.Libros;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;


public interface LibroRepository extends JpaRepository<Libros,Integer>{
    public List<Libros> findByActivoTrue();

}