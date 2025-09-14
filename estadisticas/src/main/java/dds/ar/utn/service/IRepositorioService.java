package dds.ar.utn.service;

public interface IRepositorioService {
    public void actualizarRepositorios();
    public void actualizarRepositorioHechos();
    public void actualizarRepositorioColecciones();
    public void actualizarRepositorioSolicitudes();
    public void eliminarHecho(String idHecho);
    public void eliminarColeccion(String idColeccion);
}
