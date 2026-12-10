package androidx.media;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes10.dex */
public final class AudioManagerCompat {

    @RequiresApi
    private static class Api21Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static boolean m31638a(AudioManager audioManager) {
            return audioManager.isVolumeFixed();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    private static class Api26Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static int m31639a(AudioManager audioManager, AudioFocusRequest audioFocusRequest) {
            return audioManager.abandonAudioFocusRequest(audioFocusRequest);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static int m31640b(AudioManager audioManager, AudioFocusRequest audioFocusRequest) {
            return audioManager.requestAudioFocus(audioFocusRequest);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @RequiresApi
    private static class Api28Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static int m31641a(AudioManager audioManager, int i3) {
            return audioManager.getStreamMinVolume(i3);
        }
    }
}
