package androidx.core.view.accessibility;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes13.dex */
public final class AccessibilityClickableSpanCompat extends ClickableSpan {

    /* JADX INFO: renamed from: b */
    private final int f36099b;

    /* JADX INFO: renamed from: c */
    private final AccessibilityNodeInfoCompat f36100c;

    /* JADX INFO: renamed from: d */
    private final int f36101d;

    public AccessibilityClickableSpanCompat(int i3, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, int i4) {
        this.f36099b = i3;
        this.f36100c = accessibilityNodeInfoCompat;
        this.f36101d = i4;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f36099b);
        this.f36100c.m28363d0(this.f36101d, bundle);
    }
}
