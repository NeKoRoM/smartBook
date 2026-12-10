package com.fingerprintjs.android.fingerprint.device_id_signals;

import com.fingerprintjs.android.fingerprint.Fingerprinter;
import com.fingerprintjs.android.fingerprint.device_id_providers.AndroidIdProvider;
import com.fingerprintjs.android.fingerprint.device_id_providers.GsfIdProvider;
import com.fingerprintjs.android.fingerprint.device_id_providers.MediaDrmIdProvider;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001d\u001a\u00020\u001b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0016\u0010\u001cR\u001b\u0010!\u001a\u00020\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/device_id_signals/DeviceIdSignalsProvider;", "", "Lcom/fingerprintjs/android/fingerprint/device_id_providers/GsfIdProvider;", "gsfIdProvider", "Lcom/fingerprintjs/android/fingerprint/device_id_providers/AndroidIdProvider;", "androidIdProvider", "Lcom/fingerprintjs/android/fingerprint/device_id_providers/MediaDrmIdProvider;", "mediaDrmIdProvider", "<init>", "(Lcom/fingerprintjs/android/fingerprint/device_id_providers/GsfIdProvider;Lcom/fingerprintjs/android/fingerprint/device_id_providers/AndroidIdProvider;Lcom/fingerprintjs/android/fingerprint/device_id_providers/MediaDrmIdProvider;)V", "Lcom/fingerprintjs/android/fingerprint/Fingerprinter$Version;", "version", "Lcom/fingerprintjs/android/fingerprint/device_id_signals/DeviceIdSignal;", "g", "(Lcom/fingerprintjs/android/fingerprint/Fingerprinter$Version;)Lcom/fingerprintjs/android/fingerprint/device_id_signals/DeviceIdSignal;", "a", "Lcom/fingerprintjs/android/fingerprint/device_id_providers/GsfIdProvider;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/fingerprintjs/android/fingerprint/device_id_providers/AndroidIdProvider;", "c", "Lcom/fingerprintjs/android/fingerprint/device_id_providers/MediaDrmIdProvider;", "Lcom/fingerprintjs/android/fingerprint/device_id_signals/GsfIdSignal;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/Lazy;", "e", "()Lcom/fingerprintjs/android/fingerprint/device_id_signals/GsfIdSignal;", "gsfIdSignal", "Lcom/fingerprintjs/android/fingerprint/device_id_signals/AndroidIdSignal;", "()Lcom/fingerprintjs/android/fingerprint/device_id_signals/AndroidIdSignal;", "androidIdSignal", "Lcom/fingerprintjs/android/fingerprint/device_id_signals/MediaDrmIdSignal;", "f", "()Lcom/fingerprintjs/android/fingerprint/device_id_signals/MediaDrmIdSignal;", "mediaDrmIdSignal", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class DeviceIdSignalsProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final GsfIdProvider gsfIdProvider;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AndroidIdProvider androidIdProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MediaDrmIdProvider mediaDrmIdProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy gsfIdSignal;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Lazy androidIdSignal;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Lazy mediaDrmIdSignal;

    public DeviceIdSignalsProvider(GsfIdProvider gsfIdProvider, AndroidIdProvider androidIdProvider, MediaDrmIdProvider mediaDrmIdProvider) {
        Intrinsics.m151744j(gsfIdProvider, "gsfIdProvider");
        Intrinsics.m151744j(androidIdProvider, "androidIdProvider");
        Intrinsics.m151744j(mediaDrmIdProvider, "mediaDrmIdProvider");
        this.gsfIdProvider = gsfIdProvider;
        this.androidIdProvider = androidIdProvider;
        this.mediaDrmIdProvider = mediaDrmIdProvider;
        this.gsfIdSignal = LazyKt.m150666b(new Function0<GsfIdSignal>() { // from class: com.fingerprintjs.android.fingerprint.device_id_signals.DeviceIdSignalsProvider$gsfIdSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final GsfIdSignal invoke() {
                String strM65865b = this.f71834g.gsfIdProvider.m65865b();
                if (strM65865b == null) {
                    strM65865b = "";
                }
                return new GsfIdSignal(strM65865b);
            }
        });
        this.androidIdSignal = LazyKt.m150666b(new Function0<AndroidIdSignal>() { // from class: com.fingerprintjs.android.fingerprint.device_id_signals.DeviceIdSignalsProvider$androidIdSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AndroidIdSignal invoke() {
                return new AndroidIdSignal(this.f71833g.androidIdProvider.m65861b());
            }
        });
        this.mediaDrmIdSignal = LazyKt.m150666b(new Function0<MediaDrmIdSignal>() { // from class: com.fingerprintjs.android.fingerprint.device_id_signals.DeviceIdSignalsProvider$mediaDrmIdSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final MediaDrmIdSignal invoke() {
                String strM65870b = this.f71835g.mediaDrmIdProvider.m65870b();
                if (strM65870b == null) {
                    strM65870b = "";
                }
                return new MediaDrmIdSignal(strM65870b);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final AndroidIdSignal m65880d() {
        return (AndroidIdSignal) this.androidIdSignal.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final GsfIdSignal m65881e() {
        return (GsfIdSignal) this.gsfIdSignal.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final MediaDrmIdSignal m65882f() {
        return (MediaDrmIdSignal) this.mediaDrmIdSignal.getValue();
    }

    /* JADX INFO: renamed from: g */
    public final DeviceIdSignal m65883g(Fingerprinter.Version version) {
        GsfIdSignal gsfIdSignal;
        Intrinsics.m151744j(version, "version");
        Fingerprinter.Version version2 = Fingerprinter.Version.V_1;
        if (version.compareTo(Fingerprinter.Version.V_2) <= 0 && version.compareTo(version2) >= 0) {
            GsfIdSignal gsfIdSignalM65881e = m65881e();
            gsfIdSignal = gsfIdSignalM65881e.getValue().length() > 0 ? gsfIdSignalM65881e : null;
            return gsfIdSignal != null ? gsfIdSignal : m65880d();
        }
        GsfIdSignal gsfIdSignalM65881e2 = m65881e();
        if (gsfIdSignalM65881e2.getValue().length() <= 0) {
            gsfIdSignalM65881e2 = null;
        }
        if (gsfIdSignalM65881e2 != null) {
            return gsfIdSignalM65881e2;
        }
        MediaDrmIdSignal mediaDrmIdSignalM65882f = m65882f();
        gsfIdSignal = mediaDrmIdSignalM65882f.getValue().length() > 0 ? mediaDrmIdSignalM65882f : null;
        return gsfIdSignal != null ? gsfIdSignal : m65880d();
    }
}
