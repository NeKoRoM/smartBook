package com.yandex.metrica.billing.p353v3.library;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingResult;
import com.yandex.metrica.billing_interface.AbstractRunnableC19807f;
import com.yandex.metrica.billing_interface.C19808g;
import com.yandex.metrica.impl.p356ob.C20900p;
import com.yandex.metrica.impl.p356ob.InterfaceC20927q;
import java.util.Arrays;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
class BillingClientStateListenerImpl implements BillingClientStateListener {

    /* JADX INFO: renamed from: a */
    private final C20900p f144546a;

    /* JADX INFO: renamed from: b */
    private final Executor f144547b;

    /* JADX INFO: renamed from: c */
    private final Executor f144548c;

    /* JADX INFO: renamed from: d */
    private final BillingClient f144549d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC20927q f144550e;

    /* JADX INFO: renamed from: f */
    private final C19789b f144551f;

    /* JADX INFO: renamed from: com.yandex.metrica.billing.v3.library.BillingClientStateListenerImpl$a */
    /* JADX INFO: loaded from: classes8.dex */
    class C19782a extends AbstractRunnableC19807f {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ BillingResult f144552b;

        C19782a(BillingResult billingResult) {
            this.f144552b = billingResult;
        }

        @Override // com.yandex.metrica.billing_interface.AbstractRunnableC19807f
        /* JADX INFO: renamed from: a */
        public void mo129918a() {
            BillingClientStateListenerImpl.this.m129914b(this.f144552b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.billing.v3.library.BillingClientStateListenerImpl$b */
    /* JADX INFO: loaded from: classes11.dex */
    class C19783b extends AbstractRunnableC19807f {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f144554b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ PurchaseHistoryResponseListenerImpl f144555c;

        /* JADX INFO: renamed from: com.yandex.metrica.billing.v3.library.BillingClientStateListenerImpl$b$a */
        /* JADX INFO: loaded from: classes12.dex */
        class a extends AbstractRunnableC19807f {
            a() {
            }

            @Override // com.yandex.metrica.billing_interface.AbstractRunnableC19807f
            /* JADX INFO: renamed from: a */
            public void mo129918a() {
                BillingClientStateListenerImpl.this.f144551f.m129937c(C19783b.this.f144555c);
            }
        }

        C19783b(String str, PurchaseHistoryResponseListenerImpl purchaseHistoryResponseListenerImpl) {
            this.f144554b = str;
            this.f144555c = purchaseHistoryResponseListenerImpl;
        }

        @Override // com.yandex.metrica.billing_interface.AbstractRunnableC19807f
        /* JADX INFO: renamed from: a */
        public void mo129918a() {
            if (BillingClientStateListenerImpl.this.f144549d.isReady()) {
                BillingClientStateListenerImpl.this.f144549d.queryPurchaseHistoryAsync(this.f144554b, this.f144555c);
            } else {
                BillingClientStateListenerImpl.this.f144547b.execute(new a());
            }
        }
    }

    BillingClientStateListenerImpl(C20900p c20900p, Executor executor, Executor executor2, BillingClient billingClient, InterfaceC20927q interfaceC20927q, C19789b c19789b) {
        this.f144546a = c20900p;
        this.f144547b = executor;
        this.f144548c = executor2;
        this.f144549d = billingClient;
        this.f144550e = interfaceC20927q;
        this.f144551f = c19789b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m129914b(BillingResult billingResult) {
        if (billingResult.getResponseCode() == 0) {
            for (String str : Arrays.asList("inapp", "subs")) {
                C20900p c20900p = this.f144546a;
                Executor executor = this.f144547b;
                Executor executor2 = this.f144548c;
                BillingClient billingClient = this.f144549d;
                InterfaceC20927q interfaceC20927q = this.f144550e;
                C19789b c19789b = this.f144551f;
                PurchaseHistoryResponseListenerImpl purchaseHistoryResponseListenerImpl = new PurchaseHistoryResponseListenerImpl(c20900p, executor, executor2, billingClient, interfaceC20927q, str, c19789b, new C19808g());
                c19789b.m129936b(purchaseHistoryResponseListenerImpl);
                this.f144548c.execute(new C19783b(str, purchaseHistoryResponseListenerImpl));
            }
        }
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public void onBillingServiceDisconnected() {
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public void onBillingSetupFinished(BillingResult billingResult) {
        this.f144547b.execute(new C19782a(billingResult));
    }
}
