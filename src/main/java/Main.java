
import zero.*;
import zero.ui.*;

public class Main extends GameApp {
    private boolean[][] position;
    private ImageRegion board;
    private ImageRegion pawnW;
    private ImageRegion pawnB;
    private ImageRegion rookW;
    private ImageRegion rookB;
    private ImageRegion bishopW;
    private ImageRegion bishopB;
    private ImageRegion knightW;
    private ImageRegion knightB;
    private ImageRegion kingW;
    private ImageRegion kingB;
    private ImageRegion queenW;
    private ImageRegion queenB;
    private Pawn pawn1;

    @Override public void settings() { size(1500, 844); }
    @Override public void setup() {
        position = new boolean[8][8];
        var sheet = loadImage("/images/board.png");
        board = imageRegion(sheet, 0, 0, 554, 554);
        sheet = loadImage("/images/pawn.png");
        pawnW = imageRegion(sheet, 0, 0, 1254, 1254);
        sheet = loadImage("/images/pawn2.png");
        pawnB = imageRegion(sheet, 0, 0, 1254, 1254);
        sheet = loadImage("/images/rook.png");
        rookW = imageRegion(sheet, 0, 0, 1080, 1080);
        sheet = loadImage("/images/rook2.png");
        rookB = imageRegion(sheet, 50, 0, 1199, 1199);
        sheet = loadImage("/images/bishop.png");
        bishopW = imageRegion(sheet, 200, 200, 800, 800);
        sheet = loadImage("/images/bishop2.png");
        bishopB = imageRegion(sheet, 200, 200, 854, 854);
        sheet = loadImage("/images/knight.png");
        knightW = imageRegion(sheet, 0, 0, 800, 800);
        sheet = loadImage("/images/knight2.png");
        knightB = imageRegion(sheet, 245, 0, 980, 980);
        sheet = loadImage("/images/king.png");
        kingW = imageRegion(sheet, 0, 0, 360, 360);
        sheet = loadImage("/images/king2.png");
        kingB = imageRegion(sheet, 0, 0, 1254, 1254);
        sheet = loadImage("/images/queen.png");
        queenW = imageRegion(sheet, 0, 0, 740, 740);
        sheet = loadImage("/images/pawn2.png");
        queenB = imageRegion(sheet, 0, 0, 1254, 1254);
        restart();
    }

    public void restart() {
        //pawn1 = new Pawn(pawn, 750, 422);
    }
    @Override public void draw() {
        background(Color.rgb(240, 248, 255));
        image(board, 378, 50, 744, 744);
        image(knightB, 50, 50, 93, 93);
    }

    public static void main(String[] args) { launch(args); }
}
