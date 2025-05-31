package dds.ar.utn.proxy.models.fuentes;

import dds.ar.utn.proxy.models.entities.Hecho;

public interface IFuenteConBusquedaPorID extends IFuenteBase{
    Hecho buscarHechoPorID(long id);
}
