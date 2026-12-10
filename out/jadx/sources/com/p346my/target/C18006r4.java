package com.p346my.target;

import android.content.Context;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import com.p346my.target.common.models.VideoData;

/* JADX INFO: renamed from: com.my.target.r4 */
/* JADX INFO: loaded from: classes6.dex */
public class C18006r4 implements InterfaceC17909m4, AudioManager.OnAudioFocusChangeListener, InterfaceC18083w.a, C18099x.a {

    /* JADX INFO: renamed from: a */
    public final a f129021a;

    /* JADX INFO: renamed from: b */
    public final C17757d5 f129022b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC18083w f129023c;

    /* JADX INFO: renamed from: d */
    public final C17744cb f129024d;

    /* JADX INFO: renamed from: e */
    public final C18091w7 f129025e;

    /* JADX INFO: renamed from: f */
    public final float f129026f;

    /* JADX INFO: renamed from: g */
    public final C18099x f129027g;

    /* JADX INFO: renamed from: h */
    public boolean f129028h;

    /* JADX INFO: renamed from: com.my.target.r4$a */
    /* JADX INFO: loaded from: classes5.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo117732a(float f3, float f4);

        /* JADX INFO: renamed from: b */
        void mo117733b();

        /* JADX INFO: renamed from: d */
        void mo117734d();

        /* JADX INFO: renamed from: e */
        void mo117735e();

        /* JADX INFO: renamed from: f */
        void mo117736f();

        /* JADX INFO: renamed from: h */
        void mo117737h();

        /* JADX INFO: renamed from: k */
        void mo117738k();

        void onVideoCompleted();

        void onVolumeChanged(float f3);
    }

    public C18006r4(C17757d5 c17757d5, C18099x c18099x, a aVar, C17879k8 c17879k8, InterfaceC18083w interfaceC18083w) {
        this.f129021a = aVar;
        this.f129027g = c18099x;
        this.f129023c = interfaceC18083w;
        c18099x.setAdVideoViewListener(this);
        this.f129022b = c17757d5;
        C17744cb c17744cbM116625a = C17744cb.m116625a(c17757d5.getStatHolder());
        this.f129024d = c17744cbM116625a;
        this.f129025e = c17879k8.m117145a(c17757d5);
        c17744cbM116625a.m116629a(c18099x);
        this.f129026f = c17757d5.getDuration();
        interfaceC18083w.mo116960a(this);
        interfaceC18083w.setVolume(c17757d5.isAutoMute() ? 0.0f : 1.0f);
    }

    /* JADX INFO: renamed from: a */
    public static C18006r4 m117724a(C17757d5 c17757d5, C18099x c18099x, a aVar, C17879k8 c17879k8, InterfaceC18083w interfaceC18083w) {
        return new C18006r4(c17757d5, c18099x, aVar, c17879k8, interfaceC18083w);
    }

    /* JADX INFO: renamed from: a */
    private void m117725a(Context context) {
        AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
        if (audioManager != null) {
            audioManager.abandonAudioFocus(this);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m117726b(Context context) {
        AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
        if (audioManager != null) {
            audioManager.requestAudioFocus(this, 3, 2);
        }
    }

    @Override // com.p346my.target.InterfaceC17909m4
    /* JADX INFO: renamed from: a */
    public void mo117308a() {
        m117725a(this.f129027g.getContext());
        this.f129023c.pause();
    }

    @Override // com.p346my.target.InterfaceC18083w.a
    /* JADX INFO: renamed from: a */
    public void mo117232a(float f3) {
        this.f129021a.onVolumeChanged(f3);
    }

    @Override // com.p346my.target.InterfaceC18083w.a
    /* JADX INFO: renamed from: a */
    public void mo117233a(float f3, float f4) {
        float f5 = this.f129026f;
        if (f3 > f5) {
            mo117233a(f4, f5);
            return;
        }
        if (f3 != 0.0f) {
            this.f129021a.mo117732a(f3, f4);
            this.f129025e.m118163a(f3, f4);
            this.f129024d.m116628a(f3, f4);
        }
        if (f3 == f4) {
            if (this.f129023c.isPlaying()) {
                onVideoCompleted();
            }
            this.f129023c.stop();
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void m117729b(int i3) {
        if (i3 == -2 || i3 == -1) {
            mo117308a();
            AbstractC17864ja.m117087a("InterstitialPromoMediaPresenterS2: Audiofocus loss, pausing");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m117728a(VideoData videoData) {
        String str = (String) videoData.getData();
        this.f129027g.m118190a(videoData.getWidth(), videoData.getHeight());
        if (str != null) {
            this.f129028h = true;
            this.f129023c.mo116957a(Uri.parse(str), this.f129027g.getContext());
        } else {
            this.f129028h = false;
            this.f129023c.mo116957a(Uri.parse(videoData.getUrl()), this.f129027g.getContext());
        }
    }

    @Override // com.p346my.target.InterfaceC18083w.a
    /* JADX INFO: renamed from: a */
    public void mo117234a(String str) {
        AbstractC17864ja.m117087a("InterstitialPromoMediaPresenterS2: Video playing error - " + str);
        this.f129025e.m118176g();
        if (this.f129028h) {
            AbstractC17864ja.m117087a("InterstitialPromoMediaPresenterS2: Try to play video stream from URL");
            this.f129028h = false;
            VideoData videoData = (VideoData) this.f129022b.getMediaData();
            if (videoData != null) {
                this.f129023c.mo116957a(Uri.parse(videoData.getUrl()), this.f129027g.getContext());
                return;
            }
        }
        this.f129021a.mo117733b();
        this.f129023c.stop();
        this.f129023c.destroy();
    }

    @Override // com.p346my.target.InterfaceC17909m4
    /* JADX INFO: renamed from: b */
    public void mo117309b() {
        this.f129023c.mo116962b();
        this.f129025e.m118171b(!this.f129023c.mo116968h());
    }

    @Override // com.p346my.target.InterfaceC18083w.a
    /* JADX INFO: renamed from: d */
    public void mo117236d() {
        this.f129021a.mo117734d();
    }

    @Override // com.p346my.target.InterfaceC17909m4
    public void destroy() {
        mo117308a();
        this.f129023c.destroy();
        this.f129024d.m116626a();
    }

    @Override // com.p346my.target.InterfaceC18083w.a
    /* JADX INFO: renamed from: e */
    public void mo117237e() {
        this.f129021a.mo117735e();
    }

    @Override // com.p346my.target.InterfaceC18083w.a
    /* JADX INFO: renamed from: f */
    public void mo117238f() {
        this.f129021a.mo117736f();
    }

    @Override // com.p346my.target.InterfaceC17909m4
    /* JADX INFO: renamed from: g */
    public void mo117310g() {
        if (!this.f129022b.isAutoPlay()) {
            this.f129021a.mo117737h();
        } else {
            this.f129021a.mo117735e();
            m117730q();
        }
    }

    @Override // com.p346my.target.InterfaceC17909m4
    /* JADX INFO: renamed from: i */
    public void mo117311i() {
        this.f129025e.m118173d();
        destroy();
    }

    @Override // com.p346my.target.InterfaceC18083w.a
    /* JADX INFO: renamed from: k */
    public void mo117241k() {
    }

    @Override // com.p346my.target.InterfaceC17909m4
    /* JADX INFO: renamed from: l */
    public void mo117312l() {
        if (this.f129023c.isPlaying()) {
            mo117308a();
            this.f129025e.m118175f();
        } else if (this.f129023c.mo116970j() <= 0) {
            m117730q();
        } else {
            m117731r();
            this.f129025e.m118178i();
        }
    }

    @Override // com.p346my.target.InterfaceC18083w.a
    /* JADX INFO: renamed from: m */
    public void mo117242m() {
        AbstractC17864ja.m117087a("InterstitialPromoMediaPresenterS2: Video playing timeout");
        this.f129025e.m118177h();
        this.f129021a.mo117733b();
        this.f129023c.stop();
        this.f129023c.destroy();
    }

    @Override // com.p346my.target.InterfaceC18083w.a
    /* JADX INFO: renamed from: o */
    public void mo117244o() {
        this.f129021a.mo117738k();
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(final int i3) {
        if (Build.VERSION.SDK_INT < 23 ? Thread.currentThread() != Looper.getMainLooper().getThread() : !Looper.getMainLooper().isCurrentThread()) {
            AbstractC17733c0.m116553e(new Runnable() { // from class: com.my.target.le
                @Override // java.lang.Runnable
                public final void run() {
                    this.f128489b.m117729b(i3);
                }
            });
        } else {
            m117729b(i3);
        }
    }

    @Override // com.p346my.target.InterfaceC18083w.a
    public void onVideoCompleted() {
        this.f129025e.m118174e();
        this.f129021a.onVideoCompleted();
        this.f129023c.stop();
    }

    @Override // com.p346my.target.C18099x.a
    /* JADX INFO: renamed from: p */
    public void mo117272p() {
        if (!(this.f129023c instanceof C17970p1)) {
            mo117234a("Playback within no hardware accelerated view is available only with ExoPlayer");
            return;
        }
        this.f129027g.setViewMode(1);
        this.f129023c.mo116961a(this.f129027g);
        VideoData videoData = (VideoData) this.f129022b.getMediaData();
        if (!this.f129023c.isPlaying() || videoData == null) {
            return;
        }
        if (videoData.getData() != null) {
            this.f129028h = true;
        }
        m117728a(videoData);
    }

    /* JADX INFO: renamed from: q */
    public void m117730q() {
        VideoData videoData = (VideoData) this.f129022b.getMediaData();
        this.f129025e.m118172c();
        if (videoData != null) {
            if (!this.f129023c.mo116968h()) {
                m117726b(this.f129027g.getContext());
            }
            this.f129023c.mo116960a(this);
            this.f129023c.mo116961a(this.f129027g);
            m117728a(videoData);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m117731r() {
        this.f129023c.mo116956a();
        if (this.f129023c.mo116968h()) {
            m117725a(this.f129027g.getContext());
        } else if (this.f129023c.isPlaying()) {
            m117726b(this.f129027g.getContext());
        }
    }
}
