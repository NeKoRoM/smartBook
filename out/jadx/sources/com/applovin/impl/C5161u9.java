package com.applovin.impl;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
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
import com.applovin.impl.adview.AppLovinTouchToClickListener;
import com.applovin.impl.adview.AppLovinVideoView;
import com.applovin.impl.adview.C4149g;
import com.applovin.impl.adview.C4157k;
import com.applovin.impl.adview.C4159l;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.impl.sdk.p038ad.C4961a;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.C5388R;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.applovin.impl.u9 */
/* JADX INFO: loaded from: classes7.dex */
public class C5161u9 extends AbstractC4788o9 implements AppLovinCommunicatorSubscriber {

    /* JADX INFO: renamed from: K */
    private final C5198v9 f59444K;

    /* JADX INFO: renamed from: L */
    private MediaPlayer f59445L;

    /* JADX INFO: renamed from: M */
    protected final AppLovinVideoView f59446M;

    /* JADX INFO: renamed from: N */
    protected final C4778o f59447N;

    /* JADX INFO: renamed from: O */
    protected final C4149g f59448O;

    /* JADX INFO: renamed from: P */
    protected C4423h3 f59449P;

    /* JADX INFO: renamed from: Q */
    protected final ImageView f59450Q;

    /* JADX INFO: renamed from: R */
    protected C4159l f59451R;

    /* JADX INFO: renamed from: S */
    protected final ProgressBar f59452S;

    /* JADX INFO: renamed from: T */
    protected ProgressBar f59453T;

    /* JADX INFO: renamed from: U */
    protected ImageView f59454U;

    /* JADX INFO: renamed from: V */
    private final e f59455V;

    /* JADX INFO: renamed from: W */
    private final d f59456W;

    /* JADX INFO: renamed from: X */
    private final Handler f59457X;

    /* JADX INFO: renamed from: Y */
    private final Handler f59458Y;

    /* JADX INFO: renamed from: Z */
    protected final C5156u4 f59459Z;

    /* JADX INFO: renamed from: a0 */
    protected final C5156u4 f59460a0;

    /* JADX INFO: renamed from: b0 */
    private final boolean f59461b0;

    /* JADX INFO: renamed from: c0 */
    protected boolean f59462c0;

    /* JADX INFO: renamed from: d0 */
    protected long f59463d0;

    /* JADX INFO: renamed from: e0 */
    private int f59464e0;

    /* JADX INFO: renamed from: f0 */
    private int f59465f0;

    /* JADX INFO: renamed from: g0 */
    protected boolean f59466g0;

    /* JADX INFO: renamed from: h0 */
    private boolean f59467h0;

    /* JADX INFO: renamed from: i0 */
    private final AtomicBoolean f59468i0;

    /* JADX INFO: renamed from: j0 */
    private final AtomicBoolean f59469j0;

    /* JADX INFO: renamed from: k0 */
    private long f59470k0;

    /* JADX INFO: renamed from: l0 */
    private long f59471l0;

    /* JADX INFO: renamed from: com.applovin.impl.u9$a */
    /* JADX INFO: loaded from: classes2.dex */
    class a implements C5156u4.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f59472a;

        a(int i3) {
            this.f59472a = i3;
        }

        @Override // com.applovin.impl.C5156u4.b
        /* JADX INFO: renamed from: a */
        public void mo51207a() {
            C5161u9 c5161u9 = C5161u9.this;
            if (c5161u9.f59449P != null) {
                long seconds = ((long) this.f59472a) - TimeUnit.MILLISECONDS.toSeconds(c5161u9.f59446M.getCurrentPosition());
                if (seconds <= 0) {
                    C5161u9.this.f57132u = true;
                } else if (C5161u9.this.m52897P()) {
                    C5161u9.this.f59449P.setProgress((int) seconds);
                }
            }
        }

        @Override // com.applovin.impl.C5156u4.b
        /* JADX INFO: renamed from: b */
        public boolean mo51208b() {
            return C5161u9.this.m52897P();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.u9$b */
    /* JADX INFO: loaded from: classes10.dex */
    class b implements C5156u4.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Integer f59474a;

        b(Integer num) {
            this.f59474a = num;
        }

        @Override // com.applovin.impl.C5156u4.b
        /* JADX INFO: renamed from: a */
        public void mo51207a() {
            C5161u9 c5161u9 = C5161u9.this;
            if (c5161u9.f59466g0) {
                c5161u9.f59452S.setVisibility(8);
            } else {
                C5161u9.this.f59452S.setProgress((int) ((c5161u9.f59446M.getCurrentPosition() / C5161u9.this.f59463d0) * this.f59474a.intValue()));
            }
        }

        @Override // com.applovin.impl.C5156u4.b
        /* JADX INFO: renamed from: b */
        public boolean mo51208b() {
            return !C5161u9.this.f59466g0;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.u9$c */
    /* JADX INFO: loaded from: classes12.dex */
    class c implements C5156u4.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ long f59476a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Integer f59477b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Long f59478c;

        c(long j3, Integer num, Long l2) {
            this.f59476a = j3;
            this.f59477b = num;
            this.f59478c = l2;
        }

        @Override // com.applovin.impl.C5156u4.b
        /* JADX INFO: renamed from: a */
        public void mo51207a() {
            C5161u9.this.f59453T.setProgress((int) ((C5161u9.this.f57128q / this.f59476a) * this.f59477b.intValue()));
            C5161u9.this.f57128q += this.f59478c.longValue();
        }

        @Override // com.applovin.impl.C5156u4.b
        /* JADX INFO: renamed from: b */
        public boolean mo51208b() {
            return C5161u9.this.f57128q < this.f59476a;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.u9$d */
    /* JADX INFO: loaded from: classes3.dex */
    private class d implements C4923rr.a {
        private d() {
        }

        /* synthetic */ d(C5161u9 c5161u9, a aVar) {
            this();
        }

        @Override // com.applovin.impl.C4923rr.a
        /* JADX INFO: renamed from: a */
        public void mo51318a(Uri uri, C4159l c4159l) {
            C5030n c5030n = C5161u9.this.f57115c;
            if (C5030n.m52216a()) {
                C5161u9.this.f57115c.m52227a("AppLovinFullscreenActivity", "Attempting to load a url from video button...");
            }
            AbstractC5140tp.m52720a(uri, C5161u9.this.f57120i.getController(), C5161u9.this.f57114b);
        }

        @Override // com.applovin.impl.C4923rr.a
        /* JADX INFO: renamed from: a */
        public void mo51319a(C4159l c4159l) {
            C5030n c5030n = C5161u9.this.f57115c;
            if (C5030n.m52216a()) {
                C5161u9.this.f57115c.m52227a("AppLovinFullscreenActivity", "Closing ad from video button...");
            }
            C5161u9.this.mo50417f();
        }

        @Override // com.applovin.impl.C4923rr.a
        /* JADX INFO: renamed from: a */
        public void mo51320a(C4159l c4159l, Bundle bundle) {
            C5030n c5030n = C5161u9.this.f57115c;
            if (C5030n.m52216a()) {
                C5161u9.this.f57115c.m52227a("AppLovinFullscreenActivity", "Attempting to launch Direct Download from video button...");
            }
            C5161u9.this.mo51450a(c4159l.getAndClearLastClickEvent(), bundle);
        }

        @Override // com.applovin.impl.C4923rr.a
        /* JADX INFO: renamed from: b */
        public void mo51321b(Uri uri, C4159l c4159l) {
            C5030n c5030n = C5161u9.this.f57115c;
            if (C5030n.m52216a()) {
                C5161u9.this.f57115c.m52227a("AppLovinFullscreenActivity", "Attempting to report a template error from video button...");
            }
            AbstractC5140tp.m52724b(uri, C5161u9.this.f57120i.getController().m45945i(), C5161u9.this.f57114b);
        }

        @Override // com.applovin.impl.C4923rr.a
        /* JADX INFO: renamed from: b */
        public void mo51322b(C4159l c4159l) {
            C5030n c5030n = C5161u9.this.f57115c;
            if (C5030n.m52216a()) {
                C5161u9.this.f57115c.m52227a("AppLovinFullscreenActivity", "Clicking through from video button...");
            }
            C5161u9.this.mo51450a(c4159l.getAndClearLastClickEvent(), (Bundle) null);
        }

        @Override // com.applovin.impl.C4923rr.a
        /* JADX INFO: renamed from: c */
        public void mo51323c(C4159l c4159l) {
            C5030n c5030n = C5161u9.this.f57115c;
            if (C5030n.m52216a()) {
                C5161u9.this.f57115c.m52227a("AppLovinFullscreenActivity", "Fully Watched from video button...");
            }
            C5161u9.this.f57110H = true;
        }

        @Override // com.applovin.impl.C4923rr.a
        /* JADX INFO: renamed from: d */
        public void mo51324d(C4159l c4159l) {
            C5030n c5030n = C5161u9.this.f57115c;
            if (C5030n.m52216a()) {
                C5161u9.this.f57115c.m52227a("AppLovinFullscreenActivity", "Skipping video from video button...");
            }
            C5161u9.this.m52899U();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.u9$e */
    private class e implements MediaPlayer.OnPreparedListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnCompletionListener, AppLovinTouchToClickListener.OnClickListener {
        private e() {
        }

        /* synthetic */ e(C5161u9 c5161u9, a aVar) {
            this();
        }

        @Override // com.applovin.impl.adview.AppLovinTouchToClickListener.OnClickListener
        public void onClick(View view, MotionEvent motionEvent) {
            C5161u9.this.mo51450a(motionEvent, (Bundle) null);
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            C5030n c5030n = C5161u9.this.f57115c;
            if (C5030n.m52216a()) {
                C5161u9.this.f57115c.m52227a("AppLovinFullscreenActivity", "Video completed");
            }
            C5161u9.this.f59467h0 = true;
            C5161u9 c5161u9 = C5161u9.this;
            if (!c5161u9.f57130s) {
                c5161u9.mo51448T();
            } else if (c5161u9.m50422k()) {
                C5161u9.this.m52881R();
            }
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i3, int i4) {
            C5161u9.this.mo51452d("Video view error (" + i3 + StringUtils.COMMA + i4 + ")");
            C5161u9.this.f59446M.start();
            return true;
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i3, int i4) {
            C5030n c5030n = C5161u9.this.f57115c;
            if (C5030n.m52216a()) {
                C5161u9.this.f57115c.m52227a("AppLovinFullscreenActivity", "MediaPlayer Info: (" + i3 + ", " + i4 + ")");
            }
            if (i3 == 701) {
                C5161u9.this.mo51447S();
                return false;
            }
            if (i3 != 3) {
                if (i3 != 702) {
                    return false;
                }
                C5161u9.this.mo51445C();
                return false;
            }
            C5161u9.this.f59459Z.m52826b();
            C5161u9 c5161u9 = C5161u9.this;
            if (c5161u9.f59448O != null) {
                c5161u9.m52880O();
            }
            C5161u9.this.mo51445C();
            if (!C5161u9.this.f57107E.m48980b()) {
                return false;
            }
            C5161u9.this.mo50434x();
            return false;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            C5161u9.this.f59445L = mediaPlayer;
            mediaPlayer.setOnInfoListener(C5161u9.this.f59455V);
            mediaPlayer.setOnErrorListener(C5161u9.this.f59455V);
            float f3 = !C5161u9.this.f59462c0 ? 1 : 0;
            mediaPlayer.setVolume(f3, f3);
            C5161u9.this.f57131t = (int) TimeUnit.MILLISECONDS.toSeconds(mediaPlayer.getDuration());
            C5161u9.this.mo51451c(mediaPlayer.getDuration());
            C5161u9.this.mo51446N();
            C5030n c5030n = C5161u9.this.f57115c;
            if (C5030n.m52216a()) {
                C5161u9.this.f57115c.m52227a("AppLovinFullscreenActivity", "MediaPlayer prepared: " + C5161u9.this.f59445L);
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.u9$f */
    /* JADX INFO: loaded from: classes13.dex */
    private class f implements View.OnClickListener {
        private f() {
        }

        /* synthetic */ f(C5161u9 c5161u9, a aVar) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5161u9 c5161u9 = C5161u9.this;
            if (view == c5161u9.f59448O) {
                c5161u9.m52899U();
                return;
            }
            if (view == c5161u9.f59450Q) {
                c5161u9.mo51449V();
                return;
            }
            if (C5030n.m52216a()) {
                C5161u9.this.f57115c.m52230b("AppLovinFullscreenActivity", "Unhandled click on widget: " + view);
            }
        }
    }

    public C5161u9(AbstractC4963b abstractC4963b, Activity activity, Map map, C5018j c5018j, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(abstractC4963b, activity, map, c5018j, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        this.f59444K = new C5198v9(this.f57113a, this.f57116d, this.f57114b);
        a aVar = null;
        this.f59454U = null;
        e eVar = new e(this, aVar);
        this.f59455V = eVar;
        d dVar = new d(this, aVar);
        this.f59456W = dVar;
        Handler handler = new Handler(Looper.getMainLooper());
        this.f59457X = handler;
        Handler handler2 = new Handler(Looper.getMainLooper());
        this.f59458Y = handler2;
        C5156u4 c5156u4 = new C5156u4(handler, this.f57114b);
        this.f59459Z = c5156u4;
        this.f59460a0 = new C5156u4(handler2, this.f57114b);
        boolean zMo46254K0 = this.f57113a.mo46254K0();
        this.f59461b0 = zMo46254K0;
        this.f59462c0 = AbstractC5325yp.m54273e(this.f57114b);
        this.f59465f0 = -1;
        this.f59468i0 = new AtomicBoolean();
        this.f59469j0 = new AtomicBoolean();
        this.f59470k0 = -2L;
        this.f59471l0 = 0L;
        if (!abstractC4963b.hasVideoUrl()) {
            throw new IllegalStateException("Attempting to use fullscreen video ad presenter for non-video ad");
        }
        AppLovinVideoView appLovinVideoView = new AppLovinVideoView(activity);
        this.f59446M = appLovinVideoView;
        appLovinVideoView.setOnPreparedListener(eVar);
        appLovinVideoView.setOnCompletionListener(eVar);
        appLovinVideoView.setOnErrorListener(eVar);
        appLovinVideoView.setOnTouchListener(new AppLovinTouchToClickListener(c5018j, C5097sj.f58975j0, activity, eVar));
        abstractC4963b.m51755e().putString("video_view_address", AbstractC5363zq.m54535a(appLovinVideoView));
        f fVar = new f(this, aVar);
        if (abstractC4963b.m51776m0() >= 0) {
            C4149g c4149g = new C4149g(abstractC4963b.m51753d0(), activity);
            this.f59448O = c4149g;
            c4149g.setVisibility(8);
            c4149g.setOnClickListener(fVar);
        } else {
            this.f59448O = null;
        }
        if (m52887a(this.f59462c0, c5018j)) {
            ImageView imageView = new ImageView(activity);
            this.f59450Q = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setClickable(true);
            imageView.setOnClickListener(fVar);
            m52892d(this.f59462c0);
        } else {
            this.f59450Q = null;
        }
        String strM51768i0 = abstractC4963b.m51768i0();
        if (com.applovin.impl.sdk.utils.StringUtils.isValidString(strM51768i0)) {
            C4923rr c4923rr = new C4923rr(c5018j);
            c4923rr.m51317a(new WeakReference(dVar));
            C4159l c4159l = new C4159l(abstractC4963b.m51765h0(), abstractC4963b, c4923rr, activity);
            this.f59451R = c4159l;
            c4159l.m46022a(strM51768i0);
        } else {
            this.f59451R = null;
        }
        if (zMo46254K0) {
            C4778o c4778o = new C4778o(activity, ((Integer) c5018j.m52027a(C5097sj.f59081w2)).intValue(), R.attr.progressBarStyleLarge);
            this.f59447N = c4778o;
            c4778o.setColor(Color.parseColor("#75FFFFFF"));
            c4778o.setBackgroundColor(Color.parseColor("#00000000"));
            c4778o.setVisibility(8);
            AppLovinCommunicator.getInstance(activity).subscribe(this, "video_caching_failed");
        } else {
            this.f59447N = null;
        }
        int iM50418g = m50418g();
        boolean z2 = ((Boolean) c5018j.m52027a(C5097sj.f58914b2)).booleanValue() && iM50418g > 0;
        if (this.f59449P == null && z2) {
            this.f59449P = new C4423h3(activity);
            int iM51783q = abstractC4963b.m51783q();
            this.f59449P.setTextColor(iM51783q);
            this.f59449P.setTextSize(((Integer) c5018j.m52027a(C5097sj.f58907a2)).intValue());
            this.f59449P.setFinishedStrokeColor(iM51783q);
            this.f59449P.setFinishedStrokeWidth(((Integer) c5018j.m52027a(C5097sj.f58900Z1)).intValue());
            this.f59449P.setMax(iM50418g);
            this.f59449P.setProgress(iM50418g);
            c5156u4.m52825a("COUNTDOWN_CLOCK", TimeUnit.SECONDS.toMillis(1L), new a(iM50418g));
        }
        if (!abstractC4963b.m51789t0()) {
            this.f59452S = null;
            return;
        }
        Long l2 = (Long) c5018j.m52027a(C5097sj.f59057t2);
        Integer num = (Integer) c5018j.m52027a(C5097sj.f59065u2);
        ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleHorizontal);
        this.f59452S = progressBar;
        m52884a(progressBar, abstractC4963b.m51787s0(), num.intValue());
        c5156u4.m52825a("PROGRESS_BAR", l2.longValue(), new b(num));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public /* synthetic */ void m52867F() {
        C4778o c4778o = this.f59447N;
        if (c4778o != null) {
            c4778o.m50336b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public /* synthetic */ void m52869G() {
        C4778o c4778o = this.f59447N;
        if (c4778o != null) {
            c4778o.m50335a();
            final C4778o c4778o2 = this.f59447N;
            Objects.requireNonNull(c4778o2);
            m50408a(new Runnable() { // from class: com.applovin.impl.a70
                @Override // java.lang.Runnable
                public final void run() {
                    c4778o2.m50336b();
                }
            }, 2000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public /* synthetic */ void m52871H() {
        this.f59470k0 = -1L;
        this.f59471l0 = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public /* synthetic */ void m52873I() {
        mo50404a(250L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public /* synthetic */ void m52875J() {
        C4778o c4778o = this.f59447N;
        if (c4778o != null) {
            c4778o.m50335a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public /* synthetic */ void m52877K() {
        this.f57127p = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: L */
    private void m52878L() {
        C4159l c4159l;
        C4885qq c4885qqM51773k0 = this.f57113a.m51773k0();
        if (c4885qqM51773k0 == null || !c4885qqM51773k0.m50912j() || this.f59466g0 || (c4159l = this.f59451R) == null) {
            return;
        }
        final boolean z2 = c4159l.getVisibility() == 4;
        final long jM50910h = c4885qqM51773k0.m50910h();
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.c70
            @Override // java.lang.Runnable
            public final void run() {
                this.f53560b.m52889b(z2, jM50910h);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public void m52879M() {
        if (this.f59466g0) {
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
        if (this.f59465f0 < 0) {
            if (C5030n.m52216a()) {
                this.f57115c.m52227a("AppLovinFullscreenActivity", "Invalid last video position");
                return;
            }
            return;
        }
        if (C5030n.m52216a()) {
            this.f57115c.m52227a("AppLovinFullscreenActivity", "Resuming video at position " + this.f59465f0 + "ms for MediaPlayer: " + this.f59445L);
        }
        this.f59446M.seekTo(this.f59465f0);
        this.f59446M.start();
        this.f59459Z.m52826b();
        this.f59465f0 = -1;
        m50408a(new Runnable() { // from class: com.applovin.impl.f70
            @Override // java.lang.Runnable
            public final void run() {
                this.f54386b.m52869G();
            }
        }, 250L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public void m52880O() {
        if (this.f59469j0.compareAndSet(false, true)) {
            m50407a(this.f59448O, this.f57113a.m51776m0(), new Runnable() { // from class: com.applovin.impl.e70
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54121b.m52871H();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public void m52881R() {
        this.f59444K.mo50221a(this.f57123l);
        this.f57127p = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: a */
    private void m52884a(ProgressBar progressBar, int i3, int i4) {
        progressBar.setMax(i4);
        progressBar.setPadding(0, 0, 0, 0);
        if (AbstractC5340z3.m54352f()) {
            progressBar.setProgressTintList(ColorStateList.valueOf(i3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m52885a(String str) {
        AbstractC5142tr.m52728a(this.f59451R, str, "AppLovinFullscreenActivity", this.f57114b);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m52887a(boolean z2, C5018j c5018j) {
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
    public /* synthetic */ void m52889b(boolean z2, long j3) {
        if (z2) {
            AbstractC5363zq.m54537a(this.f59451R, j3, (Runnable) null);
        } else {
            AbstractC5363zq.m54543b(this.f59451R, j3, null);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m52892d(boolean z2) {
        if (AbstractC5340z3.m54352f()) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) this.f57116d.getDrawable(z2 ? C5388R.drawable.applovin_ic_unmute_to_mute : C5388R.drawable.applovin_ic_mute_to_unmute);
            if (animatedVectorDrawable != null) {
                this.f59450Q.setScaleType(ImageView.ScaleType.FIT_XY);
                this.f59450Q.setImageDrawable(animatedVectorDrawable);
                animatedVectorDrawable.start();
                return;
            }
        }
        ImageViewUtils.setImageUri(this.f59450Q, z2 ? this.f57113a.m51709M() : this.f57113a.m51762g0(), this.f57114b);
    }

    /* JADX INFO: renamed from: e */
    private void m52893e(boolean z2) {
        this.f59464e0 = m52894A();
        if (z2) {
            this.f59446M.pause();
        } else {
            this.f59446M.stopPlayback();
        }
    }

    /* JADX INFO: renamed from: A */
    protected int m52894A() {
        long currentPosition = this.f59446M.getCurrentPosition();
        if (this.f59467h0) {
            return 100;
        }
        return currentPosition > 0 ? (int) ((currentPosition / this.f59463d0) * 100.0f) : this.f59464e0;
    }

    /* JADX INFO: renamed from: B */
    public void mo51444B() {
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
            mo51448T();
        }
    }

    /* JADX INFO: renamed from: C */
    protected void mo51445C() {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.h70
            @Override // java.lang.Runnable
            public final void run() {
                this.f54886b.m52867F();
            }
        });
    }

    /* JADX INFO: renamed from: D */
    protected boolean m52895D() {
        if (this.f57110H && this.f57113a.m51750c1()) {
            return true;
        }
        return m52896E();
    }

    /* JADX INFO: renamed from: E */
    protected boolean m52896E() {
        return m52894A() >= this.f57113a.m51780o0();
    }

    /* JADX INFO: renamed from: N */
    protected void mo51446N() {
        long jM51727W;
        long millis;
        if (this.f57113a.m51725V() >= 0 || this.f57113a.m51727W() >= 0) {
            if (this.f57113a.m51725V() >= 0) {
                jM51727W = this.f57113a.m51725V();
            } else {
                C4961a c4961a = (C4961a) this.f57113a;
                long j3 = this.f59463d0;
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

    /* JADX INFO: renamed from: P */
    protected boolean m52897P() {
        return (this.f57132u || this.f59466g0 || !this.f59446M.isPlaying()) ? false : true;
    }

    /* JADX INFO: renamed from: Q */
    protected boolean m52898Q() {
        return m50422k() && !m52895D();
    }

    /* JADX INFO: renamed from: S */
    protected void mo51447S() {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.g70
            @Override // java.lang.Runnable
            public final void run() {
                this.f54638b.m52875J();
            }
        });
    }

    /* JADX INFO: renamed from: T */
    public void mo51448T() {
        if (C5030n.m52216a()) {
            this.f57115c.m52227a("AppLovinFullscreenActivity", "Showing postitial...");
        }
        m52893e(this.f57113a.m51771j1());
        long jM51723U = this.f57113a.m51723U();
        if (jM51723U > 0) {
            this.f57128q = 0L;
            Long l2 = (Long) this.f57114b.m52027a(C5097sj.f58739C2);
            Integer num = (Integer) this.f57114b.m52027a(C5097sj.f58761F2);
            ProgressBar progressBar = new ProgressBar(this.f57116d, null, R.attr.progressBarStyleHorizontal);
            this.f59453T = progressBar;
            m52884a(progressBar, this.f57113a.m51721T(), num.intValue());
            this.f59460a0.m52825a("POSTITIAL_PROGRESS_BAR", l2.longValue(), new c(jM51723U, num, l2));
            this.f59460a0.m52826b();
        }
        this.f59444K.m53140a(this.f57122k, this.f57121j, this.f57120i, this.f59453T);
        mo50409a("javascript:al_onPoststitialShow(" + this.f57135x + StringUtils.COMMA + this.f57136y + ");", this.f57113a.m51696D());
        if (this.f57122k != null) {
            if (this.f57113a.m51781p() >= 0) {
                m50407a(this.f57122k, this.f57113a.m51781p(), new Runnable() { // from class: com.applovin.impl.d70
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f53849b.m52877K();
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
        ProgressBar progressBar2 = this.f59453T;
        if (progressBar2 != null) {
            arrayList.add(new C4758ng(progressBar2, FriendlyObstructionPurpose.OTHER, "postitial progress bar"));
        }
        this.f57113a.getAdEventTracker().m49561b(this.f57120i, arrayList);
        m50428r();
        this.f59466g0 = true;
    }

    /* JADX INFO: renamed from: U */
    public void m52899U() {
        this.f59470k0 = SystemClock.elapsedRealtime() - this.f59471l0;
        if (C5030n.m52216a()) {
            this.f57115c.m52227a("AppLovinFullscreenActivity", "Attempting to skip video with skip time: " + this.f59470k0 + "ms");
        }
        if (!m52898Q()) {
            mo51444B();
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
    protected void mo51449V() {
        MediaPlayer mediaPlayer = this.f59445L;
        if (mediaPlayer == null) {
            return;
        }
        try {
            float f3 = this.f59462c0 ? 1.0f : 0.0f;
            mediaPlayer.setVolume(f3, f3);
            boolean z2 = !this.f59462c0;
            this.f59462c0 = z2;
            m52892d(z2);
            m50410a(this.f59462c0, 0L);
        } catch (Throwable unused) {
        }
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: a */
    public void mo50404a(long j3) {
        m50408a(new Runnable() { // from class: com.applovin.impl.z60
            @Override // java.lang.Runnable
            public final void run() {
                this.f60847b.m52879M();
            }
        }, j3);
    }

    /* JADX INFO: renamed from: a */
    protected void mo51450a(MotionEvent motionEvent, Bundle bundle) {
        Context context;
        if (!this.f57113a.mo46253J0()) {
            m52878L();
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
        String str;
        this.f59444K.m53139a(this.f59450Q, this.f59448O, this.f59451R, this.f59447N, this.f59452S, this.f59449P, this.f59446M, this.f57120i, this.f57121j, this.f59454U, viewGroup);
        if (AbstractC5340z3.m54355i() && (str = this.f57114b.m52058f0().getExtraParameters().get("audio_focus_request")) != null) {
            this.f59446M.setAudioFocusRequest(Integer.parseInt(str));
        }
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        if (m50411a(!this.f59461b0)) {
            return;
        }
        this.f59446M.setVideoURI(this.f57113a.mo46271u0());
        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        if (this.f57113a.m51760f1()) {
            this.f57107E.m48979b(this.f57113a, new Runnable() { // from class: com.applovin.impl.x60
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60282b.m52873I();
                }
            });
        }
        C4157k c4157k = this.f57121j;
        if (c4157k != null) {
            c4157k.m46021b();
        }
        this.f59446M.start();
        if (this.f59461b0) {
            mo51447S();
        }
        this.f57120i.renderAd(this.f57113a);
        if (this.f59448O != null) {
            this.f57114b.m52066i0().m52701a(new C4516jn(this.f57114b, "scheduleSkipButton", new Runnable() { // from class: com.applovin.impl.y60
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60627b.m52880O();
                }
            }), C5137tm.b.TIMEOUT, this.f57113a.m51778n0(), true);
        }
        super.m50416c(this.f59462c0);
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: a */
    protected void mo50409a(final String str, long j3) {
        super.mo50409a(str, j3);
        if (this.f59451R == null || j3 < 0 || !com.applovin.impl.sdk.utils.StringUtils.isValidString(str)) {
            return;
        }
        m50408a(new Runnable() { // from class: com.applovin.impl.b70
            @Override // java.lang.Runnable
            public final void run() {
                this.f53255b.m52885a(str);
            }
        }, j3);
    }

    @Override // com.applovin.impl.C4504jb.a
    /* JADX INFO: renamed from: b */
    public void mo48982b() {
        if (C5030n.m52216a()) {
            this.f57115c.m52227a("AppLovinFullscreenActivity", "Skipping video from prompt");
        }
        mo51444B();
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: b */
    public void mo50414b(boolean z2) {
        super.mo50414b(z2);
        if (z2) {
            mo50404a(0L);
            if (this.f59466g0) {
                this.f59460a0.m52826b();
                return;
            }
            return;
        }
        if (this.f59466g0) {
            this.f59460a0.m52827c();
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
    protected void mo51451c(long j3) {
        this.f59463d0 = j3;
    }

    /* JADX INFO: renamed from: d */
    protected void mo51452d(String str) {
        if (C5030n.m52216a()) {
            this.f57115c.m52230b("AppLovinFullscreenActivity", "Encountered media error: " + str + " for ad: " + this.f57113a);
        }
        if (this.f59468i0.compareAndSet(false, true)) {
            if (AbstractC5325yp.m54235a(C5097sj.f58822O0, this.f57114b)) {
                this.f57114b.m51994A().m52192d(this.f57113a, C5018j.m51984m());
            }
            AppLovinAdDisplayListener appLovinAdDisplayListener = this.f57105C;
            if (appLovinAdDisplayListener instanceof InterfaceC4827pb) {
                ((InterfaceC4827pb) appLovinAdDisplayListener).onAdDisplayFailed(str);
            }
            this.f57114b.m51997D().m49516a(this.f57113a instanceof C4186aq ? "handleVastVideoError" : "handleVideoError", str, this.f57113a);
            mo50417f();
        }
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: f */
    public void mo50417f() {
        this.f59459Z.m52824a();
        this.f59460a0.m52824a();
        this.f59457X.removeCallbacksAndMessages(null);
        this.f59458Y.removeCallbacksAndMessages(null);
        mo50425o();
        super.mo50417f();
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "FullscreenVideoAdPresenter";
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: h */
    public void mo50419h() {
        super.mo50419h();
        m52881R();
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: i */
    public void mo50420i() {
        super.mo50420i();
        this.f59444K.mo50220a(this.f59451R);
        this.f59444K.mo50220a((View) this.f59448O);
        if (!m50422k() || this.f59466g0) {
            m52881R();
        }
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: o */
    protected void mo50425o() {
        super.m50403a(m52894A(), this.f59461b0, m52895D(), this.f59470k0);
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("video_caching_failed".equals(appLovinCommunicatorMessage.getTopic())) {
            Bundle messageData = appLovinCommunicatorMessage.getMessageData();
            if (messageData.getLong("ad_id") == this.f57113a.getAdIdNumber() && this.f59461b0) {
                int i3 = messageData.getInt("load_response_code");
                String string = messageData.getString("load_exception_message");
                if ((string == null && i3 >= 200 && i3 < 300) || this.f59467h0 || this.f59446M.isPlaying()) {
                    return;
                }
                mo51452d("Video cache error during stream. ResponseCode=" + i3 + ", exception=" + string);
            }
        }
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: t */
    public void mo50430t() {
        if (C5030n.m52216a()) {
            this.f57115c.m52231d("AppLovinFullscreenActivity", "Destroying video components");
        }
        try {
            if (((Boolean) this.f57114b.m52027a(C5097sj.f58918b6)).booleanValue()) {
                AbstractC5142tr.m52733d(this.f59451R);
                this.f59451R = null;
            }
            if (this.f59461b0) {
                AppLovinCommunicator.getInstance(this.f57116d).unsubscribe(this, "video_caching_failed");
            }
            AppLovinVideoView appLovinVideoView = this.f59446M;
            if (appLovinVideoView != null) {
                appLovinVideoView.pause();
                this.f59446M.stopPlayback();
            }
            MediaPlayer mediaPlayer = this.f59445L;
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
        } catch (Throwable th) {
            C5030n.m52220c("AppLovinFullscreenActivity", "Unable to destroy presenter", th);
        }
        super.mo50430t();
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: x */
    public void mo50434x() {
        if (C5030n.m52216a()) {
            this.f57115c.m52227a("AppLovinFullscreenActivity", "Pausing video");
        }
        this.f59465f0 = this.f59446M.getCurrentPosition();
        this.f59446M.pause();
        this.f59459Z.m52827c();
        if (C5030n.m52216a()) {
            this.f57115c.m52227a("AppLovinFullscreenActivity", "Paused video at position " + this.f59465f0 + "ms");
        }
    }

    @Override // com.applovin.impl.AbstractC4788o9
    /* JADX INFO: renamed from: y */
    public void mo50435y() {
        mo50406a((ViewGroup) null);
    }
}
