package pillpocket.repository;

import pillpocket.domain.UserProfile;
import pillpocket.exception.StorageException;

import java.io.*;

public class UserProfileFileRepository {

    private static final String FILE_NAME = "user_profile.txt";

    public void save(UserProfile userProfile) {
        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(FILE_NAME))) {

            writer.write(userProfile.toFileString());

        } catch (IOException e) {
            throw new StorageException("사용자 정보 저장 중 오류가 발생했습니다.");
        }
    }

    public UserProfile load() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return null;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(file))) {

            String line = reader.readLine();

            return UserProfile.fromFileString(line);

        } catch (Exception e) {
            throw new StorageException("사용자 정보 불러오기 중 오류가 발생했습니다.");
        }
    }
}