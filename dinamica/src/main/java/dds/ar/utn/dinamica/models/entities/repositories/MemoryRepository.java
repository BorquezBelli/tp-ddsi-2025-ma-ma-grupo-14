package dds.ar.utn.dinamica.models.entities.repositories;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public abstract class MemoryRepository<T, ID> {

    protected final Map<ID, T> storage = new HashMap<>();
    protected final AtomicLong idGenerator = new AtomicLong(1);
    protected abstract ID getId(T entity);
    protected abstract void setId(T entity, ID id);
    protected abstract ID convertToId(long id); // Nuevo método abstracto

    public T findById(ID id) {
        return storage.get(id);
    }

    public void save(T entity) {
        ID id = getId(entity);

        if (id == null) {
            id = convertToId(idGenerator.getAndIncrement()); // Usando el método de conversión
            setId(entity, id);
        }

        storage.put(id, entity);
    }

    public void delete(T entity) {
        storage.remove(getId(entity));
    }

    public List<T> findAll() {
        return new ArrayList<>(storage.values());
    }
}