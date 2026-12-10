package com.bytedance.sdk.openadsdk.core.widget;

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

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.widget.lG */
/* JADX INFO: loaded from: classes8.dex */
public class C6839lG extends com.bytedance.sdk.openadsdk.core.p176wN.AlY {
    private final Matrix AlY;

    /* JADX INFO: renamed from: Sg */
    private int f67124Sg;
    private final Paint YFl;

    /* JADX INFO: renamed from: tN */
    private int f67125tN;

    /* JADX INFO: renamed from: vc */
    private BitmapShader f67126vc;

    /* JADX INFO: renamed from: wN */
    private final RectF f67127wN;

    public C6839lG(Context context) {
        this(context, null);
    }

    public C6839lG(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C6839lG(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f67124Sg = 25;
        this.f67125tN = 25;
        this.f67127wN = new RectF();
        Paint paint = new Paint();
        this.YFl = paint;
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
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
        Bitmap bitmapYFl;
        Drawable drawable = getDrawable();
        if (drawable == null) {
            super.onDraw(canvas);
            return;
        }
        if (this.f67126vc == null && (bitmapYFl = YFl(drawable)) != null) {
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            this.f67126vc = new BitmapShader(bitmapYFl, tileMode, tileMode);
            float fMax = (bitmapYFl.getWidth() == getWidth() && bitmapYFl.getHeight() == getHeight()) ? 1.0f : Math.max((getWidth() * 1.0f) / bitmapYFl.getWidth(), (getHeight() * 1.0f) / bitmapYFl.getHeight());
            this.AlY.setScale(fMax, fMax);
            this.f67126vc.setLocalMatrix(this.AlY);
        }
        BitmapShader bitmapShader = this.f67126vc;
        if (bitmapShader == null) {
            super.onDraw(canvas);
        } else {
            this.YFl.setShader(bitmapShader);
            canvas.drawRoundRect(this.f67127wN, this.f67124Sg, this.f67125tN, this.YFl);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        this.f67127wN.set(0.0f, 0.0f, i3, i4);
    }

    public void setXRound(int i3) {
        this.f67124Sg = i3;
        postInvalidate();
    }

    public void setYRound(int i3) {
        this.f67125tN = i3;
        postInvalidate();
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        super.unscheduleDrawable(drawable);
        this.f67126vc = null;
    }
}
