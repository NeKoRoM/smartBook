package com.fingerprintjs.android.fingerprint.device_id_signals;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\b\t\n¨\u0006\u000b"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/device_id_signals/DeviceIdSignal;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "<init>", "()V", "", "a", "()Ljava/lang/String;", "Lcom/fingerprintjs/android/fingerprint/device_id_signals/AndroidIdSignal;", "Lcom/fingerprintjs/android/fingerprint/device_id_signals/GsfIdSignal;", "Lcom/fingerprintjs/android/fingerprint/device_id_signals/MediaDrmIdSignal;", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class DeviceIdSignal<T> {
    private DeviceIdSignal() {
    }

    public /* synthetic */ DeviceIdSignal(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo65875a();
}
