package com.mbridge.msdk.videocommon.view;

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
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.widget.MBImageView;

/* JADX INFO: loaded from: classes8.dex */
public class RoundImageView extends MBImageView {

    /* JADX INFO: renamed from: a */
    private int f127248a;

    /* JADX INFO: renamed from: b */
    private int f127249b;

    /* JADX INFO: renamed from: c */
    private Paint f127250c;

    /* JADX INFO: renamed from: d */
    private int f127251d;

    /* JADX INFO: renamed from: e */
    private Matrix f127252e;

    /* JADX INFO: renamed from: f */
    private BitmapShader f127253f;

    /* JADX INFO: renamed from: g */
    private int f127254g;

    /* JADX INFO: renamed from: h */
    private RectF f127255h;

    public RoundImageView(Context context) {
        super(context);
        this.f127252e = new Matrix();
        Paint paint = new Paint();
        this.f127250c = paint;
        paint.setAntiAlias(true);
        this.f127249b = (int) TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics());
        this.f127248a = 1;
    }

    public RoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f127252e = new Matrix();
        Paint paint = new Paint();
        this.f127250c = paint;
        paint.setAntiAlias(true);
        this.f127249b = (int) TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics());
        this.f127248a = 1;
    }

    public RoundImageView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f127252e = new Matrix();
        Paint paint = new Paint();
        this.f127250c = paint;
        paint.setAntiAlias(true);
        this.f127249b = (int) TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics());
        this.f127248a = 1;
    }

    /* JADX INFO: renamed from: a */
    private Bitmap m116028a(Drawable drawable) {
        try {
            if (drawable instanceof BitmapDrawable) {
                return ((BitmapDrawable) drawable).getBitmap();
            }
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_4444);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Throwable th) {
            C16489af.m112967b("View", th.getMessage());
            return null;
        }
    }

    @Override // com.mbridge.msdk.widget.MBImageView, android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        Bitmap bitmapM116028a;
        try {
            if (getDrawable() == null) {
                return;
            }
            try {
                Drawable drawable = getDrawable();
                if (drawable != null && (bitmapM116028a = m116028a(drawable)) != null && !bitmapM116028a.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    this.f127253f = new BitmapShader(bitmapM116028a, tileMode, tileMode);
                    int i3 = this.f127248a;
                    float fMax = 1.0f;
                    if (i3 == 0) {
                        fMax = (this.f127254g * 1.0f) / Math.min(bitmapM116028a.getWidth(), bitmapM116028a.getHeight());
                    } else if (i3 == 1) {
                        fMax = Math.max((getWidth() * 1.0f) / bitmapM116028a.getWidth(), (getHeight() * 1.0f) / bitmapM116028a.getHeight());
                    }
                    this.f127252e.setScale(fMax, fMax);
                    this.f127253f.setLocalMatrix(this.f127252e);
                    this.f127250c.setShader(this.f127253f);
                }
            } catch (Throwable th) {
                C16489af.m112967b("RoundImageView", th.getMessage());
            }
            if (this.f127248a != 1) {
                int i4 = this.f127251d;
                canvas.drawCircle(i4, i4, i4, this.f127250c);
            } else {
                RectF rectF = this.f127255h;
                int i5 = this.f127249b;
                canvas.drawRoundRect(rectF, i5, i5, this.f127250c);
            }
        } catch (Throwable th2) {
            C16489af.m112967b("RoundImageView", th2.getMessage());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        if (this.f127248a == 0) {
            int iMin = Math.min(getMeasuredWidth(), getMeasuredHeight());
            this.f127254g = iMin;
            this.f127251d = iMin / 2;
            setMeasuredDimension(iMin, iMin);
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("state_instance"));
        this.f127248a = bundle.getInt("state_type");
        this.f127249b = bundle.getInt("state_border_radius");
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("state_instance", super.onSaveInstanceState());
        bundle.putInt("state_type", this.f127248a);
        bundle.putInt("state_border_radius", this.f127249b);
        return bundle;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        if (this.f127248a == 1) {
            this.f127255h = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        }
    }

    public void setBorderRadius(int i3) {
        int iM113019a = C16494ak.m113019a(getContext(), i3);
        if (this.f127249b != iM113019a) {
            this.f127249b = iM113019a;
            invalidate();
        }
    }

    public void setType(int i3) {
        if (this.f127248a != i3) {
            this.f127248a = i3;
            if (i3 != 1 && i3 != 0) {
                this.f127248a = 0;
            }
            requestLayout();
        }
    }
}
