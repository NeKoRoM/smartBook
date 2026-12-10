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

/* JADX INFO: renamed from: com.applovin.impl.un */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC5175un extends AbstractActivityC4910re {

    /* JADX INFO: renamed from: a */
    private C5018j f59698a;

    /* JADX INFO: renamed from: b */
    private List f59699b;

    /* JADX INFO: renamed from: c */
    private List f59700c;

    /* JADX INFO: renamed from: d */
    private AbstractViewOnClickListenerC4284dc f59701d;

    /* JADX INFO: renamed from: f */
    private List f59702f;

    /* JADX INFO: renamed from: g */
    private List f59703g;

    /* JADX INFO: renamed from: h */
    private ListView f59704h;

    /* JADX INFO: renamed from: com.applovin.impl.un$a */
    /* JADX INFO: loaded from: classes2.dex */
    class a extends AbstractViewOnClickListenerC4284dc {
        a(Context context) {
            super(context);
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: a */
        protected C4245cc mo47280a() {
            return new C4245cc.b(C4245cc.c.SECTION_CENTERED).m46839d("Select a network to load ads using your MAX ad unit configuration. Once enabled, this functionality will reset on the next app session.").m46831a();
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: b */
        protected int mo46357b() {
            return c.COUNT.ordinal();
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: c */
        protected List mo46358c(int i3) {
            return i3 == c.BIDDERS.ordinal() ? AbstractActivityC5175un.this.f59702f : AbstractActivityC5175un.this.f59703g;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: d */
        protected int mo46359d(int i3) {
            return i3 == c.BIDDERS.ordinal() ? AbstractActivityC5175un.this.f59702f.size() : AbstractActivityC5175un.this.f59703g.size();
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: e */
        protected C4245cc mo46360e(int i3) {
            return i3 == c.BIDDERS.ordinal() ? new C4365fj("BIDDERS") : new C4365fj("WATERFALL");
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.un$b */
    /* JADX INFO: loaded from: classes4.dex */
    class b extends C4213bg {

        /* JADX INFO: renamed from: p */
        final /* synthetic */ C4469ic f59706p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(C4507je c4507je, Context context, C4469ic c4469ic) {
            super(c4507je, context);
            this.f59706p = c4469ic;
        }

        @Override // com.applovin.impl.C4213bg, com.applovin.impl.C4245cc
        /* JADX INFO: renamed from: d */
        public int mo46572d() {
            if (AbstractActivityC5175un.this.f59698a.m52070k0().m53593b() == null || !AbstractActivityC5175un.this.f59698a.m52070k0().m53593b().equals(this.f59706p.m48799b())) {
                return 0;
            }
            return C5388R.drawable.applovin_ic_check_mark_borderless;
        }

        @Override // com.applovin.impl.C4213bg, com.applovin.impl.C4245cc
        /* JADX INFO: renamed from: e */
        public int mo46573e() {
            if (AbstractActivityC5175un.this.f59698a.m52070k0().m53593b() == null || !AbstractActivityC5175un.this.f59698a.m52070k0().m53593b().equals(this.f59706p.m48799b())) {
                return super.mo46573e();
            }
            return -16776961;
        }

        @Override // com.applovin.impl.C4245cc
        /* JADX INFO: renamed from: k */
        public SpannedString mo46822k() {
            return StringUtils.createSpannedString(this.f59706p.m48798a(), mo46575o() ? -16777216 : -7829368, 18, 1);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.un$c */
    /* JADX INFO: loaded from: classes10.dex */
    enum c {
        BIDDERS,
        WATERFALL,
        COUNT
    }

    public AbstractActivityC5175un() {
        this.communicatorTopics.add("network_sdk_version_updated");
    }

    /* JADX INFO: renamed from: a */
    private C4469ic m53017a(C4541kb c4541kb) {
        return c4541kb.m49243b() == c.BIDDERS.ordinal() ? (C4469ic) this.f59699b.get(c4541kb.m49242a()) : (C4469ic) this.f59700c.get(c4541kb.m49242a());
    }

    /* JADX INFO: renamed from: a */
    private List m53019a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C4469ic c4469ic = (C4469ic) it.next();
            arrayList.add(new b(c4469ic.m48801d(), this, c4469ic));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m53020a(C5018j c5018j, C4541kb c4541kb, C4245cc c4245cc) {
        List listM48799b = m53017a(c4541kb).m48799b();
        if (listM48799b.equals(c5018j.m52070k0().m53593b())) {
            c5018j.m52070k0().m53591a((List) null);
        } else {
            c5018j.m52070k0().m53591a(listM48799b);
        }
        this.f59701d.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.AbstractActivityC4910re
    protected C5018j getSdk() {
        return this.f59698a;
    }

    public void initialize(List<C4469ic> list, List<C4469ic> list2, final C5018j c5018j) {
        this.f59698a = c5018j;
        this.f59699b = list;
        this.f59700c = list2;
        this.f59702f = m53019a(list);
        this.f59703g = m53019a(list2);
        a aVar = new a(this);
        this.f59701d = aVar;
        aVar.m47281a(new AbstractViewOnClickListenerC4284dc.a() { // from class: com.applovin.impl.m70
            @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc.a
            /* JADX INFO: renamed from: a */
            public final void mo47284a(C4541kb c4541kb, C4245cc c4245cc) {
                this.f56274a.m53020a(c5018j, c4541kb, c4245cc);
            }
        });
        this.f59701d.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.AbstractActivityC4910re, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("Select Live Network");
        setContentView(C5388R.layout.mediation_debugger_list_view);
        ListView listView = (ListView) findViewById(C5388R.id.listView);
        this.f59704h = listView;
        listView.setAdapter((ListAdapter) this.f59701d);
    }

    @Override // com.applovin.impl.AbstractActivityC4910re, com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        this.f59702f = m53019a(this.f59699b);
        this.f59703g = m53019a(this.f59700c);
        this.f59701d.m47283c();
    }
}
