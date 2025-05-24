package dds.ar.utn.estatica.services.impl;

import dds.ar.utn.estatica.models.dtos.output.CategoriaOutputDTO;
import dds.ar.utn.estatica.models.entities.Categoria;
import dds.ar.utn.estatica.models.repositories.ICategoriasRepository;
import dds.ar.utn.estatica.services.ICategoriasService;
import dds.ar.utn.estatica.services.ISeederService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CategoriasService implements ICategoriasService {
    @Autowired
    private ICategoriasRepository categoriasRepository;

    @Autowired
    private ISeederService seederService;

    @Override
    public List<CategoriaOutputDTO> buscarTodas() {
        List<Categoria> categorias = categoriasRepository.findAll();
        return categorias
                .stream()
                .map(this::categoriaOutputDTO)
                .toList();
    }

    private CategoriaOutputDTO categoriaOutputDTO(Categoria categoria) {
        CategoriaOutputDTO categoriaDTO = new CategoriaOutputDTO();
        categoriaDTO.setCategoria(categoria.getNombre());
        categoriaDTO.setId(categoria.getCategoriaId());
        return categoriaDTO;
    }
}
