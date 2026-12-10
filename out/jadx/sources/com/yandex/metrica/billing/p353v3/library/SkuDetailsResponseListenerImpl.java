package com.yandex.metrica.billing.p353v3.library;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.SkuDetails;
import com.android.billingclient.api.SkuDetailsResponseListener;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.yandex.metrica.billing_interface.AbstractRunnableC19807f;
import com.yandex.metrica.billing_interface.C19802a;
import com.yandex.metrica.billing_interface.C19804c;
import com.yandex.metrica.billing_interface.C19805d;
import com.yandex.metrica.impl.p356ob.C20711i;
import com.yandex.metrica.impl.p356ob.C21066v3;
import com.yandex.metrica.impl.p356ob.InterfaceC20927q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes13.dex */
class SkuDetailsResponseListenerImpl implements SkuDetailsResponseListener {

    /* JADX INFO: renamed from: a */
    private final String f144576a;

    /* JADX INFO: renamed from: b */
    private final Executor f144577b;

    /* JADX INFO: renamed from: c */
    private final BillingClient f144578c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC20927q f144579d;

    /* JADX INFO: renamed from: e */
    private final Callable f144580e;

    /* JADX INFO: renamed from: f */
    private final Map f144581f;

    /* JADX INFO: renamed from: g */
    private final C19789b f144582g;

    /* JADX INFO: renamed from: com.yandex.metrica.billing.v3.library.SkuDetailsResponseListenerImpl$a */
    /* JADX INFO: loaded from: classes8.dex */
    class C19787a extends AbstractRunnableC19807f {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ BillingResult f144583b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ List f144584c;

        C19787a(BillingResult billingResult, List list) {
            this.f144583b = billingResult;
            this.f144584c = list;
        }

        @Override // com.yandex.metrica.billing_interface.AbstractRunnableC19807f
        /* JADX INFO: renamed from: a */
        public void mo129918a() throws Exception {
            SkuDetailsResponseListenerImpl.this.m129931e(this.f144583b, this.f144584c);
            SkuDetailsResponseListenerImpl.this.f144582g.m129937c(SkuDetailsResponseListenerImpl.this);
        }
    }

    SkuDetailsResponseListenerImpl(String str, Executor executor, BillingClient billingClient, InterfaceC20927q interfaceC20927q, Callable callable, Map map, C19789b c19789b) {
        this.f144576a = str;
        this.f144577b = executor;
        this.f144578c = billingClient;
        this.f144579d = interfaceC20927q;
        this.f144580e = callable;
        this.f144581f = map;
        this.f144582g = c19789b;
    }

    /* JADX INFO: renamed from: a */
    private long m129927a(SkuDetails skuDetails) {
        if (skuDetails.getFreeTrialPeriod().isEmpty()) {
            return skuDetails.getIntroductoryPriceAmountMicros();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: c */
    private C19805d m129929c(SkuDetails skuDetails, C19802a c19802a, Purchase purchase) {
        return new C19805d(C20711i.m132257c(skuDetails.getType()), skuDetails.getSku(), 1, skuDetails.getPriceAmountMicros(), skuDetails.getPriceCurrencyCode(), m129927a(skuDetails), m129934h(skuDetails), m129933g(skuDetails), C19804c.m129976a(skuDetails.getSubscriptionPeriod()), purchase != null ? purchase.getSignature() : "", c19802a.f144659c, c19802a.f144660d, purchase != null ? purchase.isAutoRenewing() : false, purchase != null ? purchase.getOriginalJson() : JsonUtils.EMPTY_JSON);
    }

    /* JADX INFO: renamed from: d */
    private Map m129930d() {
        HashMap map = new HashMap();
        Purchase.PurchasesResult purchasesResultQueryPurchases = this.f144578c.queryPurchases(this.f144576a);
        List<Purchase> purchasesList = purchasesResultQueryPurchases.getPurchasesList();
        if (purchasesResultQueryPurchases.getResponseCode() == 0 && purchasesList != null) {
            for (Purchase purchase : purchasesList) {
                map.put(purchase.getSku(), purchase);
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m129931e(BillingResult billingResult, List list) throws Exception {
        if (billingResult.getResponseCode() != 0 || list == null || list.isEmpty()) {
            return;
        }
        Map mapM129930d = m129930d();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SkuDetails skuDetails = (SkuDetails) it.next();
            C19802a c19802a = (C19802a) this.f144581f.get(skuDetails.getSku());
            Purchase purchase = (Purchase) ((HashMap) mapM129930d).get(skuDetails.getSku());
            if (c19802a != null) {
                arrayList.add(m129929c(skuDetails, c19802a, purchase));
            }
        }
        ((C21066v3) this.f144579d.mo129945d()).m133142a(arrayList);
        this.f144580e.call();
    }

    /* JADX INFO: renamed from: g */
    private int m129933g(SkuDetails skuDetails) {
        if (!skuDetails.getFreeTrialPeriod().isEmpty()) {
            return 1;
        }
        try {
            return skuDetails.getIntroductoryPriceCycles();
        } catch (Throwable unused) {
            try {
                String str = (String) skuDetails.getClass().getMethod("getIntroductoryPriceCycles", null).invoke(skuDetails, null);
                if (str != null) {
                    return Integer.parseInt(str);
                }
            } catch (Throwable unused2) {
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: h */
    private C19804c m129934h(SkuDetails skuDetails) {
        return skuDetails.getFreeTrialPeriod().isEmpty() ? C19804c.m129976a(skuDetails.getIntroductoryPricePeriod()) : C19804c.m129976a(skuDetails.getFreeTrialPeriod());
    }

    @Override // com.android.billingclient.api.SkuDetailsResponseListener
    public void onSkuDetailsResponse(BillingResult billingResult, List list) {
        this.f144577b.execute(new C19787a(billingResult, list));
    }
}
