package com.bytedance.sdk.openadsdk.multipro.AlY;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.C5939Sg;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.core.NjR;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.multipro.AlY.Sg */
/* JADX INFO: loaded from: classes14.dex */
class C6860Sg {
    private static SoftReference<ConcurrentHashMap<String, Map<String, Object>>> YFl;

    /* JADX INFO: renamed from: Sg */
    private static Object m59800Sg(Context context, String str, String str2, String str3) {
        String strYFl = YFl(str);
        if (!YFl(context, strYFl, str2)) {
            return null;
        }
        if (str3.equalsIgnoreCase("string")) {
            return YFl.YFl(context, strYFl, str2, (String) null);
        }
        if (str3.equalsIgnoreCase("boolean")) {
            return Boolean.valueOf(YFl.YFl(context, strYFl, str2, false));
        }
        if (str3.equalsIgnoreCase("int")) {
            return Integer.valueOf(YFl.YFl(context, strYFl, str2, 0));
        }
        if (str3.equalsIgnoreCase("long")) {
            return Long.valueOf(YFl.YFl(context, strYFl, str2, 0L));
        }
        if (str3.equalsIgnoreCase("float")) {
            return Float.valueOf(YFl.YFl(context, strYFl, str2, 0.0f));
        }
        if (str3.equalsIgnoreCase("string_set")) {
            return YFl.YFl(context, strYFl, str2, (String) null);
        }
        return null;
    }

    /* JADX INFO: renamed from: Sg */
    static void m59801Sg(Context context, String str) {
        if (NjR.DSW(str)) {
            C5939Sg.YFl(context, str).m56801Sg().clear().apply();
            m59803Sg(str);
            return;
        }
        SharedPreferences sharedPreferencesYFl = YFl(context, str);
        if (sharedPreferencesYFl == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesYFl.edit();
        editorEdit.clear();
        editorEdit.apply();
        m59803Sg(str);
    }

    /* JADX INFO: renamed from: Sg */
    public static void m59802Sg(Context context, String str, String str2) {
        try {
            String strYFl = YFl.YFl(str, str2);
            if (NjR.DSW(strYFl)) {
                C5939Sg.YFl(context, strYFl).m56801Sg().remove(str2).apply();
                return;
            }
            SharedPreferences sharedPreferencesYFl = YFl(context, strYFl);
            if (sharedPreferencesYFl == null) {
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferencesYFl.edit();
            editorEdit.remove(str2);
            editorEdit.apply();
            SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = YFl;
            if (softReference == null || softReference.get() == null) {
                return;
            }
            Map<String, Object> map = YFl.get().get(YFl(strYFl));
            if (map != null && map.size() != 0) {
                map.remove(str2);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: Sg */
    private static void m59803Sg(String str) {
        Map<String, Object> map;
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = YFl;
        if (softReference == null || softReference.get() == null || (map = YFl.get().get(YFl(str))) == null) {
            return;
        }
        map.clear();
    }

    @Nullable
    public static SharedPreferences YFl(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            return context.getSharedPreferences(YFl(str), 0);
        } catch (Throwable th) {
            YoT.YFl("SPMultiHelperImpl", "getSharedPreferences error ", th.getMessage());
            return null;
        }
    }

    private static Object YFl(String str, String str2) {
        ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap;
        Map<String, Object> map;
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = YFl;
        if (softReference == null || (concurrentHashMap = softReference.get()) == null || (map = concurrentHashMap.get(YFl(str))) == null) {
            return null;
        }
        return map.get(str2);
    }

    static String YFl(Context context, String str, String str2, String str3) {
        Object objYFl = YFl(str, str2);
        if (objYFl != null) {
            return String.valueOf(objYFl);
        }
        Object objM59800Sg = m59800Sg(context, str, str2, str3);
        YFl(str, str2, objM59800Sg);
        return String.valueOf(objM59800Sg);
    }

    private static String YFl(String str) {
        return TextUtils.isEmpty(str) ? "sphelper_ttopenadsdk" : str;
    }

    static synchronized <T> void YFl(Context context, String str, String str2, T t2) {
        String strYFl = YFl.YFl(str, str2);
        if (NjR.DSW(strYFl)) {
            C5939Sg c5939SgYFl = C5939Sg.YFl(context, strYFl);
            if (t2.equals(YFl(strYFl, str2))) {
                return;
            }
            C5939Sg.tN tNVarM56801Sg = c5939SgYFl.m56801Sg();
            YFl(tNVarM56801Sg, str2, (Object) t2);
            tNVarM56801Sg.apply();
            YFl(strYFl, str2, t2);
            return;
        }
        SharedPreferences sharedPreferencesYFl = YFl(context, strYFl);
        if (sharedPreferencesYFl == null) {
            return;
        }
        if (t2.equals(YFl(strYFl, str2))) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesYFl.edit();
        YFl(editorEdit, str2, t2);
        editorEdit.apply();
        YFl(strYFl, str2, t2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected static <T> void YFl(SharedPreferences.Editor editor, String str, T t2) {
        if (t2 instanceof Integer) {
            editor.putInt(str, ((Integer) t2).intValue());
        }
        if (t2 instanceof Long) {
            editor.putLong(str, ((Long) t2).longValue());
        }
        if (t2 instanceof Float) {
            editor.putFloat(str, ((Float) t2).floatValue());
        }
        if (t2 instanceof Boolean) {
            editor.putBoolean(str, ((Boolean) t2).booleanValue());
        }
        if (t2 instanceof String) {
            editor.putString(str, (String) t2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected static <T> void YFl(C5939Sg.tN tNVar, String str, T t2) {
        if (t2 instanceof Integer) {
            tNVar.putInt(str, ((Integer) t2).intValue());
        }
        if (t2 instanceof Long) {
            tNVar.putLong(str, ((Long) t2).longValue());
        }
        if (t2 instanceof Float) {
            tNVar.putFloat(str, ((Float) t2).floatValue());
        }
        if (t2 instanceof Boolean) {
            tNVar.putBoolean(str, ((Boolean) t2).booleanValue());
        }
        if (t2 instanceof String) {
            tNVar.putString(str, (String) t2);
        }
    }

    private static void YFl(String str, String str2, Object obj) {
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = YFl;
        if (softReference == null || softReference.get() == null) {
            YFl = new SoftReference<>(new ConcurrentHashMap());
        }
        String strYFl = YFl(str);
        ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap = YFl.get();
        if (concurrentHashMap.get(strYFl) == null) {
            concurrentHashMap.put(strYFl, new HashMap());
        }
        concurrentHashMap.get(strYFl).put(str2, obj);
    }

    static boolean YFl(Context context, String str, String str2) {
        String strYFl = YFl.YFl(str, str2);
        if (NjR.DSW(strYFl)) {
            return C5939Sg.YFl(context, strYFl).YFl(str2);
        }
        SharedPreferences sharedPreferencesYFl = YFl(context, strYFl);
        return sharedPreferencesYFl != null && sharedPreferencesYFl.contains(str2);
    }

    /* JADX INFO: renamed from: tN */
    static Map<String, ?> m59804tN(Context context, String str) {
        SharedPreferences sharedPreferencesYFl = YFl(context, str);
        if (sharedPreferencesYFl == null) {
            return null;
        }
        return sharedPreferencesYFl.getAll();
    }
}
