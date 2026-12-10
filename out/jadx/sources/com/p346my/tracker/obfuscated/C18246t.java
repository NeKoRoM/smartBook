package com.p346my.tracker.obfuscated;

import android.content.Context;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.SkuDetails;
import com.android.billingclient.api.SkuDetailsParams;
import com.android.billingclient.api.SkuDetailsResponseListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.t */
/* JADX INFO: loaded from: classes9.dex */
public final class C18246t {

    /* JADX INFO: renamed from: g */
    public static final Boolean f130235g;

    /* JADX INFO: renamed from: h */
    private static final Set<C18246t> f130236h;

    /* JADX INFO: renamed from: b */
    private final List<String> f130238b;

    /* JADX INFO: renamed from: c */
    private final String f130239c;

    /* JADX INFO: renamed from: e */
    private final b f130241e;

    /* JADX INFO: renamed from: f */
    private final BillingClient f130242f;

    /* JADX INFO: renamed from: a */
    private final AtomicBoolean f130237a = new AtomicBoolean();

    /* JADX INFO: renamed from: d */
    final BillingClientStateListener f130240d = new a();

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.t$a */
    /* JADX INFO: loaded from: classes12.dex */
    class a implements BillingClientStateListener {

        /* JADX INFO: renamed from: a */
        final AtomicInteger f130243a = new AtomicInteger(0);

        a() {
        }

        @Override // com.android.billingclient.api.BillingClientStateListener
        public void onBillingServiceDisconnected() {
            if (this.f130243a.incrementAndGet() >= 3 || !C18246t.this.m119025c()) {
                C18276z0.m119114a("GooglePlayProductHelper: exceeded numbers of billing client connection attempts");
                C18246t.this.f130241e.mo119027a(1, Collections.EMPTY_MAP);
                C18246t.this.m119023a();
            }
        }

        @Override // com.android.billingclient.api.BillingClientStateListener
        public void onBillingSetupFinished(BillingResult billingResult) {
            if (billingResult == null || billingResult.getResponseCode() != 0) {
                C18276z0.m119114a("GooglePlayProductHelper: error while connecting with billing client");
                onBillingServiceDisconnected();
            } else {
                C18276z0.m119114a("GooglePlayProductHelper: connection with billing client has been established");
                this.f130243a.set(0);
                C18246t.this.m119024b();
            }
        }
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.t$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo119027a(int i3, Map<String, JSONObject> map);
    }

    static {
        boolean z2;
        try {
            z2 = Purchase.class.equals(Purchase.class) && BillingClient.class.equals(BillingClient.class);
        } catch (Throwable unused) {
        }
        f130235g = Boolean.valueOf(z2);
        f130236h = z2 ? new HashSet<>() : Collections.EMPTY_SET;
    }

    private C18246t(List<String> list, String str, b bVar, Context context) {
        this.f130238b = list;
        this.f130241e = bVar;
        this.f130242f = BillingClient.newBuilder(context).setListener(new PurchasesUpdatedListener() { // from class: com.my.tracker.obfuscated.k3
            @Override // com.android.billingclient.api.PurchasesUpdatedListener
            public final void onPurchasesUpdated(BillingResult billingResult, List list2) {
                C18246t.m119014a(billingResult, list2);
            }
        }).enablePendingPurchases().build();
        this.f130239c = str;
    }

    /* JADX INFO: renamed from: a */
    public static C18256v m119013a(Object obj) {
        if (!f130235g.booleanValue()) {
            C18276z0.m119118b("GooglePlayProductHelper: purchase helper is disabled");
            return null;
        }
        try {
            if (obj instanceof Purchase) {
                Purchase purchase = (Purchase) obj;
                return C18256v.m119058a(purchase.getOriginalJson(), purchase.getSignature(), C18272y0.m119104a());
            }
        } catch (Throwable th) {
            C18276z0.m119119b("GooglePlayProductHelper error: exception occurred while processing uncasted object", th);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m119014a(BillingResult billingResult, List list) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m119016a(List list, String str, b bVar, Context context) {
        try {
            C18246t c18246t = new C18246t(list, str, bVar, context);
            if (c18246t.m119025c()) {
                return;
            } else {
                c18246t.m119023a();
            }
        } catch (Throwable th) {
            C18276z0.m119119b("GooglePlayProductHelper error: error while creating ProductHelper", th);
        }
        bVar.mo119027a(1, Collections.EMPTY_MAP);
    }

    /* JADX INFO: renamed from: a */
    public static void m119017a(List<C18256v> list, boolean z2, final b bVar, final Context context) {
        if (list.isEmpty()) {
            C18276z0.m119114a("GooglePlayProductHelper: empty purchases list");
            bVar.mo119027a(0, Collections.EMPTY_MAP);
            return;
        }
        final String str = z2 ? "subs" : "inapp";
        final ArrayList arrayList = new ArrayList();
        Iterator<C18256v> it = list.iterator();
        while (it.hasNext()) {
            String strM119064c = it.next().m119064c();
            if (!arrayList.contains(strM119064c)) {
                arrayList.add(strM119064c);
            }
        }
        C18181g.m118571c(new Runnable() { // from class: com.my.tracker.obfuscated.l3
            @Override // java.lang.Runnable
            public final void run() {
                C18246t.m119016a(arrayList, str, bVar, context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m119020c(final BillingResult billingResult, final List list) {
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.m3
            @Override // java.lang.Runnable
            public final void run() {
                this.f129989b.m119018b(billingResult, list);
            }
        });
        m119023a();
    }

    /* JADX INFO: renamed from: a */
    void m119023a() {
        try {
            C18276z0.m119114a("GooglePlayProductHelper: end connection with billing client");
            f130236h.remove(this);
            this.f130242f.endConnection();
        } catch (Throwable th) {
            C18276z0.m119119b("GooglePlayProductHelper error: exception while end connection:", th);
        }
    }

    /* JADX INFO: renamed from: b */
    void m119024b() {
        try {
            C18276z0.m119114a("GooglePlayProductHelper: querying for " + this.f130239c);
            this.f130242f.querySkuDetailsAsync(SkuDetailsParams.newBuilder().setSkusList(this.f130238b).setType(this.f130239c).build(), new SkuDetailsResponseListener() { // from class: com.my.tracker.obfuscated.n3
                @Override // com.android.billingclient.api.SkuDetailsResponseListener
                public final void onSkuDetailsResponse(BillingResult billingResult, List list) {
                    this.f130005a.m119020c(billingResult, list);
                }
            });
        } catch (Throwable th) {
            C18276z0.m119119b("GooglePlayProductHelper error: exception while querying details for " + this.f130239c, th);
            m119023a();
        }
    }

    /* JADX INFO: renamed from: c */
    boolean m119025c() {
        try {
            C18276z0.m119114a("GooglePlayProductHelper: start connection with billing client");
            this.f130242f.startConnection(this.f130240d);
            f130236h.add(this);
            return true;
        } catch (Throwable th) {
            C18276z0.m119119b("GooglePlayProductHelper error: exception while start connection:", th);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void m119018b(BillingResult billingResult, List<SkuDetails> list) {
        if (!this.f130237a.compareAndSet(false, true)) {
            C18276z0.m119114a("GooglePlayProductHelper: skuDetails has already been received");
            return;
        }
        int responseCode = billingResult != null ? billingResult.getResponseCode() : 6;
        if (responseCode != 0) {
            C18276z0.m119114a("GooglePlayProductHelper: getSkuDetails completed with errorCode: " + responseCode + ", message: " + (billingResult != null ? billingResult.getDebugMessage() : "{empty message}"));
            this.f130241e.mo119027a(1, Collections.EMPTY_MAP);
            return;
        }
        if (list == null || list.isEmpty()) {
            C18276z0.m119114a("GooglePlayProductHelper: null list of skuDetail has been received");
            this.f130241e.mo119027a(0, Collections.EMPTY_MAP);
            return;
        }
        HashMap map = new HashMap();
        C18276z0.m119114a("GooglePlayProductHelper: populating map of skuDetails data");
        for (SkuDetails skuDetails : list) {
            try {
                map.put(skuDetails.getSku(), new JSONObject(skuDetails.getOriginalJson()));
            } catch (Throwable th) {
                C18276z0.m119119b("GooglePlayProductHelper error: exception while parsing skuData", th);
            }
        }
        this.f130241e.mo119027a(0, map);
    }
}
