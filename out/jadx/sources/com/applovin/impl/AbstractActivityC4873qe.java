package com.applovin.impl;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.database.DataSetObserver;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxDebuggerAdUnitsListActivity;
import com.applovin.mediation.MaxDebuggerDetailActivity;
import com.applovin.mediation.MaxDebuggerTcfConsentStatusesListActivity;
import com.applovin.mediation.MaxDebuggerTcfInfoListActivity;
import com.applovin.mediation.MaxDebuggerTestLiveNetworkActivity;
import com.applovin.mediation.MaxDebuggerTestModeNetworkActivity;
import com.applovin.mediation.MaxDebuggerUnifiedFlowActivity;
import com.applovin.sdk.C5388R;

/* JADX INFO: renamed from: com.applovin.impl.qe */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractActivityC4873qe extends AbstractActivityC4910re {

    /* JADX INFO: renamed from: a */
    private C5092se f57541a;

    /* JADX INFO: renamed from: b */
    private DataSetObserver f57542b;

    /* JADX INFO: renamed from: c */
    private FrameLayout f57543c;

    /* JADX INFO: renamed from: d */
    private ListView f57544d;

    /* JADX INFO: renamed from: f */
    private C4778o f57545f;

    /* JADX INFO: renamed from: com.applovin.impl.qe$a */
    /* JADX INFO: loaded from: classes8.dex */
    class a extends DataSetObserver {
        a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            AbstractActivityC4873qe.this.m50837a();
            AbstractActivityC4873qe abstractActivityC4873qe = AbstractActivityC4873qe.this;
            abstractActivityC4873qe.m50843b((Context) abstractActivityC4873qe);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.qe$b */
    /* JADX INFO: loaded from: classes14.dex */
    class b implements AbstractViewOnClickListenerC4284dc.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4858q f57547a;

        /* JADX INFO: renamed from: com.applovin.impl.qe$b$a */
        /* JADX INFO: loaded from: classes4.dex */
        class a implements AbstractC4895r.b {
            a() {
            }

            @Override // com.applovin.impl.AbstractC4895r.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo49144a(MaxDebuggerUnifiedFlowActivity maxDebuggerUnifiedFlowActivity) {
                maxDebuggerUnifiedFlowActivity.initialize(AbstractActivityC4873qe.this.f57541a.m52490s());
            }
        }

        /* JADX INFO: renamed from: com.applovin.impl.qe$b$b, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes6.dex */
        class C28240b implements AbstractC4895r.b {
            C28240b() {
            }

            @Override // com.applovin.impl.AbstractC4895r.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo49144a(MaxDebuggerTcfInfoListActivity maxDebuggerTcfInfoListActivity) {
                maxDebuggerTcfInfoListActivity.initialize(AbstractActivityC4873qe.this.f57541a.m52490s());
            }
        }

        /* JADX INFO: renamed from: com.applovin.impl.qe$b$c */
        /* JADX INFO: loaded from: classes4.dex */
        class c implements AbstractC4895r.b {
            c() {
            }

            @Override // com.applovin.impl.AbstractC4895r.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo49144a(MaxDebuggerTcfConsentStatusesListActivity maxDebuggerTcfConsentStatusesListActivity) {
                maxDebuggerTcfConsentStatusesListActivity.initialize(AbstractActivityC4873qe.this.f57541a.m52490s());
            }
        }

        /* JADX INFO: renamed from: com.applovin.impl.qe$b$d */
        /* JADX INFO: loaded from: classes10.dex */
        class d implements AbstractC4895r.b {
            d() {
            }

            @Override // com.applovin.impl.AbstractC4895r.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo49144a(MaxDebuggerAdUnitsListActivity maxDebuggerAdUnitsListActivity) {
                maxDebuggerAdUnitsListActivity.initialize(AbstractActivityC4873qe.this.f57541a.m52484e(), false, AbstractActivityC4873qe.this.f57541a.m52490s());
            }
        }

        /* JADX INFO: renamed from: com.applovin.impl.qe$b$e */
        class e implements AbstractC4895r.b {
            e() {
            }

            @Override // com.applovin.impl.AbstractC4895r.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo49144a(MaxDebuggerTestLiveNetworkActivity maxDebuggerTestLiveNetworkActivity) {
                maxDebuggerTestLiveNetworkActivity.initialize(AbstractActivityC4873qe.this.f57541a.m52487j(), AbstractActivityC4873qe.this.f57541a.m52492u(), AbstractActivityC4873qe.this.f57541a.m52490s());
            }
        }

        /* JADX INFO: renamed from: com.applovin.impl.qe$b$f */
        /* JADX INFO: loaded from: classes6.dex */
        class f implements AbstractC4895r.b {
            f() {
            }

            @Override // com.applovin.impl.AbstractC4895r.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo49144a(MaxDebuggerTestModeNetworkActivity maxDebuggerTestModeNetworkActivity) {
                maxDebuggerTestModeNetworkActivity.initialize(AbstractActivityC4873qe.this.f57541a.m52491t(), AbstractActivityC4873qe.this.f57541a.m52490s());
            }
        }

        /* JADX INFO: renamed from: com.applovin.impl.qe$b$g */
        /* JADX INFO: loaded from: classes9.dex */
        class g implements AbstractC4895r.b {
            g() {
            }

            @Override // com.applovin.impl.AbstractC4895r.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo49144a(MaxDebuggerAdUnitsListActivity maxDebuggerAdUnitsListActivity) {
                maxDebuggerAdUnitsListActivity.initialize(AbstractActivityC4873qe.this.f57541a.m52488n(), true, AbstractActivityC4873qe.this.f57541a.m52490s());
            }
        }

        /* JADX INFO: renamed from: com.applovin.impl.qe$b$h */
        /* JADX INFO: loaded from: classes8.dex */
        class h implements AbstractC4895r.b {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C4245cc f57556a;

            h(C4245cc c4245cc) {
                this.f57556a = c4245cc;
            }

            @Override // com.applovin.impl.AbstractC4895r.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo49144a(MaxDebuggerDetailActivity maxDebuggerDetailActivity) {
                maxDebuggerDetailActivity.initialize(((C4213bg) this.f57556a).m46576r());
            }
        }

        b(C4858q c4858q) {
            this.f57547a = c4858q;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc.a
        /* JADX INFO: renamed from: a */
        public void mo47284a(C4541kb c4541kb, C4245cc c4245cc) {
            int iM49243b = c4541kb.m49243b();
            if (iM49243b == C5092se.e.APP_INFO.ordinal()) {
                AbstractC5325yp.m54229a(c4245cc.m46817c(), c4245cc.m46816b(), AbstractActivityC4873qe.this);
                return;
            }
            if (iM49243b == C5092se.e.MAX.ordinal()) {
                if (AbstractActivityC4873qe.this.f57541a.m52481a(c4245cc)) {
                    AbstractC4895r.m50934a(AbstractActivityC4873qe.this, MaxDebuggerUnifiedFlowActivity.class, this.f57547a, new a());
                    return;
                } else {
                    AbstractC5325yp.m54229a(c4245cc.m46817c(), c4245cc.m46816b(), AbstractActivityC4873qe.this);
                    return;
                }
            }
            if (iM49243b == C5092se.e.PRIVACY.ordinal()) {
                if (c4541kb.m49242a() != C5092se.d.CMP.ordinal()) {
                    if (c4541kb.m49242a() == C5092se.d.NETWORK_CONSENT_STATUSES.ordinal()) {
                        AbstractC4895r.m50934a(AbstractActivityC4873qe.this, MaxDebuggerTcfConsentStatusesListActivity.class, this.f57547a, new c());
                        return;
                    }
                    return;
                } else if (StringUtils.isValidString(AbstractActivityC4873qe.this.f57541a.m52490s().m52068j0().m50902k())) {
                    AbstractC4895r.m50934a(AbstractActivityC4873qe.this, MaxDebuggerTcfInfoListActivity.class, this.f57547a, new C28240b());
                    return;
                } else {
                    AbstractC5325yp.m54229a(c4245cc.m46817c(), c4245cc.m46816b(), AbstractActivityC4873qe.this);
                    return;
                }
            }
            if (iM49243b != C5092se.e.ADS.ordinal()) {
                if ((iM49243b == C5092se.e.MICRO_SDK_PARTNER_NETWORKS.ordinal() || iM49243b == C5092se.e.INCOMPLETE_NETWORKS.ordinal() || iM49243b == C5092se.e.COMPLETED_NETWORKS.ordinal()) && (c4245cc instanceof C4213bg)) {
                    AbstractC4895r.m50934a(AbstractActivityC4873qe.this, MaxDebuggerDetailActivity.class, this.f57547a, new h(c4245cc));
                    return;
                }
                return;
            }
            if (c4541kb.m49242a() == C5092se.b.AD_UNITS.ordinal()) {
                if (AbstractActivityC4873qe.this.f57541a.m52484e().size() > 0) {
                    AbstractC4895r.m50934a(AbstractActivityC4873qe.this, MaxDebuggerAdUnitsListActivity.class, this.f57547a, new d());
                    return;
                } else {
                    AbstractC5325yp.m54229a("No live ad units", "Please setup or enable your MAX ad units on https://applovin.com.", AbstractActivityC4873qe.this);
                    return;
                }
            }
            if (c4541kb.m49242a() == C5092se.b.SELECT_LIVE_NETWORKS.ordinal()) {
                if (AbstractActivityC4873qe.this.f57541a.m52487j().size() <= 0 && AbstractActivityC4873qe.this.f57541a.m52492u().size() <= 0) {
                    AbstractC5325yp.m54229a("Complete Integrations", "Please complete integrations in order to access this.", AbstractActivityC4873qe.this);
                    return;
                } else if (AbstractActivityC4873qe.this.f57541a.m52490s().m52070k0().m53594c()) {
                    AbstractC5325yp.m54229a("Restart Required", c4245cc.m46816b(), AbstractActivityC4873qe.this);
                    return;
                } else {
                    AbstractC4895r.m50934a(AbstractActivityC4873qe.this, MaxDebuggerTestLiveNetworkActivity.class, this.f57547a, new e());
                    return;
                }
            }
            if (c4541kb.m49242a() != C5092se.b.SELECT_TEST_MODE_NETWORKS.ordinal()) {
                if (c4541kb.m49242a() == C5092se.b.INITIALIZATION_AD_UNITS.ordinal()) {
                    AbstractC4895r.m50934a(AbstractActivityC4873qe.this, MaxDebuggerAdUnitsListActivity.class, this.f57547a, new g());
                }
            } else if (!AbstractActivityC4873qe.this.f57541a.m52490s().m52070k0().m53594c()) {
                AbstractActivityC4873qe.this.getSdk().m52070k0().m53589a();
                AbstractC5325yp.m54229a("Restart Required", c4245cc.m46816b(), AbstractActivityC4873qe.this);
            } else if (AbstractActivityC4873qe.this.f57541a.m52491t().size() > 0) {
                AbstractC4895r.m50934a(AbstractActivityC4873qe.this, MaxDebuggerTestModeNetworkActivity.class, this.f57547a, new f());
            } else {
                AbstractC5325yp.m54229a("Complete Integrations", "Please complete integrations in order to access this.", AbstractActivityC4873qe.this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m50837a() {
        C4778o c4778o = this.f57545f;
        if (c4778o != null) {
            c4778o.m50336b();
            this.f57543c.removeView(this.f57545f);
            this.f57545f = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m50838a(Context context) {
        AbstractC5325yp.m54229a(this.f57541a.m52486h(), this.f57541a.m52485g(), context);
    }

    /* JADX INFO: renamed from: b */
    private void m50842b() {
        String strM52489o = this.f57541a.m52489o();
        if (TextUtils.isEmpty(strM52489o)) {
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", strM52489o);
        intent.putExtra("android.intent.extra.TITLE", "Mediation Debugger logs");
        intent.putExtra("android.intent.extra.SUBJECT", "MAX Mediation Debugger logs");
        startActivity(Intent.createChooser(intent, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m50843b(final Context context) {
        if (!StringUtils.isValidString(this.f57541a.m52485g()) || this.f57541a.m52483d()) {
            return;
        }
        this.f57541a.m52482b(true);
        runOnUiThread(new Runnable() { // from class: com.applovin.impl.s10
            @Override // java.lang.Runnable
            public final void run() {
                this.f57921b.m50838a(context);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    private void m50845c() {
        m50837a();
        C4778o c4778o = new C4778o(this, 50, R.attr.progressBarStyleLarge);
        this.f57545f = c4778o;
        c4778o.setColor(-3355444);
        this.f57543c.addView(this.f57545f, new FrameLayout.LayoutParams(-1, -1, 17));
        this.f57543c.bringChildToFront(this.f57545f);
        this.f57545f.m50335a();
    }

    @Override // com.applovin.impl.AbstractActivityC4910re
    protected C5018j getSdk() {
        C5092se c5092se = this.f57541a;
        if (c5092se != null) {
            return c5092se.m52490s();
        }
        return null;
    }

    @Override // com.applovin.impl.AbstractActivityC4910re, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("MAX Mediation Debugger");
        setContentView(C5388R.layout.mediation_debugger_list_view);
        this.f57543c = (FrameLayout) findViewById(R.id.content);
        ListView listView = (ListView) findViewById(C5388R.id.listView);
        this.f57544d = listView;
        listView.setAdapter((ListAdapter) this.f57541a);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C5388R.menu.mediation_debugger_activity_menu, menu);
        return true;
    }

    @Override // com.applovin.impl.AbstractActivityC4910re, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        C5092se c5092se = this.f57541a;
        if (c5092se != null) {
            c5092se.unregisterDataSetObserver(this.f57542b);
            this.f57541a.m47281a((AbstractViewOnClickListenerC4284dc.a) null);
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (C5388R.id.action_share != menuItem.getItemId()) {
            return super.onOptionsItemSelected(menuItem);
        }
        m50842b();
        return true;
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        C5092se c5092se = this.f57541a;
        if (c5092se == null || c5092se.m52493v()) {
            return;
        }
        m50845c();
    }

    public void setListAdapter(C5092se c5092se, C4858q c4858q) {
        DataSetObserver dataSetObserver;
        C5092se c5092se2 = this.f57541a;
        if (c5092se2 != null && (dataSetObserver = this.f57542b) != null) {
            c5092se2.unregisterDataSetObserver(dataSetObserver);
        }
        this.f57541a = c5092se;
        this.f57542b = new a();
        m50843b((Context) this);
        this.f57541a.registerDataSetObserver(this.f57542b);
        this.f57541a.m47281a(new b(c4858q));
    }
}
