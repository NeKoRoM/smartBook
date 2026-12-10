package com.applovin.impl.mediation;

import android.content.Context;
import android.os.SystemClock;
import com.applovin.impl.AbstractC4358fc;
import com.applovin.impl.AbstractC4360fe;
import com.applovin.impl.AbstractC5166ue;
import com.applovin.impl.AbstractC5325yp;
import com.applovin.impl.AbstractRunnableC5321yl;
import com.applovin.impl.C4368fm;
import com.applovin.impl.C4589lm;
import com.applovin.impl.C5097sj;
import com.applovin.impl.C5137tm;
import com.applovin.impl.mediation.ads.AbstractC4640a;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.sdk.AppLovinSdkUtils;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.applovin.impl.mediation.d */
/* JADX INFO: loaded from: classes12.dex */
public class C4666d {

    /* JADX INFO: renamed from: a */
    private final C5018j f56506a;

    /* JADX INFO: renamed from: b */
    private final Map f56507b = new HashMap(4);

    /* JADX INFO: renamed from: c */
    private final Object f56508c = new Object();

    /* JADX INFO: renamed from: d */
    private final Map f56509d = new HashMap(4);

    /* JADX INFO: renamed from: e */
    private final Object f56510e = new Object();

    /* JADX INFO: renamed from: f */
    private final Map f56511f = new HashMap();

    /* JADX INFO: renamed from: g */
    private final Object f56512g = new Object();

    /* JADX INFO: renamed from: com.applovin.impl.mediation.d$a */
    class a implements C4368fm.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ long f56513a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f56514b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f56515c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ MaxAdFormat f56516d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ Map f56517e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ Map f56518f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ Context f56519g;

        /* JADX INFO: renamed from: h */
        final /* synthetic */ AbstractC4640a.a f56520h;

        a(long j3, Map map, String str, MaxAdFormat maxAdFormat, Map map2, Map map3, Context context, AbstractC4640a.a aVar) {
            this.f56513a = j3;
            this.f56514b = map;
            this.f56515c = str;
            this.f56516d = maxAdFormat;
            this.f56517e = map2;
            this.f56518f = map3;
            this.f56519g = context;
            this.f56520h = aVar;
        }

        @Override // com.applovin.impl.C4368fm.b
        /* JADX INFO: renamed from: a */
        public void mo48056a(JSONArray jSONArray) {
            this.f56514b.put("sct_ms", Long.valueOf(SystemClock.elapsedRealtime() - this.f56513a));
            this.f56514b.put("calfc", Integer.valueOf(C4666d.this.m49935b(this.f56515c)));
            C4589lm c4589lm = new C4589lm(this.f56515c, this.f56516d, this.f56517e, this.f56518f, this.f56514b, jSONArray, this.f56519g, C4666d.this.f56506a, this.f56520h);
            if (((Boolean) C4666d.this.f56506a.m52027a(AbstractC5166ue.f59572E7)).booleanValue()) {
                C4666d.this.f56506a.m52066i0().m52699a((AbstractRunnableC5321yl) c4589lm, C5137tm.b.MEDIATION);
            } else {
                C4666d.this.f56506a.m52066i0().m52697a(c4589lm);
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.mediation.d$b */
    /* JADX INFO: loaded from: classes3.dex */
    public enum b {
        PUBLISHER_INITIATED("publisher_initiated"),
        SEQUENTIAL_OR_PRECACHE("sequential_or_precache"),
        REFRESH(ToolBar.REFRESH),
        EXPONENTIAL_RETRY("exponential_retry"),
        EXPIRED("expired"),
        NATIVE_AD_PLACER("native_ad_placer");


        /* JADX INFO: renamed from: a */
        private final String f56529a;

        b(String str) {
            this.f56529a = str;
        }

        /* JADX INFO: renamed from: b */
        public String m49940b() {
            return this.f56529a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.applovin.impl.mediation.d$c */
    /* JADX INFO: loaded from: classes2.dex */
    static class c implements AbstractC4640a.a {

        /* JADX INFO: renamed from: a */
        private final C5018j f56530a;

        /* JADX INFO: renamed from: b */
        private final WeakReference f56531b;

        /* JADX INFO: renamed from: c */
        private final C4666d f56532c;

        /* JADX INFO: renamed from: d */
        private final d f56533d;

        /* JADX INFO: renamed from: f */
        private final MaxAdFormat f56534f;

        /* JADX INFO: renamed from: g */
        private final Map f56535g;

        /* JADX INFO: renamed from: h */
        private final Map f56536h;

        /* JADX INFO: renamed from: i */
        private final Map f56537i;

        /* JADX INFO: renamed from: j */
        private final int f56538j;

        /* JADX INFO: renamed from: k */
        private long f56539k;

        /* JADX INFO: renamed from: l */
        private long f56540l;

        private c(Map map, Map map2, Map map3, d dVar, MaxAdFormat maxAdFormat, long j3, long j4, C4666d c4666d, C5018j c5018j, Context context) {
            this.f56530a = c5018j;
            this.f56531b = new WeakReference(context);
            this.f56532c = c4666d;
            this.f56533d = dVar;
            this.f56534f = maxAdFormat;
            this.f56536h = map2;
            this.f56535g = map;
            this.f56537i = map3;
            this.f56539k = j3;
            this.f56540l = j4;
            if (CollectionUtils.getBoolean(map2, "disable_auto_retries")) {
                this.f56538j = -1;
            } else if (maxAdFormat.isAdViewAd() && CollectionUtils.getBoolean(map2, "auto_refresh_stopped")) {
                this.f56538j = Math.min(2, ((Integer) c5018j.m52027a(AbstractC5166ue.f59623t7)).intValue());
            } else {
                this.f56538j = ((Integer) c5018j.m52027a(AbstractC5166ue.f59623t7)).intValue();
            }
        }

        /* synthetic */ c(Map map, Map map2, Map map3, d dVar, MaxAdFormat maxAdFormat, long j3, long j4, C4666d c4666d, C5018j c5018j, Context context, a aVar) {
            this(map, map2, map3, dVar, maxAdFormat, j3, j4, c4666d, c5018j, context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m49941a(int i3, String str) {
            this.f56536h.put("retry_delay_sec", Integer.valueOf(i3));
            this.f56536h.put("retry_attempt", Integer.valueOf(this.f56533d.f56544d));
            Context contextM51984m = (Context) this.f56531b.get();
            if (contextM51984m == null) {
                contextM51984m = C5018j.m51984m();
            }
            Context context = contextM51984m;
            this.f56537i.put("art", b.EXPONENTIAL_RETRY.m49940b());
            this.f56537i.put("era", Integer.valueOf(this.f56533d.f56544d));
            this.f56540l = System.currentTimeMillis();
            this.f56532c.m49931a(str, this.f56534f, this.f56535g, this.f56536h, this.f56537i, context, this);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd maxAd) {
            throw new IllegalStateException("Wrong callback invoked for ad: " + maxAd);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(final String str, MaxError maxError) {
            this.f56532c.m49936c(str);
            if (((Boolean) this.f56530a.m52027a(AbstractC5166ue.f59625v7)).booleanValue() && this.f56533d.f56543c.get()) {
                this.f56530a.m52003I();
                if (C5030n.m52216a()) {
                    this.f56530a.m52003I().m52227a("MediationAdLoadManager", "Ad failed to load but its load state was destroyed");
                    return;
                }
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f56539k;
            MaxAdWaterfallInfoImpl maxAdWaterfallInfoImpl = (MaxAdWaterfallInfoImpl) maxError.getWaterfall();
            if (maxAdWaterfallInfoImpl != null) {
                this.f56530a.m52011P().processWaterfallInfoPostback(str, this.f56534f, maxAdWaterfallInfoImpl, maxError, this.f56540l, jElapsedRealtime);
            }
            boolean z2 = maxError.getCode() == -5603 && AbstractC5325yp.m54263c(this.f56530a) && ((Boolean) this.f56530a.m52027a(C5097sj.f58957g6)).booleanValue();
            if (this.f56530a.m52041a(AbstractC5166ue.f59624u7, this.f56534f) && this.f56533d.f56544d < this.f56538j && !z2) {
                d.m49950f(this.f56533d);
                final int iPow = (int) Math.pow(2.0d, this.f56533d.f56544d);
                AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.mediation.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f56739b.m49941a(iPow, str);
                    }
                }, TimeUnit.SECONDS.toMillis(iPow));
                return;
            }
            this.f56533d.f56544d = 0;
            this.f56533d.f56542b.set(false);
            if (this.f56533d.f56545e != null) {
                MaxErrorImpl maxErrorImpl = (MaxErrorImpl) maxError;
                maxErrorImpl.setLoadTag(this.f56533d.f56541a);
                maxErrorImpl.setRequestLatencyMillis(jElapsedRealtime);
                AbstractC4358fc.m47845a(this.f56533d.f56545e, str, maxError);
                this.f56533d.f56545e = null;
            }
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
    }

    /* JADX INFO: renamed from: com.applovin.impl.mediation.d$d */
    /* JADX INFO: loaded from: classes6.dex */
    private static class d {

        /* JADX INFO: renamed from: a */
        private final String f56541a;

        /* JADX INFO: renamed from: b */
        private final AtomicBoolean f56542b;

        /* JADX INFO: renamed from: c */
        private final AtomicBoolean f56543c;

        /* JADX INFO: renamed from: d */
        private int f56544d;

        /* JADX INFO: renamed from: e */
        private volatile AbstractC4640a.a f56545e;

        private d(String str) {
            this.f56542b = new AtomicBoolean();
            this.f56543c = new AtomicBoolean();
            this.f56541a = str;
        }

        /* synthetic */ d(String str, a aVar) {
            this(str);
        }

        /* JADX INFO: renamed from: f */
        static /* synthetic */ int m49950f(d dVar) {
            int i3 = dVar.f56544d;
            dVar.f56544d = i3 + 1;
            return i3;
        }
    }

    public C4666d(C5018j c5018j) {
        this.f56506a = c5018j;
    }

    /* JADX INFO: renamed from: a */
    private d m49924a(String str, String str2) {
        d dVar;
        synchronized (this.f56508c) {
            try {
                String strM49932b = m49932b(str, str2);
                dVar = (d) this.f56507b.get(strM49932b);
                if (dVar == null) {
                    dVar = new d(str2, null);
                    this.f56507b.put(strM49932b, dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m49926a(AbstractC4360fe abstractC4360fe) {
        synchronized (this.f56510e) {
            try {
                if (this.f56509d.containsKey(abstractC4360fe.getAdUnitId())) {
                    C5030n.m52223h("AppLovinSdk", "Ad in cache already: " + abstractC4360fe.getAdUnitId());
                }
                this.f56509d.put(abstractC4360fe.getAdUnitId(), abstractC4360fe);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m49930a(String str) {
        synchronized (this.f56512g) {
            try {
                this.f56506a.m52003I();
                if (C5030n.m52216a()) {
                    this.f56506a.m52003I().m52227a("MediationAdLoadManager", "Clearing ad load failures count for ad unit ID: " + str);
                }
                this.f56511f.remove(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m49931a(String str, MaxAdFormat maxAdFormat, Map map, Map map2, Map map3, Context context, AbstractC4640a.a aVar) {
        this.f56506a.m52066i0().m52699a((AbstractRunnableC5321yl) new C4368fm(str, maxAdFormat, map, context, this.f56506a, new a(SystemClock.elapsedRealtime(), map3, str, maxAdFormat, map, map2, context, aVar)), C5137tm.b.MEDIATION);
    }

    /* JADX INFO: renamed from: b */
    private String m49932b(String str, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        if (str2 != null) {
            str3 = "-" + str2;
        } else {
            str3 = "";
        }
        sb.append(str3);
        return sb.toString();
    }

    /* JADX INFO: renamed from: e */
    private AbstractC4360fe m49933e(String str) {
        AbstractC4360fe abstractC4360fe;
        synchronized (this.f56510e) {
            abstractC4360fe = (AbstractC4360fe) this.f56509d.get(str);
            this.f56509d.remove(str);
        }
        return abstractC4360fe;
    }

    /* JADX INFO: renamed from: a */
    public void m49934a(String str, String str2, MaxAdFormat maxAdFormat, b bVar, Map map, Map map2, Context context, AbstractC4640a.a aVar) {
        AbstractC4360fe abstractC4360feM49933e = (this.f56506a.m52070k0().m53595d() || AbstractC5325yp.m54276f(C5018j.m51984m())) ? null : m49933e(str);
        if (abstractC4360feM49933e != null) {
            abstractC4360feM49933e.m48003i(str2);
            abstractC4360feM49933e.m47966A().m50076c().m49792a(aVar);
            aVar.onAdLoaded(abstractC4360feM49933e);
            if (abstractC4360feM49933e.m47980P().endsWith("load")) {
                aVar.onAdRevenuePaid(abstractC4360feM49933e);
            }
        }
        d dVarM49924a = m49924a(str, str2);
        if (dVarM49924a.f56542b.compareAndSet(false, true)) {
            if (abstractC4360feM49933e == null) {
                dVarM49924a.f56545e = aVar;
            }
            Map mapSynchronizedMap = Collections.synchronizedMap(new HashMap());
            mapSynchronizedMap.put("art", bVar.m49940b());
            if (StringUtils.isValidString(str2)) {
                mapSynchronizedMap.put("alt", str2);
            }
            m49931a(str, maxAdFormat, map, map2, mapSynchronizedMap, context, new c(map, map2, mapSynchronizedMap, dVarM49924a, maxAdFormat, SystemClock.elapsedRealtime(), System.currentTimeMillis(), this, this.f56506a, context, null));
            return;
        }
        if (dVarM49924a.f56545e != null && dVarM49924a.f56545e != aVar) {
            C5030n.m52225j("MediationAdLoadManager", "Attempting to load ad for same ad unit id (" + str + ") while another ad load is already in progress!");
        }
        dVarM49924a.f56545e = aVar;
    }

    /* JADX INFO: renamed from: b */
    public int m49935b(String str) {
        int iIntValue;
        synchronized (this.f56512g) {
            try {
                Integer num = (Integer) this.f56511f.get(str);
                iIntValue = num != null ? num.intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }

    /* JADX INFO: renamed from: c */
    public void m49936c(String str) {
        synchronized (this.f56512g) {
            try {
                this.f56506a.m52003I();
                if (C5030n.m52216a()) {
                    this.f56506a.m52003I().m52227a("MediationAdLoadManager", "Incrementing ad load failures count for ad unit ID: " + str);
                }
                Integer num = (Integer) this.f56511f.get(str);
                if (num == null) {
                    num = 0;
                }
                this.f56511f.put(str, Integer.valueOf(num.intValue() + 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m49937c(String str, String str2) {
        synchronized (this.f56508c) {
            String strM49932b = m49932b(str, str2);
            m49924a(str, str2).f56543c.set(true);
            this.f56507b.remove(strM49932b);
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m49938d(String str) {
        boolean z2;
        synchronized (this.f56510e) {
            z2 = this.f56509d.get(str) != null;
        }
        return z2;
    }
}
