package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.fm */
/* JADX INFO: loaded from: classes13.dex */
public class C4368fm extends AbstractRunnableC5321yl {

    /* JADX INFO: renamed from: m */
    private static JSONObject f54465m;

    /* JADX INFO: renamed from: n */
    private static final Object f54466n = new Object();

    /* JADX INFO: renamed from: o */
    private static final Map f54467o = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: h */
    private final String f54468h;

    /* JADX INFO: renamed from: i */
    private final MaxAdFormat f54469i;

    /* JADX INFO: renamed from: j */
    private final Map f54470j;

    /* JADX INFO: renamed from: k */
    private final Context f54471k;

    /* JADX INFO: renamed from: l */
    private final b f54472l;

    /* JADX INFO: renamed from: com.applovin.impl.fm$b */
    /* JADX INFO: loaded from: classes14.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo48056a(JSONArray jSONArray);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.applovin.impl.fm$c */
    /* JADX INFO: loaded from: classes8.dex */
    static class c implements C5319yj.a, Runnable {

        /* JADX INFO: renamed from: a */
        private final b f54473a;

        /* JADX INFO: renamed from: b */
        private final Object f54474b;

        /* JADX INFO: renamed from: c */
        private int f54475c;

        /* JADX INFO: renamed from: d */
        private final AtomicBoolean f54476d;

        /* JADX INFO: renamed from: f */
        private final Collection f54477f;

        /* JADX INFO: renamed from: g */
        private final C5018j f54478g;

        /* JADX INFO: renamed from: h */
        private final C5030n f54479h;

        private c(int i3, b bVar, C5018j c5018j) {
            this.f54475c = i3;
            this.f54473a = bVar;
            this.f54478g = c5018j;
            this.f54479h = c5018j.m52003I();
            this.f54474b = new Object();
            this.f54477f = new ArrayList(i3);
            this.f54476d = new AtomicBoolean();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m48057a() {
            ArrayList<C5319yj> arrayList;
            synchronized (this.f54474b) {
                arrayList = new ArrayList(this.f54477f);
            }
            JSONArray jSONArray = new JSONArray();
            for (C5319yj c5319yj : arrayList) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    C5356zj c5356zjM54178f = c5319yj.m54178f();
                    jSONObject.put("name", c5356zjM54178f.m50515c());
                    jSONObject.put("class", c5356zjM54178f.m50511b());
                    jSONObject.put("adapter_version", c5319yj.m54173a());
                    jSONObject.put("sdk_version", c5319yj.m54176d());
                    JSONObject jSONObject2 = new JSONObject();
                    MaxError maxErrorM54175c = c5319yj.m54175c();
                    if (maxErrorM54175c != null) {
                        jSONObject2.put("error_message", maxErrorM54175c.getMessage());
                    } else {
                        jSONObject2.put("signal", c5319yj.m54177e());
                    }
                    jSONObject2.put("signal_collection_time_ms", c5319yj.m54174b());
                    jSONObject2.put("is_cached", c5319yj.m54179g());
                    jSONObject.put("data", jSONObject2);
                    jSONArray.put(jSONObject);
                    if (C5030n.m52216a()) {
                        this.f54479h.m52227a("TaskCollectSignals", "Collected signal from " + c5356zjM54178f);
                    }
                } catch (JSONException e3) {
                    if (C5030n.m52216a()) {
                        this.f54479h.m52228a("TaskCollectSignals", "Failed to create signal data", e3);
                    }
                    this.f54478g.m51997D().m49517a("TaskCollectSignals", "createSignalsData", e3);
                }
            }
            m48059a(jSONArray);
        }

        /* JADX INFO: renamed from: a */
        private void m48059a(JSONArray jSONArray) {
            b bVar = this.f54473a;
            if (bVar != null) {
                bVar.mo48056a(jSONArray);
            }
        }

        @Override // com.applovin.impl.C5319yj.a
        /* JADX INFO: renamed from: a */
        public void mo48060a(C5319yj c5319yj) {
            boolean z2;
            synchronized (this.f54474b) {
                this.f54477f.add(c5319yj);
                int i3 = this.f54475c - 1;
                this.f54475c = i3;
                z2 = i3 < 1;
            }
            if (z2 && this.f54476d.compareAndSet(false, true)) {
                if (AbstractC5325yp.m54279h() && ((Boolean) this.f54478g.m52027a(C5097sj.f58842R)).booleanValue()) {
                    this.f54478g.m52066i0().m52699a((AbstractRunnableC5321yl) new C4516jn(this.f54478g, "handleSignalCollectionCompleted", new Runnable() { // from class: com.applovin.impl.gx
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f54808b.m48057a();
                        }
                    }), C5137tm.b.MEDIATION);
                } else {
                    m48057a();
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f54476d.compareAndSet(false, true)) {
                m48057a();
            }
        }
    }

    public C4368fm(String str, MaxAdFormat maxAdFormat, Map map, Context context, C5018j c5018j, b bVar) {
        super("TaskCollectSignals", c5018j);
        this.f54468h = str;
        this.f54469i = maxAdFormat;
        this.f54470j = map;
        this.f54471k = context;
        this.f54472l = bVar;
    }

    /* JADX INFO: renamed from: a */
    private void m48048a(final C5356zj c5356zj, final C5319yj.a aVar) {
        if (c5356zj.m50537r()) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.fx
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54585b.m48053b(c5356zj, aVar);
                }
            });
        } else {
            this.f60696a.m52011P().collectSignal(this.f54468h, this.f54469i, c5356zj, this.f54471k, aVar);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m48049a(String str, Throwable th) {
        if (C5030n.m52216a()) {
            this.f60698c.m52228a(this.f60697b, "No signals collected: " + str, th);
        }
        b bVar = this.f54472l;
        if (bVar != null) {
            bVar.mo48056a(new JSONArray());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m48050a(JSONArray jSONArray, JSONObject jSONObject) throws JSONException {
        c cVar = new c(jSONArray.length(), this.f54472l, this.f60696a);
        this.f60696a.m52066i0().m52700a(new C4516jn(this.f60696a, "timeoutCollectSignal", cVar), C5137tm.b.TIMEOUT, ((Long) this.f60696a.m52027a(AbstractC5166ue.f59587M6)).longValue());
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            m48048a(new C5356zj(this.f54470j, jSONArray.getJSONObject(i3), jSONObject, this.f60696a), cVar);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m48051a(JSONObject jSONObject) {
        synchronized (f54466n) {
            f54465m = jSONObject;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m48052a(JSONObject jSONObject, C5018j c5018j) {
        try {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "ad_unit_signal_providers", (JSONObject) null);
            if (jSONObject2 != null) {
                for (String str : JsonUtils.toList(jSONObject2.names())) {
                    f54467o.put(str, new HashSet(JsonUtils.getList(jSONObject2, str, null)));
                }
            }
        } catch (JSONException e3) {
            C5030n.m52220c("TaskCollectSignals", "Failed to parse ad unit signal providers for JSON object: " + jSONObject, e3);
            c5018j.m51997D().m49517a("TaskCollectSignals", "parseAdUnitSignalProvidersJSON", e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m48053b(C5356zj c5356zj, C5319yj.a aVar) {
        this.f60696a.m52011P().collectSignal(this.f54468h, this.f54469i, c5356zj, this.f54471k, aVar);
    }

    /* JADX INFO: renamed from: b */
    private void m48054b(JSONArray jSONArray, JSONObject jSONObject) throws JSONException {
        Set set = (Set) f54467o.get(this.f54468h);
        if (set == null || set.isEmpty()) {
            m48049a("No signal providers found for ad unit: " + this.f54468h, (Throwable) null);
            return;
        }
        JSONArray jSONArray2 = new JSONArray();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i3);
            if (set.contains(JsonUtils.getString(jSONObject2, "name", null))) {
                jSONArray2.put(jSONObject2);
            }
        }
        m48050a(jSONArray2, jSONObject);
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONArray jSONArray;
        try {
            synchronized (f54466n) {
                jSONArray = JsonUtils.getJSONArray(f54465m, "signal_providers", null);
            }
            if (jSONArray != null && jSONArray.length() > 0) {
                if (f54467o.size() > 0) {
                    m48054b(jSONArray, f54465m);
                    return;
                } else {
                    m48050a(jSONArray, f54465m);
                    return;
                }
            }
            if (C5030n.m52216a()) {
                this.f60698c.m52234k(this.f60697b, "Unable to find cached signal providers, fetching signal providers from SharedPreferences.");
            }
            JSONObject jSONObject = new JSONObject((String) this.f60696a.m52029a(C5171uj.f59637F, JsonUtils.EMPTY_JSON));
            JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject, "signal_providers", null);
            if (jSONArray2 != null && jSONArray2.length() != 0) {
                if (f54467o.size() > 0) {
                    m48054b(jSONArray2, jSONObject);
                    return;
                } else {
                    m48050a(jSONArray2, jSONObject);
                    return;
                }
            }
            m48049a("No signal providers found", (Throwable) null);
        } catch (InterruptedException e3) {
            m48049a("Failed to wait for signals", e3);
            this.f60696a.m51997D().m49517a("TaskCollectSignals", "waitForSignals", e3);
        } catch (JSONException e4) {
            m48049a("Failed to parse signals JSON", e4);
            this.f60696a.m51997D().m49517a("TaskCollectSignals", "parseSignalsJSON", e4);
        } catch (Throwable th) {
            m48049a("Failed to collect signals", th);
            this.f60696a.m51997D().m49517a("TaskCollectSignals", "collectSignals", th);
        }
    }
}
