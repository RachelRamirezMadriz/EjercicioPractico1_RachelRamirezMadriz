package Biblioteca.demo.Domain;

/**
 *
 * @author Rach Ramírez
 */

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Data;

@Data
@Entity
@Table(name = "libro")

public class Libros implements Serializable{

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer idLibro;
    
    @Column(nullable = false, length = 50)
    @NotBlank(message = "Description must not be empty")
    @Size(max = 100, message = "The description cannot exceed 100 characters.")
    private String descripcion;
    
    @Column(columnDefinition = "TEXT")
    private String detalle;
    
    @Column(precision = 12, scale = 2)
    @NotNull(message = "Price must not be empty")
    @DecimalMin(value = "0.01", inclusive = true, message = "The price must be greater than 0.")
    private BigDecimal precio;
    
    @NotNull(message = "The availability field cannot be empty.")
    @Min(value = 0, message = "Availability must be a number greater than or equal to 0.")
    private Integer disponible;
    
    @Column(name = "ruta_imagen", length = 1024)
    private String rutaImagen;
    private boolean activo;
    
    @ManyToOne
    @JoinColumn(name = "id_categoria")
    private Categoria categoria;
}
