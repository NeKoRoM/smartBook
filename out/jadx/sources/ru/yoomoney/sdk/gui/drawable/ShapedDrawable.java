package ru.yoomoney.sdk.gui.drawable;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\tH\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 H\u0014¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\tH\u0016¢\u0006\u0004\b$\u0010\u0015J\u000f\u0010%\u001a\u00020\tH\u0016¢\u0006\u0004\b%\u0010\u0015R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010&R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010.\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010+R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00104\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00101¨\u00065"}, m150671d2 = {"Lru/yoomoney/sdk/gui/drawable/ShapedDrawable;", "Landroid/graphics/drawable/Drawable;", "source", "Lkotlin/Function1;", "Landroid/graphics/Canvas;", "", "prepareShape", "<init>", "(Landroid/graphics/drawable/Drawable;Lkotlin/jvm/functions/Function1;)V", "", "width", "height", "a", "(II)V", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "alpha", "setAlpha", "(I)V", "getOpacity", "()I", "Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "setBounds", "(IIII)V", "Landroid/graphics/Rect;", "bounds", "onBoundsChange", "(Landroid/graphics/Rect;)V", "getIntrinsicHeight", "getIntrinsicWidth", "Landroid/graphics/drawable/Drawable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function1;", "Landroid/graphics/Bitmap;", "c", "Landroid/graphics/Bitmap;", "buffer", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "shape", "Landroid/graphics/Paint;", "e", "Landroid/graphics/Paint;", "shapePaint", "f", "paint", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ShapedDrawable extends Drawable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Drawable source;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function1 prepareShape;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Bitmap buffer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Bitmap shape;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Paint shapePaint;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Paint paint;

    public ShapedDrawable(Drawable source, Function1 prepareShape) {
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(prepareShape, "prepareShape");
        this.source = source;
        this.prepareShape = prepareShape;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.shapePaint = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        this.paint = paint2;
    }

    /* JADX INFO: renamed from: a */
    private final void m166201a(int width, int height) {
        Bitmap bitmap = this.buffer;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.buffer = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Bitmap bitmap2 = this.shape;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        Bitmap bitmap3 = this.buffer;
        this.shape = bitmap3 != null ? Bitmap.createScaledBitmap(bitmap3, width, height, true) : null;
        Function1 function1 = this.prepareShape;
        Bitmap bitmap4 = this.shape;
        if (bitmap4 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        function1.invoke(new Canvas(bitmap4));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.m151744j(canvas, "canvas");
        Bitmap bitmap = this.buffer;
        if (bitmap != null) {
            Canvas canvas2 = new Canvas(bitmap);
            canvas2.drawColor(0, PorterDuff.Mode.DST_IN);
            this.source.draw(canvas2);
            Bitmap bitmap2 = this.shape;
            if (bitmap2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            canvas2.drawBitmap(bitmap2, 0.0f, 0.0f, this.shapePaint);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.source.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.source.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        Intrinsics.m151744j(bounds, "bounds");
        super.onBoundsChange(bounds);
        m166201a(bounds.width(), bounds.height());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.paint.setAlpha(alpha);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int left, int top, int right, int bottom) {
        super.setBounds(left, top, right, bottom);
        this.source.setBounds(left, top, right, bottom);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.paint.setColorFilter(colorFilter);
    }
}
