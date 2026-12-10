package com.google.android.exoplayer2;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import androidx.media3.exoplayer.AbstractC2808g;
import androidx.media3.exoplayer.AbstractC2811h;
import androidx.media3.exoplayer.AbstractC2836i;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
final class AudioFocusManager {

    /* JADX INFO: renamed from: a */
    private final AudioManager f73313a;

    /* JADX INFO: renamed from: b */
    private final AudioFocusListener f73314b;

    /* JADX INFO: renamed from: c */
    private PlayerControl f73315c;

    /* JADX INFO: renamed from: d */
    private AudioAttributes f73316d;

    /* JADX INFO: renamed from: e */
    private int f73317e;

    /* JADX INFO: renamed from: f */
    private int f73318f;

    /* JADX INFO: renamed from: g */
    private float f73319g;

    /* JADX INFO: renamed from: h */
    private AudioFocusRequest f73320h;

    /* JADX INFO: renamed from: i */
    private boolean f73321i;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes12.dex */
    class AudioFocusListener implements AudioManager.OnAudioFocusChangeListener {

        /* JADX INFO: renamed from: b */
        private final Handler f73322b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AudioFocusManager f73323c;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void m67184b(int i3) {
            this.f73323c.m67174g(i3);
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i3) {
            this.f73322b.post(new Runnable() { // from class: com.google.android.exoplayer2.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f74297b.m67184b(i3);
                }
            });
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface PlayerCommand {
    }

    /* JADX INFO: loaded from: classes.dex */
    public interface PlayerControl {
        /* JADX INFO: renamed from: t */
        void mo67185t(float f3);

        /* JADX INFO: renamed from: u */
        void mo67186u(int i3);
    }

    /* JADX INFO: renamed from: a */
    private void m67169a() {
        this.f73313a.abandonAudioFocus(this.f73314b);
    }

    /* JADX INFO: renamed from: b */
    private void m67170b() {
        if (this.f73317e == 0) {
            return;
        }
        if (Util.f80617a >= 26) {
            m67171c();
        } else {
            m67169a();
        }
        m67178k(0);
    }

    /* JADX INFO: renamed from: c */
    private void m67171c() {
        AudioFocusRequest audioFocusRequest = this.f73320h;
        if (audioFocusRequest != null) {
            this.f73313a.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m67173e(int i3) {
        PlayerControl playerControl = this.f73315c;
        if (playerControl != null) {
            playerControl.mo67186u(i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m67174g(int i3) {
        if (i3 == -3 || i3 == -2) {
            if (i3 != -2 && !m67180n()) {
                m67178k(3);
                return;
            } else {
                m67173e(0);
                m67178k(2);
                return;
            }
        }
        if (i3 == -1) {
            m67173e(-1);
            m67170b();
        } else if (i3 == 1) {
            m67178k(1);
            m67173e(1);
        } else {
            Log.m73742i("AudioFocusManager", "Unknown focus change type: " + i3);
        }
    }

    /* JADX INFO: renamed from: h */
    private int m67175h() {
        if (this.f73317e == 1) {
            return 1;
        }
        if ((Util.f80617a >= 26 ? m67177j() : m67176i()) == 1) {
            m67178k(1);
            return 1;
        }
        m67178k(0);
        return -1;
    }

    /* JADX INFO: renamed from: i */
    private int m67176i() {
        return this.f73313a.requestAudioFocus(this.f73314b, Util.m74016c0(((AudioAttributes) Assertions.m73586e(this.f73316d)).f74610d), this.f73318f);
    }

    /* JADX INFO: renamed from: j */
    private int m67177j() {
        AudioFocusRequest.Builder builderM35050a;
        AudioFocusRequest audioFocusRequest = this.f73320h;
        if (audioFocusRequest == null || this.f73321i) {
            if (audioFocusRequest == null) {
                AbstractC2836i.m35367a();
                builderM35050a = AbstractC2808g.m35049a(this.f73318f);
            } else {
                AbstractC2836i.m35367a();
                builderM35050a = AbstractC2811h.m35050a(this.f73320h);
            }
            this.f73320h = builderM35050a.setAudioAttributes(((AudioAttributes) Assertions.m73586e(this.f73316d)).m68667b().f74614a).setWillPauseWhenDucked(m67180n()).setOnAudioFocusChangeListener(this.f73314b).build();
            this.f73321i = false;
        }
        return this.f73313a.requestAudioFocus(this.f73320h);
    }

    /* JADX INFO: renamed from: k */
    private void m67178k(int i3) {
        if (this.f73317e == i3) {
            return;
        }
        this.f73317e = i3;
        float f3 = i3 == 3 ? 0.2f : 1.0f;
        if (this.f73319g == f3) {
            return;
        }
        this.f73319g = f3;
        PlayerControl playerControl = this.f73315c;
        if (playerControl != null) {
            playerControl.mo67185t(f3);
        }
    }

    /* JADX INFO: renamed from: l */
    private boolean m67179l(int i3) {
        return i3 == 1 || this.f73318f != 1;
    }

    /* JADX INFO: renamed from: n */
    private boolean m67180n() {
        AudioAttributes audioAttributes = this.f73316d;
        return audioAttributes != null && audioAttributes.f74608b == 1;
    }

    /* JADX INFO: renamed from: f */
    public float m67181f() {
        return this.f73319g;
    }

    /* JADX INFO: renamed from: m */
    public int m67182m(boolean z2, int i3) {
        if (m67179l(i3)) {
            m67170b();
            return z2 ? 1 : -1;
        }
        if (z2) {
            return m67175h();
        }
        return -1;
    }
}
