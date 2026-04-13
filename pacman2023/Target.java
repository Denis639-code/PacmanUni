/**
* A target should be able to supply it's coordinates.
*/
public interface Target {
    public double getX();
    public double getY();
    public int getSize();
    public void ghostDied();
    public void die();
}
