package com.mbridge.msdk.dycreator.p240e;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;

/* JADX INFO: renamed from: com.mbridge.msdk.dycreator.e.e */
/* JADX INFO: loaded from: classes4.dex */
public final class C16280e {
    /* JADX INFO: renamed from: a */
    public static int m111836a(Context context, float f3) {
        return (int) ((f3 / m111837a(context).density) + 0.5f);
    }

    /* JADX INFO: renamed from: a */
    public static DisplayMetrics m111837a(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return displayMetrics;
    }
}
