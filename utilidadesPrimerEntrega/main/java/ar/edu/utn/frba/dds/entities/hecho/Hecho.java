package ar.edu.utn.frba.dds.entities.hecho;

import ar.edu.utn.frba.dds.entities.coleccion.CriterioDePertenencia;
import ar.edu.utn.frba.dds.entities.coleccion.ICondicion;
import ar.edu.utn.frba.dds.entities.hecho.solicitudDeEliminacion.SolicitudDeEliminacion;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.*;


@Getter @Setter
public class Hecho {


}

/*
Nota sobre la solucion de fuentes estaticas con csv: A diferencia de la solución con OpenCSV, no necesitamos un campo transitorio categoriaStr porque SistemaDeArchivos crea directamente el objeto Categoria. Modificaremos SistemaDeArchivos para usar CategoriaFactory.
*/
