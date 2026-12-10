package com.fingerprintjs.android.fingerprint.signal_providers.os_build;

import com.fingerprintjs.android.fingerprint.signal_providers.IdentificationSignal;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\n\u0018\u00002\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u0001J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"com/fingerprintjs/android/fingerprint/signal_providers/os_build/OsBuildRawData$securityProviders$1", "Lcom/fingerprintjs/android/fingerprint/signal_providers/IdentificationSignal;", "", "Lkotlin/Pair;", "", "toString", "()Ljava/lang/String;", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class OsBuildRawData$securityProviders$1 extends IdentificationSignal<List<? extends Pair<? extends String, ? extends String>>> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ OsBuildRawData f72348b;

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Pair pair : this.f72348b.getSecurityProvidersData()) {
            sb.append((String) pair.m150681e());
            sb.append((String) pair.m150682f());
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "sb.toString()");
        return string;
    }
}
