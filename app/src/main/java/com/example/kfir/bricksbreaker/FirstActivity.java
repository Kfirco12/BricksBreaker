package com.example.kfir.bricksbreaker;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.view.Display;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

public class FirstActivity extends Activity {
    private GamePanel panel;
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        panel = new GamePanel(this);
        // Initialize gameView and set it as the view
        setContentView(panel);
    }
    //================= start of game panel class ===================================================================================================
    class GamePanel extends SurfaceView implements Runnable {

        private Canvas canvas;  //screen.
        private SurfaceHolder holder;
        private Paint paint;
        private boolean playing;    //flag for knowing if playing or not.
        private boolean paused;
        private Thread gameThread;  //the main thread of the game.
        private final int SECOND = 1000;
        private long fps; //tracks the game frame rate(frame per second).
        private long current_frame_time; //help to calculate the fps.
        private int screen_x;
        private int screen_y;
        private Bat bat;
        private Ball ball;
        private Brick[] bricks;
        private int num_of_bricks;
        private int bricks_to_end;
        private final int BRICK_ON_ROW = 8;
        private final int BRICK_ON_COL = 10;
        private final int NUM_OF_ROWS = 3;
        private final int NUM_OF_COLS = 8;
        private int brick_width;
        private int brick_height;
        private int lives = 3;

        public GamePanel(Context contaxt)
        {
            super(contaxt); //set up the object.
            //playing = true;
            paused = true;
            gameThread = null;
            holder = getHolder();
            paint = new Paint();
            //make display object to access the screen display.
            Display display = getWindowManager().getDefaultDisplay();
            //load the resolution into a point object.
            Point p = new Point();
            display.getSize(p);
            screen_x = p.x;
            screen_y = p.y;
            current_frame_time = 0;
            bat = new Bat(screen_x,screen_y);
            ball = new Ball(screen_x,screen_y);
            //bricks initialize.
            bricks = new Brick[200];
            num_of_bricks = 0;
            brick_width = screen_x/BRICK_ON_ROW;
            brick_height = screen_y/BRICK_ON_COL;
            for(int i = 0; i < NUM_OF_COLS; i ++ )
                for (int j = 0; j < NUM_OF_ROWS; j++)
                    bricks[num_of_bricks++] = new Brick(j, i, brick_width, brick_height);
            bricks_to_end = num_of_bricks;

            //start the ball movement and create the bricks..
            createBricksAndRestart();
        }

        //main thread override.
        @Override
        public void run()
        {
            while(playing){
                //capture the current time in ms.
                long start_frame_time = System.currentTimeMillis();
                if(!paused)
                    update();
                //draw the drame.
                draw();
                //calculate current frame time for time animation by update the fps.
                current_frame_time = System.currentTimeMillis() - start_frame_time;
                if(current_frame_time >= 1)
                    fps = SECOND/current_frame_time; //find the part of the second of the current fps.
            }
        }

        public void update() {
            bat.update(fps);
            ball.update(fps);

            //check intersect between the ball and the bricks.
            for (int i = 0; i < num_of_bricks; i++)
                if (bricks[i].isVisible())
                    if (RectF.intersects(bricks[i].getRect(), ball.getRect())) {
                        bricks[i].setInVisible();
                        ball.reverseY();
                        bricks_to_end--;
                    }

            //check intersect between the ball and the bat
            if(ball.getRect().intersect(bat.getRect()))
            {
                ball.setRandomXVelocity();
                ball.reverseY();
                ball.clearObstacleY(bat.getRect().top+2);
            }

            //check the intersect between the ball and the bottom screen.
            if (ball.getRect().bottom > screen_y) {
                ball.reverseY();
                ball.clearObstacleY(screen_y - 2);
                //check the intersect bug
                if(ball.getRect().centerX() <= bat.getX() || ball.getRect().centerX() >= bat.getX()+bat.getLENGTH())
                    lives--;
                if (lives == 0) {
                    paused = true;
                    createBricksAndRestart();
                }
            }

            //check intersect between the ball and the walls.
            if(ball.getRect().top < 0)
            {
                ball.reverseY();
                ball.clearObstacleY(12);
            }

            if (ball.getRect().left < 0)

            {
                ball.reverseX();
                ball.clearObstacleX(2);
            }

            if (ball.getRect().right > screen_x - ball.ballWidth) {

                ball.reverseX();
                ball.clearObstacleX(screen_x - 22);
            }
        }

        public void draw()
        {
            // Make sure our drawing surface is valid or we crash
            if (holder.getSurface().isValid()) {
                // Lock the canvas ready to draw
                canvas = holder.lockCanvas();
                // Draw the background color
                canvas.drawColor(Color.argb(255,  26, 128, 182));
                //canvas.drawBitmap(bg, 0, 0, null);

                // Choose the brush color for drawing
                paint.setColor(Color.argb(255,  255, 255, 255));

                // Draw the bat
                canvas.drawRect(bat.getRect(),paint);
                //canvas.drawBitmap(bat.getBitmap(),bat.getRect().left,bat.getRect().top,paint);

                // Draw the ball
                canvas.drawRect(ball.getRect(), paint);
                // Draw the bricks
                paint.setColor(Color.argb(255,  249, 129, 0));

                for(int i = 0; i < num_of_bricks; i++)
                    if(bricks[i].isVisible())
                        canvas.drawRect(bricks[i].getRect(), paint);

                // Draw the HUD
                paint.setColor(Color.WHITE);
                paint.setTextSize(40);
                canvas.drawText("LIVES: "+ lives,10,50,paint);

                /*if(num_of_bricks == 0)
                {
                    paint.setTextSize(90);
                    canvas.drawText("YOU HAVE WIN!", 10, screen_y/2,paint);
                }
                if(lives == 2)
                {
                    paint.setTextSize(90);
                    canvas.drawText("YOU HAVE LOST!", 10, screen_y/2,paint);
                    SystemClock.sleep(3000);
                    //lives = 3;
                }*/
                // Draw everything to the screen
                holder.unlockCanvasAndPost(canvas);
            }
        }

        public void createBricksAndRestart(){

            // Put the ball back to the start
            ball.reset(screen_x, screen_y);
            lives = 3;
            if(bricks_to_end != num_of_bricks)
                for(int i = 0; i<num_of_bricks; i++)
                    bricks[i].setVisible();
        }

        //if the game paused, stop the thread.
        public void pause()
        {
            //raise the flag and kill the thread.
            playing = false;
            try {
                gameThread.join();
            } catch (InterruptedException e) {
                Log.e("Error:", "joining thread");
            }
        }

        //if the game started, start the thread.
        public void resume()
        {
            //raised the flag, start a new thread and start him.
            playing = true;
            gameThread = new Thread(this);
            gameThread.start();
        }

        public boolean onTouchEvent(MotionEvent motionEvent) {
            switch (motionEvent.getAction() & MotionEvent.ACTION_MASK) {
                // Player has touched the screen
                case MotionEvent.ACTION_DOWN:
                    paused = false;
                    if (motionEvent.getX() > screen_x/2)
                            bat.setCondition(bat.RIGHT);
                    else
                            bat.setCondition(bat.LEFT);
                    break;

                // Player has removed finger from screen
                case MotionEvent.ACTION_UP:

                    bat.setCondition(bat.STOP);
                    break;
            }

            return true;
        }


    }

    //================= end of game panel ===================================================================================================
    protected void onResume()
    {
        super.onResume();
        panel.resume();
    }

    protected void onPause()
    {
        super.onPause();
        panel.pause();
    }
}
