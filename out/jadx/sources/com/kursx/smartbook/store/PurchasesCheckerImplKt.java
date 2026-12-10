package com.kursx.smartbook.store;

import com.android.billingclient.api.ProductDetails;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"", "Lcom/android/billingclient/api/ProductDetails$SubscriptionOfferDetails;", "a", "(Ljava/util/List;)Lcom/android/billingclient/api/ProductDetails$SubscriptionOfferDetails;", "store_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PurchasesCheckerImplKt {
    /* JADX INFO: renamed from: a */
    public static final ProductDetails.SubscriptionOfferDetails m109363a(List list) {
        Object next;
        ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails;
        Intrinsics.m151744j(list, "<this>");
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            subscriptionOfferDetails = (ProductDetails.SubscriptionOfferDetails) next;
            if (subscriptionOfferDetails.getOfferId() == null) {
                break;
            }
        } while (!Intrinsics.m151739e(subscriptionOfferDetails.getOfferId(), "default"));
        ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails2 = (ProductDetails.SubscriptionOfferDetails) next;
        return subscriptionOfferDetails2 == null ? (ProductDetails.SubscriptionOfferDetails) CollectionsKt.m151152w0(list) : subscriptionOfferDetails2;
    }
}
