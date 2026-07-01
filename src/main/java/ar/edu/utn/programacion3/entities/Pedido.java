package ar.edu.utn.programacion3.entities;

import ar.edu.utn.programacion3.enums.Estado;
import ar.edu.utn.programacion3.enums.FormaPago;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.util.Set;

@Entity
@Table(name = "pedidos")

@Getter
@Setter
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class Pedido extends Base implements Calculable {

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @OneToMany(
            mappedBy = "pedido",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private Set<DetallePedido> detalles;

    private Double total;

    @Enumerated(EnumType.STRING)
    private Estado estado;

    @Enumerated(EnumType.STRING)
    private FormaPago formaPago;

    private LocalDate fecha;

    @Override
    public void calcularTotal() {

        total = detalles.stream()
                .mapToDouble(detalle -> {
                    double subtotal =
                            detalle.getProducto().getPrecio()
                                    * detalle.getCantidad();

                    detalle.setSubtotal(subtotal);

                    return subtotal;
                })
                .sum();
    }
}