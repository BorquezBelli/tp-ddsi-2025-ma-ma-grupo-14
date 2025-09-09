package dds.ar.utn.proxy.services.impl;

import dds.ar.utn.proxy.models.entities.Categoria;
import dds.ar.utn.proxy.models.repositories.ICategoriaRepository;
import dds.ar.utn.proxy.services.ICategoriaService;
import dds.ar.utn.proxy.utils.INormalizador;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class CategoriaService implements ICategoriaService {
    @Autowired
    private ICategoriaRepository categoriaRepository;
    @Autowired
    private INormalizador normalizador;

    @Override
    public Categoria normalizarCategoria(String categoria) {
        String categoriaNormalizada = normalizador.normalizar(categoria);

        return categoriaRepository.findById(categoriaNormalizada)
                .orElseGet(() -> {
                    Categoria nuevaCategoria = Categoria.of(categoriaNormalizada, categoria);
                    return categoriaRepository.save(nuevaCategoria);
                });
    }

}
