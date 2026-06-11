package pillpocket.service;

import pillpocket.domain.UserProfile;
import pillpocket.repository.UserProfileFileRepository;

public class UserProfileStorageService {

    private UserProfileFileRepository repository;

    public UserProfileStorageService(
            UserProfileFileRepository repository
    ) {
        this.repository = repository;
    }

    public void saveUserProfile(UserProfile userProfile) {
        repository.save(userProfile);
    }

    public UserProfile loadUserProfile() {
        return repository.load();
    }
}