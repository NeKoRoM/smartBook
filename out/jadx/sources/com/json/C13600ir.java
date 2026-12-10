package com.json;

import com.json.mediationsdk.IronSource;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.ir */
/* JADX INFO: loaded from: classes9.dex */
class C13600ir implements InterfaceC13800mg, InterfaceC13800mg.a {

    /* JADX INFO: renamed from: c */
    private static final int f100742c = 1;

    /* JADX INFO: renamed from: a */
    private final Map<IronSource.AD_UNIT, Integer> f100743a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final C13363cj f100744b = new C13363cj();

    /* JADX INFO: renamed from: com.ironsource.ir$a */
    /* JADX INFO: loaded from: classes14.dex */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f100745a;

        static {
            int[] iArr = new int[IronSource.AD_UNIT.values().length];
            f100745a = iArr;
            try {
                iArr[IronSource.AD_UNIT.REWARDED_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f100745a[IronSource.AD_UNIT.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f100745a[IronSource.AD_UNIT.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f100745a[IronSource.AD_UNIT.NATIVE_AD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    C13600ir() {
        for (IronSource.AD_UNIT ad_unit : IronSource.AD_UNIT.values()) {
            m95404a(ad_unit, 1);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m95404a(@NotNull IronSource.AD_UNIT ad_unit, int i3) {
        this.f100743a.put(ad_unit, Integer.valueOf(i3));
        int i4 = a.f100745a[ad_unit.ordinal()];
        if (i4 == 1) {
            this.f100744b.m93974d(i3);
            return;
        }
        if (i4 == 2) {
            this.f100744b.m93972b(i3);
        } else if (i4 == 3) {
            this.f100744b.m93971a(i3);
        } else {
            if (i4 != 4) {
                return;
            }
            this.f100744b.m93973c(i3);
        }
    }

    @Override // com.json.InterfaceC13800mg
    /* JADX INFO: renamed from: a */
    public synchronized int mo95405a(IronSource.AD_UNIT ad_unit) {
        int iIntValue = -1;
        if (ad_unit == null) {
            return -1;
        }
        Integer num = this.f100743a.get(ad_unit);
        if (num != null) {
            iIntValue = num.intValue();
        }
        return iIntValue;
    }

    @Override // com.json.InterfaceC13800mg.a
    /* JADX INFO: renamed from: b */
    public synchronized void mo95406b(IronSource.AD_UNIT ad_unit) {
        if (ad_unit == null) {
            return;
        }
        m95404a(ad_unit, this.f100743a.get(ad_unit).intValue() + 1);
    }
}
