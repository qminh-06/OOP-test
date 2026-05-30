package hust.soict.globalict.javafx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class PainterController {

    @FXML
    private Pane drawingAreaPane;

    @FXML
    private RadioButton radioPen;

    @FXML
    private RadioButton radioEraser;

    @FXML
    public void initialize() {
        ToggleGroup group = new ToggleGroup();

        radioPen.setToggleGroup(group);
        radioEraser.setToggleGroup(group);

        radioPen.setSelected(true);
    }

    @FXML
    void drawingAreaMouseDragged(MouseEvent event) {
        Color color;

        if (radioPen.isSelected()) {
            color = Color.BLACK;
        } else {
            color = Color.WHITE;
        }

        Circle newCircle = new Circle(
                event.getX(),
                event.getY(),
                4,
                color);

        drawingAreaPane.getChildren().add(newCircle);
    }

    @FXML
    void clearButtonPressed(ActionEvent event) {
        drawingAreaPane.getChildren().clear();
    }
}