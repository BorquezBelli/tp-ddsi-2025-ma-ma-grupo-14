package dds.ar.utn.agregador.models.repositories.impl;

import dds.ar.utn.agregador.models.dto.inputs.condicionesTipoInputs.CondicionCategoriaInputDTO;
import dds.ar.utn.agregador.models.entities.hechos.datos.contenido.Categoria;
import dds.ar.utn.agregador.models.repositories.ICategoriaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.text.Normalizer;
//SIEMPRE NORMALIZA EL REPOSITORY
//con normalizeString(input)

@Repository
public class CategoriaRepository implements ICategoriaRepository {

    private final Map<String,Categoria> categorias;

    public CategoriaRepository() {
        this.categorias = new HashMap<>();
    }

    @Override
    public Categoria findByNombre(String nombre) {
        return categorias.get(this.normalizeString(nombre));
    }

    @Override
    public void save(String nombre) {
        categorias.computeIfAbsent(this.normalizeString(nombre),Categoria::of);
    }

    @Override
    public void delete(String nombre) {
        categorias.remove(this.normalizeString(nombre));
    }

    @Override
    public Collection<Categoria> findAll() {
        return categorias.values();
    }

    @Override
    public Categoria findByNameAndSaveIfNotExist(String nombre){
        Categoria categoria = this.findByNombre(nombre);
        if(categoria == null){ //si no encuentra una categoria con ese nombre, ¿ que hacemos?
            //al definir un criterio con una de esas categorias
            //creamos implicitamente la categoria, no hay un C.U crear categoria, estas siempre se dan implicitamente
            //  o en la creacion de hechos o en la creacion de condiciones con una categoria nueva
            this.save(nombre);
            return this.findByNombre(nombre);
        }
        return categoria;
    }
    private String normalizeString(String input) {
        if (input == null) return "";
        // Normaliza separando caracteres base de diacríticos (NFD)
        String normalized = Normalizer.normalize(input, Normalizer.Form.NFD);
        // Elimina diacríticos (como acentos) y convierte a minúsculas
        return normalized.replaceAll("[\\p{M}]", "").toLowerCase();
    }
}
