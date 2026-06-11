package pillpocket.storage;

public interface FileStorage<T> {

    void save(T data);

    T load();
}