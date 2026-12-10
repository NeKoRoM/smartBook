package com.google.android.material.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes11.dex */
@SuppressLint({"AppCompatCustomView"})
@RestrictTo
public class VisibilityAwareImageButton extends ImageButton {

    /* JADX INFO: renamed from: b */
    private int f83792b;

    public VisibilityAwareImageButton(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f83792b = getVisibility();
    }

    /* JADX INFO: renamed from: b */
    public final void m77059b(int i3, boolean z2) {
        super.setVisibility(i3);
        if (z2) {
            this.f83792b = i3;
        }
    }

    public final int getUserSetVisibility() {
        return this.f83792b;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i3) {
        m77059b(i3, true);
    }
}
