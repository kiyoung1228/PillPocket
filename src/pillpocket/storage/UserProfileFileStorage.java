package pillpocket.storage;

import pillpocket.domain.Gender;
import pillpocket.domain.UserProfile;
import pillpocket.exception.StorageException;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class UserProfileFileStorage {

    private static final String FILE_PATH = "user_profile.csv";

    public void save(UserProfile userProfile) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(FILE_PATH))) {

            writer.write("gender,age");
            writer.newLine();

            writer.write(
                    userProfile.getGender().name()
                            + ","
                            + userProfile.getAge()
            );

            writer.newLine();

        } catch (IOException e) {
            throw new StorageException(
                    "사용자 정보 저장 중 오류가 발생했습니다."
            );
        }
    }

    public UserProfile load() {

        File file =
                new File(FILE_PATH);

        if (!file.exists()) {
            return new UserProfile(
                    Gender.FEMALE,
                    23
            );
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(FILE_PATH))) {

            reader.readLine();

            String line =
                    reader.readLine();

            if (line == null || line.trim().isEmpty()) {
                return new UserProfile(
                        Gender.FEMALE,
                        23
                );
            }

            String[] data =
                    line.split(",");

            Gender gender =
                    Gender.valueOf(data[0].trim());

            int age =
                    Integer.parseInt(data[1].trim());

            return new UserProfile(
                    gender,
                    age
            );

        } catch (Exception e) {
            throw new StorageException(
                    "사용자 정보 불러오기 중 오류가 발생했습니다."
            );
        }
    }
}