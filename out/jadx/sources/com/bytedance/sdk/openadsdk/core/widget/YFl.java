package com.bytedance.sdk.openadsdk.core.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.NinePatchDrawable;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"AppCompatCustomView"})
public class YFl extends com.bytedance.sdk.openadsdk.core.p176wN.AlY {

    /* JADX INFO: renamed from: Sg */
    private int f67089Sg;
    private int YFl;

    public YFl(Context context) {
        super(context);
        this.YFl = 0;
        this.f67089Sg = 0;
    }

    /* JADX INFO: renamed from: Sg */
    private boolean m59758Sg() {
        if (getDrawable().getClass() != NinePatchDrawable.class) {
            return (getDrawable() instanceof BitmapDrawable) && ((BitmapDrawable) getDrawable()).getBitmap() == null;
        }
        return true;
    }

    private Bitmap YFl(Bitmap bitmap, int i3) {
        Bitmap bitmapCreateBitmap;
        int i4 = i3 * 2;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (height > width) {
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, (height - width) / 2, width, width);
        } else {
            bitmapCreateBitmap = height < width ? Bitmap.createBitmap(bitmap, (width - height) / 2, 0, height, height) : null;
        }
        if (bitmapCreateBitmap != null) {
            bitmap = bitmapCreateBitmap;
        }
        if (bitmap.getWidth() != i4 || bitmap.getHeight() != i4) {
            bitmap = Bitmap.createScaledBitmap(bitmap, i4, i4, true);
        }
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap2);
        Paint paint = getPaint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        canvas.drawARGB(0, 0, 0, 0);
        canvas.drawCircle(bitmap.getWidth() / 2, bitmap.getHeight() / 2, bitmap.getWidth() / 2, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return bitmapCreateBitmap2;
    }

    private boolean YFl() {
        return getDrawable() == null || getWidth() == 0 || getHeight() == 0;
    }

    private Paint getPaint() {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        paint.setDither(true);
        return paint;
    }

    private int getRadius() {
        if (this.YFl == 0) {
            this.YFl = getWidth();
        }
        if (this.f67089Sg == 0) {
            this.f67089Sg = getHeight();
        }
        int i3 = this.YFl;
        int i4 = this.f67089Sg;
        if (i3 >= i4) {
            i3 = i4;
        }
        return i3 / 2;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        Bitmap bitmapCopy;
        Bitmap bitmapYFl;
        if (YFl()) {
            return;
        }
        measure(0, 0);
        if (m59758Sg()) {
            return;
        }
        try {
            bitmapCopy = ((BitmapDrawable) getDrawable()).getBitmap().copy(Bitmap.Config.ARGB_8888, true);
        } catch (Throwable unused) {
            bitmapCopy = null;
        }
        if (bitmapCopy == null) {
            super.onDraw(canvas);
            return;
        }
        int radius = getRadius();
        try {
            bitmapYFl = YFl(bitmapCopy, radius);
        } catch (Throwable unused2) {
            bitmapYFl = null;
        }
        if (bitmapYFl == null) {
            super.onDraw(canvas);
        } else {
            canvas.drawBitmap(bitmapYFl, (this.YFl / 2) - radius, (this.f67089Sg / 2) - radius, (Paint) null);
        }
    }
}
