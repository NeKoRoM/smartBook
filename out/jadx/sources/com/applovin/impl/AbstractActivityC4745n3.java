package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.impl.sdk.C5018j;
import com.applovin.sdk.C5388R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.n3 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractActivityC4745n3 extends AbstractActivityC4910re {

    /* JADX INFO: renamed from: a */
    private C5018j f56851a;

    /* JADX INFO: renamed from: b */
    private AbstractViewOnClickListenerC4284dc f56852b;

    /* JADX INFO: renamed from: com.applovin.impl.n3$a */
    class a extends AbstractViewOnClickListenerC4284dc {

        /* JADX INFO: renamed from: f */
        final /* synthetic */ List f56853f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ List f56854g;

        /* JADX INFO: renamed from: h */
        final /* synthetic */ List f56855h;

        /* JADX INFO: renamed from: i */
        final /* synthetic */ List f56856i;

        /* JADX INFO: renamed from: j */
        final /* synthetic */ List f56857j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, List list, List list2, List list3, List list4, List list5) {
            super(context);
            this.f56853f = list;
            this.f56854g = list2;
            this.f56855h = list3;
            this.f56856i = list4;
            this.f56857j = list5;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: b */
        protected int mo46357b() {
            return c.values().length;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: c */
        protected List mo46358c(int i3) {
            List list;
            boolean z2 = true;
            if (i3 == c.MISSING_TC_NETWORKS.ordinal()) {
                list = this.f56853f;
            } else if (i3 == c.MISSING_AC_NETWORKS.ordinal()) {
                list = this.f56854g;
            } else {
                z2 = false;
                if (i3 == c.LISTED_TC_NETWORKS.ordinal()) {
                    list = this.f56855h;
                } else {
                    list = i3 == c.LISTED_AC_NETWORKS.ordinal() ? this.f56856i : this.f56857j;
                }
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractActivityC4745n3.this.m50205a((C4919rn) it.next(), z2));
            }
            return arrayList;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: d */
        protected int mo46359d(int i3) {
            if (i3 == c.MISSING_TC_NETWORKS.ordinal()) {
                return this.f56853f.size();
            }
            if (i3 == c.MISSING_AC_NETWORKS.ordinal()) {
                return this.f56854g.size();
            }
            if (i3 == c.LISTED_TC_NETWORKS.ordinal()) {
                return this.f56855h.size();
            }
            return i3 == c.LISTED_AC_NETWORKS.ordinal() ? this.f56856i.size() : this.f56857j.size();
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: e */
        protected C4245cc mo46360e(int i3) {
            if (i3 == c.MISSING_TC_NETWORKS.ordinal()) {
                return new C4365fj("MISSING TCF VENDORS (TC STRING)");
            }
            if (i3 == c.MISSING_AC_NETWORKS.ordinal()) {
                return new C4365fj("MISSING ATP NETWORKS (AC STRING)");
            }
            if (i3 == c.LISTED_TC_NETWORKS.ordinal()) {
                return new C4365fj("LISTED TCF VENDORS (TC STRING)");
            }
            return i3 == c.LISTED_AC_NETWORKS.ordinal() ? new C4365fj("LISTED ATP NETWORKS (AC STRING)") : new C4365fj("NON-CONFIGURABLE NETWORKS");
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.n3$b */
    /* JADX INFO: loaded from: classes11.dex */
    class b implements AbstractViewOnClickListenerC4284dc.a {
        b() {
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc.a
        /* JADX INFO: renamed from: a */
        public void mo47284a(C4541kb c4541kb, C4245cc c4245cc) {
            AbstractC5325yp.m54229a(c4245cc.m46817c(), c4245cc.m46816b(), AbstractActivityC4745n3.this);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.n3$c */
    /* JADX INFO: loaded from: classes2.dex */
    private enum c {
        MISSING_TC_NETWORKS,
        MISSING_AC_NETWORKS,
        LISTED_TC_NETWORKS,
        LISTED_AC_NETWORKS,
        OTHER_NETWORKS
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public C4245cc m50205a(C4919rn c4919rn, boolean z2) {
        C4245cc.b bVarM46813a = C4245cc.m46813a();
        boolean zM50892b = this.f56851a.m52068j0().m50892b();
        C4919rn.a aVarM51308f = c4919rn.m51308f();
        C4919rn.a aVar = C4919rn.a.TCF_VENDOR;
        if (aVarM51308f == aVar || (c4919rn.m51308f() == C4919rn.a.ATP_NETWORK && zM50892b)) {
            String strM51305c = c4919rn.m51305c();
            String str = c4919rn.m51308f() == aVar ? "IAB Vendor ID: " : "Google ATP ID: ";
            bVarM46813a.m46839d(strM51305c).m46838d(z2 ? -65536 : -16777216).m46834b(strM51305c).m46829a(str + c4919rn.m51306d()).m46830a(true);
        } else {
            bVarM46813a.m46839d(c4919rn.m51304b());
        }
        return bVarM46813a.m46831a();
    }

    @Override // com.applovin.impl.AbstractActivityC4910re
    protected C5018j getSdk() {
        return this.f56851a;
    }

    public void initialize(List<C4919rn> list, List<C4919rn> list2, List<C4919rn> list3, List<C4919rn> list4, List<C4919rn> list5, C5018j c5018j) {
        this.f56851a = c5018j;
        a aVar = new a(this, list, list2, list3, list4, list5);
        this.f56852b = aVar;
        aVar.m47281a(new b());
        this.f56852b.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.AbstractActivityC4910re, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C5388R.layout.mediation_debugger_list_view);
        setTitle("Configured CMP Networks");
        ((ListView) findViewById(C5388R.id.listView)).setAdapter((ListAdapter) this.f56852b);
    }
}
