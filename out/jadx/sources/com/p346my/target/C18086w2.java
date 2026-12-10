package com.p346my.target;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.p346my.target.common.models.VideoData;
import com.p346my.target.instreamads.InstreamAdPlayer;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;

/* JADX INFO: renamed from: com.my.target.w2 */
/* JADX INFO: loaded from: classes11.dex */
public final class C18086w2 implements InstreamAdPlayer.AdPlayerListener {

    /* JADX INFO: renamed from: d */
    public C17744cb f129395d;

    /* JADX INFO: renamed from: e */
    public C18009r7 f129396e;

    /* JADX INFO: renamed from: f */
    public InstreamAdPlayer f129397f;

    /* JADX INFO: renamed from: g */
    public a f129398g;

    /* JADX INFO: renamed from: h */
    public C17757d5 f129399h;

    /* JADX INFO: renamed from: m */
    public int f129404m;

    /* JADX INFO: renamed from: n */
    public float f129405n;

    /* JADX INFO: renamed from: i */
    public int f129400i = 0;

    /* JADX INFO: renamed from: j */
    public int f129401j = 10;

    /* JADX INFO: renamed from: k */
    public float f129402k = 1.0f;

    /* JADX INFO: renamed from: l */
    public float f129403l = 1.0f;

    /* JADX INFO: renamed from: a */
    public final C18124y8 f129392a = C18124y8.m118361a(200);

    /* JADX INFO: renamed from: b */
    public final C18091w7 f129393b = C18091w7.m118162b();

    /* JADX INFO: renamed from: c */
    public final Runnable f129394c = new Runnable() { // from class: com.my.target.bf
        @Override // java.lang.Runnable
        public final void run() {
            this.f127912b.m118135a();
        }
    };

    /* JADX INFO: renamed from: com.my.target.w2$a */
    /* JADX INFO: loaded from: classes7.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo117660a(float f3, float f4, C17757d5 c17757d5);

        /* JADX INFO: renamed from: a */
        void mo117661a(C17757d5 c17757d5);

        /* JADX INFO: renamed from: a */
        void mo117662a(String str, C17757d5 c17757d5);

        /* JADX INFO: renamed from: b */
        void mo117663b(C17757d5 c17757d5);

        /* JADX INFO: renamed from: c */
        void mo117664c(C17757d5 c17757d5);

        /* JADX INFO: renamed from: d */
        void mo117665d(C17757d5 c17757d5);

        /* JADX INFO: renamed from: e */
        void mo117666e(C17757d5 c17757d5);
    }

    /* JADX INFO: renamed from: i */
    public static C18086w2 m118134i() {
        return new C18086w2();
    }

    /* JADX INFO: renamed from: a */
    public void m118135a() {
        float adVideoDuration;
        float adVideoPosition;
        float f3;
        InstreamAdPlayer instreamAdPlayer;
        C17757d5 c17757d5 = this.f129399h;
        if (c17757d5 == null) {
            this.f129392a.m118365b(this.f129394c);
            return;
        }
        float duration = c17757d5.getDuration();
        boolean z2 = this.f129400i == 2;
        if (!z2 || (instreamAdPlayer = this.f129397f) == null) {
            adVideoDuration = 0.0f;
            adVideoPosition = 0.0f;
            f3 = 0.0f;
        } else {
            adVideoDuration = instreamAdPlayer.getAdVideoDuration();
            adVideoPosition = this.f129397f.getAdVideoPosition();
            f3 = duration - adVideoPosition;
        }
        if (!z2 || this.f129405n == adVideoPosition || adVideoDuration <= 0.0f) {
            this.f129404m++;
        } else {
            m118137a(f3, adVideoPosition, duration);
        }
        if (this.f129404m >= (this.f129401j * 1000) / 200) {
            m118151g();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118136a(float f3) {
        if (m118142a(4)) {
            this.f129393b.m118163a(f3, f3);
            this.f129405n = f3;
            this.f129392a.m118365b(this.f129394c);
            C17744cb c17744cb = this.f129395d;
            if (c17744cb != null) {
                c17744cb.m116628a(f3, f3);
            }
            C17757d5 c17757d5M118143b = m118143b();
            if (c17757d5M118143b == null) {
                return;
            }
            a aVar = this.f129398g;
            if (aVar != null) {
                aVar.mo117660a(0.0f, f3, c17757d5M118143b);
            }
            if (this.f129398g != null) {
                this.f129393b.m118174e();
                this.f129398g.mo117665d(c17757d5M118143b);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118137a(float f3, float f4, float f5) {
        C17757d5 c17757d5;
        this.f129404m = 0;
        this.f129405n = f4;
        if (f4 >= f5) {
            m118136a(f5);
            return;
        }
        this.f129393b.m118163a(f4, f5);
        C17744cb c17744cb = this.f129395d;
        if (c17744cb != null) {
            c17744cb.m116628a(f4, f5);
        }
        a aVar = this.f129398g;
        if (aVar == null || (c17757d5 = this.f129399h) == null) {
            return;
        }
        aVar.mo117660a(f3, f5, c17757d5);
    }

    /* JADX INFO: renamed from: a */
    public void m118138a(C17757d5 c17757d5) {
        m118139a(c17757d5, false);
    }

    /* JADX INFO: renamed from: a */
    public void m118139a(C17757d5 c17757d5, boolean z2) {
        InstreamAdPlayer instreamAdPlayer;
        if (m118142a(1)) {
            this.f129405n = 0.0f;
            this.f129399h = c17757d5;
            this.f129393b.m118165a(c17757d5);
            this.f129395d = C17744cb.m116625a(c17757d5.getStatHolder());
            C18009r7 c18009r7 = this.f129396e;
            if (c18009r7 != null) {
                c18009r7.m117754a();
            }
            InstreamAdPlayer instreamAdPlayer2 = this.f129397f;
            if (instreamAdPlayer2 != null) {
                View view = instreamAdPlayer2.getView();
                this.f129395d.m116629a(view);
                if (!z2) {
                    this.f129396e = C18009r7.m117750a(c17757d5, 3, this.f129399h, view.getContext());
                }
            }
            this.f129393b.m118166a(this.f129396e);
            this.f129393b.m118167a(new C18091w7.a() { // from class: com.my.target.af
                @Override // com.p346my.target.C18091w7.a
                /* JADX INFO: renamed from: a */
                public final void mo116473a() {
                    this.f127870a.m118152h();
                }
            });
            VideoData videoData = (VideoData) c17757d5.getMediaData();
            if (videoData == null || (instreamAdPlayer = this.f129397f) == null) {
                return;
            }
            instreamAdPlayer.setVolume(this.f129402k);
            this.f129397f.playAdVideo(Uri.parse(videoData.getUrl()), videoData.getWidth(), videoData.getHeight());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118140a(InstreamAdPlayer instreamAdPlayer) {
        InstreamAdPlayer instreamAdPlayer2 = this.f129397f;
        if (instreamAdPlayer2 != null) {
            instreamAdPlayer2.setAdPlayerListener(null);
        }
        this.f129397f = instreamAdPlayer;
        if (instreamAdPlayer == null) {
            C17744cb c17744cb = this.f129395d;
            if (c17744cb != null) {
                c17744cb.m116629a((View) null);
            }
            this.f129393b.m118164a((Context) null);
            return;
        }
        View view = instreamAdPlayer.getView();
        C17744cb c17744cb2 = this.f129395d;
        if (c17744cb2 != null) {
            c17744cb2.m116629a(view);
        }
        instreamAdPlayer.setAdPlayerListener(this);
        this.f129393b.m118164a(view.getContext());
        C18009r7 c18009r7 = this.f129396e;
        if (c18009r7 != null) {
            c18009r7.m117758a(instreamAdPlayer.getView());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118141a(a aVar) {
        this.f129398g = aVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x0024  */
    /* JADX INFO: renamed from: a */
    public boolean m118142a(int i3) {
        StringBuilder sb;
        int i4 = this.f129400i;
        boolean z2 = false;
        if (i3 != i4) {
            switch (i3) {
                case 1:
                case 6:
                    z2 = true;
                    break;
                case 2:
                    if (i4 == 1 || i4 == 3) {
                        z2 = true;
                    }
                    break;
                case 3:
                    if (i4 == 1 || i4 == 2) {
                        z2 = true;
                    }
                    break;
                case 4:
                    if (i4 == 1 || i4 == 2 || i4 == 5) {
                        z2 = true;
                    }
                    break;
                case 5:
                    if (i4 == 1 || i4 == 2 || i4 == 3) {
                        z2 = true;
                    }
                    break;
            }
        }
        if (z2) {
            sb = new StringBuilder();
            sb.append("InstreamAdVideoController: state has been changed from ");
            sb.append(this.f129400i);
            sb.append(" to ");
            sb.append(i3);
            AbstractC17864ja.m117087a(sb.toString());
            this.f129400i = i3;
        } else {
            sb = new StringBuilder();
            sb.append("InstreamAdVideoController: wrong state transition from ");
            sb.append(this.f129400i);
            sb.append(" to ");
            sb.append(i3);
            AbstractC17864ja.m117087a(sb.toString());
        }
        return z2;
    }

    /* JADX INFO: renamed from: b */
    public C17757d5 m118143b() {
        C17757d5 c17757d5 = this.f129399h;
        this.f129399h = null;
        C17744cb c17744cb = this.f129395d;
        if (c17744cb != null) {
            c17744cb.m116626a();
            this.f129395d = null;
        }
        C18009r7 c18009r7 = this.f129396e;
        if (c18009r7 != null) {
            c18009r7.m117754a();
        }
        return c17757d5;
    }

    /* JADX INFO: renamed from: b */
    public void m118144b(float f3) {
        InstreamAdPlayer instreamAdPlayer = this.f129397f;
        if (instreamAdPlayer != null) {
            instreamAdPlayer.setVolume(f3);
        }
        this.f129402k = f3;
    }

    /* JADX INFO: renamed from: b */
    public void m118145b(int i3) {
        this.f129401j = i3;
    }

    /* JADX INFO: renamed from: b */
    public void m118146b(InstreamAdPlayer instreamAdPlayer) {
        VideoData videoData;
        InstreamAdPlayer instreamAdPlayer2 = this.f129397f;
        if (instreamAdPlayer2 != null) {
            instreamAdPlayer2.setAdPlayerListener(null);
            this.f129397f.stopAdVideo();
        }
        this.f129397f = instreamAdPlayer;
        C17744cb c17744cb = this.f129395d;
        if (instreamAdPlayer != null) {
            if (c17744cb != null) {
                c17744cb.m116629a(instreamAdPlayer.getView());
            }
            instreamAdPlayer.setAdPlayerListener(this);
            this.f129393b.m118164a(instreamAdPlayer.getView().getContext());
            C18009r7 c18009r7 = this.f129396e;
            if (c18009r7 != null) {
                c18009r7.m117758a(instreamAdPlayer.getView());
            }
        } else {
            if (c17744cb != null) {
                c17744cb.m116629a((View) null);
            }
            this.f129393b.m118164a((Context) null);
        }
        C17757d5 c17757d5 = this.f129399h;
        if (c17757d5 == null || (videoData = (VideoData) c17757d5.getMediaData()) == null || instreamAdPlayer == null) {
            return;
        }
        Uri uri = Uri.parse(videoData.getUrl());
        instreamAdPlayer.setVolume(this.f129402k);
        instreamAdPlayer.playAdVideo(uri, videoData.getWidth(), videoData.getHeight(), this.f129405n);
    }

    /* JADX INFO: renamed from: c */
    public void m118147c() {
        this.f129392a.close();
        InstreamAdPlayer instreamAdPlayer = this.f129397f;
        if (instreamAdPlayer != null) {
            instreamAdPlayer.destroy();
            this.f129397f = null;
        }
        m118143b();
    }

    /* JADX INFO: renamed from: d */
    public Context m118148d() {
        InstreamAdPlayer instreamAdPlayer = this.f129397f;
        if (instreamAdPlayer == null) {
            return null;
        }
        return instreamAdPlayer.getView().getContext();
    }

    /* JADX INFO: renamed from: e */
    public InstreamAdPlayer m118149e() {
        return this.f129397f;
    }

    /* JADX INFO: renamed from: f */
    public float m118150f() {
        return this.f129402k;
    }

    /* JADX INFO: renamed from: g */
    public void m118151g() {
        C17757d5 c17757d5;
        AbstractC17864ja.m117087a("InstreamAdVideoController: Video freeze more then " + this.f129401j + " seconds, stopping");
        InstreamAdPlayer instreamAdPlayer = this.f129397f;
        if (instreamAdPlayer != null) {
            instreamAdPlayer.stopAdVideo();
        }
        this.f129392a.m118365b(this.f129394c);
        this.f129393b.m118177h();
        a aVar = this.f129398g;
        if (aVar != null && (c17757d5 = this.f129399h) != null) {
            aVar.mo117662a(AndroidInitializeBoldSDK.MSG_TIMEOUT, c17757d5);
        }
        m118143b();
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ void m118152h() {
        InstreamAdPlayer instreamAdPlayer;
        C18009r7 c18009r7 = this.f129396e;
        if (c18009r7 == null || (instreamAdPlayer = this.f129397f) == null) {
            return;
        }
        c18009r7.m117759a(instreamAdPlayer.getView(), new C18009r7.b[0]);
        this.f129396e.m117764c();
    }

    /* JADX INFO: renamed from: j */
    public void m118153j() {
        InstreamAdPlayer instreamAdPlayer = this.f129397f;
        if (instreamAdPlayer != null) {
            instreamAdPlayer.pauseAdVideo();
        }
    }

    /* JADX INFO: renamed from: k */
    public void m118154k() {
        InstreamAdPlayer instreamAdPlayer = this.f129397f;
        if (instreamAdPlayer != null) {
            instreamAdPlayer.resumeAdVideo();
        }
    }

    /* JADX INFO: renamed from: l */
    public void m118155l() {
        InstreamAdPlayer instreamAdPlayer = this.f129397f;
        if (instreamAdPlayer != null) {
            instreamAdPlayer.stopAdVideo();
        }
        onAdVideoStopped();
    }

    /* JADX INFO: renamed from: m */
    public void m118156m() {
        C18009r7 c18009r7 = this.f129396e;
        if (c18009r7 != null) {
            c18009r7.m117756a(2);
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer.AdPlayerListener
    public void onAdVideoCompleted() {
        if (m118142a(4)) {
            m118135a();
            this.f129392a.m118365b(this.f129394c);
            C17757d5 c17757d5M118143b = m118143b();
            if (c17757d5M118143b != null) {
                float duration = c17757d5M118143b.getDuration();
                this.f129393b.m118163a(duration, duration);
                if (this.f129398g != null) {
                    this.f129393b.m118174e();
                    this.f129398g.mo117665d(c17757d5M118143b);
                }
            }
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer.AdPlayerListener
    public void onAdVideoError(String str) {
        a aVar;
        if (m118142a(6)) {
            InstreamAdPlayer instreamAdPlayer = this.f129397f;
            if (instreamAdPlayer != null) {
                instreamAdPlayer.stopAdVideo();
            }
            this.f129393b.m118176g();
            this.f129392a.m118365b(this.f129394c);
            C17757d5 c17757d5M118143b = m118143b();
            if (c17757d5M118143b == null || (aVar = this.f129398g) == null) {
                return;
            }
            aVar.mo117662a(str, c17757d5M118143b);
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer.AdPlayerListener
    public void onAdVideoPaused() {
        a aVar;
        if (m118142a(3)) {
            this.f129393b.m118175f();
            this.f129392a.m118365b(this.f129394c);
            C17757d5 c17757d5 = this.f129399h;
            if (c17757d5 == null || (aVar = this.f129398g) == null) {
                return;
            }
            aVar.mo117663b(c17757d5);
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer.AdPlayerListener
    public void onAdVideoResumed() {
        a aVar;
        if (m118142a(2)) {
            this.f129393b.m118178i();
            this.f129392a.m118363a(this.f129394c);
            C17757d5 c17757d5 = this.f129399h;
            if (c17757d5 == null || (aVar = this.f129398g) == null) {
                return;
            }
            aVar.mo117661a(c17757d5);
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer.AdPlayerListener
    public void onAdVideoStarted() {
        if (m118142a(2)) {
            this.f129392a.m118363a(this.f129394c);
            C17757d5 c17757d5 = this.f129399h;
            if (c17757d5 == null) {
                return;
            }
            a aVar = this.f129398g;
            if (aVar != null) {
                aVar.mo117664c(c17757d5);
            }
            InstreamAdPlayer instreamAdPlayer = this.f129397f;
            if (instreamAdPlayer == null) {
                return;
            }
            float adVideoDuration = instreamAdPlayer.getAdVideoDuration();
            this.f129393b.m118163a(0.0f, adVideoDuration);
            a aVar2 = this.f129398g;
            if (aVar2 != null) {
                aVar2.mo117660a(adVideoDuration, adVideoDuration, this.f129399h);
            }
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer.AdPlayerListener
    public void onAdVideoStopped() {
        a aVar;
        if (m118142a(5)) {
            this.f129393b.m118179j();
            this.f129392a.m118365b(this.f129394c);
            C17757d5 c17757d5M118143b = m118143b();
            if (c17757d5M118143b == null || (aVar = this.f129398g) == null) {
                return;
            }
            aVar.mo117666e(c17757d5M118143b);
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer.AdPlayerListener
    public void onVolumeChanged(float f3) {
        this.f129393b.m118170b(this.f129403l, f3);
        this.f129403l = f3;
    }
}
