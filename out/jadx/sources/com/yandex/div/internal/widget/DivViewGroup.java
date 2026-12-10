package com.yandex.div.internal.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.drive.DriveFile;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b&\u0018\u0000 22\u00020\u0001:\u000234B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00152\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001a\u001a\u00020\u00152\b\u0010\u001c\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u001a\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u001e\u0010\u001fR0\u0010)\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0004\b!\u0010\"\u0012\u0004\b'\u0010(\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b*\u0010$R\u0014\u0010-\u001a\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b,\u0010$R\u0014\u0010/\u001a\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b.\u0010$R\u0014\u00101\u001a\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b0\u0010$¨\u00065"}, m150671d2 = {"Lcom/yandex/div/internal/widget/DivViewGroup;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/View;", "child", "parentWidthMeasureSpec", "parentHeightMeasureSpec", "", "measureChild", "(Landroid/view/View;II)V", "widthUsed", "heightUsed", "measureChildWithMargins", "(Landroid/view/View;IIII)V", "Landroid/view/ViewGroup$LayoutParams;", TtmlNode.TAG_P, "", "checkLayoutParams", "(Landroid/view/ViewGroup$LayoutParams;)Z", "generateLayoutParams", "(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;", "lp", "(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;", "generateDefaultLayoutParams", "()Landroid/view/ViewGroup$LayoutParams;", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getGravity", "()I", "setGravity", "(I)V", "getGravity$annotations", "()V", "gravity", "getHorizontalGravity$div_release", "horizontalGravity", "getVerticalGravity$div_release", "verticalGravity", "getHorizontalPaddings$div_release", "horizontalPaddings", "getVerticalPaddings$div_release", "verticalPaddings", "c", "Companion", "OffsetsHolder", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public abstract class DivViewGroup extends ViewGroup {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int gravity;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u00020\u0004*\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u0004*\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0014\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0015\u0010\u0013¨\u0006\u0016"}, m150671d2 = {"Lcom/yandex/div/internal/widget/DivViewGroup$Companion;", "", "<init>", "()V", "", "parentMeasureSpec", "padding", "childDimension", "minSize", "maxSize", "a", "(IIIII)I", "e", "(I)I", "f", "", "freeSpace", "childCount", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(FI)F", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:14:0x002f  */
        /* JADX WARN: Code duplicated, block: B:15:0x0031  */
        /* JADX WARN: Code duplicated, block: B:39:0x0069  */
        /* JADX WARN: Code duplicated, block: B:9:0x0024 A[PHI: r10
          0x0024: PHI (r10v8 'childDimension' int) = (r10v0 'childDimension' int), (r10v0 'childDimension' int), (r10v10 'childDimension' int), (r10v0 'childDimension' int) binds: [B:30:0x0052, B:20:0x0042, B:11:0x0029, B:8:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX INFO: renamed from: a */
        public final int m123710a(int parentMeasureSpec, int padding, int childDimension, int minSize, int maxSize) {
            int mode = View.MeasureSpec.getMode(parentMeasureSpec);
            int size = View.MeasureSpec.getSize(parentMeasureSpec) - padding;
            int i3 = 0;
            int iMax = Math.max(0, size);
            if (mode != Integer.MIN_VALUE) {
                if (mode != 0) {
                    if (mode == 1073741824) {
                        if (childDimension < 0 || childDimension > Integer.MAX_VALUE) {
                            if (childDimension == -1) {
                                childDimension = iMax;
                            } else {
                                if (childDimension == -2) {
                                    if (maxSize == Integer.MAX_VALUE) {
                                        childDimension = iMax;
                                    } else {
                                        childDimension = maxSize;
                                    }
                                } else if (childDimension == -3) {
                                    childDimension = Math.min(Math.max(iMax, minSize), maxSize);
                                }
                                i3 = Integer.MIN_VALUE;
                            }
                        }
                        i3 = 1073741824;
                    }
                    childDimension = 0;
                } else if (childDimension < 0 || childDimension > Integer.MAX_VALUE) {
                    if (childDimension != -1) {
                        if (childDimension != -2 && childDimension != -3) {
                            childDimension = 0;
                        } else if (maxSize != Integer.MAX_VALUE) {
                            childDimension = maxSize;
                            i3 = Integer.MIN_VALUE;
                        }
                    }
                    childDimension = iMax;
                } else {
                    i3 = 1073741824;
                }
            } else if (childDimension < 0 || childDimension > Integer.MAX_VALUE) {
                if (childDimension == -1) {
                    childDimension = iMax;
                } else if (childDimension == -2) {
                    if (maxSize == Integer.MAX_VALUE) {
                        childDimension = iMax;
                    } else {
                        childDimension = maxSize;
                    }
                } else if (childDimension == -3) {
                    childDimension = Math.min(Math.max(iMax, minSize), maxSize);
                } else {
                    childDimension = 0;
                }
                i3 = Integer.MIN_VALUE;
            } else {
                i3 = 1073741824;
            }
            return View.MeasureSpec.makeMeasureSpec(childDimension, i3);
        }

        /* JADX INFO: renamed from: b */
        public final float m123711b(float freeSpace, int childCount) {
            return freeSpace / (childCount * 2);
        }

        /* JADX INFO: renamed from: c */
        public final float m123712c(float freeSpace, int childCount) {
            if (childCount == 1) {
                return 0.0f;
            }
            return freeSpace / (childCount - 1);
        }

        /* JADX INFO: renamed from: d */
        public final float m123713d(float freeSpace, int childCount) {
            return freeSpace / (childCount + 1);
        }

        /* JADX INFO: renamed from: e */
        public final int m123714e(int i3) {
            return i3 & 125829127;
        }

        /* JADX INFO: renamed from: f */
        public final int m123715f(int i3) {
            return i3 & 1879048304;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0080\u0004\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u000f\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m150671d2 = {"Lcom/yandex/div/internal/widget/DivViewGroup$OffsetsHolder;", "", "", "firstChildOffset", "spaceBetweenChildren", "", "edgeDividerOffset", "<init>", "(Lcom/yandex/div/internal/widget/DivViewGroup;FFI)V", "freeSpace", "gravity", "childCount", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(FII)V", "a", "F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()F", "setFirstChildOffset", "(F)V", "c", "setSpaceBetweenChildren", "I", "()I", "setEdgeDividerOffset", "(I)V", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public final class OffsetsHolder {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private float firstChildOffset;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private float spaceBetweenChildren;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private int edgeDividerOffset;

        public OffsetsHolder(float f3, float f4, int i3) {
            this.firstChildOffset = f3;
            this.spaceBetweenChildren = f4;
            this.edgeDividerOffset = i3;
        }

        public /* synthetic */ OffsetsHolder(DivViewGroup divViewGroup, float f3, float f4, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? 0.0f : f3, (i4 & 2) != 0 ? 0.0f : f4, (i4 & 4) != 0 ? 0 : i3);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getEdgeDividerOffset() {
            return this.edgeDividerOffset;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final float getFirstChildOffset() {
            return this.firstChildOffset;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final float getSpaceBetweenChildren() {
            return this.spaceBetweenChildren;
        }

        /* JADX INFO: renamed from: d */
        public final void m123719d(float freeSpace, int gravity, int childCount) {
            this.firstChildOffset = 0.0f;
            this.spaceBetweenChildren = 0.0f;
            this.edgeDividerOffset = 0;
            switch (gravity) {
                case 1:
                case 16:
                    this.firstChildOffset = freeSpace / 2;
                    return;
                case 3:
                case 48:
                    return;
                case 5:
                case 80:
                    this.firstChildOffset = freeSpace;
                    return;
                case 16777216:
                case DriveFile.MODE_READ_ONLY /* 268435456 */:
                    float fM123711b = DivViewGroup.INSTANCE.m123711b(freeSpace, childCount);
                    this.firstChildOffset = fM123711b;
                    float f3 = 2;
                    this.spaceBetweenChildren = fM123711b * f3;
                    this.edgeDividerOffset = (int) (fM123711b / f3);
                    return;
                case 33554432:
                case DriveFile.MODE_WRITE_ONLY /* 536870912 */:
                    this.spaceBetweenChildren = DivViewGroup.INSTANCE.m123712c(freeSpace, childCount);
                    return;
                case 67108864:
                case 1073741824:
                    float fM123713d = DivViewGroup.INSTANCE.m123713d(freeSpace, childCount);
                    this.firstChildOffset = fM123713d;
                    this.spaceBetweenChildren = fM123713d;
                    this.edgeDividerOffset = (int) (fM123713d / 2);
                    return;
                default:
                    throw new IllegalStateException("Invalid gravity is set: " + gravity);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DivViewGroup(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        this.gravity = 8388659;
        setClipToPadding(false);
    }

    public /* synthetic */ DivViewGroup(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i3);
    }

    public static /* synthetic */ void getGravity$annotations() {
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams p2) {
        return p2 instanceof DivLayoutParams;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new DivLayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attrs) {
        return new DivLayoutParams(getContext(), attrs);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams lp) {
        if (lp instanceof DivLayoutParams) {
            return new DivLayoutParams((DivLayoutParams) lp);
        }
        return lp instanceof ViewGroup.MarginLayoutParams ? new DivLayoutParams((ViewGroup.MarginLayoutParams) lp) : new DivLayoutParams(lp);
    }

    public final int getGravity() {
        return this.gravity;
    }

    public final int getHorizontalGravity$div_release() {
        return INSTANCE.m123714e(this.gravity);
    }

    public final int getHorizontalPaddings$div_release() {
        return getPaddingLeft() + getPaddingRight();
    }

    public final int getVerticalGravity$div_release() {
        return INSTANCE.m123715f(this.gravity);
    }

    public final int getVerticalPaddings$div_release() {
        return getPaddingTop() + getPaddingBottom();
    }

    @Override // android.view.ViewGroup
    protected void measureChild(View child, int parentWidthMeasureSpec, int parentHeightMeasureSpec) {
        Intrinsics.m151744j(child, "child");
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
        DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
        Companion companion = INSTANCE;
        child.measure(companion.m123710a(parentWidthMeasureSpec, getHorizontalPaddings$div_release(), ((ViewGroup.MarginLayoutParams) divLayoutParams).width, child.getMinimumWidth(), divLayoutParams.getMaxWidth()), companion.m123710a(parentHeightMeasureSpec, getVerticalPaddings$div_release(), ((ViewGroup.MarginLayoutParams) divLayoutParams).height, child.getMinimumHeight(), divLayoutParams.getMaxHeight()));
    }

    @Override // android.view.ViewGroup
    protected void measureChildWithMargins(View child, int parentWidthMeasureSpec, int widthUsed, int parentHeightMeasureSpec, int heightUsed) {
        Intrinsics.m151744j(child, "child");
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
        DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
        Companion companion = INSTANCE;
        child.measure(companion.m123710a(parentWidthMeasureSpec, getHorizontalPaddings$div_release() + divLayoutParams.m123694c() + widthUsed, ((ViewGroup.MarginLayoutParams) divLayoutParams).width, child.getMinimumWidth(), divLayoutParams.getMaxWidth()), companion.m123710a(parentHeightMeasureSpec, getVerticalPaddings$div_release() + divLayoutParams.m123699h() + heightUsed, ((ViewGroup.MarginLayoutParams) divLayoutParams).height, child.getMinimumHeight(), divLayoutParams.getMaxHeight()));
    }

    public final void setGravity(int i3) {
        if (this.gravity == i3) {
            return;
        }
        Companion companion = INSTANCE;
        if (companion.m123714e(i3) == 0) {
            i3 |= 8388611;
        }
        if (companion.m123715f(i3) == 0) {
            i3 |= 48;
        }
        this.gravity = i3;
        requestLayout();
    }
}
