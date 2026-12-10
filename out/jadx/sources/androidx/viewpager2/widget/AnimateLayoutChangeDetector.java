package androidx.viewpager2.widget;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes14.dex */
final class AnimateLayoutChangeDetector {

    /* JADX INFO: renamed from: b */
    private static final ViewGroup.MarginLayoutParams f48227b;

    /* JADX INFO: renamed from: a */
    private LinearLayoutManager f48228a;

    static {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        f48227b = marginLayoutParams;
        marginLayoutParams.setMargins(0, 0, 0, 0);
    }

    AnimateLayoutChangeDetector(LinearLayoutManager linearLayoutManager) {
        this.f48228a = linearLayoutManager;
    }

    /* JADX INFO: renamed from: a */
    private boolean m41359a() {
        int top;
        int i3;
        int bottom;
        int i4;
        int childCount = this.f48228a.getChildCount();
        if (childCount == 0) {
            return true;
        }
        boolean z2 = this.f48228a.getOrientation() == 0;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, childCount, 2);
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = this.f48228a.getChildAt(i5);
            if (childAt == null) {
                throw new IllegalStateException("null view contained in the view hierarchy");
            }
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f48227b;
            int[] iArr2 = iArr[i5];
            if (z2) {
                top = childAt.getLeft();
                i3 = marginLayoutParams.leftMargin;
            } else {
                top = childAt.getTop();
                i3 = marginLayoutParams.topMargin;
            }
            iArr2[0] = top - i3;
            int[] iArr3 = iArr[i5];
            if (z2) {
                bottom = childAt.getRight();
                i4 = marginLayoutParams.rightMargin;
            } else {
                bottom = childAt.getBottom();
                i4 = marginLayoutParams.bottomMargin;
            }
            iArr3[1] = bottom + i4;
        }
        Arrays.sort(iArr, new Comparator<int[]>() { // from class: androidx.viewpager2.widget.AnimateLayoutChangeDetector.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(int[] iArr4, int[] iArr5) {
                return iArr4[0] - iArr5[0];
            }
        });
        for (int i6 = 1; i6 < childCount; i6++) {
            if (iArr[i6 - 1][1] != iArr[i6][0]) {
                return false;
            }
        }
        int[] iArr4 = iArr[0];
        int i7 = iArr4[1];
        int i8 = iArr4[0];
        return i8 <= 0 && iArr[childCount - 1][1] >= i7 - i8;
    }

    /* JADX INFO: renamed from: b */
    private boolean m41360b() {
        int childCount = this.f48228a.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            if (m41361c(this.f48228a.getChildAt(i3))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m41361c(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
            if (layoutTransition != null && layoutTransition.isChangingLayout()) {
                return true;
            }
            int childCount = viewGroup.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (m41361c(viewGroup.getChildAt(i3))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    boolean m41362d() {
        return (!m41359a() || this.f48228a.getChildCount() <= 1) && m41360b();
    }
}
