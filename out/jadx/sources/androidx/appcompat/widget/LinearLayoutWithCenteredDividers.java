package androidx.appcompat.widget;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001J7\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000e\u0010\r¨\u0006\u000f"}, m150671d2 = {"Landroidx/appcompat/widget/LinearLayoutWithCenteredDividers;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "Landroid/graphics/Canvas;", "canvas", "", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "", "i", "(Landroid/graphics/Canvas;IIII)V", "drawHorizontalDivider", "(Landroid/graphics/Canvas;I)V", "drawVerticalDivider", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class LinearLayoutWithCenteredDividers extends LinearLayoutCompat {
    /* JADX INFO: renamed from: i */
    private final void m1624i(Canvas canvas, int left, int top, int right, int bottom) {
        Drawable dividerDrawable = getDividerDrawable();
        float f3 = (left + right) / 2.0f;
        float f4 = (top + bottom) / 2.0f;
        float intrinsicWidth = dividerDrawable.getIntrinsicWidth() / 2.0f;
        float intrinsicHeight = dividerDrawable.getIntrinsicHeight() / 2.0f;
        dividerDrawable.setBounds((int) (f3 - intrinsicWidth), (int) (f4 - intrinsicHeight), (int) (f3 + intrinsicWidth), (int) (f4 + intrinsicHeight));
        dividerDrawable.draw(canvas);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    protected void drawHorizontalDivider(Canvas canvas, int top) {
        Intrinsics.m151744j(canvas, "canvas");
        m1624i(canvas, getPaddingLeft() + getDividerPadding(), top, (getWidth() - getPaddingRight()) - getDividerPadding(), top + getDividerDrawable().getIntrinsicHeight());
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    protected void drawVerticalDivider(Canvas canvas, int left) {
        Intrinsics.m151744j(canvas, "canvas");
        m1624i(canvas, left, getPaddingTop() + getDividerPadding(), left + getDividerDrawable().getIntrinsicWidth(), (getHeight() - getPaddingBottom()) - getDividerPadding());
    }
}
