package com.applovin.impl;

import android.os.Bundle;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.impl.sdk.C5018j;
import com.applovin.mediation.MaxDebuggerMultiAdActivity;
import com.applovin.sdk.C5388R;

/* JADX INFO: renamed from: com.applovin.impl.ke */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractActivityC4544ke extends AbstractActivityC4910re {

    /* JADX INFO: renamed from: a */
    private C4581le f55875a;

    /* JADX INFO: renamed from: b */
    private ListView f55876b;

    /* JADX INFO: renamed from: com.applovin.impl.ke$a */
    /* JADX INFO: loaded from: classes10.dex */
    class a implements AbstractViewOnClickListenerC4284dc.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4507je f55877a;

        /* JADX INFO: renamed from: com.applovin.impl.ke$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes12.dex */
        class C28234a implements AbstractC4895r.b {
            C28234a() {
            }

            @Override // com.applovin.impl.AbstractC4895r.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo49144a(MaxDebuggerMultiAdActivity maxDebuggerMultiAdActivity) {
                maxDebuggerMultiAdActivity.initialize(a.this.f55877a);
            }
        }

        a(C4507je c4507je) {
            this.f55877a = c4507je;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc.a
        /* JADX INFO: renamed from: a */
        public void mo47284a(C4541kb c4541kb, C4245cc c4245cc) {
            if (c4541kb.m49243b() != C4581le.a.TEST_ADS.ordinal()) {
                AbstractC5325yp.m54229a(c4245cc.m46817c(), c4245cc.m46816b(), AbstractActivityC4544ke.this);
                return;
            }
            C5018j c5018jM49039o = this.f55877a.m49039o();
            C4507je.b bVarM49049y = this.f55877a.m49049y();
            if (!AbstractActivityC4544ke.this.f55875a.m49538a(c4541kb)) {
                AbstractC5325yp.m54229a(c4245cc.m46817c(), c4245cc.m46816b(), AbstractActivityC4544ke.this);
                return;
            }
            if (C4507je.b.READY == bVarM49049y) {
                AbstractC4895r.m50934a(AbstractActivityC4544ke.this, MaxDebuggerMultiAdActivity.class, c5018jM49039o.m52054e(), new C28234a());
            } else if (C4507je.b.DISABLED != bVarM49049y) {
                AbstractC5325yp.m54229a(c4245cc.m46817c(), c4245cc.m46816b(), AbstractActivityC4544ke.this);
            } else {
                c5018jM49039o.m52070k0().m53589a();
                AbstractC5325yp.m54229a(c4245cc.m46817c(), c4245cc.m46816b(), AbstractActivityC4544ke.this);
            }
        }
    }

    public AbstractActivityC4544ke() {
        this.communicatorTopics.add("adapter_initialization_status");
        this.communicatorTopics.add("network_sdk_version_updated");
    }

    @Override // com.applovin.impl.AbstractActivityC4910re
    protected C5018j getSdk() {
        C4581le c4581le = this.f55875a;
        if (c4581le != null) {
            return c4581le.m49539h().m49039o();
        }
        return null;
    }

    public void initialize(C4507je c4507je) {
        setTitle(c4507je.m49031g());
        C4581le c4581le = new C4581le(c4507je, this);
        this.f55875a = c4581le;
        c4581le.m47281a(new a(c4507je));
    }

    @Override // com.applovin.impl.AbstractActivityC4910re, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C5388R.layout.mediation_debugger_list_view);
        ListView listView = (ListView) findViewById(C5388R.id.listView);
        this.f55876b = listView;
        listView.setAdapter((ListAdapter) this.f55875a);
    }

    @Override // com.applovin.impl.AbstractActivityC4910re, com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if (this.f55875a.m49539h().m49026b().equals(appLovinCommunicatorMessage.getMessageData().getString("adapter_class", ""))) {
            this.f55875a.m49540k();
            this.f55875a.m47283c();
        }
    }
}
