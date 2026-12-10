package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import com.applovin.impl.mediation.MaxAdWaterfallInfoImpl;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.MaxNetworkResponseInfoImpl;
import com.applovin.impl.mediation.ads.AbstractC4640a;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxErrorCode;
import com.applovin.mediation.MaxNetworkResponseInfo;
import com.applovin.sdk.AppLovinSdkUtils;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.wm */
/* JADX INFO: loaded from: classes7.dex */
public class C5248wm extends AbstractRunnableC5321yl {

    /* JADX INFO: renamed from: z */
    private static final AtomicBoolean f60110z = new AtomicBoolean();

    /* JADX INFO: renamed from: h */
    private final String f60111h;

    /* JADX INFO: renamed from: i */
    private final MaxAdFormat f60112i;

    /* JADX INFO: renamed from: j */
    private final JSONObject f60113j;

    /* JADX INFO: renamed from: k */
    private final AbstractC4640a.a f60114k;

    /* JADX INFO: renamed from: l */
    private final WeakReference f60115l;

    /* JADX INFO: renamed from: m */
    private final String f60116m;

    /* JADX INFO: renamed from: n */
    private final Queue f60117n;

    /* JADX INFO: renamed from: o */
    private final Object f60118o;

    /* JADX INFO: renamed from: p */
    private final Queue f60119p;

    /* JADX INFO: renamed from: q */
    private final Object f60120q;

    /* JADX INFO: renamed from: r */
    private final int f60121r;

    /* JADX INFO: renamed from: s */
    private long f60122s;

    /* JADX INFO: renamed from: t */
    private final List f60123t;

    /* JADX INFO: renamed from: u */
    private final AtomicBoolean f60124u;

    /* JADX INFO: renamed from: v */
    private final AtomicBoolean f60125v;

    /* JADX INFO: renamed from: w */
    private final AtomicBoolean f60126w;

    /* JADX INFO: renamed from: x */
    private AbstractC4360fe f60127x;

    /* JADX INFO: renamed from: y */
    private C4407go f60128y;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.applovin.impl.wm$b */
    /* JADX INFO: loaded from: classes4.dex */
    class b extends AbstractRunnableC5321yl {

        /* JADX INFO: renamed from: h */
        private final String f60129h;

        /* JADX INFO: renamed from: i */
        private final long f60130i;

        /* JADX INFO: renamed from: j */
        private final AbstractC4360fe f60131j;

        /* JADX INFO: renamed from: k */
        private final c f60132k;

        /* JADX INFO: renamed from: l */
        private final int f60133l;

        /* JADX INFO: renamed from: com.applovin.impl.wm$b$a */
        /* JADX INFO: loaded from: classes.dex */
        class a extends AbstractC4756ne {
            a(AbstractC4640a.a aVar) {
                super(aVar);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: a */
            public /* synthetic */ void m53585a() {
                C5248wm c5248wm = C5248wm.this;
                c5248wm.m53550b(c5248wm.f60127x);
            }

            @Override // com.applovin.mediation.MaxAdListener
            public void onAdLoadFailed(String str, MaxError maxError) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - b.this.f60130i;
                C5030n unused = b.this.f60698c;
                if (C5030n.m52216a()) {
                    b.this.f60698c.m52227a(b.this.f60129h, "Ad (" + b.this.f60133l + ") failed to load in " + jElapsedRealtime + "ms for " + C5248wm.this.f60112i + " ad unit " + str + " with error: " + maxError);
                }
                b.this.m53575b("failed to load ad: " + maxError.getCode());
                b bVar = b.this;
                C5248wm.this.m53541a(bVar.f60131j, MaxNetworkResponseInfo.AdLoadState.FAILED_TO_LOAD, jElapsedRealtime, maxError);
                if (C5248wm.this.f60126w.get()) {
                    return;
                }
                if (C5248wm.this.f60127x != null) {
                    b bVar2 = b.this;
                    if (b.this.m53576b(C5248wm.this.m53554c(bVar2.f60132k))) {
                        C5248wm c5248wm = C5248wm.this;
                        c5248wm.m53550b(c5248wm.f60127x);
                        return;
                    }
                }
                b bVar3 = b.this;
                if (!C5248wm.this.m53558d(bVar3.f60132k) && C5248wm.this.f60125v.get() && C5248wm.this.f60124u.get()) {
                    C5248wm.this.m53553b(new MaxErrorImpl(-5001, "MAX returned eligible ads from mediated networks, but all ads failed to load. Inspect getWaterfall() for more info."));
                }
            }

            @Override // com.applovin.mediation.MaxAdListener
            public void onAdLoaded(MaxAd maxAd) {
            }
        }

        private b(AbstractC4360fe abstractC4360fe, c cVar) {
            super(C5248wm.this.f60697b, C5248wm.this.f60696a, C5248wm.this.f60111h);
            this.f60129h = this.f60697b + StringUtils.PROCESS_POSTFIX_DELIMITER + cVar;
            this.f60130i = SystemClock.elapsedRealtime();
            this.f60131j = abstractC4360fe;
            this.f60132k = cVar;
            this.f60133l = abstractC4360fe.m47975J() + 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m53575b(String str) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public boolean m53576b(AbstractC4360fe abstractC4360fe) {
            if (C5248wm.this.f60127x == null) {
                return false;
            }
            if (abstractC4360fe == null) {
                return true;
            }
            double dM47978N = C5248wm.this.f60127x.m47978N();
            double dM47978N2 = abstractC4360fe.m47978N();
            if (dM47978N < 0.0d || dM47978N2 < 0.0d) {
                return C5248wm.this.f60127x.m47975J() < abstractC4360fe.m47975J();
            }
            return dM47978N > dM47978N2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60129h, "Loading ad " + this.f60133l + " of " + C5248wm.this.f60121r + " from " + this.f60131j.m50515c() + " for " + C5248wm.this.f60112i + " ad unit " + C5248wm.this.f60111h);
            }
            m53575b("started to load ad");
            Context context = (Context) C5248wm.this.f60115l.get();
            Activity activityM52072m0 = context instanceof Activity ? (Activity) context : this.f60696a.m52072m0();
            this.f60696a.m52016S().m52393b(this.f60131j);
            this.f60696a.m52011P().loadThirdPartyMediatedAd(C5248wm.this.f60111h, this.f60131j, activityM52072m0, new a(C5248wm.this.f60114k));
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.wm$c */
    /* JADX INFO: loaded from: classes14.dex */
    private enum c {
        BIDDING,
        TAG
    }

    public C5248wm(String str, MaxAdFormat maxAdFormat, Map map, JSONObject jSONObject, Context context, C5018j c5018j, AbstractC4640a.a aVar) {
        super("TaskProcessMediationWaterfallV2", c5018j, str);
        this.f60117n = new LinkedList();
        this.f60118o = new Object();
        this.f60119p = new LinkedList();
        this.f60120q = new Object();
        this.f60124u = new AtomicBoolean();
        this.f60125v = new AtomicBoolean();
        this.f60126w = new AtomicBoolean();
        this.f60111h = str;
        this.f60112i = maxAdFormat;
        this.f60113j = jSONObject;
        this.f60114k = aVar;
        this.f60115l = new WeakReference(context);
        this.f60116m = JsonUtils.getString(jSONObject, "mCode", "");
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, AbstractC16378b.JSON_KEY_ADS, new JSONArray());
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            AbstractC4360fe abstractC4360feM47951a = AbstractC4360fe.m47951a(i3, map, JsonUtils.getJSONObject(jSONArray, i3, (JSONObject) null), jSONObject, c5018j);
            if (abstractC4360feM47951a.m47988X()) {
                this.f60119p.add(abstractC4360feM47951a);
            } else {
                this.f60117n.add(abstractC4360feM47951a);
            }
        }
        int size = this.f60117n.size() + this.f60119p.size();
        this.f60121r = size;
        this.f60123t = new ArrayList(size);
    }

    /* JADX INFO: renamed from: a */
    private AbstractC4360fe m53535a(c cVar) {
        return m53536a(cVar, false);
    }

    /* JADX INFO: renamed from: a */
    private AbstractC4360fe m53536a(c cVar, boolean z2) {
        AbstractC4360fe abstractC4360fe;
        AbstractC4360fe abstractC4360fe2;
        if (cVar == c.BIDDING) {
            synchronized (this.f60120q) {
                try {
                    abstractC4360fe2 = (AbstractC4360fe) (z2 ? this.f60119p.peek() : this.f60119p.poll());
                } catch (Throwable th) {
                    throw th;
                }
            }
            return abstractC4360fe2;
        }
        synchronized (this.f60118o) {
            try {
                abstractC4360fe = (AbstractC4360fe) (z2 ? this.f60117n.peek() : this.f60117n.poll());
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return abstractC4360fe;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m53540a(AbstractC4360fe abstractC4360fe, AbstractC4360fe abstractC4360fe2) {
        if (this.f60126w.compareAndSet(false, true)) {
            m53562f();
            m53564g();
            this.f60696a.m52016S().m52391a(abstractC4360fe, abstractC4360fe2);
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f60122s;
            if (C5030n.m52216a()) {
                this.f60698c.m52231d(this.f60697b, "Waterfall loaded in " + jElapsedRealtime + "ms from " + abstractC4360fe.m50515c() + " for " + this.f60112i + " ad unit " + this.f60111h);
            }
            abstractC4360fe.m47994a(new MaxAdWaterfallInfoImpl(abstractC4360fe, jElapsedRealtime, this.f60123t, this.f60116m));
            AbstractC4358fc.m47926f(this.f60114k, abstractC4360fe);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m53541a(AbstractC4360fe abstractC4360fe, MaxNetworkResponseInfo.AdLoadState adLoadState, long j3, MaxError maxError) {
        this.f60123t.add(new MaxNetworkResponseInfoImpl(adLoadState, AbstractC5351ze.m54457a(abstractC4360fe.m50511b()), abstractC4360fe.m47971F(), abstractC4360fe.m47988X(), j3, abstractC4360fe.m47967B(), maxError));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void m53553b(MaxError maxError) {
        int i3 = 0;
        if (this.f60126w.compareAndSet(false, true)) {
            if (maxError.getCode() == 204) {
                this.f60696a.m51996C().m46810c(C4207ba.f53318u);
            } else if (maxError.getCode() == -5001) {
                this.f60696a.m51996C().m46810c(C4207ba.f53319v);
            } else {
                this.f60696a.m51996C().m46810c(C4207ba.f53320w);
            }
            ArrayList arrayList = new ArrayList(this.f60123t.size());
            for (MaxNetworkResponseInfo maxNetworkResponseInfo : this.f60123t) {
                if (maxNetworkResponseInfo.getAdLoadState() == MaxNetworkResponseInfo.AdLoadState.FAILED_TO_LOAD) {
                    arrayList.add(maxNetworkResponseInfo);
                }
            }
            if (arrayList.size() > 0) {
                StringBuilder sb = new StringBuilder("======FAILED AD LOADS======");
                sb.append("\n");
                while (i3 < arrayList.size()) {
                    MaxNetworkResponseInfo maxNetworkResponseInfo2 = (MaxNetworkResponseInfo) arrayList.get(i3);
                    i3++;
                    sb.append(i3);
                    sb.append(") ");
                    sb.append(maxNetworkResponseInfo2.getMediatedNetwork().getName());
                    sb.append("\n");
                    sb.append("..code: ");
                    sb.append(maxNetworkResponseInfo2.getError().getCode());
                    sb.append("\n");
                    sb.append("..message: ");
                    sb.append(maxNetworkResponseInfo2.getError().getMessage());
                    sb.append("\n");
                }
                ((MaxErrorImpl) maxError).setAdLoadFailureInfo(sb.toString());
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f60122s;
            if (C5030n.m52216a()) {
                this.f60698c.m52231d(this.f60697b, "Waterfall failed in " + jElapsedRealtime + "ms for " + this.f60112i + " ad unit " + this.f60111h + " with error: " + maxError);
            }
            ((MaxErrorImpl) maxError).setWaterfall(new MaxAdWaterfallInfoImpl(null, JsonUtils.getString(this.f60113j, "waterfall_name", ""), JsonUtils.getString(this.f60113j, "waterfall_test_name", ""), jElapsedRealtime, this.f60123t, JsonUtils.optList(JsonUtils.getJSONArray(this.f60113j, "mwf_info_urls", null), Collections.EMPTY_LIST), this.f60116m));
            AbstractC4358fc.m47845a(this.f60114k, this.f60111h, maxError);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m53547a(Queue queue) {
        Iterator it = queue.iterator();
        while (it.hasNext()) {
            m53541a((AbstractC4360fe) it.next(), MaxNetworkResponseInfo.AdLoadState.AD_LOAD_NOT_ATTEMPTED, -1L, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m53550b(AbstractC4360fe abstractC4360fe) {
        m53540a(abstractC4360fe, (AbstractC4360fe) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m53551b(c cVar) {
        if (c.BIDDING == cVar) {
            this.f60124u.compareAndSet(false, true);
        } else if (c.TAG == cVar) {
            this.f60125v.compareAndSet(false, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public AbstractC4360fe m53554c(c cVar) {
        return m53536a(cVar, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public boolean m53558d(c cVar) {
        AbstractC4360fe abstractC4360feM53535a = m53535a(cVar);
        if (abstractC4360feM53535a == null) {
            m53551b(cVar);
            return false;
        }
        this.f60696a.m52066i0().m52699a((AbstractRunnableC5321yl) new b(abstractC4360feM53535a, cVar), C5137tm.b.MEDIATION);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void m53560e() {
        AbstractC5325yp.m54229a("MAX SDK Not Initialized In Test Mode", "Test ads may not load. Please force close and restart the app if you experience issues.", this.f60696a.m52072m0());
    }

    /* JADX INFO: renamed from: f */
    private void m53562f() {
        C4407go c4407go = this.f60128y;
        if (c4407go == null) {
            return;
        }
        c4407go.m48325a();
        this.f60128y = null;
    }

    /* JADX INFO: renamed from: g */
    private void m53564g() {
        m53547a(this.f60117n);
        m53547a(this.f60119p);
    }

    @Override // java.lang.Runnable
    public void run() {
        final MaxErrorImpl maxErrorImpl;
        this.f60122s = SystemClock.elapsedRealtime();
        if (this.f60113j.optBoolean("is_testing", false) && !this.f60696a.m52070k0().m53594c() && f60110z.compareAndSet(false, true)) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.h80
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54894b.m53560e();
                }
            });
        }
        if (this.f60121r != 0) {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Starting waterfall for " + this.f60112i.getLabel() + " ad unit " + this.f60111h + " with " + this.f60121r + " ad(s)...");
            }
            m53558d(c.TAG);
            m53558d(c.BIDDING);
            return;
        }
        if (C5030n.m52216a()) {
            this.f60698c.m52234k(this.f60697b, "No ads were returned from the server for " + this.f60112i.getLabel() + " ad unit " + this.f60111h);
        }
        AbstractC5325yp.m54228a(this.f60111h, this.f60112i, this.f60113j, this.f60696a);
        JSONObject jSONObject = JsonUtils.getJSONObject(this.f60113j, "settings", new JSONObject());
        long j3 = JsonUtils.getLong(jSONObject, "alfdcs", 0L);
        if (AbstractC5351ze.m54464a(this.f60113j, this.f60111h, this.f60696a)) {
            maxErrorImpl = new MaxErrorImpl(MaxErrorCode.INVALID_AD_UNIT_ID, "Ad Unit ID " + this.f60111h + " is invalid or disabled.\nMake sure to use an Ad Unit ID from the MAX dashboard that is enabled and configured for the current application.\nFor more information, see https://developers.applovin.com/en/getting-started#step-2-create-an-ad-unit\nNote: New ad units cannot load ads until 30-60 minutes after they are created");
            if (AbstractC5325yp.m54263c(this.f60696a) && ((Boolean) this.f60696a.m52027a(C5097sj.f58957g6)).booleanValue()) {
                j3 = 0;
            }
        } else {
            maxErrorImpl = new MaxErrorImpl(204, "MAX returned no eligible ads from any mediated networks for this app/device");
        }
        if (j3 <= 0) {
            m53553b(maxErrorImpl);
            return;
        }
        long millis = TimeUnit.SECONDS.toMillis(j3);
        Runnable runnable = new Runnable() { // from class: com.applovin.impl.i80
            @Override // java.lang.Runnable
            public final void run() {
                this.f55131b.m53553b(maxErrorImpl);
            }
        };
        if (JsonUtils.getBoolean(jSONObject, "alfdcs_iba", Boolean.FALSE).booleanValue()) {
            C5264x1.m53663a(millis, this.f60696a, runnable);
        } else {
            AppLovinSdkUtils.runOnUiThreadDelayed(runnable, millis);
        }
    }
}
