package com.yandex.div.internal.widget.slider;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.internal.widget.slider.shapes.TextDrawable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\b\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u0013\u001a\u00020\u00052\b\b\u0001\u0010\u0014\u001a\u00020\u0005¢\u0006\u0004\b\u0015\u0010\u0016J9\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0018\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010\t\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001fR\u0016\u0010\n\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001fR\u0014\u0010\"\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, m150671d2 = {"Lcom/yandex/div/internal/widget/slider/SliderDrawDelegate;", "", "<init>", "()V", "Landroid/graphics/drawable/Drawable;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/graphics/drawable/Drawable;)I", "a", "viewportWidth", "viewportHeight", "", "h", "(II)V", "Landroid/graphics/Canvas;", "canvas", "drawable", "c", "(Landroid/graphics/Canvas;Landroid/graphics/drawable/Drawable;)V", "from", "to", "f", "(Landroid/graphics/Canvas;Landroid/graphics/drawable/Drawable;II)V", C14170v8.h.f104147L, "value", "Lcom/yandex/div/internal/widget/slider/shapes/TextDrawable;", "textDrawable", "e", "(Landroid/graphics/Canvas;ILandroid/graphics/drawable/Drawable;ILcom/yandex/div/internal/widget/slider/shapes/TextDrawable;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/graphics/Canvas;Landroid/graphics/drawable/Drawable;I)V", "I", "g", "()I", "centerY", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class SliderDrawDelegate {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int viewportWidth;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int viewportHeight;

    /* JADX INFO: renamed from: a */
    private final int m123870a(Drawable drawable) {
        return m123872g() + (drawable.getIntrinsicHeight() / 2);
    }

    /* JADX INFO: renamed from: b */
    private final int m123871b(Drawable drawable) {
        return m123872g() - (drawable.getIntrinsicHeight() / 2);
    }

    /* JADX INFO: renamed from: g */
    private final int m123872g() {
        return this.viewportHeight / 2;
    }

    /* JADX INFO: renamed from: c */
    public final void m123873c(Canvas canvas, Drawable drawable) {
        Intrinsics.m151744j(canvas, "canvas");
        if (drawable == null) {
            return;
        }
        drawable.setBounds(0, m123871b(drawable), this.viewportWidth, m123870a(drawable));
        drawable.draw(canvas);
    }

    /* JADX INFO: renamed from: d */
    public final void m123874d(Canvas canvas, Drawable drawable, int position) {
        Intrinsics.m151744j(canvas, "canvas");
        if (drawable == null) {
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth() / 2;
        drawable.setBounds(position - intrinsicWidth, m123871b(drawable), position + intrinsicWidth, m123870a(drawable));
        drawable.draw(canvas);
    }

    /* JADX INFO: renamed from: e */
    public final void m123875e(Canvas canvas, int position, Drawable drawable, int value, TextDrawable textDrawable) {
        Intrinsics.m151744j(canvas, "canvas");
        m123874d(canvas, drawable, position);
        if (textDrawable != null) {
            textDrawable.m123960a(String.valueOf(value));
            m123874d(canvas, textDrawable, position);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m123876f(Canvas canvas, Drawable drawable, int from, int to) {
        Intrinsics.m151744j(canvas, "canvas");
        if (drawable == null) {
            return;
        }
        drawable.setBounds(from, m123871b(drawable), to, m123870a(drawable));
        drawable.draw(canvas);
    }

    /* JADX INFO: renamed from: h */
    public final void m123877h(int viewportWidth, int viewportHeight) {
        this.viewportWidth = viewportWidth;
        this.viewportHeight = viewportHeight;
    }
}
