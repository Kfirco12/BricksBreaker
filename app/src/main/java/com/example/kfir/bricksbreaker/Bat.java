package com.example.kfir.bricksbreaker;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;

public class Bat {
    //finals for wich side the bat moves.
    public final int LEFT = 2;
    public final int RIGHT = 1;
    public final int STOP = 0;
    //bat size.
    private final int LENGTH = 280;
    private final int HEIGHT = /*30*/20;
    private RectF rect;
    //coordinates on the screen.
    private float x;
    private float y;
    private final float speed = 350;    //speed of the bat in pixels.
    private int bat_cond;   //LEFT RIGHT or STOP.
    private int min_x, max_x;
    private Bitmap bitmap;

    //ctor gets the screen size.
    public Bat(int screen_x, int screen_y)
    {
        this.x = screen_x/2;
        this.y = screen_y-HEIGHT/*-40*/;
        min_x = 0;
        max_x = screen_x;
        rect = new RectF(x,y,x+LENGTH, y+HEIGHT);
        bat_cond = STOP; // start without movement.

    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public int getLENGTH() {
        return LENGTH;
    }

    public RectF getRect()
    {
        return rect;
    }

    //set bat movement condition.
    public void setCondition(int cond)
    {
            bat_cond = cond;
    }

    //gets fps and update the bat place and the speed of the movement.
    public void update(long fps)
    {
        if(x+LENGTH > max_x)
            x = max_x - LENGTH;
        if(x < min_x)
            x = min_x;
        if(bat_cond == RIGHT)
            x = x + speed/fps;
        else if(bat_cond == LEFT)
            x = x - speed/fps;

        rect.right = x + LENGTH;
        rect.left = x;
    }
}
