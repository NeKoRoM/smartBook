package com.fingerprintjs.android.fingerprint;

import com.fingerprintjs.android.fingerprint.device_id_signals.DeviceIdSignalsProvider;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import com.fingerprintjs.android.fingerprint.signal_providers.device_id.DeviceIdProvider;
import com.fingerprintjs.android.fingerprint.signal_providers.device_state.DeviceStateSignalGroupProvider;
import com.fingerprintjs.android.fingerprint.signal_providers.hardware.HardwareSignalGroupProvider;
import com.fingerprintjs.android.fingerprint.signal_providers.installed_apps.InstalledAppsSignalGroupProvider;
import com.fingerprintjs.android.fingerprint.signal_providers.os_build.OsBuildSignalGroupProvider;
import com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions;
import com.fingerprintjs.android.fingerprint.tools.hashers.Hasher;
import com.fingerprintjs.android.fingerprint.tools.hashers.MurMur3x64x128Hasher;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002)*B#\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000f\u001a\u00020\u000e*\u00020\n2\u0010\u0010\r\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0004\b\u0017\u0010\u0018J?\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\n2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00150\u0013H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ+\u0010\u001e\u001a\u00020\u000e2\u0010\u0010\r\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0\u000b2\b\b\u0002\u0010\u001b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010$R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006+"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/Fingerprinter;", "", "Lcom/fingerprintjs/android/fingerprint/Fingerprinter$LegacyArgs;", "legacyArgs", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignalsProvider;", "fpSignalsProvider", "Lcom/fingerprintjs/android/fingerprint/device_id_signals/DeviceIdSignalsProvider;", "deviceIdSignalsProvider", "<init>", "(Lcom/fingerprintjs/android/fingerprint/Fingerprinter$LegacyArgs;Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignalsProvider;Lcom/fingerprintjs/android/fingerprint/device_id_signals/DeviceIdSignalsProvider;)V", "Lcom/fingerprintjs/android/fingerprint/tools/hashers/Hasher;", "", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignal;", "fingerprintingSignals", "", "i", "(Lcom/fingerprintjs/android/fingerprint/tools/hashers/Hasher;Ljava/util/List;)Ljava/lang/String;", "Lcom/fingerprintjs/android/fingerprint/Fingerprinter$Version;", "version", "Lkotlin/Function1;", "Lcom/fingerprintjs/android/fingerprint/DeviceIdResult;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "c", "(Lcom/fingerprintjs/android/fingerprint/Fingerprinter$Version;Lkotlin/jvm/functions/Function1;)V", "Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;", "stabilityLevel", "hasher", "f", "(Lcom/fingerprintjs/android/fingerprint/Fingerprinter$Version;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Lcom/fingerprintjs/android/fingerprint/tools/hashers/Hasher;Lkotlin/jvm/functions/Function1;)V", "e", "(Ljava/util/List;Lcom/fingerprintjs/android/fingerprint/tools/hashers/Hasher;)Ljava/lang/String;", "a", "Lcom/fingerprintjs/android/fingerprint/Fingerprinter$LegacyArgs;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignalsProvider;", "Lcom/fingerprintjs/android/fingerprint/device_id_signals/DeviceIdSignalsProvider;", "Ljava/util/concurrent/ExecutorService;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/concurrent/ExecutorService;", "executor", "LegacyArgs", "Version", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class Fingerprinter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final LegacyArgs legacyArgs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final FingerprintingSignalsProvider fpSignalsProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final DeviceIdSignalsProvider deviceIdSignalsProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ExecutorService executor;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001d\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010#\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010)\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010/\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u00060"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/Fingerprinter$LegacyArgs;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/fingerprintjs/android/fingerprint/signal_providers/hardware/HardwareSignalGroupProvider;", "a", "Lcom/fingerprintjs/android/fingerprint/signal_providers/hardware/HardwareSignalGroupProvider;", "getHardwareSignalProvider", "()Lcom/fingerprintjs/android/fingerprint/signal_providers/hardware/HardwareSignalGroupProvider;", "hardwareSignalProvider", "Lcom/fingerprintjs/android/fingerprint/signal_providers/os_build/OsBuildSignalGroupProvider;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/fingerprintjs/android/fingerprint/signal_providers/os_build/OsBuildSignalGroupProvider;", "getOsBuildSignalProvider", "()Lcom/fingerprintjs/android/fingerprint/signal_providers/os_build/OsBuildSignalGroupProvider;", "osBuildSignalProvider", "Lcom/fingerprintjs/android/fingerprint/signal_providers/device_id/DeviceIdProvider;", "c", "Lcom/fingerprintjs/android/fingerprint/signal_providers/device_id/DeviceIdProvider;", "getDeviceIdProvider", "()Lcom/fingerprintjs/android/fingerprint/signal_providers/device_id/DeviceIdProvider;", "deviceIdProvider", "Lcom/fingerprintjs/android/fingerprint/signal_providers/installed_apps/InstalledAppsSignalGroupProvider;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/fingerprintjs/android/fingerprint/signal_providers/installed_apps/InstalledAppsSignalGroupProvider;", "getInstalledAppsSignalProvider", "()Lcom/fingerprintjs/android/fingerprint/signal_providers/installed_apps/InstalledAppsSignalGroupProvider;", "installedAppsSignalProvider", "Lcom/fingerprintjs/android/fingerprint/signal_providers/device_state/DeviceStateSignalGroupProvider;", "e", "Lcom/fingerprintjs/android/fingerprint/signal_providers/device_state/DeviceStateSignalGroupProvider;", "getDeviceStateSignalProvider", "()Lcom/fingerprintjs/android/fingerprint/signal_providers/device_state/DeviceStateSignalGroupProvider;", "deviceStateSignalProvider", "Lcom/fingerprintjs/android/fingerprint/Configuration;", "f", "Lcom/fingerprintjs/android/fingerprint/Configuration;", "getConfiguration", "()Lcom/fingerprintjs/android/fingerprint/Configuration;", "configuration", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final /* data */ class LegacyArgs {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final HardwareSignalGroupProvider hardwareSignalProvider;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final OsBuildSignalGroupProvider osBuildSignalProvider;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final DeviceIdProvider deviceIdProvider;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final InstalledAppsSignalGroupProvider installedAppsSignalProvider;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        private final DeviceStateSignalGroupProvider deviceStateSignalProvider;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        private final Configuration configuration;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LegacyArgs)) {
                return false;
            }
            LegacyArgs legacyArgs = (LegacyArgs) other;
            return Intrinsics.m151739e(this.hardwareSignalProvider, legacyArgs.hardwareSignalProvider) && Intrinsics.m151739e(this.osBuildSignalProvider, legacyArgs.osBuildSignalProvider) && Intrinsics.m151739e(this.deviceIdProvider, legacyArgs.deviceIdProvider) && Intrinsics.m151739e(this.installedAppsSignalProvider, legacyArgs.installedAppsSignalProvider) && Intrinsics.m151739e(this.deviceStateSignalProvider, legacyArgs.deviceStateSignalProvider) && Intrinsics.m151739e(this.configuration, legacyArgs.configuration);
        }

        public int hashCode() {
            return (((((((((this.hardwareSignalProvider.hashCode() * 31) + this.osBuildSignalProvider.hashCode()) * 31) + this.deviceIdProvider.hashCode()) * 31) + this.installedAppsSignalProvider.hashCode()) * 31) + this.deviceStateSignalProvider.hashCode()) * 31) + this.configuration.hashCode();
        }

        public String toString() {
            return "LegacyArgs(hardwareSignalProvider=" + this.hardwareSignalProvider + ", osBuildSignalProvider=" + this.osBuildSignalProvider + ", deviceIdProvider=" + this.deviceIdProvider + ", installedAppsSignalProvider=" + this.installedAppsSignalProvider + ", deviceStateSignalProvider=" + this.deviceStateSignalProvider + ", configuration=" + this.configuration + ')';
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/Fingerprinter$Version;", "", "", "intValue", "<init>", "(Ljava/lang/String;II)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "()I", "c", "Companion", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "g", "h", "i", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public enum Version {
        V_1(1),
        V_2(2),
        V_3(3),
        V_4(4),
        V_5(5);


        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int intValue;

        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006¨\u0006\n"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/Fingerprinter$Version$Companion;", "", "<init>", "()V", "Lcom/fingerprintjs/android/fingerprint/Fingerprinter$Version;", "a", "()Lcom/fingerprintjs/android/fingerprint/Fingerprinter$Version;", "fingerprintingFlattenedSignalsFirstVersion", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "fingerprintingGroupedSignalsLastVersion", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final Version m65836a() {
                return Version.V_5;
            }

            /* JADX INFO: renamed from: b */
            public final Version m65837b() {
                return Version.V_4;
            }
        }

        Version(int i3) {
            this.intValue = i3;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getIntValue() {
            return this.intValue;
        }
    }

    public Fingerprinter(LegacyArgs legacyArgs, FingerprintingSignalsProvider fpSignalsProvider, DeviceIdSignalsProvider deviceIdSignalsProvider) {
        Intrinsics.m151744j(fpSignalsProvider, "fpSignalsProvider");
        Intrinsics.m151744j(deviceIdSignalsProvider, "deviceIdSignalsProvider");
        this.legacyArgs = legacyArgs;
        this.fpSignalsProvider = fpSignalsProvider;
        this.deviceIdSignalsProvider = deviceIdSignalsProvider;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.m151743i(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor()");
        this.executor = executorServiceNewSingleThreadExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m65827d(Function1 listener, Fingerprinter this$0, Version version) {
        Intrinsics.m151744j(listener, "$listener");
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(version, "$version");
        listener.invoke(new DeviceIdResult(this$0.deviceIdSignalsProvider.m65883g(version).mo65875a(), this$0.deviceIdSignalsProvider.m65881e().mo65875a(), this$0.deviceIdSignalsProvider.m65880d().mo65875a(), this$0.deviceIdSignalsProvider.m65882f().mo65875a()));
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m65828g(Fingerprinter fingerprinter, Version version, StabilityLevel stabilityLevel, Hasher hasher, Function1 function1, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            stabilityLevel = StabilityLevel.OPTIMAL;
        }
        if ((i3 & 4) != 0) {
            hasher = new MurMur3x64x128Hasher();
        }
        fingerprinter.m65833f(version, stabilityLevel, hasher, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m65829h(Version version, Hasher hasher, Fingerprinter this$0, StabilityLevel stabilityLevel, Function1 listener) {
        String strM65832e;
        Intrinsics.m151744j(version, "$version");
        Intrinsics.m151744j(hasher, "$hasher");
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(stabilityLevel, "$stabilityLevel");
        Intrinsics.m151744j(listener, "$listener");
        if (version.compareTo(Version.INSTANCE.m65836a()) < 0) {
            FingerprintingLegacySchemeSupportExtensions fingerprintingLegacySchemeSupportExtensions = FingerprintingLegacySchemeSupportExtensions.f72353a;
            strM65832e = hasher.mo66477a(CollectionsKt.m151091E0(CollectionsKt.m151045q(this$0.m65830i(hasher, fingerprintingLegacySchemeSupportExtensions.m66381c(this$0.fpSignalsProvider, version, stabilityLevel)), this$0.m65830i(hasher, fingerprintingLegacySchemeSupportExtensions.m66383e(this$0.fpSignalsProvider, version, stabilityLevel)), this$0.m65830i(hasher, fingerprintingLegacySchemeSupportExtensions.m66380b(this$0.fpSignalsProvider, version, stabilityLevel)), this$0.m65830i(hasher, fingerprintingLegacySchemeSupportExtensions.m66382d(this$0.fpSignalsProvider, version, stabilityLevel))), "", null, null, 0, null, null, 62, null));
        } else {
            strM65832e = this$0.m65832e(this$0.fpSignalsProvider.m65998b0(version, stabilityLevel), hasher);
        }
        listener.invoke(strM65832e);
    }

    /* JADX INFO: renamed from: i */
    private final String m65830i(Hasher hasher, List list) {
        return hasher.mo66477a(CollectionsKt.m151091E0(list, "", null, null, 0, null, new Function1<FingerprintingSignal<?>, CharSequence>() { // from class: com.fingerprintjs.android.fingerprint.Fingerprinter$hash$joinedString$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(FingerprintingSignal it) {
                Intrinsics.m151744j(it, "it");
                return it.mo65890a();
            }
        }, 30, null));
    }

    /* JADX INFO: renamed from: c */
    public final void m65831c(final Version version, final Function1 listener) {
        Intrinsics.m151744j(version, "version");
        Intrinsics.m151744j(listener, "listener");
        this.executor.execute(new Runnable() { // from class: com.fingerprintjs.android.fingerprint.b
            @Override // java.lang.Runnable
            public final void run() {
                Fingerprinter.m65827d(listener, this, version);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public final String m65832e(List fingerprintingSignals, Hasher hasher) {
        Intrinsics.m151744j(fingerprintingSignals, "fingerprintingSignals");
        Intrinsics.m151744j(hasher, "hasher");
        return m65830i(hasher, fingerprintingSignals);
    }

    /* JADX INFO: renamed from: f */
    public final void m65833f(final Version version, final StabilityLevel stabilityLevel, final Hasher hasher, final Function1 listener) {
        Intrinsics.m151744j(version, "version");
        Intrinsics.m151744j(stabilityLevel, "stabilityLevel");
        Intrinsics.m151744j(hasher, "hasher");
        Intrinsics.m151744j(listener, "listener");
        this.executor.execute(new Runnable() { // from class: com.fingerprintjs.android.fingerprint.a
            @Override // java.lang.Runnable
            public final void run() {
                Fingerprinter.m65829h(version, hasher, this, stabilityLevel, listener);
            }
        });
    }
}
