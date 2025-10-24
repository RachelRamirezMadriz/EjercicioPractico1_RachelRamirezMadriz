package Biblioteca.demo.Service;

/**
 *
 * @author Rach Ramírez
 */

import Biblioteca.demo.Domain.Libros;
import Biblioteca.demo.Repository.LibroRepository;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
public class LibroService {
    @Autowired
    private LibroRepository libroRepository;

    @Transactional(readOnly=true)
    public List<Libros> getProductos(boolean activo) {
        if (activo) {
            return libroRepository.findByActivoTrue();
        }
        return libroRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Libros> getProducto(Integer id) {
        return libroRepository.findById(id);
    }

    @Transactional
    public void save(Libros libro) {
        libroRepository.save(libro);
    }

    @Transactional
    public void delete(Integer id) {
        if (!libroRepository.existsById(id)) {
            throw new IllegalArgumentException("The book with " + id + " does not exist.");
        }
        try {
            libroRepository.deleteById(id);
        } catch (DataIntegrityViolationException e) {
            throw new IllegalStateException("The book cannot be deleted. It has associated data.", e);
        }
    }
}
