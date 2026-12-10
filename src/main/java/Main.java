import zero.Color;
import zero.GameApp;
import zero.ImageRegion;

public class Main extends GameApp {
    private ImageRegion board;

    @Override public void settings() { size(1500, 844); }
    @Override public void setup() {
        var sheet = loadImage("/images/board.png");
        board = imageRegion(sheet, 0, 0, 554, 554);
    }

    @Override public void draw() {
        background(Color.rgb(240, 248, 255));
        image(board, 378, 50, 744, 744);
    }

    public static void main(String[] args) { launch(args); }
}
