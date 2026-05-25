package hust.soict.globalict.javafx;

import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.event.ActionEvent;

public class PainterController {
    @FXML
    private Pane drawingAreaPane;  // fx:id phải khớp với trong FXML
    @FXML
    void drawingAreaMouseDragged(MouseEvent event) {
        Circle newCircle = new Circle(
            event.getX(),   // tọa độ X của chuột
            event.getY(),   // tọa độ Y của chuột
            4,              // bán kính
            Color.BLACK     // màu
        );
        drawingAreaPane.getChildren().add(newCircle);
    }

    @FXML
    void clearButtonPressed(ActionEvent event) {
        drawingAreaPane.getChildren().clear();
    }
}