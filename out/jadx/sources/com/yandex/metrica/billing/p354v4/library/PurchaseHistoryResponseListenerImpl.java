package com.yandex.metrica.billing.p354v4.library;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.PurchaseHistoryRecord;
import com.android.billingclient.api.PurchaseHistoryResponseListener;
import com.android.billingclient.api.SkuDetailsParams;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.metrica.billing_interface.AbstractRunnableC19807f;
import com.yandex.metrica.billing_interface.C19802a;
import com.yandex.metrica.billing_interface.EnumC19806e;
import com.yandex.metrica.impl.p356ob.C20846n;
import com.yandex.metrica.impl.p356ob.C20900p;
import com.yandex.metrica.impl.p356ob.InterfaceC20927q;
import com.yandex.metrica.impl.p356ob.InterfaceC20981s;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0003¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0003¢\u0006\u0004\b\u0018\u0010\u0019J9\u0010\u001d\u001a\u00020\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\u001bH\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010 \u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0017¢\u0006\u0004\b \u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, m150671d2 = {"Lcom/yandex/metrica/billing/v4/library/PurchaseHistoryResponseListenerImpl;", "Lcom/android/billingclient/api/PurchaseHistoryResponseListener;", "Lcom/yandex/metrica/impl/ob/p;", "config", "Lcom/android/billingclient/api/BillingClient;", "billingClient", "Lcom/yandex/metrica/impl/ob/q;", "utilsProvider", "", "type", "Lcom/yandex/metrica/billing/v4/library/b;", "billingLibraryConnectionHolder", "<init>", "(Lcom/yandex/metrica/impl/ob/p;Lcom/android/billingclient/api/BillingClient;Lcom/yandex/metrica/impl/ob/q;Ljava/lang/String;Lcom/yandex/metrica/billing/v4/library/b;)V", "Lcom/android/billingclient/api/BillingResult;", "billingResult", "", "Lcom/android/billingclient/api/PurchaseHistoryRecord;", "purchaseHistoryRecords", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/android/billingclient/api/BillingResult;Ljava/util/List;)V", "", "Lcom/yandex/metrica/billing_interface/a;", "a", "(Ljava/util/List;)Ljava/util/Map;", "newSkus", "Lkotlin/Function0;", "billingInfoSentListener", "c", "(Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function0;)V", "list", "onPurchaseHistoryResponse", "Lcom/yandex/metrica/impl/ob/p;", "Lcom/android/billingclient/api/BillingClient;", "Lcom/yandex/metrica/impl/ob/q;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "e", "Lcom/yandex/metrica/billing/v4/library/b;", "billing-v4_publicBinaryProdRelease"}, m150672k = 1, m150673mv = {1, 4, 0})
public final class PurchaseHistoryResponseListenerImpl implements PurchaseHistoryResponseListener {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final C20900p config;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final BillingClient billingClient;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final InterfaceC20927q utilsProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String type;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final C19800b billingLibraryConnectionHolder;

    /* JADX INFO: renamed from: com.yandex.metrica.billing.v4.library.PurchaseHistoryResponseListenerImpl$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class C19793a extends AbstractRunnableC19807f {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ BillingResult f144615c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ List f144616d;

        C19793a(BillingResult billingResult, List list) {
            this.f144615c = billingResult;
            this.f144616d = list;
        }

        @Override // com.yandex.metrica.billing_interface.AbstractRunnableC19807f
        /* JADX INFO: renamed from: a */
        public void mo129918a() {
            PurchaseHistoryResponseListenerImpl.this.m129954b(this.f144615c, this.f144616d);
            PurchaseHistoryResponseListenerImpl.this.billingLibraryConnectionHolder.m129974c(PurchaseHistoryResponseListenerImpl.this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.billing.v4.library.PurchaseHistoryResponseListenerImpl$b */
    static final class C19794b extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: h */
        final /* synthetic */ Map f144618h;

        /* JADX INFO: renamed from: i */
        final /* synthetic */ Map f144619i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19794b(Map map, Map map2) {
            super(0);
            this.f144618h = map;
            this.f144619i = map2;
        }

        @Override // kotlin.jvm.functions.Function0
        public Object invoke() {
            C20846n c20846n = C20846n.f148229a;
            Map map = this.f144618h;
            Map map2 = this.f144619i;
            String str = PurchaseHistoryResponseListenerImpl.this.type;
            InterfaceC20981s interfaceC20981sMo129946e = PurchaseHistoryResponseListenerImpl.this.utilsProvider.mo129946e();
            Intrinsics.m151743i(interfaceC20981sMo129946e, "utilsProvider.billingInfoManager");
            C20846n.m132627a(c20846n, map, map2, str, interfaceC20981sMo129946e, null, 16);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.billing.v4.library.PurchaseHistoryResponseListenerImpl$c */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class C19795c extends AbstractRunnableC19807f {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ SkuDetailsParams f144621c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ SkuDetailsResponseListenerImpl f144622d;

        /* JADX INFO: renamed from: com.yandex.metrica.billing.v4.library.PurchaseHistoryResponseListenerImpl$c$a */
        /* JADX INFO: loaded from: classes8.dex */
        public static final class a extends AbstractRunnableC19807f {
            a() {
            }

            @Override // com.yandex.metrica.billing_interface.AbstractRunnableC19807f
            /* JADX INFO: renamed from: a */
            public void mo129918a() {
                PurchaseHistoryResponseListenerImpl.this.billingLibraryConnectionHolder.m129974c(C19795c.this.f144622d);
            }
        }

        C19795c(SkuDetailsParams skuDetailsParams, SkuDetailsResponseListenerImpl skuDetailsResponseListenerImpl) {
            this.f144621c = skuDetailsParams;
            this.f144622d = skuDetailsResponseListenerImpl;
        }

        @Override // com.yandex.metrica.billing_interface.AbstractRunnableC19807f
        /* JADX INFO: renamed from: a */
        public void mo129918a() {
            if (PurchaseHistoryResponseListenerImpl.this.billingClient.isReady()) {
                PurchaseHistoryResponseListenerImpl.this.billingClient.querySkuDetailsAsync(this.f144621c, this.f144622d);
            } else {
                PurchaseHistoryResponseListenerImpl.this.utilsProvider.mo129941a().execute(new a());
            }
        }
    }

    public PurchaseHistoryResponseListenerImpl(C20900p config, BillingClient billingClient, InterfaceC20927q utilsProvider, String type, C19800b billingLibraryConnectionHolder) {
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(billingClient, "billingClient");
        Intrinsics.m151744j(utilsProvider, "utilsProvider");
        Intrinsics.m151744j(type, "type");
        Intrinsics.m151744j(billingLibraryConnectionHolder, "billingLibraryConnectionHolder");
        this.config = config;
        this.billingClient = billingClient;
        this.utilsProvider = utilsProvider;
        this.type = type;
        this.billingLibraryConnectionHolder = billingLibraryConnectionHolder;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0058  */
    /* JADX INFO: renamed from: a */
    private final Map m129953a(List purchaseHistoryRecords) {
        EnumC19806e enumC19806e;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = purchaseHistoryRecords.iterator();
        while (it.hasNext()) {
            PurchaseHistoryRecord purchaseHistoryRecord = (PurchaseHistoryRecord) it.next();
            for (String str : purchaseHistoryRecord.getSkus()) {
                String type = this.type;
                Intrinsics.m151744j(type, "type");
                int iHashCode = type.hashCode();
                if (iHashCode != 3541555) {
                    if (iHashCode == 100343516 && type.equals("inapp")) {
                        enumC19806e = EnumC19806e.INAPP;
                    } else {
                        enumC19806e = EnumC19806e.UNKNOWN;
                    }
                } else if (type.equals("subs")) {
                    enumC19806e = EnumC19806e.SUBS;
                } else {
                    enumC19806e = EnumC19806e.UNKNOWN;
                }
                C19802a c19802a = new C19802a(enumC19806e, str, purchaseHistoryRecord.getPurchaseToken(), purchaseHistoryRecord.getPurchaseTime(), 0L);
                Intrinsics.m151743i(str, "info.sku");
                linkedHashMap.put(str, c19802a);
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final void m129954b(BillingResult billingResult, List purchaseHistoryRecords) {
        if (billingResult.getResponseCode() != 0 || purchaseHistoryRecords == null) {
            return;
        }
        Map<String, C19802a> mapM129953a = m129953a(purchaseHistoryRecords);
        Map<String, C19802a> mapMo132393a = this.utilsProvider.mo129947f().mo132393a(this.config, mapM129953a, this.utilsProvider.mo129946e());
        Intrinsics.m151743i(mapMo132393a, "utilsProvider.updatePoli…lingInfoManager\n        )");
        if (!mapMo132393a.isEmpty()) {
            m129955c(purchaseHistoryRecords, CollectionsKt.m151137o1(mapMo132393a.keySet()), new C19794b(mapM129953a, mapMo132393a));
            return;
        }
        C20846n c20846n = C20846n.f148229a;
        String str = this.type;
        InterfaceC20981s interfaceC20981sMo129946e = this.utilsProvider.mo129946e();
        Intrinsics.m151743i(interfaceC20981sMo129946e, "utilsProvider.billingInfoManager");
        C20846n.m132627a(c20846n, mapM129953a, mapMo132393a, str, interfaceC20981sMo129946e, null, 16);
    }

    /* JADX INFO: renamed from: c */
    private final void m129955c(List purchaseHistoryRecords, List newSkus, Function0 billingInfoSentListener) {
        SkuDetailsParams skuDetailsParamsBuild = SkuDetailsParams.newBuilder().setType(this.type).setSkusList(newSkus).build();
        Intrinsics.m151743i(skuDetailsParamsBuild, "SkuDetailsParams.newBuil…kus)\n            .build()");
        SkuDetailsResponseListenerImpl skuDetailsResponseListenerImpl = new SkuDetailsResponseListenerImpl(this.type, this.billingClient, this.utilsProvider, billingInfoSentListener, purchaseHistoryRecords, this.billingLibraryConnectionHolder);
        this.billingLibraryConnectionHolder.m129973b(skuDetailsResponseListenerImpl);
        this.utilsProvider.mo129944c().execute(new C19795c(skuDetailsParamsBuild, skuDetailsResponseListenerImpl));
    }

    @Override // com.android.billingclient.api.PurchaseHistoryResponseListener
    public void onPurchaseHistoryResponse(BillingResult billingResult, List list) {
        Intrinsics.m151744j(billingResult, "billingResult");
        this.utilsProvider.mo129941a().execute(new C19793a(billingResult, list));
    }
}
