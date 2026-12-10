package io.appmetrica.analytics.impl;

import android.annotation.TargetApi;
import android.content.pm.FeatureInfo;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.L9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C23607L9 extends AbstractC23655N9 {
    @Override // io.appmetrica.analytics.impl.AbstractC23655N9
    @TargetApi(24)
    /* JADX INFO: renamed from: b */
    public final C23679O9 mo144346b(@NonNull FeatureInfo featureInfo) {
        return new C23679O9(featureInfo.name, featureInfo.version, (featureInfo.flags & 1) != 0);
    }
}
