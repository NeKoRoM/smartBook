package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.billinginterface.internal.BillingInfo;
import io.appmetrica.analytics.billinginterface.internal.ProductType;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.b3 */
/* JADX INFO: loaded from: classes7.dex */
public final class C23987b3 implements ProtobufConverter {
    /* JADX INFO: renamed from: a */
    public static C24461t2 m144888a(BillingInfo billingInfo) {
        C24461t2 c24461t2 = new C24461t2();
        int i3 = AbstractC23960a3.f164335a[billingInfo.type.ordinal()];
        int i4 = 2;
        if (i3 != 1) {
            i4 = i3 != 2 ? 1 : 3;
        }
        c24461t2.f165749a = i4;
        c24461t2.f165750b = billingInfo.productId;
        c24461t2.f165751c = billingInfo.purchaseToken;
        c24461t2.f165752d = billingInfo.purchaseTime;
        c24461t2.f165753e = billingInfo.sendTime;
        return c24461t2;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final /* bridge */ /* synthetic */ Object fromModel(Object obj) {
        return m144888a((BillingInfo) obj);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        ProductType productType;
        C24461t2 c24461t2 = (C24461t2) obj;
        int i3 = c24461t2.f165749a;
        if (i3 != 2) {
            productType = i3 != 3 ? ProductType.UNKNOWN : ProductType.SUBS;
        } else {
            productType = ProductType.INAPP;
        }
        return new BillingInfo(productType, c24461t2.f165750b, c24461t2.f165751c, c24461t2.f165752d, c24461t2.f165753e);
    }
}
