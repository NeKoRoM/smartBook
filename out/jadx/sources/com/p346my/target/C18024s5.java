package com.p346my.target;

import android.content.Context;
import android.util.Base64;
import com.json.C12918ad;
import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.s5 */
/* JADX INFO: loaded from: classes8.dex */
public final class C18024s5 {

    /* JADX INFO: renamed from: a */
    public final Map f129130a;

    /* JADX INFO: renamed from: b */
    public final Map f129131b;

    /* JADX INFO: renamed from: c */
    public final long f129132c;

    /* JADX INFO: renamed from: d */
    public final int f129133d;

    /* JADX INFO: renamed from: e */
    public boolean f129134e;

    /* JADX INFO: renamed from: com.my.target.s5$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f129135a;

        /* JADX INFO: renamed from: b */
        public boolean f129136b = false;

        public a(int i3) {
            this.f129135a = i3;
        }

        /* JADX INFO: renamed from: a */
        public C18024s5 m117904a() {
            C18024s5 c18024s5 = new C18024s5(this.f129135a, "myTarget", 0);
            c18024s5.m117900a(this.f129136b);
            return c18024s5;
        }

        /* JADX INFO: renamed from: a */
        public C18024s5 m117905a(String str, float f3) {
            C18024s5 c18024s5 = new C18024s5(this.f129135a, str, 5);
            c18024s5.m117900a(this.f129136b);
            c18024s5.f129130a.put(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, Float.valueOf(f3));
            return c18024s5;
        }

        /* JADX INFO: renamed from: a */
        public void m117906a(boolean z2) {
            this.f129136b = z2;
        }

        /* JADX INFO: renamed from: b */
        public C18024s5 m117907b() {
            C18024s5 c18024s5 = new C18024s5(this.f129135a, "myTarget", 4);
            c18024s5.m117900a(this.f129136b);
            return c18024s5;
        }
    }

    public C18024s5(int i3, String str, int i4) {
        HashMap map = new HashMap();
        this.f129130a = map;
        this.f129131b = new HashMap();
        this.f129133d = i4;
        this.f129132c = System.currentTimeMillis();
        map.put("slot", Integer.valueOf(i3));
        map.put("network", str);
    }

    /* JADX INFO: renamed from: a */
    public static a m117896a(int i3) {
        return new a(i3);
    }

    /* JADX INFO: renamed from: a */
    public String m117897a() {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry entry : this.f129130a.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            JSONArray jSONArray = new JSONArray();
            jSONObject.put("events", jSONArray);
            for (Map.Entry entry2 : this.f129131b.entrySet()) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("type", entry2.getKey());
                jSONObject2.put("value", entry2.getValue());
                jSONArray.put(jSONObject2);
            }
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: a */
    public void m117898a(int i3, long j3) {
        Long l2 = (Long) this.f129131b.get(Integer.valueOf(i3));
        if (l2 != null) {
            j3 += l2.longValue();
        }
        m117902b(i3, j3);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m117899a(Context context) {
        String strM117897a = m117897a();
        AbstractC17864ja.m117087a("MetricMessage: Send metrics message - \n " + strM117897a);
        C17696a2.m116404a().m116485a("https://ad.mail.ru/sdk/ms/", Base64.encodeToString(strM117897a.getBytes(StandardCharsets.UTF_8), 0), context);
    }

    /* JADX INFO: renamed from: a */
    public void m117900a(boolean z2) {
        this.f129134e = z2;
    }

    /* JADX INFO: renamed from: b */
    public void m117901b() {
        m117902b(this.f129133d, System.currentTimeMillis() - this.f129132c);
    }

    /* JADX INFO: renamed from: b */
    public void m117902b(int i3, long j3) {
        this.f129131b.put(Integer.valueOf(i3), Long.valueOf(j3));
    }

    /* JADX INFO: renamed from: b */
    public void m117903b(final Context context) {
        if (!this.f129134e) {
            AbstractC17864ja.m117087a("MetricMessage: Metrics sending disabled");
            return;
        }
        if (this.f129131b.isEmpty()) {
            AbstractC17864ja.m117087a("MetricMessage: Metrics not send: empty");
            return;
        }
        C17855j1 c17855j1M117715a = C18003r1.m117713b().m117715a();
        if (c17855j1M117715a == null) {
            AbstractC17864ja.m117087a("MetricMessage: Metrics not send: basic info not collected");
            return;
        }
        this.f129130a.put("instanceId", c17855j1M117715a.f128297a);
        this.f129130a.put(C12918ad.f95495y, c17855j1M117715a.f128298b);
        this.f129130a.put("osver", c17855j1M117715a.f128299c);
        this.f129130a.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, c17855j1M117715a.f128300d);
        this.f129130a.put("appver", c17855j1M117715a.f128301e);
        this.f129130a.put("sdkver", c17855j1M117715a.f128302f);
        AbstractC17733c0.m116552d(new Runnable() { // from class: com.my.target.oe
            @Override // java.lang.Runnable
            public final void run() {
                this.f128770b.m117899a(context);
            }
        });
    }
}
