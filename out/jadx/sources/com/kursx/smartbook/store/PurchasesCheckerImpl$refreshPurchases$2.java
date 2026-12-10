package com.kursx.smartbook.store;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientKotlinKt;
import com.android.billingclient.api.PurchaseHistoryRecord;
import com.android.billingclient.api.PurchaseHistoryResult;
import com.android.billingclient.api.QueryPurchaseHistoryParams;
import com.json.C14170v8;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.store.PurchasesCheckerImpl$refreshPurchases$2", m151441f = "PurchasesCheckerImpl.kt", m151442l = {177, 182}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class PurchasesCheckerImpl$refreshPurchases$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f118989l;

    /* JADX INFO: renamed from: m */
    int f118990m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ PurchasesCheckerImpl f118991n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PurchasesCheckerImpl$refreshPurchases$2(PurchasesCheckerImpl purchasesCheckerImpl, Continuation continuation) {
        super(2, continuation);
        this.f118991n = purchasesCheckerImpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final CharSequence m109357i(PurchaseHistoryRecord purchaseHistoryRecord) {
        String originalJson = purchaseHistoryRecord.getOriginalJson();
        Intrinsics.m151743i(originalJson, "getOriginalJson(...)");
        return originalJson;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PurchasesCheckerImpl$refreshPurchases$2(this.f118991n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((PurchasesCheckerImpl$refreshPurchases$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007f  */
    /* JADX WARN: Code duplicated, block: B:26:0x00d5 A[LOOP:0: B:24:0x00cf->B:26:0x00d5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0115  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<PurchaseHistoryRecord> list;
        List<PurchaseHistoryRecord> purchaseHistoryRecordList;
        String strE0;
        LinkedHashMap linkedHashMap;
        Preferences preferences;
        SBKey.PURCHASES_HISTORY purchases_history;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f118990m;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.f118989l;
                ResultKt.m150695b(obj);
            }
            purchaseHistoryRecordList = ((PurchaseHistoryResult) obj).getPurchaseHistoryRecordList();
            if (purchaseHistoryRecordList == null) {
                purchaseHistoryRecordList = CollectionsKt.m151042n();
            }
            strE0 = CollectionsKt.m151091E0(CollectionsKt.m151116d1(CollectionsKt.m151106T0(list, purchaseHistoryRecordList), new Comparator() { // from class: com.kursx.smartbook.store.PurchasesCheckerImpl$refreshPurchases$2$invokeSuspend$$inlined$sortedBy$1
                @Override // java.util.Comparator
                public final int compare(Object obj2, Object obj3) {
                    return ComparisonsKt.m151394d(Long.valueOf(((PurchaseHistoryRecord) obj2).getPurchaseTime()), Long.valueOf(((PurchaseHistoryRecord) obj3).getPurchaseTime()));
                }
            }), StringUtils.COMMA, C14170v8.i.f104246d, C14170v8.i.f104248e, 0, null, new Function1() { // from class: com.kursx.smartbook.store.j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return PurchasesCheckerImpl$refreshPurchases$2.m109357i((PurchaseHistoryRecord) obj2);
                }
            }, 24, null);
            MutableStateFlow mutableStateFlow = this.f118991n._subscriptionStarts;
            List<PurchaseHistoryRecord> list2 = list;
            linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(list2, 10)), 16));
            for (PurchaseHistoryRecord purchaseHistoryRecord : list2) {
                ArrayList<String> skus = purchaseHistoryRecord.getSkus();
                Intrinsics.m151743i(skus, "getSkus(...)");
                Pair pairM150704a = TuplesKt.m150704a(CollectionsKt.m151148u0(skus), Boxing.m151438f(purchaseHistoryRecord.getPurchaseTime()));
                linkedHashMap.put(pairM150704a.m150681e(), pairM150704a.m150682f());
            }
            mutableStateFlow.setValue(linkedHashMap);
            preferences = this.f118991n.prefs;
            purchases_history = SBKey.PURCHASES_HISTORY.f112646c;
            if (!Intrinsics.m151739e(strE0, preferences.m104958u(purchases_history))) {
                this.f118991n.prefs.m104931C(purchases_history, strE0);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        BillingClient billingClient = this.f118991n.billingClient;
        QueryPurchaseHistoryParams queryPurchaseHistoryParamsBuild = QueryPurchaseHistoryParams.newBuilder().setProductType("subs").build();
        Intrinsics.m151743i(queryPurchaseHistoryParamsBuild, "build(...)");
        this.f118990m = 1;
        obj = BillingClientKotlinKt.queryPurchaseHistory(billingClient, queryPurchaseHistoryParamsBuild, this);
        if (obj == objF) {
            return objF;
        }
        List<PurchaseHistoryRecord> purchaseHistoryRecordList2 = ((PurchaseHistoryResult) obj).getPurchaseHistoryRecordList();
        if (purchaseHistoryRecordList2 == null) {
            purchaseHistoryRecordList2 = CollectionsKt.m151042n();
        }
        BillingClient billingClient2 = this.f118991n.billingClient;
        QueryPurchaseHistoryParams queryPurchaseHistoryParamsBuild2 = QueryPurchaseHistoryParams.newBuilder().setProductType("inapp").build();
        Intrinsics.m151743i(queryPurchaseHistoryParamsBuild2, "build(...)");
        this.f118989l = purchaseHistoryRecordList2;
        this.f118990m = 2;
        Object objQueryPurchaseHistory = BillingClientKotlinKt.queryPurchaseHistory(billingClient2, queryPurchaseHistoryParamsBuild2, this);
        if (objQueryPurchaseHistory == objF) {
            return objF;
        }
        list = purchaseHistoryRecordList2;
        obj = objQueryPurchaseHistory;
        purchaseHistoryRecordList = ((PurchaseHistoryResult) obj).getPurchaseHistoryRecordList();
        if (purchaseHistoryRecordList == null) {
            purchaseHistoryRecordList = CollectionsKt.m151042n();
        }
        strE0 = CollectionsKt.m151091E0(CollectionsKt.m151116d1(CollectionsKt.m151106T0(list, purchaseHistoryRecordList), new Comparator() { // from class: com.kursx.smartbook.store.PurchasesCheckerImpl$refreshPurchases$2$invokeSuspend$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return ComparisonsKt.m151394d(Long.valueOf(((PurchaseHistoryRecord) obj2).getPurchaseTime()), Long.valueOf(((PurchaseHistoryRecord) obj3).getPurchaseTime()));
            }
        }), StringUtils.COMMA, C14170v8.i.f104246d, C14170v8.i.f104248e, 0, null, new Function1() { // from class: com.kursx.smartbook.store.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return PurchasesCheckerImpl$refreshPurchases$2.m109357i((PurchaseHistoryRecord) obj2);
            }
        }, 24, null);
        MutableStateFlow mutableStateFlow2 = this.f118991n._subscriptionStarts;
        List<PurchaseHistoryRecord> list3 = list;
        linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(list3, 10)), 16));
        while (r0.hasNext()) {
            ArrayList<String> skus2 = purchaseHistoryRecord.getSkus();
            Intrinsics.m151743i(skus2, "getSkus(...)");
            Pair pairM150704a2 = TuplesKt.m150704a(CollectionsKt.m151148u0(skus2), Boxing.m151438f(purchaseHistoryRecord.getPurchaseTime()));
            linkedHashMap.put(pairM150704a2.m150681e(), pairM150704a2.m150682f());
        }
        mutableStateFlow2.setValue(linkedHashMap);
        preferences = this.f118991n.prefs;
        purchases_history = SBKey.PURCHASES_HISTORY.f112646c;
        if (!Intrinsics.m151739e(strE0, preferences.m104958u(purchases_history))) {
            this.f118991n.prefs.m104931C(purchases_history, strE0);
        }
        return Unit.f175455a;
    }
}
