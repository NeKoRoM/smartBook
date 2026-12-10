package ru.yoomoney.sdk.gui.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.LayerDrawable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.gui.utils.extensions.NumberExtensionsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R*\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d¨\u0006!"}, m150671d2 = {"Lru/yoomoney/sdk/gui/drawable/BadgeDrawable;", "Landroid/graphics/drawable/LayerDrawable;", "Landroid/graphics/Rect;", "textBounds", "Landroid/graphics/RectF;", "a", "(Landroid/graphics/Rect;)Landroid/graphics/RectF;", "", "text", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Landroid/graphics/Rect;", "Landroid/graphics/Canvas;", "canvas", "", "draw", "(Landroid/graphics/Canvas;)V", "", "I", "badgeSize", "c", "textPadding", "count", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getCount", "()I", "setCount", "(I)V", "Landroid/graphics/Paint;", "f", "Landroid/graphics/Paint;", "backgroundPaint", "g", "textPaint", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class BadgeDrawable extends LayerDrawable {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int badgeSize;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int textPadding;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int count;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Paint backgroundPaint;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Paint textPaint;

    /* JADX INFO: renamed from: a */
    private final RectF m166199a(Rect textBounds) {
        float fM166266a = NumberExtensionsKt.m166266a(this.badgeSize);
        Rect bounds = getBounds();
        Intrinsics.m151743i(bounds, "bounds");
        float f3 = bounds.right;
        float f4 = bounds.top;
        float fM166266a2 = NumberExtensionsKt.m166266a(textBounds.width());
        return new RectF(f3 - Math.max(fM166266a2 - this.textPadding, fM166266a), f4 - fM166266a, f3 + Math.max(fM166266a2 + this.textPadding, fM166266a), bounds.top + fM166266a);
    }

    /* JADX INFO: renamed from: b */
    private final Rect m166200b(String text) {
        Rect rect = new Rect();
        this.textPaint.getTextBounds(text, 0, text.length(), rect);
        return rect;
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.m151744j(canvas, "canvas");
        super.draw(canvas);
        int i3 = this.count;
        if (i3 == 0) {
            return;
        }
        String strValueOf = String.valueOf(i3);
        Rect rectM166200b = m166200b(strValueOf);
        RectF rectFM166199a = m166199a(rectM166200b);
        float fM166266a = NumberExtensionsKt.m166266a(rectFM166199a.height());
        canvas.drawRoundRect(rectFM166199a, fM166266a, fM166266a, this.backgroundPaint);
        canvas.drawText(strValueOf, rectFM166199a.centerX(), rectFM166199a.centerY() + NumberExtensionsKt.m166267b(rectM166200b.height()), this.textPaint);
    }
}
