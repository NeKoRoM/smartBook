package com.unity3d.services.analytics;

/* JADX INFO: loaded from: classes2.dex */
public enum AcquisitionType {
    SOFT,
    PREMIUM;

    /* JADX INFO: renamed from: com.unity3d.services.analytics.AcquisitionType$1 */
    /* JADX INFO: loaded from: classes11.dex */
    static /* synthetic */ class C187361 {
        static final /* synthetic */ int[] $SwitchMap$com$unity3d$services$analytics$AcquisitionType;

        static {
            int[] iArr = new int[AcquisitionType.values().length];
            $SwitchMap$com$unity3d$services$analytics$AcquisitionType = iArr;
            try {
                iArr[AcquisitionType.SOFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$unity3d$services$analytics$AcquisitionType[AcquisitionType.PREMIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // java.lang.Enum
    public String toString() {
        int i3 = C187361.$SwitchMap$com$unity3d$services$analytics$AcquisitionType[ordinal()];
        if (i3 != 1) {
            return i3 != 2 ? "" : "premium";
        }
        return "soft";
    }
}
