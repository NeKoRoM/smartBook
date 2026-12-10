package com.kursx.smartbook.store;

import com.android.billingclient.api.Purchase;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/android/billingclient/api/Purchase;", "", "a", "(Lcom/android/billingclient/api/Purchase;)Ljava/lang/String;", "store_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class BillingManagerKt {
    /* JADX INFO: renamed from: a */
    public static final String m109286a(Purchase purchase) {
        Intrinsics.m151744j(purchase, "<this>");
        ArrayList<String> skus = purchase.getSkus();
        Intrinsics.m151743i(skus, "getSkus(...)");
        Object objU0 = CollectionsKt.m151148u0(skus);
        Intrinsics.m151741g(objU0);
        return (String) objU0;
    }
}
