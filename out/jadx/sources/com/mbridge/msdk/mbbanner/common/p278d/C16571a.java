package com.mbridge.msdk.mbbanner.common.p278d;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.AbstractC16310a;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.same.report.p270d.p271a.InterfaceC16454a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16184k;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.mbbanner.common.d.a */
/* JADX INFO: loaded from: classes8.dex */
public final class C16571a {
    /* JADX INFO: renamed from: a */
    public static C16456c m113400a(String str, String str2) {
        C16456c c16456c = new C16456c();
        try {
            LinkedHashMap<String, C16456c> linkedHashMapM112750b = C16457d.m112733a().m112750b();
            if (linkedHashMapM112750b != null && !linkedHashMapM112750b.isEmpty()) {
                Iterator<Map.Entry<String, C16456c>> it = linkedHashMapM112750b.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<String, C16456c> next = it.next();
                    if (next != null && next.getValue().m112731s()) {
                        it.remove();
                    }
                }
            }
            c16456c = C16457d.m112733a().m112736a(str2, "");
            if (c16456c == null) {
                C16456c c16456c2 = new C16456c();
                try {
                    C16457d.m112733a().m112750b().put(str2, c16456c2);
                    c16456c2.m112703d(true);
                    c16456c = c16456c2;
                } catch (Exception e3) {
                    e = e3;
                    c16456c = c16456c2;
                    C16489af.m112967b("BannerReport", e.getMessage());
                }
            }
            c16456c.m112692b(296);
            c16456c.m112698c(str2);
            c16456c.m112702d(str);
        } catch (Exception e4) {
            e = e4;
        }
        return c16456c;
    }

    /* JADX INFO: renamed from: a */
    public static String m113401a(String str) {
        String md5 = SameMD5.getMD5(C16494ak.m113061d());
        try {
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = str.split("_");
                if (strArrSplit.length < 3) {
                    return "";
                }
                String str2 = strArrSplit[2];
                if (!TextUtils.isEmpty(str2)) {
                    return str2;
                }
            }
            return md5;
        } catch (Exception e3) {
            C16489af.m112967b("BannerReport", e3.getMessage());
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m113402a(String str, C16456c c16456c, C16458e c16458e) {
        List<CampaignEx> listM112713h;
        try {
            try {
                String strM112715i = c16456c.m112715i();
                if (TextUtils.isEmpty(strM112715i) && (listM112713h = c16456c.m112713h()) != null && !listM112713h.isEmpty() && listM112713h.get(0) != null) {
                    strM112715i = listM112713h.get(0).getCampaignUnitId();
                    c16456c.m112692b(listM112713h.get(0).getAdType());
                    c16456c.m112702d(strM112715i);
                }
                C16184k c16184kM111492c = C16181h.m111482a().m111492c(C16315c.m112030m().m111997k(), strM112715i);
                if (c16184kM111492c != null) {
                    C16458e c16458e2 = c16458e == null ? new C16458e() : c16458e;
                    c16458e2.m112758a("us_rid", c16184kM111492c.m111459s());
                    HashMap<String, String> map = AbstractC16310a.f122711b;
                    if (map != null) {
                        String str2 = map.get(strM112715i);
                        if (!TextUtils.isEmpty(str2)) {
                            c16458e2.m112758a("u_stid", str2);
                        }
                    } else {
                        c16458e2.m112758a("u_stid", c16184kM111492c.m111420a());
                    }
                }
            } catch (Exception e3) {
                C16489af.m112967b("BannerReport", e3.getMessage());
            }
            if (c16458e != null) {
                c16456c.m112686a(str, c16458e);
            }
            C16457d.m112733a().m112745a(str, c16456c, (InterfaceC16454a) null);
        } catch (Exception e4) {
            C16489af.m112967b("BannerReport", e4.getMessage());
        }
    }
}
