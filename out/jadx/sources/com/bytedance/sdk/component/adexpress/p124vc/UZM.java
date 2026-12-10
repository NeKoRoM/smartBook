package com.bytedance.sdk.component.adexpress.p124vc;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes2.dex */
public class UZM extends ImageView {
    private Matrix AlY;

    /* JADX INFO: renamed from: Sg */
    private int f64474Sg;
    private Paint YFl;

    /* JADX INFO: renamed from: tN */
    private int f64475tN;

    public UZM(Context context) {
        this(context, null);
    }

    public UZM(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public UZM(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f64474Sg = 25;
        this.f64475tN = 25;
        Paint paint = new Paint();
        this.YFl = paint;
        paint.setAntiAlias(true);
        this.YFl.setFilterBitmap(true);
        this.AlY = new Matrix();
    }

    private Bitmap YFl(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int width = drawable.getIntrinsicWidth() <= 0 ? getWidth() : drawable.getIntrinsicWidth();
        int height = drawable.getIntrinsicHeight() <= 0 ? getHeight() : drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, width, height);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            super.onDraw(canvas);
            return;
        }
        Bitmap bitmapYFl = YFl(drawable);
        if (bitmapYFl == null) {
            super.onDraw(canvas);
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        BitmapShader bitmapShader = new BitmapShader(bitmapYFl, tileMode, tileMode);
        float fMax = (bitmapYFl.getWidth() == getWidth() && bitmapYFl.getHeight() == getHeight()) ? 1.0f : Math.max((getWidth() * 1.0f) / bitmapYFl.getWidth(), (getHeight() * 1.0f) / bitmapYFl.getHeight());
        this.AlY.setScale(fMax, fMax);
        bitmapShader.setLocalMatrix(this.AlY);
        this.YFl.setShader(bitmapShader);
        canvas.drawRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.f64474Sg, this.f64475tN, this.YFl);
    }

    public void setXRound(int i3) {
        this.f64474Sg = i3;
        postInvalidate();
    }

    public void setYRound(int i3) {
        this.f64475tN = i3;
        postInvalidate();
    }
}
