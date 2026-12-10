package androidx.media3.exoplayer;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
final class AudioFocusManager {

    /* JADX INFO: renamed from: a */
    private final AudioManager f40369a;

    /* JADX INFO: renamed from: b */
    private final AudioFocusListener f40370b;

    /* JADX INFO: renamed from: c */
    private PlayerControl f40371c;

    /* JADX INFO: renamed from: d */
    private AudioAttributes f40372d;

    /* JADX INFO: renamed from: f */
    private int f40374f;

    /* JADX INFO: renamed from: h */
    private AudioFocusRequest f40376h;

    /* JADX INFO: renamed from: i */
    private boolean f40377i;

    /* JADX INFO: renamed from: g */
    private float f40375g = 1.0f;

    /* JADX INFO: renamed from: e */
    private int f40373e = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes5.dex */
    class AudioFocusListener implements AudioManager.OnAudioFocusChangeListener {

        /* JADX INFO: renamed from: b */
        private final Handler f40378b;

        public AudioFocusListener(Handler handler) {
            this.f40378b = handler;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void m33428b(int i3) {
            AudioFocusManager.this.m33416h(i3);
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i3) {
            this.f40378b.post(new Runnable() { // from class: androidx.media3.exoplayer.j
                @Override // java.lang.Runnable
                public final void run() {
                    this.f42100b.m33428b(i3);
                }
            });
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface PlayerCommand {
    }

    public interface PlayerControl {
        /* JADX INFO: renamed from: t */
        void mo33429t(float f3);

        /* JADX INFO: renamed from: u */
        void mo33430u(int i3);
    }

    public AudioFocusManager(Context context, Handler handler, PlayerControl playerControl) {
        this.f40369a = (AudioManager) Assertions.m32644e((AudioManager) context.getApplicationContext().getSystemService("audio"));
        this.f40371c = playerControl;
        this.f40370b = new AudioFocusListener(handler);
    }

    /* JADX INFO: renamed from: a */
    private void m33410a() {
        this.f40369a.abandonAudioFocus(this.f40370b);
    }

    /* JADX INFO: renamed from: b */
    private void m33411b() {
        if (this.f40373e == 0) {
            return;
        }
        if (Util.f39943a >= 26) {
            m33412c();
        } else {
            m33410a();
        }
        m33420n(0);
    }

    /* JADX INFO: renamed from: c */
    private void m33412c() {
        AudioFocusRequest audioFocusRequest = this.f40376h;
        if (audioFocusRequest != null) {
            this.f40369a.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    /* JADX INFO: renamed from: e */
    private static int m33414e(AudioAttributes audioAttributes) {
        if (audioAttributes == null) {
            return 0;
        }
        switch (audioAttributes.f38822d) {
            case 0:
                Log.m32767i("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                if (audioAttributes.f38820b == 1) {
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
                Log.m32767i("AudioFocusManager", "Unidentified audio usage: " + audioAttributes.f38822d);
                return 0;
            case 16:
                return Util.f39943a >= 19 ? 4 : 2;
        }
    }

    /* JADX INFO: renamed from: f */
    private void m33415f(int i3) {
        PlayerControl playerControl = this.f40371c;
        if (playerControl != null) {
            playerControl.mo33430u(i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m33416h(int i3) {
        if (i3 == -3 || i3 == -2) {
            if (i3 != -2 && !m33422q()) {
                m33420n(3);
                return;
            } else {
                m33415f(0);
                m33420n(2);
                return;
            }
        }
        if (i3 == -1) {
            m33415f(-1);
            m33411b();
        } else if (i3 == 1) {
            m33420n(1);
            m33415f(1);
        } else {
            Log.m32767i("AudioFocusManager", "Unknown focus change type: " + i3);
        }
    }

    /* JADX INFO: renamed from: j */
    private int m33417j() {
        if (this.f40373e == 1) {
            return 1;
        }
        if ((Util.f39943a >= 26 ? m33419l() : m33418k()) == 1) {
            m33420n(1);
            return 1;
        }
        m33420n(0);
        return -1;
    }

    /* JADX INFO: renamed from: k */
    private int m33418k() {
        return this.f40369a.requestAudioFocus(this.f40370b, Util.m32997h0(((AudioAttributes) Assertions.m32644e(this.f40372d)).f38822d), this.f40374f);
    }

    /* JADX INFO: renamed from: l */
    private int m33419l() {
        AudioFocusRequest.Builder builderM35050a;
        AudioFocusRequest audioFocusRequest = this.f40376h;
        if (audioFocusRequest == null || this.f40377i) {
            if (audioFocusRequest == null) {
                AbstractC2836i.m35367a();
                builderM35050a = AbstractC2808g.m35049a(this.f40374f);
            } else {
                AbstractC2836i.m35367a();
                builderM35050a = AbstractC2811h.m35050a(this.f40376h);
            }
            this.f40376h = builderM35050a.setAudioAttributes(((AudioAttributes) Assertions.m32644e(this.f40372d)).m31764b().f38826a).setWillPauseWhenDucked(m33422q()).setOnAudioFocusChangeListener(this.f40370b).build();
            this.f40377i = false;
        }
        return this.f40369a.requestAudioFocus(this.f40376h);
    }

    /* JADX INFO: renamed from: n */
    private void m33420n(int i3) {
        if (this.f40373e == i3) {
            return;
        }
        this.f40373e = i3;
        float f3 = i3 == 3 ? 0.2f : 1.0f;
        if (this.f40375g == f3) {
            return;
        }
        this.f40375g = f3;
        PlayerControl playerControl = this.f40371c;
        if (playerControl != null) {
            playerControl.mo33429t(f3);
        }
    }

    /* JADX INFO: renamed from: o */
    private boolean m33421o(int i3) {
        return i3 == 1 || this.f40374f != 1;
    }

    /* JADX INFO: renamed from: q */
    private boolean m33422q() {
        AudioAttributes audioAttributes = this.f40372d;
        return audioAttributes != null && audioAttributes.f38820b == 1;
    }

    /* JADX INFO: renamed from: g */
    public float m33423g() {
        return this.f40375g;
    }

    /* JADX INFO: renamed from: i */
    public void m33424i() {
        this.f40371c = null;
        m33411b();
    }

    /* JADX INFO: renamed from: m */
    public void m33425m(AudioAttributes audioAttributes) {
        if (Util.m32981c(this.f40372d, audioAttributes)) {
            return;
        }
        this.f40372d = audioAttributes;
        int iM33414e = m33414e(audioAttributes);
        this.f40374f = iM33414e;
        boolean z2 = true;
        if (iM33414e != 1 && iM33414e != 0) {
            z2 = false;
        }
        Assertions.m32641b(z2, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
    }

    /* JADX INFO: renamed from: p */
    public int m33426p(boolean z2, int i3) {
        if (m33421o(i3)) {
            m33411b();
            return z2 ? 1 : -1;
        }
        if (z2) {
            return m33417j();
        }
        return -1;
    }
}
