package com.google.android.material.snackbar;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.motion.MotionUtils;

/* JADX INFO: loaded from: classes14.dex */
@RestrictTo
public class SnackbarContentLayout extends LinearLayout implements ContentViewCallback {

    /* JADX INFO: renamed from: b */
    private TextView f84650b;

    /* JADX INFO: renamed from: c */
    private Button f84651c;

    /* JADX INFO: renamed from: d */
    private final TimeInterpolator f84652d;

    /* JADX INFO: renamed from: f */
    private int f84653f;

    public SnackbarContentLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f84652d = MotionUtils.m77124g(context, R.attr.f81209f0, AnimationUtils.f82172b);
    }

    /* JADX INFO: renamed from: d */
    private static void m78033d(View view, int i3, int i4) {
        if (ViewCompat.m27916b0(view)) {
            ViewCompat.m27889O0(view, ViewCompat.m27880K(view), i3, ViewCompat.m27878J(view), i4);
        } else {
            view.setPadding(view.getPaddingLeft(), i3, view.getPaddingRight(), i4);
        }
    }

    /* JADX INFO: renamed from: e */
    private boolean m78034e(int i3, int i4, int i5) {
        boolean z2;
        if (i3 != getOrientation()) {
            setOrientation(i3);
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.f84650b.getPaddingTop() == i4 && this.f84650b.getPaddingBottom() == i5) {
            return z2;
        }
        m78033d(this.f84650b, i4, i5);
        return true;
    }

    @Override // com.google.android.material.snackbar.ContentViewCallback
    /* JADX INFO: renamed from: a */
    public void mo78019a(int i3, int i4) {
        this.f84650b.setAlpha(0.0f);
        long j3 = i4;
        long j4 = i3;
        this.f84650b.animate().alpha(1.0f).setDuration(j3).setInterpolator(this.f84652d).setStartDelay(j4).start();
        if (this.f84651c.getVisibility() == 0) {
            this.f84651c.setAlpha(0.0f);
            this.f84651c.animate().alpha(1.0f).setDuration(j3).setInterpolator(this.f84652d).setStartDelay(j4).start();
        }
    }

    @Override // com.google.android.material.snackbar.ContentViewCallback
    /* JADX INFO: renamed from: b */
    public void mo78020b(int i3, int i4) {
        this.f84650b.setAlpha(1.0f);
        long j3 = i4;
        long j4 = i3;
        this.f84650b.animate().alpha(0.0f).setDuration(j3).setInterpolator(this.f84652d).setStartDelay(j4).start();
        if (this.f84651c.getVisibility() == 0) {
            this.f84651c.setAlpha(1.0f);
            this.f84651c.animate().alpha(0.0f).setDuration(j3).setInterpolator(this.f84652d).setStartDelay(j4).start();
        }
    }

    /* JADX INFO: renamed from: c */
    void m78035c(float f3) {
        if (f3 != 1.0f) {
            this.f84651c.setTextColor(MaterialColors.m75909l(MaterialColors.m75901d(this, R.attr.f81238u), this.f84651c.getCurrentTextColor(), f3));
        }
    }

    public Button getActionView() {
        return this.f84651c;
    }

    public TextView getMessageView() {
        return this.f84650b;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f84650b = (TextView) findViewById(R.id.f81438i0);
        this.f84651c = (Button) findViewById(R.id.f81436h0);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.f81369n);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.f81367m);
        Layout layout = this.f84650b.getLayout();
        boolean z2 = layout != null && layout.getLineCount() > 1;
        if (!z2 || this.f84653f <= 0 || this.f84651c.getMeasuredWidth() <= this.f84653f) {
            if (!z2) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!m78034e(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!m78034e(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i3, i4);
    }

    public void setMaxInlineActionWidth(int i3) {
        this.f84653f = i3;
    }
}
