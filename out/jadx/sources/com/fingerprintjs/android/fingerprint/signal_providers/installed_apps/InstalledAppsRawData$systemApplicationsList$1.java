package com.fingerprintjs.android.fingerprint.signal_providers.installed_apps;

import com.fingerprintjs.android.fingerprint.info_providers.PackageInfo;
import com.fingerprintjs.android.fingerprint.signal_providers.IdentificationSignal;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"com/fingerprintjs/android/fingerprint/signal_providers/installed_apps/InstalledAppsRawData$systemApplicationsList$1", "Lcom/fingerprintjs/android/fingerprint/signal_providers/IdentificationSignal;", "", "Lcom/fingerprintjs/android/fingerprint/info_providers/PackageInfo;", "", "toString", "()Ljava/lang/String;", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class InstalledAppsRawData$systemApplicationsList$1 extends IdentificationSignal<List<? extends PackageInfo>> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ InstalledAppsRawData f72333b;

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator it = CollectionsKt.m151116d1(this.f72333b.getSystemApplicationsList(), new Comparator() { // from class: com.fingerprintjs.android.fingerprint.signal_providers.installed_apps.InstalledAppsRawData$systemApplicationsList$1$toString$$inlined$sortedBy$1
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
}
