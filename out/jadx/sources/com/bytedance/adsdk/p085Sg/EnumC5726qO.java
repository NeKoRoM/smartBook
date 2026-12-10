package com.bytedance.adsdk.p085Sg;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.qO */
/* JADX INFO: loaded from: classes11.dex */
public enum EnumC5726qO {
    AUTOMATIC,
    HARDWARE,
    SOFTWARE;

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.qO$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] YFl;

        static {
            int[] iArr = new int[EnumC5726qO.values().length];
            YFl = iArr;
            try {
                iArr[EnumC5726qO.HARDWARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                YFl[EnumC5726qO.SOFTWARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                YFl[EnumC5726qO.AUTOMATIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public boolean YFl(int i3, boolean z2, int i4) {
        int i5 = AnonymousClass1.YFl[ordinal()];
        if (i5 == 1) {
            return false;
        }
        if (i5 != 2) {
            return (z2 && i3 < 28) || i4 > 4 || i3 <= 25;
        }
        return true;
    }
}
