package com.applovin.impl;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import androidx.media3.exoplayer.AbstractC2808g;
import androidx.media3.exoplayer.AbstractC2811h;
import androidx.media3.exoplayer.AbstractC2836i;

/* JADX INFO: renamed from: com.applovin.impl.o1 */
/* JADX INFO: loaded from: classes14.dex */
final class C4780o1 {

    /* JADX INFO: renamed from: a */
    private final AudioManager f57049a;

    /* JADX INFO: renamed from: b */
    private final a f57050b;

    /* JADX INFO: renamed from: c */
    private b f57051c;

    /* JADX INFO: renamed from: d */
    private C4568l1 f57052d;

    /* JADX INFO: renamed from: f */
    private int f57054f;

    /* JADX INFO: renamed from: h */
    private AudioFocusRequest f57056h;

    /* JADX INFO: renamed from: i */
    private boolean f57057i;

    /* JADX INFO: renamed from: g */
    private float f57055g = 1.0f;

    /* JADX INFO: renamed from: e */
    private int f57053e = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.applovin.impl.o1$a */
    /* JADX INFO: loaded from: classes11.dex */
    class a implements AudioManager.OnAudioFocusChangeListener {

        /* JADX INFO: renamed from: a */
        private final Handler f57058a;

        public a(Handler handler) {
            this.f57058a = handler;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m50355a(int i3) {
            C4780o1.this.m50343b(i3);
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i3) {
            this.f57058a.post(new Runnable() { // from class: com.applovin.impl.j00
                @Override // java.lang.Runnable
                public final void run() {
                    this.f55339b.m50355a(i3);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.o1$b */
    public interface b {
        /* JADX INFO: renamed from: b */
        void mo46948b(float f3);

        /* JADX INFO: renamed from: f */
        void mo46962f(int i3);
    }

    public C4780o1(Context context, Handler handler, b bVar) {
        this.f57049a = (AudioManager) AbstractC4198b1.m46363a((AudioManager) context.getApplicationContext().getSystemService("audio"));
        this.f57051c = bVar;
        this.f57050b = new a(handler);
    }

    /* JADX INFO: renamed from: a */
    private static int m50338a(C4568l1 c4568l1) {
        if (c4568l1 == null) {
            return 0;
        }
        switch (c4568l1.f55946c) {
            case 0:
                AbstractC4791oc.m50452d("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                return 1;
            case 1:
            case 14:
                return 1;
            case 2:
            case 4:
                return 2;
            case 3:
                return 0;
            case 11:
                if (c4568l1.f55944a == 1) {
                    return 2;
                }
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 12:
            case 13:
                return 3;
            case 15:
            default:
                AbstractC4791oc.m50452d("AudioFocusManager", "Unidentified audio usage: " + c4568l1.f55946c);
                return 0;
            case 16:
                return AbstractC5288xp.f60487a >= 19 ? 4 : 2;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m50339a() {
        this.f57049a.abandonAudioFocus(this.f57050b);
    }

    /* JADX INFO: renamed from: a */
    private void m50340a(int i3) {
        b bVar = this.f57051c;
        if (bVar != null) {
            bVar.mo46962f(i3);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m50342b() {
        if (this.f57053e == 0) {
            return;
        }
        if (AbstractC5288xp.f60487a >= 26) {
            m50344c();
        } else {
            m50339a();
        }
        m50345c(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m50343b(int i3) {
        if (i3 == -3 || i3 == -2) {
            if (i3 != -2 && !m50350i()) {
                m50345c(3);
                return;
            } else {
                m50340a(0);
                m50345c(2);
                return;
            }
        }
        if (i3 == -1) {
            m50340a(-1);
            m50342b();
        } else if (i3 == 1) {
            m50345c(1);
            m50340a(1);
        } else {
            AbstractC4791oc.m50452d("AudioFocusManager", "Unknown focus change type: " + i3);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m50344c() {
        AudioFocusRequest audioFocusRequest = this.f57056h;
        if (audioFocusRequest != null) {
            this.f57049a.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m50345c(int i3) {
        if (this.f57053e == i3) {
            return;
        }
        this.f57053e = i3;
        float f3 = i3 == 3 ? 0.2f : 1.0f;
        if (this.f57055g == f3) {
            return;
        }
        this.f57055g = f3;
        b bVar = this.f57051c;
        if (bVar != null) {
            bVar.mo46948b(f3);
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m50346d(int i3) {
        return i3 == 1 || this.f57054f != 1;
    }

    /* JADX INFO: renamed from: f */
    private int m50347f() {
        if (this.f57053e == 1) {
            return 1;
        }
        if ((AbstractC5288xp.f60487a >= 26 ? m50349h() : m50348g()) == 1) {
            m50345c(1);
            return 1;
        }
        m50345c(0);
        return -1;
    }

    /* JADX INFO: renamed from: g */
    private int m50348g() {
        return this.f57049a.requestAudioFocus(this.f57050b, AbstractC5288xp.m53988e(((C4568l1) AbstractC4198b1.m46363a(this.f57052d)).f55946c), this.f57054f);
    }

    /* JADX INFO: renamed from: h */
    private int m50349h() {
        AudioFocusRequest.Builder builderM35050a;
        AudioFocusRequest audioFocusRequest = this.f57056h;
        if (audioFocusRequest == null || this.f57057i) {
            if (audioFocusRequest == null) {
                AbstractC2836i.m35367a();
                builderM35050a = AbstractC2808g.m35049a(this.f57054f);
            } else {
                AbstractC2836i.m35367a();
                builderM35050a = AbstractC2811h.m35050a(this.f57056h);
            }
            this.f57056h = builderM35050a.setAudioAttributes(((C4568l1) AbstractC4198b1.m46363a(this.f57052d)).m49359a()).setWillPauseWhenDucked(m50350i()).setOnAudioFocusChangeListener(this.f57050b).build();
            this.f57057i = false;
        }
        return this.f57049a.requestAudioFocus(this.f57056h);
    }

    /* JADX INFO: renamed from: i */
    private boolean m50350i() {
        C4568l1 c4568l1 = this.f57052d;
        return c4568l1 != null && c4568l1.f55944a == 1;
    }

    /* JADX INFO: renamed from: a */
    public int m50351a(boolean z2, int i3) {
        if (m50346d(i3)) {
            m50342b();
            return z2 ? 1 : -1;
        }
        if (z2) {
            return m50347f();
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public void m50352b(C4568l1 c4568l1) {
        if (AbstractC5288xp.m53949a(this.f57052d, c4568l1)) {
            return;
        }
        this.f57052d = c4568l1;
        int iM50338a = m50338a(c4568l1);
        this.f57054f = iM50338a;
        boolean z2 = true;
        if (iM50338a != 1 && iM50338a != 0) {
            z2 = false;
        }
        AbstractC4198b1.m46367a(z2, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
    }

    /* JADX INFO: renamed from: d */
    public float m50353d() {
        return this.f57055g;
    }

    /* JADX INFO: renamed from: e */
    public void m50354e() {
        this.f57051c = null;
        m50342b();
    }
}
