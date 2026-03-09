package tp1.forme;

public class Point {
    // attributs
    private int x = 0;
    private int y = 0;

    // constructeur
    public Point(){this(0,0);}
    public Point(int valX, int valY){
        setX(valX);
        setY(valY);
    }


    // getters
    public int getX(){return x;}
    public int getY(){return y;}


    // setters
    public void setX(int valX){
        if(valX < 0) x = 0;
    else x = valX;}

    public void setY(int valY){
        if (valY < 0) y = 0;
    else y = valY;}


    //autres méthodes
    public void deplaceXY(int dX, int dY){
        setX(x+dX);
        setY(y+dY);
    }
}
