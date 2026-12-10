package com.bytedance.sdk.openadsdk.VOe;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.utils.Sco;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class YFl {
    private static int YFl(int i3) {
        int i4 = 2;
        if (i3 != 2) {
            i4 = 3;
            if (i3 != 3) {
                i4 = 4;
                if (i3 != 4) {
                    i4 = 5;
                    if (i3 != 5 && i3 != 15) {
                        return -1;
                    }
                }
            }
        }
        return i4;
    }

    private static String YFl(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return str.replace("[ss_random]", String.valueOf(new SecureRandom().nextLong())).replace("[ss_timestamp]", String.valueOf(System.currentTimeMillis()));
        } catch (Exception e3) {
            YoT.YFl("TrackAdUrlUtils", e3.getMessage());
            return str;
        }
    }

    public static List<String> YFl(List<String> list, boolean z2) {
        String strYFl = com.bytedance.sdk.openadsdk.core.YoT.YFl(C6707lG.YFl());
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next.contains("{TS}") || next.contains("__TS__")) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                next = next.replace("{TS}", String.valueOf(jCurrentTimeMillis)).replace("__TS__", String.valueOf(jCurrentTimeMillis));
            }
            if ((next.contains("{UID}") || next.contains("__UID__")) && !TextUtils.isEmpty(strYFl)) {
                next = next.replace("{UID}", strYFl).replace("__UID__", strYFl);
            }
            if (z2) {
                next = YFl(next);
            }
            arrayList.add(next);
        }
        return arrayList;
    }

    public static List<String> YFl(List<String> list, boolean z2, Wwa wwa) {
        String strYFl = com.bytedance.sdk.openadsdk.core.YoT.YFl(C6707lG.YFl());
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next.contains("{TS}") || next.contains("__TS__")) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                next = next.replace("{TS}", String.valueOf(jCurrentTimeMillis)).replace("__TS__", String.valueOf(jCurrentTimeMillis));
            }
            if ((next.contains("{UID}") || next.contains("__UID__")) && !TextUtils.isEmpty(strYFl)) {
                next = next.replace("{UID}", strYFl).replace("__UID__", strYFl);
            }
            if (next.contains("__CID__") && wwa != null && !TextUtils.isEmpty(wwa.mo59374zz())) {
                next = next.replace("__CID__", wwa.mo59374zz());
            }
            if (next.contains("__CTYPE__") && wwa != null) {
                next = next.replace("__CTYPE__", String.valueOf(YFl(wwa.ZLB())));
            }
            if (next.contains("__GAID__")) {
                next = next.replace("__GAID__", com.bytedance.sdk.openadsdk.Wwa.YFl.p152Sg.YFl.YFl().m58006Sg());
            }
            if (next.contains("__OS__")) {
                next = next.replace("__OS__", "0");
            }
            if (next.contains("__UA1__")) {
                next = next.replace("__UA1__", URLEncoder.encode(Sco.m60122tN()));
            }
            if (z2) {
                next = YFl(next);
            }
            arrayList.add(next);
        }
        return arrayList;
    }
}
