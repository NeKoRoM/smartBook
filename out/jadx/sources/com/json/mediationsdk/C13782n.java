package com.json.mediationsdk;

import com.json.C13514gf;
import com.json.C13732m5;
import com.json.C14112to;
import com.json.environment.thread.IronSourceThreadManager;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.n */
/* JADX INFO: loaded from: classes13.dex */
public class C13782n {

    /* JADX INFO: renamed from: f */
    private static final C13782n f101830f = new C13782n();

    /* JADX INFO: renamed from: a */
    private final Map<String, Long> f101831a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final Map<String, Boolean> f101832b = new HashMap();

    /* JADX INFO: renamed from: c */
    private int f101833c;

    /* JADX INFO: renamed from: d */
    private int f101834d;

    /* JADX INFO: renamed from: e */
    private int f101835e;

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.n$a */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ IronSource.AD_UNIT f101836a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ IronSourceError f101837b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f101838c;

        a(IronSource.AD_UNIT ad_unit, IronSourceError ironSourceError, String str) {
            this.f101836a = ad_unit;
            this.f101837b = ironSourceError;
            this.f101838c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            IronLog.INTERNAL.verbose("onAdLoadFailed - invokeCallback after delaying");
            C13782n.this.m96510a(this.f101836a, this.f101837b);
            C13782n.this.f101832b.put(this.f101838c, Boolean.FALSE);
        }
    }

    private C13782n() {
    }

    /* JADX INFO: renamed from: a */
    private int m96507a(IronSource.AD_UNIT ad_unit) {
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO) {
            return this.f101834d;
        }
        if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL) {
            return this.f101833c;
        }
        if (ad_unit == IronSource.AD_UNIT.BANNER) {
            return this.f101835e;
        }
        IronLog.INTERNAL.warning("ad unit not supported - " + ad_unit);
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C13782n m96508a() {
        return f101830f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m96510a(IronSource.AD_UNIT ad_unit, IronSourceError ironSourceError) {
        this.f101831a.put(ad_unit.toString(), Long.valueOf(System.currentTimeMillis()));
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO) {
            C14112to.m98407a().m98435a(ironSourceError);
            return;
        }
        if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL) {
            C13514gf.m94830a().m94858a(ironSourceError);
            return;
        }
        if (ad_unit == IronSource.AD_UNIT.BANNER) {
            C13732m5.m96006a().m96029a(ironSourceError);
            return;
        }
        IronLog.INTERNAL.warning("ad unit not supported - " + ad_unit);
    }

    /* JADX INFO: renamed from: a */
    public void m96512a(IronSource.AD_UNIT ad_unit, int i3) {
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO) {
            this.f101834d = i3;
            return;
        }
        if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL) {
            this.f101833c = i3;
            return;
        }
        if (ad_unit == IronSource.AD_UNIT.BANNER) {
            this.f101835e = i3;
            return;
        }
        IronLog.INTERNAL.warning("ad unit not supported - " + ad_unit);
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m96513b(IronSource.AD_UNIT ad_unit, IronSourceError ironSourceError) {
        if (m96514b(ad_unit)) {
            return;
        }
        String string = ad_unit.toString();
        if (!this.f101831a.containsKey(string)) {
            m96510a(ad_unit, ironSourceError);
            return;
        }
        long jM96507a = ((long) m96507a(ad_unit)) * 1000;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f101831a.get(string).longValue();
        if (jCurrentTimeMillis > jM96507a) {
            m96510a(ad_unit, ironSourceError);
            return;
        }
        this.f101832b.put(string, Boolean.TRUE);
        long j3 = jM96507a - jCurrentTimeMillis;
        IronLog.INTERNAL.verbose("delaying callback by " + j3);
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(ad_unit, ironSourceError, string), j3);
    }

    /* JADX INFO: renamed from: b */
    public synchronized boolean m96514b(IronSource.AD_UNIT ad_unit) {
        if (!this.f101832b.containsKey(ad_unit.toString())) {
            return false;
        }
        return this.f101832b.get(ad_unit.toString()).booleanValue();
    }
}
