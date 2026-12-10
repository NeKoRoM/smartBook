package com.yandex.metrica.billing.p354v4.library;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingResult;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.metrica.billing_interface.AbstractRunnableC19807f;
import com.yandex.metrica.impl.p356ob.C20900p;
import com.yandex.metrica.impl.p356ob.InterfaceC20927q;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150669bv = {1, 0, 3}, m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\u0006\u0010\u0018\u001a\u00020\u0015\u0012\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0019\u0010\u001aB!\b\u0016\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u001bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\f\u001a\u00020\n8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000bR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001c"}, m150671d2 = {"Lcom/yandex/metrica/billing/v4/library/BillingClientStateListenerImpl;", "Lcom/android/billingclient/api/BillingClientStateListener;", "Lcom/android/billingclient/api/BillingResult;", "billingResult", "", "a", "(Lcom/android/billingclient/api/BillingResult;)V", "onBillingSetupFinished", "onBillingServiceDisconnected", "()V", "Lcom/yandex/metrica/impl/ob/p;", "Lcom/yandex/metrica/impl/ob/p;", "config", "Lcom/yandex/metrica/billing/v4/library/b;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/metrica/billing/v4/library/b;", "billingLibraryConnectionHolder", "Lcom/android/billingclient/api/BillingClient;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/android/billingclient/api/BillingClient;", "billingClient", "Lcom/yandex/metrica/impl/ob/q;", "c", "Lcom/yandex/metrica/impl/ob/q;", "utilsProvider", "<init>", "(Lcom/yandex/metrica/impl/ob/p;Lcom/android/billingclient/api/BillingClient;Lcom/yandex/metrica/impl/ob/q;Lcom/yandex/metrica/billing/v4/library/b;)V", "(Lcom/yandex/metrica/impl/ob/p;Lcom/android/billingclient/api/BillingClient;Lcom/yandex/metrica/impl/ob/q;)V", "billing-v4_publicBinaryProdRelease"}, m150672k = 1, m150673mv = {1, 1, 15})
public final class BillingClientStateListenerImpl implements BillingClientStateListener {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final C20900p config;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final BillingClient billingClient;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final InterfaceC20927q utilsProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final C19800b billingLibraryConnectionHolder;

    /* JADX INFO: renamed from: com.yandex.metrica.billing.v4.library.BillingClientStateListenerImpl$a */
    public static final class C19791a extends AbstractRunnableC19807f {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ BillingResult f144604c;

        C19791a(BillingResult billingResult) {
            this.f144604c = billingResult;
        }

        @Override // com.yandex.metrica.billing_interface.AbstractRunnableC19807f
        /* JADX INFO: renamed from: a */
        public void mo129918a() {
            BillingClientStateListenerImpl.this.m129948a(this.f144604c);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.billing.v4.library.BillingClientStateListenerImpl$b */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C19792b extends AbstractRunnableC19807f {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f144605b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ PurchaseHistoryResponseListenerImpl f144606c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ BillingClientStateListenerImpl f144607d;

        /* JADX INFO: renamed from: com.yandex.metrica.billing.v4.library.BillingClientStateListenerImpl$b$a */
        /* JADX INFO: loaded from: classes8.dex */
        public static final class a extends AbstractRunnableC19807f {
            a() {
            }

            @Override // com.yandex.metrica.billing_interface.AbstractRunnableC19807f
            /* JADX INFO: renamed from: a */
            public void mo129918a() {
                C19792b.this.f144607d.billingLibraryConnectionHolder.m129974c(C19792b.this.f144606c);
            }
        }

        C19792b(String str, PurchaseHistoryResponseListenerImpl purchaseHistoryResponseListenerImpl, BillingClientStateListenerImpl billingClientStateListenerImpl) {
            this.f144605b = str;
            this.f144606c = purchaseHistoryResponseListenerImpl;
            this.f144607d = billingClientStateListenerImpl;
        }

        @Override // com.yandex.metrica.billing_interface.AbstractRunnableC19807f
        /* JADX INFO: renamed from: a */
        public void mo129918a() {
            if (this.f144607d.billingClient.isReady()) {
                this.f144607d.billingClient.queryPurchaseHistoryAsync(this.f144605b, this.f144606c);
            } else {
                this.f144607d.utilsProvider.mo129941a().execute(new a());
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BillingClientStateListenerImpl(C20900p config, BillingClient billingClient, InterfaceC20927q utilsProvider) {
        this(config, billingClient, utilsProvider, new C19800b(billingClient, null, 2));
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(billingClient, "billingClient");
        Intrinsics.m151744j(utilsProvider, "utilsProvider");
    }

    public BillingClientStateListenerImpl(C20900p config, BillingClient billingClient, InterfaceC20927q utilsProvider, C19800b billingLibraryConnectionHolder) {
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(billingClient, "billingClient");
        Intrinsics.m151744j(utilsProvider, "utilsProvider");
        Intrinsics.m151744j(billingLibraryConnectionHolder, "billingLibraryConnectionHolder");
        this.config = config;
        this.billingClient = billingClient;
        this.utilsProvider = utilsProvider;
        this.billingLibraryConnectionHolder = billingLibraryConnectionHolder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m129948a(BillingResult billingResult) {
        if (billingResult.getResponseCode() != 0) {
            return;
        }
        for (String str : CollectionsKt.m151045q("inapp", "subs")) {
            PurchaseHistoryResponseListenerImpl purchaseHistoryResponseListenerImpl = new PurchaseHistoryResponseListenerImpl(this.config, this.billingClient, this.utilsProvider, str, this.billingLibraryConnectionHolder);
            this.billingLibraryConnectionHolder.m129973b(purchaseHistoryResponseListenerImpl);
            this.utilsProvider.mo129944c().execute(new C19792b(str, purchaseHistoryResponseListenerImpl, this));
        }
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public void onBillingServiceDisconnected() {
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public void onBillingSetupFinished(BillingResult billingResult) {
        Intrinsics.m151744j(billingResult, "billingResult");
        this.utilsProvider.mo129941a().execute(new C19791a(billingResult));
    }
}
