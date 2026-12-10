package com.p346my.target;

import android.content.Context;
import android.net.Uri;
import com.p346my.target.common.models.AudioData;
import com.p346my.target.instreamads.InstreamAudioAdPlayer;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;
import java.util.Stack;

/* JADX INFO: renamed from: com.my.target.p2 */
/* JADX INFO: loaded from: classes11.dex */
public class C17971p2 {

    /* JADX INFO: renamed from: g */
    public InstreamAudioAdPlayer f128792g;

    /* JADX INFO: renamed from: h */
    public b f128793h;

    /* JADX INFO: renamed from: i */
    public C17757d5 f128794i;

    /* JADX INFO: renamed from: j */
    public int f128795j;

    /* JADX INFO: renamed from: k */
    public float f128796k;

    /* JADX INFO: renamed from: m */
    public boolean f128798m;

    /* JADX INFO: renamed from: f */
    public float f128791f = 1.0f;

    /* JADX INFO: renamed from: l */
    public int f128797l = 10;

    /* JADX INFO: renamed from: n */
    public int f128799n = 0;

    /* JADX INFO: renamed from: a */
    public final a f128786a = new a();

    /* JADX INFO: renamed from: b */
    public final C18124y8 f128787b = C18124y8.m118361a(200);

    /* JADX INFO: renamed from: c */
    public final c f128788c = new c();

    /* JADX INFO: renamed from: d */
    public final Stack f128789d = new Stack();

    /* JADX INFO: renamed from: e */
    public final C18091w7 f128790e = C18091w7.m118162b();

    /* JADX INFO: renamed from: com.my.target.p2$a */
    /* JADX INFO: loaded from: classes4.dex */
    public class a implements InstreamAudioAdPlayer.AdPlayerListener {

        /* JADX INFO: renamed from: a */
        public float f128800a = 1.0f;

        public a() {
        }

        @Override // com.my.target.instreamads.InstreamAudioAdPlayer.AdPlayerListener
        public void onAdAudioCompleted() {
            C17971p2 c17971p2 = C17971p2.this;
            if (c17971p2.f128799n != 2) {
                if (c17971p2.f128794i != null && c17971p2.f128793h != null) {
                    c17971p2.m117570a();
                    C17971p2 c17971p3 = C17971p2.this;
                    C17757d5 c17757d5 = c17971p3.f128794i;
                    c17971p3.f128794i = null;
                    if (c17757d5 != null) {
                        float duration = c17757d5.getDuration();
                        C17971p2.this.f128790e.m118163a(duration, duration);
                        C17971p2.this.f128790e.m118174e();
                        C17971p2.this.f128793h.mo117589a(c17757d5);
                    }
                }
                C17971p2.this.f128799n = 2;
            }
            C17971p2 c17971p4 = C17971p2.this;
            c17971p4.f128787b.m118365b(c17971p4.f128788c);
        }

        @Override // com.my.target.instreamads.InstreamAudioAdPlayer.AdPlayerListener
        public void onAdAudioError(String str) {
            b bVar;
            InstreamAudioAdPlayer instreamAudioAdPlayer = C17971p2.this.f128792g;
            if (instreamAudioAdPlayer != null) {
                instreamAudioAdPlayer.stopAdAudio();
            }
            C17971p2 c17971p2 = C17971p2.this;
            C17757d5 c17757d5 = c17971p2.f128794i;
            if (c17757d5 != null && (bVar = c17971p2.f128793h) != null) {
                bVar.mo117590a(str, c17757d5);
            }
            C17971p2.this.f128790e.m118176g();
            C17971p2 c17971p3 = C17971p2.this;
            c17971p3.f128787b.m118365b(c17971p3.f128788c);
        }

        @Override // com.my.target.instreamads.InstreamAudioAdPlayer.AdPlayerListener
        public void onAdAudioPaused() {
            Context contextM117581d = C17971p2.this.m117581d();
            C17971p2 c17971p2 = C17971p2.this;
            if (c17971p2.f128794i != null && contextM117581d != null) {
                c17971p2.f128790e.m118175f();
            }
            C17971p2 c17971p3 = C17971p2.this;
            c17971p3.f128787b.m118365b(c17971p3.f128788c);
        }

        @Override // com.my.target.instreamads.InstreamAudioAdPlayer.AdPlayerListener
        public void onAdAudioResumed() {
            Context contextM117581d = C17971p2.this.m117581d();
            C17971p2 c17971p2 = C17971p2.this;
            if (c17971p2.f128794i != null && contextM117581d != null) {
                c17971p2.f128790e.m118178i();
            }
            C17971p2 c17971p3 = C17971p2.this;
            c17971p3.f128787b.m118363a(c17971p3.f128788c);
        }

        @Override // com.my.target.instreamads.InstreamAudioAdPlayer.AdPlayerListener
        public void onAdAudioStarted() {
            InstreamAudioAdPlayer instreamAudioAdPlayer;
            C17971p2 c17971p2 = C17971p2.this;
            c17971p2.f128799n = 1;
            if (!c17971p2.f128798m && (instreamAudioAdPlayer = c17971p2.f128792g) != null) {
                c17971p2.m117578b(instreamAudioAdPlayer.getAdAudioDuration());
            }
            C17971p2 c17971p3 = C17971p2.this;
            c17971p3.f128787b.m118363a(c17971p3.f128788c);
        }

        @Override // com.my.target.instreamads.InstreamAudioAdPlayer.AdPlayerListener
        public void onAdAudioStopped() {
            C17971p2 c17971p2 = C17971p2.this;
            if (c17971p2.f128799n == 1) {
                if (c17971p2.f128794i != null && c17971p2.f128793h != null) {
                    c17971p2.f128790e.m118179j();
                    C17971p2 c17971p3 = C17971p2.this;
                    c17971p3.f128793h.mo117591b(c17971p3.f128794i);
                }
                C17971p2.this.f128799n = 0;
            }
            C17971p2 c17971p4 = C17971p2.this;
            c17971p4.f128787b.m118365b(c17971p4.f128788c);
        }

        @Override // com.my.target.instreamads.InstreamAudioAdPlayer.AdPlayerListener
        public void onVolumeChanged(float f3) {
            C18091w7 c18091w7;
            boolean z2;
            float f4 = this.f128800a;
            if (f3 == f4) {
                return;
            }
            if (f4 <= 0.0f || f3 > 0.0f) {
                if (f4 != 0.0f || f3 <= 0.0f || C17971p2.this.m117581d() == null) {
                    return;
                }
                C17971p2 c17971p2 = C17971p2.this;
                if (c17971p2.f128794i == null) {
                    return;
                }
                c18091w7 = c17971p2.f128790e;
                z2 = true;
            } else {
                if (C17971p2.this.m117581d() == null) {
                    return;
                }
                C17971p2 c17971p3 = C17971p2.this;
                if (c17971p3.f128794i == null) {
                    return;
                }
                c18091w7 = c17971p3.f128790e;
                z2 = false;
            }
            c18091w7.m118171b(z2);
            this.f128800a = f3;
            C17971p2.this.f128791f = f3;
        }
    }

    /* JADX INFO: renamed from: com.my.target.p2$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo117588a(float f3, float f4, C17757d5 c17757d5);

        /* JADX INFO: renamed from: a */
        void mo117589a(C17757d5 c17757d5);

        /* JADX INFO: renamed from: a */
        void mo117590a(String str, C17757d5 c17757d5);

        /* JADX INFO: renamed from: b */
        void mo117591b(C17757d5 c17757d5);

        /* JADX INFO: renamed from: c */
        void mo117592c(C17757d5 c17757d5);
    }

    /* JADX INFO: renamed from: com.my.target.p2$c */
    /* JADX INFO: loaded from: classes7.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C17971p2.this.m117570a();
        }
    }

    /* JADX INFO: renamed from: h */
    public static C17971p2 m117569h() {
        return new C17971p2();
    }

    /* JADX INFO: renamed from: a */
    public void m117570a() {
        float adAudioDuration;
        float adAudioPosition;
        float f3;
        InstreamAudioAdPlayer instreamAudioAdPlayer;
        C17757d5 c17757d5 = this.f128794i;
        float duration = c17757d5 != null ? c17757d5.getDuration() : 0.0f;
        if (this.f128794i == null) {
            this.f128787b.m118365b(this.f128788c);
            return;
        }
        if (this.f128799n != 1 || (instreamAudioAdPlayer = this.f128792g) == null) {
            adAudioDuration = 0.0f;
            adAudioPosition = 0.0f;
            f3 = 0.0f;
        } else {
            adAudioDuration = instreamAudioAdPlayer.getAdAudioDuration();
            adAudioPosition = this.f128792g.getAdAudioPosition();
            f3 = duration - adAudioPosition;
        }
        if (this.f128799n != 1 || this.f128796k == adAudioPosition || adAudioDuration <= 0.0f) {
            this.f128795j++;
        } else {
            m117572a(f3, adAudioPosition, duration);
        }
        if (this.f128795j >= (this.f128797l * 1000) / 200) {
            m117584g();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m117571a(float f3) {
        C17757d5 c17757d5;
        this.f128790e.m118163a(f3, f3);
        b bVar = this.f128793h;
        if (bVar != null && (c17757d5 = this.f128794i) != null) {
            bVar.mo117588a(0.0f, f3, c17757d5);
        }
        m117577b();
    }

    /* JADX INFO: renamed from: a */
    public final void m117572a(float f3, float f4, float f5) {
        C17757d5 c17757d5;
        this.f128795j = 0;
        this.f128796k = f4;
        if (f4 >= f5) {
            m117571a(f5);
            return;
        }
        this.f128790e.m118163a(f4, f5);
        b bVar = this.f128793h;
        if (bVar == null || (c17757d5 = this.f128794i) == null) {
            return;
        }
        bVar.mo117588a(f3, f5, c17757d5);
    }

    /* JADX INFO: renamed from: a */
    public void m117573a(int i3) {
        this.f128797l = i3;
    }

    /* JADX INFO: renamed from: a */
    public void m117574a(C17757d5 c17757d5) {
        this.f128794i = c17757d5;
        this.f128790e.m118165a(c17757d5);
        this.f128798m = false;
        c17757d5.getStatHolder().m116692b(this.f128789d);
        AudioData audioData = (AudioData) c17757d5.getMediaData();
        if (audioData == null) {
            return;
        }
        Uri uri = Uri.parse(audioData.getUrl());
        InstreamAudioAdPlayer instreamAudioAdPlayer = this.f128792g;
        if (instreamAudioAdPlayer != null) {
            instreamAudioAdPlayer.setVolume(this.f128791f);
            this.f128792g.playAdAudio(uri);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m117575a(InstreamAudioAdPlayer instreamAudioAdPlayer) {
        InstreamAudioAdPlayer instreamAudioAdPlayer2 = this.f128792g;
        if (instreamAudioAdPlayer2 != null) {
            instreamAudioAdPlayer2.setAdPlayerListener(null);
        }
        this.f128792g = instreamAudioAdPlayer;
        if (instreamAudioAdPlayer == null) {
            this.f128790e.m118164a((Context) null);
        } else {
            instreamAudioAdPlayer.setAdPlayerListener(this.f128786a);
            this.f128790e.m118164a(instreamAudioAdPlayer.getCurrentContext());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m117576a(b bVar) {
        this.f128793h = bVar;
    }

    /* JADX INFO: renamed from: b */
    public final void m117577b() {
        this.f128787b.m118365b(this.f128788c);
        if (this.f128799n != 2) {
            this.f128799n = 2;
            InstreamAudioAdPlayer instreamAudioAdPlayer = this.f128792g;
            if (instreamAudioAdPlayer != null) {
                instreamAudioAdPlayer.stopAdAudio();
            }
            if (this.f128794i == null || this.f128793h == null) {
                return;
            }
            this.f128790e.m118174e();
            C17757d5 c17757d5 = this.f128794i;
            this.f128794i = null;
            this.f128793h.mo117589a(c17757d5);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m117578b(float f3) {
        C17757d5 c17757d5;
        b bVar;
        C17757d5 c17757d6 = this.f128794i;
        if (c17757d6 != null && (bVar = this.f128793h) != null) {
            bVar.mo117592c(c17757d6);
        }
        b bVar2 = this.f128793h;
        if (bVar2 != null && (c17757d5 = this.f128794i) != null) {
            bVar2.mo117588a(0.0f, f3, c17757d5);
        }
        this.f128790e.m118163a(0.0f, f3);
        this.f128798m = true;
    }

    /* JADX INFO: renamed from: c */
    public void m117579c() {
        this.f128787b.close();
        InstreamAudioAdPlayer instreamAudioAdPlayer = this.f128792g;
        if (instreamAudioAdPlayer != null) {
            instreamAudioAdPlayer.destroy();
        }
        this.f128792g = null;
    }

    /* JADX INFO: renamed from: c */
    public void m117580c(float f3) {
        InstreamAudioAdPlayer instreamAudioAdPlayer = this.f128792g;
        if (instreamAudioAdPlayer != null) {
            instreamAudioAdPlayer.setVolume(f3);
        }
        this.f128791f = f3;
    }

    /* JADX INFO: renamed from: d */
    public Context m117581d() {
        InstreamAudioAdPlayer instreamAudioAdPlayer = this.f128792g;
        if (instreamAudioAdPlayer == null) {
            return null;
        }
        return instreamAudioAdPlayer.getCurrentContext();
    }

    /* JADX INFO: renamed from: e */
    public InstreamAudioAdPlayer m117582e() {
        return this.f128792g;
    }

    /* JADX INFO: renamed from: f */
    public float m117583f() {
        return this.f128791f;
    }

    /* JADX INFO: renamed from: g */
    public final void m117584g() {
        C17757d5 c17757d5;
        AbstractC17864ja.m117087a("InstreamAdAudioController: Video freeze more then " + this.f128797l + " seconds, stopping");
        InstreamAudioAdPlayer instreamAudioAdPlayer = this.f128792g;
        if (instreamAudioAdPlayer != null) {
            instreamAudioAdPlayer.stopAdAudio();
        }
        this.f128787b.m118365b(this.f128788c);
        this.f128790e.m118177h();
        b bVar = this.f128793h;
        if (bVar == null || (c17757d5 = this.f128794i) == null) {
            return;
        }
        bVar.mo117590a(AndroidInitializeBoldSDK.MSG_TIMEOUT, c17757d5);
    }

    /* JADX INFO: renamed from: i */
    public void m117585i() {
        InstreamAudioAdPlayer instreamAudioAdPlayer = this.f128792g;
        if (instreamAudioAdPlayer != null) {
            instreamAudioAdPlayer.pauseAdAudio();
        }
    }

    /* JADX INFO: renamed from: j */
    public void m117586j() {
        InstreamAudioAdPlayer instreamAudioAdPlayer = this.f128792g;
        if (instreamAudioAdPlayer != null) {
            instreamAudioAdPlayer.resumeAdAudio();
        }
    }

    /* JADX INFO: renamed from: k */
    public void m117587k() {
        if (this.f128799n == 1) {
            if (this.f128794i != null && this.f128793h != null) {
                this.f128790e.m118179j();
                this.f128793h.mo117591b(this.f128794i);
            }
            this.f128799n = 0;
        }
        InstreamAudioAdPlayer instreamAudioAdPlayer = this.f128792g;
        if (instreamAudioAdPlayer != null) {
            instreamAudioAdPlayer.stopAdAudio();
        }
    }
}
