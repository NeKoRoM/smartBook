package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.mbridge.msdk.foundation.tools.C16489af;

/* JADX INFO: loaded from: classes8.dex */
public class MBRoundRectImageViewC extends MBImageView {

    /* JADX INFO: renamed from: a */
    private Paint f122253a;

    public MBRoundRectImageViewC(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f122253a = new Paint();
    }

    /* JADX INFO: renamed from: a */
    private Bitmap m111739a(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            try {
                int width = getWidth();
                int height = getHeight();
                float width2 = width / bitmap.getWidth();
                float height2 = height / bitmap.getHeight();
                Matrix matrix = new Matrix();
                matrix.postScale(width2, height2);
                return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            } catch (Exception e3) {
                C16489af.m112967b("MBRoundRectImageViewC", e3.getMessage());
            }
        }
        return bitmap;
    }

    /* JADX INFO: renamed from: a */
    private Bitmap m111740a(Bitmap bitmap, int i3) {
        if (bitmap != null && !bitmap.isRecycled()) {
            try {
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_4444);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setShader(bitmapShader);
                float f3 = i3;
                canvas.drawRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), f3, f3, paint);
                return bitmapCreateBitmap;
            } catch (Exception e3) {
                C16489af.m112967b("MBRoundRectImageViewC", e3.getMessage());
            }
        }
        return bitmap;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        try {
            Drawable drawable = getDrawable();
            if (drawable == null) {
                super.onDraw(canvas);
                return;
            }
            Bitmap bitmapM111739a = m111739a(((BitmapDrawable) drawable).getBitmap());
            if (bitmapM111739a != null && !bitmapM111739a.isRecycled()) {
                Bitmap bitmapM111740a = m111740a(bitmapM111739a, 30);
                if (bitmapM111740a != null && !bitmapM111740a.isRecycled()) {
                    Rect rect = new Rect(0, 0, bitmapM111740a.getWidth(), bitmapM111740a.getHeight());
                    this.f122253a.reset();
                    canvas.drawBitmap(bitmapM111740a, rect, rect, this.f122253a);
                    return;
                }
                super.onDraw(canvas);
                return;
            }
            super.onDraw(canvas);
        } catch (Exception e3) {
            C16489af.m112967b("MBRoundRectImageViewC", e3.getMessage());
        }
    }
}
