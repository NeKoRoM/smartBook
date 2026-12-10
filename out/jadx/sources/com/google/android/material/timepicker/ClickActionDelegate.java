package com.google.android.material.timepicker;

import android.content.Context;
import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/* JADX INFO: loaded from: classes12.dex */
class ClickActionDelegate extends AccessibilityDelegateCompat {

    /* JADX INFO: renamed from: d */
    private final AccessibilityNodeInfoCompat.AccessibilityActionCompat f85012d;

    public ClickActionDelegate(Context context, int i3) {
        this.f85012d = new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, context.getString(i3));
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    /* JADX INFO: renamed from: g */
    public void mo20895g(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.mo20895g(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.m28358b(this.f85012d);
    }
}
