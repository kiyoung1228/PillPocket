package pillpocket.service;

import pillpocket.domain.Supplement;
import pillpocket.repository.SupplementRepository;
import pillpocket.storage.SupplementFileStorage;

import java.util.List;

public class AppDataManager {

    private SupplementFileStorage storage;
    private SupplementRepository supplementRepository;

    public AppDataManager(
            SupplementFileStorage storage,
            SupplementRepository supplementRepository
    ) {
        this.storage = storage;
        this.supplementRepository = supplementRepository;
    }

    public void loadSupplements() {

        List<Supplement> loadedSupplements =
                storage.load();

        for (int i = 0; i < loadedSupplements.size(); i++) {

            Supplement supplement =
                    loadedSupplements.get(i);

            supplementRepository.save(supplement);
        }
    }

    public void saveSupplements() {

        List<Supplement> currentSupplements =
                supplementRepository.findAll();

        storage.save(currentSupplements);
    }
}