package com.google.android.exoplayer2.audio;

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
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class AudioCapabilitiesReceiver {

    /* JADX INFO: renamed from: a */
    private final Context f74626a;

    /* JADX INFO: renamed from: b */
    private final Listener f74627b;

    /* JADX INFO: renamed from: c */
    private final Handler f74628c;

    /* JADX INFO: renamed from: d */
    private final AudioDeviceCallbackV23 f74629d;

    /* JADX INFO: renamed from: e */
    private final BroadcastReceiver f74630e;

    /* JADX INFO: renamed from: f */
    private final ExternalSurroundSoundSettingObserver f74631f;

    /* JADX INFO: renamed from: g */
    AudioCapabilities f74632g;

    /* JADX INFO: renamed from: h */
    private boolean f74633h;

    @RequiresApi
    private static final class Api23 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m68695a(Context context, AudioDeviceCallback audioDeviceCallback, Handler handler) {
            ((AudioManager) Assertions.m73586e((AudioManager) context.getSystemService("audio"))).registerAudioDeviceCallback(audioDeviceCallback, handler);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        public static void m68696b(Context context, AudioDeviceCallback audioDeviceCallback) {
            ((AudioManager) Assertions.m73586e((AudioManager) context.getSystemService("audio"))).unregisterAudioDeviceCallback(audioDeviceCallback);
        }
    }

    @RequiresApi
    private final class AudioDeviceCallbackV23 extends AudioDeviceCallback {
        private AudioDeviceCallbackV23() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            AudioCapabilitiesReceiver audioCapabilitiesReceiver = AudioCapabilitiesReceiver.this;
            audioCapabilitiesReceiver.m68692c(AudioCapabilities.m68678c(audioCapabilitiesReceiver.f74626a));
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            AudioCapabilitiesReceiver audioCapabilitiesReceiver = AudioCapabilitiesReceiver.this;
            audioCapabilitiesReceiver.m68692c(AudioCapabilities.m68678c(audioCapabilitiesReceiver.f74626a));
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private final class ExternalSurroundSoundSettingObserver extends ContentObserver {

        /* JADX INFO: renamed from: a */
        private final ContentResolver f74635a;

        /* JADX INFO: renamed from: b */
        private final Uri f74636b;

        public ExternalSurroundSoundSettingObserver(Handler handler, ContentResolver contentResolver, Uri uri) {
            super(handler);
            this.f74635a = contentResolver;
            this.f74636b = uri;
        }

        /* JADX INFO: renamed from: a */
        public void m68697a() {
            this.f74635a.registerContentObserver(this.f74636b, false, this);
        }

        /* JADX INFO: renamed from: b */
        public void m68698b() {
            this.f74635a.unregisterContentObserver(this);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z2) {
            AudioCapabilitiesReceiver audioCapabilitiesReceiver = AudioCapabilitiesReceiver.this;
            audioCapabilitiesReceiver.m68692c(AudioCapabilities.m68678c(audioCapabilitiesReceiver.f74626a));
        }
    }

    private final class HdmiAudioPlugBroadcastReceiver extends BroadcastReceiver {
        private HdmiAudioPlugBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            AudioCapabilitiesReceiver.this.m68692c(AudioCapabilities.m68679d(context, intent));
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public interface Listener {
        /* JADX INFO: renamed from: a */
        void mo68699a(AudioCapabilities audioCapabilities);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AudioCapabilitiesReceiver(Context context, Listener listener) {
        Context applicationContext = context.getApplicationContext();
        this.f74626a = applicationContext;
        this.f74627b = (Listener) Assertions.m73586e(listener);
        Handler handlerM74066y = Util.m74066y();
        this.f74628c = handlerM74066y;
        int i3 = Util.f80617a;
        Object[] objArr = 0;
        this.f74629d = i3 >= 23 ? new AudioDeviceCallbackV23() : null;
        this.f74630e = i3 >= 21 ? new HdmiAudioPlugBroadcastReceiver() : null;
        Uri uriM68681g = AudioCapabilities.m68681g();
        this.f74631f = uriM68681g != null ? new ExternalSurroundSoundSettingObserver(handlerM74066y, applicationContext.getContentResolver(), uriM68681g) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m68692c(AudioCapabilities audioCapabilities) {
        if (!this.f74633h || audioCapabilities.equals(this.f74632g)) {
            return;
        }
        this.f74632g = audioCapabilities;
        this.f74627b.mo68699a(audioCapabilities);
    }

    /* JADX INFO: renamed from: d */
    public AudioCapabilities m68693d() {
        AudioDeviceCallbackV23 audioDeviceCallbackV23;
        if (this.f74633h) {
            return (AudioCapabilities) Assertions.m73586e(this.f74632g);
        }
        this.f74633h = true;
        ExternalSurroundSoundSettingObserver externalSurroundSoundSettingObserver = this.f74631f;
        if (externalSurroundSoundSettingObserver != null) {
            externalSurroundSoundSettingObserver.m68697a();
        }
        if (Util.f80617a >= 23 && (audioDeviceCallbackV23 = this.f74629d) != null) {
            Api23.m68695a(this.f74626a, audioDeviceCallbackV23, this.f74628c);
        }
        AudioCapabilities audioCapabilitiesM68679d = AudioCapabilities.m68679d(this.f74626a, this.f74630e != null ? this.f74626a.registerReceiver(this.f74630e, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, this.f74628c) : null);
        this.f74632g = audioCapabilitiesM68679d;
        return audioCapabilitiesM68679d;
    }

    /* JADX INFO: renamed from: e */
    public void m68694e() {
        AudioDeviceCallbackV23 audioDeviceCallbackV23;
        if (this.f74633h) {
            this.f74632g = null;
            if (Util.f80617a >= 23 && (audioDeviceCallbackV23 = this.f74629d) != null) {
                Api23.m68696b(this.f74626a, audioDeviceCallbackV23);
            }
            BroadcastReceiver broadcastReceiver = this.f74630e;
            if (broadcastReceiver != null) {
                this.f74626a.unregisterReceiver(broadcastReceiver);
            }
            ExternalSurroundSoundSettingObserver externalSurroundSoundSettingObserver = this.f74631f;
            if (externalSurroundSoundSettingObserver != null) {
                externalSurroundSoundSettingObserver.m68698b();
            }
            this.f74633h = false;
        }
    }
}
