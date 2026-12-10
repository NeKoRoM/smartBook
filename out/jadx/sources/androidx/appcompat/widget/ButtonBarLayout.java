package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo
public class ButtonBarLayout extends LinearLayout {

    /* JADX INFO: renamed from: b */
    private boolean f3222b;

    /* JADX INFO: renamed from: c */
    private boolean f3223c;

    /* JADX INFO: renamed from: d */
    private int f3224d;

    public ButtonBarLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3224d = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f1938P0);
        ViewCompat.m27954u0(this, context, R.styleable.f1938P0, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        this.f3222b = typedArrayObtainStyledAttributes.getBoolean(R.styleable.f1943Q0, true);
        typedArrayObtainStyledAttributes.recycle();
        if (getOrientation() == 1) {
            setStacked(this.f3222b);
        }
    }

    /* JADX INFO: renamed from: a */
    private int m1555a(int i3) {
        int childCount = getChildCount();
        while (i3 < childCount) {
            if (getChildAt(i3).getVisibility() == 0) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    private boolean m1556b() {
        return this.f3223c;
    }

    private void setStacked(boolean z2) {
        if (this.f3223c != z2) {
            if (!z2 || this.f3222b) {
                this.f3223c = z2;
                setOrientation(z2 ? 1 : 0);
                setGravity(z2 ? 8388613 : 80);
                View viewFindViewById = findViewById(R.id.f1781M);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(z2 ? 8 : 4);
                }
                for (int childCount = getChildCount() - 2; childCount >= 0; childCount--) {
                    bringChildToFront(getChildAt(childCount));
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        int iMakeMeasureSpec;
        boolean z2;
        int size = View.MeasureSpec.getSize(i3);
        int paddingBottom = 0;
        if (this.f3222b) {
            if (size > this.f3224d && m1556b()) {
                setStacked(false);
            }
            this.f3224d = size;
        }
        if (m1556b() || View.MeasureSpec.getMode(i3) != 1073741824) {
            iMakeMeasureSpec = i3;
            z2 = false;
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
            z2 = true;
        }
        super.onMeasure(iMakeMeasureSpec, i4);
        if (this.f3222b && !m1556b() && (getMeasuredWidthAndState() & (-16777216)) == 16777216) {
            setStacked(true);
            z2 = true;
        }
        if (z2) {
            super.onMeasure(i3, i4);
        }
        int iM1555a = m1555a(0);
        if (iM1555a >= 0) {
            View childAt = getChildAt(iM1555a);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            int paddingTop = getPaddingTop() + childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (m1556b()) {
                int iM1555a2 = m1555a(iM1555a + 1);
                if (iM1555a2 >= 0) {
                    paddingTop += getChildAt(iM1555a2).getPaddingTop() + ((int) (getResources().getDisplayMetrics().density * 16.0f));
                }
                paddingBottom = paddingTop;
            } else {
                paddingBottom = paddingTop + getPaddingBottom();
            }
        }
        if (ViewCompat.m27872G(this) != paddingBottom) {
            setMinimumHeight(paddingBottom);
            if (i4 == 0) {
                super.onMeasure(i3, i4);
            }
        }
    }

    public void setAllowStacking(boolean z2) {
        if (this.f3222b != z2) {
            this.f3222b = z2;
            if (!z2 && m1556b()) {
                setStacked(false);
            }
            requestLayout();
        }
    }
}
