package com.group_ib.sdk;

import android.view.accessibility.AccessibilityEvent;
import java.util.List;

/* JADX INFO: renamed from: com.group_ib.sdk.j */
/* JADX INFO: loaded from: classes13.dex */
public final class C12552j extends C12582q {
    public C12552j(C12582q.a aVar, C12570n c12570n, AccessibilityEvent accessibilityEvent) {
        List<CharSequence> text;
        CharSequence charSequence;
        super(aVar, c12570n);
        try {
            CharSequence className = accessibilityEvent.getClassName();
            this.f94387c.put("t", System.currentTimeMillis()).put("class", className);
            if (accessibilityEvent.getEventType() == 32) {
                this.f94387c.put("activity_state", C12618z.m89196a(C12610x.m89182j()).toLowerCase());
            }
            if (className == null || "android.widget.EditText".equalsIgnoreCase(className.toString()) || (text = accessibilityEvent.getText()) == null || text.size() != 1 || (charSequence = text.get(0)) == null || charSequence.length() == 0) {
                return;
            }
            this.f94387c.put("text", charSequence.toString());
        } catch (Exception unused) {
        }
    }
}
