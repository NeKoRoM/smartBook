package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannedString;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.C5388R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.vn */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractActivityC5212vn extends AbstractActivityC4910re {

    /* JADX INFO: renamed from: a */
    private C5018j f59858a;

    /* JADX INFO: renamed from: b */
    private List f59859b;

    /* JADX INFO: renamed from: c */
    private AbstractViewOnClickListenerC4284dc f59860c;

    /* JADX INFO: renamed from: d */
    private List f59861d;

    /* JADX INFO: renamed from: f */
    private ListView f59862f;

    /* JADX INFO: renamed from: com.applovin.impl.vn$a */
    /* JADX INFO: loaded from: classes12.dex */
    class a extends AbstractViewOnClickListenerC4284dc {

        /* JADX INFO: renamed from: f */
        final /* synthetic */ List f59863f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, List list) {
            super(context);
            this.f59863f = list;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: a */
        protected C4245cc mo47280a() {
            return new C4245cc.b(C4245cc.c.SECTION_CENTERED).m46839d("Select a network to load test ads using your MAX ad unit configuration. Once enabled, this functionality will reset on the next app session.").m46831a();
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: b */
        protected int mo46357b() {
            return 1;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: c */
        protected List mo46358c(int i3) {
            return AbstractActivityC5212vn.this.f59861d;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: d */
        protected int mo46359d(int i3) {
            return this.f59863f.size();
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: e */
        protected C4245cc mo46360e(int i3) {
            return new C4365fj("TEST MODE NETWORKS");
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.vn$b */
    /* JADX INFO: loaded from: classes8.dex */
    class b implements AbstractViewOnClickListenerC4284dc.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ List f59865a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C5018j f59866b;

        b(List list, C5018j c5018j) {
            this.f59865a = list;
            this.f59866b = c5018j;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc.a
        /* JADX INFO: renamed from: a */
        public void mo47284a(C4541kb c4541kb, C4245cc c4245cc) {
            List listM49045u = ((C4507je) this.f59865a.get(c4541kb.m49242a())).m49045u();
            if (listM49045u.equals(this.f59866b.m52070k0().m53593b())) {
                this.f59866b.m52070k0().m53591a((List) null);
            } else {
                this.f59866b.m52070k0().m53591a(listM49045u);
            }
            AbstractActivityC5212vn.this.f59860c.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.vn$c */
    /* JADX INFO: loaded from: classes4.dex */
    class c extends C4213bg {

        /* JADX INFO: renamed from: p */
        final /* synthetic */ C4507je f59868p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(C4507je c4507je, Context context, C4507je c4507je2) {
            super(c4507je, context);
            this.f59868p = c4507je2;
        }

        @Override // com.applovin.impl.C4213bg, com.applovin.impl.C4245cc
        /* JADX INFO: renamed from: d */
        public int mo46572d() {
            if (this.f59868p.m49045u().equals(AbstractActivityC5212vn.this.f59858a.m52070k0().m53593b())) {
                return C5388R.drawable.applovin_ic_check_mark_borderless;
            }
            return 0;
        }

        @Override // com.applovin.impl.C4213bg, com.applovin.impl.C4245cc
        /* JADX INFO: renamed from: e */
        public int mo46573e() {
            if (this.f59868p.m49045u().equals(AbstractActivityC5212vn.this.f59858a.m52070k0().m53593b())) {
                return -16776961;
            }
            return super.mo46573e();
        }

        @Override // com.applovin.impl.C4245cc
        /* JADX INFO: renamed from: k */
        public SpannedString mo46822k() {
            return StringUtils.createSpannedString(this.f59868p.m49031g(), mo46575o() ? -16777216 : -7829368, 18, 1);
        }
    }

    public AbstractActivityC5212vn() {
        this.communicatorTopics.add("network_sdk_version_updated");
    }

    /* JADX INFO: renamed from: a */
    private List m53220a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C4507je c4507je = (C4507je) it.next();
            arrayList.add(new c(c4507je, this, c4507je));
        }
        return arrayList;
    }

    @Override // com.applovin.impl.AbstractActivityC4910re
    protected C5018j getSdk() {
        return this.f59858a;
    }

    public void initialize(List<C4507je> list, C5018j c5018j) {
        this.f59858a = c5018j;
        this.f59859b = list;
        this.f59861d = m53220a(list);
        a aVar = new a(this, list);
        this.f59860c = aVar;
        aVar.m47281a(new b(list, c5018j));
        this.f59860c.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.AbstractActivityC4910re, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("Select Test Mode Network");
        setContentView(C5388R.layout.mediation_debugger_list_view);
        ListView listView = (ListView) findViewById(C5388R.id.listView);
        this.f59862f = listView;
        listView.setAdapter((ListAdapter) this.f59860c);
    }

    @Override // com.applovin.impl.AbstractActivityC4910re, com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        this.f59861d = m53220a(this.f59859b);
        this.f59860c.notifyDataSetChanged();
    }
}
