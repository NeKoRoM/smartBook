package com.yandex.metrica.impl.p356ob;

import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchaseHistoryRecord;
import com.android.billingclient.api.SkuDetails;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.yandex.metrica.billing_interface.C19804c;
import com.yandex.metrica.billing_interface.C19805d;
import com.yandex.metrica.billing_interface.EnumC19806e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.l */
/* JADX INFO: loaded from: classes6.dex */
public final class C20792l {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C20792l f148106a = new C20792l();

    private C20792l() {
    }

    /* JADX INFO: renamed from: a */
    private final long m132526a(SkuDetails skuDetails) {
        String freeTrialPeriod = skuDetails.getFreeTrialPeriod();
        Intrinsics.m151743i(freeTrialPeriod, "skuDetails.freeTrialPeriod");
        if (freeTrialPeriod.length() == 0) {
            return skuDetails.getIntroductoryPriceAmountMicros();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: b */
    private final int m132527b(SkuDetails skuDetails) {
        String freeTrialPeriod = skuDetails.getFreeTrialPeriod();
        Intrinsics.m151743i(freeTrialPeriod, "skuDetails.freeTrialPeriod");
        if (freeTrialPeriod.length() == 0) {
            return skuDetails.getIntroductoryPriceCycles();
        }
        return 1;
    }

    /* JADX INFO: renamed from: c */
    private final C19804c m132528c(SkuDetails skuDetails) {
        String freeTrialPeriod = skuDetails.getFreeTrialPeriod();
        Intrinsics.m151743i(freeTrialPeriod, "skuDetails.freeTrialPeriod");
        return freeTrialPeriod.length() == 0 ? C19804c.m129976a(skuDetails.getIntroductoryPricePeriod()) : C19804c.m129976a(skuDetails.getFreeTrialPeriod());
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0045  */
    @NotNull
    /* JADX INFO: renamed from: a */
    public final C19805d m132529a(@NotNull PurchaseHistoryRecord purchasesHistoryRecord, @NotNull SkuDetails skuDetails, @Nullable Purchase purchase) {
        EnumC19806e enumC19806e;
        String originalJson;
        Intrinsics.m151744j(purchasesHistoryRecord, "purchasesHistoryRecord");
        Intrinsics.m151744j(skuDetails, "skuDetails");
        String type = skuDetails.getType();
        Intrinsics.m151743i(type, "skuDetails.type");
        Intrinsics.m151744j(type, "type");
        int iHashCode = type.hashCode();
        if (iHashCode != 3541555) {
            if (iHashCode == 100343516 && type.equals("inapp")) {
                enumC19806e = EnumC19806e.INAPP;
            } else {
                enumC19806e = EnumC19806e.UNKNOWN;
            }
        } else if (type.equals("subs")) {
            enumC19806e = EnumC19806e.SUBS;
        } else {
            enumC19806e = EnumC19806e.UNKNOWN;
        }
        String sku = skuDetails.getSku();
        int quantity = purchasesHistoryRecord.getQuantity();
        long priceAmountMicros = skuDetails.getPriceAmountMicros();
        String priceCurrencyCode = skuDetails.getPriceCurrencyCode();
        long jM132526a = m132526a(skuDetails);
        C19804c c19804cM132528c = m132528c(skuDetails);
        int iM132527b = m132527b(skuDetails);
        C19804c c19804cM129976a = C19804c.m129976a(skuDetails.getSubscriptionPeriod());
        String signature = purchasesHistoryRecord.getSignature();
        String purchaseToken = purchasesHistoryRecord.getPurchaseToken();
        long purchaseTime = purchasesHistoryRecord.getPurchaseTime();
        boolean zIsAutoRenewing = purchase != null ? purchase.isAutoRenewing() : false;
        if (purchase == null || (originalJson = purchase.getOriginalJson()) == null) {
            originalJson = JsonUtils.EMPTY_JSON;
        }
        return new C19805d(enumC19806e, sku, quantity, priceAmountMicros, priceCurrencyCode, jM132526a, c19804cM132528c, iM132527b, c19804cM129976a, signature, purchaseToken, purchaseTime, zIsAutoRenewing, originalJson);
    }
}
