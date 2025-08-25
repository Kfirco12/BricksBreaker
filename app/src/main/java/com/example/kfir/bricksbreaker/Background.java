package com.example.kfir.bricksbreaker;

import android.graphics.Bitmap;
public class Background {
    private Bitmap image;
    private int x,y;

    public Background(Bitmap res)
    {
        image = res;
    }
    public void update()
    {

    }

    public Bitmap getImage() {
        return image;
    }

    public void draw()
    {

    }
}
