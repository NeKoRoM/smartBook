package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes6.dex */
final class PicassoDrawable extends BitmapDrawable {

    /* JADX INFO: renamed from: h */
    private static final Paint f131060h = new Paint();

    /* JADX INFO: renamed from: a */
    private final boolean f131061a;

    /* JADX INFO: renamed from: b */
    private final float f131062b;

    /* JADX INFO: renamed from: c */
    private final Picasso.LoadedFrom f131063c;

    /* JADX INFO: renamed from: d */
    Drawable f131064d;

    /* JADX INFO: renamed from: e */
    long f131065e;

    /* JADX INFO: renamed from: f */
    boolean f131066f;

    /* JADX INFO: renamed from: g */
    int f131067g;

    PicassoDrawable(Context context, Bitmap bitmap, Drawable drawable, Picasso.LoadedFrom loadedFrom, boolean z2, boolean z3) {
        super(context.getResources(), bitmap);
        this.f131067g = 255;
        this.f131061a = z3;
        this.f131062b = context.getResources().getDisplayMetrics().density;
        this.f131063c = loadedFrom;
        if (loadedFrom == Picasso.LoadedFrom.MEMORY || z2) {
            return;
        }
        this.f131064d = drawable;
        this.f131066f = true;
        this.f131065e = SystemClock.uptimeMillis();
    }

    /* JADX INFO: renamed from: a */
    private void m119608a(Canvas canvas) {
        Paint paint = f131060h;
        paint.setColor(-1);
        canvas.drawPath(m119609b(0, 0, (int) (this.f131062b * 16.0f)), paint);
        paint.setColor(this.f131063c.f131054b);
        canvas.drawPath(m119609b(0, 0, (int) (this.f131062b * 15.0f)), paint);
    }

    /* JADX INFO: renamed from: b */
    private static Path m119609b(int i3, int i4, int i5) {
        Path path = new Path();
        float f3 = i3;
        float f4 = i4;
        path.moveTo(f3, f4);
        path.lineTo(i3 + i5, f4);
        path.lineTo(f3, i4 + i5);
        return path;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    static void m119610c(ImageView imageView, Context context, Bitmap bitmap, Picasso.LoadedFrom loadedFrom, boolean z2, boolean z3) {
        Drawable drawable = imageView.getDrawable();
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).stop();
        }
        imageView.setImageDrawable(new PicassoDrawable(context, bitmap, drawable, loadedFrom, z2, z3));
    }

    /* JADX INFO: renamed from: d */
    static void m119611d(ImageView imageView, Drawable drawable) {
        imageView.setImageDrawable(drawable);
        if (imageView.getDrawable() instanceof Animatable) {
            ((Animatable) imageView.getDrawable()).start();
        }
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f131066f) {
            float fUptimeMillis = (SystemClock.uptimeMillis() - this.f131065e) / 200.0f;
            if (fUptimeMillis >= 1.0f) {
                this.f131066f = false;
                this.f131064d = null;
                super.draw(canvas);
            } else {
                Drawable drawable = this.f131064d;
                if (drawable != null) {
                    drawable.draw(canvas);
                }
                super.setAlpha((int) (this.f131067g * fUptimeMillis));
                super.draw(canvas);
                super.setAlpha(this.f131067g);
            }
        } else {
            super.draw(canvas);
        }
        if (this.f131061a) {
            m119608a(canvas);
        }
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f131064d;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        this.f131067g = i3;
        Drawable drawable = this.f131064d;
        if (drawable != null) {
            drawable.setAlpha(i3);
        }
        super.setAlpha(i3);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f131064d;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
        super.setColorFilter(colorFilter);
    }
}
