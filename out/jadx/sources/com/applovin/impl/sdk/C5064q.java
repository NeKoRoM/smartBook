package com.applovin.impl.sdk;

import android.adservices.measurement.MeasurementManager;
import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import android.adservices.topics.TopicsManager;
import android.content.Context;
import android.net.Uri;
import android.os.OutcomeReceiver;
import android.text.TextUtils;
import android.view.InputEvent;
import androidx.privacysandbox.ads.adservices.measurement.AbstractC3239c0;
import androidx.privacysandbox.ads.adservices.measurement.AbstractC3241d0;
import androidx.privacysandbox.ads.adservices.topics.AbstractC3269a;
import androidx.privacysandbox.ads.adservices.topics.AbstractC3270b;
import androidx.privacysandbox.ads.adservices.topics.AbstractC3271c;
import androidx.privacysandbox.ads.adservices.topics.AbstractC3275g;
import androidx.privacysandbox.ads.adservices.topics.AbstractC3277i;
import com.applovin.impl.AbstractC5243wh;
import com.applovin.impl.C4516jn;
import com.applovin.impl.C5097sj;
import com.applovin.impl.C5137tm;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.sdk.q */
/* JADX INFO: loaded from: classes5.dex */
public class C5064q {

    /* JADX INFO: renamed from: a */
    private final C5018j f58572a;

    /* JADX INFO: renamed from: b */
    private final Executor f58573b;

    /* JADX INFO: renamed from: e */
    private final MeasurementManager f58576e;

    /* JADX INFO: renamed from: h */
    private final TopicsManager f58579h;

    /* JADX INFO: renamed from: c */
    private final Set f58574c = new HashSet();

    /* JADX INFO: renamed from: d */
    private final Object f58575d = new Object();

    /* JADX INFO: renamed from: f */
    private final AtomicReference f58577f = new AtomicReference(new JSONArray());

    /* JADX INFO: renamed from: g */
    private final d f58578g = new d(this, null);

    /* JADX INFO: renamed from: com.applovin.impl.sdk.q$a */
    /* JADX INFO: loaded from: classes11.dex */
    class a implements OutcomeReceiver {
        a() {
        }

        @Override // android.os.OutcomeReceiver
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onError(Exception exc) {
            C5064q.this.f58572a.m52003I();
            if (C5030n.m52216a()) {
                C5064q.this.f58572a.m52003I().m52228a("PrivacySandboxService", "Failed to register impression", exc);
            }
        }

        @Override // android.os.OutcomeReceiver
        public void onResult(Object obj) {
            C5064q.this.f58572a.m52003I();
            if (C5030n.m52216a()) {
                C5064q.this.f58572a.m52003I().m52227a("PrivacySandboxService", "Successfully registered impression");
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.sdk.q$b */
    /* JADX INFO: loaded from: classes13.dex */
    class b implements OutcomeReceiver {
        b() {
        }

        @Override // android.os.OutcomeReceiver
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onError(Exception exc) {
            C5064q.this.f58572a.m52003I();
            if (C5030n.m52216a()) {
                C5064q.this.f58572a.m52003I().m52228a("PrivacySandboxService", "Failed to register click", exc);
            }
        }

        @Override // android.os.OutcomeReceiver
        public void onResult(Object obj) {
            C5064q.this.f58572a.m52003I();
            if (C5030n.m52216a()) {
                C5064q.this.f58572a.m52003I().m52227a("PrivacySandboxService", "Successfully registered click");
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.sdk.q$c */
    /* JADX INFO: loaded from: classes11.dex */
    class c implements OutcomeReceiver {
        c() {
        }

        @Override // android.os.OutcomeReceiver
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onError(Exception exc) {
            C5064q.this.f58572a.m52003I();
            if (C5030n.m52216a()) {
                C5064q.this.f58572a.m52003I().m52228a("PrivacySandboxService", "Failed to register conversion", exc);
            }
        }

        @Override // android.os.OutcomeReceiver
        public void onResult(Object obj) {
            C5064q.this.f58572a.m52003I();
            if (C5030n.m52216a()) {
                C5064q.this.f58572a.m52003I().m52227a("PrivacySandboxService", "Successfully registered conversion");
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.sdk.q$d */
    /* JADX INFO: loaded from: classes13.dex */
    private class d implements OutcomeReceiver {
        private d() {
        }

        /* synthetic */ d(C5064q c5064q, a aVar) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public void m52433a(GetTopicsResponse getTopicsResponse) {
            List topics = getTopicsResponse.getTopics();
            int size = topics.size();
            C5064q.this.f58572a.m52003I();
            if (C5030n.m52216a()) {
                C5064q.this.f58572a.m52003I().m52231d("PrivacySandboxService", size + " topic(s) received");
            }
            JSONArray jSONArray = new JSONArray();
            Iterator it = topics.iterator();
            while (it.hasNext()) {
                Topic topicM39424a = AbstractC3277i.m39424a(it.next());
                JSONObject jSONObject = new JSONObject();
                JsonUtils.putInt(jSONObject, "id", topicM39424a.getTopicId());
                JsonUtils.putLong(jSONObject, "model", topicM39424a.getModelVersion());
                JsonUtils.putLong(jSONObject, "taxonomy", topicM39424a.getTaxonomyVersion());
                jSONArray.put(jSONObject);
            }
            C5064q.this.f58577f.set(jSONArray);
            C5064q.this.m52421b(((Boolean) C5064q.this.f58572a.m52027a(C5097sj.f59101y6)).booleanValue(), ((Long) C5064q.this.f58572a.m52027a(C5097sj.f59085w6)).longValue());
        }

        @Override // android.os.OutcomeReceiver
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onError(Exception exc) {
            String str;
            Long l2 = (Long) C5064q.this.f58572a.m52027a(C5097sj.f59093x6);
            boolean z2 = l2.longValue() == -1;
            C5064q.this.f58572a.m52003I();
            if (C5030n.m52216a()) {
                C5030n c5030nM52003I = C5064q.this.f58572a.m52003I();
                StringBuilder sb = new StringBuilder();
                sb.append("Failed to retrieve topics");
                if (z2) {
                    str = "";
                } else {
                    str = ", retrying in " + l2 + " ms";
                }
                sb.append(str);
                c5030nM52003I.m52228a("PrivacySandboxService", sb.toString(), exc);
            }
            if (z2) {
                return;
            }
            C5064q.this.m52421b(((Boolean) C5064q.this.f58572a.m52027a(C5097sj.f59109z6)).booleanValue(), l2.longValue());
        }

        @Override // android.os.OutcomeReceiver
        public /* bridge */ /* synthetic */ void onResult(Object obj) {
            m52433a(AbstractC3275g.m39422a(obj));
        }
    }

    protected C5064q(C5018j c5018j) {
        this.f58572a = c5018j;
        this.f58573b = c5018j.m52066i0().m52695a();
        Context contextM51984m = C5018j.m51984m();
        this.f58576e = AbstractC3241d0.m39372a(contextM51984m.getSystemService(AbstractC3239c0.m39370a()));
        this.f58579h = AbstractC3270b.m39417a(contextM51984m.getSystemService(AbstractC3269a.m39416a()));
        if (((Boolean) c5018j.m52027a(C5097sj.f59077v6)).booleanValue()) {
            m52421b(((Boolean) c5018j.m52027a(C5097sj.f59101y6)).booleanValue(), 0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m52411a(GetTopicsRequest getTopicsRequest) {
        this.f58579h.getTopics(getTopicsRequest, this.f58573b, this.f58578g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m52414a(String str) {
        if (TextUtils.isEmpty(str) || this.f58576e == null || !AbstractC5243wh.m53505e(C5018j.f58288v0)) {
            return;
        }
        this.f58572a.m52003I();
        if (C5030n.m52216a()) {
            this.f58572a.m52003I().m52227a("PrivacySandboxService", "Registering conversion: " + str);
        }
        this.f58576e.registerTrigger(Uri.parse(str), this.f58573b, new c());
    }

    /* JADX INFO: renamed from: a */
    private void m52415a(String str, Runnable runnable) {
        try {
            this.f58572a.m52003I();
            if (C5030n.m52216a()) {
                this.f58572a.m52003I().m52227a("PrivacySandboxService", "Running operation: " + str);
            }
            runnable.run();
        } catch (Throwable th) {
            this.f58572a.m52003I();
            if (C5030n.m52216a()) {
                this.f58572a.m52003I().m52228a("PrivacySandboxService", "Failed to run operation: " + str, th);
            }
            if (m52423c(str)) {
                this.f58572a.m51997D().m49517a("PrivacySandboxService", str, th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m52416a(List list) {
        if (list == null || list.isEmpty() || this.f58576e == null || !AbstractC5243wh.m53505e(C5018j.f58288v0)) {
            return;
        }
        this.f58572a.m52003I();
        if (C5030n.m52216a()) {
            this.f58572a.m52003I().m52227a("PrivacySandboxService", "Registering impression...");
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.f58576e.registerSource(Uri.parse((String) it.next()), null, this.f58573b, new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m52417a(List list, InputEvent inputEvent) {
        if (list == null || list.isEmpty() || this.f58576e == null || !AbstractC5243wh.m53505e(C5018j.f58288v0)) {
            return;
        }
        this.f58572a.m52003I();
        if (C5030n.m52216a()) {
            this.f58572a.m52003I().m52227a("PrivacySandboxService", "Registering click...");
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.f58576e.registerSource(Uri.parse((String) it.next()), inputEvent, this.f58573b, new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m52418a(boolean z2, long j3) {
        if (this.f58579h == null) {
            return;
        }
        final GetTopicsRequest getTopicsRequestBuild = AbstractC3271c.m39418a().setShouldRecordObservation(z2).setAdsSdkName("AppLovin").build();
        if (j3 <= 0) {
            this.f58579h.getTopics(getTopicsRequestBuild, this.f58573b, this.f58578g);
        } else {
            this.f58572a.m52066i0().m52700a(new C4516jn(this.f58572a, true, "getTopics", new Runnable() { // from class: com.applovin.impl.sdk.m1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58417b.m52411a(getTopicsRequestBuild);
                }
            }), C5137tm.b.OTHER, j3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m52421b(final boolean z2, final long j3) {
        m52415a("retrieve topics", new Runnable() { // from class: com.applovin.impl.sdk.n1
            @Override // java.lang.Runnable
            public final void run() {
                this.f58422b.m52418a(z2, j3);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    private boolean m52423c(String str) {
        synchronized (this.f58575d) {
            try {
                if (this.f58574c.contains(str)) {
                    return false;
                }
                this.f58574c.add(str);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public JSONArray m52426a() {
        return (JSONArray) this.f58577f.get();
    }

    /* JADX INFO: renamed from: b */
    public void m52427b(final String str) {
        m52415a("register conversion trigger event", new Runnable() { // from class: com.applovin.impl.sdk.k1
            @Override // java.lang.Runnable
            public final void run() {
                this.f58393b.m52414a(str);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public void m52428b(final List list) {
        m52415a("register impression", new Runnable() { // from class: com.applovin.impl.sdk.j1
            @Override // java.lang.Runnable
            public final void run() {
                this.f58372b.m52416a(list);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public void m52429b(final List list, final InputEvent inputEvent) {
        m52415a("register click", new Runnable() { // from class: com.applovin.impl.sdk.l1
            @Override // java.lang.Runnable
            public final void run() {
                this.f58402b.m52417a(list, inputEvent);
            }
        });
    }
}
