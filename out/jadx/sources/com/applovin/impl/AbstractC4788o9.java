package com.applovin.impl;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.adview.AbstractC4145e;
import com.applovin.impl.adview.C4133a;
import com.applovin.impl.adview.C4139b;
import com.applovin.impl.adview.C4149g;
import com.applovin.impl.adview.C4157k;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C5012h;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.applovin.impl.o9 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4788o9 implements C4504jb.a, AppLovinBroadcastManager.Receiver, C4133a.b {

    /* JADX INFO: renamed from: A */
    protected boolean f57103A;

    /* JADX INFO: renamed from: B */
    protected AppLovinAdClickListener f57104B;

    /* JADX INFO: renamed from: C */
    protected AppLovinAdDisplayListener f57105C;

    /* JADX INFO: renamed from: D */
    protected AppLovinAdVideoPlaybackListener f57106D;

    /* JADX INFO: renamed from: E */
    protected final C4504jb f57107E;

    /* JADX INFO: renamed from: F */
    protected C4407go f57108F;

    /* JADX INFO: renamed from: G */
    protected C4407go f57109G;

    /* JADX INFO: renamed from: H */
    protected boolean f57110H;

    /* JADX INFO: renamed from: I */
    private final C4495j2 f57111I;

    /* JADX INFO: renamed from: a */
    protected final AbstractC4963b f57113a;

    /* JADX INFO: renamed from: b */
    protected final C5018j f57114b;

    /* JADX INFO: renamed from: c */
    protected final C5030n f57115c;

    /* JADX INFO: renamed from: d */
    protected Activity f57116d;

    /* JADX INFO: renamed from: g */
    private final AbstractC4815p f57118g;

    /* JADX INFO: renamed from: h */
    private final C5012h.a f57119h;

    /* JADX INFO: renamed from: i */
    protected AppLovinAdView f57120i;

    /* JADX INFO: renamed from: j */
    protected C4157k f57121j;

    /* JADX INFO: renamed from: k */
    protected final C4149g f57122k;

    /* JADX INFO: renamed from: l */
    protected final C4149g f57123l;

    /* JADX INFO: renamed from: q */
    protected long f57128q;

    /* JADX INFO: renamed from: r */
    private boolean f57129r;

    /* JADX INFO: renamed from: s */
    protected boolean f57130s;

    /* JADX INFO: renamed from: t */
    protected int f57131t;

    /* JADX INFO: renamed from: u */
    protected boolean f57132u;

    /* JADX INFO: renamed from: f */
    private final Handler f57117f = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: m */
    protected final long f57124m = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: n */
    private final AtomicBoolean f57125n = new AtomicBoolean();

    /* JADX INFO: renamed from: o */
    private final AtomicBoolean f57126o = new AtomicBoolean();

    /* JADX INFO: renamed from: p */
    protected long f57127p = -1;

    /* JADX INFO: renamed from: v */
    private int f57133v = 0;

    /* JADX INFO: renamed from: w */
    private final ArrayList f57134w = new ArrayList();

    /* JADX INFO: renamed from: x */
    protected int f57135x = 0;

    /* JADX INFO: renamed from: y */
    protected int f57136y = 0;

    /* JADX INFO: renamed from: z */
    protected int f57137z = C5012h.f58269i;

    /* JADX INFO: renamed from: J */
    private boolean f57112J = false;

    /* JADX INFO: renamed from: com.applovin.impl.o9$a */
    /* JADX INFO: loaded from: classes11.dex */
    class a implements AppLovinAdDisplayListener {
        a() {
        }

        @Override // com.applovin.sdk.AppLovinAdDisplayListener
        public void adDisplayed(AppLovinAd appLovinAd) {
            C5030n c5030n = AbstractC4788o9.this.f57115c;
            if (C5030n.m52216a()) {
                AbstractC4788o9.this.f57115c.m52227a("AppLovinFullscreenActivity", "Web content rendered");
            }
        }

        @Override // com.applovin.sdk.AppLovinAdDisplayListener
        public void adHidden(AppLovinAd appLovinAd) {
            C5030n c5030n = AbstractC4788o9.this.f57115c;
            if (C5030n.m52216a()) {
                AbstractC4788o9.this.f57115c.m52227a("AppLovinFullscreenActivity", "Closing from WebView");
            }
            AbstractC4788o9.this.mo50417f();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.o9$b */
    class b implements C5012h.a {
        b() {
        }

        @Override // com.applovin.impl.sdk.C5012h.a
        /* JADX INFO: renamed from: a */
        public void mo50436a(int i3) {
            AbstractC4788o9 abstractC4788o9 = AbstractC4788o9.this;
            if (abstractC4788o9.f57137z != C5012h.f58269i) {
                abstractC4788o9.f57103A = true;
            }
            C4139b c4139bM45943g = abstractC4788o9.f57120i.getController().m45943g();
            if (c4139bM45943g == null) {
                C5030n c5030n = AbstractC4788o9.this.f57115c;
                if (C5030n.m52216a()) {
                    AbstractC4788o9.this.f57115c.m52234k("AppLovinFullscreenActivity", "Unable to handle ringer mode change: no valid web view.");
                }
            } else if (C5012h.m51908a(i3) && !C5012h.m51908a(AbstractC4788o9.this.f57137z)) {
                c4139bM45943g.m45978a("javascript:al_muteSwitchOn();");
            } else if (i3 == 2) {
                c4139bM45943g.m45978a("javascript:al_muteSwitchOff();");
            }
            AbstractC4788o9.this.f57137z = i3;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.o9$c */
    /* JADX INFO: loaded from: classes11.dex */
    class c extends AbstractC4815p {
        c() {
        }

        @Override // com.applovin.impl.AbstractC4815p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (!activity.getClass().getName().equals(AbstractC5325yp.m54287l(activity.getApplicationContext())) || AbstractC4788o9.this.f57126o.get()) {
                return;
            }
            C5030n.m52223h("AppLovinFullscreenActivity", "Dismissing on-screen ad due to app relaunched via launcher.");
            try {
                AbstractC4788o9.this.mo50417f();
            } catch (Throwable th) {
                C5030n.m52220c("AppLovinFullscreenActivity", "Failed to dismiss ad.", th);
                try {
                    AbstractC4788o9.this.m50424n();
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.o9$d */
    /* JADX INFO: loaded from: classes5.dex */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo45483a(AbstractC4788o9 abstractC4788o9);

        /* JADX INFO: renamed from: a */
        void mo45484a(String str, Throwable th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.applovin.impl.o9$e */
    /* JADX INFO: loaded from: classes.dex */
    class e implements AppLovinAdClickListener, View.OnClickListener {
        private e() {
        }

        /* synthetic */ e(AbstractC4788o9 abstractC4788o9, a aVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m50437a() {
            AbstractC4788o9.this.f57127p = SystemClock.elapsedRealtime();
        }

        @Override // com.applovin.sdk.AppLovinAdClickListener
        public void adClicked(AppLovinAd appLovinAd) {
            C5030n c5030n = AbstractC4788o9.this.f57115c;
            if (C5030n.m52216a()) {
                AbstractC4788o9.this.f57115c.m52227a("AppLovinFullscreenActivity", "Clicking through graphic");
            }
            AbstractC4358fc.m47856a(AbstractC4788o9.this.f57104B, appLovinAd);
            AbstractC4788o9.this.f57136y++;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractC4788o9 abstractC4788o9 = AbstractC4788o9.this;
            if (view != abstractC4788o9.f57122k || !((Boolean) abstractC4788o9.f57114b.m52027a(C5097sj.f58937e2)).booleanValue()) {
                C5030n c5030n = AbstractC4788o9.this.f57115c;
                if (C5030n.m52216a()) {
                    AbstractC4788o9.this.f57115c.m52230b("AppLovinFullscreenActivity", "Unhandled click on widget: " + view);
                    return;
                }
                return;
            }
            AbstractC4788o9.m50392c(AbstractC4788o9.this);
            if (AbstractC4788o9.this.f57113a.m51728W0()) {
                AbstractC4788o9.this.m50415c("javascript:al_onCloseButtonTapped(" + AbstractC4788o9.this.f57133v + StringUtils.COMMA + AbstractC4788o9.this.f57135x + StringUtils.COMMA + AbstractC4788o9.this.f57136y + ");");
            }
            List listM51707L = AbstractC4788o9.this.f57113a.m51707L();
            C5030n c5030n2 = AbstractC4788o9.this.f57115c;
            if (C5030n.m52216a()) {
                AbstractC4788o9.this.f57115c.m52227a("AppLovinFullscreenActivity", "Handling close button tap " + AbstractC4788o9.this.f57133v + " with multi close delay: " + listM51707L);
            }
            if (listM51707L == null || listM51707L.size() <= AbstractC4788o9.this.f57133v) {
                AbstractC4788o9.this.mo50417f();
                return;
            }
            AbstractC4788o9.this.f57134w.add(Long.valueOf(SystemClock.elapsedRealtime() - AbstractC4788o9.this.f57127p));
            List listM51706J = AbstractC4788o9.this.f57113a.m51706J();
            if (listM51706J != null && listM51706J.size() > AbstractC4788o9.this.f57133v) {
                AbstractC4788o9 abstractC4788o10 = AbstractC4788o9.this;
                abstractC4788o10.f57122k.m46016a((AbstractC4145e.a) listM51706J.get(abstractC4788o10.f57133v));
            }
            C5030n c5030n3 = AbstractC4788o9.this.f57115c;
            if (C5030n.m52216a()) {
                AbstractC4788o9.this.f57115c.m52227a("AppLovinFullscreenActivity", "Scheduling next close button with delay: " + listM51707L.get(AbstractC4788o9.this.f57133v));
            }
            AbstractC4788o9.this.f57122k.setVisibility(8);
            AbstractC4788o9 abstractC4788o11 = AbstractC4788o9.this;
            abstractC4788o11.m50407a(abstractC4788o11.f57122k, ((Integer) listM51707L.get(abstractC4788o11.f57133v)).intValue(), new Runnable() { // from class: com.applovin.impl.r00
                @Override // java.lang.Runnable
                public final void run() {
                    this.f57645b.m50437a();
                }
            });
        }
    }

    AbstractC4788o9(AbstractC4963b abstractC4963b, Activity activity, Map map, C5018j c5018j, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        this.f57113a = abstractC4963b;
        this.f57114b = c5018j;
        this.f57115c = c5018j.m52003I();
        this.f57116d = activity;
        this.f57104B = appLovinAdClickListener;
        this.f57105C = appLovinAdDisplayListener;
        this.f57106D = appLovinAdVideoPlaybackListener;
        C4504jb c4504jb = new C4504jb(activity, c5018j);
        this.f57107E = c4504jb;
        c4504jb.m48978a(this);
        this.f57111I = new C4495j2(c5018j);
        e eVar = new e(this, null);
        if (((Boolean) c5018j.m52027a(C5097sj.f58723A2)).booleanValue()) {
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.render_process_gone"));
        }
        if (((Boolean) c5018j.m52027a(C5097sj.f58768G2)).booleanValue()) {
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.al_onPoststitialShow_evaluation_error"));
        }
        C4613m9 c4613m9 = new C4613m9(c5018j.m52080q0(), AppLovinAdSize.INTERSTITIAL, activity);
        this.f57120i = c4613m9;
        c4613m9.setAdClickListener(eVar);
        this.f57120i.setAdDisplayListener(new a());
        abstractC4963b.m51755e().putString("ad_view_address", AbstractC5363zq.m54535a(this.f57120i));
        this.f57120i.getController().m45928a(this);
        C4282da c4282da = new C4282da(map, c5018j);
        if (c4282da.m47259c()) {
            this.f57121j = new C4157k(c4282da, activity);
        }
        c5018j.m52067j().trackImpression(abstractC4963b);
        List listM51707L = abstractC4963b.m51707L();
        if (abstractC4963b.m51781p() >= 0 || listM51707L != null) {
            C4149g c4149g = new C4149g(abstractC4963b.m51777n(), activity);
            this.f57122k = c4149g;
            c4149g.setVisibility(8);
            c4149g.setOnClickListener(eVar);
        } else {
            this.f57122k = null;
        }
        C4149g c4149g2 = new C4149g(AbstractC4145e.a.WHITE_ON_TRANSPARENT, activity);
        this.f57123l = c4149g2;
        c4149g2.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.n00
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f56836b.m50389b(view);
            }
        });
        if (abstractC4963b.m51732Y0()) {
            this.f57119h = new b();
        } else {
            this.f57119h = null;
        }
        this.f57118g = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m50383a(View view) {
        C4149g c4149g;
        if (AbstractC5325yp.m54235a(C5097sj.f58829P0, this.f57114b)) {
            this.f57114b.m51994A().m52190c(this.f57113a, C5018j.m51984m());
        }
        this.f57114b.m51997D().m49512a(C4540ka.f55748P, C4577la.m49484a(this.f57113a, true, this.f57114b));
        if (((Boolean) this.f57114b.m52027a(C5097sj.f58890X5)).booleanValue()) {
            mo50417f();
            return;
        }
        this.f57112J = ((Boolean) this.f57114b.m52027a(C5097sj.f58897Y5)).booleanValue();
        if (!((Boolean) this.f57114b.m52027a(C5097sj.f58904Z5)).booleanValue() || (c4149g = this.f57122k) == null) {
            return;
        }
        c4149g.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m50384a(C4149g c4149g, Runnable runnable) {
        c4149g.bringToFront();
        runnable.run();
    }

    /* JADX INFO: renamed from: a */
    public static void m50386a(AbstractC4963b abstractC4963b, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, Map map, C5018j c5018j, Activity activity, d dVar) {
        AbstractC4788o9 c4825p9;
        boolean zM51769i1 = abstractC4963b.m51769i1();
        if (abstractC4963b instanceof C4186aq) {
            if (zM51769i1) {
                try {
                    c4825p9 = new C4905r9(abstractC4963b, activity, map, c5018j, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
                } catch (Throwable th) {
                    c5018j.m52003I();
                    if (C5030n.m52216a()) {
                        c5018j.m52003I().m52232d("AppLovinFullscreenActivity", "Failed to create ExoPlayer presenter to show the ad. Falling back to using native media player presenter.", th);
                    }
                    c5018j.m51997D().m49518a("AppLovinFullscreenActivity", "createVastVideoAdExoPlayerPresenter", th, C4577la.m49483a(abstractC4963b));
                    try {
                        c4825p9 = new C4942s9(abstractC4963b, activity, map, c5018j, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
                    } catch (Throwable th2) {
                        dVar.mo45484a("Failed to create FullscreenVastVideoAdPresenter with sdk: " + c5018j + " and throwable: " + th2.getMessage(), th2);
                        return;
                    }
                }
            } else {
                try {
                    c4825p9 = new C4942s9(abstractC4963b, activity, map, c5018j, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
                } catch (Throwable th3) {
                    dVar.mo45484a("Failed to create FullscreenVastVideoAdPresenter with sdk: " + c5018j + " and throwable: " + th3.getMessage(), th3);
                    return;
                }
            }
        } else if (!abstractC4963b.hasVideoUrl()) {
            try {
                c4825p9 = new C4825p9(abstractC4963b, activity, map, c5018j, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
            } catch (Throwable th4) {
                dVar.mo45484a("Failed to create FullscreenGraphicAdPresenter with sdk: " + c5018j + " and throwable: " + th4.getMessage(), th4);
                return;
            }
        } else if (abstractC4963b.m51710M0()) {
            try {
                c4825p9 = new C5235w9(abstractC4963b, activity, map, c5018j, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
            } catch (Throwable th5) {
                dVar.mo45484a("Failed to create FullscreenWebVideoAdPresenter with sdk: " + c5018j + " and throwable: " + th5.getMessage(), th5);
                return;
            }
        } else if (zM51769i1) {
            try {
                c4825p9 = new C5124t9(abstractC4963b, activity, map, c5018j, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
            } catch (Throwable th6) {
                c5018j.m52003I();
                if (C5030n.m52216a()) {
                    c5018j.m52003I().m52232d("AppLovinFullscreenActivity", "Failed to create ExoPlayer presenter to show the ad. Falling back to using native media player presenter.", th6);
                }
                c5018j.m51997D().m49518a("AppLovinFullscreenActivity", "createVideoAdExoPlayerPresenter", th6, C4577la.m49483a(abstractC4963b));
                try {
                    c4825p9 = new C5161u9(abstractC4963b, activity, map, c5018j, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
                } catch (Throwable th7) {
                    dVar.mo45484a("Failed to create FullscreenVideoAdExoPlayerPresenter with sdk: " + c5018j + " and throwable: " + th7.getMessage(), th7);
                    return;
                }
            }
        } else {
            try {
                c4825p9 = new C5161u9(abstractC4963b, activity, map, c5018j, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
            } catch (Throwable th8) {
                dVar.mo45484a("Failed to create FullscreenVideoAdPresenter with sdk: " + c5018j + " and throwable: " + th8.getMessage(), th8);
                return;
            }
        }
        c4825p9.m50401z();
        dVar.mo45483a(c4825p9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m50387a(String str) {
        C4139b c4139bM45943g;
        AppLovinAdView appLovinAdView = this.f57120i;
        if (appLovinAdView == null || (c4139bM45943g = appLovinAdView.getController().m45943g()) == null) {
            return;
        }
        c4139bM45943g.m45978a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m50389b(View view) {
        mo50417f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m50390b(final C4149g c4149g, final Runnable runnable) {
        AbstractC5363zq.m54537a(c4149g, 400L, new Runnable() { // from class: com.applovin.impl.l00
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4788o9.m50384a(c4149g, runnable);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    static /* synthetic */ int m50392c(AbstractC4788o9 abstractC4788o9) {
        int i3 = abstractC4788o9.f57133v;
        abstractC4788o9.f57133v = i3 + 1;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m50393c(final C4149g c4149g, final Runnable runnable) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.q00
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4788o9.m50390b(c4149g, runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public /* synthetic */ void m50400m() {
        if (this.f57113a.m51703H0().getAndSet(true)) {
            return;
        }
        this.f57114b.m52066i0().m52699a((AbstractRunnableC5321yl) new C4332en(this.f57113a, this.f57114b), C5137tm.b.OTHER);
    }

    /* JADX INFO: renamed from: z */
    private void m50401z() {
        if (this.f57119h != null) {
            this.f57114b.m52075o().m51914a(this.f57119h);
        }
        if (this.f57118g != null) {
            this.f57114b.m52054e().m50753a(this.f57118g);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m50402a(int i3, KeyEvent keyEvent) {
        if (this.f57115c == null || !C5030n.m52216a()) {
            return;
        }
        this.f57115c.m52231d("AppLovinFullscreenActivity", "onKeyDown(int, KeyEvent) -  " + i3 + ", " + keyEvent);
    }

    /* JADX INFO: renamed from: a */
    protected void m50403a(int i3, boolean z2, boolean z3, long j3) {
        if (this.f57125n.compareAndSet(false, true)) {
            if (this.f57113a.hasVideoUrl() || m50422k()) {
                AbstractC4358fc.m47862a(this.f57106D, this.f57113a, i3, z3);
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f57124m;
            this.f57114b.m52067j().trackVideoEnd(this.f57113a, TimeUnit.MILLISECONDS.toSeconds(jElapsedRealtime), i3, z2);
            long jElapsedRealtime2 = this.f57127p != -1 ? SystemClock.elapsedRealtime() - this.f57127p : -1L;
            this.f57114b.m52067j().trackFullScreenAdClosed(this.f57113a, jElapsedRealtime2, this.f57134w, j3, this.f57103A, this.f57137z);
            if (C5030n.m52216a()) {
                this.f57115c.m52227a("AppLovinFullscreenActivity", "Video ad ended at percent: " + i3 + "%, elapsedTime: " + jElapsedRealtime + "ms, skipTimeMillis: " + j3 + "ms, closeTimeMillis: " + jElapsedRealtime2 + "ms");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo50404a(long j3);

    /* JADX INFO: renamed from: a */
    public void m50405a(Configuration configuration) {
        if (C5030n.m52216a()) {
            this.f57115c.m52231d("AppLovinFullscreenActivity", "onConfigurationChanged(Configuration) -  " + configuration);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo50406a(ViewGroup viewGroup);

    @Override // com.applovin.impl.adview.C4133a.b
    /* JADX INFO: renamed from: a */
    public void mo45954a(C4133a c4133a) {
        if (C5030n.m52216a()) {
            this.f57115c.m52227a("AppLovinFullscreenActivity", "Fully watched from ad web view...");
        }
        this.f57110H = true;
    }

    /* JADX INFO: renamed from: a */
    protected void m50407a(final C4149g c4149g, long j3, final Runnable runnable) {
        if (j3 >= ((Long) this.f57114b.m52027a(C5097sj.f58930d2)).longValue()) {
            return;
        }
        this.f57109G = C4407go.m48314a(TimeUnit.SECONDS.toMillis(j3), this.f57114b, new Runnable() { // from class: com.applovin.impl.k00
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4788o9.m50393c(c4149g, runnable);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    protected void m50408a(Runnable runnable, long j3) {
        AppLovinSdkUtils.runOnUiThreadDelayed(runnable, j3, this.f57117f);
    }

    /* JADX INFO: renamed from: a */
    protected void mo50409a(final String str, long j3) {
        if (j3 < 0 || !com.applovin.impl.sdk.utils.StringUtils.isValidString(str)) {
            return;
        }
        m50408a(new Runnable() { // from class: com.applovin.impl.p00
            @Override // java.lang.Runnable
            public final void run() {
                this.f57328b.m50387a(str);
            }
        }, j3);
    }

    /* JADX INFO: renamed from: a */
    protected void m50410a(boolean z2, long j3) {
        if (this.f57113a.m51713O0()) {
            mo50409a(z2 ? "javascript:al_mute();" : "javascript:al_unmute();", j3);
        }
    }

    /* JADX INFO: renamed from: a */
    protected boolean m50411a(boolean z2) {
        List listM54215a = AbstractC5325yp.m54215a(z2, this.f57113a, this.f57114b, this.f57116d);
        if (listM54215a.isEmpty()) {
            return false;
        }
        if (!((Boolean) this.f57114b.m52027a(C5097sj.f58771G5)).booleanValue()) {
            if (C5030n.m52216a()) {
                this.f57115c.m52230b("AppLovinFullscreenActivity", "Streaming ad due to missing ad resources: " + listM54215a);
            }
            this.f57113a.mo46255N0();
            HashMap map = new HashMap();
            CollectionUtils.putStringIfValid("error_message", "Missing ad resources: " + listM54215a, map);
            CollectionUtils.putStringIfValid("details", "Streaming ad", map);
            this.f57114b.m51997D().m49510a(C4540ka.f55749Q, "missingCachedAdResources", (Map) map);
            return false;
        }
        if (C5030n.m52216a()) {
            this.f57115c.m52230b("AppLovinFullscreenActivity", "Dismissing ad due to missing resources: " + listM54215a);
        }
        C4944sb.m51468a(this.f57113a, this.f57105C, "Missing ad resources", null, null);
        mo50417f();
        HashMap map2 = new HashMap();
        CollectionUtils.putStringIfValid("error_message", "Missing ad resources: " + listM54215a, map2);
        CollectionUtils.putStringIfValid("details", "Failing ad display", map2);
        this.f57114b.m51997D().m49510a(C4540ka.f55749Q, "missingCachedAdResources", (Map) map2);
        return ((Boolean) this.f57114b.m52027a(C5097sj.f58785I5)).booleanValue();
    }

    /* JADX INFO: renamed from: b */
    protected void m50412b(long j3) {
        if (C5030n.m52216a()) {
            this.f57115c.m52227a("AppLovinFullscreenActivity", "Scheduling report reward in " + TimeUnit.MILLISECONDS.toSeconds(j3) + " seconds...");
        }
        this.f57108F = C4407go.m48314a(j3, this.f57114b, new Runnable() { // from class: com.applovin.impl.m00
            @Override // java.lang.Runnable
            public final void run() {
                this.f56203b.m50400m();
            }
        });
    }

    /* JADX INFO: renamed from: b */
    protected void m50413b(String str) {
        if (this.f57113a.m51697D0()) {
            mo50409a(str, 0L);
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo50414b(boolean z2) {
        if (C5030n.m52216a()) {
            this.f57115c.m52231d("AppLovinFullscreenActivity", "onWindowFocusChanged(boolean) - " + z2);
        }
        m50413b("javascript:al_onWindowFocusChanged( " + z2 + " );");
        C4407go c4407go = this.f57109G;
        if (c4407go != null) {
            if (z2) {
                c4407go.m48328e();
            } else {
                c4407go.m48327d();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    protected void m50415c(String str) {
        mo50409a(str, 0L);
    }

    /* JADX INFO: renamed from: c */
    protected void m50416c(boolean z2) {
        m50410a(z2, ((Long) this.f57114b.m52027a(C5097sj.f59097y2)).longValue());
        AbstractC4358fc.m47857a(this.f57105C, this.f57113a);
        this.f57114b.m51995B().m52200a(this.f57113a);
        if (this.f57113a.hasVideoUrl() || m50422k()) {
            AbstractC4358fc.m47861a(this.f57106D, this.f57113a);
        }
        new C5279xg(this.f57116d).m53852a(this.f57113a);
        this.f57113a.setHasShown(true);
    }

    /* JADX INFO: renamed from: f */
    public void mo50417f() {
        this.f57129r = true;
        if (C5030n.m52216a()) {
            this.f57115c.m52231d("AppLovinFullscreenActivity", "dismiss()");
        }
        AbstractC4963b abstractC4963b = this.f57113a;
        if (abstractC4963b != null) {
            abstractC4963b.getAdEventTracker().m49566f();
        }
        this.f57117f.removeCallbacksAndMessages(null);
        AbstractC4963b abstractC4963b2 = this.f57113a;
        mo50409a("javascript:al_onPoststitialDismiss();", abstractC4963b2 != null ? abstractC4963b2.m51694C() : 0L);
        m50424n();
        this.f57111I.m48920b();
        if (this.f57119h != null) {
            this.f57114b.m52075o().m51915b(this.f57119h);
        }
        if (this.f57118g != null) {
            this.f57114b.m52054e().m50755b(this.f57118g);
        }
        if (m50423l()) {
            this.f57116d.finish();
            return;
        }
        this.f57114b.m52003I();
        if (C5030n.m52216a()) {
            this.f57114b.m52003I().m52227a("AppLovinFullscreenActivity", "Fullscreen ad shown in container view dismissed, destroying the presenter.");
        }
        mo50430t();
    }

    /* JADX INFO: renamed from: g */
    protected int m50418g() {
        int iM51784r = this.f57113a.m51784r();
        return (iM51784r <= 0 && ((Boolean) this.f57114b.m52027a(C5097sj.f59089x2)).booleanValue()) ? this.f57131t + 1 : iM51784r;
    }

    /* JADX INFO: renamed from: h */
    public void mo50419h() {
        if (C5030n.m52216a()) {
            this.f57115c.m52231d("AppLovinFullscreenActivity", "Handling al_onPoststitialShow evaluation error");
        }
    }

    /* JADX INFO: renamed from: i */
    public void mo50420i() {
        if (C5030n.m52216a()) {
            this.f57115c.m52231d("AppLovinFullscreenActivity", "Handling render process crash");
        }
        this.f57130s = true;
    }

    /* JADX INFO: renamed from: j */
    public boolean m50421j() {
        return this.f57129r;
    }

    /* JADX INFO: renamed from: k */
    protected boolean m50422k() {
        return AppLovinAdType.INCENTIVIZED == this.f57113a.getType() || AppLovinAdType.AUTO_INCENTIVIZED == this.f57113a.getType();
    }

    /* JADX INFO: renamed from: l */
    protected boolean m50423l() {
        return this.f57116d instanceof AppLovinFullscreenActivity;
    }

    /* JADX INFO: renamed from: n */
    protected void m50424n() {
        if (this.f57126o.compareAndSet(false, true)) {
            AbstractC4358fc.m47888b(this.f57105C, this.f57113a);
            this.f57114b.m51995B().m52205b(this.f57113a);
            this.f57114b.m51997D().m49505a(C4540ka.f55772l, this.f57113a);
        }
    }

    /* JADX INFO: renamed from: o */
    protected abstract void mo50425o();

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        if ("com.applovin.render_process_gone".equals(intent.getAction()) && !this.f57130s) {
            mo50420i();
        } else if ("com.applovin.al_onPoststitialShow_evaluation_error".equals(intent.getAction())) {
            mo50419h();
        }
    }

    /* JADX INFO: renamed from: p */
    protected void m50426p() {
        C4407go c4407go = this.f57108F;
        if (c4407go != null) {
            c4407go.m48327d();
        }
    }

    /* JADX INFO: renamed from: q */
    protected void m50427q() {
        C4407go c4407go = this.f57108F;
        if (c4407go != null) {
            c4407go.m48328e();
        }
    }

    /* JADX INFO: renamed from: r */
    protected void m50428r() {
        C4139b c4139bM45943g;
        if (this.f57120i == null || !this.f57113a.m51800z0() || (c4139bM45943g = this.f57120i.getController().m45943g()) == null) {
            return;
        }
        this.f57111I.m48919a(c4139bM45943g, new C4495j2.c() { // from class: com.applovin.impl.o00
            @Override // com.applovin.impl.C4495j2.c
            /* JADX INFO: renamed from: a */
            public final void mo48923a(View view) {
                this.f57048a.m50383a(view);
            }
        });
    }

    /* JADX INFO: renamed from: s */
    public void m50429s() {
        if (C5030n.m52216a()) {
            this.f57115c.m52231d("AppLovinFullscreenActivity", "onBackPressed()");
        }
        if (this.f57112J) {
            mo50417f();
        }
        if (this.f57113a.m51728W0()) {
            m50415c("javascript:onBackPressed();");
        }
    }

    /* JADX INFO: renamed from: t */
    public void mo50430t() {
        AppLovinAdView appLovinAdView = this.f57120i;
        if (appLovinAdView != null) {
            ViewParent parent = appLovinAdView.getParent();
            this.f57120i.destroy();
            this.f57120i = null;
            if ((parent instanceof ViewGroup) && m50423l()) {
                ((ViewGroup) parent).removeAllViews();
            }
        }
        mo50425o();
        m50424n();
        this.f57104B = null;
        this.f57105C = null;
        this.f57106D = null;
        this.f57116d = null;
        AppLovinBroadcastManager.unregisterReceiver(this);
    }

    /* JADX INFO: renamed from: u */
    public void mo50431u() {
        if (C5030n.m52216a()) {
            this.f57115c.m52231d("AppLovinFullscreenActivity", "onPause()");
        }
        m50413b("javascript:al_onAppPaused();");
        if (this.f57107E.m48980b()) {
            this.f57107E.m48977a();
        }
        m50426p();
    }

    /* JADX INFO: renamed from: v */
    public void mo50432v() {
        if (C5030n.m52216a()) {
            this.f57115c.m52231d("AppLovinFullscreenActivity", "onResume()");
        }
        m50413b("javascript:al_onAppResumed();");
        m50427q();
        if (this.f57107E.m48980b()) {
            this.f57107E.m48977a();
        }
    }

    /* JADX INFO: renamed from: w */
    public void m50433w() {
        if (C5030n.m52216a()) {
            this.f57115c.m52231d("AppLovinFullscreenActivity", "onStop()");
        }
    }

    /* JADX INFO: renamed from: x */
    public abstract void mo50434x();

    /* JADX INFO: renamed from: y */
    public abstract void mo50435y();
}
