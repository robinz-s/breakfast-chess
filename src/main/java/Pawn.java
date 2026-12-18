import zero.GameApp;
import zero.*;
import zero.ui.*;
public class Pawn extends Actor{
    private ImageRegion image;
    
    public Pawn (ImageRegion image, double x, double y) {
        super(image, x, y);
        this.image = image;
        setSize(93, 93);
    }

    
}
