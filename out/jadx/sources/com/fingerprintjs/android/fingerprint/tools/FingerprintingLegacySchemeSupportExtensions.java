package com.fingerprintjs.android.fingerprint.tools;

import com.fingerprintjs.android.fingerprint.Fingerprinter;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.AbiTypeSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.AccessibilityEnabledSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.AdbEnabledSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.AlarmAlertPathSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.AndroidVersionSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.ApplicationsListSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.AvailableLocalesSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.BatteryFullCapacitySignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.BatteryHealthSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.CameraListSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.CodecListSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.CoresCountSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.DataRoamingEnabledSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.DateFormatSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.DefaultInputMethodSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.DefaultLanguageSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.DevelopmentSettingsEnabledSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.EncryptionStatusSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.EndButtonBehaviourSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintSensorStatusSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.FontScaleSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.GlesVersionSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.HttpProxySignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.InputDevicesSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.InputDevicesV2Signal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.IsPinSecurityEnabledSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.KernelVersionSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.ManufacturerNameSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.ModelNameSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.ProcCpuInfoSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.ProcCpuInfoV2Signal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.RegionCountrySignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.RingtoneSourceSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.RttCallingModeSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.ScreenOffTimeoutSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.SdkVersionSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.SecurityProvidersSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.SensorsSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.SystemApplicationsListSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.TextAutoPunctuateSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.TextAutoReplaceEnabledSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.Time12Or24Signal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.TimezoneSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.TotalInternalStorageSpaceSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.TotalRamSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.TouchExplorationEnabledSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.TransitionAnimationScaleSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.WindowAnimationScaleSignal;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u000e\u001a\u0004\u0018\u00018\u0000\"\f\b\u0000\u0010\u0005*\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0014\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0013*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0016\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0013*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0015J+\u0010\u0017\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0013*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0015J+\u0010\u0018\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0013*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/tools/FingerprintingLegacySchemeSupportExtensions;", "", "<init>", "()V", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignal;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/fingerprintjs/android/fingerprint/Fingerprinter$Version;", "requiredVersion", "Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;", "requiredStabilityLevel", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignal$Info;", "signalFingerprintingInfo", "Lkotlin/Function0;", "signalFactory", "a", "(Lcom/fingerprintjs/android/fingerprint/Fingerprinter$Version;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignal$Info;Lkotlin/jvm/functions/Function0;)Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignal;", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignalsProvider;", "version", "stabilityLevel", "", "c", "(Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignalsProvider;Lcom/fingerprintjs/android/fingerprint/Fingerprinter$Version;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;)Ljava/util/List;", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class FingerprintingLegacySchemeSupportExtensions {

    /* JADX INFO: renamed from: a */
    public static final FingerprintingLegacySchemeSupportExtensions f72353a = new FingerprintingLegacySchemeSupportExtensions();

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f72354a;

        static {
            int[] iArr = new int[Fingerprinter.Version.values().length];
            iArr[Fingerprinter.Version.V_1.ordinal()] = 1;
            f72354a = iArr;
        }
    }

    private FingerprintingLegacySchemeSupportExtensions() {
    }

    /* JADX INFO: renamed from: a */
    private final FingerprintingSignal m66379a(Fingerprinter.Version requiredVersion, StabilityLevel requiredStabilityLevel, FingerprintingSignal.Info signalFingerprintingInfo, Function0 signalFactory) {
        if (signalFingerprintingInfo.getStabilityLevel().m66323b(requiredStabilityLevel) && IdentificationVersionExtensionsKt.m66473a(requiredVersion, signalFingerprintingInfo.getAddedInVersion(), signalFingerprintingInfo.getRemovedInVersion())) {
            return (FingerprintingSignal) signalFactory.invoke();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final List m66380b(final FingerprintingSignalsProvider fingerprintingSignalsProvider, Fingerprinter.Version version, StabilityLevel stabilityLevel) {
        Intrinsics.m151744j(fingerprintingSignalsProvider, "<this>");
        Intrinsics.m151744j(version, "version");
        StabilityLevel stabilityLevel2 = stabilityLevel;
        Intrinsics.m151744j(stabilityLevel2, "stabilityLevel");
        if (version.compareTo(Fingerprinter.Version.INSTANCE.m65836a()) >= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int[] iArr = WhenMappings.f72354a;
        if (iArr[version.ordinal()] == 1) {
            stabilityLevel2 = StabilityLevel.UNIQUE;
        }
        List<Pair> listQ = iArr[version.ordinal()] == 1 ? CollectionsKt.m151045q(TuplesKt.m150704a(AdbEnabledSignal.INSTANCE.m65898a(), new Function0<AdbEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AdbEnabledSignal invoke() {
                return fingerprintingSignalsProvider.m66012r();
            }
        }), TuplesKt.m150704a(DevelopmentSettingsEnabledSignal.INSTANCE.m65940a(), new Function0<DevelopmentSettingsEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DevelopmentSettingsEnabledSignal invoke() {
                return fingerprintingSignalsProvider.m65976F();
            }
        }), TuplesKt.m150704a(HttpProxySignal.INSTANCE.m66127a(), new Function0<HttpProxySignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final HttpProxySignal invoke() {
                return fingerprintingSignalsProvider.m65983M();
            }
        }), TuplesKt.m150704a(TransitionAnimationScaleSignal.INSTANCE.m66199a(), new Function0<TransitionAnimationScaleSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TransitionAnimationScaleSignal invoke() {
                return fingerprintingSignalsProvider.m66007k0();
            }
        }), TuplesKt.m150704a(WindowAnimationScaleSignal.INSTANCE.m66202a(), new Function0<WindowAnimationScaleSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final WindowAnimationScaleSignal invoke() {
                return fingerprintingSignalsProvider.m66008l0();
            }
        }), TuplesKt.m150704a(DataRoamingEnabledSignal.INSTANCE.m65928a(), new Function0<DataRoamingEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$6
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DataRoamingEnabledSignal invoke() {
                return fingerprintingSignalsProvider.m65972B();
            }
        }), TuplesKt.m150704a(AccessibilityEnabledSignal.INSTANCE.m65895a(), new Function0<AccessibilityEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$7
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AccessibilityEnabledSignal invoke() {
                return fingerprintingSignalsProvider.m66011q();
            }
        }), TuplesKt.m150704a(DefaultInputMethodSignal.INSTANCE.m65934a(), new Function0<DefaultInputMethodSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$8
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DefaultInputMethodSignal invoke() {
                return fingerprintingSignalsProvider.m65974D();
            }
        }), TuplesKt.m150704a(RttCallingModeSignal.INSTANCE.m66160a(), new Function0<RttCallingModeSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$9
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final RttCallingModeSignal invoke() {
                return fingerprintingSignalsProvider.m65993W();
            }
        }), TuplesKt.m150704a(TouchExplorationEnabledSignal.INSTANCE.m66196a(), new Function0<TouchExplorationEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$10
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TouchExplorationEnabledSignal invoke() {
                return fingerprintingSignalsProvider.m66006j0();
            }
        }), TuplesKt.m150704a(AlarmAlertPathSignal.INSTANCE.m65901a(), new Function0<AlarmAlertPathSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$11
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AlarmAlertPathSignal invoke() {
                return fingerprintingSignalsProvider.m66013s();
            }
        }), TuplesKt.m150704a(DateFormatSignal.INSTANCE.m65931a(), new Function0<DateFormatSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$12
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DateFormatSignal invoke() {
                return fingerprintingSignalsProvider.m65973C();
            }
        }), TuplesKt.m150704a(EndButtonBehaviourSignal.INSTANCE.m65946a(), new Function0<EndButtonBehaviourSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$13
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final EndButtonBehaviourSignal invoke() {
                return fingerprintingSignalsProvider.m65978H();
            }
        }), TuplesKt.m150704a(FontScaleSignal.INSTANCE.m66121a(), new Function0<FontScaleSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$14
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final FontScaleSignal invoke() {
                return fingerprintingSignalsProvider.m65981K();
            }
        }), TuplesKt.m150704a(ScreenOffTimeoutSignal.INSTANCE.m66163a(), new Function0<ScreenOffTimeoutSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$15
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ScreenOffTimeoutSignal invoke() {
                return fingerprintingSignalsProvider.m65994X();
            }
        }), TuplesKt.m150704a(TextAutoReplaceEnabledSignal.INSTANCE.m66181a(), new Function0<TextAutoReplaceEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$16
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextAutoReplaceEnabledSignal invoke() {
                return fingerprintingSignalsProvider.m66001e0();
            }
        }), TuplesKt.m150704a(TextAutoPunctuateSignal.INSTANCE.m66178a(), new Function0<TextAutoPunctuateSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$17
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextAutoPunctuateSignal invoke() {
                return fingerprintingSignalsProvider.m66000d0();
            }
        }), TuplesKt.m150704a(Time12Or24Signal.INSTANCE.m66184a(), new Function0<Time12Or24Signal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$18
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Time12Or24Signal invoke() {
                return fingerprintingSignalsProvider.m66002f0();
            }
        }), TuplesKt.m150704a(IsPinSecurityEnabledSignal.INSTANCE.m66136a(), new Function0<IsPinSecurityEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$19
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final IsPinSecurityEnabledSignal invoke() {
                return fingerprintingSignalsProvider.m66009m0();
            }
        }), TuplesKt.m150704a(FingerprintSensorStatusSignal.INSTANCE.m65949a(), new Function0<FingerprintSensorStatusSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$20
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final FingerprintSensorStatusSignal invoke() {
                return fingerprintingSignalsProvider.m65979I();
            }
        }), TuplesKt.m150704a(RingtoneSourceSignal.INSTANCE.m66157a(), new Function0<RingtoneSourceSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$21
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final RingtoneSourceSignal invoke() {
                return fingerprintingSignalsProvider.m65992V();
            }
        }), TuplesKt.m150704a(AvailableLocalesSignal.INSTANCE.m65910a(), new Function0<AvailableLocalesSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$22
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AvailableLocalesSignal invoke() {
                return fingerprintingSignalsProvider.m66016v();
            }
        })) : CollectionsKt.m151045q(TuplesKt.m150704a(AdbEnabledSignal.INSTANCE.m65898a(), new Function0<AdbEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$23
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AdbEnabledSignal invoke() {
                return fingerprintingSignalsProvider.m66012r();
            }
        }), TuplesKt.m150704a(DevelopmentSettingsEnabledSignal.INSTANCE.m65940a(), new Function0<DevelopmentSettingsEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$24
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DevelopmentSettingsEnabledSignal invoke() {
                return fingerprintingSignalsProvider.m65976F();
            }
        }), TuplesKt.m150704a(HttpProxySignal.INSTANCE.m66127a(), new Function0<HttpProxySignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$25
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final HttpProxySignal invoke() {
                return fingerprintingSignalsProvider.m65983M();
            }
        }), TuplesKt.m150704a(TransitionAnimationScaleSignal.INSTANCE.m66199a(), new Function0<TransitionAnimationScaleSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$26
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TransitionAnimationScaleSignal invoke() {
                return fingerprintingSignalsProvider.m66007k0();
            }
        }), TuplesKt.m150704a(WindowAnimationScaleSignal.INSTANCE.m66202a(), new Function0<WindowAnimationScaleSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$27
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final WindowAnimationScaleSignal invoke() {
                return fingerprintingSignalsProvider.m66008l0();
            }
        }), TuplesKt.m150704a(DataRoamingEnabledSignal.INSTANCE.m65928a(), new Function0<DataRoamingEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$28
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DataRoamingEnabledSignal invoke() {
                return fingerprintingSignalsProvider.m65972B();
            }
        }), TuplesKt.m150704a(AccessibilityEnabledSignal.INSTANCE.m65895a(), new Function0<AccessibilityEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$29
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AccessibilityEnabledSignal invoke() {
                return fingerprintingSignalsProvider.m66011q();
            }
        }), TuplesKt.m150704a(DefaultInputMethodSignal.INSTANCE.m65934a(), new Function0<DefaultInputMethodSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$30
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DefaultInputMethodSignal invoke() {
                return fingerprintingSignalsProvider.m65974D();
            }
        }), TuplesKt.m150704a(TouchExplorationEnabledSignal.INSTANCE.m66196a(), new Function0<TouchExplorationEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$31
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TouchExplorationEnabledSignal invoke() {
                return fingerprintingSignalsProvider.m66006j0();
            }
        }), TuplesKt.m150704a(AlarmAlertPathSignal.INSTANCE.m65901a(), new Function0<AlarmAlertPathSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$32
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AlarmAlertPathSignal invoke() {
                return fingerprintingSignalsProvider.m66013s();
            }
        }), TuplesKt.m150704a(DateFormatSignal.INSTANCE.m65931a(), new Function0<DateFormatSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$33
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DateFormatSignal invoke() {
                return fingerprintingSignalsProvider.m65973C();
            }
        }), TuplesKt.m150704a(EndButtonBehaviourSignal.INSTANCE.m65946a(), new Function0<EndButtonBehaviourSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$34
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final EndButtonBehaviourSignal invoke() {
                return fingerprintingSignalsProvider.m65978H();
            }
        }), TuplesKt.m150704a(FontScaleSignal.INSTANCE.m66121a(), new Function0<FontScaleSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$35
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final FontScaleSignal invoke() {
                return fingerprintingSignalsProvider.m65981K();
            }
        }), TuplesKt.m150704a(ScreenOffTimeoutSignal.INSTANCE.m66163a(), new Function0<ScreenOffTimeoutSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$36
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ScreenOffTimeoutSignal invoke() {
                return fingerprintingSignalsProvider.m65994X();
            }
        }), TuplesKt.m150704a(Time12Or24Signal.INSTANCE.m66184a(), new Function0<Time12Or24Signal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$37
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Time12Or24Signal invoke() {
                return fingerprintingSignalsProvider.m66002f0();
            }
        }), TuplesKt.m150704a(IsPinSecurityEnabledSignal.INSTANCE.m66136a(), new Function0<IsPinSecurityEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$38
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final IsPinSecurityEnabledSignal invoke() {
                return fingerprintingSignalsProvider.m66009m0();
            }
        }), TuplesKt.m150704a(FingerprintSensorStatusSignal.INSTANCE.m65949a(), new Function0<FingerprintSensorStatusSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$39
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final FingerprintSensorStatusSignal invoke() {
                return fingerprintingSignalsProvider.m65979I();
            }
        }), TuplesKt.m150704a(RingtoneSourceSignal.INSTANCE.m66157a(), new Function0<RingtoneSourceSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$40
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final RingtoneSourceSignal invoke() {
                return fingerprintingSignalsProvider.m65992V();
            }
        }), TuplesKt.m150704a(AvailableLocalesSignal.INSTANCE.m65910a(), new Function0<AvailableLocalesSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$41
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AvailableLocalesSignal invoke() {
                return fingerprintingSignalsProvider.m66016v();
            }
        }), TuplesKt.m150704a(RegionCountrySignal.INSTANCE.m66154a(), new Function0<RegionCountrySignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$42
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final RegionCountrySignal invoke() {
                return fingerprintingSignalsProvider.m65991U();
            }
        }), TuplesKt.m150704a(TimezoneSignal.INSTANCE.m66187a(), new Function0<TimezoneSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$43
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TimezoneSignal invoke() {
                return fingerprintingSignalsProvider.m66003g0();
            }
        }), TuplesKt.m150704a(DefaultLanguageSignal.INSTANCE.m65937a(), new Function0<DefaultLanguageSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$44
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DefaultLanguageSignal invoke() {
                return fingerprintingSignalsProvider.m65975E();
            }
        }));
        ArrayList arrayList = new ArrayList();
        for (Pair pair : listQ) {
            StabilityLevel stabilityLevel3 = stabilityLevel2;
            FingerprintingSignal fingerprintingSignalM66379a = f72353a.m66379a(version, stabilityLevel3, (FingerprintingSignal.Info) pair.m150681e(), (Function0) pair.m150682f());
            if (fingerprintingSignalM66379a != null) {
                arrayList.add(fingerprintingSignalM66379a);
            }
            stabilityLevel2 = stabilityLevel3;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final List m66381c(final FingerprintingSignalsProvider fingerprintingSignalsProvider, Fingerprinter.Version version, StabilityLevel stabilityLevel) {
        Intrinsics.m151744j(fingerprintingSignalsProvider, "<this>");
        Intrinsics.m151744j(version, "version");
        Intrinsics.m151744j(stabilityLevel, "stabilityLevel");
        if (version.compareTo(Fingerprinter.Version.INSTANCE.m65836a()) >= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        List<Pair> listQ = WhenMappings.f72354a[version.ordinal()] == 1 ? CollectionsKt.m151045q(TuplesKt.m150704a(ManufacturerNameSignal.INSTANCE.m66142a(), new Function0<ManufacturerNameSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ManufacturerNameSignal invoke() {
                return fingerprintingSignalsProvider.m65987Q();
            }
        }), TuplesKt.m150704a(ModelNameSignal.INSTANCE.m66145a(), new Function0<ModelNameSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ModelNameSignal invoke() {
                return fingerprintingSignalsProvider.m65988R();
            }
        }), TuplesKt.m150704a(TotalRamSignal.INSTANCE.m66193a(), new Function0<TotalRamSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TotalRamSignal invoke() {
                return fingerprintingSignalsProvider.m66005i0();
            }
        }), TuplesKt.m150704a(TotalInternalStorageSpaceSignal.INSTANCE.m66190a(), new Function0<TotalInternalStorageSpaceSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TotalInternalStorageSpaceSignal invoke() {
                return fingerprintingSignalsProvider.m66004h0();
            }
        }), TuplesKt.m150704a(ProcCpuInfoSignal.INSTANCE.m66148a(), new Function0<ProcCpuInfoSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ProcCpuInfoSignal invoke() {
                return fingerprintingSignalsProvider.m65989S();
            }
        }), TuplesKt.m150704a(SensorsSignal.INSTANCE.m66172a(), new Function0<SensorsSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$6
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SensorsSignal invoke() {
                return fingerprintingSignalsProvider.m65997a0();
            }
        }), TuplesKt.m150704a(InputDevicesSignal.INSTANCE.m66130a(), new Function0<InputDevicesSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$7
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final InputDevicesSignal invoke() {
                return fingerprintingSignalsProvider.m65984N();
            }
        })) : (version.compareTo(Fingerprinter.Version.V_3) > 0 || version.compareTo(Fingerprinter.Version.V_2) < 0) ? CollectionsKt.m151045q(TuplesKt.m150704a(ManufacturerNameSignal.INSTANCE.m66142a(), new Function0<ManufacturerNameSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$21
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ManufacturerNameSignal invoke() {
                return fingerprintingSignalsProvider.m65987Q();
            }
        }), TuplesKt.m150704a(ModelNameSignal.INSTANCE.m66145a(), new Function0<ModelNameSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$22
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ModelNameSignal invoke() {
                return fingerprintingSignalsProvider.m65988R();
            }
        }), TuplesKt.m150704a(TotalRamSignal.INSTANCE.m66193a(), new Function0<TotalRamSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$23
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TotalRamSignal invoke() {
                return fingerprintingSignalsProvider.m66005i0();
            }
        }), TuplesKt.m150704a(TotalInternalStorageSpaceSignal.INSTANCE.m66190a(), new Function0<TotalInternalStorageSpaceSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$24
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TotalInternalStorageSpaceSignal invoke() {
                return fingerprintingSignalsProvider.m66004h0();
            }
        }), TuplesKt.m150704a(ProcCpuInfoSignal.INSTANCE.m66148a(), new Function0<ProcCpuInfoSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$25
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ProcCpuInfoSignal invoke() {
                return fingerprintingSignalsProvider.m65989S();
            }
        }), TuplesKt.m150704a(ProcCpuInfoV2Signal.INSTANCE.m66151a(), new Function0<ProcCpuInfoV2Signal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$26
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ProcCpuInfoV2Signal invoke() {
                return fingerprintingSignalsProvider.m65990T();
            }
        }), TuplesKt.m150704a(SensorsSignal.INSTANCE.m66172a(), new Function0<SensorsSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$27
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SensorsSignal invoke() {
                return fingerprintingSignalsProvider.m65997a0();
            }
        }), TuplesKt.m150704a(InputDevicesSignal.INSTANCE.m66130a(), new Function0<InputDevicesSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$28
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final InputDevicesSignal invoke() {
                return fingerprintingSignalsProvider.m65984N();
            }
        }), TuplesKt.m150704a(InputDevicesV2Signal.INSTANCE.m66133a(), new Function0<InputDevicesV2Signal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$29
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final InputDevicesV2Signal invoke() {
                return fingerprintingSignalsProvider.m65985O();
            }
        }), TuplesKt.m150704a(BatteryHealthSignal.INSTANCE.m65916a(), new Function0<BatteryHealthSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$30
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final BatteryHealthSignal invoke() {
                return fingerprintingSignalsProvider.m66018x();
            }
        }), TuplesKt.m150704a(BatteryFullCapacitySignal.INSTANCE.m65913a(), new Function0<BatteryFullCapacitySignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$31
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final BatteryFullCapacitySignal invoke() {
                return fingerprintingSignalsProvider.m66017w();
            }
        }), TuplesKt.m150704a(CameraListSignal.INSTANCE.m65919a(), new Function0<CameraListSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$32
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CameraListSignal invoke() {
                return fingerprintingSignalsProvider.m66019y();
            }
        }), TuplesKt.m150704a(GlesVersionSignal.INSTANCE.m66124a(), new Function0<GlesVersionSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$33
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final GlesVersionSignal invoke() {
                return fingerprintingSignalsProvider.m65982L();
            }
        }), TuplesKt.m150704a(AbiTypeSignal.INSTANCE.m65892a(), new Function0<AbiTypeSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$34
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AbiTypeSignal invoke() {
                return fingerprintingSignalsProvider.m66010p();
            }
        }), TuplesKt.m150704a(CoresCountSignal.INSTANCE.m65925a(), new Function0<CoresCountSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$35
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CoresCountSignal invoke() {
                return fingerprintingSignalsProvider.m65971A();
            }
        })) : CollectionsKt.m151045q(TuplesKt.m150704a(ManufacturerNameSignal.INSTANCE.m66142a(), new Function0<ManufacturerNameSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$8
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ManufacturerNameSignal invoke() {
                return fingerprintingSignalsProvider.m65987Q();
            }
        }), TuplesKt.m150704a(ModelNameSignal.INSTANCE.m66145a(), new Function0<ModelNameSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$9
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ModelNameSignal invoke() {
                return fingerprintingSignalsProvider.m65988R();
            }
        }), TuplesKt.m150704a(TotalRamSignal.INSTANCE.m66193a(), new Function0<TotalRamSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$10
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TotalRamSignal invoke() {
                return fingerprintingSignalsProvider.m66005i0();
            }
        }), TuplesKt.m150704a(TotalInternalStorageSpaceSignal.INSTANCE.m66190a(), new Function0<TotalInternalStorageSpaceSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$11
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TotalInternalStorageSpaceSignal invoke() {
                return fingerprintingSignalsProvider.m66004h0();
            }
        }), TuplesKt.m150704a(ProcCpuInfoSignal.INSTANCE.m66148a(), new Function0<ProcCpuInfoSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$12
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ProcCpuInfoSignal invoke() {
                return fingerprintingSignalsProvider.m65989S();
            }
        }), TuplesKt.m150704a(SensorsSignal.INSTANCE.m66172a(), new Function0<SensorsSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$13
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SensorsSignal invoke() {
                return fingerprintingSignalsProvider.m65997a0();
            }
        }), TuplesKt.m150704a(InputDevicesSignal.INSTANCE.m66130a(), new Function0<InputDevicesSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$14
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final InputDevicesSignal invoke() {
                return fingerprintingSignalsProvider.m65984N();
            }
        }), TuplesKt.m150704a(BatteryFullCapacitySignal.INSTANCE.m65913a(), new Function0<BatteryFullCapacitySignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$15
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final BatteryFullCapacitySignal invoke() {
                return fingerprintingSignalsProvider.m66017w();
            }
        }), TuplesKt.m150704a(BatteryHealthSignal.INSTANCE.m65916a(), new Function0<BatteryHealthSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$16
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final BatteryHealthSignal invoke() {
                return fingerprintingSignalsProvider.m66018x();
            }
        }), TuplesKt.m150704a(GlesVersionSignal.INSTANCE.m66124a(), new Function0<GlesVersionSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$17
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final GlesVersionSignal invoke() {
                return fingerprintingSignalsProvider.m65982L();
            }
        }), TuplesKt.m150704a(AbiTypeSignal.INSTANCE.m65892a(), new Function0<AbiTypeSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$18
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AbiTypeSignal invoke() {
                return fingerprintingSignalsProvider.m66010p();
            }
        }), TuplesKt.m150704a(CoresCountSignal.INSTANCE.m65925a(), new Function0<CoresCountSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$19
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CoresCountSignal invoke() {
                return fingerprintingSignalsProvider.m65971A();
            }
        }), TuplesKt.m150704a(CameraListSignal.INSTANCE.m65919a(), new Function0<CameraListSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$20
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CameraListSignal invoke() {
                return fingerprintingSignalsProvider.m66019y();
            }
        }));
        ArrayList arrayList = new ArrayList();
        for (Pair pair : listQ) {
            FingerprintingSignal fingerprintingSignalM66379a = f72353a.m66379a(version, stabilityLevel, (FingerprintingSignal.Info) pair.m150681e(), (Function0) pair.m150682f());
            if (fingerprintingSignalM66379a != null) {
                arrayList.add(fingerprintingSignalM66379a);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final List m66382d(final FingerprintingSignalsProvider fingerprintingSignalsProvider, Fingerprinter.Version version, StabilityLevel stabilityLevel) {
        Intrinsics.m151744j(fingerprintingSignalsProvider, "<this>");
        Intrinsics.m151744j(version, "version");
        Intrinsics.m151744j(stabilityLevel, "stabilityLevel");
        if (version.compareTo(Fingerprinter.Version.INSTANCE.m65836a()) >= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int[] iArr = WhenMappings.f72354a;
        if (iArr[version.ordinal()] == 1) {
            stabilityLevel = StabilityLevel.UNIQUE;
        }
        List<Pair> listE = iArr[version.ordinal()] == 1 ? CollectionsKt.m151033e(TuplesKt.m150704a(ApplicationsListSignal.INSTANCE.m65907a(), new Function0<ApplicationsListSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getInstalledAppsSignals$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ApplicationsListSignal invoke() {
                return fingerprintingSignalsProvider.m66015u();
            }
        })) : CollectionsKt.m151045q(TuplesKt.m150704a(ApplicationsListSignal.INSTANCE.m65907a(), new Function0<ApplicationsListSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getInstalledAppsSignals$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ApplicationsListSignal invoke() {
                return fingerprintingSignalsProvider.m66015u();
            }
        }), TuplesKt.m150704a(SystemApplicationsListSignal.INSTANCE.m66175a(), new Function0<SystemApplicationsListSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getInstalledAppsSignals$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SystemApplicationsListSignal invoke() {
                return fingerprintingSignalsProvider.m65999c0();
            }
        }));
        ArrayList arrayList = new ArrayList();
        for (Pair pair : listE) {
            FingerprintingSignal fingerprintingSignalM66379a = f72353a.m66379a(version, stabilityLevel, (FingerprintingSignal.Info) pair.m150681e(), (Function0) pair.m150682f());
            if (fingerprintingSignalM66379a != null) {
                arrayList.add(fingerprintingSignalM66379a);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final List m66383e(final FingerprintingSignalsProvider fingerprintingSignalsProvider, Fingerprinter.Version version, StabilityLevel stabilityLevel) {
        Intrinsics.m151744j(fingerprintingSignalsProvider, "<this>");
        Intrinsics.m151744j(version, "version");
        Intrinsics.m151744j(stabilityLevel, "stabilityLevel");
        if (version.compareTo(Fingerprinter.Version.INSTANCE.m65836a()) >= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        List<Pair> listE = WhenMappings.f72354a[version.ordinal()] == 1 ? CollectionsKt.m151033e(TuplesKt.m150704a(FingerprintSignal.INSTANCE.m65952a(), new Function0<FingerprintSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getOsBuildSignals$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final FingerprintSignal invoke() {
                return fingerprintingSignalsProvider.m65980J();
            }
        })) : CollectionsKt.m151045q(TuplesKt.m150704a(AndroidVersionSignal.INSTANCE.m65904a(), new Function0<AndroidVersionSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getOsBuildSignals$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AndroidVersionSignal invoke() {
                return fingerprintingSignalsProvider.m66014t();
            }
        }), TuplesKt.m150704a(SdkVersionSignal.INSTANCE.m66166a(), new Function0<SdkVersionSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getOsBuildSignals$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SdkVersionSignal invoke() {
                return fingerprintingSignalsProvider.m65995Y();
            }
        }), TuplesKt.m150704a(KernelVersionSignal.INSTANCE.m66139a(), new Function0<KernelVersionSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getOsBuildSignals$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final KernelVersionSignal invoke() {
                return fingerprintingSignalsProvider.m65986P();
            }
        }), TuplesKt.m150704a(EncryptionStatusSignal.INSTANCE.m65943a(), new Function0<EncryptionStatusSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getOsBuildSignals$5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final EncryptionStatusSignal invoke() {
                return fingerprintingSignalsProvider.m65977G();
            }
        }), TuplesKt.m150704a(SecurityProvidersSignal.INSTANCE.m66169a(), new Function0<SecurityProvidersSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getOsBuildSignals$6
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SecurityProvidersSignal invoke() {
                return fingerprintingSignalsProvider.m65996Z();
            }
        }), TuplesKt.m150704a(CodecListSignal.INSTANCE.m65922a(), new Function0<CodecListSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getOsBuildSignals$7
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CodecListSignal invoke() {
                return fingerprintingSignalsProvider.m66020z();
            }
        }));
        ArrayList arrayList = new ArrayList();
        for (Pair pair : listE) {
            FingerprintingSignal fingerprintingSignalM66379a = f72353a.m66379a(version, stabilityLevel, (FingerprintingSignal.Info) pair.m150681e(), (Function0) pair.m150682f());
            if (fingerprintingSignalM66379a != null) {
                arrayList.add(fingerprintingSignalM66379a);
            }
        }
        return arrayList;
    }
}
