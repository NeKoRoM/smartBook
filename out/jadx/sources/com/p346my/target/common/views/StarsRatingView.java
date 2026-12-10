package com.p346my.target.common.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p346my.target.AbstractC17864ja;

/* JADX INFO: loaded from: classes3.dex */
public class StarsRatingView extends View {
    private static final float ACCURACY = 0.2f;
    private static final int GRAY = -3355444;
    private static final int ORANGE = -552162;
    private static final float RAY_LENGTH = 0.45f;
    private static final Paint STAR_PAINT;
    private boolean bitmapCreating;
    private float rating;
    private float starPadding;
    private int starSize;

    @Nullable
    private Bitmap starsBitmap;

    static {
        Paint paint = new Paint();
        STAR_PAINT = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
    }

    public StarsRatingView(@NonNull Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createBitmap() {
        if (this.starSize <= 0) {
            return;
        }
        int iFloor = (int) Math.floor(this.rating);
        int iCeil = (int) Math.ceil(5.0f - this.rating);
        float f3 = iFloor;
        boolean z2 = this.rating - f3 >= ACCURACY;
        try {
            int i3 = this.starSize;
            this.starsBitmap = Bitmap.createBitmap((int) ((i3 + this.starPadding) * 5.0f), i3, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.starsBitmap);
            drawStars(0, this.starSize, ORANGE, canvas, iFloor);
            int i4 = this.starSize;
            int i5 = (int) (0 + ((i4 + this.starPadding) * f3));
            drawStars(i5, i4, GRAY, canvas, iCeil);
            if (z2) {
                int i6 = this.starSize;
                double d3 = this.rating;
                drawOrangePartStar(i5, i6, (float) (d3 - Math.floor(d3)), canvas);
            }
            invalidate();
            this.bitmapCreating = false;
        } catch (OutOfMemoryError unused) {
            AbstractC17864ja.m117087a("StarsRatingView: Unable to create rating bitmap because of OOME");
        }
    }

    private void drawOrangePartStar(int i3, int i4, float f3, @NonNull Canvas canvas) {
        Paint paint = STAR_PAINT;
        paint.setColor(ORANGE);
        Path pathDrawStarPath = drawStarPath(0, i4 / 2, 1);
        float f4 = i4 * f3;
        Rect rect = new Rect(i3, 0, (int) (i3 + f4), i4);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) f4, i4, Bitmap.Config.ARGB_8888);
        new Canvas(bitmapCreateBitmap).drawPath(pathDrawStarPath, paint);
        canvas.drawBitmap(bitmapCreateBitmap, (Rect) null, rect, paint);
    }

    @NonNull
    private Path drawStarPath(int i3, float f3, int i4) {
        Path path = new Path();
        path.setFillType(Path.FillType.EVEN_ODD);
        int i5 = 0;
        while (i5 < i4) {
            float f4 = i5;
            float f5 = i3 + f3 + (f4 * f3 * 2.0f) + (f4 * this.starPadding);
            float f6 = RAY_LENGTH * f3;
            double d3 = f5;
            double d4 = f3;
            float f7 = 2.0f * f3;
            path.moveTo((float) (d3 + (Math.sin(0.0d) * d4)), f7 - ((float) ((Math.cos(0.0d) * d4) + d4)));
            double d5 = f6;
            path.lineTo((float) (d3 + (Math.sin(0.6283185307179586d) * d5)), f7 - ((float) (d4 + (Math.cos(0.6283185307179586d) * d5))));
            int i6 = 1;
            while (i6 < 5) {
                double d6 = ((double) i6) * 1.2566370614359172d;
                path.lineTo((float) (d3 + (Math.sin(d6) * d4)), f7 - ((float) (d4 + (Math.cos(d6) * d4))));
                double d7 = d6 + 0.6283185307179586d;
                path.lineTo((float) (d3 + (Math.sin(d7) * d5)), f7 - ((float) ((Math.cos(d7) * d5) + d4)));
                i6++;
                i5 = i5;
            }
            i5++;
        }
        path.close();
        return path;
    }

    private void drawStars(int i3, int i4, int i5, @NonNull Canvas canvas, int i6) {
        Paint paint = STAR_PAINT;
        paint.setColor(i5);
        canvas.drawPath(drawStarPath(i3, i4 / 2, i6), paint);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.rating > 0.0f) {
            Bitmap bitmap = this.starsBitmap;
            if (bitmap != null) {
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            } else {
                if (this.starSize <= 0 || this.bitmapCreating) {
                    return;
                }
                this.bitmapCreating = true;
                post(new Runnable() { // from class: k1.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f175388b.createBitmap();
                    }
                });
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        int size = this.starSize;
        if (size <= 0) {
            size = View.MeasureSpec.getSize(i4);
            this.starSize = size;
        }
        setMeasuredDimension((int) ((size * 5) + (this.starPadding * 4.0f)), size);
    }

    public void setRating(float f3) {
        setContentDescription(Float.toString(f3));
        if (f3 > 5.0f || f3 < 0.0f) {
            AbstractC17864ja.m117087a("StarsRatingView: Rating is out of bounds - " + f3);
            this.rating = 0.0f;
        } else {
            this.rating = f3;
        }
        invalidate();
    }

    public void setStarSize(int i3) {
        this.starSize = i3;
    }

    public void setStarsPadding(float f3) {
        this.starPadding = f3;
    }
}
