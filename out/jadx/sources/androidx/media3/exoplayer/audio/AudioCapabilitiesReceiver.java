package androidx.media3.exoplayer.audio;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Handler;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public final class AudioCapabilitiesReceiver {

    /* JADX INFO: renamed from: a */
    private final Context f41192a;

    /* JADX INFO: renamed from: b */
    private final Listener f41193b;

    /* JADX INFO: renamed from: c */
    private final Handler f41194c;

    /* JADX INFO: renamed from: d */
    private final AudioDeviceCallbackV23 f41195d;

    /* JADX INFO: renamed from: e */
    private final BroadcastReceiver f41196e;

    /* JADX INFO: renamed from: f */
    private final ExternalSurroundSoundSettingObserver f41197f;

    /* JADX INFO: renamed from: g */
    AudioCapabilities f41198g;

    /* JADX INFO: renamed from: h */
    private boolean f41199h;

    /* JADX INFO: loaded from: classes5.dex */
    @RequiresApi
    private static final class Api23 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m34542a(Context context, AudioDeviceCallback audioDeviceCallback, Handler handler) {
            ((AudioManager) Assertions.m32644e((AudioManager) context.getSystemService("audio"))).registerAudioDeviceCallback(audioDeviceCallback, handler);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        public static void m34543b(Context context, AudioDeviceCallback audioDeviceCallback) {
            ((AudioManager) Assertions.m32644e((AudioManager) context.getSystemService("audio"))).unregisterAudioDeviceCallback(audioDeviceCallback);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @RequiresApi
    private final class AudioDeviceCallbackV23 extends AudioDeviceCallback {
        private AudioDeviceCallbackV23() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            AudioCapabilitiesReceiver audioCapabilitiesReceiver = AudioCapabilitiesReceiver.this;
            audioCapabilitiesReceiver.m34539c(AudioCapabilities.m34525c(audioCapabilitiesReceiver.f41192a));
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            AudioCapabilitiesReceiver audioCapabilitiesReceiver = AudioCapabilitiesReceiver.this;
            audioCapabilitiesReceiver.m34539c(AudioCapabilities.m34525c(audioCapabilitiesReceiver.f41192a));
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private final class ExternalSurroundSoundSettingObserver extends ContentObserver {

        /* JADX INFO: renamed from: a */
        private final ContentResolver f41201a;

        /* JADX INFO: renamed from: b */
        private final Uri f41202b;

        public ExternalSurroundSoundSettingObserver(Handler handler, ContentResolver contentResolver, Uri uri) {
            super(handler);
            this.f41201a = contentResolver;
            this.f41202b = uri;
        }

        /* JADX INFO: renamed from: a */
        public void m34544a() {
            this.f41201a.registerContentObserver(this.f41202b, false, this);
        }

        /* JADX INFO: renamed from: b */
        public void m34545b() {
            this.f41201a.unregisterContentObserver(this);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z2) {
            AudioCapabilitiesReceiver audioCapabilitiesReceiver = AudioCapabilitiesReceiver.this;
            audioCapabilitiesReceiver.m34539c(AudioCapabilities.m34525c(audioCapabilitiesReceiver.f41192a));
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private final class HdmiAudioPlugBroadcastReceiver extends BroadcastReceiver {
        private HdmiAudioPlugBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            AudioCapabilitiesReceiver.this.m34539c(AudioCapabilities.m34526d(context, intent));
        }
    }

    public interface Listener {
        /* JADX INFO: renamed from: a */
        void mo34546a(AudioCapabilities audioCapabilities);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AudioCapabilitiesReceiver(Context context, Listener listener) {
        Context applicationContext = context.getApplicationContext();
        this.f41192a = applicationContext;
        this.f41193b = (Listener) Assertions.m32644e(listener);
        Handler handlerM33036x = Util.m33036x();
        this.f41194c = handlerM33036x;
        int i3 = Util.f39943a;
        Object[] objArr = 0;
        this.f41195d = i3 >= 23 ? new AudioDeviceCallbackV23() : null;
        this.f41196e = i3 >= 21 ? new HdmiAudioPlugBroadcastReceiver() : null;
        Uri uriM34528g = AudioCapabilities.m34528g();
        this.f41197f = uriM34528g != null ? new ExternalSurroundSoundSettingObserver(handlerM33036x, applicationContext.getContentResolver(), uriM34528g) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m34539c(AudioCapabilities audioCapabilities) {
        if (!this.f41199h || audioCapabilities.equals(this.f41198g)) {
            return;
        }
        this.f41198g = audioCapabilities;
        this.f41193b.mo34546a(audioCapabilities);
    }

    /* JADX INFO: renamed from: d */
    public AudioCapabilities m34540d() {
        AudioDeviceCallbackV23 audioDeviceCallbackV23;
        if (this.f41199h) {
            return (AudioCapabilities) Assertions.m32644e(this.f41198g);
        }
        this.f41199h = true;
        ExternalSurroundSoundSettingObserver externalSurroundSoundSettingObserver = this.f41197f;
        if (externalSurroundSoundSettingObserver != null) {
            externalSurroundSoundSettingObserver.m34544a();
        }
        if (Util.f39943a >= 23 && (audioDeviceCallbackV23 = this.f41195d) != null) {
            Api23.m34542a(this.f41192a, audioDeviceCallbackV23, this.f41194c);
        }
        AudioCapabilities audioCapabilitiesM34526d = AudioCapabilities.m34526d(this.f41192a, this.f41196e != null ? this.f41192a.registerReceiver(this.f41196e, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, this.f41194c) : null);
        this.f41198g = audioCapabilitiesM34526d;
        return audioCapabilitiesM34526d;
    }

    /* JADX INFO: renamed from: e */
    public void m34541e() {
        AudioDeviceCallbackV23 audioDeviceCallbackV23;
        if (this.f41199h) {
            this.f41198g = null;
            if (Util.f39943a >= 23 && (audioDeviceCallbackV23 = this.f41195d) != null) {
                Api23.m34543b(this.f41192a, audioDeviceCallbackV23);
            }
            BroadcastReceiver broadcastReceiver = this.f41196e;
            if (broadcastReceiver != null) {
                this.f41192a.unregisterReceiver(broadcastReceiver);
            }
            ExternalSurroundSoundSettingObserver externalSurroundSoundSettingObserver = this.f41197f;
            if (externalSurroundSoundSettingObserver != null) {
                externalSurroundSoundSettingObserver.m34545b();
            }
            this.f41199h = false;
        }
    }
}
