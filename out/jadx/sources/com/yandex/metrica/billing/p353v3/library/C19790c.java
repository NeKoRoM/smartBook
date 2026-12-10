package com.yandex.metrica.billing.p353v3.library;

import android.content.Context;
import com.android.billingclient.api.BillingClient;
import com.yandex.metrica.billing_interface.AbstractRunnableC19807f;
import com.yandex.metrica.impl.p356ob.C20900p;
import com.yandex.metrica.impl.p356ob.InterfaceC20927q;
import com.yandex.metrica.impl.p356ob.InterfaceC20954r;
import com.yandex.metrica.impl.p356ob.InterfaceC20981s;
import com.yandex.metrica.impl.p356ob.InterfaceC21008t;
import com.yandex.metrica.impl.p356ob.InterfaceC21062v;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.yandex.metrica.billing.v3.library.c */
/* JADX INFO: loaded from: classes6.dex */
public class C19790c implements InterfaceC20954r, InterfaceC20927q {

    /* JADX INFO: renamed from: a */
    private final Context f144590a;

    /* JADX INFO: renamed from: b */
    private final Executor f144591b;

    /* JADX INFO: renamed from: c */
    private final Executor f144592c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC20981s f144593d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC21062v f144594e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC21008t f144595f;

    /* JADX INFO: renamed from: g */
    private C20900p f144596g;

    /* JADX INFO: renamed from: com.yandex.metrica.billing.v3.library.c$a */
    /* JADX INFO: loaded from: classes11.dex */
    class a extends AbstractRunnableC19807f {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C20900p f144597b;

        a(C20900p c20900p) {
            this.f144597b = c20900p;
        }

        @Override // com.yandex.metrica.billing_interface.AbstractRunnableC19807f
        /* JADX INFO: renamed from: a */
        public void mo129918a() {
            BillingClient billingClientBuild = BillingClient.newBuilder(C19790c.this.f144590a).setListener(new PurchasesUpdatedListenerImpl()).enablePendingPurchases().build();
            billingClientBuild.startConnection(new BillingClientStateListenerImpl(this.f144597b, C19790c.this.f144591b, C19790c.this.f144592c, billingClientBuild, C19790c.this, new C19789b(billingClientBuild)));
        }
    }

    public C19790c(Context context, Executor executor, Executor executor2, InterfaceC20981s interfaceC20981s, InterfaceC21062v interfaceC21062v, InterfaceC21008t interfaceC21008t) {
        this.f144590a = context;
        this.f144591b = executor;
        this.f144592c = executor2;
        this.f144593d = interfaceC20981s;
        this.f144594e = interfaceC21062v;
        this.f144595f = interfaceC21008t;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20927q
    /* JADX INFO: renamed from: a */
    public Executor mo129941a() {
        return this.f144591b;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20954r
    /* JADX INFO: renamed from: a */
    public synchronized void mo129942a(C20900p c20900p) {
        this.f144596g = c20900p;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20954r
    /* JADX INFO: renamed from: b */
    public void mo129943b() {
        C20900p c20900p = this.f144596g;
        if (c20900p != null) {
            this.f144592c.execute(new a(c20900p));
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20927q
    /* JADX INFO: renamed from: c */
    public Executor mo129944c() {
        return this.f144592c;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20927q
    /* JADX INFO: renamed from: d */
    public InterfaceC21008t mo129945d() {
        return this.f144595f;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20927q
    /* JADX INFO: renamed from: e */
    public InterfaceC20981s mo129946e() {
        return this.f144593d;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20927q
    /* JADX INFO: renamed from: f */
    public InterfaceC21062v mo129947f() {
        return this.f144594e;
    }
}
