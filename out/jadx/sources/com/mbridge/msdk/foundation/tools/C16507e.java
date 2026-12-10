package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.e */
/* JADX INFO: loaded from: classes5.dex */
public class C16507e {
    /* JADX INFO: renamed from: a */
    public static boolean m113127a(Context context) {
        if (context == null) {
            return false;
        }
        try {
            Resources resources = context.getResources();
            return resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", "android")) > 0;
        } catch (Throwable th) {
            C16489af.m112968b("DomainSameTool", th.getMessage(), th);
            return false;
        }
    }
}
