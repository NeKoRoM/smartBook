package com.mbridge.msdk.foundation.tools;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.at */
/* JADX INFO: loaded from: classes2.dex */
public final class C16503at {

    /* JADX INFO: renamed from: a */
    private static final AtomicInteger f123572a = new AtomicInteger(1);

    /* JADX INFO: renamed from: a */
    public static int m113116a() {
        AtomicInteger atomicInteger;
        int i3;
        int i4;
        do {
            atomicInteger = f123572a;
            i3 = atomicInteger.get();
            i4 = i3 + 1;
            if (i4 > 16777215) {
                i4 = 1;
            }
        } while (!atomicInteger.compareAndSet(i3, i4));
        return i3;
    }

    /* JADX INFO: renamed from: a */
    public static void m113117a(View view) {
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
        }
    }
}
