package com.yandex.metrica.billing.p354v4.library;

import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchaseHistoryRecord;
import com.android.billingclient.api.PurchasesResponseListener;
import com.android.billingclient.api.SkuDetails;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.metrica.billing_interface.AbstractRunnableC19807f;
import com.yandex.metrica.billing_interface.C19805d;
import com.yandex.metrica.impl.p356ob.C20792l;
import com.yandex.metrica.impl.p356ob.C21066v3;
import com.yandex.metrica.impl.p356ob.InterfaceC20927q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\tH\u0003¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00140\u00182\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\tH\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\u00182\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ%\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\tH\u0016¢\u0006\u0004\b\u001c\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001dR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001eR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\"¨\u0006#"}, m150671d2 = {"Lcom/yandex/metrica/billing/v4/library/PurchaseResponseListenerImpl;", "Lcom/android/billingclient/api/PurchasesResponseListener;", "", "type", "Lcom/yandex/metrica/impl/ob/q;", "utilsProvider", "Lkotlin/Function0;", "", "billingInfoSentListener", "", "Lcom/android/billingclient/api/PurchaseHistoryRecord;", "purchaseHistoryRecords", "Lcom/android/billingclient/api/SkuDetails;", "skuDetails", "Lcom/yandex/metrica/billing/v4/library/b;", "billingLibraryConnectionHolder", "<init>", "(Ljava/lang/String;Lcom/yandex/metrica/impl/ob/q;Lkotlin/jvm/functions/Function0;Ljava/util/List;Ljava/util/List;Lcom/yandex/metrica/billing/v4/library/b;)V", "Lcom/android/billingclient/api/BillingResult;", "billingResult", "Lcom/android/billingclient/api/Purchase;", "purchases", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/android/billingclient/api/BillingResult;Ljava/util/List;)V", "", "e", "(Ljava/util/List;)Ljava/util/Map;", "a", "onQueryPurchasesResponse", "Lcom/yandex/metrica/impl/ob/q;", "Lkotlin/jvm/functions/Function0;", "c", "Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/metrica/billing/v4/library/b;", "billing-v4_publicBinaryProdRelease"}, m150672k = 1, m150673mv = {1, 4, 0})
public final class PurchaseResponseListenerImpl implements PurchasesResponseListener {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final InterfaceC20927q utilsProvider;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function0 billingInfoSentListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List purchaseHistoryRecords;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final List skuDetails;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final C19800b billingLibraryConnectionHolder;

    /* JADX INFO: renamed from: com.yandex.metrica.billing.v4.library.PurchaseResponseListenerImpl$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class C19796a extends AbstractRunnableC19807f {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ BillingResult f144630c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ List f144631d;

        C19796a(BillingResult billingResult, List list) {
            this.f144630c = billingResult;
            this.f144631d = list;
        }

        @Override // com.yandex.metrica.billing_interface.AbstractRunnableC19807f
        /* JADX INFO: renamed from: a */
        public void mo129918a() {
            PurchaseResponseListenerImpl.this.m129962b(this.f144630c, this.f144631d);
            PurchaseResponseListenerImpl.this.billingLibraryConnectionHolder.m129974c(PurchaseResponseListenerImpl.this);
        }
    }

    public PurchaseResponseListenerImpl(String type, InterfaceC20927q utilsProvider, Function0 billingInfoSentListener, List purchaseHistoryRecords, List skuDetails, C19800b billingLibraryConnectionHolder) {
        Intrinsics.m151744j(type, "type");
        Intrinsics.m151744j(utilsProvider, "utilsProvider");
        Intrinsics.m151744j(billingInfoSentListener, "billingInfoSentListener");
        Intrinsics.m151744j(purchaseHistoryRecords, "purchaseHistoryRecords");
        Intrinsics.m151744j(skuDetails, "skuDetails");
        Intrinsics.m151744j(billingLibraryConnectionHolder, "billingLibraryConnectionHolder");
        this.utilsProvider = utilsProvider;
        this.billingInfoSentListener = billingInfoSentListener;
        this.purchaseHistoryRecords = purchaseHistoryRecords;
        this.skuDetails = skuDetails;
        this.billingLibraryConnectionHolder = billingLibraryConnectionHolder;
    }

    /* JADX INFO: renamed from: a */
    private final Map m129961a(List purchaseHistoryRecords) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = purchaseHistoryRecords.iterator();
        while (it.hasNext()) {
            PurchaseHistoryRecord purchaseHistoryRecord = (PurchaseHistoryRecord) it.next();
            for (String sku : purchaseHistoryRecord.getSkus()) {
                Intrinsics.m151743i(sku, "sku");
                linkedHashMap.put(sku, purchaseHistoryRecord);
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final void m129962b(BillingResult billingResult, List purchases) {
        if (billingResult.getResponseCode() != 0) {
            return;
        }
        Map mapM129965e = m129965e(purchases);
        Map mapM129961a = m129961a(this.purchaseHistoryRecords);
        List<SkuDetails> list = this.skuDetails;
        ArrayList arrayList = new ArrayList();
        for (SkuDetails skuDetails : list) {
            PurchaseHistoryRecord purchaseHistoryRecord = (PurchaseHistoryRecord) ((LinkedHashMap) mapM129961a).get(skuDetails.getSku());
            C19805d c19805dM132529a = purchaseHistoryRecord != null ? C20792l.f148106a.m132529a(purchaseHistoryRecord, skuDetails, (Purchase) ((LinkedHashMap) mapM129965e).get(skuDetails.getSku())) : null;
            if (c19805dM132529a != null) {
                arrayList.add(c19805dM132529a);
            }
        }
        ((C21066v3) this.utilsProvider.mo129945d()).m133142a(arrayList);
        this.billingInfoSentListener.invoke();
    }

    /* JADX INFO: renamed from: e */
    private final Map m129965e(List purchases) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = purchases.iterator();
        while (it.hasNext()) {
            Purchase purchase = (Purchase) it.next();
            for (String sku : purchase.getSkus()) {
                Intrinsics.m151743i(sku, "sku");
                linkedHashMap.put(sku, purchase);
            }
        }
        return linkedHashMap;
    }

    @Override // com.android.billingclient.api.PurchasesResponseListener
    public void onQueryPurchasesResponse(BillingResult billingResult, List purchases) {
        Intrinsics.m151744j(billingResult, "billingResult");
        Intrinsics.m151744j(purchases, "purchases");
        this.utilsProvider.mo129941a().execute(new C19796a(billingResult, purchases));
    }
}
