package com.bytedance.adsdk.ugeno.DSW;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: loaded from: classes13.dex */
public final class AlY {

    /* JADX INFO: renamed from: Sg */
    private static Resources f63443Sg;
    private static String YFl;

    /* JADX INFO: renamed from: tN */
    @SuppressLint({"StaticFieldLeak"})
    private static Context f63444tN;

    public static int YFl(Context context, String str) {
        return YFl(context, str, "drawable");
    }

    private static int YFl(Context context, String str, String str2) {
        if (f63443Sg == null) {
            f63443Sg = context.getResources();
        }
        return f63443Sg.getIdentifier(str, str2, YFl(context));
    }

    private static String YFl(Context context) {
        if (YFl == null) {
            YFl = context.getPackageName();
        }
        return YFl;
    }

    public static void YFl(String str) {
        YFl = str;
    }
}
