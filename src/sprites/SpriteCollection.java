import biuoop.DrawSurface;

import java.util.ArrayList;

public class SpriteCollection {
    private ArrayList<Sprite> SpriteObjects = new ArrayList<Sprite>();
    public void addSprite(Sprite s){
        SpriteObjects.add(s);
    }

    // call timePassed() on all sprites.
    public void notifyAllTimePassed(){
        for (Sprite s : SpriteObjects) {
            s.timePassed();
        }
    }

    // call drawOn(d) on all sprites.
    public void drawAllOn(DrawSurface d){
        for (Sprite s : SpriteObjects) {
            s.drawOn(d);
        }
    }
}