package com.bytedance.sdk.openadsdk.multipro.AlY;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.C5939Sg;
import com.bytedance.sdk.component.p129vc.YFl.InterfaceC6173vc;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.NjR;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.json.C12918ad;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.HashSet;

/* JADX INFO: loaded from: classes8.dex */
public class YFl {
    public static HashSet<String> YFl = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.multipro.AlY.YFl.1
        {
            add("did");
            add("app_id");
            add("global_coppa");
            add("tt_gdpr");
            add("global_ccpa");
            add("keywords");
            add("extra_data");
            add(C12918ad.f95392D0);
            add("sdk_app_sha1");
            add(CommonUrlParts.UUID);
            add("android_system_ua");
            add("sdk_local_web_ua");
            add("sdk_local_rom_info");
        }
    };

    private static String AlY() {
        return com.bytedance.sdk.openadsdk.multipro.AlY.f67175Sg + "/t_sp/";
    }

    /* JADX INFO: renamed from: Sg */
    private static InterfaceC6173vc m59805Sg() {
        try {
            if (YFl()) {
                return com.bytedance.sdk.openadsdk.multipro.YFl.YFl.YFl(C6707lG.YFl());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: Sg */
    private static String m59806Sg(String str) {
        return TextUtils.isEmpty(str) ? "" : "?sp_file_name=".concat(String.valueOf(str));
    }

    /* JADX INFO: renamed from: Sg */
    public static String m59807Sg(String str, String str2, String str3) {
        if (!YFl()) {
            return str3;
        }
        try {
            if (!C6863Sg.m59812tN()) {
                return YFl(m59809tN(), str, str2, str3);
            }
            InterfaceC6173vc interfaceC6173vcM59805Sg = m59805Sg();
            if (interfaceC6173vcM59805Sg != null) {
                String strYFl = interfaceC6173vcM59805Sg.YFl(Uri.parse(AlY() + "string/" + str2 + m59806Sg(str)));
                if (strYFl != null && !strYFl.equals("null")) {
                    return strYFl;
                }
            }
            return str3;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static void m59808Sg(String str, String str2) {
        if (YFl()) {
            try {
                if (!C6863Sg.m59812tN()) {
                    C6860Sg.m59802Sg(m59809tN(), str, str2);
                    return;
                }
                InterfaceC6173vc interfaceC6173vcM59805Sg = m59805Sg();
                if (interfaceC6173vcM59805Sg != null) {
                    interfaceC6173vcM59805Sg.YFl(Uri.parse(AlY() + "long/" + str2 + m59806Sg(str)), null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    protected static float YFl(Context context, String str, String str2, float f3) {
        String strYFl = YFl(str, str2);
        if (NjR.DSW(strYFl)) {
            return C5939Sg.YFl(context, strYFl).YFl(str2, f3);
        }
        SharedPreferences sharedPreferencesYFl = C6860Sg.YFl(context, strYFl);
        return sharedPreferencesYFl == null ? f3 : sharedPreferencesYFl.getFloat(str2, f3);
    }

    protected static int YFl(Context context, String str, String str2, int i3) {
        String strYFl = YFl(str, str2);
        if (NjR.DSW(strYFl)) {
            return C5939Sg.YFl(context, strYFl).YFl(str2, i3);
        }
        SharedPreferences sharedPreferencesYFl = C6860Sg.YFl(context, strYFl);
        return sharedPreferencesYFl == null ? i3 : sharedPreferencesYFl.getInt(str2, i3);
    }

    public static int YFl(String str, String str2, int i3) {
        if (!YFl()) {
            return i3;
        }
        try {
            if (!C6863Sg.m59812tN()) {
                return YFl(m59809tN(), str, str2, i3);
            }
            InterfaceC6173vc interfaceC6173vcM59805Sg = m59805Sg();
            if (interfaceC6173vcM59805Sg != null) {
                String strYFl = interfaceC6173vcM59805Sg.YFl(Uri.parse(AlY() + "int/" + str2 + m59806Sg(str)));
                if (strYFl != null && !strYFl.equals("null")) {
                    return Integer.parseInt(strYFl);
                }
            }
            return i3;
        } catch (Throwable unused) {
        }
    }

    protected static long YFl(Context context, String str, String str2, long j3) {
        String strYFl = YFl(str, str2);
        if (NjR.DSW(strYFl)) {
            return C5939Sg.YFl(context, strYFl).YFl(str2, j3);
        }
        SharedPreferences sharedPreferencesYFl = C6860Sg.YFl(context, strYFl);
        return sharedPreferencesYFl == null ? j3 : sharedPreferencesYFl.getLong(str2, j3);
    }

    public static long YFl(String str, String str2, long j3) {
        if (!YFl()) {
            return j3;
        }
        try {
            if (!C6863Sg.m59812tN()) {
                return YFl(m59809tN(), str, str2, j3);
            }
            InterfaceC6173vc interfaceC6173vcM59805Sg = m59805Sg();
            if (interfaceC6173vcM59805Sg != null) {
                String strYFl = interfaceC6173vcM59805Sg.YFl(Uri.parse(AlY() + "long/" + str2 + m59806Sg(str)));
                if (strYFl != null && !strYFl.equals("null")) {
                    return Long.parseLong(strYFl);
                }
            }
            return j3;
        } catch (Throwable unused) {
        }
    }

    protected static String YFl(Context context, String str, String str2, String str3) {
        String strYFl = YFl(str, str2);
        if (NjR.DSW(strYFl)) {
            return C5939Sg.YFl(context, strYFl).YFl(str2, str3);
        }
        SharedPreferences sharedPreferencesYFl = C6860Sg.YFl(context, strYFl);
        return sharedPreferencesYFl == null ? str3 : sharedPreferencesYFl.getString(str2, str3);
    }

    public static String YFl(String str, String str2) {
        return YFl.contains(str2) ? "pag_sp_bad_par" : str;
    }

    public static void YFl(String str) {
        if (YFl()) {
            try {
                if (!C6863Sg.m59812tN()) {
                    C6860Sg.m59801Sg(m59809tN(), str);
                    return;
                }
                InterfaceC6173vc interfaceC6173vcM59805Sg = m59805Sg();
                if (interfaceC6173vcM59805Sg != null) {
                    interfaceC6173vcM59805Sg.YFl(Uri.parse(AlY() + "clean" + m59806Sg(str)), null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void YFl(String str, String str2, Boolean bool) {
        if (YFl()) {
            try {
                if (!C6863Sg.m59812tN()) {
                    C6860Sg.YFl(m59809tN(), str, str2, bool);
                    return;
                }
                InterfaceC6173vc interfaceC6173vcM59805Sg = m59805Sg();
                if (interfaceC6173vcM59805Sg != null) {
                    Uri uri = Uri.parse(AlY() + "boolean/" + str2 + m59806Sg(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", bool);
                    interfaceC6173vcM59805Sg.YFl(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void YFl(String str, String str2, Float f3) {
        if (YFl()) {
            try {
                if (!C6863Sg.m59812tN()) {
                    C6860Sg.YFl(m59809tN(), str, str2, f3);
                    return;
                }
                InterfaceC6173vc interfaceC6173vcM59805Sg = m59805Sg();
                if (interfaceC6173vcM59805Sg != null) {
                    Uri uri = Uri.parse(AlY() + "float/" + str2 + m59806Sg(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", f3);
                    interfaceC6173vcM59805Sg.YFl(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void YFl(String str, String str2, Integer num) {
        if (YFl()) {
            try {
                if (!C6863Sg.m59812tN()) {
                    C6860Sg.YFl(m59809tN(), str, str2, num);
                    return;
                }
                InterfaceC6173vc interfaceC6173vcM59805Sg = m59805Sg();
                if (interfaceC6173vcM59805Sg != null) {
                    Uri uri = Uri.parse(AlY() + "int/" + str2 + m59806Sg(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", num);
                    interfaceC6173vcM59805Sg.YFl(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void YFl(String str, String str2, Long l2) {
        if (YFl()) {
            try {
                if (!C6863Sg.m59812tN()) {
                    C6860Sg.YFl(m59809tN(), str, str2, l2);
                    return;
                }
                InterfaceC6173vc interfaceC6173vcM59805Sg = m59805Sg();
                if (interfaceC6173vcM59805Sg != null) {
                    Uri uri = Uri.parse(AlY() + "long/" + str2 + m59806Sg(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", l2);
                    interfaceC6173vcM59805Sg.YFl(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void YFl(String str, String str2, String str3) {
        if (YFl()) {
            try {
                if (!C6863Sg.m59812tN()) {
                    C6860Sg.YFl(m59809tN(), str, str2, str3);
                    return;
                }
                InterfaceC6173vc interfaceC6173vcM59805Sg = m59805Sg();
                if (interfaceC6173vcM59805Sg != null) {
                    Uri uri = Uri.parse(AlY() + "string/" + str2 + m59806Sg(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", str3);
                    interfaceC6173vcM59805Sg.YFl(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean YFl() {
        if (C6707lG.YFl() != null) {
            return true;
        }
        YoT.m57490Sg("The context of SPHelper is null, please initialize sdk in main process");
        return false;
    }

    protected static boolean YFl(Context context, String str, String str2, boolean z2) {
        String strYFl = YFl(str, str2);
        if (NjR.DSW(strYFl)) {
            return C5939Sg.YFl(context, strYFl).YFl(str2, z2);
        }
        SharedPreferences sharedPreferencesYFl = C6860Sg.YFl(context, strYFl);
        return sharedPreferencesYFl == null ? z2 : sharedPreferencesYFl.getBoolean(str2, z2);
    }

    public static boolean YFl(String str, String str2, boolean z2) {
        if (!YFl()) {
            return z2;
        }
        try {
            if (!C6863Sg.m59812tN()) {
                return YFl(m59809tN(), str, str2, z2);
            }
            InterfaceC6173vc interfaceC6173vcM59805Sg = m59805Sg();
            if (interfaceC6173vcM59805Sg != null) {
                String strYFl = interfaceC6173vcM59805Sg.YFl(Uri.parse(AlY() + "boolean/" + str2 + m59806Sg(str)));
                if (strYFl != null && !strYFl.equals("null")) {
                    return Boolean.parseBoolean(strYFl);
                }
            }
            return z2;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: tN */
    private static Context m59809tN() {
        return C6707lG.YFl();
    }
}
