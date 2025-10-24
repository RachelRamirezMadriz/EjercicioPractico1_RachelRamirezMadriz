package Biblioteca.demo.Repository;

/**
 *
 * @author Rach Ramírez
 */
import Biblioteca.demo.Domain.Categoria;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
 
public interface CategoriaRepository extends JpaRepository<Categoria,Integer>{
 
}
