package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxDebuggerCmpNetworksListActivity;
import com.applovin.mediation.MaxDebuggerTcfStringActivity;
import com.applovin.sdk.C5388R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.pn */
/* JADX INFO: loaded from: classes14.dex */
public abstract class AbstractActivityC4839pn extends AbstractActivityC4910re {

    /* JADX INFO: renamed from: a */
    private C5018j f57380a;

    /* JADX INFO: renamed from: b */
    private AbstractViewOnClickListenerC4284dc f57381b;

    /* JADX INFO: renamed from: c */
    private final List f57382c = new ArrayList();

    /* JADX INFO: renamed from: d */
    private final List f57383d = new ArrayList();

    /* JADX INFO: renamed from: f */
    private final List f57384f = new ArrayList();

    /* JADX INFO: renamed from: g */
    private final List f57385g = new ArrayList();

    /* JADX INFO: renamed from: h */
    private final List f57386h = new ArrayList();

    /* JADX INFO: renamed from: com.applovin.impl.pn$a */
    /* JADX INFO: loaded from: classes12.dex */
    class a extends AbstractViewOnClickListenerC4284dc {
        a(Context context) {
            super(context);
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: b */
        protected int mo46357b() {
            return e.values().length;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: c */
        protected List mo46358c(int i3) {
            return i3 == e.IAB_TCF_PARAMETERS.ordinal() ? AbstractActivityC4839pn.this.m50708c() : AbstractActivityC4839pn.this.m50702a();
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: d */
        protected int mo46359d(int i3) {
            return i3 == e.IAB_TCF_PARAMETERS.ordinal() ? d.values().length : c.values().length;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: e */
        protected C4245cc mo46360e(int i3) {
            return i3 == e.IAB_TCF_PARAMETERS.ordinal() ? new C4365fj("IAB TCF Parameters") : new C4365fj("CMP CONFIGURATION");
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.pn$b */
    class b implements AbstractViewOnClickListenerC4284dc.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ SharedPreferencesOnSharedPreferenceChangeListenerC4882qn f57388a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C5018j f57389b;

        /* JADX INFO: renamed from: com.applovin.impl.pn$b$a */
        /* JADX INFO: loaded from: classes5.dex */
        class a implements AbstractC4895r.b {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f57391a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ String f57392b;

            a(String str, String str2) {
                this.f57391a = str;
                this.f57392b = str2;
            }

            @Override // com.applovin.impl.AbstractC4895r.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo49144a(MaxDebuggerTcfStringActivity maxDebuggerTcfStringActivity) {
                maxDebuggerTcfStringActivity.initialize(this.f57391a, this.f57392b, b.this.f57389b);
            }
        }

        /* JADX INFO: renamed from: com.applovin.impl.pn$b$b, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes10.dex */
        class C28238b implements AbstractC4895r.b {
            C28238b() {
            }

            @Override // com.applovin.impl.AbstractC4895r.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo49144a(MaxDebuggerCmpNetworksListActivity maxDebuggerCmpNetworksListActivity) {
                maxDebuggerCmpNetworksListActivity.initialize(AbstractActivityC4839pn.this.f57384f, AbstractActivityC4839pn.this.f57385g, AbstractActivityC4839pn.this.f57382c, AbstractActivityC4839pn.this.f57383d, AbstractActivityC4839pn.this.f57386h, b.this.f57389b);
            }
        }

        b(SharedPreferencesOnSharedPreferenceChangeListenerC4882qn sharedPreferencesOnSharedPreferenceChangeListenerC4882qn, C5018j c5018j) {
            this.f57388a = sharedPreferencesOnSharedPreferenceChangeListenerC4882qn;
            this.f57389b = c5018j;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc.a
        /* JADX INFO: renamed from: a */
        public void mo47284a(C4541kb c4541kb, C4245cc c4245cc) {
            String strM53005a;
            String strM50894c;
            if (c4541kb.m49243b() != e.IAB_TCF_PARAMETERS.ordinal()) {
                if (c4541kb.m49242a() == c.CONFIGURED_NETWORKS.ordinal()) {
                    AbstractC4895r.m50934a(AbstractActivityC4839pn.this, MaxDebuggerCmpNetworksListActivity.class, this.f57389b.m52054e(), new C28238b());
                    return;
                } else {
                    AbstractC5325yp.m54229a(c4245cc.m46817c(), c4245cc.m46816b(), AbstractActivityC4839pn.this);
                    return;
                }
            }
            if (c4541kb.m49242a() == d.TC_STRING.ordinal()) {
                strM53005a = C5171uj.f59664s.m53005a();
                strM50894c = this.f57388a.m50902k();
            } else {
                strM53005a = C5171uj.f59665t.m53005a();
                strM50894c = this.f57388a.m50894c();
            }
            AbstractC4895r.m50934a(AbstractActivityC4839pn.this, MaxDebuggerTcfStringActivity.class, this.f57389b.m52054e(), new a(strM53005a, strM50894c));
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.pn$c */
    /* JADX INFO: loaded from: classes8.dex */
    private enum c {
        CMP_SDK_ID,
        CMP_SDK_VERSION,
        INSTRUCTIONS,
        CONFIGURED_NETWORKS
    }

    /* JADX INFO: renamed from: com.applovin.impl.pn$d */
    /* JADX INFO: loaded from: classes5.dex */
    private enum d {
        GDPR_APPLIES,
        TC_STRING,
        AC_STRING
    }

    /* JADX INFO: renamed from: com.applovin.impl.pn$e */
    /* JADX INFO: loaded from: classes11.dex */
    private enum e {
        IAB_TCF_PARAMETERS,
        CMP_CONFIGURATION
    }

    /* JADX INFO: renamed from: a */
    private C4245cc m50700a(String str, Integer num) {
        return C4245cc.m46814a(C4245cc.c.RIGHT_DETAIL).m46839d(str).m46837c(num != null ? num.toString() : "No value set").m46836c(num != null ? -16777216 : -65536).m46831a();
    }

    /* JADX INFO: renamed from: a */
    private C4245cc m50701a(String str, String str2, boolean z2) {
        boolean zIsValidString = StringUtils.isValidString(str2);
        if (zIsValidString && str2.length() > 35) {
            str2 = str2.substring(0, 35) + "...";
        }
        C4245cc.b bVarM46839d = C4245cc.m46814a(C4245cc.c.DETAIL).m46839d(str);
        if (!zIsValidString) {
            str2 = "No value set";
        }
        C4245cc.b bVarM46830a = bVarM46839d.m46837c(str2).m46836c(z2 ? -65536 : -16777216).m46830a(zIsValidString);
        if (zIsValidString) {
            bVarM46830a.m46827a(this);
        }
        return bVarM46830a.m46831a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public List m50702a() {
        String str;
        ArrayList arrayList = new ArrayList(c.values().length);
        int size = this.f57384f.size() + this.f57385g.size();
        arrayList.add(m50706b());
        arrayList.add(m50700a(C5171uj.f59662q.m53005a(), this.f57380a.m52068j0().m50898f()));
        arrayList.add(C4245cc.m46814a(C4245cc.c.DETAIL).m46839d("To check which networks are missing from your CMP, first make sure that you have granted consent to all networks through your CMP flow. Then add the following networks to your CMP network list.").m46831a());
        C4245cc.b bVarM46839d = C4245cc.m46814a(C4245cc.c.RIGHT_DETAIL).m46839d("Configured CMP Networks");
        if (size > 0) {
            str = "Missing " + size + " network(s)";
        } else {
            str = "";
        }
        arrayList.add(bVarM46839d.m46837c(str).m46836c(size > 0 ? -65536 : -16777216).m46827a(this).m46830a(true).m46831a());
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private void m50704a(C4919rn c4919rn, List list) {
        if (c4919rn.m51306d() != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (c4919rn.m51306d().equals(((C4919rn) it.next()).m51306d())) {
                    return;
                }
            }
        }
        list.add(c4919rn);
    }

    /* JADX INFO: renamed from: a */
    private void m50705a(List list) {
        boolean zM50892b = this.f57380a.m52068j0().m50892b();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C4919rn c4919rn = (C4919rn) it.next();
            if (c4919rn.m51308f() == C4919rn.a.TCF_VENDOR) {
                if (Boolean.TRUE.equals(c4919rn.m51302a())) {
                    m50704a(c4919rn, this.f57382c);
                } else {
                    m50704a(c4919rn, this.f57384f);
                }
            } else if (c4919rn.m51308f() != C4919rn.a.ATP_NETWORK) {
                this.f57386h.add(c4919rn);
            } else if (!zM50892b) {
                this.f57386h.add(c4919rn);
            } else if (Boolean.TRUE.equals(c4919rn.m51302a())) {
                m50704a(c4919rn, this.f57383d);
            } else {
                m50704a(c4919rn, this.f57385g);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private C4245cc m50706b() {
        C4245cc.b bVarM46830a;
        String strM53005a = C5171uj.f59661p.m53005a();
        Integer numM50897e = this.f57380a.m52068j0().m50897e();
        if (StringUtils.isValidString(this.f57380a.m52068j0().m50896d())) {
            bVarM46830a = C4245cc.m46814a(C4245cc.c.RIGHT_DETAIL);
        } else {
            C4245cc.b bVarM46834b = C4245cc.m46814a(C4245cc.c.DETAIL).m46834b("Unknown CMP SDK ID");
            bVarM46830a = bVarM46834b.m46829a("Your integrated CMP might not be Google-certified. " + ("SharedPreferences value for key " + strM53005a + " is " + numM50897e + ".") + "\n\nIf you use Google AdMob or Google Ad Manager, make sure that the integrated CMP is included in the list of Google-certified CMPs at: https://support.google.com/admob/answer/13554116").m46826a(C5388R.drawable.applovin_ic_warning).m46832b(AbstractC5118t3.m52562a(C5388R.color.applovin_sdk_warningColor, this)).m46830a(true);
        }
        bVarM46830a.m46839d(strM53005a);
        bVarM46830a.m46837c(numM50897e != null ? numM50897e.toString() : "No value set");
        bVarM46830a.m46836c(numM50897e != null ? -16777216 : -65536);
        return bVarM46830a.m46831a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public List m50708c() {
        ArrayList arrayList = new ArrayList(d.values().length);
        Integer numM50899g = this.f57380a.m52068j0().m50899g();
        String strM50902k = this.f57380a.m52068j0().m50902k();
        String strM50894c = this.f57380a.m52068j0().m50894c();
        arrayList.add(m50700a(C5171uj.f59663r.m53005a(), numM50899g));
        arrayList.add(m50701a(C5171uj.f59664s.m53005a(), strM50902k, !AbstractC5138tn.m52715b(strM50902k)));
        arrayList.add(m50701a(C5171uj.f59665t.m53005a(), strM50894c, false));
        return arrayList;
    }

    @Override // com.applovin.impl.AbstractActivityC4910re
    protected C5018j getSdk() {
        return this.f57380a;
    }

    public void initialize(C5018j c5018j) {
        this.f57380a = c5018j;
        SharedPreferencesOnSharedPreferenceChangeListenerC4882qn sharedPreferencesOnSharedPreferenceChangeListenerC4882qnM52068j0 = c5018j.m52068j0();
        m50705a(sharedPreferencesOnSharedPreferenceChangeListenerC4882qnM52068j0.m50900i());
        a aVar = new a(this);
        this.f57381b = aVar;
        aVar.m47281a(new b(sharedPreferencesOnSharedPreferenceChangeListenerC4882qnM52068j0, c5018j));
        this.f57381b.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.AbstractActivityC4910re, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C5388R.layout.mediation_debugger_list_view);
        setTitle("CMP (Consent Management Platform)");
        ((ListView) findViewById(C5388R.id.listView)).setAdapter((ListAdapter) this.f57381b);
    }

    @Override // com.applovin.impl.AbstractActivityC4910re, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        AbstractViewOnClickListenerC4284dc abstractViewOnClickListenerC4284dc = this.f57381b;
        if (abstractViewOnClickListenerC4284dc != null) {
            abstractViewOnClickListenerC4284dc.m47281a((AbstractViewOnClickListenerC4284dc.a) null);
        }
    }
}
