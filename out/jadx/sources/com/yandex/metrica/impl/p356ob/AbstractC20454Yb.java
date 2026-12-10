package com.yandex.metrica.impl.p356ob;

import android.annotation.TargetApi;
import android.content.pm.FeatureInfo;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Yb */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC20454Yb {

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Yb$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static class a extends AbstractC20454Yb {
        @Override // com.yandex.metrica.impl.p356ob.AbstractC20454Yb
        @TargetApi(24)
        /* JADX INFO: renamed from: b */
        public C20479Zb mo131652b(@NonNull FeatureInfo featureInfo) {
            return new C20479Zb(featureInfo.name, featureInfo.version, m131653c(featureInfo));
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Yb$b */
    /* JADX INFO: loaded from: classes14.dex */
    public static class b extends AbstractC20454Yb {
        @Override // com.yandex.metrica.impl.p356ob.AbstractC20454Yb
        /* JADX INFO: renamed from: b */
        public C20479Zb mo131652b(@NonNull FeatureInfo featureInfo) {
            return new C20479Zb(featureInfo.name, -1, m131653c(featureInfo));
        }
    }

    /* JADX INFO: renamed from: a */
    public C20479Zb m131651a(@NonNull FeatureInfo featureInfo) {
        int i3;
        if (featureInfo.name == null && (i3 = featureInfo.reqGlEsVersion) != 0) {
            return new C20479Zb("openGlFeature", i3, m131653c(featureInfo));
        }
        return mo131652b(featureInfo);
    }

    /* JADX INFO: renamed from: b */
    protected abstract C20479Zb mo131652b(FeatureInfo featureInfo);

    /* JADX INFO: renamed from: c */
    boolean m131653c(FeatureInfo featureInfo) {
        return (featureInfo.flags & 1) != 0;
    }
}
