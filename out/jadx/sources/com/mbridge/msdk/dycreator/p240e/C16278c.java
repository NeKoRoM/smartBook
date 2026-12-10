package com.mbridge.msdk.dycreator.p240e;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.mbridge.msdk.dycreator.binding.C16269b;
import com.mbridge.msdk.foundation.tools.C16489af;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.dycreator.e.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C16278c {
    /* JADX INFO: renamed from: a */
    public static double m111827a(double d3, double d4, int i3) {
        if (i3 < 0) {
            return 1.0d;
        }
        try {
            return new BigDecimal(Double.toString(d3)).divide(new BigDecimal(Double.toString(d4)), i3, 4).doubleValue();
        } catch (Exception e3) {
            C16489af.m112967b("CommUtil", e3.getMessage());
            return 1.0d;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m111828a(Context context, float f3) {
        if (context == null) {
            return 0;
        }
        try {
            Resources resources = context.getResources();
            if (resources == null) {
                return 0;
            }
            return (int) ((f3 * resources.getDisplayMetrics().density) + 0.5f);
        } catch (Exception e3) {
            C16489af.m112967b("CommUtil", e3.getMessage());
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Map<String, String> m111829a(Context context, AttributeSet attributeSet) {
        HashMap map = new HashMap();
        if (context != null && attributeSet != null) {
            int attributeCount = attributeSet.getAttributeCount();
            for (int i3 = 0; i3 < attributeCount; i3++) {
                String attributeName = attributeSet.getAttributeName(i3);
                if (!TextUtils.isEmpty(attributeName)) {
                    if (attributeName.equals("mbridge_data")) {
                        try {
                            map.put("mbridgeData", C16277b.f122581a.get(attributeSet.getAttributeValue(i3).substring(8)));
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                    if (attributeName.equals("mbridge_click")) {
                        try {
                            map.put("mbridgeAction", C16277b.f122581a.get(attributeSet.getAttributeValue(i3).substring(8)));
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                    }
                    if (attributeName.equals("mbridge_strategy")) {
                        try {
                            map.put("mbridgeStrategy", C16277b.f122581a.get(attributeSet.getAttributeValue(i3).substring(8)));
                        } catch (Exception e5) {
                            e5.printStackTrace();
                        }
                    }
                    if (attributeName.equals("mbridge_effect")) {
                        try {
                            map.put("mbridgeEffect", C16277b.f122581a.get(attributeSet.getAttributeValue(i3).substring(8)));
                        } catch (Exception e6) {
                            e6.printStackTrace();
                        }
                    }
                    if (attributeName.equals("mbridge_report")) {
                        try {
                            map.put("mbridgeReport", attributeSet.getAttributeValue(i3));
                        } catch (Exception e7) {
                            e7.printStackTrace();
                        }
                    }
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public static Map<String, Boolean> m111830a(String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split("\\|");
            if (strArrSplit == null || strArrSplit.length <= 0) {
                if (str.equals("mbridgeAttached")) {
                    map.put("mbridgeAttached", Boolean.TRUE);
                }
                if (str.equals("mbridgeDetached")) {
                    map.put("mbridgeDetached", Boolean.TRUE);
                }
            } else {
                for (String str2 : strArrSplit) {
                    if (str2.equals("mbridgeAttached")) {
                        map.put("mbridgeAttached", Boolean.TRUE);
                    }
                    if (str2.equals("mbridgeDetached")) {
                        map.put("mbridgeDetached", Boolean.TRUE);
                    }
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public static void m111831a(Map<String, String> map, View view) {
        if (map == null || view == null) {
            return;
        }
        if (map.containsKey("mbridgeData")) {
            C16269b.m111786a().m111797c(view);
        }
        if (map.containsKey("mbridgeAction")) {
            C16269b.m111786a().m111798d(view);
        }
        if (map.containsKey("mbridgeEffect")) {
            C16269b.m111786a().m111796b(view);
        }
        if (map.containsKey("mbridgeReport")) {
            C16269b.m111786a().m111793a(view);
        }
    }
}
