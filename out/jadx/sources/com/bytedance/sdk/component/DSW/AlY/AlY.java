package com.bytedance.sdk.component.DSW.AlY;

import android.content.Context;
import com.bytedance.sdk.component.DSW.p112tN.qsH;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes13.dex */
public class AlY {
    private static String YFl(int i3) {
        return "tnc_config".concat(String.valueOf(i3));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002a  */
    public static String YFl(Context context, int i3, int i4) {
        String strYFl;
        if (i3 != 1) {
            strYFl = "";
        } else {
            try {
                if (qsH.YFl().YFl(i4).AlY() != null) {
                    strYFl = qsH.YFl().YFl(i4).AlY().YFl(context, YFl(i4), "");
                } else {
                    strYFl = "";
                }
            } catch (Exception unused) {
            }
        }
        return strYFl instanceof String ? String.valueOf(strYFl) : "";
    }

    public static void YFl(Context context, int i3, String str, int i4) {
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (i3 == 1) {
                linkedHashMap.put(YFl(i4), str);
            }
            if (qsH.YFl().YFl(i4).AlY() != null) {
                qsH.YFl().YFl(i4).AlY().YFl(context, linkedHashMap);
            }
        } catch (Exception unused) {
        }
    }
}
