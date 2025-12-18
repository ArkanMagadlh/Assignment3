import geometry.Line;
import geometry.Point;

import java.util.ArrayList;
import java.util.List;

public class GameEnvironment {
    List<Collidable> collidables = new ArrayList<>();

    // add the given collidable to the environment.
    public void addCollidable(Collidable c){
        collidables.add(c);
    }

    // Assume an object moving from line.start() to line.end().
    // If this object will not collide with any of the collidables
    // in this collection, return null. Else, return the information
    // about the closest collision that is going to occur.
    public CollisionInfo getClosestCollision(Line trajectory){
        List<Point> closestPoints = new ArrayList<>();
        List<Collidable> collidablesWithIntersection = new ArrayList<>();
        List<Double> distance = new ArrayList<>();
        for (Collidable collidable : collidables) {
            Point intersection = trajectory.closestIntersectionToStartOfLine(collidable.getCollisionRectangle());
            if (intersection != null) {
                closestPoints.add(intersection);
                collidablesWithIntersection.add(collidable);
                distance.add(trajectory.start().distance(intersection));
            }
        }

        // If no intersections, return null
        if (closestPoints.isEmpty()) {
            return null;
        }

        // Find the minimum distance
        double minDistance = distance.get(0);
        int index = 0;
        for (int i = 1; i < distance.size(); i++) {
            if (distance.get(i) < minDistance) {
                minDistance = distance.get(i);
                index = i;
            }
        }

        // Return the closest collision info
        return new CollisionInfo(closestPoints.get(index), collidablesWithIntersection.get(index));
    }

}