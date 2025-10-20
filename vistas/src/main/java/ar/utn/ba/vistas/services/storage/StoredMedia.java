package ar.utn.ba.vistas.services.storage;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class StoredMedia {
    private String tipo;
    private String url;
    private String nombre;
}

