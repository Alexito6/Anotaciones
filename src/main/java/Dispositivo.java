import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.Period;

public class Dispositivo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "referencia",nullable = false, length = 10)
    private String referencia;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo")
    private Tipo tipo;

    @Column(name = "fecha_adquisicion",nullable = false)
    private LocalDate fechaAdquisicion;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado")
    private Estado estado;

    @Column(name = "manual_tecnico")
    @Lob
    private String manual;

    @Transient
    public int antiguedad(LocalDate fechaHoy){

        if (fechaAdquisicion == null) {
            return 0;
        }

        Period period = Period.between(fechaAdquisicion, fechaHoy);

        int anyos = period.getYears();
        int meses = period.getMonths();
        int dias = period.getDays();

        if (anyos > 0) {
            return anyos;
        } else if (meses > 0) {
            return meses;
        } else {
            return dias;
        }
    }


}
