package kotlin.reflect.jvm.internal.impl.types.model;

import com.unity3d.services.ads.gmascar.utils.ScarConstants;

/* JADX INFO: loaded from: classes6.dex */
public enum TypeVariance {
    IN(ScarConstants.IN_SIGNAL_KEY),
    OUT("out"),
    INV("");


    /* JADX INFO: renamed from: b */
    private final String f180095b;

    TypeVariance(String str) {
        this.f180095b = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f180095b;
    }
}
