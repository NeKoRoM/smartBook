package io.appmetrica.analytics.adrevenue.fyber.p384v3.impl;

import androidx.annotation.NonNull;
import com.fyber.fairbid.ads.ImpressionData;
import com.fyber.fairbid.ads.PlacementType;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
import io.appmetrica.analytics.modulesapi.internal.client.ClientContext;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenue;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueProcessor;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueReporter;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdType;
import java.math.BigDecimal;
import java.util.Currency;

/* JADX INFO: renamed from: io.appmetrica.analytics.adrevenue.fyber.v3.impl.c */
/* JADX INFO: loaded from: classes10.dex */
public final class C23256c implements ModuleAdRevenueProcessor {

    /* JADX INFO: renamed from: a */
    public final C23255b f162651a;

    /* JADX INFO: renamed from: b */
    public final ClientContext f162652b;

    public C23256c(@NonNull C23255b c23255b, @NonNull ClientContext clientContext) {
        this.f162651a = c23255b;
        this.f162652b = clientContext;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueProcessor
    @NonNull
    public final String getDescription() {
        return "Fyber";
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueProcessor
    public final boolean process(Object... objArr) {
        ModuleAdType moduleAdType;
        if (!ReflectionUtils.isArgumentsOfClasses(objArr, ImpressionData.class)) {
            return false;
        }
        ImpressionData impressionData = (ImpressionData) objArr[0];
        ModuleAdRevenueReporter adRevenueReporter = this.f162652b.getModuleAdRevenueContext().getAdRevenueReporter();
        this.f162651a.getClass();
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(WrapUtils.getFiniteDoubleOrDefault(impressionData.getNetPayout(), 0.0d));
        Currency currency = Currency.getInstance(impressionData.getCurrency());
        PlacementType placementType = impressionData.getPlacementType();
        if (placementType == null) {
            moduleAdType = null;
        } else {
            int i3 = AbstractC23254a.f162650a[placementType.ordinal()];
            if (i3 == 1) {
                moduleAdType = ModuleAdType.BANNER;
            } else if (i3 != 2) {
                moduleAdType = i3 != 3 ? ModuleAdType.OTHER : ModuleAdType.INTERSTITIAL;
            } else {
                moduleAdType = ModuleAdType.REWARDED;
            }
        }
        adRevenueReporter.reportAutoAdRevenue(new ModuleAdRevenue(bigDecimalValueOf, currency, moduleAdType, impressionData.getDemandSource(), impressionData.getCreativeId(), null, null, null, impressionData.getPriceAccuracy().toString(), null, true));
        LoggerStorage.getMainPublicOrAnonymousLogger().info("Ad Revenue from Fyber was reported", new Object[0]);
        return true;
    }
}
