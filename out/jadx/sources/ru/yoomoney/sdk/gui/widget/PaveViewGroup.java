package ru.yoomoney.sdk.gui.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MarginLayoutParamsCompat;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u001b\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/PaveViewGroup;", "Landroid/view/ViewGroup;", "", "size", C14170v8.a.f104004s, "childrenEdge", "a", "(III)I", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "", "sizeChanged", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "onLayout", "(ZIIII)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getChildSpace", "()I", "setChildSpace", "(I)V", "childSpace", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PaveViewGroup extends ViewGroup {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int childSpace;

    /* JADX INFO: renamed from: a */
    private final int m166325a(int size, int mode, int childrenEdge) {
        if (mode != Integer.MIN_VALUE) {
            return mode != 1073741824 ? childrenEdge : size;
        }
        return Math.min(childrenEdge, size);
    }

    public final int getChildSpace() {
        return this.childSpace;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean sizeChanged, int left, int top, int right, int bottom) {
        int iM27760a;
        int iM27761b;
        if (getChildCount() == 0) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int i3 = (right - left) - paddingRight;
        int childCount = getChildCount();
        int measuredWidth = paddingLeft;
        int i4 = paddingTop;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    iM27761b = MarginLayoutParamsCompat.m27761b(marginLayoutParams);
                    iM27760a = MarginLayoutParamsCompat.m27760a(marginLayoutParams);
                } else {
                    iM27760a = 0;
                    iM27761b = 0;
                }
                if (measuredWidth + iM27761b + childAt.getMeasuredWidth() > i3) {
                    i4 = this.childSpace + paddingTop;
                    measuredWidth = paddingLeft;
                }
                int i6 = measuredWidth + iM27761b;
                int measuredWidth2 = childAt.getMeasuredWidth() + i6;
                int measuredHeight = childAt.getMeasuredHeight() + i4;
                childAt.layout(i6, i4, measuredWidth2, measuredHeight);
                measuredWidth += iM27761b + iM27760a + childAt.getMeasuredWidth() + this.childSpace;
                paddingTop = measuredHeight;
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i3;
        int i4;
        int paddingLeft;
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        int i5 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size : Integer.MAX_VALUE;
        int paddingLeft2 = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = i5 - getPaddingRight();
        int i6 = paddingTop;
        int i7 = 0;
        int i8 = 0;
        for (int childCount = getChildCount(); i7 < childCount; childCount = childCount) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, widthMeasureSpec, heightMeasureSpec);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i3 = marginLayoutParams.leftMargin;
                    i4 = marginLayoutParams.rightMargin;
                } else {
                    i3 = 0;
                    i4 = 0;
                }
                int i9 = paddingLeft2;
                if (paddingLeft2 + i3 + childAt.getMeasuredWidth() > paddingRight) {
                    paddingLeft = getPaddingLeft();
                    i6 = this.childSpace + paddingTop;
                } else {
                    paddingLeft = i9;
                }
                int measuredWidth = paddingLeft + i3 + childAt.getMeasuredWidth();
                int measuredHeight = i6 + childAt.getMeasuredHeight();
                if (measuredWidth > i8) {
                    i8 = measuredWidth;
                }
                paddingLeft2 = paddingLeft + i3 + i4 + childAt.getMeasuredWidth() + this.childSpace;
                if (i7 == getChildCount() - 1) {
                    i8 += i4;
                }
                paddingTop = measuredHeight;
            }
            i7++;
        }
        setMeasuredDimension(m166325a(size, mode, i8 + getPaddingRight()), m166325a(size2, mode2, paddingTop + getPaddingBottom()));
    }

    public final void setChildSpace(int i3) {
        this.childSpace = i3;
    }
}
