package com.example.kfir.bricksbreaker;

import android.graphics.RectF;


public class Brick {
    private boolean isVisible;
    private RectF rect;
    //private int padding;

    public Brick(int row, int col, int width, int height)
    {
        this.isVisible = true;
        this.rect = new RectF();
        int padding = 1;

        rect = new RectF(col * width + padding,
                row * height + padding,
                col * width + width - padding,
                row * height + height - padding);
    }

    public void setInVisible()
    {
        this.isVisible = false;
    }

    public void setVisible() {this.isVisible = true;}

    public RectF getRect() {
        return rect;
    }

    public boolean isVisible() {
        return isVisible;
    }
}
