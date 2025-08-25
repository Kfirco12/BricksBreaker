package com.example.kfir.bricksbreaker;

import android.graphics.RectF;

import java.util.Random;

public class Ball {
    float ballWidth = 15;
    float ballHeight = 15;
    private RectF rect;
    private float x_speed;
    private float y_speed;

    public Ball(int screen_x, int screen_y) {
        //speed of x and y axis.
        this.x_speed = 200;
        this.y_speed = -400;
        rect = new RectF();  //set the ball.
    }

    public void update(long fps) {
        //set the new place on thr x axis.
       /* rect.left = rect.left + (x_speed / fps);
        rect.right = rect.left + ballWidth;
        //set the new place on y axis. .
        rect.top = rect.top + (y_speed / fps);
        rect.bottom = rect.top - ballHeight;*/
        rect.left = rect.left + (x_speed / fps);
        rect.top = rect.top + (y_speed / fps);
        rect.right = rect.left + ballWidth;
        rect.bottom = rect.top - ballHeight;
    }

    public RectF getRect() {
        return rect;
    }

    //change the ball movement.
    public void reverseX()
    {
        x_speed = -x_speed;
    }

    public void reverseY()
    {
        y_speed = -y_speed;
    }

    public void setRandomXVelocity(){
        Random generator = new Random();
        int answer = generator.nextInt(2);

        if(answer == 0){
            reverseX();
        }
    }

    //if the ball stuck.
    public void clearObstacleY(float y){
        rect.bottom = y;
        rect.top = y - ballHeight;
    }

    public void clearObstacleX(float x){
        rect.left = x;
        rect.right = x + ballWidth;
    }

   /* public int getDIAMETER()
    {
        return DIAMETER;
    }*/
    //reset the ball coordinats.
    public void reset(int x, int y){
        /*rect.left = x / 2;
        rect.top = y - 60;
        rect.right = rect.left + DIAMETER;
        rect.bottom = rect.top - DIAMETER;*/
        rect.left = x / 2;
        rect.top = y - 20;
        rect.right = x / 2 + ballWidth;
        rect.bottom = y - 20 - ballHeight;
    }

}
