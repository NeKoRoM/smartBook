package com.fingerprintjs.android.fingerprint.fingerprinting_signals;

import com.fingerprintjs.android.fingerprint.Fingerprinter;
import com.fingerprintjs.android.fingerprint.info_providers.CpuInfo;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/ProcCpuInfoV2Signal;", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignal;", "Lcom/fingerprintjs/android/fingerprint/info_providers/CpuInfo;", "value", "<init>", "(Lcom/fingerprintjs/android/fingerprint/info_providers/CpuInfo;)V", "", "a", "()Ljava/lang/String;", "Lcom/fingerprintjs/android/fingerprint/info_providers/CpuInfo;", "c", "()Lcom/fingerprintjs/android/fingerprint/info_providers/CpuInfo;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ProcCpuInfoV2Signal extends FingerprintingSignal<CpuInfo> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final FingerprintingSignal.Info f72096c = new FingerprintingSignal.Info(Fingerprinter.Version.V_4, null, StabilityLevel.STABLE);

    /* JADX INFO: renamed from: d */
    private static final Set f72097d = SetsKt.m151241d("processor");

    /* JADX INFO: renamed from: e */
    private static final Set f72098e = SetsKt.m151246i("bogomips", "cpu mhz");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CpuInfo value;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\f¨\u0006\u000e"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/ProcCpuInfoV2Signal$Companion;", "", "<init>", "()V", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignal$Info;", "info", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignal$Info;", "a", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignal$Info;", "", "", "CPUINFO_IGNORED_COMMON_PROPS", "Ljava/util/Set;", "CPUINFO_IGNORED_PER_PROC_PROPS", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final FingerprintingSignal.Info m66151a() {
            return ProcCpuInfoV2Signal.f72096c;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcCpuInfoV2Signal(CpuInfo value) {
        super(null);
        Intrinsics.m151744j(value, "value");
        List commonInfo = value.getCommonInfo();
        ArrayList arrayList = new ArrayList();
        for (Object obj : commonInfo) {
            Set set = f72097d;
            String lowerCase = ((String) ((Pair) obj).m150681e()).toLowerCase(Locale.ROOT);
            Intrinsics.m151743i(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            if (!set.contains(lowerCase)) {
                arrayList.add(obj);
            }
        }
        List<List> perProcessorInfo = value.getPerProcessorInfo();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(perProcessorInfo, 10));
        for (List list : perProcessorInfo) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                Set set2 = f72098e;
                String lowerCase2 = ((String) ((Pair) obj2).m150681e()).toLowerCase(Locale.ROOT);
                Intrinsics.m151743i(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                if (!set2.contains(lowerCase2)) {
                    arrayList3.add(obj2);
                }
            }
            arrayList2.add(arrayList3);
        }
        this.value = value.m66220b(arrayList, arrayList2);
    }

    @Override // com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignal
    /* JADX INFO: renamed from: a */
    public String mo65890a() {
        StringBuilder sb = new StringBuilder();
        sb.append(getValue().getCommonInfo());
        sb.append(getValue().getPerProcessorInfo());
        return sb.toString();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public CpuInfo getValue() {
        return this.value;
    }
}
