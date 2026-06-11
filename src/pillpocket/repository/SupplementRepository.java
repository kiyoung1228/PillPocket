package pillpocket.repository;

import pillpocket.domain.Supplement;
import pillpocket.exception.DuplicateSupplementException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SupplementRepository implements Repository<Supplement> {

    private List<Supplement> supplements = new ArrayList<>();

    @Override
    public void save(Supplement supplement) {

        Optional<Supplement> found =
                findByName(supplement.getName());

        if (found.isPresent()) {
            throw new DuplicateSupplementException(
                    "이미 등록된 영양제입니다: " + supplement.getName()
            );
        }

        supplements.add(supplement);
    }

    @Override
    public List<Supplement> findAll() {
        return supplements;
    }

    public Optional<Supplement> findByName(String name) {

        for (int i = 0; i < supplements.size(); i++) {

            Supplement supplement =
                    supplements.get(i);

            if (supplement.getName().equals(name)) {
                return Optional.of(supplement);
            }
        }

        return Optional.empty();
    }

    public boolean deleteByName(String name) {

        for (int i = 0; i < supplements.size(); i++) {

            Supplement supplement =
                    supplements.get(i);

            if (supplement.getName().equals(name)) {
                supplements.remove(i);
                return true;
            }
        }

        return false;
    }
}