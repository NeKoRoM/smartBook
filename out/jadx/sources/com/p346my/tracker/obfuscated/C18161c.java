package com.p346my.tracker.obfuscated;

import android.content.Context;
import android.content.Intent;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.c */
/* JADX INFO: loaded from: classes8.dex */
public final class C18161c implements C18226p.a, C18156b.c {

    /* JADX INFO: renamed from: a */
    final C18226p f129773a;

    /* JADX INFO: renamed from: b */
    final C18237r0 f129774b;

    /* JADX INFO: renamed from: c */
    final C18156b f129775c;

    private C18161c(C18226p c18226p, C18237r0 c18237r0, C18156b.b bVar) {
        this.f129773a = c18226p;
        this.f129774b = c18237r0;
        this.f129775c = bVar.m118505a(this);
    }

    /* JADX INFO: renamed from: a */
    public static C18161c m118521a(C18226p c18226p, C18237r0 c18237r0, Context context) {
        C18156b.b bVarM118485a = C18156b.m118485a(context.getApplicationContext());
        if (bVarM118485a != null) {
            return new C18161c(c18226p, c18237r0, bVarM118485a);
        }
        C18276z0.m119114a("AppGalleryPurchaseHandler: can't support appGallery purchases ");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m118523a(Object obj, String str, String str2, String str3, Map map) {
        JSONObject jSONObjectM118487a = C18156b.m118487a(obj);
        if (jSONObjectM118487a == null) {
            C18276z0.m119114a("AppGalleryPurchaseHandler: error parse productInfo object");
        } else {
            this.f129773a.m118835a(jSONObjectM118487a, str, str2, str3, (Map<String, String>) map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m118524b() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f129774b.m118885b() < 86400000) {
            C18276z0.m119114a("AppGalleryPurchaseHandler: not yet time for tracking");
        } else {
            this.f129775c.m118499a();
            this.f129774b.m118880a(jCurrentTimeMillis);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118526a() {
        this.f129773a.m118825a(this);
        m118530c();
    }

    /* JADX INFO: renamed from: a */
    public void m118527a(int i3, Intent intent) {
        if (i3 != -1) {
            C18276z0.m119114a("AppGalleryPurchaseHandler: result code isn't equal to RESULT_OK");
        } else if (intent == null) {
            C18276z0.m119114a("AppGalleryPurchaseHandler: empty intent has been received");
        } else {
            this.f129775c.m118500a(intent);
        }
    }

    @Override // com.p346my.tracker.obfuscated.C18226p.a
    /* JADX INFO: renamed from: a */
    public void mo118528a(List<C18166d> list) {
        if (list.isEmpty()) {
            C18276z0.m119114a("AppGalleryPurchaseHandler: empty subs raw purchases list");
        } else {
            this.f129775c.m118502a(list);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m118529b(final Object obj, final String str, final String str2, final String str3, final Map<String, String> map) {
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.r1
            @Override // java.lang.Runnable
            public final void run() {
                this.f130067b.m118523a(obj, str, str2, str3, map);
            }
        });
    }

    @Override // com.p346my.tracker.obfuscated.C18156b.c
    /* JADX INFO: renamed from: b */
    public void mo118506b(List<C18166d> list) {
        if (list.isEmpty()) {
            C18276z0.m119114a("AppGalleryPurchaseHandler: can't addAppGalleryRawPurchases, appGalleryRawPurchases is empty");
        } else {
            this.f129773a.m118833a(list, this);
        }
    }

    /* JADX INFO: renamed from: c */
    void m118530c() {
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.q1
            @Override // java.lang.Runnable
            public final void run() {
                this.f130053b.m118524b();
            }
        });
    }

    @Override // com.p346my.tracker.obfuscated.C18156b.c
    /* JADX INFO: renamed from: c */
    public void mo118507c(List<C18166d> list) {
        if (list.isEmpty()) {
            C18276z0.m119114a("AppGalleryPurchaseHandler: can't trackAppGalleryRawPurchases, appGalleryRawPurchases is empty");
        } else {
            this.f129773a.m118846c(list);
        }
    }
}
