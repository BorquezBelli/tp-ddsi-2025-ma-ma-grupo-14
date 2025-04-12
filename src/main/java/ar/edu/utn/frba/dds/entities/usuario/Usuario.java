package ar.edu.utn.frba.dds.entities.usuario;

import ar.edu.utn.frba.dds.entities.coleccion.ICaracteristica;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import ar.edu.utn.frba.dds.entities.coleccion.Coleccion;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

public class Usuario{ // Clase que representa el contexto (el usuario)

    @Setter @Getter private String nombre;
    @Setter @Getter private String apellido;
    @Setter @Getter private LocalDateTime fechaDeNacimiento;
    @Setter @Getter private Rol rol;

    public Usuario() {
        this.rol = new Visualizador(this); // Estado inicial
    }

    public void subirHecho(Hecho hecho) {
        rol.subirHecho(hecho);
    }

    public void solicitarEliminacion(Hecho hecho, String justificacion) {
        rol.solicitarEliminacion(hecho,justificacion);
    }

    public void navergarHecho(Hecho hecho) {
        System.out.printf("Titulo: %s - Descripcion: %s - Categoría: %s - Ubicacion: ( %f ; %f ) - Fecha: %s %n",hecho.getTitulo(),hecho.getDescripcion(),hecho.getCategoria().getNombre(),hecho.getUbicacion().getLatitud(),hecho.getUbicacion().getLongitud(),hecho.getFechaAcontecimiento().toString());
    }

    public void navegarColeccion(Coleccion coleccion) {
        coleccion.obtenerHechos().forEach(this::navergarHecho);//navegar un hecho NO MODIFICA un hecho, por eso accedemos directamente
    }

    public void navegarColeccionAplicandoFiltro(Coleccion coleccion, ICaracteristica... caracteristicas){
        coleccion.devolverColeccionFiltrada(caracteristicas).forEach(this::navergarHecho);
    }

}

