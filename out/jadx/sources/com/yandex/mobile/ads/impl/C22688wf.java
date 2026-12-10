package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import androidx.annotation.Nullable;
import androidx.media3.exoplayer.AbstractC2808g;
import androidx.media3.exoplayer.AbstractC2811h;
import androidx.media3.exoplayer.AbstractC2836i;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wf */
/* JADX INFO: loaded from: classes6.dex */
final class C22688wf {

    /* JADX INFO: renamed from: a */
    private final AudioManager f160499a;

    /* JADX INFO: renamed from: b */
    private final a f160500b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private b f160501c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private C22443sf f160502d;

    /* JADX INFO: renamed from: f */
    private int f160504f;

    /* JADX INFO: renamed from: h */
    private AudioFocusRequest f160506h;

    /* JADX INFO: renamed from: g */
    private float f160505g = 1.0f;

    /* JADX INFO: renamed from: e */
    private int f160503e = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wf$a */
    /* JADX INFO: loaded from: classes3.dex */
    class a implements AudioManager.OnAudioFocusChangeListener {

        /* JADX INFO: renamed from: a */
        private final Handler f160507a;

        public a(Handler handler) {
            this.f160507a = handler;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m142408a(int i3) {
            C22443sf c22443sf;
            C22688wf c22688wf = C22688wf.this;
            if (i3 == -3 || i3 == -2) {
                if (i3 != -2 && ((c22443sf = c22688wf.f160502d) == null || c22443sf.f158334b != 1)) {
                    c22688wf.m142400a(3);
                    return;
                }
                b bVar = c22688wf.f160501c;
                if (bVar != null) {
                    ((y20.SurfaceHolderCallbackC22805b) bVar).m143058a(0);
                }
                c22688wf.m142400a(2);
                return;
            }
            if (i3 == -1) {
                b bVar2 = c22688wf.f160501c;
                if (bVar2 != null) {
                    ((y20.SurfaceHolderCallbackC22805b) bVar2).m143058a(-1);
                }
                c22688wf.m142399a();
                return;
            }
            if (i3 != 1) {
                c22688wf.getClass();
                oo0.m139506d("AudioFocusManager", "Unknown focus change type: " + i3);
                return;
            }
            c22688wf.m142400a(1);
            b bVar3 = c22688wf.f160501c;
            if (bVar3 != null) {
                ((y20.SurfaceHolderCallbackC22805b) bVar3).m143058a(1);
            }
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public final void onAudioFocusChange(final int i3) {
            this.f160507a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.lw2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f155244b.m142408a(i3);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wf$b */
    /* JADX INFO: loaded from: classes4.dex */
    public interface b {
    }

    public C22688wf(Context context, Handler handler, b bVar) {
        this.f160499a = (AudioManager) C21988le.m138527a((AudioManager) context.getApplicationContext().getSystemService("audio"));
        this.f160501c = bVar;
        this.f160500b = new a(handler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m142399a() {
        if (this.f160503e == 0) {
            return;
        }
        if (u12.f159069a >= 26) {
            AudioFocusRequest audioFocusRequest = this.f160506h;
            if (audioFocusRequest != null) {
                this.f160499a.abandonAudioFocusRequest(audioFocusRequest);
            }
        } else {
            this.f160499a.abandonAudioFocus(this.f160500b);
        }
        m142400a(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m142400a(int i3) {
        if (this.f160503e == i3) {
            return;
        }
        this.f160503e = i3;
        float f3 = i3 == 3 ? 0.2f : 1.0f;
        if (this.f160505g == f3) {
            return;
        }
        this.f160505g = f3;
        b bVar = this.f160501c;
        if (bVar != null) {
            ((y20.SurfaceHolderCallbackC22805b) bVar).m143071e();
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m142404a(boolean z2, int i3) {
        int iRequestAudioFocus;
        AudioFocusRequest.Builder builderM35050a;
        if (i3 == 1 || this.f160504f != 1) {
            m142399a();
            return z2 ? 1 : -1;
        }
        if (!z2) {
            return -1;
        }
        if (this.f160503e != 1) {
            if (u12.f159069a >= 26) {
                AudioFocusRequest audioFocusRequest = this.f160506h;
                if (audioFocusRequest == null) {
                    if (audioFocusRequest == null) {
                        AbstractC2836i.m35367a();
                        builderM35050a = AbstractC2808g.m35049a(this.f160504f);
                    } else {
                        AbstractC2836i.m35367a();
                        builderM35050a = AbstractC2811h.m35050a(this.f160506h);
                    }
                    C22443sf c22443sf = this.f160502d;
                    boolean z3 = c22443sf != null && c22443sf.f158334b == 1;
                    c22443sf.getClass();
                    this.f160506h = builderM35050a.setAudioAttributes(c22443sf.m140710a().f158340a).setWillPauseWhenDucked(z3).setOnAudioFocusChangeListener(this.f160500b).build();
                }
                iRequestAudioFocus = this.f160499a.requestAudioFocus(this.f160506h);
            } else {
                AudioManager audioManager = this.f160499a;
                a aVar = this.f160500b;
                C22443sf c22443sf2 = this.f160502d;
                c22443sf2.getClass();
                iRequestAudioFocus = audioManager.requestAudioFocus(aVar, u12.m141315c(c22443sf2.f158336d), this.f160504f);
            }
            if (iRequestAudioFocus != 1) {
                m142400a(0);
                return -1;
            }
            m142400a(1);
        }
        return 1;
    }

    /* JADX INFO: renamed from: b */
    public final float m142405b() {
        return this.f160505g;
    }

    /* JADX INFO: renamed from: c */
    public final void m142406c() {
        this.f160501c = null;
        m142399a();
    }

    /* JADX INFO: renamed from: d */
    public final void m142407d() {
        if (u12.m141302a(this.f160502d, (Object) null)) {
            return;
        }
        this.f160502d = null;
        this.f160504f = 0;
    }
}
