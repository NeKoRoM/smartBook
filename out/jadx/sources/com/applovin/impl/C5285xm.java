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
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.xm */
/* JADX INFO: loaded from: classes7.dex */
public class C5285xm extends AbstractRunnableC5321yl {

    /* JADX INFO: renamed from: q */
    private static final AtomicBoolean f60463q = new AtomicBoolean();

    /* JADX INFO: renamed from: h */
    private final String f60464h;

    /* JADX INFO: renamed from: i */
    private final MaxAdFormat f60465i;

    /* JADX INFO: renamed from: j */
    private final JSONObject f60466j;

    /* JADX INFO: renamed from: k */
    private final List f60467k;

    /* JADX INFO: renamed from: l */
    private final AbstractC4640a.a f60468l;

    /* JADX INFO: renamed from: m */
    private final WeakReference f60469m;

    /* JADX INFO: renamed from: n */
    private final String f60470n;

    /* JADX INFO: renamed from: o */
    private long f60471o;

    /* JADX INFO: renamed from: p */
    private final List f60472p;

    /* JADX INFO: renamed from: com.applovin.impl.xm$b */
    /* JADX INFO: loaded from: classes4.dex */
    private class b extends AbstractRunnableC5321yl {

        /* JADX INFO: renamed from: h */
        private final long f60473h;

        /* JADX INFO: renamed from: i */
        private final int f60474i;

        /* JADX INFO: renamed from: j */
        private final AbstractC4360fe f60475j;

        /* JADX INFO: renamed from: k */
        private final List f60476k;

        /* JADX INFO: renamed from: com.applovin.impl.xm$b$a */
        class a extends AbstractC4756ne {
            a(AbstractC4640a.a aVar) {
                super(aVar);
            }

            @Override // com.applovin.mediation.MaxAdListener
            public void onAdLoadFailed(String str, MaxError maxError) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - b.this.f60473h;
                C5030n unused = b.this.f60698c;
                if (C5030n.m52216a()) {
                    b.this.f60698c.m52227a(b.this.f60697b, "Ad failed to load in " + jElapsedRealtime + " ms for " + C5285xm.this.f60465i.getLabel() + " ad unit " + C5285xm.this.f60464h + " with error: " + maxError);
                }
                b.this.m53898b("failed to load ad: " + maxError.getCode());
                b bVar = b.this;
                bVar.m53894a(bVar.f60475j, MaxNetworkResponseInfo.AdLoadState.FAILED_TO_LOAD, jElapsedRealtime, maxError);
                if (b.this.f60474i >= b.this.f60476k.size() - 1) {
                    C5285xm.this.m53884b(new MaxErrorImpl(-5001, "MAX returned eligible ads from mediated networks, but all ads failed to load. Inspect getWaterfall() for more info."));
                } else {
                    b bVar2 = b.this;
                    b.this.f60696a.m52066i0().m52699a((AbstractRunnableC5321yl) new b(bVar2.f60474i + 1, b.this.f60476k), C5137tm.b.MEDIATION);
                }
            }

            @Override // com.applovin.mediation.MaxAdListener
            public void onAdLoaded(MaxAd maxAd) {
            }
        }

        private b(int i3, List list) {
            super(C5285xm.this.f60697b, C5285xm.this.f60696a, C5285xm.this.f60464h);
            this.f60473h = SystemClock.elapsedRealtime();
            this.f60474i = i3;
            this.f60475j = (AbstractC4360fe) list.get(i3);
            this.f60476k = list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m53894a(AbstractC4360fe abstractC4360fe, MaxNetworkResponseInfo.AdLoadState adLoadState, long j3, MaxError maxError) {
            C5285xm.this.f60472p.add(new MaxNetworkResponseInfoImpl(adLoadState, AbstractC5351ze.m54457a(abstractC4360fe.m50511b()), abstractC4360fe.m47971F(), abstractC4360fe.m47988X(), j3, abstractC4360fe.m47967B(), maxError));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m53898b(String str) {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Loading ad " + (this.f60474i + 1) + " of " + this.f60476k.size() + " from " + this.f60475j.m50515c() + " for " + C5285xm.this.f60465i.getLabel() + " ad unit " + C5285xm.this.f60464h);
            }
            m53898b("started to load ad");
            Context context = (Context) C5285xm.this.f60469m.get();
            Activity activityM52072m0 = context instanceof Activity ? (Activity) context : this.f60696a.m52072m0();
            this.f60696a.m52016S().m52393b(this.f60475j);
            this.f60696a.m52011P().loadThirdPartyMediatedAd(C5285xm.this.f60464h, this.f60475j, activityM52072m0, new a(C5285xm.this.f60468l));
        }
    }

    C5285xm(String str, MaxAdFormat maxAdFormat, Map map, JSONObject jSONObject, Context context, C5018j c5018j, AbstractC4640a.a aVar) {
        super("TaskProcessMediationWaterfall", c5018j, str);
        this.f60464h = str;
        this.f60465i = maxAdFormat;
        this.f60466j = jSONObject;
        this.f60468l = aVar;
        this.f60469m = new WeakReference(context);
        this.f60470n = JsonUtils.getString(jSONObject, "mcode", "");
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, AbstractC16378b.JSON_KEY_ADS, new JSONArray());
        this.f60467k = new ArrayList(jSONArray.length());
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            this.f60467k.add(AbstractC4360fe.m47951a(i3, map, JsonUtils.getJSONObject(jSONArray, i3, (JSONObject) null), jSONObject, c5018j));
        }
        this.f60472p = new ArrayList(this.f60467k.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void m53884b(MaxError maxError) {
        if (maxError.getCode() == 204) {
            this.f60696a.m51996C().m46810c(C4207ba.f53318u);
        } else if (maxError.getCode() == -5001) {
            this.f60696a.m51996C().m46810c(C4207ba.f53319v);
        } else {
            this.f60696a.m51996C().m46810c(C4207ba.f53320w);
        }
        ArrayList arrayList = new ArrayList(this.f60472p.size());
        for (MaxNetworkResponseInfo maxNetworkResponseInfo : this.f60472p) {
            if (maxNetworkResponseInfo.getAdLoadState() == MaxNetworkResponseInfo.AdLoadState.FAILED_TO_LOAD) {
                arrayList.add(maxNetworkResponseInfo);
            }
        }
        if (arrayList.size() > 0) {
            StringBuilder sb = new StringBuilder("======FAILED AD LOADS======");
            sb.append("\n");
            int i3 = 0;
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
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f60471o;
        if (C5030n.m52216a()) {
            this.f60698c.m52231d(this.f60697b, "Waterfall failed in " + jElapsedRealtime + "ms for " + this.f60465i.getLabel() + " ad unit " + this.f60464h + " with error: " + maxError);
        }
        ((MaxErrorImpl) maxError).setWaterfall(new MaxAdWaterfallInfoImpl(null, JsonUtils.getString(this.f60466j, "waterfall_name", ""), JsonUtils.getString(this.f60466j, "waterfall_test_name", ""), jElapsedRealtime, this.f60472p, JsonUtils.optList(JsonUtils.getJSONArray(this.f60466j, "mwf_info_urls", null), Collections.EMPTY_LIST), this.f60470n));
        AbstractC4358fc.m47845a(this.f60468l, this.f60464h, maxError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m53883b(AbstractC4360fe abstractC4360fe) {
        this.f60696a.m52016S().m52395c(abstractC4360fe);
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f60471o;
        if (C5030n.m52216a()) {
            this.f60698c.m52231d(this.f60697b, "Waterfall loaded in " + jElapsedRealtime + "ms from " + abstractC4360fe.m50515c() + " for " + this.f60465i.getLabel() + " ad unit " + this.f60464h);
        }
        abstractC4360fe.m47994a(new MaxAdWaterfallInfoImpl(abstractC4360fe, jElapsedRealtime, this.f60472p, this.f60470n));
        AbstractC4358fc.m47926f(this.f60468l, abstractC4360fe);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void m53888e() {
        AbstractC5325yp.m54229a("MAX SDK Not Initialized In Test Mode", "Test ads may not load. Please force close and restart the app if you experience issues.", this.f60696a.m52072m0());
    }

    @Override // java.lang.Runnable
    public void run() {
        final MaxErrorImpl maxErrorImpl;
        this.f60471o = SystemClock.elapsedRealtime();
        int i3 = 0;
        if (this.f60466j.optBoolean("is_testing", false) && !this.f60696a.m52070k0().m53594c() && f60463q.compareAndSet(false, true)) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.m90
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56278b.m53888e();
                }
            });
        }
        if (this.f60467k.size() > 0) {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Starting waterfall for " + this.f60465i.getLabel() + " ad unit " + this.f60464h + " with " + this.f60467k.size() + " ad(s)...");
            }
            this.f60696a.m52066i0().m52697a(new b(i3, this.f60467k));
            return;
        }
        if (C5030n.m52216a()) {
            this.f60698c.m52234k(this.f60697b, "No ads were returned from the server for " + this.f60465i.getLabel() + " ad unit " + this.f60464h);
        }
        AbstractC5325yp.m54228a(this.f60464h, this.f60465i, this.f60466j, this.f60696a);
        JSONObject jSONObject = JsonUtils.getJSONObject(this.f60466j, "settings", new JSONObject());
        long j3 = JsonUtils.getLong(jSONObject, "alfdcs", 0L);
        if (AbstractC5351ze.m54464a(this.f60466j, this.f60464h, this.f60696a)) {
            maxErrorImpl = new MaxErrorImpl(MaxErrorCode.INVALID_AD_UNIT_ID, "Ad Unit ID " + this.f60464h + " is invalid or disabled.\nMake sure to use an Ad Unit ID from the MAX dashboard that is enabled and configured for the current application.\nFor more information, see https://developers.applovin.com/en/getting-started#step-2-create-an-ad-unit\nNote: New ad units cannot load ads until 30-60 minutes after they are created");
            if (AbstractC5325yp.m54263c(this.f60696a) && ((Boolean) this.f60696a.m52027a(C5097sj.f58957g6)).booleanValue()) {
                j3 = 0;
            }
        } else {
            maxErrorImpl = new MaxErrorImpl(204, "MAX returned no eligible ads from any mediated networks for this app/device");
        }
        if (j3 <= 0) {
            m53884b(maxErrorImpl);
            return;
        }
        long millis = TimeUnit.SECONDS.toMillis(j3);
        Runnable runnable = new Runnable() { // from class: com.applovin.impl.n90
            @Override // java.lang.Runnable
            public final void run() {
                this.f56881b.m53884b(maxErrorImpl);
            }
        };
        if (JsonUtils.getBoolean(jSONObject, "alfdcs_iba", Boolean.FALSE).booleanValue()) {
            C5264x1.m53663a(millis, this.f60696a, runnable);
        } else {
            AppLovinSdkUtils.runOnUiThreadDelayed(runnable, millis);
        }
    }
}
