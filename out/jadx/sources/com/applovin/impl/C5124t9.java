package com.applovin.impl;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.applovin.adview.AppLovinAdView;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.exoplayer2.p036ui.C4102d;
import com.applovin.exoplayer2.p036ui.C4103e;
import com.applovin.impl.adview.AppLovinTouchToClickListener;
import com.applovin.impl.adview.C4149g;
import com.applovin.impl.adview.C4157k;
import com.applovin.impl.adview.C4159l;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.impl.sdk.p038ad.C4961a;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.C5388R;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.applovin.impl.t9 */
/* JADX INFO: loaded from: classes2.dex */
public class C5124t9 extends AbstractC4788o9 implements AppLovinCommunicatorSubscriber {

    /* JADX INFO: renamed from: K */
    private final C5198v9 f59190K;

    /* JADX INFO: renamed from: L */
    protected final C4103e f59191L;

    /* JADX INFO: renamed from: M */
    protected final C4253ck f59192M;

    /* JADX INFO: renamed from: N */
    protected final C4778o f59193N;

    /* JADX INFO: renamed from: O */
    protected final C4149g f59194O;

    /* JADX INFO: renamed from: P */
    protected C4423h3 f59195P;

    /* JADX INFO: renamed from: Q */
    protected final ImageView f59196Q;

    /* JADX INFO: renamed from: R */
    protected C4159l f59197R;

    /* JADX INFO: renamed from: S */
    protected final ProgressBar f59198S;

    /* JADX INFO: renamed from: T */
    protected ProgressBar f59199T;

    /* JADX INFO: renamed from: U */
    private final d f59200U;

    /* JADX INFO: renamed from: V */
    private final Handler f59201V;

    /* JADX INFO: renamed from: W */
    private final Handler f59202W;

    /* JADX INFO: renamed from: X */
    protected final C5156u4 f59203X;

    /* JADX INFO: renamed from: Y */
    protected final C5156u4 f59204Y;

    /* JADX INFO: renamed from: Z */
    private final boolean f59205Z;

    /* JADX INFO: renamed from: a0 */
    protected boolean f59206a0;

    /* JADX INFO: renamed from: b0 */
    protected long f59207b0;

    /* JADX INFO: renamed from: c0 */
    protected int f59208c0;

    /* JADX INFO: renamed from: d0 */
    protected boolean f59209d0;

    /* JADX INFO: renamed from: e0 */
    protected boolean f59210e0;

    /* JADX INFO: renamed from: f0 */
    private long f59211f0;

    /* JADX INFO: renamed from: g0 */
    private final AtomicBoolean f59212g0;

    /* JADX INFO: renamed from: h0 */
    private final AtomicBoolean f59213h0;

    /* JADX INFO: renamed from: i0 */
    private long f59214i0;

    /* JADX INFO: renamed from: j0 */
    private long f59215j0;

    /* JADX INFO: renamed from: com.applovin.impl.t9$a */
    class a implements C5156u4.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f59216a;

        a(int i3) {
            this.f59216a = i3;
        }

        @Override // com.applovin.impl.C5156u4.b
        /* JADX INFO: renamed from: a */
        public void mo51207a() {
            C5124t9 c5124t9 = C5124t9.this;
            if (c5124t9.f59195P != null) {
                long seconds = ((long) this.f59216a) - TimeUnit.MILLISECONDS.toSeconds(c5124t9.f59191L.getPlayer().getCurrentPosition());
                if (seconds <= 0) {
                    C5124t9.this.f57132u = true;
                } else if (C5124t9.this.m52607P()) {
                    C5124t9.this.f59195P.setProgress((int) seconds);
                }
            }
        }

        @Override // com.applovin.impl.C5156u4.b
        /* JADX INFO: renamed from: b */
        public boolean mo51208b() {
            return C5124t9.this.m52607P();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.t9$b */
    /* JADX INFO: loaded from: classes12.dex */
    class b implements C5156u4.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Integer f59218a;

        b(Integer num) {
            this.f59218a = num;
        }

        @Override // com.applovin.impl.C5156u4.b
        /* JADX INFO: renamed from: a */
        public void mo51207a() {
            C5124t9 c5124t9 = C5124t9.this;
            if (c5124t9.f59209d0) {
                c5124t9.f59198S.setVisibility(8);
            } else {
                C5124t9.this.f59198S.setProgress((int) ((c5124t9.f59192M.getCurrentPosition() / C5124t9.this.f59207b0) * this.f59218a.intValue()));
            }
        }

        @Override // com.applovin.impl.C5156u4.b
        /* JADX INFO: renamed from: b */
        public boolean mo51208b() {
            return !C5124t9.this.f59209d0;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.t9$c */
    /* JADX INFO: loaded from: classes13.dex */
    class c implements C5156u4.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ long f59220a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Integer f59221b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Long f59222c;

        c(long j3, Integer num, Long l2) {
            this.f59220a = j3;
            this.f59221b = num;
            this.f59222c = l2;
        }

        @Override // com.applovin.impl.C5156u4.b
        /* JADX INFO: renamed from: a */
        public void mo51207a() {
            C5124t9.this.f59199T.setProgress((int) ((C5124t9.this.f57128q / this.f59220a) * this.f59221b.intValue()));
            C5124t9.this.f57128q += this.f59222c.longValue();
        }

        @Override // com.applovin.impl.C5156u4.b
        /* JADX INFO: renamed from: b */
        public boolean mo51208b() {
            return C5124t9.this.f57128q < this.f59220a;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.t9$d */
    private class d implements C4923rr.a {
        private d() {
        }

        /* synthetic */ d(C5124t9 c5124t9, a aVar) {
            this();
        }

        @Override // com.applovin.impl.C4923rr.a
        /* JADX INFO: renamed from: a */
        public void mo51318a(Uri uri, C4159l c4159l) {
            C5030n c5030n = C5124t9.this.f57115c;
            if (C5030n.m52216a()) {
                C5124t9.this.f57115c.m52227a("AppLovinFullscreenActivity", "Attempting to load a url from video button...");
            }
            AbstractC5140tp.m52720a(uri, C5124t9.this.f57120i.getController(), C5124t9.this.f57114b);
        }

        @Override // com.applovin.impl.C4923rr.a
        /* JADX INFO: renamed from: a */
        public void mo51319a(C4159l c4159l) {
            C5030n c5030n = C5124t9.this.f57115c;
            if (C5030n.m52216a()) {
                C5124t9.this.f57115c.m52227a("AppLovinFullscreenActivity", "Closing ad from video button...");
            }
            C5124t9.this.mo50417f();
        }

        @Override // com.applovin.impl.C4923rr.a
        /* JADX INFO: renamed from: a */
        public void mo51320a(C4159l c4159l, Bundle bundle) {
            C5030n c5030n = C5124t9.this.f57115c;
            if (C5030n.m52216a()) {
                C5124t9.this.f57115c.m52227a("AppLovinFullscreenActivity", "Attempting to launch Direct Download from video button...");
            }
            C5124t9.this.mo51204a(c4159l.getAndClearLastClickEvent(), bundle);
        }

        @Override // com.applovin.impl.C4923rr.a
        /* JADX INFO: renamed from: b */
        public void mo51321b(Uri uri, C4159l c4159l) {
            C5030n c5030n = C5124t9.this.f57115c;
            if (C5030n.m52216a()) {
                C5124t9.this.f57115c.m52227a("AppLovinFullscreenActivity", "Attempting to report a template error from video button...");
            }
            AbstractC5140tp.m52724b(uri, C5124t9.this.f57120i.getController().m45945i(), C5124t9.this.f57114b);
        }

        @Override // com.applovin.impl.C4923rr.a
        /* JADX INFO: renamed from: b */
        public void mo51322b(C4159l c4159l) {
            C5030n c5030n = C5124t9.this.f57115c;
            if (C5030n.m52216a()) {
                C5124t9.this.f57115c.m52227a("AppLovinFullscreenActivity", "Clicking through from video button...");
            }
            C5124t9.this.mo51204a(c4159l.getAndClearLastClickEvent(), (Bundle) null);
        }

        @Override // com.applovin.impl.C4923rr.a
        /* JADX INFO: renamed from: c */
        public void mo51323c(C4159l c4159l) {
            C5030n c5030n = C5124t9.this.f57115c;
            if (C5030n.m52216a()) {
                C5124t9.this.f57115c.m52227a("AppLovinFullscreenActivity", "Fully Watched from video button...");
            }
            C5124t9.this.f57110H = true;
        }

        @Override // com.applovin.impl.C4923rr.a
        /* JADX INFO: renamed from: d */
        public void mo51324d(C4159l c4159l) {
            C5030n c5030n = C5124t9.this.f57115c;
            if (C5030n.m52216a()) {
                C5124t9.this.f57115c.m52227a("AppLovinFullscreenActivity", "Skipping video from video button...");
            }
            C5124t9.this.m52609U();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.t9$e */
    /* JADX INFO: loaded from: classes5.dex */
    private class e implements InterfaceC4876qh.c, C4102d.e, AppLovinTouchToClickListener.OnClickListener {
        private e() {
        }

        /* synthetic */ e(C5124t9 c5124t9, a aVar) {
            this();
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45524a(int i3) {
            u10.m52792a(this, i3);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45527a(AbstractC4370fo abstractC4370fo, int i3) {
            u10.m52793b(this, abstractC4370fo, i3);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public void mo45528a(C4759nh c4759nh) {
            C5124t9.this.mo51206d("Video view error (" + AbstractC5325yp.m54207a(c4759nh) + ")");
            C5124t9.this.mo50417f();
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45529a(C4833ph c4833ph) {
            u10.m52795d(this, c4833ph);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45530a(C4840po c4840po, C5139to c5139to) {
            u10.m52796e(this, c4840po, c5139to);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45532a(InterfaceC4876qh.b bVar) {
            u10.m52797f(this, bVar);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45533a(InterfaceC4876qh.f fVar, InterfaceC4876qh.f fVar2, int i3) {
            u10.m52798g(this, fVar, fVar2, i3);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45534a(InterfaceC4876qh interfaceC4876qh, InterfaceC4876qh.d dVar) {
            u10.m52799h(this, interfaceC4876qh, dVar);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45535a(C4946sd c4946sd, int i3) {
            u10.m52800i(this, c4946sd, i3);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45536a(C5165ud c5165ud) {
            u10.m52801j(this, c5165ud);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45540a(boolean z2, int i3) {
            u10.m52802k(this, z2, i3);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo45541b() {
            u10.m52803l(this);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: b */
        public void mo45542b(int i3) {
            C5030n c5030n = C5124t9.this.f57115c;
            if (C5030n.m52216a()) {
                C5124t9.this.f57115c.m52227a("AppLovinFullscreenActivity", "Player state changed to state " + i3 + " and will play when ready: " + C5124t9.this.f59192M.mo46504l());
            }
            if (i3 == 2) {
                C5124t9.this.mo51201S();
                return;
            }
            if (i3 != 3) {
                if (i3 == 4) {
                    C5030n c5030n2 = C5124t9.this.f57115c;
                    if (C5030n.m52216a()) {
                        C5124t9.this.f57115c.m52227a("AppLovinFullscreenActivity", "Video completed");
                    }
                    C5124t9 c5124t9 = C5124t9.this;
                    c5124t9.f59210e0 = true;
                    if (!c5124t9.f57130s) {
                        c5124t9.mo51202T();
                        return;
                    } else {
                        if (c5124t9.m50422k()) {
                            C5124t9.this.m52595R();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            C5124t9 c5124t10 = C5124t9.this;
            c5124t10.f59192M.m46900a(!c5124t10.f59206a0 ? 1 : 0);
            C5124t9 c5124t11 = C5124t9.this;
            c5124t11.f57131t = (int) TimeUnit.MILLISECONDS.toSeconds(c5124t11.f59192M.getDuration());
            C5124t9 c5124t12 = C5124t9.this;
            c5124t12.mo51205c(c5124t12.f59192M.getDuration());
            C5124t9.this.mo51200M();
            C5030n c5030n3 = C5124t9.this.f57115c;
            if (C5030n.m52216a()) {
                C5124t9.this.f57115c.m52227a("AppLovinFullscreenActivity", "MediaPlayer prepared: " + C5124t9.this.f59192M);
            }
            C5124t9.this.f59203X.m52826b();
            C5124t9 c5124t13 = C5124t9.this;
            if (c5124t13.f59194O != null) {
                c5124t13.m52605N();
            }
            C5124t9.this.mo51199C();
            if (C5124t9.this.f57107E.m48980b()) {
                C5124t9.this.mo50434x();
            }
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo45544b(C4759nh c4759nh) {
            u10.m52804m(this, c4759nh);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo45545b(boolean z2) {
            u10.m52805n(this, z2);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo45546b(boolean z2, int i3) {
            u10.m52806o(this, z2, i3);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void mo45548c(int i3) {
            u10.m52807p(this, i3);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void mo45549c(boolean z2) {
            u10.m52808q(this, z2);
        }

        @Override // com.applovin.exoplayer2.p036ui.C4102d.e
        /* JADX INFO: renamed from: d */
        public void mo45635d(int i3) {
            if (i3 == 0) {
                C5124t9.this.f59191L.m45674c();
            }
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: d */
        public /* synthetic */ void mo45551d(boolean z2) {
            u10.m52809r(this, z2);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void mo45552e(int i3) {
            u10.m52810s(this, i3);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void mo45553e(boolean z2) {
            u10.m52811t(this, z2);
        }

        @Override // com.applovin.impl.adview.AppLovinTouchToClickListener.OnClickListener
        public void onClick(View view, MotionEvent motionEvent) {
            C5124t9.this.mo51204a(motionEvent, (Bundle) null);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.t9$f */
    /* JADX INFO: loaded from: classes.dex */
    private class f implements View.OnClickListener {
        private f() {
        }

        /* synthetic */ f(C5124t9 c5124t9, a aVar) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5124t9 c5124t9 = C5124t9.this;
            if (view == c5124t9.f59194O) {
                c5124t9.m52609U();
                return;
            }
            if (view == c5124t9.f59196Q) {
                c5124t9.mo51203W();
                return;
            }
            if (C5030n.m52216a()) {
                C5124t9.this.f57115c.m52230b("AppLovinFullscreenActivity", "Unhandled click on widget: " + view);
            }
        }
    }

    public C5124t9(AbstractC4963b abstractC4963b, Activity activity, Map map, C5018j c5018j, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(abstractC4963b, activity, map, c5018j, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        this.f59190K = new C5198v9(this.f57113a, this.f57116d, this.f57114b);
        a aVar = null;
        d dVar = new d(this, aVar);
        this.f59200U = dVar;
        Handler handler = new Handler(Looper.getMainLooper());
        this.f59201V = handler;
        Handler handler2 = new Handler(Looper.getMainLooper());
        this.f59202W = handler2;
        C5156u4 c5156u4 = new C5156u4(handler, this.f57114b);
        this.f59203X = c5156u4;
        this.f59204Y = new C5156u4(handler2, this.f57114b);
        boolean zMo46254K0 = this.f57113a.mo46254K0();
        this.f59205Z = zMo46254K0;
        this.f59206a0 = AbstractC5325yp.m54273e(this.f57114b);
        this.f59211f0 = -1L;
        this.f59212g0 = new AtomicBoolean();
        this.f59213h0 = new AtomicBoolean();
        this.f59214i0 = -2L;
        this.f59215j0 = 0L;
        if (!abstractC4963b.hasVideoUrl()) {
            throw new IllegalStateException("Attempting to use fullscreen video ad presenter for non-video ad");
        }
        f fVar = new f(this, aVar);
        if (abstractC4963b.m51776m0() >= 0) {
            C4149g c4149g = new C4149g(abstractC4963b.m51753d0(), activity);
            this.f59194O = c4149g;
            c4149g.setVisibility(8);
            c4149g.setOnClickListener(fVar);
        } else {
            this.f59194O = null;
        }
        if (m52599a(this.f59206a0, c5018j)) {
            ImageView imageView = new ImageView(activity);
            this.f59196Q = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setClickable(true);
            imageView.setOnClickListener(fVar);
            m52611d(this.f59206a0);
        } else {
            this.f59196Q = null;
        }
        String strM51768i0 = abstractC4963b.m51768i0();
        if (StringUtils.isValidString(strM51768i0)) {
            C4923rr c4923rr = new C4923rr(c5018j);
            c4923rr.m51317a(new WeakReference(dVar));
            C4159l c4159l = new C4159l(abstractC4963b.m51765h0(), abstractC4963b, c4923rr, activity);
            this.f59197R = c4159l;
            c4159l.m46022a(strM51768i0);
        } else {
            this.f59197R = null;
        }
        if (zMo46254K0) {
            C4778o c4778o = new C4778o(activity, ((Integer) c5018j.m52027a(C5097sj.f59081w2)).intValue(), R.attr.progressBarStyleLarge);
            this.f59193N = c4778o;
            c4778o.setColor(Color.parseColor("#75FFFFFF"));
            c4778o.setBackgroundColor(Color.parseColor("#00000000"));
            c4778o.setVisibility(8);
            AppLovinCommunicator.getInstance(activity).subscribe(this, "video_caching_failed");
        } else {
            this.f59193N = null;
        }
        int iM50418g = m50418g();
        boolean z2 = ((Boolean) c5018j.m52027a(C5097sj.f58914b2)).booleanValue() && iM50418g > 0;
        if (this.f59195P == null && z2) {
            this.f59195P = new C4423h3(activity);
            int iM51783q = abstractC4963b.m51783q();
            this.f59195P.setTextColor(iM51783q);
            this.f59195P.setTextSize(((Integer) c5018j.m52027a(C5097sj.f58907a2)).intValue());
            this.f59195P.setFinishedStrokeColor(iM51783q);
            this.f59195P.setFinishedStrokeWidth(((Integer) c5018j.m52027a(C5097sj.f58900Z1)).intValue());
            this.f59195P.setMax(iM50418g);
            this.f59195P.setProgress(iM50418g);
            c5156u4.m52825a("COUNTDOWN_CLOCK", TimeUnit.SECONDS.toMillis(1L), new a(iM50418g));
        }
        if (abstractC4963b.m51789t0()) {
            Long l2 = (Long) c5018j.m52027a(C5097sj.f59057t2);
            Integer num = (Integer) c5018j.m52027a(C5097sj.f59065u2);
            ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleHorizontal);
            this.f59198S = progressBar;
            m52596a(progressBar, abstractC4963b.m51787s0(), num.intValue());
            c5156u4.m52825a("PROGRESS_BAR", l2.longValue(), new b(num));
        } else {
            this.f59198S = null;
        }
        C4253ck c4253ckM46932a = new C4253ck.b(activity).m46932a();
        this.f59192M = c4253ckM46932a;
        e eVar = new e(this, aVar);
        c4253ckM46932a.m46903a((InterfaceC4876qh.c) eVar);
        c4253ckM46932a.mo46474a(0);
        C4103e c4103e = new C4103e(activity);
        this.f59191L = c4103e;
        c4103e.m45674c();
        c4103e.setControllerVisibilityListener(eVar);
        c4103e.setPlayer(c4253ckM46932a);
        c4103e.setOnTouchListener(new AppLovinTouchToClickListener(c5018j, C5097sj.f58975j0, activity, eVar));
        abstractC4963b.m51755e().putString("video_view_address", AbstractC5363zq.m54535a(c4103e));
        m52606O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public /* synthetic */ void m52587F() {
        C4778o c4778o = this.f59193N;
        if (c4778o != null) {
            c4778o.m50336b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public /* synthetic */ void m52589G() {
        this.f59214i0 = -1L;
        this.f59215j0 = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public /* synthetic */ void m52591H() {
        mo50404a(250L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public /* synthetic */ void m52592I() {
        C4778o c4778o = this.f59193N;
        if (c4778o != null) {
            c4778o.m50335a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public /* synthetic */ void m52593J() {
        this.f57127p = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: K */
    private void m52594K() {
        C4159l c4159l;
        C4885qq c4885qqM51773k0 = this.f57113a.m51773k0();
        if (c4885qqM51773k0 == null || !c4885qqM51773k0.m50912j() || this.f59209d0 || (c4159l = this.f59197R) == null) {
            return;
        }
        final boolean z2 = c4159l.getVisibility() == 4;
        final long jM50910h = c4885qqM51773k0.m50910h();
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.i60
            @Override // java.lang.Runnable
            public final void run() {
                this.f55125b.m52600b(z2, jM50910h);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public void m52595R() {
        this.f59190K.mo50221a(this.f57123l);
        this.f57127p = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: a */
    private void m52596a(ProgressBar progressBar, int i3, int i4) {
        progressBar.setMax(i4);
        progressBar.setPadding(0, 0, 0, 0);
        if (AbstractC5340z3.m54352f()) {
            progressBar.setProgressTintList(ColorStateList.valueOf(i3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m52598a(String str) {
        AbstractC5142tr.m52728a(this.f59197R, str, "AppLovinFullscreenActivity", this.f57114b);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m52599a(boolean z2, C5018j c5018j) {
        if (!((Boolean) c5018j.m52027a(C5097sj.f58993l2)).booleanValue()) {
            return false;
        }
        if (!((Boolean) c5018j.m52027a(C5097sj.f59001m2)).booleanValue() || z2) {
            return true;
        }
        return ((Boolean) c5018j.m52027a(C5097sj.f59017o2)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m52600b(boolean z2, long j3) {
        if (z2) {
            AbstractC5363zq.m54537a(this.f59197R, j3, (Runnable) null);
        } else {
            AbstractC5363zq.m54543b(this.f59197R, j3, null);
        }
    }

    /* JADX INFO: renamed from: A */
    protected int m52601A() {
        C4253ck c4253ck = this.f59192M;
        if (c4253ck == null) {
            return 0;
        }
        long currentPosition = c4253ck.getCurrentPosition();
        if (this.f59210e0) {
            return 100;
        }
        return currentPosition > 0 ? (int) ((currentPosition / this.f59207b0) * 100.0f) : this.f59208c0;
    }

    /* JADX INFO: renamed from: B */
    public void mo51198B() {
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
            mo51202T();
        }
    }

    /* JADX INFO: renamed from: C */
    protected void mo51199C() {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.c60
            @Override // java.lang.Runnable
            public final void run() {
                this.f53559b.m52587F();
            }
        });
    }

    /* JADX INFO: renamed from: D */
    protected boolean m52602D() {
        AbstractC4963b abstractC4963b = this.f57113a;
        if (abstractC4963b == null) {
            return false;
        }
        if (this.f57110H && abstractC4963b.m51750c1()) {
            return true;
        }
        return m52603E();
    }

    /* JADX INFO: renamed from: E */
    protected boolean m52603E() {
        return m52601A() >= this.f57113a.m51780o0();
    }

    /* JADX INFO: renamed from: L */
    protected void m52604L() {
        if (this.f59209d0) {
            if (C5030n.m52216a()) {
                this.f57115c.m52234k("AppLovinFullscreenActivity", "Skip video resume - postitial shown");
                return;
            }
            return;
        }
        if (this.f57114b.m52055e0().isApplicationPaused()) {
            if (C5030n.m52216a()) {
                this.f57115c.m52234k("AppLovinFullscreenActivity", "Skip video resume - app paused");
                return;
            }
            return;
        }
        long j3 = this.f59211f0;
        if (j3 < 0) {
            if (C5030n.m52216a()) {
                this.f57115c.m52227a("AppLovinFullscreenActivity", "Invalid last video position, isVideoPlaying=" + this.f59192M.isPlaying());
                return;
            }
            return;
        }
        if (C5030n.m52216a()) {
            this.f57115c.m52227a("AppLovinFullscreenActivity", "Resuming video at position " + j3 + "ms for MediaPlayer: " + this.f59192M);
        }
        this.f59192M.mo46485a(true);
        this.f59203X.m52826b();
        this.f59211f0 = -1L;
        if (this.f59192M.isPlaying()) {
            return;
        }
        mo51201S();
    }

    /* JADX INFO: renamed from: M */
    protected void mo51200M() {
        long jM51727W;
        long millis;
        if (this.f57113a.m51725V() >= 0 || this.f57113a.m51727W() >= 0) {
            if (this.f57113a.m51725V() >= 0) {
                jM51727W = this.f57113a.m51725V();
            } else {
                C4961a c4961a = (C4961a) this.f57113a;
                long j3 = this.f59207b0;
                long j4 = j3 > 0 ? j3 : 0L;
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
                    j4 += millis;
                }
                jM51727W = (long) (j4 * (((double) this.f57113a.m51727W()) / 100.0d));
            }
            m50412b(jM51727W);
        }
    }

    /* JADX INFO: renamed from: N */
    protected void m52605N() {
        if (this.f59213h0.compareAndSet(false, true)) {
            m50407a(this.f59194O, this.f57113a.m51776m0(), new Runnable() { // from class: com.applovin.impl.b60
                @Override // java.lang.Runnable
                public final void run() {
                    this.f53254b.m52589G();
                }
            });
        }
    }

    /* JADX INFO: renamed from: O */
    protected void m52606O() {
        if (m50411a(!this.f59205Z)) {
            return;
        }
        Activity activity = this.f57116d;
        C4215bi c4215biM46592a = new C4215bi.b(new C5194v5(activity, AbstractC5288xp.m53933a((Context) activity, "com.applovin.sdk"))).m46592a(C4946sd.m51500a(this.f57113a.mo46271u0()));
        this.f59192M.m46900a(!this.f59206a0 ? 1 : 0);
        this.f59192M.m46902a((InterfaceC4174ae) c4215biM46592a);
        this.f59192M.mo46488b();
        this.f59192M.mo46485a(false);
    }

    /* JADX INFO: renamed from: P */
    protected boolean m52607P() {
        return (this.f57132u || this.f59209d0 || !this.f59191L.getPlayer().isPlaying()) ? false : true;
    }

    /* JADX INFO: renamed from: Q */
    protected boolean m52608Q() {
        return m50422k() && !m52602D();
    }

    /* JADX INFO: renamed from: S */
    protected void mo51201S() {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.g60
            @Override // java.lang.Runnable
            public final void run() {
                this.f54627b.m52592I();
            }
        });
    }

    /* JADX INFO: renamed from: T */
    public void mo51202T() {
        m52610V();
        long jM51723U = this.f57113a.m51723U();
        if (jM51723U > 0) {
            this.f57128q = 0L;
            Long l2 = (Long) this.f57114b.m52027a(C5097sj.f58739C2);
            Integer num = (Integer) this.f57114b.m52027a(C5097sj.f58761F2);
            ProgressBar progressBar = new ProgressBar(this.f57116d, null, R.attr.progressBarStyleHorizontal);
            this.f59199T = progressBar;
            m52596a(progressBar, this.f57113a.m51721T(), num.intValue());
            this.f59204Y.m52825a("POSTITIAL_PROGRESS_BAR", l2.longValue(), new c(jM51723U, num, l2));
            this.f59204Y.m52826b();
        }
        this.f59190K.m53140a(this.f57122k, this.f57121j, this.f57120i, this.f59199T);
        mo50409a("javascript:al_onPoststitialShow(" + this.f57135x + io.appmetrica.analytics.coreutils.internal.StringUtils.COMMA + this.f57136y + ");", this.f57113a.m51696D());
        if (this.f57122k != null) {
            if (this.f57113a.m51781p() >= 0) {
                m50407a(this.f57122k, this.f57113a.m51781p(), new Runnable() { // from class: com.applovin.impl.h60
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54884b.m52593J();
                    }
                });
            } else {
                this.f57122k.setVisibility(0);
            }
        }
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
        ProgressBar progressBar2 = this.f59199T;
        if (progressBar2 != null) {
            arrayList.add(new C4758ng(progressBar2, FriendlyObstructionPurpose.OTHER, "postitial progress bar"));
        }
        this.f57113a.getAdEventTracker().m49561b(this.f57120i, arrayList);
        m50428r();
        this.f59209d0 = true;
    }

    /* JADX INFO: renamed from: U */
    public void m52609U() {
        this.f59214i0 = SystemClock.elapsedRealtime() - this.f59215j0;
        if (C5030n.m52216a()) {
            this.f57115c.m52227a("AppLovinFullscreenActivity", "Attempting to skip video with skip time: " + this.f59214i0 + "ms");
        }
        if (!m52608Q()) {
            mo51198B();
            return;
        }
        mo50434x();
        m50426p();
        if (C5030n.m52216a()) {
            this.f57115c.m52227a("AppLovinFullscreenActivity", "Prompting incentivized ad close warning");
        }
        this.f57107E.m48981e();
    }

    /* JADX INFO: renamed from: V */
    protected void m52610V() {
        this.f59208c0 = m52601A();
        this.f59192M.mo46485a(false);
    }

    /* JADX INFO: renamed from: W */
    protected void mo51203W() {
        boolean z2 = this.f59206a0;
        this.f59206a0 = !z2;
        this.f59192M.m46900a(z2 ? 1.0f : 0.0f);
        m52611d(this.f59206a0);
        m50410a(this.f59206a0, 0L);
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: a */
    public void mo50404a(long j3) {
        m50408a(new Runnable() { // from class: com.applovin.impl.a60
            @Override // java.lang.Runnable
            public final void run() {
                this.f52869b.m52604L();
            }
        }, j3);
    }

    /* JADX INFO: renamed from: a */
    protected void mo51204a(MotionEvent motionEvent, Bundle bundle) {
        Context context;
        if (!this.f57113a.mo46253J0()) {
            m52594K();
            return;
        }
        if (C5030n.m52216a()) {
            this.f57115c.m52227a("AppLovinFullscreenActivity", "Clicking through video");
        }
        Uri uriMo46263l0 = this.f57113a.mo46263l0();
        if (uriMo46263l0 != null) {
            if (!((Boolean) this.f57114b.m52027a(C5097sj.f58728B)).booleanValue() || (context = this.f57116d) == null) {
                AppLovinAdView appLovinAdView = this.f57120i;
                context = appLovinAdView != null ? appLovinAdView.getContext() : C5018j.m51984m();
            }
            this.f57114b.m52067j().trackAndLaunchVideoClick(this.f57113a, uriMo46263l0, motionEvent, bundle, this, context);
            AbstractC4358fc.m47856a(this.f57104B, this.f57113a);
            this.f57136y++;
        }
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: a */
    public void mo50406a(ViewGroup viewGroup) {
        this.f59190K.m53139a(this.f59196Q, this.f59194O, this.f59197R, this.f59193N, this.f59198S, this.f59195P, this.f59191L, this.f57120i, this.f57121j, null, viewGroup);
        C4157k c4157k = this.f57121j;
        if (c4157k != null) {
            c4157k.m46021b();
        }
        this.f59192M.mo46485a(true);
        if (this.f57113a.m51760f1()) {
            this.f57107E.m48979b(this.f57113a, new Runnable() { // from class: com.applovin.impl.d60
                @Override // java.lang.Runnable
                public final void run() {
                    this.f53837b.m52591H();
                }
            });
        }
        if (this.f59205Z) {
            mo51201S();
        }
        this.f57120i.renderAd(this.f57113a);
        if (this.f59194O != null) {
            this.f57114b.m52066i0().m52701a(new C4516jn(this.f57114b, "scheduleSkipButton", new Runnable() { // from class: com.applovin.impl.e60
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54117b.m52605N();
                }
            }), C5137tm.b.TIMEOUT, this.f57113a.m51778n0(), true);
        }
        super.m50416c(this.f59206a0);
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: a */
    protected void mo50409a(final String str, long j3) {
        super.mo50409a(str, j3);
        if (this.f59197R == null || j3 < 0 || !StringUtils.isValidString(str)) {
            return;
        }
        m50408a(new Runnable() { // from class: com.applovin.impl.f60
            @Override // java.lang.Runnable
            public final void run() {
                this.f54384b.m52598a(str);
            }
        }, j3);
    }

    @Override // com.applovin.impl.C4504jb.a
    /* JADX INFO: renamed from: b */
    public void mo48982b() {
        if (C5030n.m52216a()) {
            this.f57115c.m52227a("AppLovinFullscreenActivity", "Skipping video from prompt");
        }
        mo51198B();
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: b */
    public void mo50414b(boolean z2) {
        super.mo50414b(z2);
        if (z2) {
            mo50404a(0L);
            if (this.f59209d0) {
                this.f59204Y.m52826b();
                return;
            }
            return;
        }
        if (this.f59209d0) {
            this.f59204Y.m52827c();
        } else {
            mo50434x();
        }
    }

    @Override // com.applovin.impl.C4504jb.a
    /* JADX INFO: renamed from: c */
    public void mo48983c() {
        if (C5030n.m52216a()) {
            this.f57115c.m52227a("AppLovinFullscreenActivity", "Continue video from prompt - will resume in onWindowFocusChanged(true) when alert dismisses");
        }
    }

    /* JADX INFO: renamed from: c */
    protected void mo51205c(long j3) {
        this.f59207b0 = j3;
    }

    /* JADX INFO: renamed from: d */
    protected void mo51206d(String str) {
        if (C5030n.m52216a()) {
            this.f57115c.m52230b("AppLovinFullscreenActivity", "Encountered media error: " + str + " for ad: " + this.f57113a);
        }
        if (StringUtils.containsAtLeastOneSubstring(str, this.f57114b.m52049c(C5097sj.f58775H2))) {
            if (C5030n.m52216a()) {
                this.f57115c.m52227a("AppLovinFullscreenActivity", "Ignoring media error: " + str);
                return;
            }
            return;
        }
        if (this.f59212g0.compareAndSet(false, true)) {
            if (AbstractC5325yp.m54235a(C5097sj.f58822O0, this.f57114b)) {
                this.f57114b.m51994A().m52192d(this.f57113a, C5018j.m51984m());
            }
            AppLovinAdDisplayListener appLovinAdDisplayListener = this.f57105C;
            if (appLovinAdDisplayListener instanceof InterfaceC4827pb) {
                ((InterfaceC4827pb) appLovinAdDisplayListener).onAdDisplayFailed(str);
            }
            this.f57114b.m51997D().m49516a(this.f57113a instanceof C4186aq ? "handleVastExoPlayerError" : "handleExoPlayerError", str, this.f57113a);
            mo50417f();
        }
    }

    /* JADX INFO: renamed from: d */
    protected void m52611d(boolean z2) {
        if (AbstractC5340z3.m54352f()) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) this.f57116d.getDrawable(z2 ? C5388R.drawable.applovin_ic_unmute_to_mute : C5388R.drawable.applovin_ic_mute_to_unmute);
            if (animatedVectorDrawable != null) {
                this.f59196Q.setScaleType(ImageView.ScaleType.FIT_XY);
                this.f59196Q.setImageDrawable(animatedVectorDrawable);
                animatedVectorDrawable.start();
                return;
            }
        }
        ImageViewUtils.setImageUri(this.f59196Q, z2 ? this.f57113a.m51709M() : this.f57113a.m51762g0(), this.f57114b);
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: f */
    public void mo50417f() {
        this.f59203X.m52824a();
        this.f59204Y.m52824a();
        this.f59201V.removeCallbacksAndMessages(null);
        this.f59202W.removeCallbacksAndMessages(null);
        mo50425o();
        super.mo50417f();
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "FullscreenVideoAdExoPlayerPresenter";
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: h */
    public void mo50419h() {
        super.mo50419h();
        m52595R();
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: i */
    public void mo50420i() {
        super.mo50420i();
        this.f59190K.mo50220a(this.f59197R);
        this.f59190K.mo50220a((View) this.f59194O);
        if (!m50422k() || this.f59209d0) {
            m52595R();
        }
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: o */
    protected void mo50425o() {
        super.m50403a(m52601A(), this.f59205Z, m52602D(), this.f59214i0);
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("video_caching_failed".equals(appLovinCommunicatorMessage.getTopic())) {
            Bundle messageData = appLovinCommunicatorMessage.getMessageData();
            if (messageData.getLong("ad_id") == this.f57113a.getAdIdNumber() && this.f59205Z) {
                int i3 = messageData.getInt("load_response_code");
                String string = messageData.getString("load_exception_message");
                if ((string == null && i3 >= 200 && i3 < 300) || this.f59210e0 || this.f59192M.isPlaying()) {
                    return;
                }
                mo51206d("Video cache error during stream. ResponseCode=" + i3 + ", exception=" + string);
            }
        }
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: t */
    public void mo50430t() {
        if (((Boolean) this.f57114b.m52027a(C5097sj.f58918b6)).booleanValue()) {
            AbstractC5142tr.m52733d(this.f59197R);
            this.f59197R = null;
        }
        this.f59192M.m46899V();
        if (this.f59205Z) {
            AppLovinCommunicator.getInstance(this.f57116d).unsubscribe(this, "video_caching_failed");
        }
        super.mo50430t();
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: x */
    public void mo50434x() {
        if (C5030n.m52216a()) {
            this.f57115c.m52227a("AppLovinFullscreenActivity", "Pausing video");
        }
        if (!this.f59192M.isPlaying()) {
            if (C5030n.m52216a()) {
                this.f57115c.m52227a("AppLovinFullscreenActivity", "Nothing to pause");
                return;
            }
            return;
        }
        this.f59211f0 = this.f59192M.getCurrentPosition();
        this.f59192M.mo46485a(false);
        this.f59203X.m52827c();
        if (C5030n.m52216a()) {
            this.f57115c.m52227a("AppLovinFullscreenActivity", "Paused video at position " + this.f59211f0 + "ms");
        }
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: y */
    public void mo50435y() {
        mo50406a((ViewGroup) null);
    }
}
