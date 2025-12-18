import geometry.Point;

public class CollisionInfo {
    private Point collisionPoint;
    private Collidable collisionshape;
public CollisionInfo(Point collisionPoint, Collidable collisionshape) {
    this.collisionPoint = collisionPoint;
    this.collisionshape = collisionshape;
}
    // the point at which the collision occurs.
    public Point collisionPoint(){
    return this.collisionPoint;
    }

    // the collidable object involved in the collision.
    public Collidable collisionObject(){
        return this.collisionshape;
    }
}