package com.applovin.impl.mediation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.p504lifecycle.Lifecycle;
import com.applovin.impl.AbstractC4358fc;
import com.applovin.impl.AbstractC4360fe;
import com.applovin.impl.AbstractC4618me;
import com.applovin.impl.AbstractC5166ue;
import com.applovin.impl.AbstractRunnableC5321yl;
import com.applovin.impl.C4183an;
import com.applovin.impl.C4207ba;
import com.applovin.impl.C4364fi;
import com.applovin.impl.C4369fn;
import com.applovin.impl.C4434he;
import com.applovin.impl.C4540ka;
import com.applovin.impl.C4577la;
import com.applovin.impl.C4590ln;
import com.applovin.impl.C4793oe;
import com.applovin.impl.C4918rm;
import com.applovin.impl.C5097sj;
import com.applovin.impl.C5137tm;
import com.applovin.impl.C5203ve;
import com.applovin.impl.C5240we;
import com.applovin.impl.C5282xj;
import com.applovin.impl.C5319yj;
import com.applovin.impl.C5356zj;
import com.applovin.impl.mediation.ads.AbstractC4640a;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C5009g;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5027m;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxMediatedNetworkInfo;
import com.applovin.mediation.MaxNetworkResponseInfo;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class MediationServiceImpl implements AppLovinBroadcastManager.Receiver {

    /* JADX INFO: renamed from: a */
    private final C5018j f56335a;

    /* JADX INFO: renamed from: b */
    private final C5030n f56336b;

    /* JADX INFO: renamed from: c */
    private final C5282xj f56337c;

    /* JADX INFO: renamed from: d */
    private final AtomicReference f56338d = new AtomicReference();

    /* JADX INFO: renamed from: com.applovin.impl.mediation.MediationServiceImpl$a */
    /* JADX INFO: loaded from: classes8.dex */
    class C4621a implements C4680g.c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4680g f56339a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f56340b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ long f56341c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C5356zj f56342d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ MaxAdFormat f56343e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ C5319yj.a f56344f;

        C4621a(C4680g c4680g, String str, long j3, C5356zj c5356zj, MaxAdFormat maxAdFormat, C5319yj.a aVar) {
            this.f56339a = c4680g;
            this.f56340b = str;
            this.f56341c = j3;
            this.f56342d = c5356zj;
            this.f56343e = maxAdFormat;
            this.f56344f = aVar;
        }

        @Override // com.applovin.impl.mediation.C4680g.c
        /* JADX INFO: renamed from: a */
        public void mo49789a(MaxError maxError) {
            C5030n unused = MediationServiceImpl.this.f56336b;
            if (C5030n.m52216a()) {
                MediationServiceImpl.this.f56336b.m52230b("MediationService", "Signal collection failed from: " + this.f56339a.m50081g() + " for Ad Unit ID: " + this.f56340b + " with error message: \"" + maxError.getMessage() + "\"");
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j3 = this.f56341c;
            C5319yj c5319yjM54170a = C5319yj.m54170a(this.f56342d, this.f56339a, maxError, j3, jElapsedRealtime - j3);
            MediationServiceImpl.this.m49769a(c5319yjM54170a, this.f56342d, this.f56339a);
            this.f56344f.mo48060a(c5319yjM54170a);
            this.f56339a.m50067a();
        }

        @Override // com.applovin.impl.mediation.C4680g.c
        public void onSignalCollected(String str) {
            C5030n unused = MediationServiceImpl.this.f56336b;
            if (C5030n.m52216a()) {
                MediationServiceImpl.this.f56336b.m52227a("MediationService", "Signal collection successful from: " + this.f56339a.m50081g() + " for Ad Unit ID: " + this.f56340b + " with signal: \"" + str + "\"");
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j3 = this.f56341c;
            long j4 = jElapsedRealtime - j3;
            C5319yj c5319yjM54171a = C5319yj.m54171a(this.f56342d, this.f56339a, str, j3, j4);
            MediationServiceImpl.this.f56337c.m53855a(c5319yjM54171a, this.f56342d, this.f56340b, this.f56343e);
            HashMap map = new HashMap();
            CollectionUtils.putStringIfValid("network_name", this.f56342d.m50515c(), map);
            CollectionUtils.putStringIfValid("adapter_class", this.f56342d.m50511b(), map);
            CollectionUtils.putStringIfValid("adapter_version", this.f56339a.m50075b(), map);
            CollectionUtils.putStringIfValid("duration_ms", String.valueOf(j4), map);
            CollectionUtils.putStringIfValid("ad_format", String.valueOf(this.f56343e.getLabel()), map);
            CollectionUtils.putStringIfValid("ad_unit_id", this.f56340b, map);
            MediationServiceImpl.this.f56335a.m51997D().m49512a(C4540ka.f55786z, (Map) map);
            this.f56344f.mo48060a(c5319yjM54171a);
            this.f56339a.m50067a();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.mediation.MediationServiceImpl$b */
    /* JADX INFO: loaded from: classes11.dex */
    class C4622b implements C4680g.c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4364fi f56346a;

        C4622b(C4364fi c4364fi) {
            this.f56346a = c4364fi;
        }

        @Override // com.applovin.impl.mediation.C4680g.c
        /* JADX INFO: renamed from: a */
        public void mo49789a(MaxError maxError) {
            this.f56346a.m48035a(maxError);
        }

        @Override // com.applovin.impl.mediation.C4680g.c
        public void onSignalCollected(String str) {
            this.f56346a.m48040b(str);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.mediation.MediationServiceImpl$c */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class C4623c {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f56348a;

        static {
            int[] iArr = new int[MaxAdapter.InitializationStatus.values().length];
            f56348a = iArr;
            try {
                iArr[MaxAdapter.InitializationStatus.DOES_NOT_APPLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f56348a[MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f56348a[MaxAdapter.InitializationStatus.INITIALIZED_UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f56348a[MaxAdapter.InitializationStatus.INITIALIZED_FAILURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f56348a[MaxAdapter.InitializationStatus.NOT_INITIALIZED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f56348a[MaxAdapter.InitializationStatus.INITIALIZING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.mediation.MediationServiceImpl$d */
    /* JADX INFO: loaded from: classes2.dex */
    public class C4624d implements MaxAdListener, MaxRewardedAdListener, MaxAdViewAdListener, MaxAdRevenueListener, AbstractC4640a.a {

        /* JADX INFO: renamed from: a */
        private final AbstractC4360fe f56349a;

        /* JADX INFO: renamed from: b */
        private AbstractC4640a.a f56350b;

        public C4624d(AbstractC4360fe abstractC4360fe, AbstractC4640a.a aVar) {
            this.f56349a = abstractC4360fe;
            this.f56350b = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m49791a(MaxAd maxAd) {
            if (maxAd.getFormat().isFullscreenAd()) {
                MediationServiceImpl.this.f56335a.m51995B().m52205b(maxAd);
            }
            AbstractC4358fc.m47921e(this.f56350b, maxAd);
        }

        /* JADX INFO: renamed from: a */
        public void m49792a(AbstractC4640a.a aVar) {
            this.f56350b = aVar;
        }

        /* JADX INFO: renamed from: a */
        public void m49793a(MaxAd maxAd, Bundle bundle) {
            this.f56349a.mo47993a(bundle);
            MediationServiceImpl.this.f56335a.m52069k().m51892a(this.f56349a, C5009g.c.CLICK);
            MediationServiceImpl.this.m49752a(this.f56349a, this.f56350b);
            AbstractC4358fc.m47839a((MaxAdListener) this.f56350b, maxAd);
        }

        /* JADX INFO: renamed from: a */
        public void m49794a(MaxAd maxAd, MaxError maxError, Bundle bundle) {
            this.f56349a.mo47993a(bundle);
            MediationServiceImpl.this.m49754a(this.f56349a, maxError, this.f56350b);
            if ((maxAd.getFormat() == MaxAdFormat.REWARDED || maxAd.getFormat() == MaxAdFormat.REWARDED_INTERSTITIAL) && (maxAd instanceof C4434he)) {
                ((C4434he) maxAd).m48517f0();
            }
        }

        /* JADX INFO: renamed from: a */
        public void m49795a(MaxAd maxAd, MaxReward maxReward, Bundle bundle) {
            this.f56349a.mo47993a(bundle);
            AbstractC4358fc.m47842a(this.f56350b, maxAd, maxReward);
            MediationServiceImpl.this.f56335a.m52066i0().m52699a((AbstractRunnableC5321yl) new C4369fn((C4434he) maxAd, MediationServiceImpl.this.f56335a), C5137tm.b.OTHER);
        }

        /* JADX INFO: renamed from: b */
        public void m49796b(MaxAd maxAd, Bundle bundle) {
            this.f56349a.mo47993a(bundle);
            AbstractC4358fc.m47883b(this.f56350b, maxAd);
        }

        /* JADX INFO: renamed from: c */
        public void m49797c(MaxAd maxAd, Bundle bundle) {
            this.f56349a.mo47993a(bundle);
            C5030n unused = MediationServiceImpl.this.f56336b;
            if (C5030n.m52216a()) {
                MediationServiceImpl.this.f56336b.m52227a("MediationService", "Scheduling impression for ad via callback...");
            }
            MediationServiceImpl.this.processCallbackAdImpressionPostback(this.f56349a, this.f56350b);
            if (!((Boolean) MediationServiceImpl.this.f56335a.m52027a(AbstractC5166ue.f59584K7)).booleanValue() || this.f56349a.m48005u().compareAndSet(false, true)) {
                MediationServiceImpl.this.f56335a.m52069k().m51892a(this.f56349a, C5009g.c.SHOW);
                MediationServiceImpl.this.f56335a.m51996C().m46810c(C4207ba.f53303f);
                MediationServiceImpl.this.f56335a.m51996C().m46810c(C4207ba.f53306i);
                if (!maxAd.getFormat().isFullscreenAd()) {
                    MediationServiceImpl.this.f56335a.m52079q().m51928b(this.f56349a, "DID_DISPLAY");
                    AbstractC4358fc.m47904c(this.f56350b, maxAd);
                    return;
                }
                C4434he c4434he = (C4434he) maxAd;
                if (c4434he.m48527q0()) {
                    MediationServiceImpl.this.f56335a.m52079q().m51928b(this.f56349a, "DID_DISPLAY");
                    MediationServiceImpl.this.f56335a.m51995B().m52200a(this.f56349a);
                    AbstractC4358fc.m47904c(this.f56350b, maxAd);
                    return;
                }
                C5030n unused2 = MediationServiceImpl.this.f56336b;
                if (C5030n.m52216a()) {
                    C5030n c5030n = MediationServiceImpl.this.f56336b;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Received ad display callback before attempting show");
                    sb.append(c4434he.m47989Y() ? " for hybrid ad" : "");
                    c5030n.m52234k("MediationService", sb.toString());
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public void m49798d(MaxAd maxAd, Bundle bundle) {
            this.f56349a.mo47993a(bundle);
            AbstractC4358fc.m47913d(this.f56350b, maxAd);
        }

        /* JADX INFO: renamed from: e */
        public void m49799e(final MaxAd maxAd, Bundle bundle) {
            this.f56349a.mo47993a(bundle);
            MediationServiceImpl.this.f56335a.m51997D().m49502a(C4540ka.f55743K, this.f56349a);
            MediationServiceImpl.this.f56335a.m52069k().m51892a(this.f56349a, C5009g.c.HIDE);
            MediationServiceImpl.this.f56335a.m52079q().m51928b((AbstractC4360fe) maxAd, "DID_HIDE");
            AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.mediation.p
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56727b.m49791a(maxAd);
                }
            }, maxAd instanceof C4434he ? ((C4434he) maxAd).m48518h0() : 0L);
        }

        /* JADX INFO: renamed from: f */
        public void m49800f(MaxAd maxAd, Bundle bundle) {
            this.f56349a.mo47993a(bundle);
            this.f56349a.m48000d0();
            MediationServiceImpl.this.f56335a.m52069k().m51892a(this.f56349a, C5009g.c.LOAD);
            MediationServiceImpl.this.m49751a(this.f56349a);
            AbstractC4358fc.m47926f(this.f56350b, maxAd);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
            m49793a(maxAd, (Bundle) null);
        }

        @Override // com.applovin.mediation.MaxAdViewAdListener
        public void onAdCollapsed(MaxAd maxAd) {
            m49796b(maxAd, null);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            m49794a(maxAd, maxError, (Bundle) null);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
            m49797c(maxAd, null);
        }

        @Override // com.applovin.mediation.MaxAdViewAdListener
        public void onAdExpanded(MaxAd maxAd) {
            m49798d(maxAd, null);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd maxAd) {
            m49799e(maxAd, null);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            this.f56349a.m48000d0();
            MediationServiceImpl.this.m49779b(this.f56349a, maxError, this.f56350b);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdRequestListener
        public void onAdRequestStarted(String str) {
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxRewardedAdListener
        public void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
            m49795a(maxAd, maxReward, (Bundle) null);
        }
    }

    public MediationServiceImpl(C5018j c5018j) {
        this.f56335a = c5018j;
        this.f56336b = c5018j.m52003I();
        this.f56337c = new C5282xj(c5018j);
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.render_process_gone"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m49750a(long j3, C4680g c4680g, String str, C5356zj c5356zj, MaxAdFormat maxAdFormat, C5319yj.a aVar, boolean z2, String str2, MaxError maxError) {
        C5319yj c5319yjM54170a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j3;
        if (z2) {
            if (C5030n.m52216a()) {
                this.f56336b.m52227a("MediationService", "Signal collection successful from: " + c4680g.m50081g() + " for Ad Unit ID: " + str + " with signal: \"" + str2 + "\"");
            }
            c5319yjM54170a = C5319yj.m54171a(c5356zj, c4680g, str2, j3, jElapsedRealtime);
            this.f56337c.m53855a(c5319yjM54170a, c5356zj, str, maxAdFormat);
            HashMap map = new HashMap();
            CollectionUtils.putStringIfValid("network_name", c5356zj.m50515c(), map);
            CollectionUtils.putStringIfValid("adapter_class", c5356zj.m50511b(), map);
            CollectionUtils.putStringIfValid("adapter_version", c4680g.m50075b(), map);
            CollectionUtils.putStringIfValid("duration_ms", String.valueOf(jElapsedRealtime), map);
            CollectionUtils.putStringIfValid("ad_format", String.valueOf(maxAdFormat.getLabel()), map);
            CollectionUtils.putStringIfValid("ad_unit_id", str, map);
            this.f56335a.m51997D().m49512a(C4540ka.f55786z, (Map) map);
        } else {
            if (C5030n.m52216a()) {
                this.f56336b.m52230b("MediationService", "Signal collection failed from: " + c4680g.m50081g() + " for Ad Unit ID: " + str + " with error message: \"" + maxError.getMessage() + "\"");
            }
            c5319yjM54170a = C5319yj.m54170a(c5356zj, c4680g, maxError, j3, jElapsedRealtime);
            m49769a(c5319yjM54170a, c5356zj, c4680g);
        }
        aVar.mo48060a(c5319yjM54170a);
        c4680g.m50067a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m49751a(AbstractC4360fe abstractC4360fe) {
        this.f56335a.m52079q().m51928b(abstractC4360fe, "DID_LOAD");
        if (abstractC4360fe.m47980P().endsWith("load")) {
            this.f56335a.m52079q().m51927b(abstractC4360fe);
        }
        HashMap map = new HashMap(3);
        long jM47972G = abstractC4360fe.m47972G();
        map.put("{LOAD_TIME_MS}", String.valueOf(jM47972G));
        if (abstractC4360fe.getFormat().isFullscreenAd()) {
            C5027m.a aVarM52204b = this.f56335a.m51995B().m52204b(abstractC4360fe.getAdUnitId());
            map.put("{SHOW_ATTEMPT_COUNT}", String.valueOf(aVarM52204b.m52211a()));
            map.put("{SHOW_ATTEMPT_TIMESTAMP_MS}", String.valueOf(aVarM52204b.m52213b()));
        }
        m49774a("load", map, abstractC4360fe);
        Map mapM49481a = C4577la.m49481a(abstractC4360fe);
        mapM49481a.put("duration_ms", String.valueOf(jM47972G));
        this.f56335a.m51997D().m49512a(C4540ka.f55738F, mapM49481a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m49752a(AbstractC4360fe abstractC4360fe, AbstractC4640a.a aVar) {
        this.f56335a.m52079q().m51928b(abstractC4360fe, "DID_CLICKED");
        this.f56335a.m52079q().m51928b(abstractC4360fe, "DID_CLICK");
        if (abstractC4360fe.m47980P().endsWith("click")) {
            this.f56335a.m52079q().m51927b(abstractC4360fe);
            AbstractC4358fc.m47849a((MaxAdRevenueListener) aVar, (MaxAd) abstractC4360fe);
        }
        HashMap map = new HashMap(1);
        String strEmptyIfNull = StringUtils.emptyIfNull(this.f56335a.m52076o0().m53605c());
        if (!((Boolean) this.f56335a.m52027a(C5097sj.f58783I3)).booleanValue()) {
            strEmptyIfNull = "";
        }
        map.put("{CUID}", strEmptyIfNull);
        m49774a("mclick", map, abstractC4360fe);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m49753a(AbstractC4360fe abstractC4360fe, AbstractC4640a.a aVar, String str) {
        String str2 = "Failed to load " + abstractC4360fe + ": adapter init failed with error: " + str;
        if (C5030n.m52216a()) {
            this.f56336b.m52234k("MediationService", str2);
        }
        m49779b(abstractC4360fe, new MaxErrorImpl(MaxAdapterError.NOT_INITIALIZED.getErrorCode(), "Adapter initialization failed"), aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m49754a(AbstractC4360fe abstractC4360fe, MaxError maxError, MaxAdListener maxAdListener) {
        this.f56335a.m52069k().m51892a(abstractC4360fe, C5009g.c.SHOW_ERROR);
        this.f56335a.m52079q().m51928b(abstractC4360fe, "DID_FAIL_DISPLAY");
        m49771a(maxError, abstractC4360fe, true);
        if (abstractC4360fe.m48005u().compareAndSet(false, true)) {
            AbstractC4358fc.m47840a(maxAdListener, abstractC4360fe, maxError);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m49755a(C4364fi c4364fi, C4680g c4680g, MaxAdapterParametersImpl maxAdapterParametersImpl, C5356zj c5356zj, Activity activity, C4680g.c cVar) {
        if (c4364fi.m48042c()) {
            return;
        }
        if (C5030n.m52216a()) {
            this.f56336b.m52227a("MediationService", "Collecting signal for now-initialized adapter: " + c4680g.m50081g());
        }
        c4680g.m50071a(maxAdapterParametersImpl, c5356zj, activity, cVar);
    }

    /* JADX INFO: renamed from: a */
    private void m49756a(C4434he c4434he) {
        if (c4434he.getFormat() == MaxAdFormat.REWARDED || c4434he.getFormat() == MaxAdFormat.REWARDED_INTERSTITIAL) {
            this.f56335a.m52066i0().m52699a((AbstractRunnableC5321yl) new C4590ln(c4434he, this.f56335a), C5137tm.b.OTHER);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m49757a(C4434he c4434he, AbstractC4640a.a aVar) {
        this.f56335a.m51995B().m52202a(false);
        m49760a(c4434he, (MaxAdListener) aVar);
        if (C5030n.m52216a()) {
            this.f56336b.m52227a("MediationService", "Scheduling impression for ad manually...");
        }
        processRawAdImpression(c4434he, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m49758a(C4434he c4434he, C4680g c4680g, Activity activity, AbstractC4640a.a aVar) {
        c4434he.m48516a(true);
        m49756a(c4434he);
        c4680g.m50077c(c4434he, activity);
        m49757a(c4434he, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m49759a(C4434he c4434he, C4680g c4680g, ViewGroup viewGroup, Lifecycle lifecycle, Activity activity, AbstractC4640a.a aVar) {
        c4434he.m48516a(true);
        m49756a(c4434he);
        c4680g.m50069a(c4434he, viewGroup, lifecycle, activity);
        m49757a(c4434he, aVar);
    }

    /* JADX INFO: renamed from: a */
    private void m49760a(final C4434he c4434he, final MaxAdListener maxAdListener) {
        final Long l2 = (Long) this.f56335a.m52027a(AbstractC5166ue.f59613j7);
        if (l2.longValue() <= 0) {
            return;
        }
        AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.mediation.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f56708b.m49761a(c4434he, l2, maxAdListener);
            }
        }, l2.longValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m49761a(C4434he c4434he, Long l2, MaxAdListener maxAdListener) {
        if (c4434he.m48005u().get()) {
            return;
        }
        String str = "Ad (" + c4434he.m50530k() + ") has not been displayed after " + l2 + "ms. Failing ad display...";
        C5030n.m52223h("MediationService", str);
        m49754a(c4434he, new MaxErrorImpl(-1, str), maxAdListener);
        this.f56335a.m51995B().m52205b(c4434he);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m49767a(C4680g c4680g, C4364fi c4364fi, String str) {
        if (C5030n.m52216a()) {
            this.f56336b.m52230b("MediationService", "Skip collecting signal for failed-initialized adapter: " + c4680g.m50081g());
        }
        c4364fi.m48035a(new MaxErrorImpl(MaxAdapterError.ERROR_CODE_NOT_INITIALIZED, "Could not initialize adapter: " + str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m49768a(C4680g c4680g, String str, MaxAdapterParametersImpl maxAdapterParametersImpl, AbstractC4360fe abstractC4360fe, Activity activity, AbstractC4640a.a aVar) {
        c4680g.m50074a(str, maxAdapterParametersImpl, abstractC4360fe, activity, new C4624d(abstractC4360fe, aVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m49769a(C5319yj c5319yj, C5356zj c5356zj, C4680g c4680g) {
        long jM54174b = c5319yj.m54174b();
        HashMap map = new HashMap(3);
        map.put("{LOAD_TIME_MS}", String.valueOf(jM54174b));
        CollectionUtils.putStringIfValid("{ADAPTER_VERSION}", c4680g.m50075b(), map);
        CollectionUtils.putStringIfValid("{SDK_VERSION}", c4680g.m50083i(), map);
        m49775a("serr", map, c5319yj.m54175c(), c5356zj);
        HashMap map2 = new HashMap();
        CollectionUtils.putStringIfValid("network_name", c5356zj.m50515c(), map2);
        CollectionUtils.putStringIfValid("adapter_class", c5356zj.m50511b(), map2);
        CollectionUtils.putStringIfValid("adapter_version", c4680g.m50075b(), map2);
        CollectionUtils.putStringIfValid("duration_ms", String.valueOf(jM54174b), map2);
        this.f56335a.m51997D().m49512a(C4540ka.f55733A, (Map) map2);
    }

    /* JADX INFO: renamed from: a */
    private void m49770a(MaxError maxError, AbstractC4360fe abstractC4360fe) {
        HashMap map = new HashMap(3);
        long jM47972G = abstractC4360fe.m47972G();
        map.put("{LOAD_TIME_MS}", String.valueOf(jM47972G));
        if (abstractC4360fe.getFormat().isFullscreenAd()) {
            C5027m.a aVarM52204b = this.f56335a.m51995B().m52204b(abstractC4360fe.getAdUnitId());
            map.put("{SHOW_ATTEMPT_COUNT}", String.valueOf(aVarM52204b.m52211a()));
            map.put("{SHOW_ATTEMPT_TIMESTAMP_MS}", String.valueOf(aVarM52204b.m52213b()));
        }
        m49775a("mlerr", map, maxError, abstractC4360fe);
        Map mapM49481a = C4577la.m49481a(abstractC4360fe);
        mapM49481a.putAll(C4577la.m49485a(maxError));
        mapM49481a.put("duration_ms", String.valueOf(jM47972G));
        this.f56335a.m51997D().m49512a(C4540ka.f55739G, mapM49481a);
    }

    /* JADX INFO: renamed from: a */
    private void m49771a(MaxError maxError, AbstractC4360fe abstractC4360fe, boolean z2) {
        m49776a("mierr", Collections.EMPTY_MAP, maxError, abstractC4360fe, z2);
        if (!z2 || abstractC4360fe == null) {
            return;
        }
        this.f56335a.m51997D().m49503a(C4540ka.f55742J, abstractC4360fe, maxError);
    }

    /* JADX INFO: renamed from: a */
    private void m49772a(final String str, final MaxAdFormat maxAdFormat, final C5356zj c5356zj, Context context, final C5319yj.a aVar, final C4680g c4680g) {
        final C4364fi c4364fi = new C4364fi("SignalCollection:" + c5356zj.m50515c());
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        Executor executor = C4364fi.f54452i;
        c4364fi.m48038a(executor, new C4364fi.b() { // from class: com.applovin.impl.mediation.j
            @Override // com.applovin.impl.C4364fi.b
            /* JADX INFO: renamed from: a */
            public final void mo47028a(boolean z2, Object obj, Object obj2) {
                this.f56680a.m49750a(jElapsedRealtime, c4680g, str, c5356zj, maxAdFormat, aVar, z2, (String) obj, (MaxError) obj2);
            }
        });
        C4183an.m46234a(c5356zj.m50532m(), c4364fi, new MaxErrorImpl(MaxAdapterError.ERROR_CODE_SIGNAL_COLLECTION_TIMEOUT, "The adapter (" + c5356zj.m50515c() + ") timed out collecting signal"), "MediationService", this.f56335a);
        final C4680g.c c4622b = new C4622b(c4364fi);
        final Activity activityM52072m0 = context instanceof Activity ? (Activity) context : this.f56335a.m52072m0();
        final MaxAdapterParametersImpl maxAdapterParametersImplM49747a = MaxAdapterParametersImpl.m49747a(c5356zj, str, maxAdFormat);
        if (c5356zj.m54490v()) {
            C4364fi c4364fiM49981a = this.f56335a.m52005K().m49981a(c5356zj, activityM52072m0);
            c4364fiM49981a.m48039a(executor, new Runnable() { // from class: com.applovin.impl.mediation.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56690b.m49755a(c4364fi, c4680g, maxAdapterParametersImplM49747a, c5356zj, activityM52072m0, c4622b);
                }
            });
            c4364fiM49981a.m48037a(executor, new C4364fi.a() { // from class: com.applovin.impl.mediation.l
                @Override // com.applovin.impl.C4364fi.a
                /* JADX INFO: renamed from: a */
                public final void mo48044a(Object obj) {
                    this.f56701a.m49767a(c4680g, c4364fi, (String) obj);
                }
            });
            return;
        }
        if (c5356zj.m54491w()) {
            C4364fi c4364fiM49981a2 = this.f56335a.m52005K().m49981a(c5356zj, activityM52072m0);
            if (c4364fiM49981a2.m48043d() && !c5356zj.m54493y()) {
                if (C5030n.m52216a()) {
                    this.f56336b.m52230b("MediationService", "Skip collecting signal for failed-initialized adapter: " + c4680g.m50081g());
                }
                c4364fi.m48035a(new MaxErrorImpl("Could not initialize adapter: " + ((String) c4364fiM49981a2.m48036a())));
                return;
            }
        }
        if (C5030n.m52216a()) {
            this.f56336b.m52227a("MediationService", "Collecting signal for adapter: " + c4680g.m50081g());
        }
        c4680g.m50071a(maxAdapterParametersImplM49747a, c5356zj, activityM52072m0, c4622b);
    }

    /* JADX INFO: renamed from: a */
    private void m49773a(String str, List list, Map map, Map map2, MaxError maxError, C4793oe c4793oe, boolean z2) {
        this.f56335a.m52066i0().m52699a((AbstractRunnableC5321yl) new C4918rm(str, list, map, map2, maxError, c4793oe, this.f56335a, z2), C5137tm.b.OTHER);
    }

    /* JADX INFO: renamed from: a */
    private void m49774a(String str, Map map, C4793oe c4793oe) {
        m49775a(str, map, (MaxError) null, c4793oe);
    }

    /* JADX INFO: renamed from: a */
    private void m49775a(String str, Map map, MaxError maxError, C4793oe c4793oe) {
        m49776a(str, map, maxError, c4793oe, true);
    }

    /* JADX INFO: renamed from: a */
    private void m49776a(String str, Map map, MaxError maxError, C4793oe c4793oe, boolean z2) {
        Map map2 = CollectionUtils.map(map);
        map2.put("{PLACEMENT}", z2 ? StringUtils.emptyIfNull(c4793oe.getPlacement()) : "");
        map2.put("{CUSTOM_DATA}", z2 ? StringUtils.emptyIfNull(c4793oe.m50523e()) : "");
        if (c4793oe instanceof AbstractC4360fe) {
            map2.put("{CREATIVE_ID}", z2 ? StringUtils.emptyIfNull(((AbstractC4360fe) c4793oe).getCreativeId()) : "");
        }
        m49773a(str, (List) null, map2, (Map) null, maxError, c4793oe, z2);
    }

    /* JADX INFO: renamed from: b */
    private C4680g m49777b(C4434he c4434he) {
        C4680g c4680gM47966A = c4434he.m47966A();
        if (c4680gM47966A != null) {
            return c4680gM47966A;
        }
        this.f56335a.m51995B().m52202a(false);
        if (C5030n.m52216a()) {
            this.f56336b.m52234k("MediationService", "Failed to show " + c4434he + ": adapter not found");
        }
        C5030n.m52223h("MediationService", "There may be an integration problem with the adapter for Ad Unit ID '" + c4434he.getAdUnitId() + "'. Please check if you have a supported version of that SDK integrated into your project.");
        throw new IllegalStateException("Could not find adapter for provided ad");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m49779b(AbstractC4360fe abstractC4360fe, MaxError maxError, MaxAdListener maxAdListener) {
        m49770a(maxError, abstractC4360fe);
        destroyAd(abstractC4360fe);
        AbstractC4358fc.m47845a(maxAdListener, abstractC4360fe.getAdUnitId(), maxError);
    }

    public void collectSignal(String str, MaxAdFormat maxAdFormat, C5356zj c5356zj, Context context, C5319yj.a aVar) {
        if (c5356zj == null) {
            throw new IllegalArgumentException("No spec specified");
        }
        if (context == null) {
            throw new IllegalArgumentException("No context specified");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("No callback specified");
        }
        C5319yj c5319yjM53856b = this.f56337c.m53856b(c5356zj, str, maxAdFormat);
        if (c5319yjM53856b != null) {
            aVar.mo48060a(C5319yj.m54169a(c5319yjM53856b));
            return;
        }
        C4680g c4680gM49994a = this.f56335a.m52006L().m49994a(c5356zj, c5356zj.m54487A());
        if (c4680gM49994a == null) {
            aVar.mo48060a(C5319yj.m54172a(c5356zj, new MaxErrorImpl("Could not load adapter")));
            return;
        }
        if (((Boolean) this.f56335a.m52027a(AbstractC5166ue.f59582J7)).booleanValue()) {
            m49772a(str, maxAdFormat, c5356zj, context, aVar, c4680gM49994a);
            return;
        }
        Activity activityM52072m0 = context instanceof Activity ? (Activity) context : this.f56335a.m52072m0();
        MaxAdapterParametersImpl maxAdapterParametersImplM49747a = MaxAdapterParametersImpl.m49747a(c5356zj, str, maxAdFormat);
        if (c5356zj.m54494z()) {
            this.f56335a.m52005K().m49988b(c5356zj, activityM52072m0);
        }
        C4621a c4621a = new C4621a(c4680gM49994a, str, SystemClock.elapsedRealtime(), c5356zj, maxAdFormat, aVar);
        if (!c5356zj.m54490v()) {
            if (C5030n.m52216a()) {
                this.f56336b.m52227a("MediationService", "Collecting signal for adapter: " + c4680gM49994a.m50081g());
            }
            c4680gM49994a.m50071a(maxAdapterParametersImplM49747a, c5356zj, activityM52072m0, c4621a);
            return;
        }
        if (this.f56335a.m52005K().m49989b(c5356zj)) {
            if (C5030n.m52216a()) {
                this.f56336b.m52227a("MediationService", "Collecting signal for now-initialized adapter: " + c4680gM49994a.m50081g());
            }
            c4680gM49994a.m50071a(maxAdapterParametersImplM49747a, c5356zj, activityM52072m0, c4621a);
            return;
        }
        if (C5030n.m52216a()) {
            this.f56336b.m52230b("MediationService", "Skip collecting signal for not-initialized adapter: " + c4680gM49994a.m50081g());
        }
        aVar.mo48060a(C5319yj.m54172a(c5356zj, new MaxErrorImpl("Adapter not initialized yet")));
    }

    public void destroyAd(MaxAd maxAd) {
        if (maxAd instanceof AbstractC4360fe) {
            if (C5030n.m52216a()) {
                this.f56336b.m52231d("MediationService", "Destroying " + maxAd);
            }
            AbstractC4360fe abstractC4360fe = (AbstractC4360fe) maxAd;
            C4680g c4680gM47966A = abstractC4360fe.m47966A();
            if (c4680gM47966A != null) {
                c4680gM47966A.m50067a();
                abstractC4360fe.m48004t();
            }
            this.f56335a.m52065i().m53079c(abstractC4360fe.m47982R());
            this.f56335a.m52069k().m51892a(abstractC4360fe, C5009g.c.DESTROY);
        }
    }

    public JSONObject getAndResetCustomPostBodyData() {
        return (JSONObject) this.f56338d.getAndSet(null);
    }

    public void loadAd(String str, @Nullable String str2, MaxAdFormat maxAdFormat, C4666d.b bVar, Map<String, Object> map, Map<String, Object> map2, Context context, AbstractC4640a.a aVar) {
    }

    public void loadThirdPartyMediatedAd(final String str, final AbstractC4360fe abstractC4360fe, final Activity activity, final AbstractC4640a.a aVar) {
        C4364fi c4364fiM49981a;
        if (abstractC4360fe == null) {
            throw new IllegalArgumentException("No mediated ad specified");
        }
        if (C5030n.m52216a()) {
            this.f56336b.m52227a("MediationService", "Loading " + abstractC4360fe + "...");
        }
        this.f56335a.m51997D().m49502a(C4540ka.f55737E, abstractC4360fe);
        this.f56335a.m52079q().m51928b(abstractC4360fe, "WILL_LOAD");
        final C4680g c4680gM49993a = this.f56335a.m52006L().m49993a(abstractC4360fe);
        if (c4680gM49993a == null) {
            String str2 = "Failed to load " + abstractC4360fe + ": adapter not loaded";
            C5030n.m52223h("MediationService", str2);
            m49779b(abstractC4360fe, new MaxErrorImpl(-5001, str2), aVar);
            return;
        }
        final MaxAdapterParametersImpl maxAdapterParametersImplM49745a = MaxAdapterParametersImpl.m49745a(abstractC4360fe);
        if (abstractC4360fe.m47998b0()) {
            c4364fiM49981a = this.f56335a.m52005K().m49981a(abstractC4360fe, activity);
        } else {
            if (abstractC4360fe.m47999c0()) {
                this.f56335a.m52005K().m49988b(abstractC4360fe, activity);
            }
            c4364fiM49981a = null;
        }
        C4364fi c4364fi = c4364fiM49981a;
        final AbstractC4360fe abstractC4360feMo47991a = abstractC4360fe.mo47991a(c4680gM49993a);
        c4680gM49993a.m50073a(str, abstractC4360feMo47991a);
        abstractC4360feMo47991a.m48001e0();
        if (c4364fi == null) {
            c4680gM49993a.m50074a(str, maxAdapterParametersImplM49745a, abstractC4360feMo47991a, activity, new C4624d(abstractC4360feMo47991a, aVar));
            return;
        }
        Executor executor = C4364fi.f54452i;
        c4364fi.m48037a(executor, new C4364fi.a() { // from class: com.applovin.impl.mediation.n
            @Override // com.applovin.impl.C4364fi.a
            /* JADX INFO: renamed from: a */
            public final void mo48044a(Object obj) {
                this.f56713a.m49753a(abstractC4360fe, aVar, (String) obj);
            }
        });
        c4364fi.m48039a(executor, new Runnable() { // from class: com.applovin.impl.mediation.o
            @Override // java.lang.Runnable
            public final void run() {
                this.f56718b.m49768a(c4680gM49993a, str, maxAdapterParametersImplM49745a, abstractC4360feMo47991a, activity, aVar);
            }
        });
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, @Nullable Map<String, Object> map) {
        if ("com.applovin.render_process_gone".equals(intent.getAction())) {
            Object objM52199a = this.f56335a.m51995B().m52199a();
            if (objM52199a instanceof AbstractC4360fe) {
                m49771a((MaxError) MaxAdapterError.WEBVIEW_ERROR, (AbstractC4360fe) objM52199a, true);
            }
        }
    }

    public void processAdDisplayErrorPostbackForUserError(MaxError maxError, AbstractC4360fe abstractC4360fe) {
        m49771a(maxError, abstractC4360fe, false);
    }

    public void processAdapterInitializationPostback(C4793oe c4793oe, long j3, MaxAdapter.InitializationStatus initializationStatus, String str) {
        HashMap map = new HashMap(2);
        map.put("{INIT_STATUS}", String.valueOf(initializationStatus.getCode()));
        map.put("{INIT_TIME_MS}", String.valueOf(j3));
        m49775a("minit", map, new MaxErrorImpl(str), c4793oe);
        Map mapM49482a = C4577la.m49482a(c4793oe);
        CollectionUtils.putStringIfValid("adapter_init_status", String.valueOf(initializationStatus.getCode()), mapM49482a);
        CollectionUtils.putStringIfValid("error_message", str, mapM49482a);
        CollectionUtils.putStringIfValid("duration_ms", String.valueOf(j3), mapM49482a);
        switch (C4623c.f56348a[initializationStatus.ordinal()]) {
            case 1:
            case 2:
            case 3:
                this.f56335a.m51997D().m49512a(C4540ka.f55784x, mapM49482a);
                break;
            case 4:
                this.f56335a.m51997D().m49512a(C4540ka.f55785y, mapM49482a);
                break;
            case 5:
            case 6:
                this.f56335a.m52003I();
                if (C5030n.m52216a()) {
                    this.f56335a.m52003I().m52234k("MediationService", "Adapter init postback called while the adapter is not fully initialized.");
                }
                this.f56335a.m51997D().m49510a(C4540ka.f55763d, "adapterNotInitializedForPostback", mapM49482a);
                break;
        }
    }

    public void processCallbackAdImpressionPostback(AbstractC4360fe abstractC4360fe, AbstractC4640a.a aVar) {
        if (abstractC4360fe.m47980P().endsWith("cimp")) {
            this.f56335a.m52079q().m51927b(abstractC4360fe);
            AbstractC4358fc.m47849a((MaxAdRevenueListener) aVar, (MaxAd) abstractC4360fe);
        }
        HashMap map = new HashMap(1);
        String strEmptyIfNull = StringUtils.emptyIfNull(this.f56335a.m52076o0().m53605c());
        if (!((Boolean) this.f56335a.m52027a(C5097sj.f58783I3)).booleanValue()) {
            strEmptyIfNull = "";
        }
        map.put("{CUID}", strEmptyIfNull);
        m49774a("mcimp", map, abstractC4360fe);
        this.f56335a.m51997D().m49502a(C4540ka.f55741I, abstractC4360fe);
    }

    public void processRawAdImpression(AbstractC4360fe abstractC4360fe, AbstractC4640a.a aVar) {
        this.f56335a.m52079q().m51928b(abstractC4360fe, "WILL_DISPLAY");
        if (abstractC4360fe.m47980P().endsWith("mimp")) {
            this.f56335a.m52079q().m51927b(abstractC4360fe);
            AbstractC4358fc.m47849a((MaxAdRevenueListener) aVar, (MaxAd) abstractC4360fe);
        }
        if (((Boolean) this.f56335a.m52027a(C5097sj.f58741C4)).booleanValue()) {
            this.f56335a.m52012Q().m53842a(C5203ve.f59836d, C5240we.m53487a(abstractC4360fe), Long.valueOf(System.currentTimeMillis() - this.f56335a.m52001H()));
        }
        HashMap map = new HashMap(2);
        if (abstractC4360fe instanceof C4434he) {
            map.put("{TIME_TO_SHOW_MS}", String.valueOf(((C4434he) abstractC4360fe).m48522l0()));
        }
        String strEmptyIfNull = StringUtils.emptyIfNull(this.f56335a.m52076o0().m53605c());
        if (!((Boolean) this.f56335a.m52027a(C5097sj.f58783I3)).booleanValue()) {
            strEmptyIfNull = "";
        }
        map.put("{CUID}", strEmptyIfNull);
        m49774a("mimp", map, abstractC4360fe);
    }

    public void processViewabilityAdImpressionPostback(AbstractC4618me abstractC4618me, long j3, AbstractC4640a.a aVar) {
        if (abstractC4618me.m47980P().endsWith("vimp")) {
            this.f56335a.m52079q().m51927b(abstractC4618me);
            AbstractC4358fc.m47849a((MaxAdRevenueListener) aVar, (MaxAd) abstractC4618me);
        }
        HashMap map = new HashMap(3);
        map.put("{VIEWABILITY_FLAGS}", String.valueOf(j3));
        map.put("{USED_VIEWABILITY_TIMER}", String.valueOf(abstractC4618me.m49744m0()));
        String strEmptyIfNull = StringUtils.emptyIfNull(this.f56335a.m52076o0().m53605c());
        if (!((Boolean) this.f56335a.m52027a(C5097sj.f58783I3)).booleanValue()) {
            strEmptyIfNull = "";
        }
        map.put("{CUID}", strEmptyIfNull);
        m49774a("mvimp", map, abstractC4618me);
    }

    public void processWaterfallInfoPostback(String str, MaxAdFormat maxAdFormat, MaxAdWaterfallInfoImpl maxAdWaterfallInfoImpl, @Nullable MaxError maxError, long j3, long j4) {
        HashMap map = new HashMap();
        CollectionUtils.putStringIfValid("ad_format", maxAdFormat.getLabel(), map);
        CollectionUtils.putStringIfValid("ad_unit_id", str, map);
        CollectionUtils.putStringIfValid("duration_ms", String.valueOf(j4), map);
        if (maxError != null) {
            map.putAll(C4577la.m49485a(maxError));
        }
        this.f56335a.m51997D().m49512a(C4540ka.f55740H, (Map) map);
        if (CollectionUtils.isEmpty(maxAdWaterfallInfoImpl.getPostbackUrls())) {
            return;
        }
        HashMap map2 = new HashMap(8);
        CollectionUtils.putStringIfValid("mcode", maxAdWaterfallInfoImpl.getMCode(), map2);
        CollectionUtils.putStringIfValid("ad_unit_id", str, map2);
        CollectionUtils.putStringIfValid("ad_format", maxAdFormat.getLabel(), map2);
        CollectionUtils.putStringIfValid("name", maxAdWaterfallInfoImpl.getName(), map2);
        CollectionUtils.putLongIfValid("request_latency_ms", Long.valueOf(j4), map2);
        CollectionUtils.putLongIfValid("request_start_timestamp_ms", Long.valueOf(j3), map2);
        CollectionUtils.putLongIfValid("wf_latency_ms", Long.valueOf(maxAdWaterfallInfoImpl.getLatencyMillis()), map2);
        List<MaxNetworkResponseInfo> networkResponses = maxAdWaterfallInfoImpl.getNetworkResponses();
        ArrayList arrayList = new ArrayList(networkResponses.size());
        for (MaxNetworkResponseInfo maxNetworkResponseInfo : networkResponses) {
            MaxMediatedNetworkInfo mediatedNetwork = maxNetworkResponseInfo.getMediatedNetwork();
            HashMap map3 = new HashMap(5);
            CollectionUtils.putStringIfValid("bcode", ((MaxNetworkResponseInfoImpl) maxNetworkResponseInfo).getBCode(), map3);
            map3.put("name", mediatedNetwork.getName());
            CollectionUtils.putLongIfValid("latency_ms", Long.valueOf(maxNetworkResponseInfo.getLatencyMillis()), map3);
            map3.put("load_state", Integer.valueOf(maxNetworkResponseInfo.getAdLoadState().ordinal()));
            MaxErrorImpl maxErrorImpl = (MaxErrorImpl) maxNetworkResponseInfo.getError();
            if (maxErrorImpl != null) {
                HashMap map4 = new HashMap(4);
                map4.put("error_code", Integer.valueOf(maxErrorImpl.getCode()));
                map4.put("error_message", maxErrorImpl.getMessage());
                map4.put("third_party_sdk_error_code", Integer.valueOf(maxErrorImpl.getMediatedNetworkErrorCode()));
                map4.put("third_party_sdk_error_message", maxErrorImpl.getMediatedNetworkErrorMessage());
                map3.put("error_info", map4);
            }
            arrayList.add(map3);
        }
        map2.put("ads_info", arrayList);
        m49773a("mwf_info", maxAdWaterfallInfoImpl.getPostbackUrls(), Collections.EMPTY_MAP, (Map) map2, (MaxError) null, (C4793oe) null, false);
    }

    public void setCustomPostBodyData(JSONObject jSONObject) {
        this.f56338d.set(jSONObject);
    }

    public void showFullscreenAd(final C4434he c4434he, final Activity activity, final AbstractC4640a.a aVar) {
        if (c4434he == null) {
            throw new IllegalArgumentException("No ad specified");
        }
        if (activity == null && MaxAdFormat.APP_OPEN != c4434he.getFormat()) {
            throw new IllegalArgumentException("No activity specified");
        }
        this.f56335a.m51995B().m52202a(true);
        final C4680g c4680gM49777b = m49777b(c4434he);
        long jM48524n0 = c4434he.m48524n0();
        if (C5030n.m52216a()) {
            this.f56336b.m52231d("MediationService", "Showing ad " + c4434he.getAdUnitId() + " with delay of " + jM48524n0 + "ms...");
        }
        AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.mediation.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f56660b.m49758a(c4434he, c4680gM49777b, activity, aVar);
            }
        }, jM48524n0);
    }

    public void showFullscreenAd(final C4434he c4434he, final ViewGroup viewGroup, final Lifecycle lifecycle, final Activity activity, final AbstractC4640a.a aVar) {
        if (c4434he == null) {
            throw new IllegalArgumentException("No ad specified");
        }
        if (activity == null) {
            throw new IllegalArgumentException("No activity specified");
        }
        this.f56335a.m51995B().m52202a(true);
        final C4680g c4680gM49777b = m49777b(c4434he);
        long jM48524n0 = c4434he.m48524n0();
        if (C5030n.m52216a()) {
            this.f56336b.m52231d("MediationService", "Showing ad " + c4434he.getAdUnitId() + " with delay of " + jM48524n0 + "ms...");
        }
        AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.mediation.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f56667b.m49759a(c4434he, c4680gM49777b, viewGroup, lifecycle, activity, aVar);
            }
        }, jM48524n0);
    }
}
