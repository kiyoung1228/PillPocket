package pillpocket.repository;

import pillpocket.domain.AgeGroup;
import pillpocket.domain.Gender;
import pillpocket.domain.NutrientStandard;
import pillpocket.exception.CsvLoadException;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class NutrientStandardRepository {

    private final List<NutrientStandard> standards = new ArrayList<>();

    public NutrientStandardRepository() {
        loadFromCsv();
    }

    private void loadFromCsv() {
        try {
            InputStream inputStream = getClass()
                    .getClassLoader()
                    .getResourceAsStream("nutrient_standards.csv");

            if (inputStream == null) {
                throw new CsvLoadException("nutrient_standards.csv 파일을 찾을 수 없습니다.");
            }

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(inputStream)
            );

            String line;

            br.readLine(); // 헤더 제거

            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split(",");

                String nutrientName = data[0].trim();
                Gender gender = Gender.valueOf(data[1].trim());
                AgeGroup ageGroup = AgeGroup.valueOf(data[2].trim());
                double recommendedAmount = Double.parseDouble(data[3].trim());
                double upperLimit = Double.parseDouble(data[4].trim());
                String unit = data[5].trim();

                standards.add(new NutrientStandard(
                        nutrientName,
                        gender,
                        ageGroup,
                        recommendedAmount,
                        upperLimit,
                        unit
                ));
            }

            br.close();

        } catch (CsvLoadException e) {
            throw e;

        } catch (Exception e) {
            throw new CsvLoadException("영양소 기준 CSV 로딩 중 오류가 발생했습니다.");
        }
    }

    public Optional<NutrientStandard> findBy(
            String nutrientName,
            Gender gender,
            AgeGroup ageGroup
    ) {
        for (NutrientStandard standard : standards) {
            if (standard.getNutrientName().equals(nutrientName)
                    && standard.getGender() == gender
                    && standard.getAgeGroup() == ageGroup) {
                return Optional.of(standard);
            }
        }

        return Optional.empty();
    }

    public Optional<NutrientStandard> findByNutrientName(String nutrientName) {
        for (NutrientStandard standard : standards) {
            if (standard.getNutrientName().equals(nutrientName)) {
                return Optional.of(standard);
            }
        }

        return Optional.empty();
    }

    public String findUnitByNutrientName(String nutrientName) {
        Optional<NutrientStandard> optional = findByNutrientName(nutrientName);

        if (optional.isEmpty()) {
            return "";
        }

        return optional.get().getUnit();
    }

    public List<String> findAllNutrientNames() {
        List<String> names = new ArrayList<>();

        for (NutrientStandard standard : standards) {
            if (!names.contains(standard.getNutrientName())) {
                names.add(standard.getNutrientName());
            }
        }

        return names;
    }

    public List<NutrientStandard> findAll() {
        return standards;
    }
}