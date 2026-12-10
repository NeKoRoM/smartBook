package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.impl.sdk.C5018j;
import com.applovin.sdk.C5388R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.nn */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractActivityC4765nn extends AbstractActivityC4910re {

    /* JADX INFO: renamed from: a */
    private C5018j f56981a;

    /* JADX INFO: renamed from: b */
    private AbstractViewOnClickListenerC4284dc f56982b;

    /* JADX INFO: renamed from: com.applovin.impl.nn$a */
    /* JADX INFO: loaded from: classes3.dex */
    class a extends AbstractViewOnClickListenerC4284dc {

        /* JADX INFO: renamed from: f */
        final /* synthetic */ ArrayList f56983f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ ArrayList f56984g;

        /* JADX INFO: renamed from: h */
        final /* synthetic */ boolean f56985h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
            super(context);
            this.f56983f = arrayList;
            this.f56984g = arrayList2;
            this.f56985h = z2;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: b */
        protected int mo46357b() {
            return b.values().length;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: c */
        protected List mo46358c(int i3) {
            return i3 == b.TC_NETWORKS.ordinal() ? this.f56983f : this.f56984g;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: d */
        protected int mo46359d(int i3) {
            return i3 == b.TC_NETWORKS.ordinal() ? this.f56983f.size() : this.f56984g.size();
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: e */
        protected C4245cc mo46360e(int i3) {
            if (i3 == b.TC_NETWORKS.ordinal()) {
                return new C4365fj("TCF VENDORS (TC STRING)");
            }
            return new C4365fj(this.f56985h ? "ATP NETWORKS (AC STRING)" : "APPLOVIN PRIVACY SETTING");
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.nn$b */
    private enum b {
        TC_NETWORKS,
        AC_NETWORKS
    }

    /* JADX INFO: renamed from: a */
    private C4245cc m50309a(String str, String str2) {
        return C4245cc.m46813a().m46839d(str).m46837c(str2).m46831a();
    }

    @Override // com.applovin.impl.AbstractActivityC4910re
    protected C5018j getSdk() {
        return this.f56981a;
    }

    public void initialize(C5018j c5018j) {
        this.f56981a = c5018j;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String strM45769a = AbstractC4123a4.m45764b().m45769a(this);
        boolean zM50892b = c5018j.m52068j0().m50892b();
        if (!zM50892b) {
            arrayList2.add(m50309a("Has User Consent", strM45769a));
        }
        for (C4919rn c4919rn : c5018j.m52068j0().m50900i()) {
            Boolean boolM51302a = c4919rn.m51302a();
            if (boolM51302a != null) {
                if (c4919rn.m51308f() == C4919rn.a.TCF_VENDOR) {
                    arrayList.add(m50309a(c4919rn.m51304b(), String.valueOf(boolM51302a)));
                } else if (c4919rn.m51308f() == C4919rn.a.ATP_NETWORK) {
                    arrayList2.add(m50309a(c4919rn.m51304b(), String.valueOf(boolM51302a)));
                }
            } else if (zM50892b && c4919rn.m51308f() == C4919rn.a.ATP_NETWORK) {
                arrayList2.add(m50309a(c4919rn.m51304b(), strM45769a));
            }
        }
        a aVar = new a(this, arrayList, arrayList2, zM50892b);
        this.f56982b = aVar;
        aVar.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.AbstractActivityC4910re, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C5388R.layout.mediation_debugger_list_view);
        setTitle("Network Consent Statuses");
        ((ListView) findViewById(C5388R.id.listView)).setAdapter((ListAdapter) this.f56982b);
    }
}
