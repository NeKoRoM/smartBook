package io.appmetrica.analytics.billingv6.impl;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.PurchaseHistoryRecord;
import io.appmetrica.analytics.billinginterface.internal.BillingInfo;
import io.appmetrica.analytics.billinginterface.internal.ProductType;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.appmetrica.analytics.billingv6.impl.l */
/* JADX INFO: loaded from: classes7.dex */
public final class C23274l extends SafeRunnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23278p f162695a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BillingResult f162696b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List f162697c;

    public C23274l(C23278p c23278p, BillingResult billingResult, List list) {
        this.f162695a = c23278p;
        this.f162696b = billingResult;
        this.f162697c = list;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        C23278p c23278p = this.f162695a;
        BillingResult billingResult = this.f162696b;
        List<PurchaseHistoryRecord> list = this.f162697c;
        c23278p.getClass();
        if (billingResult.getResponseCode() == 0 && list != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (PurchaseHistoryRecord purchaseHistoryRecord : list) {
                for (String str : purchaseHistoryRecord.getProducts()) {
                    String str2 = c23278p.f162709d;
                    BillingInfo billingInfo = new BillingInfo(Intrinsics.m151739e(str2, "inapp") ? ProductType.INAPP : Intrinsics.m151739e(str2, "subs") ? ProductType.SUBS : ProductType.UNKNOWN, str, purchaseHistoryRecord.getPurchaseToken(), purchaseHistoryRecord.getPurchaseTime(), 0L);
                    linkedHashMap.put(billingInfo.productId, billingInfo);
                }
            }
            Map<String, BillingInfo> billingInfoToUpdate = c23278p.f162708c.getUpdatePolicy().getBillingInfoToUpdate(c23278p.f162706a, linkedHashMap, c23278p.f162708c.getBillingInfoManager());
            if (billingInfoToUpdate.isEmpty()) {
                C23282t.m143902a(linkedHashMap, billingInfoToUpdate, c23278p.f162709d, c23278p.f162708c.getBillingInfoManager());
            } else {
                List listO1 = CollectionsKt.m151137o1(billingInfoToUpdate.keySet());
                C23275m c23275m = new C23275m(linkedHashMap, billingInfoToUpdate, c23278p);
                String str3 = c23278p.f162709d;
                BillingClient billingClient = c23278p.f162707b;
                UtilsProvider utilsProvider = c23278p.f162708c;
                C23269g c23269g = c23278p.f162710e;
                C23273k c23273k = new C23273k(str3, billingClient, utilsProvider, c23275m, list, c23269g);
                c23269g.f162681c.add(c23273k);
                c23278p.f162708c.getUiExecutor().execute(new C23277o(c23278p, listO1, c23273k));
            }
        }
        C23278p c23278p2 = this.f162695a;
        c23278p2.f162710e.m143901a(c23278p2);
    }
}
