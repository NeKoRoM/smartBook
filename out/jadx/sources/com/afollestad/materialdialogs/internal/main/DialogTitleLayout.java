package com.afollestad.materialdialogs.internal.main;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.RestrictTo;
import com.afollestad.materialdialogs.R;
import com.afollestad.materialdialogs.utils.MDUtil;
import com.afollestad.materialdialogs.utils.ViewsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0014\u0010$\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001fR\u0014\u0010&\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001fR\u0014\u0010(\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u001fR\"\u00100\u001a\u00020)8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u00069"}, m150671d2 = {"Lcom/afollestad/materialdialogs/internal/main/DialogTitleLayout;", "Lcom/afollestad/materialdialogs/internal/main/BaseSubLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "onFinishInflate", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "changed", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "onLayout", "(ZIIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "g", "I", "frameMarginVertical", "h", "titleMarginBottom", "i", "frameMarginHorizontal", "j", "iconMargin", CampaignEx.JSON_KEY_AD_K, "iconSize", "Landroid/widget/ImageView;", "l", "Landroid/widget/ImageView;", "getIconView$core", "()Landroid/widget/ImageView;", "setIconView$core", "(Landroid/widget/ImageView;)V", "iconView", "Landroid/widget/TextView;", "m", "Landroid/widget/TextView;", "getTitleView$core", "()Landroid/widget/TextView;", "setTitleView$core", "(Landroid/widget/TextView;)V", "titleView", "core"}, m150672k = 1, m150673mv = {1, 4, 0})
@RestrictTo
public final class DialogTitleLayout extends BaseSubLayout {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final int frameMarginVertical;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final int titleMarginBottom;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final int frameMarginHorizontal;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final int iconMargin;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final int iconSize;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public ImageView iconView;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public TextView titleView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogTitleLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.m151745k(context, "context");
        MDUtil mDUtil = MDUtil.f50860a;
        this.frameMarginVertical = mDUtil.m43543d(this, R.dimen.f50577i);
        this.titleMarginBottom = mDUtil.m43543d(this, R.dimen.f50581m);
        this.frameMarginHorizontal = mDUtil.m43543d(this, R.dimen.f50576h);
        this.iconMargin = mDUtil.m43543d(this, R.dimen.f50584p);
        this.iconSize = mDUtil.m43543d(this, R.dimen.f50585q);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m43504b() {
        ImageView imageView = this.iconView;
        if (imageView == null) {
            Intrinsics.m151734B("iconView");
        }
        if (ViewsKt.m43561c(imageView)) {
            TextView textView = this.titleView;
            if (textView == null) {
                Intrinsics.m151734B("titleView");
            }
            if (ViewsKt.m43561c(textView)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final ImageView getIconView$core() {
        ImageView imageView = this.iconView;
        if (imageView == null) {
            Intrinsics.m151734B("iconView");
        }
        return imageView;
    }

    @NotNull
    public final TextView getTitleView$core() {
        TextView textView = this.titleView;
        if (textView == null) {
            Intrinsics.m151734B("titleView");
        }
        return textView;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.m151745k(canvas, "canvas");
        super.onDraw(canvas);
        if (getDrawDivider()) {
            canvas.drawLine(0.0f, getMeasuredHeight() - getDividerHeight(), getMeasuredWidth(), getMeasuredHeight(), m43488a());
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.f50593h);
        Intrinsics.m151740f(viewFindViewById, "findViewById(R.id.md_icon_title)");
        this.iconView = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.f50594i);
        Intrinsics.m151740f(viewFindViewById2, "findViewById(R.id.md_text_title)");
        this.titleView = (TextView) viewFindViewById2;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        int measuredWidth;
        int measuredWidth2;
        int measuredWidth3;
        int i3;
        if (m43504b()) {
            return;
        }
        int i4 = this.frameMarginVertical;
        int measuredHeight = getMeasuredHeight() - this.titleMarginBottom;
        int i5 = measuredHeight - ((measuredHeight - i4) / 2);
        TextView textView = this.titleView;
        if (textView == null) {
            Intrinsics.m151734B("titleView");
        }
        int measuredHeight2 = textView.getMeasuredHeight() / 2;
        int i6 = i5 - measuredHeight2;
        int i7 = measuredHeight2 + i5;
        MDUtil mDUtil = MDUtil.f50860a;
        TextView textView2 = this.titleView;
        if (textView2 == null) {
            Intrinsics.m151734B("titleView");
        }
        int iM43540a = i7 + mDUtil.m43540a(textView2);
        if (ViewsKt.m43562d(this)) {
            measuredWidth2 = getMeasuredWidth() - this.frameMarginHorizontal;
            TextView textView3 = this.titleView;
            if (textView3 == null) {
                Intrinsics.m151734B("titleView");
            }
            measuredWidth = measuredWidth2 - textView3.getMeasuredWidth();
        } else {
            measuredWidth = this.frameMarginHorizontal;
            TextView textView4 = this.titleView;
            if (textView4 == null) {
                Intrinsics.m151734B("titleView");
            }
            measuredWidth2 = textView4.getMeasuredWidth() + measuredWidth;
        }
        ImageView imageView = this.iconView;
        if (imageView == null) {
            Intrinsics.m151734B("iconView");
        }
        if (ViewsKt.m43563e(imageView)) {
            ImageView imageView2 = this.iconView;
            if (imageView2 == null) {
                Intrinsics.m151734B("iconView");
            }
            int measuredHeight3 = imageView2.getMeasuredHeight() / 2;
            int i8 = i5 - measuredHeight3;
            int i9 = i5 + measuredHeight3;
            if (ViewsKt.m43562d(this)) {
                ImageView imageView3 = this.iconView;
                if (imageView3 == null) {
                    Intrinsics.m151734B("iconView");
                }
                measuredWidth = measuredWidth2 - imageView3.getMeasuredWidth();
                i3 = measuredWidth - this.iconMargin;
                TextView textView5 = this.titleView;
                if (textView5 == null) {
                    Intrinsics.m151734B("titleView");
                }
                measuredWidth3 = i3 - textView5.getMeasuredWidth();
            } else {
                ImageView imageView4 = this.iconView;
                if (imageView4 == null) {
                    Intrinsics.m151734B("iconView");
                }
                measuredWidth2 = imageView4.getMeasuredWidth() + measuredWidth;
                int i10 = this.iconMargin + measuredWidth2;
                TextView textView6 = this.titleView;
                if (textView6 == null) {
                    Intrinsics.m151734B("titleView");
                }
                int measuredWidth4 = textView6.getMeasuredWidth() + i10;
                measuredWidth3 = i10;
                i3 = measuredWidth4;
            }
            ImageView imageView5 = this.iconView;
            if (imageView5 == null) {
                Intrinsics.m151734B("iconView");
            }
            imageView5.layout(measuredWidth, i8, measuredWidth2, i9);
            measuredWidth2 = i3;
            measuredWidth = measuredWidth3;
        }
        TextView textView7 = this.titleView;
        if (textView7 == null) {
            Intrinsics.m151734B("titleView");
        }
        textView7.layout(measuredWidth, i6, measuredWidth2, iM43540a);
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int measuredHeight = 0;
        if (m43504b()) {
            setMeasuredDimension(0, 0);
            return;
        }
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int measuredWidth = size - (this.frameMarginHorizontal * 2);
        ImageView imageView = this.iconView;
        if (imageView == null) {
            Intrinsics.m151734B("iconView");
        }
        if (ViewsKt.m43563e(imageView)) {
            ImageView imageView2 = this.iconView;
            if (imageView2 == null) {
                Intrinsics.m151734B("iconView");
            }
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(this.iconSize, 1073741824), View.MeasureSpec.makeMeasureSpec(this.iconSize, 1073741824));
            ImageView imageView3 = this.iconView;
            if (imageView3 == null) {
                Intrinsics.m151734B("iconView");
            }
            measuredWidth -= imageView3.getMeasuredWidth() + this.iconMargin;
        }
        TextView textView = this.titleView;
        if (textView == null) {
            Intrinsics.m151734B("titleView");
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        ImageView imageView4 = this.iconView;
        if (imageView4 == null) {
            Intrinsics.m151734B("iconView");
        }
        if (ViewsKt.m43563e(imageView4)) {
            ImageView imageView5 = this.iconView;
            if (imageView5 == null) {
                Intrinsics.m151734B("iconView");
            }
            measuredHeight = imageView5.getMeasuredHeight();
        }
        TextView textView2 = this.titleView;
        if (textView2 == null) {
            Intrinsics.m151734B("titleView");
        }
        setMeasuredDimension(size, RangesKt.m151903d(measuredHeight, textView2.getMeasuredHeight()) + this.frameMarginVertical + this.titleMarginBottom);
    }

    public final void setIconView$core(@NotNull ImageView imageView) {
        Intrinsics.m151745k(imageView, "<set-?>");
        this.iconView = imageView;
    }

    public final void setTitleView$core(@NotNull TextView textView) {
        Intrinsics.m151745k(textView, "<set-?>");
        this.titleView = textView;
    }
}
