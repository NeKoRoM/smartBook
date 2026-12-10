package com.yandex.metrica.billing.p353v3.library;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.PurchaseHistoryRecord;
import com.android.billingclient.api.PurchaseHistoryResponseListener;
import com.android.billingclient.api.SkuDetailsParams;
import com.yandex.metrica.billing_interface.AbstractRunnableC19807f;
import com.yandex.metrica.billing_interface.C19802a;
import com.yandex.metrica.billing_interface.C19808g;
import com.yandex.metrica.billing_interface.EnumC19806e;
import com.yandex.metrica.impl.p356ob.C20711i;
import com.yandex.metrica.impl.p356ob.C20900p;
import com.yandex.metrica.impl.p356ob.InterfaceC20927q;
import com.yandex.metrica.impl.p356ob.InterfaceC20981s;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes9.dex */
class PurchaseHistoryResponseListenerImpl implements PurchaseHistoryResponseListener {

    /* JADX INFO: renamed from: a */
    private final C20900p f144558a;

    /* JADX INFO: renamed from: b */
    private final Executor f144559b;

    /* JADX INFO: renamed from: c */
    private final Executor f144560c;

    /* JADX INFO: renamed from: d */
    private final BillingClient f144561d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC20927q f144562e;

    /* JADX INFO: renamed from: f */
    private final String f144563f;

    /* JADX INFO: renamed from: g */
    private final C19789b f144564g;

    /* JADX INFO: renamed from: h */
    private final C19808g f144565h;

    /* JADX INFO: renamed from: com.yandex.metrica.billing.v3.library.PurchaseHistoryResponseListenerImpl$a */
    /* JADX INFO: loaded from: classes5.dex */
    class C19784a extends AbstractRunnableC19807f {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ BillingResult f144566b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ List f144567c;

        C19784a(BillingResult billingResult, List list) {
            this.f144566b = billingResult;
            this.f144567c = list;
        }

        @Override // com.yandex.metrica.billing_interface.AbstractRunnableC19807f
        /* JADX INFO: renamed from: a */
        public void mo129918a() {
            PurchaseHistoryResponseListenerImpl.this.m129921c(this.f144566b, this.f144567c);
            PurchaseHistoryResponseListenerImpl.this.f144564g.m129937c(PurchaseHistoryResponseListenerImpl.this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.billing.v3.library.PurchaseHistoryResponseListenerImpl$b */
    /* JADX INFO: loaded from: classes13.dex */
    class CallableC19785b implements Callable<Void> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f144569b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f144570c;

        CallableC19785b(Map map, Map map2) {
            this.f144569b = map;
            this.f144570c = map2;
        }

        @Override // java.util.concurrent.Callable
        public Void call() {
            PurchaseHistoryResponseListenerImpl.this.m129926e(this.f144569b, this.f144570c);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.billing.v3.library.PurchaseHistoryResponseListenerImpl$c */
    class C19786c extends AbstractRunnableC19807f {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SkuDetailsParams f144572b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ SkuDetailsResponseListenerImpl f144573c;

        /* JADX INFO: renamed from: com.yandex.metrica.billing.v3.library.PurchaseHistoryResponseListenerImpl$c$a */
        /* JADX INFO: loaded from: classes4.dex */
        class a extends AbstractRunnableC19807f {
            a() {
            }

            @Override // com.yandex.metrica.billing_interface.AbstractRunnableC19807f
            /* JADX INFO: renamed from: a */
            public void mo129918a() {
                PurchaseHistoryResponseListenerImpl.this.f144564g.m129937c(C19786c.this.f144573c);
            }
        }

        C19786c(SkuDetailsParams skuDetailsParams, SkuDetailsResponseListenerImpl skuDetailsResponseListenerImpl) {
            this.f144572b = skuDetailsParams;
            this.f144573c = skuDetailsResponseListenerImpl;
        }

        @Override // com.yandex.metrica.billing_interface.AbstractRunnableC19807f
        /* JADX INFO: renamed from: a */
        public void mo129918a() {
            if (PurchaseHistoryResponseListenerImpl.this.f144561d.isReady()) {
                PurchaseHistoryResponseListenerImpl.this.f144561d.querySkuDetailsAsync(this.f144572b, this.f144573c);
            } else {
                PurchaseHistoryResponseListenerImpl.this.f144559b.execute(new a());
            }
        }
    }

    PurchaseHistoryResponseListenerImpl(C20900p c20900p, Executor executor, Executor executor2, BillingClient billingClient, InterfaceC20927q interfaceC20927q, String str, C19789b c19789b, C19808g c19808g) {
        this.f144558a = c20900p;
        this.f144559b = executor;
        this.f144560c = executor2;
        this.f144561d = billingClient;
        this.f144562e = interfaceC20927q;
        this.f144563f = str;
        this.f144564g = c19789b;
        this.f144565h = c19808g;
    }

    /* JADX INFO: renamed from: b */
    private Map m129920b(List list) {
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PurchaseHistoryRecord purchaseHistoryRecord = (PurchaseHistoryRecord) it.next();
            EnumC19806e enumC19806eM132257c = C20711i.m132257c(this.f144563f);
            String sku = purchaseHistoryRecord.getSku();
            map.put(sku, new C19802a(enumC19806eM132257c, sku, purchaseHistoryRecord.getPurchaseToken(), purchaseHistoryRecord.getPurchaseTime(), 0L));
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m129921c(BillingResult billingResult, List list) {
        if (billingResult.getResponseCode() != 0 || list == null) {
            return;
        }
        Map<String, C19802a> mapM129920b = m129920b(list);
        Map<String, C19802a> mapMo132393a = this.f144562e.mo129947f().mo132393a(this.f144558a, mapM129920b, this.f144562e.mo129946e());
        if (mapMo132393a.isEmpty()) {
            m129926e(mapM129920b, mapMo132393a);
        } else {
            m129923f(mapMo132393a, new CallableC19785b(mapM129920b, mapMo132393a));
        }
    }

    /* JADX INFO: renamed from: f */
    private void m129923f(Map map, Callable callable) {
        SkuDetailsParams skuDetailsParamsBuild = SkuDetailsParams.newBuilder().setType(this.f144563f).setSkusList(new ArrayList(map.keySet())).build();
        String str = this.f144563f;
        Executor executor = this.f144559b;
        BillingClient billingClient = this.f144561d;
        InterfaceC20927q interfaceC20927q = this.f144562e;
        C19789b c19789b = this.f144564g;
        SkuDetailsResponseListenerImpl skuDetailsResponseListenerImpl = new SkuDetailsResponseListenerImpl(str, executor, billingClient, interfaceC20927q, callable, map, c19789b);
        c19789b.m129936b(skuDetailsResponseListenerImpl);
        this.f144560c.execute(new C19786c(skuDetailsParamsBuild, skuDetailsResponseListenerImpl));
    }

    /* JADX INFO: renamed from: e */
    protected void m129926e(Map map, Map map2) {
        InterfaceC20981s interfaceC20981sMo129946e = this.f144562e.mo129946e();
        this.f144565h.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (C19802a c19802a : map.values()) {
            if (map2.containsKey(c19802a.f144658b)) {
                c19802a.f144661e = jCurrentTimeMillis;
            } else {
                C19802a c19802aMo132287a = interfaceC20981sMo129946e.mo132287a(c19802a.f144658b);
                if (c19802aMo132287a != null) {
                    c19802a.f144661e = c19802aMo132287a.f144661e;
                }
            }
        }
        interfaceC20981sMo129946e.mo132288a((Map<String, C19802a>) map);
        if (interfaceC20981sMo129946e.mo132289a() || !"inapp".equals(this.f144563f)) {
            return;
        }
        interfaceC20981sMo129946e.mo132290b();
    }

    @Override // com.android.billingclient.api.PurchaseHistoryResponseListener
    public void onPurchaseHistoryResponse(BillingResult billingResult, List list) {
        this.f144559b.execute(new C19784a(billingResult, list));
    }
}
