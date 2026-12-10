package androidx.media3.exoplayer.audio;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes9.dex */
@UnstableApi
public final class DefaultAudioOffloadSupportProvider implements DefaultAudioSink.AudioOffloadSupportProvider {

    /* JADX INFO: renamed from: a */
    private final Context f41302a;

    /* JADX INFO: renamed from: b */
    private Boolean f41303b;

    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    private static final class Api29 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static AudioOffloadSupport m34672a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z2) {
            return !AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes) ? AudioOffloadSupport.f41205d : new AudioOffloadSupport.Builder().m34551e(true).m34553g(z2).m34550d();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    private static final class Api31 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static AudioOffloadSupport m34673a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z2) {
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
            if (playbackOffloadSupport == 0) {
                return AudioOffloadSupport.f41205d;
            }
            return new AudioOffloadSupport.Builder().m34551e(true).m34552f(Util.f39943a > 32 && playbackOffloadSupport == 2).m34553g(z2).m34550d();
        }
    }

    public DefaultAudioOffloadSupportProvider(Context context) {
        this.f41302a = context;
    }

    /* JADX INFO: renamed from: b */
    private boolean m34670b(Context context) {
        AudioManager audioManager;
        Boolean bool = this.f41303b;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null || (audioManager = (AudioManager) context.getSystemService("audio")) == null) {
            this.f41303b = Boolean.FALSE;
        } else {
            String parameters = audioManager.getParameters("offloadVariableRateSupported");
            this.f41303b = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
        }
        return this.f41303b.booleanValue();
    }

    @Override // androidx.media3.exoplayer.audio.DefaultAudioSink.AudioOffloadSupportProvider
    /* JADX INFO: renamed from: a */
    public AudioOffloadSupport mo34671a(Format format, androidx.media3.common.AudioAttributes audioAttributes) {
        Assertions.m32644e(format);
        Assertions.m32644e(audioAttributes);
        int i3 = Util.f39943a;
        if (i3 < 29 || format.f38926B == -1) {
            return AudioOffloadSupport.f41205d;
        }
        boolean zM34670b = m34670b(this.f41302a);
        int iM32118f = MimeTypes.m32118f((String) Assertions.m32644e(format.f38947n), format.f38944k);
        if (iM32118f == 0 || i3 < Util.m32935G(iM32118f)) {
            return AudioOffloadSupport.f41205d;
        }
        int iM32939I = Util.m32939I(format.f38925A);
        if (iM32939I == 0) {
            return AudioOffloadSupport.f41205d;
        }
        try {
            AudioFormat audioFormatM32937H = Util.m32937H(format.f38926B, iM32939I, iM32118f);
            return i3 >= 31 ? Api31.m34673a(audioFormatM32937H, audioAttributes.m31764b().f38826a, zM34670b) : Api29.m34672a(audioFormatM32937H, audioAttributes.m31764b().f38826a, zM34670b);
        } catch (IllegalArgumentException unused) {
            return AudioOffloadSupport.f41205d;
        }
    }
}
