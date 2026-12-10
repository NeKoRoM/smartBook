package com.fingerprintjs.android.fingerprint.fingerprinting_signals;

import com.fingerprintjs.android.fingerprint.Fingerprinter;
import com.fingerprintjs.android.fingerprint.info_providers.PackageInfo;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \r2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001\u000eB\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/SystemApplicationsListSignal;", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignal;", "", "Lcom/fingerprintjs/android/fingerprint/info_providers/PackageInfo;", "value", "<init>", "(Ljava/util/List;)V", "", "a", "()Ljava/lang/String;", "Ljava/util/List;", "c", "()Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SystemApplicationsListSignal extends FingerprintingSignal<List<? extends PackageInfo>> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final FingerprintingSignal.Info f72122c = new FingerprintingSignal.Info(Fingerprinter.Version.V_2, null, StabilityLevel.OPTIMAL);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final List value;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/SystemApplicationsListSignal$Companion;", "", "<init>", "()V", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignal$Info;", "info", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignal$Info;", "a", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignal$Info;", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final FingerprintingSignal.Info m66175a() {
            return SystemApplicationsListSignal.f72122c;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SystemApplicationsListSignal(List value) {
        super(null);
        Intrinsics.m151744j(value, "value");
        this.value = value;
    }

    @Override // com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignal
    /* JADX INFO: renamed from: a */
    public String mo65890a() {
        StringBuilder sb = new StringBuilder();
        Iterator it = CollectionsKt.m151116d1(getValue(), new Comparator() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.SystemApplicationsListSignal$getHashableString$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ComparisonsKt.m151394d(((PackageInfo) obj).getCom.unity3d.ads.core.domain.HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME java.lang.String(), ((PackageInfo) obj2).getCom.unity3d.ads.core.domain.HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME java.lang.String());
            }
        }).iterator();
        while (it.hasNext()) {
            sb.append(((PackageInfo) it.next()).getCom.unity3d.ads.core.domain.HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME java.lang.String());
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "sb.toString()");
        return string;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public List getValue() {
        return this.value;
    }
}
