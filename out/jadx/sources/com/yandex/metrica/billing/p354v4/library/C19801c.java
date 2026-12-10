package com.yandex.metrica.billing.p354v4.library;

import android.content.Context;
import com.android.billingclient.api.BillingClient;
import com.yandex.metrica.billing_interface.AbstractRunnableC19807f;
import com.yandex.metrica.impl.p356ob.C20900p;
import com.yandex.metrica.impl.p356ob.InterfaceC20927q;
import com.yandex.metrica.impl.p356ob.InterfaceC20954r;
import com.yandex.metrica.impl.p356ob.InterfaceC20981s;
import com.yandex.metrica.impl.p356ob.InterfaceC21008t;
import com.yandex.metrica.impl.p356ob.InterfaceC21035u;
import com.yandex.metrica.impl.p356ob.InterfaceC21062v;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.yandex.metrica.billing.v4.library.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C19801c implements InterfaceC20954r, InterfaceC20927q {

    /* JADX INFO: renamed from: a */
    private C20900p f144648a;

    /* JADX INFO: renamed from: b */
    private final Context f144649b;

    /* JADX INFO: renamed from: c */
    private final Executor f144650c;

    /* JADX INFO: renamed from: d */
    private final Executor f144651d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC21008t f144652e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC20981s f144653f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC21062v f144654g;

    /* JADX INFO: renamed from: com.yandex.metrica.billing.v4.library.c$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class a extends AbstractRunnableC19807f {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C20900p f144656c;

        a(C20900p c20900p) {
            this.f144656c = c20900p;
        }

        @Override // com.yandex.metrica.billing_interface.AbstractRunnableC19807f
        /* JADX INFO: renamed from: a */
        public void mo129918a() {
            BillingClient billingClientBuild = BillingClient.newBuilder(C19801c.this.f144649b).setListener(new PurchasesUpdatedListenerImpl()).enablePendingPurchases().build();
            Intrinsics.m151743i(billingClientBuild, "BillingClient\n          …                 .build()");
            billingClientBuild.startConnection(new BillingClientStateListenerImpl(this.f144656c, billingClientBuild, C19801c.this));
        }
    }

    public C19801c(Context context, Executor workerExecutor, Executor uiExecutor, InterfaceC21035u billingInfoStorage, InterfaceC21008t billingInfoSender, InterfaceC20981s billingInfoManager, InterfaceC21062v updatePolicy) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(workerExecutor, "workerExecutor");
        Intrinsics.m151744j(uiExecutor, "uiExecutor");
        Intrinsics.m151744j(billingInfoStorage, "billingInfoStorage");
        Intrinsics.m151744j(billingInfoSender, "billingInfoSender");
        Intrinsics.m151744j(billingInfoManager, "billingInfoManager");
        Intrinsics.m151744j(updatePolicy, "updatePolicy");
        this.f144649b = context;
        this.f144650c = workerExecutor;
        this.f144651d = uiExecutor;
        this.f144652e = billingInfoSender;
        this.f144653f = billingInfoManager;
        this.f144654g = updatePolicy;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20927q
    /* JADX INFO: renamed from: a */
    public Executor mo129941a() {
        return this.f144650c;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20954r
    /* JADX INFO: renamed from: a */
    public synchronized void mo129942a(C20900p c20900p) {
        this.f144648a = c20900p;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20954r
    /* JADX INFO: renamed from: b */
    public void mo129943b() {
        C20900p c20900p = this.f144648a;
        if (c20900p != null) {
            this.f144651d.execute(new a(c20900p));
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20927q
    /* JADX INFO: renamed from: c */
    public Executor mo129944c() {
        return this.f144651d;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20927q
    /* JADX INFO: renamed from: d */
    public InterfaceC21008t mo129945d() {
        return this.f144652e;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20927q
    /* JADX INFO: renamed from: e */
    public InterfaceC20981s mo129946e() {
        return this.f144653f;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20927q
    /* JADX INFO: renamed from: f */
    public InterfaceC21062v mo129947f() {
        return this.f144654g;
    }
}
