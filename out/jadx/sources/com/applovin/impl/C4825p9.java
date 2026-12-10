package com.applovin.impl;

import android.app.Activity;
import android.os.SystemClock;
import android.view.ViewGroup;
import com.applovin.impl.adview.C4149g;
import com.applovin.impl.adview.C4157k;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.impl.sdk.p038ad.C4961a;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.applovin.impl.p9 */
/* JADX INFO: loaded from: classes9.dex */
public class C4825p9 extends AbstractC4788o9 {

    /* JADX INFO: renamed from: K */
    private final C4868q9 f57354K;

    /* JADX INFO: renamed from: L */
    private C5264x1 f57355L;

    /* JADX INFO: renamed from: M */
    private long f57356M;

    /* JADX INFO: renamed from: N */
    private final AtomicBoolean f57357N;

    public C4825p9(AbstractC4963b abstractC4963b, Activity activity, Map map, C5018j c5018j, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(abstractC4963b, activity, map, c5018j, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        this.f57354K = new C4868q9(this.f57113a, this.f57116d, this.f57114b);
        this.f57357N = new AtomicBoolean();
    }

    /* JADX INFO: renamed from: A */
    private long m50646A() {
        AbstractC4963b abstractC4963b = this.f57113a;
        if (!(abstractC4963b instanceof C4961a)) {
            return 0L;
        }
        float fM51622n1 = ((C4961a) abstractC4963b).m51622n1();
        if (fM51622n1 <= 0.0f) {
            fM51622n1 = this.f57113a.m51781p();
        }
        return (long) (AbstractC5325yp.m54258c(fM51622n1) * (((double) this.f57113a.m51698E()) / 100.0d));
    }

    /* JADX INFO: renamed from: B */
    private int m50648B() {
        C5264x1 c5264x1;
        int iMin = 100;
        if (m50422k()) {
            if (!m50655C() && (c5264x1 = this.f57355L) != null) {
                iMin = (int) Math.min(100.0d, ((this.f57356M - c5264x1.m53668b()) / this.f57356M) * 100.0d);
            }
            if (C5030n.m52216a()) {
                this.f57115c.m52227a("AppLovinFullscreenActivity", "Ad engaged at " + iMin + "%");
            }
        }
        return iMin;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public /* synthetic */ void m50651D() {
        if (C5030n.m52216a()) {
            this.f57115c.m52227a("AppLovinFullscreenActivity", "Marking ad as fully watched");
        }
        this.f57357N.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public /* synthetic */ void m50652E() {
        this.f57127p = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public /* synthetic */ void m50653F() {
        ArrayList arrayList = new ArrayList();
        C4149g c4149g = this.f57122k;
        if (c4149g != null) {
            arrayList.add(new C4758ng(c4149g, FriendlyObstructionPurpose.CLOSE_AD, "close button"));
        }
        C4157k c4157k = this.f57121j;
        if (c4157k != null && c4157k.m46020a()) {
            C4157k c4157k2 = this.f57121j;
            arrayList.add(new C4758ng(c4157k2, FriendlyObstructionPurpose.NOT_VISIBLE, c4157k2.getIdentifier()));
        }
        this.f57113a.getAdEventTracker().m49561b(this.f57120i, arrayList);
    }

    /* JADX INFO: renamed from: H */
    private void m50654H() {
        this.f57354K.mo50221a(this.f57123l);
        this.f57127p = SystemClock.elapsedRealtime();
        this.f57357N.set(true);
    }

    /* JADX INFO: renamed from: C */
    protected boolean m50655C() {
        if (!(this.f57110H && this.f57113a.m51750c1()) && m50422k()) {
            return this.f57357N.get();
        }
        return true;
    }

    /* JADX INFO: renamed from: G */
    protected void m50656G() {
        long jM51727W;
        long millis = 0;
        if (this.f57113a.m51725V() >= 0 || this.f57113a.m51727W() >= 0) {
            if (this.f57113a.m51725V() >= 0) {
                jM51727W = this.f57113a.m51725V();
            } else {
                if (this.f57113a.m51734Z0()) {
                    int iM51622n1 = (int) ((C4961a) this.f57113a).m51622n1();
                    if (iM51622n1 > 0) {
                        millis = TimeUnit.SECONDS.toMillis(iM51622n1);
                    } else {
                        int iM51781p = (int) this.f57113a.m51781p();
                        if (iM51781p > 0) {
                            millis = TimeUnit.SECONDS.toMillis(iM51781p);
                        }
                    }
                }
                jM51727W = (long) (millis * (((double) this.f57113a.m51727W()) / 100.0d));
            }
            m50412b(jM51727W);
        }
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: a */
    public void mo50404a(long j3) {
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: a */
    public void mo50406a(ViewGroup viewGroup) {
        this.f57354K.m50829a(this.f57122k, this.f57121j, this.f57120i, viewGroup);
        if (m50411a(false)) {
            return;
        }
        C4157k c4157k = this.f57121j;
        if (c4157k != null) {
            c4157k.m46021b();
        }
        this.f57120i.renderAd(this.f57113a);
        mo50409a("javascript:al_onPoststitialShow();", this.f57113a.m51696D());
        if (m50422k()) {
            long jM50646A = m50646A();
            this.f57356M = jM50646A;
            if (jM50646A > 0) {
                if (C5030n.m52216a()) {
                    this.f57115c.m52227a("AppLovinFullscreenActivity", "Scheduling timer for ad fully watched in " + this.f57356M + "ms...");
                }
                this.f57355L = C5264x1.m53663a(this.f57356M, this.f57114b, new Runnable() { // from class: com.applovin.impl.x00
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f60200b.m50651D();
                    }
                });
            }
        }
        if (this.f57122k != null) {
            if (this.f57113a.m51781p() >= 0) {
                m50407a(this.f57122k, this.f57113a.m51781p(), new Runnable() { // from class: com.applovin.impl.y00
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f60569b.m50652E();
                    }
                });
            } else {
                this.f57122k.setVisibility(0);
            }
        }
        m50656G();
        this.f57114b.m52066i0().m52700a(new C4516jn(this.f57114b, "updateMainViewOM", new Runnable() { // from class: com.applovin.impl.z00
            @Override // java.lang.Runnable
            public final void run() {
                this.f60745b.m50653F();
            }
        }), C5137tm.b.OTHER, TimeUnit.SECONDS.toMillis(1L));
        m50428r();
        super.m50416c(AbstractC5325yp.m54273e(this.f57114b));
    }

    @Override // com.applovin.impl.C4504jb.a
    /* JADX INFO: renamed from: b */
    public void mo48982b() {
    }

    @Override // com.applovin.impl.C4504jb.a
    /* JADX INFO: renamed from: c */
    public void mo48983c() {
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: f */
    public void mo50417f() {
        mo50425o();
        C5264x1 c5264x1 = this.f57355L;
        if (c5264x1 != null) {
            c5264x1.m53667a();
            this.f57355L = null;
        }
        super.mo50417f();
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: h */
    public void mo50419h() {
        super.mo50419h();
        m50654H();
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: i */
    public void mo50420i() {
        super.mo50420i();
        m50654H();
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: o */
    protected void mo50425o() {
        super.m50403a(m50648B(), false, m50655C(), -2L);
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: x */
    public void mo50434x() {
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: y */
    public void mo50435y() {
        mo50406a((ViewGroup) null);
    }
}
