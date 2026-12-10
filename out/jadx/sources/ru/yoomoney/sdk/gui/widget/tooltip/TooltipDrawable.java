package ru.yoomoney.sdk.gui.widget.tooltip;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B9\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010!R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!R\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010!R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010.\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010+R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/tooltip/TooltipDrawable;", "Landroid/graphics/drawable/Drawable;", "", "foregroundColor", "gravity", "", "arrowHeight", "arrowWidth", "arrowOffset", "cornerRadius", "<init>", "(IIFFFF)V", "Landroid/graphics/Canvas;", "canvas", "", "draw", "(Landroid/graphics/Canvas;)V", "alpha", "setAlpha", "(I)V", "getOpacity", "()I", "Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "Landroid/graphics/Rect;", "bounds", "onBoundsChange", "(Landroid/graphics/Rect;)V", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "Landroid/graphics/Paint;", "f", "Landroid/graphics/Paint;", "paint", "Landroid/graphics/RectF;", "g", "Landroid/graphics/RectF;", "rect1", "h", "rect2", "Landroid/graphics/Path;", "i", "Landroid/graphics/Path;", "path", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class TooltipDrawable extends Drawable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int gravity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final float arrowHeight;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final float arrowWidth;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final float arrowOffset;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final float cornerRadius;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Paint paint;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private RectF rect1;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private RectF rect2;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Path path;

    public TooltipDrawable(int i3, int i4, float f3, float f4, float f5, float f6) {
        this.gravity = i4;
        this.arrowHeight = f3;
        this.arrowWidth = f4;
        this.arrowOffset = f5;
        this.cornerRadius = f6;
        Paint paint = new Paint(1);
        paint.setColor(i3);
        this.paint = paint;
        paint.setColor(i3);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.m151744j(canvas, "canvas");
        RectF rectF = this.rect1;
        if (rectF != null) {
            float f3 = this.cornerRadius;
            canvas.drawRoundRect(rectF, f3, f3, this.paint);
        }
        Path path = this.path;
        if (path != null) {
            canvas.drawPath(path, this.paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        Intrinsics.m151744j(bounds, "bounds");
        super.onBoundsChange(bounds);
        int i3 = this.gravity;
        if (i3 == 48) {
            this.rect1 = new RectF(bounds.left, bounds.top, bounds.right, bounds.bottom - this.arrowHeight);
            Path path = new Path();
            path.moveTo((bounds.centerX() + this.arrowOffset) - (this.arrowWidth / 2.0f), bounds.bottom - this.arrowHeight);
            path.lineTo(bounds.centerX() + this.arrowOffset, bounds.bottom);
            path.lineTo(bounds.centerX() + this.arrowOffset + (this.arrowWidth / 2.0f), bounds.bottom - this.arrowHeight);
            path.lineTo((bounds.centerX() + this.arrowOffset) - (this.arrowWidth / 2.0f), bounds.bottom - this.arrowHeight);
            path.close();
            this.path = path;
            this.rect2 = new RectF((bounds.centerX() + this.arrowOffset) - (this.arrowWidth / 2.0f), bounds.bottom - this.arrowHeight, bounds.centerX() + this.arrowOffset + (this.arrowWidth / 2.0f), bounds.bottom);
            return;
        }
        if (i3 != 80) {
            return;
        }
        this.rect1 = new RectF(bounds.left, bounds.top + this.arrowHeight, bounds.right, bounds.bottom);
        Path path2 = new Path();
        path2.moveTo((bounds.centerX() + this.arrowOffset) - (this.arrowWidth / 2.0f), bounds.top + this.arrowHeight);
        path2.lineTo(bounds.centerX() + this.arrowOffset, bounds.top);
        path2.lineTo(bounds.centerX() + this.arrowOffset + (this.arrowWidth / 2.0f), bounds.top + this.arrowHeight);
        path2.lineTo((bounds.centerX() + this.arrowOffset) - (this.arrowWidth / 2.0f), bounds.top + this.arrowHeight);
        path2.close();
        this.path = path2;
        this.rect2 = new RectF((bounds.centerX() + this.arrowOffset) - (this.arrowWidth / 2.0f), bounds.top, bounds.centerX() + this.arrowOffset + (this.arrowWidth / 2.0f), bounds.top + this.arrowHeight);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.paint.setAlpha(alpha);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.paint.setColorFilter(colorFilter);
    }
}
