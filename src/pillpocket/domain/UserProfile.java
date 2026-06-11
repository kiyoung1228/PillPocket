package pillpocket.domain;

import pillpocket.exception.InvalidInputException;

public class UserProfile {

    private Gender gender;
    private int age;

    public UserProfile(Gender gender, int age) {
        if (gender == null) {
            throw new InvalidInputException("성별 정보가 없습니다.");
        }

        if (age < 15) {
            throw new InvalidInputException("나이는 15세 이상이어야 합니다.");
        }

        this.gender = gender;
        this.age = age;
    }

    public Gender getGender() {
        return gender;
    }

    public int getAge() {
        return age;
    }

    public AgeGroup getAgeGroup() {
        if (age >= 15 && age <= 18) {
            return AgeGroup.AGE_15_18;
        }

        if (age >= 19 && age <= 29) {
            return AgeGroup.AGE_19_29;
        }

        if (age >= 30 && age <= 49) {
            return AgeGroup.AGE_30_49;
        }

        if (age >= 50 && age <= 64) {
            return AgeGroup.AGE_50_64;
        }

        if (age >= 65 && age <= 74) {
            return AgeGroup.AGE_65_74;
        }

        return AgeGroup.AGE_75_PLUS;
    }

    public String toFileString() {
        return gender.name() + "," + age;
    }

    public static UserProfile fromFileString(String line) {
        if (line == null || line.trim().isEmpty()) {
            throw new InvalidInputException("사용자 정보 파일이 비어 있습니다.");
        }

        String[] data = line.split(",");

        if (data.length != 2) {
            throw new InvalidInputException("사용자 정보 파일 형식이 올바르지 않습니다.");
        }

        Gender gender = Gender.valueOf(data[0].trim());
        int age = Integer.parseInt(data[1].trim());

        return new UserProfile(gender, age);
    }
}