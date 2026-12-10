package androidx.media;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Message;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.core.util.ObjectsCompat;

/* JADX INFO: loaded from: classes12.dex */
public class AudioFocusRequestCompat {

    /* JADX INFO: renamed from: f */
    static final AudioAttributesCompat f38617f = new AudioAttributesCompat.Builder().m31621c(1).m31619a();

    /* JADX INFO: renamed from: a */
    private final int f38618a;

    /* JADX INFO: renamed from: b */
    private final AudioManager.OnAudioFocusChangeListener f38619b;

    /* JADX INFO: renamed from: c */
    private final Handler f38620c;

    /* JADX INFO: renamed from: d */
    private final AudioAttributesCompat f38621d;

    /* JADX INFO: renamed from: e */
    private final boolean f38622e;

    /* JADX INFO: loaded from: classes8.dex */
    @RequiresApi
    private static class Api26Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static AudioFocusRequest m31637a(int i3, AudioAttributes audioAttributes, boolean z2, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler) {
            return new AudioFocusRequest.Builder(i3).setAudioAttributes(audioAttributes).setWillPauseWhenDucked(z2).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).build();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static final class Builder {
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static class OnAudioFocusChangeListenerHandlerCompat implements Handler.Callback, AudioManager.OnAudioFocusChangeListener {

        /* JADX INFO: renamed from: b */
        private final Handler f38623b;

        /* JADX INFO: renamed from: c */
        private final AudioManager.OnAudioFocusChangeListener f38624c;

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 2782386) {
                return false;
            }
            this.f38624c.onAudioFocusChange(message.arg1);
            return true;
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i3) {
            Handler handler = this.f38623b;
            handler.sendMessage(Message.obtain(handler, 2782386, i3, 0));
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioFocusRequestCompat)) {
            return false;
        }
        AudioFocusRequestCompat audioFocusRequestCompat = (AudioFocusRequestCompat) obj;
        return this.f38618a == audioFocusRequestCompat.f38618a && this.f38622e == audioFocusRequestCompat.f38622e && ObjectsCompat.m27654a(this.f38619b, audioFocusRequestCompat.f38619b) && ObjectsCompat.m27654a(this.f38620c, audioFocusRequestCompat.f38620c) && ObjectsCompat.m27654a(this.f38621d, audioFocusRequestCompat.f38621d);
    }

    public int hashCode() {
        return ObjectsCompat.m27655b(Integer.valueOf(this.f38618a), this.f38619b, this.f38620c, this.f38621d, Boolean.valueOf(this.f38622e));
    }
}
