package ui;

import javafx.scene.Node;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import track.boost;
import track.checkpoint;
import track.objectsintrack;
import track.obstacle;
import track.oilspill;
import track.track;
import java.util.LinkedHashMap;
import java.util.Map;


public class trackview extends Pane {

    private static final boolean SHOW_CHECKPOINTS = false;

    private final Map<objectsintrack, Node> objectNodes = new LinkedHashMap<>();

    public trackview(track t) {
        setMinSize(track.WIDTH, track.HEIGHT);
        setPrefSize(track.WIDTH, track.HEIGHT);
        setMaxSize(track.WIDTH, track.HEIGHT);

        Rectangle grass = new Rectangle(track.WIDTH, track.HEIGHT, Color.FORESTGREEN);

        Rectangle road = new Rectangle(track.BORDER, track.BORDER,
                track.WIDTH - 2 * track.BORDER, track.HEIGHT - 2 * track.BORDER);
        road.setFill(Color.DIMGRAY);
        road.setStroke(Color.WHITE);
        road.setStrokeWidth(3);

        Rectangle island = new Rectangle(track.GRASS_X, track.GRASS_Y,
                track.GRASS_WIDTH, track.GRASS_HEIGHT);
        island.setFill(Color.FORESTGREEN);
        island.setStroke(Color.WHITE);
        island.setStrokeWidth(3);

        getChildren().addAll(grass, road, island);

        addStartLine();

        for (objectsintrack o : t.getObjects()) {
            Node node = createNode(o);
            objectNodes.put(o, node);
            getChildren().add(node);
        }

        if (SHOW_CHECKPOINTS) {
            for (checkpoint c : t.getCheckpoints()) {
                Rectangle r = new Rectangle(c.getX(), c.getY(), c.getWidth(), c.getHeight());
                r.setFill(Color.web("#ffff00", 0.25));
                Text number = new Text(c.getX() + 4, c.getY() + 16, String.valueOf(c.getCheckPointNumber()));
                number.setFont(Font.font(16));
                getChildren().addAll(r, number);
            }
        }
    }

    public void update() {
        for (Map.Entry<objectsintrack, Node> entry : objectNodes.entrySet()) {
            entry.getValue().setVisible(entry.getKey().isActive());
        }
    }

    private void addStartLine() {
        double cell = track.START_WIDTH / 2;
        int rows = (int) (track.START_HEIGHT / (cell * 2));
        for (int row = 0; row < rows * 2; row++) {
            for (int col = 0; col < 2; col++) {
                Rectangle square = new Rectangle(track.START_X + col * cell,
                        track.START_Y + row * cell, cell, cell);
                square.setFill((row + col) % 2 == 0 ? Color.WHITE : Color.BLACK);
                getChildren().add(square);
            }
        }
    }

    private Node createNode(objectsintrack o) {
        double x = o.getX();
        double y = o.getY();
        double w = o.getWidth();
        double h = o.getHeight();

        if (o instanceof oilspill) {
            Ellipse oil = new Ellipse(x + w / 2, y + h / 2, w / 2, h / 2);
            oil.setFill(Color.rgb(15, 15, 25, 0.9));
            oil.setStroke(Color.rgb(110, 80, 190));
            oil.setStrokeWidth(2);
            return oil;
        }

        Rectangle rect = new Rectangle(x, y, w, h);
        if (o instanceof boost) {
            rect.setFill(Color.GOLD);
            rect.setStroke(Color.ORANGE);
            rect.setStrokeWidth(3);
            rect.setArcWidth(8);
            rect.setArcHeight(8);
        } else if (o instanceof obstacle) {
            rect.setFill(Color.SADDLEBROWN);
            rect.setStroke(Color.BLACK);
            rect.setStrokeWidth(2);
        } else {
            rect.setFill(Color.MAGENTA);   
        }
        return rect;
    }
}