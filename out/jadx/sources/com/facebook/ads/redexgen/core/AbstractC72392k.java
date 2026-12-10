package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2k */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC72392k {
    public static TypedValue A00;
    public static final Object A01 = new Object();

    public static final Drawable A00(Context context, int i3) {
        int resolvedId;
        if (Build.VERSION.SDK_INT >= 21) {
            return context.getDrawable(i3);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return context.getResources().getDrawable(i3);
        }
        synchronized (A01) {
            if (A00 == null) {
                A00 = new TypedValue();
            }
            context.getResources().getValue(i3, A00, true);
            resolvedId = A00.resourceId;
        }
        return context.getResources().getDrawable(resolvedId);
    }
}
