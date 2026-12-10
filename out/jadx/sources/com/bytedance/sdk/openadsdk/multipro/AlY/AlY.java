package com.bytedance.sdk.openadsdk.multipro.AlY;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.sdk.component.C5939Sg;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.NjR;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;

/* JADX INFO: loaded from: classes9.dex */
public class AlY {
    /* JADX INFO: renamed from: Sg */
    private static String m59798Sg(String str) {
        return TextUtils.isEmpty(str) ? "tt_sp" : str;
    }

    /* JADX INFO: renamed from: Sg */
    public static String m59799Sg(String str, String str2, String str3) {
        if (YFl()) {
            return str3;
        }
        return C6863Sg.m59812tN() ? YFl.m59807Sg(m59798Sg(str), str2, str3) : YFl.YFl(C6707lG.YFl(), m59798Sg(str), str2, str3);
    }

    public static int YFl(String str, String str2, int i3) {
        if (YFl()) {
            return i3;
        }
        return C6863Sg.m59812tN() ? YFl.YFl(m59798Sg(str), str2, i3) : YFl.YFl(C6707lG.YFl(), m59798Sg(str), str2, i3);
    }

    public static long YFl(String str, String str2, long j3) {
        if (YFl()) {
            return j3;
        }
        return C6863Sg.m59812tN() ? YFl.YFl(m59798Sg(str), str2, j3) : YFl.YFl(C6707lG.YFl(), m59798Sg(str), str2, j3);
    }

    public static void YFl(String str) {
        if (YFl()) {
            return;
        }
        if (C6863Sg.m59812tN()) {
            YFl.YFl(m59798Sg(str));
        } else {
            C6860Sg.m59801Sg(C6707lG.YFl(), m59798Sg(str));
        }
    }

    public static void YFl(String str, String str2) {
        if (YFl()) {
            return;
        }
        try {
            if (C6863Sg.m59812tN()) {
                YFl.m59808Sg(m59798Sg(str), str2);
            } else {
                C6860Sg.m59802Sg(C6707lG.YFl(), m59798Sg(str), str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static void YFl(String str, String str2, Boolean bool) {
        if (YFl()) {
            return;
        }
        if (C6863Sg.m59812tN()) {
            YFl.YFl(m59798Sg(str), str2, bool);
        } else {
            YFl(m59798Sg(str), str2, bool);
        }
    }

    public static void YFl(String str, String str2, Integer num) {
        if (YFl()) {
            return;
        }
        if (C6863Sg.m59812tN()) {
            YFl.YFl(m59798Sg(str), str2, num);
        } else {
            YFl(m59798Sg(str), str2, num);
        }
    }

    public static void YFl(String str, String str2, Long l2) {
        if (YFl()) {
            return;
        }
        if (C6863Sg.m59812tN()) {
            YFl.YFl(m59798Sg(str), str2, l2);
        } else {
            YFl(m59798Sg(str), str2, l2);
        }
    }

    private static <T> void YFl(String str, String str2, T t2) {
        String strYFl = YFl.YFl(str, str2);
        if (NjR.DSW(strYFl)) {
            C5939Sg.tN tNVarM56801Sg = C5939Sg.YFl(C6707lG.YFl(), m59798Sg(strYFl)).m56801Sg();
            C6860Sg.YFl(tNVarM56801Sg, str2, (Object) t2);
            tNVarM56801Sg.apply();
        } else {
            SharedPreferences sharedPreferencesYFl = C6860Sg.YFl(C6707lG.YFl(), m59798Sg(strYFl));
            if (sharedPreferencesYFl == null) {
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferencesYFl.edit();
            C6860Sg.YFl(editorEdit, str2, t2);
            editorEdit.apply();
        }
    }

    public static void YFl(String str, String str2, String str3) {
        if (YFl()) {
            return;
        }
        if (C6863Sg.m59812tN()) {
            YFl.YFl(m59798Sg(str), str2, str3);
        } else {
            YFl(m59798Sg(str), str2, str3);
        }
    }

    private static boolean YFl() {
        return C6707lG.YFl() == null;
    }

    public static boolean YFl(String str, String str2, boolean z2) {
        if (YFl()) {
            return z2;
        }
        return C6863Sg.m59812tN() ? YFl.YFl(m59798Sg(str), str2, z2) : YFl.YFl(C6707lG.YFl(), m59798Sg(str), str2, z2);
    }
}
