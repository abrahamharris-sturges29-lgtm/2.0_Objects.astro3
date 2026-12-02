import java.awt.*;

public class Asteroid {

        public String name;
        public int xpos;
        public int ypos;
        public int dx;
        public int dy;
        public int width;
        public int height;
        public boolean isAlive;
        public boolean iscrashing;
        public Rectangle hitBox;



        public Asteroid(int pXpos, int pYpos) {
            xpos = pXpos;
            ypos = pYpos;
            dx =2;
            dy =1;
            width = 60;
            height = 60;
            isAlive = true;
            hitBox = new Rectangle(xpos,ypos,width,height);
            iscrashing = false;
        }


        public void move() {
            xpos = xpos + dx;
            ypos = ypos + dy;
            hitBox = new Rectangle(xpos,ypos,width,height);

        }


}
