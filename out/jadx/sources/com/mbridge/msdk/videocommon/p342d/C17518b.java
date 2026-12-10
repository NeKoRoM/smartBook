package com.mbridge.msdk.videocommon.p342d;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p246a.p247a.C16303a;
import com.mbridge.msdk.foundation.same.report.C16466i;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.p244e.C16299b;
import com.mbridge.msdk.videocommon.p340b.C17512b;
import com.mbridge.msdk.videocommon.p340b.C17513c;
import com.mbridge.msdk.videocommon.p341c.C17514a;
import com.mbridge.msdk.videocommon.p341c.InterfaceC17516c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.videocommon.d.b */
/* JADX INFO: loaded from: classes12.dex */
public class C17518b {

    /* JADX INFO: renamed from: d */
    private static volatile C17518b f127090d;

    /* JADX INFO: renamed from: c */
    private volatile boolean f127091c = false;

    /* JADX INFO: renamed from: e */
    private CopyOnWriteArrayList<String> f127092e = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: b */
    private static ConcurrentHashMap<String, C17519c> f127089b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a */
    public static C17517a f127088a = null;

    private C17518b() {
    }

    /* JADX INFO: renamed from: a */
    public static C17518b m115780a() {
        if (f127090d == null) {
            synchronized (C17518b.class) {
                try {
                    if (f127090d == null) {
                        f127090d = new C17518b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f127090d;
    }

    /* JADX INFO: renamed from: a */
    private final boolean m115781a(C17519c c17519c) {
        C17517a c17517aM115791b = m115791b();
        if (c17517aM115791b == null || c17519c == null) {
            return true;
        }
        return c17519c.m115868x() + c17517aM115791b.m115772e() <= System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: e */
    public static boolean m115782e(String str) {
        JSONArray jSONArrayOptJSONArray;
        try {
            if (!TextUtils.isEmpty(str) && (jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("unitSetting")) != null) {
                String strOptString = jSONArrayOptJSONArray.optJSONObject(0).optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
                if (jSONArrayOptJSONArray.length() > 0 && !TextUtils.isEmpty(strOptString)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e3) {
            e3.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    private void m115783g(String str, String str2) {
        if (this.f127091c) {
            return;
        }
        this.f127091c = true;
        new C17514a().m115758a(C16315c.m112030m().m111984c(), str, str2);
    }

    /* JADX INFO: renamed from: h */
    private void m115784h(final String str, final String str2) {
        if (!TextUtils.isEmpty(str)) {
            H5DownLoadManager.getInstance().downloadH5Res(new C16456c(true), str, new H5DownLoadManager.ZipDownloadListener() { // from class: com.mbridge.msdk.videocommon.d.b.1
                @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
                public final void onFailed(String str3, String str4) {
                    C16466i.m112822a(C16315c.m112030m().m111984c(), str, str2, 2, str4);
                }

                @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
                public final void onSuccess(String str3, String str4, boolean z2) {
                    C16466i.m112822a(C16315c.m112030m().m111984c(), str, str2, 1, "");
                }
            });
            return;
        }
        C16466i.m112822a(C16315c.m112030m().m111984c(), str, str2, 2, "alert url is exception ,url:" + str);
    }

    /* JADX INFO: renamed from: a */
    public final C17519c m115785a(String str, String str2) {
        C17519c c17519c;
        boolean zM115781a;
        String str3 = "reward_" + str + "_" + str2;
        if (!f127089b.containsKey(str3)) {
            C17519c c17519cM115807c = C17519c.m115807c(C16303a.m111877a().m111880a(str3));
            if (m115781a(c17519cM115807c)) {
                m115789a(str, C16315c.m112030m().m111980b(), str2, null);
                return null;
            }
            f127089b.put(str3, c17519cM115807c);
            return c17519cM115807c;
        }
        try {
            c17519c = f127089b.get(str3);
            try {
                zM115781a = m115781a(c17519c);
            } catch (Exception unused) {
                zM115781a = false;
            }
        } catch (Exception unused2) {
            c17519c = null;
        }
        if (zM115781a) {
            m115789a(str, C16315c.m112030m().m111980b(), str2, null);
        }
        return c17519c;
    }

    /* JADX INFO: renamed from: a */
    public final C17519c m115786a(String str, String str2, boolean z2) {
        C17519c c17519c;
        boolean zM115781a;
        String str3 = "reward_" + str + "_" + str2;
        if (f127089b.containsKey(str3)) {
            try {
                c17519c = f127089b.get(str3);
                try {
                    zM115781a = m115781a(c17519c);
                } catch (Exception unused) {
                    zM115781a = false;
                }
            } catch (Exception unused2) {
                c17519c = null;
            }
            if (zM115781a) {
                m115789a(str, C16315c.m112030m().m111980b(), str2, null);
            }
            return c17519c;
        }
        C17519c c17519cM115807c = C17519c.m115807c(C16303a.m111877a().m111880a(str3));
        if (!m115781a(c17519cM115807c)) {
            f127089b.put(str3, c17519cM115807c);
            return c17519cM115807c;
        }
        if (c17519cM115807c != null) {
            return c17519cM115807c;
        }
        m115789a(str, C16315c.m112030m().m111980b(), str2, null);
        return m115792b(z2);
    }

    /* JADX INFO: renamed from: a */
    public final void m115787a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f127092e.add(str);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m115788a(String str, String str2, String str3) {
        String str4 = "reward_" + str + "_" + str2;
        C16303a.m111877a().m111882a(str4, str3);
        f127089b.put(str4, C17519c.m115807c(str3));
        if (C16299b.m111872a() || TextUtils.isEmpty(C17519c.f127097a)) {
            return;
        }
        m115784h(C17519c.f127097a, str2);
    }

    /* JADX INFO: renamed from: a */
    public final void m115789a(String str, String str2, String str3, InterfaceC17516c interfaceC17516c) {
        try {
            if (!TextUtils.isEmpty(str3) && !this.f127092e.contains(str3)) {
                m115787a(str3);
                new C17514a().m115759a(C16315c.m112030m().m111984c(), str, str2, str3, interfaceC17516c);
                return;
            }
            C16489af.m112964a("test_reward_unit_setting", "unitID: " + str3 + " is requesting");
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m115790a(boolean z2) {
        this.f127091c = z2;
    }

    /* JADX INFO: renamed from: b */
    public final C17517a m115791b() {
        C17517a c17517a = f127088a;
        if (c17517a != null) {
            return c17517a;
        }
        String strM111880a = C16303a.m111877a().m111880a("reward_" + C16315c.m112030m().m111997k());
        if (TextUtils.isEmpty(strM111880a)) {
            m115783g(C16315c.m112030m().m111997k(), C16315c.m112030m().m111980b());
            return m115795c();
        }
        C17517a c17517aM115760a = C17517a.m115760a(strM111880a);
        if (c17517aM115760a != null) {
            if (c17517aM115760a.m115777i() + c17517aM115760a.m115770d() > System.currentTimeMillis()) {
                return c17517aM115760a;
            }
        }
        m115783g(C16315c.m112030m().m111997k(), C16315c.m112030m().m111980b());
        return m115795c();
    }

    /* JADX INFO: renamed from: b */
    public final C17519c m115792b(boolean z2) {
        C17519c c17519c = new C17519c();
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C17512b(1, 30, null));
            c17519c.m115822a((List<C17512b>) arrayList);
            c17519c.m115847m(1);
            c17519c.m115845l(1);
            c17519c.m115849n(1);
            c17519c.m115855q(1);
            c17519c.m115851o(1);
            c17519c.m115853p(1);
            c17519c.m115837h(3);
            c17519c.m115839i(80);
            c17519c.m115841j(100);
            c17519c.m115843k(0);
            c17519c.m115835g(2);
            c17519c.m115831e(-1);
            c17519c.m115869x(70);
            c17519c.m115829d(2);
            if (z2) {
                c17519c.m115827c(5);
            } else {
                c17519c.m115827c(-1);
            }
            c17519c.m115824b(0);
            c17519c.m115819a(0);
            c17519c.m115833f(1);
            c17519c.m115857r(1);
            c17519c.m115861t(3);
            ArrayList<Integer> arrayList2 = new ArrayList<>();
            arrayList2.add(4);
            arrayList2.add(6);
            c17519c.m115821a(arrayList2);
            c17519c.m115863u(1);
            c17519c.m115865v(1);
            c17519c.m115867w(60);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return c17519c;
    }

    /* JADX INFO: renamed from: b */
    public final void m115793b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f127092e.remove(str);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m115794b(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !TextUtils.isEmpty(H5DownLoadManager.getInstance().getH5ResAddress(str2))) {
            return;
        }
        m115784h(str2, str);
    }

    /* JADX INFO: renamed from: c */
    public final C17517a m115795c() {
        C17517a c17517a = new C17517a();
        HashMap map = new HashMap(5);
        map.put("1", 1000);
        map.put("9", 1000);
        map.put("8", 1000);
        HashMap map2 = new HashMap(3);
        map2.put("1", new C17513c("Virtual Item", 1));
        c17517a.m115764a(map);
        c17517a.m115767b(map2);
        c17517a.m115763a(43200L);
        c17517a.m115766b(5400L);
        c17517a.m115769c(3600L);
        c17517a.m115771d(3600L);
        c17517a.m115773e(5L);
        c17517a.m115762a(1);
        return c17517a;
    }

    /* JADX INFO: renamed from: c */
    public final void m115796c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m115780a().m115786a(C16315c.m112030m().m111997k(), str, false);
        String str2 = C17519c.f127097a;
        if (TextUtils.isEmpty(str2) || !TextUtils.isEmpty(H5DownLoadManager.getInstance().getH5ResAddress(str2))) {
            return;
        }
        m115784h(str2, str);
    }

    /* JADX INFO: renamed from: c */
    public final void m115797c(String str, String str2) {
        C16303a.m111877a().m111882a("reward_" + str, str2);
        f127088a = C17517a.m115760a(str2);
    }

    /* JADX INFO: renamed from: d */
    public final void m115798d(String str, String str2) {
        try {
            String strM111880a = C16303a.m111877a().m111880a("reward_" + str + "_" + str2);
            if (TextUtils.isEmpty(strM111880a)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strM111880a);
            jSONObject.put("current_time", System.currentTimeMillis());
            m115788a(str, str2, jSONObject.toString());
        } catch (Throwable th) {
            C16489af.m112967b("RewardSettingManager", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m115799d() {
        return this.f127091c;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m115800d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.f127092e.contains(str);
    }

    /* JADX INFO: renamed from: e */
    public final C17517a m115801e() {
        String str = "reward_" + C16315c.m112030m().m111997k();
        if (f127088a == null) {
            String strM111880a = C16303a.m111877a().m111880a(str);
            if (!TextUtils.isEmpty(strM111880a)) {
                C17517a c17517aM115760a = C17517a.m115760a(strM111880a);
                if (c17517aM115760a != null) {
                    f127088a = c17517aM115760a;
                }
                return c17517aM115760a;
            }
        }
        return f127088a;
    }

    /* JADX INFO: renamed from: e */
    public final String m115802e(String str, String str2) {
        return C16303a.m111877a().m111880a("reward_" + str + "_" + str2);
    }

    /* JADX INFO: renamed from: f */
    public final C17519c m115803f(String str, String str2) {
        String str3 = "reward_" + str + "_" + str2;
        if (f127089b.containsKey(str3)) {
            return f127089b.get(str3);
        }
        C17519c c17519cM115807c = C17519c.m115807c(C16303a.m111877a().m111880a(str3));
        if (c17519cM115807c != null) {
            f127089b.put(str3, c17519cM115807c);
        }
        return c17519cM115807c;
    }

    /* JADX INFO: renamed from: f */
    public final void m115804f(String str) {
        try {
            String strM111880a = C16303a.m111877a().m111880a("reward_" + str);
            if (TextUtils.isEmpty(strM111880a)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strM111880a);
            jSONObject.put("current_time", System.currentTimeMillis());
            m115797c(str, jSONObject.toString());
        } catch (Throwable th) {
            C16489af.m112967b("RewardSettingManager", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: g */
    public final String m115805g(String str) {
        return C16303a.m111877a().m111880a("reward_" + str);
    }
}
