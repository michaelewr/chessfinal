package com.example.chessfinal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.view.View;

public class BoardGame extends View {
    private Context context;
    public Square[][] squares;
    private boolean firstTime;
    private final int NUM_OF_SQUARES = 8;

    public BoardGame(Context context) {
        super(context);
        this.context = context;
        squares = new Square[NUM_OF_SQUARES][NUM_OF_SQUARES];
        firstTime = true;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if(firstTime)
        {
            initBoard(canvas);

            firstTime = false;
        }
        drawBoard(canvas);

    }

    private void initBoard(Canvas canvas) {
        float x = 0;
        float y = canvas.getHeight()/4;
        float w = canvas.getWidth()/NUM_OF_SQUARES;
        float h = w;
        int color;

        for(int i=0; i< squares.length; i++)
        {
            for(int j=0; j< squares.length; j++)
            {
                if(i%2 == 0) // Even line
                {
                    if(j%2 == 0)
                        color = Color.rgb(186,121,19);
                    else
                        color = Color.rgb(248,231,187);
                }
                else
                {   // Odd line
                    if(j%2 == 0)
                        color = Color.rgb(248,231,187);
                    else
                        color = Color.rgb(186,121,19);
                }
                squares[i][j] = new Square(x,y,w,h,color);

                x = x+w;
            }
            y = y + h;
            x = 0;
        }
    }


    private void drawBoard(Canvas canvas) {
        for(int i=0; i< squares.length; i++)
        {
            for(int j=0; j< squares.length; j++)
            {
                squares[i][j].draw(canvas);
            }
        }
    }
}
