package com.mbridge.msdk.dycreator.p240e;

import android.text.TextUtils;
import android.view.View;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.p241f.p242a.InterfaceC16284a;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.mbridge.msdk.dycreator.e.d */
/* JADX INFO: loaded from: classes10.dex */
public final class C16279d {
    /* JADX INFO: renamed from: a */
    public static Object m111832a(Object obj, String str) {
        Method method;
        try {
            try {
                method = obj.getClass().getMethod(str, null);
                if (method != null) {
                    try {
                        return method.invoke(obj, null);
                    } catch (NoSuchMethodException unused) {
                        if (obj instanceof InterfaceC16284a) {
                            method = ((InterfaceC16284a) obj).getBindData().getClass().getMethod(str, null);
                        }
                        if (method != null) {
                            return method.invoke(((InterfaceC16284a) obj).getBindData(), null);
                        }
                        return null;
                    }
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        } catch (NoSuchMethodException unused2) {
            method = null;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static String m111833a(boolean z2, int i3, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        if (TextUtils.isEmpty(str2) || !str2.contains("zh")) {
            return str + " " + i3 + "s";
        }
        if (z2) {
            return str + i3 + "s";
        }
        return i3 + "s " + str;
    }

    /* JADX INFO: renamed from: a */
    public static void m111834a(String str, View view, boolean z2) {
        if (view == null || !(view instanceof InterBase) || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String[] strArrSplit = str.split("\\|");
            if (strArrSplit == null || strArrSplit.length < 2 || TextUtils.isEmpty(strArrSplit[0]) || !strArrSplit[0].startsWith("visible") || TextUtils.isEmpty(strArrSplit[1]) || !strArrSplit[1].equals("parent") || !z2) {
                return;
            }
            view.setVisibility(8);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static boolean m111835a(View view, InterfaceC16284a interfaceC16284a) {
        String[] strArrSplit;
        if (view == 0) {
            return true;
        }
        try {
            if (!(view instanceof InterBase) || interfaceC16284a == null) {
                return true;
            }
            String actionDes = ((InterBase) view).getActionDes();
            if (TextUtils.isEmpty(actionDes) || (strArrSplit = actionDes.split("\\|")) == null || strArrSplit.length < 2 || TextUtils.isEmpty(strArrSplit[0]) || !strArrSplit[0].startsWith("click") || TextUtils.isEmpty(strArrSplit[1]) || !strArrSplit[1].equals("alecfc") || interfaceC16284a.getEffectData() == null) {
                return true;
            }
            return interfaceC16284a.getEffectData().isClickScreen();
        } catch (Exception e3) {
            e3.printStackTrace();
            return true;
        }
    }
}
