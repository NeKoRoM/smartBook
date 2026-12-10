package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import androidx.annotation.RequiresPermission;
import com.bytedance.sdk.openadsdk.core.NjR.C6637tN;
import com.bytedance.sdk.openadsdk.utils.C6973bZ;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class YoT {
    private static String AlY;

    /* JADX INFO: renamed from: Sg */
    private static String f66330Sg;
    private static String YFl;

    /* JADX INFO: renamed from: tN */
    private static String f66331tN;

    /* JADX INFO: renamed from: wN */
    private static boolean f66332wN;

    private static Context AlY(Context context) {
        return context == null ? C6707lG.YFl() : context;
    }

    /* JADX INFO: renamed from: Sg */
    private static String m58977Sg() {
        StringBuilder sb = new StringBuilder();
        try {
            if (C6973bZ.m60165wN()) {
                sb.append("MIUI-");
            } else if (C6973bZ.m60157Sg()) {
                sb.append("FLYME-");
            } else {
                String strPDU = C6973bZ.pDU();
                if (C6973bZ.YFl(strPDU)) {
                    sb.append("EMUI-");
                }
                if (!TextUtils.isEmpty(strPDU)) {
                    sb.append(strPDU);
                    sb.append("-");
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
        } catch (Exception unused) {
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: Sg */
    public static String m58978Sg(Context context) {
        if (f66331tN == null && !f66332wN) {
            synchronized (YoT.class) {
                try {
                    if (!f66332wN) {
                        m58981wN(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f66331tN;
    }

    public static String YFl() {
        try {
            Locale locale = Build.VERSION.SDK_INT >= 24 ? LocaleList.getDefault().get(0) : Locale.getDefault();
            String language = locale != null ? locale.getLanguage() : "";
            if (locale == null || !"zh".equals(language)) {
                return language;
            }
            String string = locale.toString();
            if (locale.toString().length() >= 5) {
                string = string.substring(0, 5);
            }
            return Locale.SIMPLIFIED_CHINESE.toString().equals(string) ? "zh" : "zh-Hant";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String YFl(Context context) {
        if (!TextUtils.isEmpty(YFl)) {
            return YFl;
        }
        m58980vc(context);
        return YFl;
    }

    public static void YFl(Context context, String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(YFl)) {
            C6800tN.YFl(context).YFl("did", str);
            YFl = str;
        }
        if (TextUtils.isEmpty(YFl)) {
            return;
        }
        C6637tN.m58944Sg(YFl);
        C6680eT.YFl(YFl);
    }

    /* JADX INFO: renamed from: tN */
    public static String m58979tN(Context context) {
        if (TextUtils.isEmpty(AlY) && !f66332wN) {
            synchronized (YoT.class) {
                try {
                    if (!f66332wN) {
                        m58981wN(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return AlY;
    }

    /* JADX INFO: renamed from: vc */
    private static void m58980vc(Context context) {
        Context contextAlY = AlY(context);
        if (contextAlY == null) {
            return;
        }
        YFl = C6800tN.YFl(contextAlY).m59706Sg("did", (String) null);
    }

    @RequiresPermission
    @SuppressLint({"HardwareIds"})
    /* JADX INFO: renamed from: wN */
    private static void m58981wN(Context context) {
        Context contextAlY;
        if (f66332wN || (contextAlY = AlY(context)) == null) {
            return;
        }
        f66330Sg = m58977Sg();
        f66331tN = String.valueOf(Build.TIME);
        AlY = C6800tN.YFl(contextAlY).m59706Sg(CommonUrlParts.UUID, (String) null);
        f66332wN = true;
    }
}
