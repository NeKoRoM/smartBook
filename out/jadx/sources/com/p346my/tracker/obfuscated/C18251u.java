package com.p346my.tracker.obfuscated;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.u */
/* JADX INFO: loaded from: classes13.dex */
public final class C18251u {

    /* JADX INFO: renamed from: a */
    final Context f130278a;

    /* JADX INFO: renamed from: b */
    final C18226p f130279b;

    /* JADX INFO: renamed from: c */
    final C18226p.c f130280c = new C18226p.c() { // from class: com.my.tracker.obfuscated.p3
        @Override // com.p346my.tracker.obfuscated.C18226p.c
        /* JADX INFO: renamed from: a */
        public final void mo118851a(List list) {
            this.f130035a.m119038b(list);
        }
    };

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.u$a */
    final class a implements C18246t.b {

        /* JADX INFO: renamed from: a */
        private final List<C18256v> f130281a;

        a(List<C18256v> list) {
            this.f130281a = list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m119040a(Map map) {
            for (C18256v c18256v : this.f130281a) {
                c18256v.m119061a((JSONObject) map.get(c18256v.m119064c()));
            }
            C18251u.this.f130279b.m118848d(this.f130281a);
        }

        @Override // com.p346my.tracker.obfuscated.C18246t.b
        /* JADX INFO: renamed from: a */
        public void mo119027a(int i3, final Map<String, JSONObject> map) {
            if (i3 == 1) {
                C18276z0.m119118b("GooglePlayPurchaseHandler error: can't retrieve information about products");
            } else {
                C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.r3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f130080b.m119040a(map);
                    }
                });
            }
        }
    }

    private C18251u(C18226p c18226p, Context context) {
        this.f130279b = c18226p;
        this.f130278a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static C18251u m119028a(C18226p c18226p, Context context) {
        return new C18251u(c18226p, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m119030a(String str, String str2) {
        C18256v c18256vM119058a = C18256v.m119058a(str, str2, C18272y0.m119104a());
        if (c18256vM119058a == null) {
            return;
        }
        this.f130279b.m118834a(Collections.singletonList(c18256vM119058a), this.f130280c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m119031a(List list) {
        C18276z0.m119114a("GooglePlayPurchaseHandler: iterating over unchecked list of objects");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C18256v c18256vM119013a = C18246t.m119013a(it.next());
            if (c18256vM119013a == null) {
                C18276z0.m119114a("GooglePlayPurchaseHandler: null purchase data after processing");
            } else {
                arrayList.add(c18256vM119013a);
            }
        }
        if (arrayList.isEmpty()) {
            C18276z0.m119114a("GooglePlayPurchaseHandler: skip empty purchases list");
        } else {
            this.f130279b.m118834a(arrayList, this.f130280c);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m119033a() {
        this.f130279b.m118826a(this.f130280c);
    }

    /* JADX INFO: renamed from: a */
    public void m119034a(int i3, Intent intent) {
        if (!C18246t.f130235g.booleanValue()) {
            C18276z0.m119118b("GooglePlayPurchaseHandler error: classes com.android.billingclient:billing aren't found");
            return;
        }
        if (i3 != -1) {
            C18276z0.m119114a("GooglePlayPurchaseHandler: result code isn't equal to RESULT_OK");
            return;
        }
        if (intent == null) {
            C18276z0.m119114a("GooglePlayPurchaseHandler: empty intent has been received");
            return;
        }
        final String stringExtra = intent.getStringExtra("INAPP_PURCHASE_DATA");
        if (TextUtils.isEmpty(stringExtra)) {
            C18276z0.m119114a("GooglePlayPurchaseHandler: empty purchase data in intent");
            return;
        }
        final String stringExtra2 = intent.getStringExtra("INAPP_DATA_SIGNATURE");
        if (stringExtra2 == null) {
            C18276z0.m119114a("GooglePlayPurchaseHandler: null data signature in intent");
        } else {
            C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.q3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f130057b.m119030a(stringExtra, stringExtra2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public void m119035a(int i3, final List<Object> list) {
        if (i3 != 0) {
            C18276z0.m119114a("GooglePlayPurchaseHandler: response code isn't equal to BILLING_OK_RESPONSE_CODE");
            return;
        }
        if (list == null || list.isEmpty()) {
            C18276z0.m119114a("GooglePlayPurchaseHandler: null or empty purchases list has been received");
        } else if (C18246t.f130235g.booleanValue()) {
            C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.o3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f130019b.m119031a(list);
                }
            });
        } else {
            C18276z0.m119118b("GooglePlayPurchaseHandler error: classes com.android.billingclient:billing aren't found");
        }
    }

    /* JADX INFO: renamed from: a */
    void m119036a(List<C18256v> list, boolean z2) {
        if (list.isEmpty()) {
            C18276z0.m119114a(z2 ? "GooglePlayPurchaseHandler: empty inapp raw purchases list" : "GooglePlayPurchaseHandler: empty subs raw purchases list");
        } else {
            C18246t.m119017a(list, z2, new a(list), this.f130278a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m119037a(JSONObject jSONObject, JSONObject jSONObject2, String str, Map<String, String> map) {
        this.f130279b.m118836a(jSONObject, jSONObject2, str, map);
    }

    /* JADX INFO: renamed from: b */
    void m119038b(List<C18256v> list) {
        C18276z0.m119114a("GooglePlayPurchaseHandler: processing raw purchases");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (C18256v c18256v : list) {
            String strM119064c = c18256v.m119064c();
            if (c18256v.m119068g()) {
                C18276z0.m119114a("GooglePlayPurchaseHandler: inapp raw purchase, product id: " + strM119064c);
                arrayList2.add(c18256v);
            } else {
                C18276z0.m119114a("GooglePlayPurchaseHandler: subs raw purchase, product id: " + strM119064c);
                arrayList.add(c18256v);
            }
        }
        m119036a((List<C18256v>) arrayList, false);
        m119036a((List<C18256v>) arrayList2, true);
    }
}
