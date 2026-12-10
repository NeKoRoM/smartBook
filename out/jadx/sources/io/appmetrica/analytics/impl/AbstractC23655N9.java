package io.appmetrica.analytics.impl;

import android.content.pm.FeatureInfo;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.N9 */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC23655N9 {
    /* JADX INFO: renamed from: a */
    public final C23679O9 m144404a(@NonNull FeatureInfo featureInfo) {
        int i3;
        if (featureInfo.name == null && (i3 = featureInfo.reqGlEsVersion) != 0) {
            return new C23679O9("openGlFeature", i3, (featureInfo.flags & 1) != 0);
        }
        return mo144346b(featureInfo);
    }

    /* JADX INFO: renamed from: b */
    public abstract C23679O9 mo144346b(FeatureInfo featureInfo);
}
