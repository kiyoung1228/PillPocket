package pillpocket.service;

import pillpocket.domain.ProductPriceResult;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

public class NaverPriceSearchService {

    private static final String CLIENT_ID = "zC5lMSiEn7yc6cXwCXxi";
    private static final String CLIENT_SECRET = "t1Hvu2bDrL";

    public List<ProductPriceResult> search(String keyword) {

        List<ProductPriceResult> results = new ArrayList<>();

        try {
            String encodedKeyword =
                    URLEncoder.encode(keyword, "UTF-8");

            String apiUrl =
                    "https://openapi.naver.com/v1/search/shop.json?query="
                            + encodedKeyword
                            + "&display=10&sort=sim";

            URL url =
                    new URL(apiUrl);

            HttpURLConnection connection =
                    (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("GET");
            connection.setRequestProperty("X-Naver-Client-Id", CLIENT_ID);
            connection.setRequestProperty("X-Naver-Client-Secret", CLIENT_SECRET);

            int responseCode =
                    connection.getResponseCode();

            BufferedReader reader;

            if (responseCode == 200) {
                reader =
                        new BufferedReader(
                                new InputStreamReader(
                                        connection.getInputStream()
                                )
                        );
            } else {
                reader =
                        new BufferedReader(
                                new InputStreamReader(
                                        connection.getErrorStream()
                                )
                        );
            }

            StringBuilder response =
                    new StringBuilder();

            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }

            reader.close();

            if (responseCode != 200) {
                System.out.println("API 오류 응답 : " + response);
                return results;
            }

            String jsonText =
                    response.toString();

            String[] itemParts =
                    jsonText.split("\\{");

            for (int i = 0; i < itemParts.length; i++) {

                String item =
                        itemParts[i];

                if (!item.contains("\"title\"")) {
                    continue;
                }

                String title =
                        extract(item, "\"title\":\"", "\"");

                title =
                        cleanText(title);

                String priceText =
                        extract(item, "\"lprice\":\"", "\"");

                String mallName =
                        extract(item, "\"mallName\":\"", "\"");

                String link =
                        extract(item, "\"link\":\"", "\"");

                link =
                        link.replace("\\/", "/");

                if (title.isEmpty() || priceText.isEmpty()) {
                    continue;
                }

                int price =
                        Integer.parseInt(priceText);

                ProductPriceResult result =
                        new ProductPriceResult(
                                title,
                                price,
                                mallName,
                                link
                        );

                results.add(result);
            }

        } catch (Exception e) {
            System.out.println("가격 검색 중 오류 발생");
            e.printStackTrace();
        }

        return results;
    }

    private String cleanText(String text) {

        String result =
                text;

        result =
                result.replace("<b>", "");

        result =
                result.replace("</b>", "");

        result =
                result.replace("\\/", "/");

        result =
                result.replace("\\u003c", "<");

        result =
                result.replace("\\u003e", ">");

        result =
                result.replace("&quot;", "\"");

        return result;
    }

    private String extract(
            String text,
            String start,
            String end
    ) {
        int startIndex =
                text.indexOf(start);

        if (startIndex == -1) {
            return "";
        }

        startIndex =
                startIndex + start.length();

        int endIndex =
                text.indexOf(end, startIndex);

        if (endIndex == -1) {
            return "";
        }

        return text.substring(startIndex, endIndex);
    }
}