package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.applovin.sdk.AppLovinMediationProvider;
import com.json.C14170v8;
import com.json.C14207w8;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.uj */
/* JADX INFO: loaded from: classes10.dex */
public class C21055uj {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20758jj f148892a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20731ij f148893b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20920pj f148894c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C21001sj f148895d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C20974rj f148896e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final C20893oj f148897f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final C21028tj f148898g;

    /* JADX INFO: renamed from: h */
    @NonNull
    private final C20785kj f148899h;

    /* JADX INFO: renamed from: i */
    @NonNull
    private final C21136xj f148900i;

    /* JADX INFO: renamed from: j */
    @NonNull
    private final C20839mj f148901j;

    /* JADX INFO: renamed from: k */
    @NonNull
    private final C20866nj f148902k;

    /* JADX INFO: renamed from: l */
    @NonNull
    private final C20947qj f148903l;

    /* JADX INFO: renamed from: m */
    @NonNull
    private final C20004Ga f148904m;

    /* JADX INFO: renamed from: n */
    @NonNull
    private final C21190zj f148905n;

    /* JADX INFO: renamed from: o */
    @NonNull
    private final C21163yj f148906o;

    /* JADX INFO: renamed from: p */
    @NonNull
    private final C20596dj f148907p;

    /* JADX INFO: renamed from: q */
    @NonNull
    private final C20623ej f148908q;

    /* JADX INFO: renamed from: r */
    @NonNull
    private final C20650fj f148909r;

    /* JADX INFO: renamed from: s */
    @NonNull
    private final C20568cj f148910s;

    /* JADX INFO: renamed from: t */
    @NonNull
    private final C20812lj f148911t;

    /* JADX INFO: renamed from: u */
    @NonNull
    private final C20677gj f148912u;

    /* JADX INFO: renamed from: v */
    @NonNull
    private final C20704hj f148913v;

    /* JADX INFO: renamed from: w */
    @NonNull
    private final C21109wj f148914w;

    public C21055uj() {
        this(new C20812lj());
    }

    @VisibleForTesting
    public C21055uj(@NonNull C20812lj c20812lj) {
        this(c20812lj, new C20758jj(), new C20731ij(), new C20920pj(), new C21001sj(), new C20974rj(), new C20893oj(), new C21028tj(), new C20785kj(), new C21136xj(), new C20839mj(), new C20866nj(), new C20947qj(), new C20004Ga(), new C21190zj(), new C21163yj(), new C20623ej(), new C20650fj(), new C20596dj(), new C20568cj(), new C20677gj(), new C20704hj(), new C21109wj());
    }

    @VisibleForTesting
    public C21055uj(@NonNull C20812lj c20812lj, @NonNull C20758jj c20758jj, @NonNull C20731ij c20731ij, @NonNull C20920pj c20920pj, @NonNull C21001sj c21001sj, @NonNull C20974rj c20974rj, @NonNull C20893oj c20893oj, @NonNull C21028tj c21028tj, @NonNull C20785kj c20785kj, @NonNull C21136xj c21136xj, @NonNull C20839mj c20839mj, @NonNull C20866nj c20866nj, @NonNull C20947qj c20947qj, @NonNull C20004Ga c20004Ga, @NonNull C21190zj c21190zj, @NonNull C21163yj c21163yj, @NonNull C20623ej c20623ej, @NonNull C20650fj c20650fj, @NonNull C20596dj c20596dj, @NonNull C20568cj c20568cj, @NonNull C20677gj c20677gj, @NonNull C20704hj c20704hj, @NonNull C21109wj c21109wj) {
        this.f148892a = c20758jj;
        this.f148893b = c20731ij;
        this.f148894c = c20920pj;
        this.f148895d = c21001sj;
        this.f148896e = c20974rj;
        this.f148897f = c20893oj;
        this.f148898g = c21028tj;
        this.f148899h = c20785kj;
        this.f148900i = c21136xj;
        this.f148901j = c20839mj;
        this.f148902k = c20866nj;
        this.f148903l = c20947qj;
        this.f148904m = c20004Ga;
        this.f148905n = c21190zj;
        this.f148906o = c21163yj;
        this.f148908q = c20623ej;
        this.f148909r = c20650fj;
        this.f148907p = c20596dj;
        this.f148910s = c20568cj;
        this.f148911t = c20812lj;
        this.f148912u = c20677gj;
        this.f148913v = c20704hj;
        this.f148914w = c21109wj;
    }

    /* JADX INFO: renamed from: a */
    private void m133125a(C21082vj c21082vj, C21166ym.a aVar) throws JSONException {
        long jOptLong;
        long jOptLong2;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3 = aVar.optJSONObject("queries");
        if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject3.optJSONObject("list")) != null) {
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("sdk_list");
            if (jSONObjectOptJSONObject4 != null) {
                c21082vj.m133272h(jSONObjectOptJSONObject4.optString("url", null));
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject2.optJSONObject("host");
            if (jSONObjectOptJSONObject5 != null) {
                c21082vj.m133246a(jSONObjectOptJSONObject5.optString("url", null));
            }
        }
        Object jSONObject = new JSONObject();
        try {
            jSONObject = aVar.get("distribution_customization");
        } catch (Throwable unused) {
        }
        JSONObject jSONObjectOptJSONObject6 = ((JSONObject) jSONObject).optJSONObject("clids");
        if (jSONObjectOptJSONObject6 != null) {
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObjectOptJSONObject6.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject6.optJSONObject(next);
                if (jSONObjectOptJSONObject7 != null && jSONObjectOptJSONObject7.has("value")) {
                    map.put(next, jSONObjectOptJSONObject7.getString("value"));
                }
            }
            c21082vj.m133263e(C21166ym.m133494c(map));
        }
        JSONObject jSONObjectOptJSONObject8 = aVar.optJSONObject(CommonUrlParts.LOCALE);
        c21082vj.m133253b((jSONObjectOptJSONObject8 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject8.optJSONObject(ImpressionData.IMPRESSION_DATA_KEY_COUNTRY)) == null || !jSONObjectOptJSONObject.optBoolean("reliable", false)) ? "" : jSONObjectOptJSONObject.optString("value", ""));
        JSONObject jSONObjectOptJSONObject9 = aVar.optJSONObject("time");
        if (jSONObjectOptJSONObject9 != null) {
            try {
                c21082vj.m133245a(Long.valueOf(jSONObjectOptJSONObject9.getLong("max_valid_difference_seconds")));
            } catch (Throwable unused2) {
            }
        }
        C20782kg.r rVar = new C20782kg.r();
        JSONObject jSONObjectOptJSONObject10 = aVar.optJSONObject("stat_sending");
        if (jSONObjectOptJSONObject10 != null) {
            rVar.f148045b = C21166ym.m133463a(C21166ym.m133496d(jSONObjectOptJSONObject10, "disabled_reporting_interval_seconds"), TimeUnit.SECONDS, rVar.f148045b);
        }
        c21082vj.m133234a(this.f148904m.mo130023a(rVar));
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObjectOptJSONObject11 = aVar.optJSONObject("mediascope_api_keys");
        if (jSONObjectOptJSONObject11 != null && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject11.optJSONArray("list")) != null) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                try {
                    arrayList.add(jSONArrayOptJSONArray2.getString(i3));
                } catch (Throwable unused3) {
                }
            }
        }
        c21082vj.m133261d(arrayList);
        this.f148893b.m132284a(c21082vj, aVar);
        this.f148892a.m132378a(c21082vj, aVar);
        this.f148894c.getClass();
        JSONObject jSONObjectOptJSONObject12 = aVar.optJSONObject("permissions");
        if (jSONObjectOptJSONObject12 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject12.optJSONArray("list")) != null) {
            for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                JSONObject jSONObjectOptJSONObject13 = jSONArrayOptJSONArray.optJSONObject(i4);
                if (jSONObjectOptJSONObject13 != null) {
                    String strOptString = jSONObjectOptJSONObject13.optString("name");
                    boolean zOptBoolean = jSONObjectOptJSONObject13.optBoolean("enabled");
                    if (TextUtils.isEmpty(strOptString)) {
                        c21082vj.m133247a("", false);
                    } else {
                        c21082vj.m133247a(strOptString, zOptBoolean);
                    }
                }
            }
        }
        this.f148895d.m132992a(c21082vj, aVar);
        this.f148896e.getClass();
        C20782kg c20782kg = new C20782kg();
        JSONObject jSONObjectOptJSONObject14 = aVar.optJSONObject("retry_policy");
        int iOptInt = c20782kg.f147891K;
        int iOptInt2 = c20782kg.f147892L;
        if (jSONObjectOptJSONObject14 != null) {
            iOptInt = jSONObjectOptJSONObject14.optInt("max_interval_seconds", iOptInt);
            iOptInt2 = jSONObjectOptJSONObject14.optInt("exponential_multiplier", c20782kg.f147892L);
        }
        c21082vj.m133227a(new C19912Ci(iOptInt, iOptInt2));
        this.f148897f.getClass();
        if (c21082vj.m133262e().f148668c) {
            JSONObject jSONObjectOptJSONObject15 = aVar.optJSONObject("permissions_collecting");
            C20782kg.m mVar = new C20782kg.m();
            if (jSONObjectOptJSONObject15 != null) {
                jOptLong = jSONObjectOptJSONObject15.optLong("check_interval_seconds", mVar.f148018b);
                jOptLong2 = jSONObjectOptJSONObject15.optLong("force_send_interval_seconds", mVar.f148019c);
            } else {
                jOptLong = mVar.f148018b;
                jOptLong2 = mVar.f148019c;
            }
            c21082vj.m133226a(new C19862Ai(jOptLong, jOptLong2));
        }
        this.f148898g.m133066a(c21082vj, aVar);
        this.f148899h.m132522a(c21082vj, aVar);
        this.f148901j.m132623a(c21082vj, aVar);
        this.f148902k.getClass();
        if (c21082vj.m133262e().f148674i) {
            C21046ua c21046ua = new C21046ua();
            C20782kg.y yVar = new C20782kg.y();
            JSONObject jSONObjectOptJSONObject16 = aVar.optJSONObject("wakeup");
            if (jSONObjectOptJSONObject16 != null) {
                yVar.f148079b = C21166ym.m133463a(C21166ym.m133496d(jSONObjectOptJSONObject16, "collection_duration_seconds"), TimeUnit.SECONDS, yVar.f148079b);
                yVar.f148080c = C21166ym.m133481a(jSONObjectOptJSONObject16, "aggressive_relaunch", yVar.f148080c);
                JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject16.optJSONArray("collection_interval_ranges_seconds");
                C20782kg.y.a[] aVarArr = yVar.f148081d;
                if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                    try {
                        aVarArr = new C20782kg.y.a[jSONArrayOptJSONArray3.length()];
                        for (int i5 = 0; i5 < jSONArrayOptJSONArray3.length(); i5++) {
                            aVarArr[i5] = new C20782kg.y.a();
                            JSONObject jSONObject2 = jSONArrayOptJSONArray3.getJSONObject(i5);
                            C20782kg.y.a aVar2 = aVarArr[i5];
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            aVar2.f148083b = timeUnit.toMillis(jSONObject2.getLong("min"));
                            aVarArr[i5].f148084c = timeUnit.toMillis(jSONObject2.getLong(AppLovinMediationProvider.MAX));
                        }
                    } catch (Throwable unused4) {
                    }
                }
                yVar.f148081d = aVarArr;
            }
            c21082vj.m133229a(c21046ua.mo130023a(yVar));
        }
        this.f148903l.m132825a(c21082vj, aVar);
        this.f148905n.m133539a(c21082vj, aVar);
        c21082vj.m133252b(this.f148906o.m133462a(aVar, "ui_event_sending", C21090w0.m133304b()));
        c21082vj.m133256c(this.f148906o.m133462a(aVar, "ui_raw_event_sending", C21090w0.m133304b()));
        c21082vj.m133232a(this.f148906o.m133462a(aVar, "ui_collecting_for_bridge", C21090w0.m133303a()));
        this.f148907p.m131982a(c21082vj, aVar);
        c21082vj.m133235a(this.f148900i.m133390a(aVar, "throttling"));
        c21082vj.m133240a(this.f148908q.m132038a(aVar));
        this.f148909r.m132128a(c21082vj, aVar);
        this.f148910s.getClass();
        JSONObject jSONObjectOptJSONObject17 = aVar.optJSONObject(C14207w8.ATTRIBUTION);
        if (jSONObjectOptJSONObject17 != null) {
            ArrayList arrayList2 = new ArrayList();
            JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject17.optJSONArray("deeplink_conditions");
            if (jSONArrayOptJSONArray4 != null) {
                for (int i6 = 0; i6 < jSONArrayOptJSONArray4.length(); i6++) {
                    JSONObject jSONObjectOptJSONObject18 = jSONArrayOptJSONArray4.optJSONObject(i6);
                    String strOptString2 = jSONObjectOptJSONObject18.optString(C14170v8.h.f104159W, null);
                    if (!TextUtils.isEmpty(strOptString2)) {
                        String strOptString3 = jSONObjectOptJSONObject18.optString("value", null);
                        arrayList2.add(new Pair(strOptString2, strOptString3 == null ? null : new C20892oi.a(strOptString3)));
                    }
                }
            }
            c21082vj.m133238a(new C20892oi(arrayList2));
        }
        this.f148912u.m132188a(c21082vj, aVar);
        if (c21082vj.m133262e().f148689x) {
            this.f148913v.m132240a(c21082vj, aVar);
        }
        this.f148914w.m133345a(c21082vj, aVar);
    }

    /* JADX INFO: renamed from: a */
    public C21082vj m133126a(byte[] bArr) {
        String strOptString;
        String strOptString2;
        C21082vj c21082vj = new C21082vj();
        try {
            this.f148911t.getClass();
            C21166ym.a aVar = new C21166ym.a(new String(bArr, C16907C.UTF8_NAME));
            JSONObject jSONObjectOptJSONObject = aVar.optJSONObject("device_id");
            if (jSONObjectOptJSONObject != null) {
                strOptString = jSONObjectOptJSONObject.optString("hash");
                strOptString2 = jSONObjectOptJSONObject.optString("value");
            } else {
                strOptString = "";
                strOptString2 = "";
            }
            c21082vj.m133260d(strOptString2);
            c21082vj.m133257c(strOptString);
            m133125a(c21082vj, aVar);
            c21082vj.m133243a(C21082vj.a.OK);
            return c21082vj;
        } catch (Throwable unused) {
            C21082vj c21082vj2 = new C21082vj();
            c21082vj2.m133243a(C21082vj.a.BAD);
            return c21082vj2;
        }
    }
}
