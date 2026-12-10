package com.yandex.metrica.billing.p354v4.library;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.SkuDetailsResponseListener;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.metrica.billing_interface.AbstractRunnableC19807f;
import com.yandex.metrica.impl.p356ob.InterfaceC20927q;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150669bv = {1, 0, 3}, m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\u0006\u0010\u0019\u001a\u00020\u0016\u0012\u0006\u0010\u001d\u001a\u00020\u001a\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004\u0012\u0006\u0010!\u001a\u00020\u001e¢\u0006\u0004\b\"\u0010#J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\b\u0010\tJ'\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0017¢\u0006\u0004\b\n\u0010\tR\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006$"}, m150671d2 = {"Lcom/yandex/metrica/billing/v4/library/SkuDetailsResponseListenerImpl;", "Lcom/android/billingclient/api/SkuDetailsResponseListener;", "Lcom/android/billingclient/api/BillingResult;", "billingResult", "", "Lcom/android/billingclient/api/SkuDetails;", "skuDetails", "", "a", "(Lcom/android/billingclient/api/BillingResult;Ljava/util/List;)V", "onSkuDetailsResponse", "Lcom/android/billingclient/api/PurchaseHistoryRecord;", "e", "Ljava/util/List;", "purchaseHistoryRecords", "Lkotlin/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function0;", "billingInfoSentListener", "", "Ljava/lang/String;", "type", "Lcom/android/billingclient/api/BillingClient;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/android/billingclient/api/BillingClient;", "billingClient", "Lcom/yandex/metrica/impl/ob/q;", "c", "Lcom/yandex/metrica/impl/ob/q;", "utilsProvider", "Lcom/yandex/metrica/billing/v4/library/b;", "f", "Lcom/yandex/metrica/billing/v4/library/b;", "billingLibraryConnectionHolder", "<init>", "(Ljava/lang/String;Lcom/android/billingclient/api/BillingClient;Lcom/yandex/metrica/impl/ob/q;Lkotlin/jvm/functions/Function0;Ljava/util/List;Lcom/yandex/metrica/billing/v4/library/b;)V", "billing-v4_publicBinaryProdRelease"}, m150672k = 1, m150673mv = {1, 1, 15})
public final class SkuDetailsResponseListenerImpl implements SkuDetailsResponseListener {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final BillingClient billingClient;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final InterfaceC20927q utilsProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Function0 billingInfoSentListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final List purchaseHistoryRecords;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final C19800b billingLibraryConnectionHolder;

    /* JADX INFO: renamed from: com.yandex.metrica.billing.v4.library.SkuDetailsResponseListenerImpl$a */
    public static final class C19797a extends AbstractRunnableC19807f {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ BillingResult f144639c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ List f144640d;

        C19797a(BillingResult billingResult, List list) {
            this.f144639c = billingResult;
            this.f144640d = list;
        }

        @Override // com.yandex.metrica.billing_interface.AbstractRunnableC19807f
        /* JADX INFO: renamed from: a */
        public void mo129918a() {
            SkuDetailsResponseListenerImpl.this.m129966a(this.f144639c, this.f144640d);
            SkuDetailsResponseListenerImpl.this.billingLibraryConnectionHolder.m129974c(SkuDetailsResponseListenerImpl.this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.billing.v4.library.SkuDetailsResponseListenerImpl$b */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class C19798b extends AbstractRunnableC19807f {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ PurchaseResponseListenerImpl f144642c;

        /* JADX INFO: renamed from: com.yandex.metrica.billing.v4.library.SkuDetailsResponseListenerImpl$b$a */
        /* JADX INFO: loaded from: classes6.dex */
        public static final class a extends AbstractRunnableC19807f {
            a() {
            }

            @Override // com.yandex.metrica.billing_interface.AbstractRunnableC19807f
            /* JADX INFO: renamed from: a */
            public void mo129918a() {
                SkuDetailsResponseListenerImpl.this.billingLibraryConnectionHolder.m129974c(C19798b.this.f144642c);
            }
        }

        C19798b(PurchaseResponseListenerImpl purchaseResponseListenerImpl) {
            this.f144642c = purchaseResponseListenerImpl;
        }

        @Override // com.yandex.metrica.billing_interface.AbstractRunnableC19807f
        /* JADX INFO: renamed from: a */
        public void mo129918a() {
            if (SkuDetailsResponseListenerImpl.this.billingClient.isReady()) {
                SkuDetailsResponseListenerImpl.this.billingClient.queryPurchasesAsync(SkuDetailsResponseListenerImpl.this.type, this.f144642c);
            } else {
                SkuDetailsResponseListenerImpl.this.utilsProvider.mo129941a().execute(new a());
            }
        }
    }

    public SkuDetailsResponseListenerImpl(String type, BillingClient billingClient, InterfaceC20927q utilsProvider, Function0 billingInfoSentListener, List purchaseHistoryRecords, C19800b billingLibraryConnectionHolder) {
        Intrinsics.m151744j(type, "type");
        Intrinsics.m151744j(billingClient, "billingClient");
        Intrinsics.m151744j(utilsProvider, "utilsProvider");
        Intrinsics.m151744j(billingInfoSentListener, "billingInfoSentListener");
        Intrinsics.m151744j(purchaseHistoryRecords, "purchaseHistoryRecords");
        Intrinsics.m151744j(billingLibraryConnectionHolder, "billingLibraryConnectionHolder");
        this.type = type;
        this.billingClient = billingClient;
        this.utilsProvider = utilsProvider;
        this.billingInfoSentListener = billingInfoSentListener;
        this.purchaseHistoryRecords = purchaseHistoryRecords;
        this.billingLibraryConnectionHolder = billingLibraryConnectionHolder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m129966a(BillingResult billingResult, List skuDetails) {
        if (billingResult.getResponseCode() != 0 || skuDetails == null || skuDetails.isEmpty()) {
            return;
        }
        PurchaseResponseListenerImpl purchaseResponseListenerImpl = new PurchaseResponseListenerImpl(this.type, this.utilsProvider, this.billingInfoSentListener, this.purchaseHistoryRecords, skuDetails, this.billingLibraryConnectionHolder);
        this.billingLibraryConnectionHolder.m129973b(purchaseResponseListenerImpl);
        this.utilsProvider.mo129944c().execute(new C19798b(purchaseResponseListenerImpl));
    }

    @Override // com.android.billingclient.api.SkuDetailsResponseListener
    public void onSkuDetailsResponse(BillingResult billingResult, List skuDetails) {
        Intrinsics.m151744j(billingResult, "billingResult");
        this.utilsProvider.mo129941a().execute(new C19797a(billingResult, skuDetails));
    }
}
