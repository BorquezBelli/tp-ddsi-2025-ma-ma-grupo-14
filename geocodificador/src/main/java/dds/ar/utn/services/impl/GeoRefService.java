package dds.ar.utn.services.impl;

import dds.ar.utn.models.dto.output.CiudadDTO;
import dds.ar.utn.models.dto.output.MunicipioDTO;
import dds.ar.utn.models.dto.output.ProvinciaDTO;
import dds.ar.utn.models.dto.response.*;
import dds.ar.utn.models.entities.Ciudad;
import dds.ar.utn.models.entities.Municipio;
import dds.ar.utn.models.entities.Provincia;
import dds.ar.utn.models.repositories.ICiudadRepository;
import dds.ar.utn.models.repositories.IMunicipioRepository;
import dds.ar.utn.models.repositories.IProvinciaRepository;
import dds.ar.utn.services.IGeoRefService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Comparator;
import java.util.List;


@Service
public class GeoRefService implements IGeoRefService {

    private IProvinciaRepository provinciaRepository;

    private IMunicipioRepository municipioRepository;

    private ICiudadRepository ciudadRepository;

    private final WebClient client;

    public GeoRefService(@Value("${geoRefURL}") String geoRefUrl,
                         IProvinciaRepository provinciaRepository,
                         IMunicipioRepository municipioRepository,
                         ICiudadRepository ciudadRepository) {

        this.provinciaRepository = provinciaRepository;
        this.municipioRepository = municipioRepository;
        this.ciudadRepository = ciudadRepository;

        this.client = WebClient.create(geoRefUrl);

        GeoRefProvinciasResponse provinciasResponse =
                client.get()
                        .uri(uriBuilder -> uriBuilder
                                .path("/provincias")// opcional pero recomendado
                                .queryParam("max","24")
                                .build())
                        .retrieve()
                        .bodyToMono(GeoRefProvinciasResponse.class)
                        .block();

        assert provinciasResponse != null;

        if(provinciasResponse.getProvincias() != null && !provinciasResponse.getProvincias().isEmpty()) {
            provinciasResponse.getProvincias().forEach(provinciaGeoRef -> {

                Provincia provincia = new Provincia();
                provincia.setId(provinciaGeoRef.getId());
                provincia.setNombre(provinciaGeoRef.getNombre());
                provincia.setLat(provinciaGeoRef.getCentroide().getLat());
                provincia.setLon(provinciaGeoRef.getCentroide().getLon());
                provinciaRepository.save(provincia);

                GeoRefDepartamentosResponse departamentosResponse =
                        client.get()
                                .uri(uriBuilder -> uriBuilder
                                        .path("/departamentos")// opcional pero recomendado
                                        .queryParam("provincia",provincia.getId())
                                        .queryParam("max","529") //hay en total 529 municipios/departamentos en el pais, por lo que de esta forma nos aseguramos que nos traiga todos los de esa provincia sí o sí, sin saber cuantos son
                                        .build())
                                .retrieve()
                                .bodyToMono(GeoRefDepartamentosResponse.class)
                                .block();


                assert departamentosResponse != null;

                if(departamentosResponse.getDepartamentos() != null && !departamentosResponse.getDepartamentos().isEmpty()) {
                    departamentosResponse.getDepartamentos().forEach(departamentoGeoRef -> {

                        Municipio municipio = new Municipio();
                        municipio.setId(departamentoGeoRef.getId());
                        municipio.setNombre(departamentoGeoRef.getNombre());
                        municipio.setLat(departamentoGeoRef.getCentroide().getLat());
                        municipio.setLon(departamentoGeoRef.getCentroide().getLon());

                        municipio.setProvincia(provincia);

                        municipioRepository.save(municipio); // --> supongo que no hace falta tampoco hacer save de la provincia

                        GeoRefLocalidadesResponse localidadesResponse =
                                client.get()
                                        .uri(uriBuilder -> uriBuilder
                                                .path("/localidades")// opcional pero recomendado
                                                .queryParam("departamento",municipio.getId())
                                                .queryParam("max","4037") //hay en total 4037 ciudades/localidades en el pais, por lo que de esta forma nos aseguramos que nos traiga todos los de ese municipio/departamento sí o sí, sin saber cuantos son
                                                .build())
                                        .retrieve()
                                        .bodyToMono(GeoRefLocalidadesResponse.class)
                                        .block();

                        assert localidadesResponse != null;

                        if(localidadesResponse.getLocalidades() != null && !localidadesResponse.getLocalidades().isEmpty()){
                            localidadesResponse.getLocalidades().forEach(ciudadGeoRef -> {
                                Ciudad ciudad = new Ciudad();
                                ciudad.setId(ciudadGeoRef.getId());
                                ciudad.setNombre(ciudadGeoRef.getNombre());
                                ciudad.setLat(ciudadGeoRef.getCentroide().getLat());
                                ciudad.setLon(ciudadGeoRef.getCentroide().getLon());

                                ciudad.setMunicipio(municipio);

                                ciudadRepository.save(ciudad);
                            });
                        }


                    });
                }



            });
        }



    }


    @Override
    public List<ProvinciaDTO> findAllProvincias(){
        return this.provinciaRepository.findAll()
                .stream()
                .map(this::provinciaDTO)
                .sorted( Comparator.comparing(
                        ProvinciaDTO::getNombre,   // ordena por el nombre
                        String.CASE_INSENSITIVE_ORDER   // comparación insensible a mayúsculas
                ))
                .toList();
    }

    @Override
    public List<MunicipioDTO> findAllMunicipios(String geoRefIdProvincia) {

        if(geoRefIdProvincia != null ){
            return this.municipioRepository.findByProvinciaId(geoRefIdProvincia)
                    .stream()
                    .map(this::municipioDTO)
                    .sorted( Comparator.comparing(
                            MunicipioDTO::getNombre,   // ordena por el nombre
                            String.CASE_INSENSITIVE_ORDER   // comparación insensible a mayúsculas
                    ))
                    .toList();
        }


        return this.municipioRepository.findAll()
                .stream()
                .map(this::municipioDTO)
                .sorted( Comparator.comparing(
                        MunicipioDTO::getNombre,   // ordena por el nombre
                        String.CASE_INSENSITIVE_ORDER   // comparación insensible a mayúsculas
                ))
                .toList();
    }

    @Override
    public List<CiudadDTO> findAllCiudades( String geoRefIdMunicipio) {
        if(geoRefIdMunicipio != null ){
            return this.ciudadRepository.findByMunicipioId(geoRefIdMunicipio)
                    .stream()
                    .map(this::ciudadDTO)
                    .sorted( Comparator.comparing(
                            CiudadDTO::getNombre,   // ordena por el nombre
                            String.CASE_INSENSITIVE_ORDER   // comparación insensible a mayúsculas
                    ))
                    .toList();
        }

        return this.ciudadRepository.findAll()
                .stream()
                .map(this::ciudadDTO)
                .sorted( Comparator.comparing(
                        CiudadDTO::getNombre,   // ordena por el nombre
                        String.CASE_INSENSITIVE_ORDER   // comparación insensible a mayúsculas
                ))
                .toList();
    }



    private ProvinciaDTO provinciaDTO(Provincia provincia){
        ProvinciaDTO dto = new ProvinciaDTO();
        dto.setNombre(provincia.getNombre());
        dto.setGeorefId(provincia.getId());
        return dto;
    }

    private MunicipioDTO municipioDTO(Municipio municipio){
        MunicipioDTO dto = new MunicipioDTO();
        dto.setNombre(municipio.getNombre());
        dto.setGeorefId(municipio.getId());
        dto.setGeorefIdProvincia(municipio.getProvincia().getId());
        return dto;
    }

    private CiudadDTO  ciudadDTO(Ciudad ciudad){
        CiudadDTO dto = new CiudadDTO();
        dto.setNombre(ciudad.getNombre());
        dto.setGeorefId(ciudad.getId());
        dto.setGeorefMunicipio(ciudad.getMunicipio().getId());
        dto.setLat(ciudad.getLat());
        dto.setLon(ciudad.getLon());
        return dto;
    }
}
