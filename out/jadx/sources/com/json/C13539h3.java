package com.json;

import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.impressionData.ImpressionData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.h3 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\t\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0018\u0010\t\u001a\u00060\u0006j\u0002`\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\b¨\u0006\f"}, m150671d2 = {"Lcom/ironsource/h3;", "Lcom/ironsource/i3;", "Lcom/ironsource/e3;", "eventBaseData", "Lcom/ironsource/j3;", "a", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "Lcom/unity3d/ironsourceads/internal/AdFormat;", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT, "<init>", "(Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13539h3 implements InterfaceC13576i3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final IronSource.AD_UNIT adFormat;

    /* JADX INFO: renamed from: com.ironsource.h3$a */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f100455a;

        static {
            int[] iArr = new int[IronSource.AD_UNIT.values().length];
            try {
                iArr[IronSource.AD_UNIT.INTERSTITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IronSource.AD_UNIT.REWARDED_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IronSource.AD_UNIT.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f100455a = iArr;
        }
    }

    public C13539h3(@NotNull IronSource.AD_UNIT adFormat) {
        Intrinsics.m151744j(adFormat, "adFormat");
        this.adFormat = adFormat;
    }

    @Override // com.json.InterfaceC13576i3
    @NotNull
    /* JADX INFO: renamed from: a */
    public InterfaceC13612j3 mo94973a(@NotNull InterfaceC13421e3 eventBaseData) {
        Intrinsics.m151744j(eventBaseData, "eventBaseData");
        int i3 = a.f100455a[this.adFormat.ordinal()];
        if (i3 == 1) {
            return new C13480fi(eventBaseData);
        }
        if (i3 == 2) {
            return new C13846np(eventBaseData);
        }
        if (i3 == 3) {
            return new C13652k6(eventBaseData);
        }
        throw new IllegalArgumentException("Unsupported ad format: " + this.adFormat);
    }
}
