package Biblioteca.demo.Service;

import Biblioteca.demo.Domain.Categoria;
import Biblioteca.demo.Repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    public List<Categoria> getCategorias(boolean activos) {
        return categoriaRepository.findAll(); // Puedes filtrar por estado si lo agregas
    }

    public Optional<Categoria> getCategoria(Integer idCategoria) {
        return categoriaRepository.findById(idCategoria);
    }

    public void save(Categoria categoria) {
        categoriaRepository.save(categoria);
    }

    public void delete(Integer idCategoria) {
        if (!categoriaRepository.existsById(idCategoria)) {
            throw new IllegalArgumentException("Categoria no existe");
        }
        categoriaRepository.deleteById(idCategoria);
    }
}
