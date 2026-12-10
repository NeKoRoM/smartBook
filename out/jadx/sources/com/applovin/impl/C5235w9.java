package com.applovin.impl;

import android.R;
import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.applovin.impl.adview.C4149g;
import com.applovin.impl.adview.C4157k;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.impl.sdk.p038ad.C4961a;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.C5388R;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.applovin.impl.w9 */
/* JADX INFO: loaded from: classes2.dex */
public class C5235w9 extends AbstractC4788o9 implements InterfaceC4383g0 {

    /* JADX INFO: renamed from: K */
    private final C5272x9 f60022K;

    /* JADX INFO: renamed from: L */
    private final C4149g f60023L;

    /* JADX INFO: renamed from: M */
    private final ImageView f60024M;

    /* JADX INFO: renamed from: N */
    private final C4778o f60025N;

    /* JADX INFO: renamed from: O */
    private final boolean f60026O;

    /* JADX INFO: renamed from: P */
    private double f60027P;

    /* JADX INFO: renamed from: Q */
    private double f60028Q;

    /* JADX INFO: renamed from: R */
    private final AtomicBoolean f60029R;

    /* JADX INFO: renamed from: S */
    private final AtomicBoolean f60030S;

    /* JADX INFO: renamed from: T */
    private boolean f60031T;

    /* JADX INFO: renamed from: U */
    private long f60032U;

    /* JADX INFO: renamed from: V */
    private long f60033V;

    /* JADX INFO: renamed from: com.applovin.impl.w9$b */
    /* JADX INFO: loaded from: classes4.dex */
    private class b implements View.OnClickListener {
        private b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view == C5235w9.this.f60023L) {
                C5235w9.this.m53404K();
                return;
            }
            if (view == C5235w9.this.f60024M) {
                C5235w9.this.m53405L();
                return;
            }
            C5030n c5030n = C5235w9.this.f57115c;
            if (C5030n.m52216a()) {
                C5235w9.this.f57115c.m52230b("AppLovinFullscreenActivity", "Unhandled click on widget: " + view);
            }
        }
    }

    public C5235w9(AbstractC4963b abstractC4963b, Activity activity, Map map, C5018j c5018j, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(abstractC4963b, activity, map, c5018j, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        this.f60022K = new C5272x9(this.f57113a, this.f57116d, this.f57114b);
        boolean zMo46254K0 = this.f57113a.mo46254K0();
        this.f60026O = zMo46254K0;
        this.f60029R = new AtomicBoolean();
        this.f60030S = new AtomicBoolean();
        this.f60031T = AbstractC5325yp.m54273e(this.f57114b);
        this.f60032U = -2L;
        this.f60033V = 0L;
        b bVar = new b();
        if (abstractC4963b.m51776m0() >= 0) {
            C4149g c4149g = new C4149g(abstractC4963b.m51753d0(), activity);
            this.f60023L = c4149g;
            c4149g.setVisibility(8);
            c4149g.setOnClickListener(bVar);
        } else {
            this.f60023L = null;
        }
        if (m53397a(this.f60031T, c5018j)) {
            ImageView imageView = new ImageView(activity);
            this.f60024M = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setClickable(true);
            imageView.setOnClickListener(bVar);
            m53399d(this.f60031T);
        } else {
            this.f60024M = null;
        }
        if (!zMo46254K0) {
            this.f60025N = null;
            return;
        }
        C4778o c4778o = new C4778o(activity, ((Integer) c5018j.m52027a(C5097sj.f59081w2)).intValue(), R.attr.progressBarStyleLarge);
        this.f60025N = c4778o;
        c4778o.setColor(Color.parseColor("#75FFFFFF"));
        c4778o.setBackgroundColor(Color.parseColor("#00000000"));
        c4778o.setVisibility(8);
    }

    /* JADX INFO: renamed from: A */
    private void m53386A() {
        this.f57135x++;
        if (this.f57113a.m51692B()) {
            if (C5030n.m52216a()) {
                this.f57115c.m52227a("AppLovinFullscreenActivity", "Dismissing ad on video skip...");
            }
            mo50417f();
        } else {
            if (C5030n.m52216a()) {
                this.f57115c.m52227a("AppLovinFullscreenActivity", "Skipping video...");
            }
            m53403J();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public /* synthetic */ void m53389C() {
        this.f60032U = -1L;
        this.f60033V = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public /* synthetic */ void m53391D() {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public /* synthetic */ void m53393E() {
        this.f57127p = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public void m53394G() {
        if (this.f60030S.compareAndSet(false, true)) {
            m50407a(this.f60023L, this.f57113a.m51776m0(), new Runnable() { // from class: com.applovin.impl.b80
                @Override // java.lang.Runnable
                public final void run() {
                    this.f53294b.m53389C();
                }
            });
        }
    }

    /* JADX INFO: renamed from: I */
    private void m53395I() {
        this.f60022K.mo50221a(this.f57123l);
        this.f57127p = SystemClock.elapsedRealtime();
        this.f60027P = 100.0d;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m53397a(boolean z2, C5018j c5018j) {
        if (!((Boolean) c5018j.m52027a(C5097sj.f58993l2)).booleanValue()) {
            return false;
        }
        if (!((Boolean) c5018j.m52027a(C5097sj.f59001m2)).booleanValue() || z2) {
            return true;
        }
        return ((Boolean) c5018j.m52027a(C5097sj.f59017o2)).booleanValue();
    }

    /* JADX INFO: renamed from: d */
    private void m53399d(boolean z2) {
        if (AbstractC5340z3.m54352f()) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) this.f57116d.getDrawable(z2 ? C5388R.drawable.applovin_ic_unmute_to_mute : C5388R.drawable.applovin_ic_mute_to_unmute);
            if (animatedVectorDrawable != null) {
                this.f60024M.setScaleType(ImageView.ScaleType.FIT_XY);
                this.f60024M.setImageDrawable(animatedVectorDrawable);
                animatedVectorDrawable.start();
                return;
            }
        }
        ImageViewUtils.setImageUri(this.f60024M, z2 ? this.f57113a.m51709M() : this.f57113a.m51762g0(), this.f57114b);
    }

    /* JADX INFO: renamed from: B */
    protected boolean m53400B() {
        return (this.f57110H && this.f57113a.m51750c1()) || this.f60027P >= ((double) this.f57113a.m51780o0());
    }

    /* JADX INFO: renamed from: F */
    protected void m53401F() {
        long jM51727W;
        long millis;
        if (this.f57113a.m51725V() >= 0 || this.f57113a.m51727W() >= 0) {
            if (this.f57113a.m51725V() >= 0) {
                jM51727W = this.f57113a.m51725V();
            } else {
                C4961a c4961a = (C4961a) this.f57113a;
                double d3 = this.f60028Q;
                long millis2 = d3 > 0.0d ? TimeUnit.SECONDS.toMillis((long) d3) : 0L;
                if (c4961a.m51734Z0()) {
                    int iM51622n1 = (int) ((C4961a) this.f57113a).m51622n1();
                    if (iM51622n1 > 0) {
                        millis = TimeUnit.SECONDS.toMillis(iM51622n1);
                    } else {
                        int iM51781p = (int) c4961a.m51781p();
                        if (iM51781p > 0) {
                            millis = TimeUnit.SECONDS.toMillis(iM51781p);
                        }
                    }
                    millis2 += millis;
                }
                jM51727W = (long) (millis2 * (((double) this.f57113a.m51727W()) / 100.0d));
            }
            m50412b(jM51727W);
        }
    }

    /* JADX INFO: renamed from: H */
    protected boolean m53402H() {
        return m50422k() && !m53400B();
    }

    /* JADX INFO: renamed from: J */
    public void m53403J() {
        if (this.f60029R.compareAndSet(false, true)) {
            if (C5030n.m52216a()) {
                this.f57115c.m52227a("AppLovinFullscreenActivity", "Showing postitial...");
            }
            m50415c("javascript:al_showPostitial();");
            C4149g c4149g = this.f60023L;
            if (c4149g != null) {
                c4149g.setVisibility(8);
            }
            ImageView imageView = this.f60024M;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            C4778o c4778o = this.f60025N;
            if (c4778o != null) {
                c4778o.m50336b();
            }
            if (this.f57122k != null) {
                if (this.f57113a.m51781p() >= 0) {
                    m50407a(this.f57122k, this.f57113a.m51781p(), new Runnable() { // from class: com.applovin.impl.e80
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f54125b.m53393E();
                        }
                    });
                } else {
                    this.f57122k.setVisibility(0);
                }
            }
            this.f57120i.getController().m45919E();
            m50428r();
        }
    }

    /* JADX INFO: renamed from: K */
    public void m53404K() {
        this.f60032U = SystemClock.elapsedRealtime() - this.f60033V;
        if (C5030n.m52216a()) {
            this.f57115c.m52227a("AppLovinFullscreenActivity", "Attempting to skip video with skip time: " + this.f60032U + "ms");
        }
        if (!m53402H()) {
            m53386A();
            return;
        }
        m50426p();
        if (C5030n.m52216a()) {
            this.f57115c.m52227a("AppLovinFullscreenActivity", "Prompting incentivized ad close warning");
        }
        this.f57107E.m48981e();
    }

    /* JADX INFO: renamed from: L */
    protected void m53405L() {
        this.f60031T = !this.f60031T;
        m50415c("javascript:al_setVideoMuted(" + this.f60031T + ");");
        m53399d(this.f60031T);
        m50410a(this.f60031T, 0L);
    }

    @Override // com.applovin.impl.InterfaceC4383g0
    /* JADX INFO: renamed from: a */
    public void mo48150a() {
        C4778o c4778o = this.f60025N;
        if (c4778o != null) {
            c4778o.m50335a();
        }
    }

    @Override // com.applovin.impl.InterfaceC4383g0
    /* JADX INFO: renamed from: a */
    public void mo48151a(double d3) {
        this.f60027P = d3;
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: a */
    public void mo50404a(long j3) {
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: a */
    public void mo50406a(ViewGroup viewGroup) {
        this.f60022K.m53768a(this.f60024M, this.f60023L, this.f57122k, this.f60025N, this.f57121j, this.f57120i, viewGroup);
        this.f57120i.getController().m45929a((InterfaceC4383g0) this);
        if (m50411a(false)) {
            return;
        }
        C4778o c4778o = this.f60025N;
        if (c4778o != null) {
            c4778o.m50335a();
        }
        C4157k c4157k = this.f57121j;
        if (c4157k != null) {
            c4157k.m46021b();
        }
        this.f57120i.renderAd(this.f57113a);
        if (this.f60023L != null) {
            this.f57114b.m52066i0().m52701a(new C4516jn(this.f57114b, "scheduleSkipButton", new Runnable() { // from class: com.applovin.impl.c80
                @Override // java.lang.Runnable
                public final void run() {
                    this.f53563b.m53394G();
                }
            }), C5137tm.b.TIMEOUT, this.f57113a.m51778n0(), true);
        }
        this.f57114b.m52066i0().m52700a(new C4516jn(this.f57114b, "updateMainViewOM", new Runnable() { // from class: com.applovin.impl.d80
            @Override // java.lang.Runnable
            public final void run() {
                this.f53917b.m53391D();
            }
        }), C5137tm.b.OTHER, 500L);
        super.m50416c(this.f60031T);
    }

    @Override // com.applovin.impl.C4504jb.a
    /* JADX INFO: renamed from: b */
    public void mo48982b() {
        if (C5030n.m52216a()) {
            this.f57115c.m52227a("AppLovinFullscreenActivity", "Skipping video from prompt");
        }
        m53386A();
    }

    @Override // com.applovin.impl.InterfaceC4383g0
    /* JADX INFO: renamed from: b */
    public void mo48152b(double d3) {
        m50415c("javascript:al_setVideoMuted(" + this.f60031T + ");");
        C4778o c4778o = this.f60025N;
        if (c4778o != null) {
            c4778o.m50336b();
        }
        if (this.f60023L != null) {
            m53394G();
        }
        this.f57120i.getController().m45918D();
        this.f60028Q = d3;
        m53401F();
        if (this.f57113a.m51760f1()) {
            this.f57107E.m48979b(this.f57113a, (Runnable) null);
        }
    }

    @Override // com.applovin.impl.C4504jb.a
    /* JADX INFO: renamed from: c */
    public void mo48983c() {
        if (C5030n.m52216a()) {
            this.f57115c.m52227a("AppLovinFullscreenActivity", "Continue video from prompt - will resume in onWindowFocusChanged(true) when alert dismisses");
        }
    }

    @Override // com.applovin.impl.InterfaceC4383g0
    /* JADX INFO: renamed from: d */
    public void mo48153d() {
        C4778o c4778o = this.f60025N;
        if (c4778o != null) {
            c4778o.m50336b();
        }
    }

    @Override // com.applovin.impl.InterfaceC4383g0
    /* JADX INFO: renamed from: e */
    public void mo48154e() {
        m53403J();
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: f */
    public void mo50417f() {
        mo50425o();
        super.mo50417f();
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: h */
    public void mo50419h() {
        super.mo50419h();
        m53395I();
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: i */
    public void mo50420i() {
        super.mo50420i();
        m53395I();
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: o */
    protected void mo50425o() {
        super.m50403a((int) this.f60027P, this.f60026O, m53400B(), this.f60032U);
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
