package pillpocket.storage;

import pillpocket.domain.IntakeTime;
import pillpocket.domain.Nutrient;
import pillpocket.domain.Supplement;
import pillpocket.exception.StorageException;

import java.io.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class SupplementFileStorage implements FileStorage<List<Supplement>> {

    private static final String FILE_PATH = "supplements.csv";

    @Override
    public void save(List<Supplement> supplements) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(FILE_PATH))) {

            writer.write(
                    "name,intakeTimes,pillsPerTime,totalPills,remainingPills,nutrientName,amount,unit"
            );
            writer.newLine();

            for (int i = 0; i < supplements.size(); i++) {

                Supplement supplement =
                        supplements.get(i);

                List<Nutrient> nutrients =
                        supplement.getNutrients();

                for (int j = 0; j < nutrients.size(); j++) {

                    Nutrient nutrient =
                            nutrients.get(j);

                    String line =
                            cleanText(supplement.getName())
                                    + ","
                                    + changeTimesToText(supplement.getIntakeTimes())
                                    + ","
                                    + supplement.getPillsPerTime()
                                    + ","
                                    + supplement.getTotalPills()
                                    + ","
                                    + supplement.getRemainingPills()
                                    + ","
                                    + cleanText(nutrient.getName())
                                    + ","
                                    + nutrient.getAmount()
                                    + ","
                                    + cleanText(nutrient.getUnit());

                    writer.write(line);
                    writer.newLine();
                }
            }

        } catch (IOException e) {
            throw new StorageException(
                    "영양제 데이터 저장 중 오류가 발생했습니다."
            );
        }
    }

    @Override
    public List<Supplement> load() {

        File file =
                new File(FILE_PATH);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        Map<String, Supplement> supplementMap =
                new LinkedHashMap<>();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(FILE_PATH))) {

            reader.readLine();

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data =
                        line.split(",");

                if (data.length < 8) {
                    continue;
                }

                String name =
                        data[0].trim();

                List<IntakeTime> intakeTimes =
                        changeTextToTimes(data[1].trim());

                int pillsPerTime =
                        Integer.parseInt(data[2].trim());

                int totalPills =
                        Integer.parseInt(data[3].trim());

                int remainingPills =
                        Integer.parseInt(data[4].trim());

                String nutrientName =
                        data[5].trim();

                double amount =
                        Double.parseDouble(data[6].trim());

                String unit =
                        data[7].trim();

                Supplement supplement =
                        supplementMap.get(name);

                // 같은 영양제 이름이면 성분만 추가
                if (supplement == null) {

                    supplement =
                            new Supplement(
                                    name,
                                    pillsPerTime,
                                    totalPills,
                                    intakeTimes
                            );

                    supplement.updateRemainingPills(
                            remainingPills
                    );

                    supplementMap.put(
                            name,
                            supplement
                    );
                }

                // 같은 성분이 이미 있으면 중복으로 추가하지 않음
                if (!hasNutrient(supplement, nutrientName)) {
                    Nutrient nutrient =
                            new Nutrient(
                                    nutrientName,
                                    amount,
                                    unit
                            );

                    supplement.addNutrient(nutrient);
                }
            }

        } catch (Exception e) {
            throw new StorageException(
                    "영양제 데이터 불러오기 중 오류가 발생했습니다."
            );
        }

        return new ArrayList<>(
                supplementMap.values()
        );
    }

    // 복용 시간을 CSV에 저장할 문자열로 변환
    private String changeTimesToText(List<IntakeTime> intakeTimes) {

        String result =
                "";

        for (int i = 0; i < intakeTimes.size(); i++) {

            IntakeTime time =
                    intakeTimes.get(i);

            result += time.name();

            if (i != intakeTimes.size() - 1) {
                result += "|";
            }
        }

        return result;
    }

    // CSV에 저장된 문자열을 다시 복용 시간으로 변환
    private List<IntakeTime> changeTextToTimes(String text) {

        List<IntakeTime> times =
                new ArrayList<>();

        String[] parts =
                text.split("\\|");

        for (int i = 0; i < parts.length; i++) {

            String timeText =
                    parts[i].trim();

            if (!timeText.isEmpty()) {
                times.add(
                        IntakeTime.fromText(timeText)
                );
            }
        }

        return times;
    }

    private boolean hasNutrient(
            Supplement supplement,
            String nutrientName
    ) {
        List<Nutrient> nutrients =
                supplement.getNutrients();

        for (int i = 0; i < nutrients.size(); i++) {

            Nutrient nutrient =
                    nutrients.get(i);

            if (nutrient.getName().equals(nutrientName)) {
                return true;
            }
        }

        return false;
    }

    // 쉼표가 들어가면 CSV 컬럼이 깨져서 제거
    private String cleanText(String text) {
        return text.replace(",", " ");
    }
}