package com.p346my.tracker.obfuscated;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hmf.tasks.Task;
import com.huawei.hms.iap.Iap;
import com.huawei.hms.iap.IapClient;
import com.huawei.hms.iap.entity.OwnedPurchasesReq;
import com.huawei.hms.iap.entity.OwnedPurchasesResult;
import com.huawei.hms.iap.entity.ProductInfo;
import com.huawei.hms.iap.entity.ProductInfoReq;
import com.huawei.hms.iap.entity.ProductInfoResult;
import com.huawei.hms.iap.entity.PurchaseResultInfo;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.b */
/* JADX INFO: loaded from: classes13.dex */
public final class C18156b {

    /* JADX INFO: renamed from: a */
    final IapClient f129749a;

    /* JADX INFO: renamed from: b */
    final Context f129750b;

    /* JADX INFO: renamed from: c */
    final c f129751c;

    /* JADX INFO: renamed from: d */
    Set<d> f129752d;

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.b$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        final IapClient f129753a;

        /* JADX INFO: renamed from: b */
        final Context f129754b;

        b(IapClient iapClient, Context context) {
            this.f129753a = iapClient;
            this.f129754b = context;
        }

        /* JADX INFO: renamed from: a */
        public C18156b m118505a(c cVar) {
            return new C18156b(this.f129753a, cVar, this.f129754b);
        }
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.b$c */
    /* JADX INFO: loaded from: classes11.dex */
    public interface c {
        /* JADX INFO: renamed from: b */
        void mo118506b(List<C18166d> list);

        /* JADX INFO: renamed from: c */
        void mo118507c(List<C18166d> list);
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.b$d */
    /* JADX INFO: loaded from: classes2.dex */
    final class d implements OnSuccessListener<OwnedPurchasesResult> {

        /* JADX INFO: renamed from: a */
        final int f129755a;

        /* JADX INFO: renamed from: b */
        final int f129756b;

        /* JADX INFO: renamed from: c */
        final List<String> f129757c = Collections.synchronizedList(new ArrayList());

        /* JADX INFO: renamed from: d */
        final List<String> f129758d = Collections.synchronizedList(new ArrayList());

        /* JADX INFO: renamed from: e */
        String f129759e;

        public d(int i3, int i4) {
            this.f129755a = i3;
            this.f129756b = i4;
            C18276z0.m119114a("OwnedPurchaseLoader: loader created");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m118508a(OwnedPurchasesResult ownedPurchasesResult) {
            this.f129757c.addAll(ownedPurchasesResult.getInAppPurchaseDataList());
            this.f129758d.addAll(ownedPurchasesResult.getInAppSignature());
            String continuationToken = ownedPurchasesResult.getContinuationToken();
            if (!TextUtils.isEmpty(continuationToken)) {
                C18276z0.m119114a("OwnedPurchaseLoader: loading more obtainOwnedPurchasesRecord by continuationToken");
                m118514b(continuationToken);
                return;
            }
            if (this.f129757c.isEmpty()) {
                C18276z0.m119114a("OwnedPurchaseLoader: failure load obtain owned purchases. Purchases is null. source is " + this.f129756b + " priceType is " + this.f129755a);
                C18156b.this.m118504b(this);
                return;
            }
            if (!this.f129758d.isEmpty()) {
                this.f129759e = ownedPurchasesResult.getSignatureAlgorithm();
                C18156b.this.m118501a(this);
                return;
            }
            C18276z0.m119114a("OwnedPurchaseLoader: failure load obtain owned purchases. Signatures is null. source is " + this.f129756b + " priceType is " + this.f129755a);
            C18156b.this.m118504b(this);
        }

        /* JADX INFO: renamed from: a */
        private /* synthetic */ void m118510a(Exception exc) {
            C18276z0.m119115a("AppGalleryHelper: onLoadingPurchasesFailure ", exc);
            C18156b.this.m118504b(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m118511a(String str) {
            Task taskObtainOwnedPurchaseRecord;
            C18276z0.m119114a("OwnedPurchaseLoader: start loadPurchases");
            OwnedPurchasesReq ownedPurchasesReq = new OwnedPurchasesReq();
            ownedPurchasesReq.setPriceType(this.f129755a);
            ownedPurchasesReq.setContinuationToken(str);
            int i3 = this.f129756b;
            if (i3 == 2) {
                taskObtainOwnedPurchaseRecord = C18156b.this.f129749a.obtainOwnedPurchases(ownedPurchasesReq);
            } else {
                if (i3 != 3) {
                    C18276z0.m119114a("OwnedPurchaseLoader: invalid source to load purchases");
                    C18156b.this.m118504b(this);
                    return;
                }
                taskObtainOwnedPurchaseRecord = C18156b.this.f129749a.obtainOwnedPurchaseRecord(ownedPurchasesReq);
            }
            taskObtainOwnedPurchaseRecord.addOnFailureListener(new OnFailureListener() { // from class: com.my.tracker.obfuscated.n1
            });
            taskObtainOwnedPurchaseRecord.addOnSuccessListener(this);
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(final OwnedPurchasesResult ownedPurchasesResult) {
            C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.o1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f130010b.m118508a(ownedPurchasesResult);
                }
            });
        }

        /* JADX INFO: renamed from: b */
        void m118514b(final String str) {
            C18181g.m118571c(new Runnable() { // from class: com.my.tracker.obfuscated.m1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f129984b.m118511a(str);
                }
            });
        }
    }

    private C18156b(IapClient iapClient, c cVar, Context context) {
        this.f129749a = iapClient;
        this.f129751c = cVar;
        this.f129750b = context;
        C18276z0.m119114a("AppGalleryHelper AppGalleryHelper created");
    }

    /* JADX INFO: renamed from: a */
    public static b m118485a(Context context) {
        try {
            return new b(Iap.getIapClient(context), context);
        } catch (Throwable th) {
            C18276z0.m119119b("AppGalleryHelper: creating AppGalleryHelperBuilder failed", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    static ArrayList<C18166d> m118486a(List<String> list, List<String> list2, String str, int i3) {
        ArrayList<C18166d> arrayList = new ArrayList<>();
        long jM119104a = C18272y0.m119104a();
        for (int i4 = 0; i4 < list.size(); i4++) {
            C18166d c18166dM118534a = C18166d.m118534a(list.get(i4), list2.get(i4), str, i3, jM119104a);
            if (c18166dM118534a == null) {
                C18276z0.m119114a("AppGalleryHelper: failed to create AppGalleryRawPurchase");
            } else {
                arrayList.add(c18166dM118534a);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m118487a(Object obj) {
        C18276z0.m119114a("AppGalleryHelper: start parseProductInfoToJson");
        try {
            ProductInfo productInfo = (ProductInfo) obj;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(InAppPurchaseMetaData.KEY_PRODUCT_ID, productInfo.getProductId());
            jSONObject.put("productName", productInfo.getProductName());
            jSONObject.put("productDesc", productInfo.getProductDesc());
            jSONObject.put("currency", productInfo.getCurrency());
            jSONObject.put("price", productInfo.getPrice());
            jSONObject.put("microsPrice", productInfo.getMicrosPrice());
            jSONObject.put("priceType", productInfo.getPriceType());
            jSONObject.put("originalMicroPrice", productInfo.getOriginalMicroPrice());
            jSONObject.put("originalLocalPrice", productInfo.getOriginalLocalPrice());
            jSONObject.put("subPeriod", productInfo.getSubPeriod());
            jSONObject.put("subSpecialPrice", productInfo.getSubSpecialPrice());
            jSONObject.put("subSpecialPriceMicros", productInfo.getSubSpecialPriceMicros());
            jSONObject.put("subSpecialPeriod", productInfo.getSubSpecialPeriod());
            jSONObject.put("subSpecialPeriodCycles", productInfo.getSubSpecialPeriodCycles());
            jSONObject.put("subFreeTrialPeriod", productInfo.getSubFreeTrialPeriod());
            jSONObject.put("subGroupId", productInfo.getSubGroupId());
            jSONObject.put("subGroupTitle", productInfo.getSubGroupTitle());
            jSONObject.put("subProductLevel", productInfo.getSubProductLevel());
            jSONObject.put("status", productInfo.getStatus());
            return jSONObject;
        } catch (NoClassDefFoundError e3) {
            C18276z0.m119119b("AppGalleryHelper: ", e3);
            return null;
        } catch (Throwable th) {
            C18276z0.m119119b("AppGalleryHelper: ", th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m118488a(ProductInfoReq productInfoReq, final List list) {
        Task taskObtainProductInfo = this.f129749a.obtainProductInfo(productInfoReq);
        taskObtainProductInfo.addOnFailureListener(new OnFailureListener() { // from class: com.my.tracker.obfuscated.k1
        });
        taskObtainProductInfo.addOnSuccessListener(new OnSuccessListener() { // from class: com.my.tracker.obfuscated.l1
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m118489a(ProductInfoResult productInfoResult, List list) {
        List productInfoList = productInfoResult.getProductInfoList();
        if (productInfoList == null) {
            C18276z0.m119114a("AppGalleryHelper: productInfoList is null, finish products loading");
        } else {
            ArrayList arrayList = new ArrayList();
            Iterator it = productInfoList.iterator();
            while (it.hasNext()) {
                arrayList.add(m118487a((ProductInfo) it.next()));
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                C18166d c18166d = (C18166d) it2.next();
                c18166d.m118536a(m118498a(arrayList, c18166d.m118539c()));
            }
        }
        this.f129751c.mo118507c(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m118491a(Exception exc, List list) {
        C18276z0.m119115a("AppGalleryHelper: error while loading products ", exc);
        this.f129751c.mo118507c(list);
    }

    /* JADX INFO: renamed from: a */
    private /* synthetic */ void m118492a(final List list, final ProductInfoResult productInfoResult) {
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.j1
            @Override // java.lang.Runnable
            public final void run() {
                this.f129915b.m118489a(productInfoResult, list);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private /* synthetic */ void m118493a(final List list, final Exception exc) {
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.i1
            @Override // java.lang.Runnable
            public final void run() {
                this.f129907b.m118491a(exc, list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m118494b(Intent intent) {
        PurchaseResultInfo purchaseResultInfoFromIntent = this.f129749a.parsePurchaseResultInfoFromIntent(intent);
        int returnCode = purchaseResultInfoFromIntent.getReturnCode();
        if (returnCode == 0) {
            this.f129751c.mo118506b(Collections.singletonList(C18166d.m118534a(purchaseResultInfoFromIntent.getInAppPurchaseData(), purchaseResultInfoFromIntent.getInAppDataSignature(), purchaseResultInfoFromIntent.getSignatureAlgorithm(), 1, C18272y0.m119104a())));
        } else {
            C18276z0.m119118b("AppGalleryHelper error: can not getting PurchaseResultInfo. resultCode " + returnCode);
        }
    }

    /* JADX INFO: renamed from: a */
    JSONObject m118498a(List<JSONObject> list, String str) {
        String str2;
        if (str == null) {
            str2 = "AppGalleryHelper: can't get product by id, id is null";
        } else {
            if (list != null) {
                for (JSONObject jSONObject : list) {
                    try {
                        if (jSONObject.getString(InAppPurchaseMetaData.KEY_PRODUCT_ID).equals(str)) {
                            return jSONObject;
                        }
                    } catch (Throwable th) {
                        C18276z0.m119115a("AppGalleryHelper: error while reading product_id", th);
                    }
                }
                return null;
            }
            str2 = "AppGalleryHelper: can't get product by id, productInfoListJson is null";
        }
        C18276z0.m119114a(str2);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m118499a() {
        HashSet hashSet = new HashSet();
        hashSet.add(new d(0, 2));
        hashSet.add(new d(1, 2));
        hashSet.add(new d(2, 2));
        hashSet.add(new d(0, 3));
        hashSet.add(new d(2, 3));
        this.f129752d = Collections.synchronizedSet(hashSet);
        C18276z0.m119114a("AppGalleryHelper: purchase loaders created");
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((d) it.next()).m118514b((String) null);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118500a(final Intent intent) {
        C18276z0.m119114a("AppGalleryHelper: starting getAppGalleryPurchaseByIntent");
        C18181g.m118571c(new Runnable() { // from class: com.my.tracker.obfuscated.h1
            @Override // java.lang.Runnable
            public final void run() {
                this.f129869b.m118494b(intent);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    void m118501a(d dVar) {
        this.f129751c.mo118506b(m118486a(dVar.f129757c, dVar.f129758d, dVar.f129759e, dVar.f129756b));
        m118504b(dVar);
    }

    /* JADX INFO: renamed from: a */
    public void m118502a(List<C18166d> list) {
        C18276z0.m119114a("AppGalleryHelper: start loading all products");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (C18166d c18166d : list) {
            try {
                int i3 = c18166d.m118541e().getInt("kind");
                if (i3 == 0) {
                    arrayList.add(c18166d);
                } else if (i3 == 1) {
                    arrayList2.add(c18166d);
                } else if (i3 == 2) {
                    arrayList3.add(c18166d);
                }
            } catch (Throwable th) {
                C18276z0.m119119b("AppGalleryHelper: can not getting price type ", th);
            }
        }
        if (arrayList.size() > 0) {
            m118503a(arrayList, 0);
        }
        if (arrayList2.size() > 0) {
            m118503a(arrayList2, 1);
        }
        if (arrayList3.size() > 0) {
            m118503a(arrayList3, 2);
        }
    }

    /* JADX INFO: renamed from: a */
    void m118503a(List<C18166d> list, int i3) {
        C18276z0.m119114a("AppGalleryHelper: start loading products by price");
        HashSet hashSet = new HashSet();
        final ArrayList arrayList = new ArrayList();
        Iterator<C18166d> it = list.iterator();
        while (it.hasNext() && hashSet.size() < 200) {
            C18166d next = it.next();
            hashSet.add(next.m118539c());
            arrayList.add(next);
            it.remove();
        }
        C18276z0.m119114a("AppGalleryHelper: product id's have been detected");
        while (it.hasNext()) {
            C18166d next2 = it.next();
            if (hashSet.contains(next2.m118539c())) {
                arrayList.add(next2);
                it.remove();
            }
        }
        C18276z0.m119114a("AppGalleryHelper: products deduplication done");
        if (list.size() > 0) {
            C18276z0.m119114a("AppGalleryHelper: there are still unloaded products, we are loading more");
            m118503a(list, i3);
        }
        final ProductInfoReq productInfoReq = new ProductInfoReq();
        productInfoReq.setPriceType(i3);
        productInfoReq.setProductIds(new ArrayList(hashSet));
        C18181g.m118571c(new Runnable() { // from class: com.my.tracker.obfuscated.g1
            @Override // java.lang.Runnable
            public final void run() {
                this.f129844b.m118488a(productInfoReq, arrayList);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    void m118504b(d dVar) {
        Set<d> set = this.f129752d;
        if (set == null) {
            C18276z0.m119114a("AppGalleryHelper: can't remove OwnedPurchaseLoader, purchaseLoaders list is null");
            return;
        }
        set.remove(dVar);
        if (set.isEmpty()) {
            this.f129752d = null;
        }
    }
}
