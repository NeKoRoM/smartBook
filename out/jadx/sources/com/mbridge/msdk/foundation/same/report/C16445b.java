package com.mbridge.msdk.foundation.same.report;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.p229c.C16180g;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.report.b */
/* JADX INFO: loaded from: classes11.dex */
public class C16445b {

    /* JADX INFO: renamed from: a */
    private static String f123322a = "DomainReport";

    /* JADX INFO: renamed from: a */
    public static boolean m112633a(C16180g c16180g, String str) {
        if (c16180g == null) {
            return true;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            int iM111277Q = c16180g.m111277Q();
            JSONArray jSONArrayM111275O = c16180g.m111275O();
            JSONArray jSONArrayM111274N = c16180g.m111274N();
            if (jSONArrayM111274N != null) {
                for (int i3 = 0; i3 < jSONArrayM111274N.length(); i3++) {
                    if (str.contains(jSONArrayM111274N.getString(i3))) {
                        return false;
                    }
                }
            }
            if (iM111277Q != 2) {
                return true;
            }
            if (jSONArrayM111275O != null) {
                for (int i4 = 0; i4 < jSONArrayM111275O.length(); i4++) {
                    if (str.contains(jSONArrayM111275O.getString(i4))) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e3) {
            C16489af.m112967b(f123322a, e3.getMessage());
            return true;
        }
    }
}
