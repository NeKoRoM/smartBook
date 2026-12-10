package com.json;

import com.json.mediationsdk.IronSource;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.q2 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\b"}, m150671d2 = {"Lcom/ironsource/q2;", "", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "adUnit", "Lcom/ironsource/ad$a;", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13934q2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C13934q2 f102604a = new C13934q2();

    /* JADX INFO: renamed from: com.ironsource.q2$a */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f102605a;

        static {
            int[] iArr = new int[IronSource.AD_UNIT.values().length];
            try {
                iArr[IronSource.AD_UNIT.REWARDED_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IronSource.AD_UNIT.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IronSource.AD_UNIT.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IronSource.AD_UNIT.NATIVE_AD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f102605a = iArr;
        }
    }

    private C13934q2() {
    }

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final C12918ad.a m97565a(@NotNull IronSource.AD_UNIT adUnit) {
        Intrinsics.m151744j(adUnit, "adUnit");
        int i3 = a.f102605a[adUnit.ordinal()];
        if (i3 == 1) {
            return C12918ad.a.REWARDED_VIDEO;
        }
        if (i3 == 2) {
            return C12918ad.a.INTERSTITIAL;
        }
        if (i3 == 3) {
            return C12918ad.a.BANNER;
        }
        if (i3 == 4) {
            return C12918ad.a.NATIVE_AD;
        }
        throw new NoWhenBranchMatchedException();
    }
}
