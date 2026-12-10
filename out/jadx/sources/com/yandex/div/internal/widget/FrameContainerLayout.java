package com.yandex.div.internal.widget;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.widget.AspectView;
import com.yandex.div.core.widget.ViewsKt;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.properties.ReadWriteProperty;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010#\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0017\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\u0016\u001a\u00020\f2\u0006\u0010!\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\"J#\u0010\u0017\u001a\u00020\u0013*\u00020#2\u0006\u0010$\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010&J\u001b\u0010'\u001a\u00020\u0013*\u00020#2\u0006\u0010$\u001a\u00020\u0013H\u0002¢\u0006\u0004\b'\u0010(J\u001b\u0010)\u001a\u00020\u0013*\u00020#2\u0006\u0010%\u001a\u00020\u0013H\u0002¢\u0006\u0004\b)\u0010(J\u0017\u0010+\u001a\u00020\f2\u0006\u0010*\u001a\u00020\u0007H\u0002¢\u0006\u0004\b+\u0010\u000eJ\u0017\u0010-\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u0007H\u0002¢\u0006\u0004\b-\u0010\u000eJ\u001f\u0010.\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b.\u0010\u0012J'\u0010\u0015\u001a\u00020\f2\u0006\u0010!\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010/J\u0017\u00100\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b0\u00101J'\u00103\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u0007H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b5\u00106J\u001f\u00107\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b7\u0010\u0012J'\u00108\u001a\u00020\f2\u0006\u0010!\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b8\u0010\"J'\u00109\u001a\u00020\f2\u0006\u0010!\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b9\u0010\"J/\u0010>\u001a\u00020\f2\u0006\u0010:\u001a\u00020\u00072\u0006\u0010;\u001a\u00020\u00072\u0006\u0010<\u001a\u00020\u00072\u0006\u0010=\u001a\u00020\u0007H\u0002¢\u0006\u0004\b>\u0010?R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR(\u0010K\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\bD\u0010E\u0012\u0004\bI\u0010J\u001a\u0004\bF\u0010\u001c\"\u0004\bG\u0010HR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020 0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020 0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010NR\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020 0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010NR\u0016\u0010V\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010W\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010UR\u0016\u0010X\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010UR\u0016\u0010Y\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010ER\u0016\u0010Z\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010ER+\u0010b\u001a\u00020[2\u0006\u0010\\\u001a\u00020[8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b5\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u0014\u0010e\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bc\u0010dR\u0014\u0010g\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bf\u0010dR\u0014\u0010i\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bh\u0010dR\u0014\u0010k\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bj\u0010dR\u0014\u0010m\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bl\u0010\u001cR\u0014\u0010o\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bn\u0010dR\u0014\u0010q\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bp\u0010d¨\u0006r"}, m150671d2 = {"Lcom/yandex/div/internal/widget/FrameContainerLayout;", "Lcom/yandex/div/internal/widget/DivViewGroup;", "Lcom/yandex/div/core/widget/AspectView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "gravity", "", "setForegroundGravity", "(I)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "", "changed", "l", "t", "r", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "onLayout", "(ZIIII)V", "shouldDelayChildPressedState", "()Z", "Landroid/view/ViewGroup$LayoutParams;", "generateDefaultLayoutParams", "()Landroid/view/ViewGroup$LayoutParams;", "Landroid/view/View;", "child", "(Landroid/view/View;II)V", "Lcom/yandex/div/internal/widget/DivLayoutParams;", "exactWidth", "exactHeight", "(Lcom/yandex/div/internal/widget/DivLayoutParams;ZZ)Z", "s", "(Lcom/yandex/div/internal/widget/DivLayoutParams;Z)Z", CampaignEx.JSON_KEY_AD_Q, "childWidth", "y", "childHeight", "x", CampaignEx.JSON_KEY_AD_K, "(Landroid/view/View;ZZ)V", C13832nb.f102296q, "(I)I", "widthSize", "m", "(III)I", "o", "(I)Z", "w", "v", "u", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", TtmlNode.TAG_P, "(IIII)V", "Landroid/graphics/Rect;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/graphics/Rect;", "foregroundPadding", "f", "Z", "getMeasureAllChildren", "setMeasureAllChildren", "(Z)V", "getMeasureAllChildren$annotations", "()V", "measureAllChildren", "", "g", "Ljava/util/Set;", "measuredMatchParentChildren", "h", "skippedMatchParentChildren", "i", "matchParentChildren", "j", "I", "maxWidth", "maxHeight", "childState", "hasDefinedWidth", "hasDefinedHeight", "", "<set-?>", "Lkotlin/properties/ReadWriteProperty;", "getAspectRatio", "()F", "setAspectRatio", "(F)V", "aspectRatio", "getPaddingLeftWithForeground", "()I", "paddingLeftWithForeground", "getPaddingRightWithForeground", "paddingRightWithForeground", "getPaddingTopWithForeground", "paddingTopWithForeground", "getPaddingBottomWithForeground", "paddingBottomWithForeground", "getUseAspect", "useAspect", "getHorizontalPadding", "horizontalPadding", "getVerticalPadding", "verticalPadding", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class FrameContainerLayout extends DivViewGroup implements AspectView {

    /* JADX INFO: renamed from: p */
    static final /* synthetic */ KProperty[] f135885p = {Reflection.m151771f(new MutablePropertyReference1Impl(FrameContainerLayout.class, "aspectRatio", "getAspectRatio()F", 0))};

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Rect foregroundPadding;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean measureAllChildren;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Set measuredMatchParentChildren;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Set skippedMatchParentChildren;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Set matchParentChildren;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int maxWidth;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private int maxHeight;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private int childState;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private boolean hasDefinedWidth;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private boolean hasDefinedHeight;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final ReadWriteProperty aspectRatio;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameContainerLayout(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        this.foregroundPadding = new Rect();
        this.measuredMatchParentChildren = new LinkedHashSet();
        this.skippedMatchParentChildren = new LinkedHashSet();
        this.matchParentChildren = new LinkedHashSet();
        this.aspectRatio = AspectView.INSTANCE.m122577a();
    }

    public /* synthetic */ FrameContainerLayout(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i3);
    }

    private final int getHorizontalPadding() {
        return getPaddingLeftWithForeground() + getPaddingRightWithForeground();
    }

    public static /* synthetic */ void getMeasureAllChildren$annotations() {
    }

    private final int getPaddingBottomWithForeground() {
        return Math.max(getPaddingBottom(), this.foregroundPadding.bottom);
    }

    private final int getPaddingLeftWithForeground() {
        return Math.max(getPaddingLeft(), this.foregroundPadding.left);
    }

    private final int getPaddingRightWithForeground() {
        return Math.max(getPaddingRight(), this.foregroundPadding.right);
    }

    private final int getPaddingTopWithForeground() {
        return Math.max(getPaddingTop(), this.foregroundPadding.top);
    }

    private final boolean getUseAspect() {
        return !(getAspectRatio() == 0.0f);
    }

    private final int getVerticalPadding() {
        return getPaddingTopWithForeground() + getPaddingBottomWithForeground();
    }

    /* JADX INFO: renamed from: k */
    private final void m123732k(int widthMeasureSpec, int heightMeasureSpec) {
        if (this.matchParentChildren.isEmpty()) {
            return;
        }
        boolean zM122728e = ViewsKt.m122728e(widthMeasureSpec);
        boolean zM122728e2 = ViewsKt.m122728e(heightMeasureSpec);
        boolean z2 = true;
        this.hasDefinedWidth = zM122728e || this.maxWidth != 0;
        if (!zM122728e2 && !getUseAspect() && this.maxHeight == 0) {
            z2 = false;
        }
        this.hasDefinedHeight = z2;
        if (zM122728e && zM122728e2) {
            return;
        }
        if (this.hasDefinedWidth && z2) {
            Iterator it = this.matchParentChildren.iterator();
            while (it.hasNext()) {
                m123733l((View) it.next(), zM122728e, zM122728e2);
            }
            return;
        }
        for (View view : this.matchParentChildren) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
            DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
            if (this.skippedMatchParentChildren.contains(view) && ((((ViewGroup.MarginLayoutParams) divLayoutParams).width == -1 && !this.hasDefinedWidth) || (((ViewGroup.MarginLayoutParams) divLayoutParams).height == -1 && !this.hasDefinedHeight))) {
                measureChildWithMargins(view, widthMeasureSpec, 0, heightMeasureSpec, 0);
                this.childState = View.combineMeasuredStates(this.childState, view.getMeasuredState());
                this.skippedMatchParentChildren.remove(view);
            }
            if (!this.hasDefinedWidth) {
                m123746y(view.getMeasuredWidth() + divLayoutParams.m123694c());
            }
            if (!this.hasDefinedHeight) {
                m123745x(view.getMeasuredHeight() + divLayoutParams.m123699h());
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private final void m123733l(View child, boolean exactWidth, boolean exactHeight) {
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
        DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
        if (m123740s(divLayoutParams, exactWidth)) {
            m123746y(divLayoutParams.m123694c());
        }
        if (m123738q(divLayoutParams, exactHeight)) {
            m123745x(divLayoutParams.m123699h());
        }
    }

    /* JADX INFO: renamed from: m */
    private final int m123734m(int widthMeasureSpec, int heightMeasureSpec, int widthSize) {
        Drawable foreground;
        if (ViewsKt.m122728e(heightMeasureSpec)) {
            return 0;
        }
        if (m123736o(widthMeasureSpec)) {
            return MathKt.m151831d(widthSize / getAspectRatio());
        }
        int iD = RangesKt.m151903d(this.maxHeight + getVerticalPadding(), getSuggestedMinimumHeight());
        return (Build.VERSION.SDK_INT >= 23 && (foreground = getForeground()) != null) ? RangesKt.m151903d(iD, foreground.getMinimumHeight()) : iD;
    }

    /* JADX INFO: renamed from: n */
    private final int m123735n(int widthMeasureSpec) {
        Drawable foreground;
        if (ViewsKt.m122728e(widthMeasureSpec)) {
            return 0;
        }
        int iD = RangesKt.m151903d(this.maxWidth + getHorizontalPadding(), getSuggestedMinimumWidth());
        return (Build.VERSION.SDK_INT >= 23 && (foreground = getForeground()) != null) ? RangesKt.m151903d(iD, foreground.getMinimumWidth()) : iD;
    }

    /* JADX INFO: renamed from: o */
    private final boolean m123736o(int widthMeasureSpec) {
        return getUseAspect() && !ViewsKt.m122728e(widthMeasureSpec);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0073  */
    /* JADX WARN: Code duplicated, block: B:18:0x0077  */
    /* JADX WARN: Code duplicated, block: B:19:0x007b  */
    /* JADX WARN: Code duplicated, block: B:20:0x0082  */
    /* JADX INFO: renamed from: p */
    private final void m123737p(int left, int top, int right, int bottom) {
        int i3;
        int i4;
        int i5;
        int paddingLeftWithForeground = getPaddingLeftWithForeground();
        int paddingRightWithForeground = (right - left) - getPaddingRightWithForeground();
        int paddingTopWithForeground = getPaddingTopWithForeground();
        int paddingBottomWithForeground = (bottom - top) - getPaddingBottomWithForeground();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View child = getChildAt(i6);
            if (child.getVisibility() != 8) {
                Intrinsics.m151743i(child, "child");
                ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
                Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
                DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
                int measuredWidth = child.getMeasuredWidth();
                int measuredHeight = child.getMeasuredHeight();
                int absoluteGravity = Gravity.getAbsoluteGravity(divLayoutParams.getGravity(), getLayoutDirection());
                int gravity = divLayoutParams.getGravity() & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                int i7 = absoluteGravity & 7;
                if (i7 != 1) {
                    if (i7 != 5) {
                        i3 = ((ViewGroup.MarginLayoutParams) divLayoutParams).leftMargin;
                    } else {
                        i4 = (paddingRightWithForeground - measuredWidth) - ((ViewGroup.MarginLayoutParams) divLayoutParams).rightMargin;
                    }
                    if (gravity != 16) {
                        i5 = paddingTopWithForeground + (((((paddingBottomWithForeground - paddingTopWithForeground) - measuredHeight) + ((ViewGroup.MarginLayoutParams) divLayoutParams).topMargin) - ((ViewGroup.MarginLayoutParams) divLayoutParams).bottomMargin) / 2);
                    } else if (gravity != 80) {
                        i5 = ((ViewGroup.MarginLayoutParams) divLayoutParams).topMargin + paddingTopWithForeground;
                    } else {
                        i5 = (paddingBottomWithForeground - measuredHeight) - ((ViewGroup.MarginLayoutParams) divLayoutParams).bottomMargin;
                    }
                    child.layout(i4, i5, measuredWidth + i4, measuredHeight + i5);
                } else {
                    i3 = ((((paddingRightWithForeground - paddingLeftWithForeground) - measuredWidth) + ((ViewGroup.MarginLayoutParams) divLayoutParams).leftMargin) - ((ViewGroup.MarginLayoutParams) divLayoutParams).rightMargin) / 2;
                }
                i4 = i3 + paddingLeftWithForeground;
                if (gravity != 16) {
                    i5 = paddingTopWithForeground + (((((paddingBottomWithForeground - paddingTopWithForeground) - measuredHeight) + ((ViewGroup.MarginLayoutParams) divLayoutParams).topMargin) - ((ViewGroup.MarginLayoutParams) divLayoutParams).bottomMargin) / 2);
                } else if (gravity != 80) {
                    i5 = ((ViewGroup.MarginLayoutParams) divLayoutParams).topMargin + paddingTopWithForeground;
                } else {
                    i5 = (paddingBottomWithForeground - measuredHeight) - ((ViewGroup.MarginLayoutParams) divLayoutParams).bottomMargin;
                }
                child.layout(i4, i5, measuredWidth + i4, measuredHeight + i5);
            }
        }
    }

    /* JADX INFO: renamed from: q */
    private final boolean m123738q(DivLayoutParams divLayoutParams, boolean z2) {
        return !z2 && ((ViewGroup.MarginLayoutParams) divLayoutParams).height == -1;
    }

    /* JADX INFO: renamed from: r */
    private final boolean m123739r(DivLayoutParams divLayoutParams, boolean z2, boolean z3) {
        return m123740s(divLayoutParams, z2) || m123738q(divLayoutParams, z3);
    }

    /* JADX INFO: renamed from: s */
    private final boolean m123740s(DivLayoutParams divLayoutParams, boolean z2) {
        return !z2 && ((ViewGroup.MarginLayoutParams) divLayoutParams).width == -1;
    }

    /* JADX INFO: renamed from: t */
    private final void m123741t(View child, int widthMeasureSpec, int heightMeasureSpec) {
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
        DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
        boolean zM122728e = ViewsKt.m122728e(widthMeasureSpec);
        boolean zM122728e2 = ViewsKt.m122728e(heightMeasureSpec);
        boolean z2 = ((ViewGroup.MarginLayoutParams) divLayoutParams).width == -1;
        int i3 = ((ViewGroup.MarginLayoutParams) divLayoutParams).height;
        boolean z3 = i3 == -1;
        if (!(zM122728e && zM122728e2) && (!zM122728e2 ? !(!zM122728e ? !(z2 && (z3 || (i3 == -3 && getUseAspect()))) : !z3) : !z2)) {
            if (m123739r(divLayoutParams, zM122728e, zM122728e2)) {
                this.skippedMatchParentChildren.add(child);
                return;
            }
            return;
        }
        measureChildWithMargins(child, widthMeasureSpec, 0, heightMeasureSpec, 0);
        this.childState = View.combineMeasuredStates(this.childState, child.getMeasuredState());
        if (m123739r(divLayoutParams, zM122728e, zM122728e2)) {
            this.measuredMatchParentChildren.add(child);
        }
        if (!zM122728e && !z2) {
            m123746y(child.getMeasuredWidth() + divLayoutParams.m123694c());
        }
        if (zM122728e2 || z3 || getUseAspect()) {
            return;
        }
        m123745x(child.getMeasuredHeight() + divLayoutParams.m123699h());
    }

    /* JADX INFO: renamed from: u */
    private final void m123742u(View child, int widthMeasureSpec, int heightMeasureSpec) {
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
        DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
        int horizontalPadding = getHorizontalPadding() + divLayoutParams.m123694c();
        int verticalPadding = getVerticalPadding() + divLayoutParams.m123699h();
        child.measure((this.hasDefinedWidth && ((ViewGroup.MarginLayoutParams) divLayoutParams).width == -1) ? ViewsKt.m122731h(RangesKt.m151903d(getMeasuredWidth() - horizontalPadding, 0)) : DivViewGroup.INSTANCE.m123710a(widthMeasureSpec, horizontalPadding, ((ViewGroup.MarginLayoutParams) divLayoutParams).width, child.getMinimumWidth(), divLayoutParams.getMaxWidth()), (this.hasDefinedHeight && ((ViewGroup.MarginLayoutParams) divLayoutParams).height == -1) ? ViewsKt.m122731h(RangesKt.m151903d(getMeasuredHeight() - verticalPadding, 0)) : DivViewGroup.INSTANCE.m123710a(heightMeasureSpec, verticalPadding, ((ViewGroup.MarginLayoutParams) divLayoutParams).height, child.getMinimumHeight(), divLayoutParams.getMaxHeight()));
        if (this.skippedMatchParentChildren.contains(child)) {
            this.childState = View.combineMeasuredStates(this.childState, child.getMeasuredState());
        }
    }

    /* JADX INFO: renamed from: v */
    private final void m123743v(View child, int widthMeasureSpec, int heightMeasureSpec) {
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
        if (((ViewGroup.MarginLayoutParams) ((DivLayoutParams) layoutParams)).height == -3) {
            measureChildWithMargins(child, widthMeasureSpec, 0, heightMeasureSpec, 0);
            this.matchParentChildren.remove(child);
        }
    }

    /* JADX INFO: renamed from: w */
    private final void m123744w(int widthMeasureSpec, int heightMeasureSpec) {
        if (m123736o(widthMeasureSpec)) {
            boolean z2 = this.measureAllChildren;
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View child = getChildAt(i3);
                if (z2 || child.getVisibility() != 8) {
                    Intrinsics.m151743i(child, "child");
                    m123743v(child, widthMeasureSpec, heightMeasureSpec);
                }
            }
        }
    }

    /* JADX INFO: renamed from: x */
    private final void m123745x(int childHeight) {
        this.maxHeight = Math.max(this.maxHeight, childHeight);
    }

    /* JADX INFO: renamed from: y */
    private final void m123746y(int childWidth) {
        this.maxWidth = Math.max(this.maxWidth, childWidth);
    }

    @Override // com.yandex.div.internal.widget.DivViewGroup, android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new DivLayoutParams(-1, -1);
    }

    public float getAspectRatio() {
        return ((Number) this.aspectRatio.getValue(this, f135885p[0])).floatValue();
    }

    public final boolean getMeasureAllChildren() {
        return this.measureAllChildren;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l2, int t2, int r2, int b3) {
        m123737p(getLeft(), getTop(), getRight(), getBottom());
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        this.maxWidth = 0;
        this.maxHeight = 0;
        this.childState = 0;
        this.hasDefinedWidth = false;
        this.hasDefinedHeight = false;
        boolean zM122728e = ViewsKt.m122728e(widthMeasureSpec);
        if (getUseAspect()) {
            heightMeasureSpec = !zM122728e ? View.MeasureSpec.makeMeasureSpec(0, 0) : ViewsKt.m122731h(MathKt.m151831d(View.MeasureSpec.getSize(widthMeasureSpec) / getAspectRatio()));
        }
        boolean z2 = this.measureAllChildren;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View child = getChildAt(i3);
            if (z2 || child.getVisibility() != 8) {
                Intrinsics.m151743i(child, "child");
                m123741t(child, widthMeasureSpec, heightMeasureSpec);
            }
        }
        CollectionsKt.m151060E(this.matchParentChildren, this.measuredMatchParentChildren);
        CollectionsKt.m151060E(this.matchParentChildren, this.skippedMatchParentChildren);
        m123732k(widthMeasureSpec, heightMeasureSpec);
        int iResolveSizeAndState = View.resolveSizeAndState(m123735n(widthMeasureSpec), widthMeasureSpec, this.childState);
        int iM123734m = m123734m(widthMeasureSpec, heightMeasureSpec, 16777215 & iResolveSizeAndState);
        if (this.hasDefinedHeight && ViewsKt.m122729f(heightMeasureSpec)) {
            heightMeasureSpec = ViewsKt.m122731h(iM123734m);
            m123744w(widthMeasureSpec, heightMeasureSpec);
        }
        setMeasuredDimension(iResolveSizeAndState, View.resolveSizeAndState(iM123734m, heightMeasureSpec, this.childState << 16));
        Iterator it = this.matchParentChildren.iterator();
        while (it.hasNext()) {
            m123742u((View) it.next(), widthMeasureSpec, heightMeasureSpec);
        }
        this.measuredMatchParentChildren.clear();
        this.skippedMatchParentChildren.clear();
        this.matchParentChildren.clear();
    }

    @Override // com.yandex.div.core.widget.AspectView
    public void setAspectRatio(float f3) {
        this.aspectRatio.setValue(this, f135885p[0], Float.valueOf(f3));
    }

    @Override // android.view.View
    public void setForegroundGravity(int gravity) {
        if (Build.VERSION.SDK_INT < 23 || getForegroundGravity() == gravity) {
            return;
        }
        super.setForegroundGravity(gravity);
        if (getForegroundGravity() != 119 || getForeground() == null) {
            this.foregroundPadding.setEmpty();
        } else {
            getForeground().getPadding(this.foregroundPadding);
        }
        requestLayout();
    }

    public final void setMeasureAllChildren(boolean z2) {
        this.measureAllChildren = z2;
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
