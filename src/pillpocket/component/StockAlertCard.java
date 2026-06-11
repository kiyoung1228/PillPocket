package pillpocket.component;

import javafx.geometry.Insets;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import pillpocket.domain.ProductPriceResult;
import pillpocket.domain.StockStatus;
import pillpocket.service.NaverPriceSearchService;

import java.awt.Desktop;
import java.net.URI;
import java.util.List;

public class StockAlertCard {

    private StockStatus status;
    private NaverPriceSearchService priceSearchService;

    public StockAlertCard(StockStatus status) {
        this.status = status;
        this.priceSearchService = new NaverPriceSearchService();
    }

    public VBox create() {

        VBox card = new VBox(8);
        card.setPadding(new Insets(12));

        card.setStyle(
                "-fx-background-color: "
                        + getBackgroundColor()
                        + ";"
                        + "-fx-background-radius: 14;"
        );

        Label name = new Label(status.getSupplementName());
        name.setStyle(
                "-fx-font-size: 14px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: #222222;"
        );

        Label info = new Label(
                status.getDaysLeft()
                        + "일 남음 / 예상 소진일 "
                        + status.getExpectedEmptyDate()
        );

        info.setStyle(
                "-fx-font-size: 12px;"
                        + "-fx-text-fill: #555555;"
        );

        Label message = new Label(
                status.isNeedReorder()
                        ? "곧 재구매가 필요합니다."
                        : "재고가 충분합니다."
        );

        message.setStyle(
                "-fx-font-size: 12px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: "
                        + getTextColor()
                        + ";"
        );

        card.getChildren().addAll(
                name,
                info,
                message
        );

        if (status.isNeedReorder()) {
            addPriceInfo(card);
        }

        return card;
    }

    private void addPriceInfo(VBox card) {

        Label priceTitle = new Label("실시간 가격 정보");
        priceTitle.setStyle(
                "-fx-font-size: 12px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: #7C3AED;"
        );

        card.getChildren().add(priceTitle);

        List<ProductPriceResult> results =
                priceSearchService.search(status.getSupplementName());

        if (results.isEmpty()) {
            Label empty = new Label("가격 정보를 불러오지 못했습니다.");
            empty.setStyle(
                    "-fx-font-size: 12px;"
                            + "-fx-text-fill: #777777;"
            );

            card.getChildren().add(empty);
            return;
        }

        int count = 0;

        for (ProductPriceResult result : results) {
            if (count >= 3) {
                break;
            }

            VBox priceBox = createPriceItem(result);
            card.getChildren().add(priceBox);

            count++;
        }
    }

    private VBox createPriceItem(ProductPriceResult result) {

        VBox box = new VBox(4);
        box.setPadding(new Insets(8));

        box.setStyle(
                "-fx-background-color: white;"
                        + "-fx-background-radius: 10;"
        );

        Label title = new Label(result.getTitle());
        title.setWrapText(true);
        title.setStyle(
                "-fx-font-size: 12px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: #222222;"
        );

        Label price = new Label(result.getPrice() + "원 / " + result.getMallName());
        price.setStyle(
                "-fx-font-size: 12px;"
                        + "-fx-text-fill: #555555;"
        );

        Hyperlink link = new Hyperlink("상품 보기");
        link.setStyle(
                "-fx-font-size: 12px;"
        );

        link.setOnAction(event -> {
            try {
                Desktop.getDesktop().browse(
                        new URI(result.getLink())
                );
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        box.getChildren().addAll(
                title,
                price,
                link
        );

        return box;
    }

    private String getBackgroundColor() {
        if (status.isNeedReorder()) {
            return "#FEE2E2";
        }

        return "#F0FDF4";
    }

    private String getTextColor() {
        if (status.isNeedReorder()) {
            return "#DC2626";
        }

        return "#16A34A";
    }
}