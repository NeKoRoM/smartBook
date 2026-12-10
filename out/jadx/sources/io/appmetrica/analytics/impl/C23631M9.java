package io.appmetrica.analytics.impl;

import android.content.pm.FeatureInfo;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.M9 */
/* JADX INFO: loaded from: classes11.dex */
public final class C23631M9 extends AbstractC23655N9 {
    @Override // io.appmetrica.analytics.impl.AbstractC23655N9
    /* JADX INFO: renamed from: b */
    public final C23679O9 mo144346b(@NonNull FeatureInfo featureInfo) {
        return new C23679O9(featureInfo.name, -1, (featureInfo.flags & 1) != 0);
    }
}
