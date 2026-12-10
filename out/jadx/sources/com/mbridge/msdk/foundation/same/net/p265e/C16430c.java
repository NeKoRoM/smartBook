package com.mbridge.msdk.foundation.same.net.p265e;

import android.text.TextUtils;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.same.net.C16425d;
import com.mbridge.msdk.foundation.same.net.p264d.C16426a;
import com.mbridge.msdk.foundation.same.net.p266f.C16436e;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16182i;
import com.mbridge.msdk.tracker.network.C17152h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.net.e.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C16430c {

    /* JADX INFO: renamed from: a */
    private final String f123228a;

    /* JADX INFO: renamed from: b */
    private int f123229b;

    /* JADX INFO: renamed from: c */
    private ConcurrentHashMap<String, a> f123230c;

    /* JADX INFO: renamed from: d */
    private ArrayList<Integer> f123231d;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.net.e.c$a */
    /* JADX INFO: loaded from: classes7.dex */
    private static class a {

        /* JADX INFO: renamed from: a */
        public int f123232a;

        /* JADX INFO: renamed from: b */
        public String f123233b;

        /* JADX INFO: renamed from: c */
        public long f123234c;

        public a(long j3, int i3, String str) {
            this.f123234c = j3;
            this.f123232a = i3;
            this.f123233b = str;
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.net.e.c$b */
    /* JADX INFO: loaded from: classes10.dex */
    private static class b {

        /* JADX INFO: renamed from: a */
        private static final C16430c f123235a = new C16430c();
    }

    private C16430c() {
        this.f123228a = "IDErrorUtil";
        this.f123230c = new ConcurrentHashMap<>();
        this.f123231d = new ArrayList<>();
        C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
        if (c16180gM111490b == null) {
            C16181h.m111482a();
            c16180gM111490b = C16182i.m111503a();
        }
        this.f123229b = c16180gM111490b.m111261A() * 1000;
        if (c16180gM111490b.m111265E() == null || c16180gM111490b.m111265E().size() <= 0) {
            C16489af.m112967b("IDErrorUtil", "Setting ercd is EMPTY and use default code list.");
            this.f123231d.addAll(Arrays.asList(-1, -10, -1201, -1202, -1203, -1205, -1206, -1208, -1301, -1302, -1305, -1306, -1307, -1915, 10602, 10603, 10604, 10609, 10610, 10616));
        } else {
            C16489af.m112967b("IDErrorUtil", "Setting ercd not EMPTY will use setting.");
            this.f123231d.addAll(c16180gM111490b.m111265E());
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized a m112580a(String str) {
        a aVar;
        C16489af.m112967b("IDErrorUtil", "getErrorInfo : " + str);
        if (!this.f123230c.containsKey(str) || (aVar = this.f123230c.get(str)) == null) {
            return null;
        }
        if (aVar.f123232a == -1) {
            return aVar;
        }
        if (System.currentTimeMillis() <= aVar.f123234c + ((long) this.f123229b)) {
            C16489af.m112967b("IDErrorUtil", "getErrorInfo : " + aVar.f123233b);
            return aVar;
        }
        this.f123230c.remove(str);
        if (this.f123230c.size() > 0) {
            for (Map.Entry<String, a> entry : this.f123230c.entrySet()) {
                C16489af.m112967b("IDErrorUtil", "getErrorInfo : delete timeout entry");
                if (System.currentTimeMillis() - entry.getValue().f123234c > this.f123229b) {
                    this.f123230c.remove(entry.getKey());
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static C16430c m112581a() {
        return b.f123235a;
    }

    /* JADX INFO: renamed from: b */
    private C16425d m112582b(String str, String str2, String str3, String str4, String str5) {
        int i3;
        String str6 = str + "_" + str3 + "_" + str2 + "_" + str5;
        a aVarM112580a = m112580a(str6);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C17152h("data_res_type", "1"));
        if (aVarM112580a != null && !TextUtils.isEmpty(aVarM112580a.f123233b)) {
            try {
                if (aVarM112580a.f123232a != -1) {
                    return C16425d.m112568a(new JSONObject(aVarM112580a.f123233b), new C16426a(200, aVarM112580a.f123233b.getBytes(), arrayList));
                }
                if (!TextUtils.isEmpty(str4)) {
                    return null;
                }
                if (str5 != null && !TextUtils.isEmpty(str5) && (i3 = Integer.parseInt(str5)) != 287 && i3 != 94) {
                    if (System.currentTimeMillis() < ((long) (C16181h.m111482a().m111486a(str, str2).m111451n() * 1000)) + aVarM112580a.f123234c) {
                        return C16425d.m112568a(new JSONObject(aVarM112580a.f123233b), new C16426a(200, aVarM112580a.f123233b.getBytes(), arrayList));
                    }
                    this.f123230c.remove(str6);
                    return null;
                }
            } catch (Exception e3) {
                C16489af.m112967b("IDErrorUtil", e3.getMessage());
            }
        }
        C16489af.m112967b("IDErrorUtil", "getErrorInfo RETURN NULL");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final C16425d m112583a(C16436e c16436e) {
        String str = c16436e.m112601a().get("app_id");
        String str2 = c16436e.m112601a().get("placement_id");
        String str3 = TextUtils.isEmpty(str2) ? "" : str2;
        String strReplace = c16436e.m112601a().get(MBridgeConstans.PROPERTIES_UNIT_ID);
        if (TextUtils.isEmpty(strReplace)) {
            strReplace = c16436e.m112601a().get("unit_ids");
            if (!TextUtils.isEmpty(strReplace)) {
                strReplace = strReplace.replace(C14170v8.i.f104246d, "").replace(C14170v8.i.f104248e, "");
            }
        }
        String str4 = strReplace;
        String str5 = c16436e.m112601a().get("ad_type");
        if (TextUtils.isEmpty(str5)) {
            str5 = "0";
        }
        return m112582b(str, str4, str3, c16436e.m112601a().get("token"), str5);
    }

    /* JADX INFO: renamed from: a */
    public final C16425d m112584a(String str, String str2, String str3, String str4, String str5) {
        return m112582b(str, str2, str3, str4, str5);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m112585a(String str, int i3, String str2, long j3) {
        if (this.f123230c.containsKey(str)) {
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        if (this.f123231d.contains(Integer.valueOf(i3))) {
            C16489af.m112967b("IDErrorUtil", "addErrorInfo : " + str + " " + str2);
            this.f123230c.put(str, new a(j3, i3, str2));
        }
    }
}
