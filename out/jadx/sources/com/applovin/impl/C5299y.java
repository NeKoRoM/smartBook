package com.applovin.impl;

import android.content.Context;
import android.text.SpannedString;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.y */
/* JADX INFO: loaded from: classes12.dex */
class C5299y extends AbstractViewOnClickListenerC4284dc {

    /* JADX INFO: renamed from: f */
    private final C5336z f60545f;

    /* JADX INFO: renamed from: g */
    private final C4119a0 f60546g;

    /* JADX INFO: renamed from: h */
    private final C4484ir f60547h;

    /* JADX INFO: renamed from: i */
    private final String f60548i;

    /* JADX INFO: renamed from: j */
    private final List f60549j;

    /* JADX INFO: renamed from: k */
    private final List f60550k;

    /* JADX INFO: renamed from: l */
    private final List f60551l;

    /* JADX INFO: renamed from: com.applovin.impl.y$a */
    /* JADX INFO: loaded from: classes3.dex */
    enum a {
        INFO,
        BIDDERS,
        WATERFALL,
        COUNT
    }

    /* JADX INFO: renamed from: com.applovin.impl.y$b */
    class b extends C4213bg {

        /* JADX INFO: renamed from: p */
        private final C4484ir f60557p;

        b(C4484ir c4484ir, String str, boolean z2) {
            super(c4484ir.m48876b().m48801d(), C5299y.this.f53947a);
            this.f60557p = c4484ir;
            this.f53577c = StringUtils.createSpannedString(c4484ir.m48876b().m48798a(), -16777216, 18, 1);
            this.f53578d = !TextUtils.isEmpty(str) ? new SpannedString(str) : null;
            this.f53576b = z2;
        }

        @Override // com.applovin.impl.C4245cc
        /* JADX INFO: renamed from: g */
        public int mo46819g() {
            return -12303292;
        }

        @Override // com.applovin.impl.C4213bg, com.applovin.impl.C4245cc
        /* JADX INFO: renamed from: o */
        public boolean mo46575o() {
            return this.f53576b;
        }

        /* JADX INFO: renamed from: v */
        public C4484ir m54049v() {
            return this.f60557p;
        }
    }

    C5299y(C5336z c5336z, C4119a0 c4119a0, C4484ir c4484ir, Context context) {
        super(context);
        this.f60545f = c5336z;
        this.f60547h = c4484ir;
        this.f60546g = c4119a0 != null ? c4119a0 : c5336z.m54298f();
        this.f60548i = c4119a0 != null ? c4119a0.m45726c() : c5336z.m54296d();
        this.f60549j = m54043h();
        this.f60550k = m54040e();
        this.f60551l = m54045l();
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: d */
    private C4245cc m54039d() {
        return C4245cc.m46813a().m46839d("Ad Format").m46837c(this.f60545f.m54294b()).m46831a();
    }

    /* JADX INFO: renamed from: e */
    private List m54040e() {
        C4484ir c4484ir = this.f60547h;
        if (c4484ir != null && !c4484ir.m48878d()) {
            return new ArrayList();
        }
        List<C4484ir> listM45724a = this.f60546g.m45724a();
        ArrayList arrayList = new ArrayList(listM45724a.size());
        for (C4484ir c4484ir2 : listM45724a) {
            C4484ir c4484ir3 = this.f60547h;
            if (c4484ir3 == null || c4484ir3.m48876b().m48800c().equals(c4484ir2.m48876b().m48800c())) {
                arrayList.add(new b(c4484ir2, c4484ir2.m48875a() != null ? c4484ir2.m48875a().m46846a() : "", this.f60547h == null));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    private C4245cc m54041f() {
        return C4245cc.m46813a().m46839d("AB Test Experiment Name").m46837c(m54046j().m45725b()).m46831a();
    }

    /* JADX INFO: renamed from: g */
    private C4245cc m54042g() {
        return C4245cc.m46813a().m46839d("ID").m46837c(this.f60545f.m54295c()).m46831a();
    }

    /* JADX INFO: renamed from: h */
    private List m54043h() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(m54042g());
        arrayList.add(m54039d());
        if (this.f60546g.m45725b() != null) {
            arrayList.add(m54041f());
        }
        if (this.f60547h != null) {
            arrayList.add(m54044i());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    private C4245cc m54044i() {
        return C4245cc.m46813a().m46839d("Selected Network").m46837c(this.f60547h.m48876b().m48798a()).m46831a();
    }

    /* JADX INFO: renamed from: l */
    private List m54045l() {
        C4484ir c4484ir = this.f60547h;
        if (c4484ir != null && c4484ir.m48878d()) {
            return new ArrayList();
        }
        List<C4484ir> listM45728e = this.f60546g.m45728e();
        ArrayList arrayList = new ArrayList(listM45728e.size());
        for (C4484ir c4484ir2 : listM45728e) {
            C4484ir c4484ir3 = this.f60547h;
            if (c4484ir3 == null || c4484ir3.m48876b().m48800c().equals(c4484ir2.m48876b().m48800c())) {
                arrayList.add(new b(c4484ir2, null, this.f60547h == null));
                for (C4249cg c4249cg : c4484ir2.m48877c()) {
                    arrayList.add(C4245cc.m46813a().m46839d(c4249cg.m46846a()).m46837c(c4249cg.m46847b()).m46835b(true).m46831a());
                }
            }
        }
        return arrayList;
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
    /* JADX INFO: renamed from: b */
    protected int mo46357b() {
        return a.COUNT.ordinal();
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
    /* JADX INFO: renamed from: c */
    protected List mo46358c(int i3) {
        if (i3 == a.INFO.ordinal()) {
            return this.f60549j;
        }
        return i3 == a.BIDDERS.ordinal() ? this.f60550k : this.f60551l;
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
    /* JADX INFO: renamed from: d */
    protected int mo46359d(int i3) {
        if (i3 == a.INFO.ordinal()) {
            return this.f60549j.size();
        }
        return i3 == a.BIDDERS.ordinal() ? this.f60550k.size() : this.f60551l.size();
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
    /* JADX INFO: renamed from: e */
    protected C4245cc mo46360e(int i3) {
        if (i3 == a.INFO.ordinal()) {
            return new C4365fj("INFO");
        }
        return i3 == a.BIDDERS.ordinal() ? new C4365fj("BIDDERS") : new C4365fj("WATERFALL");
    }

    /* JADX INFO: renamed from: j */
    public C4119a0 m54046j() {
        return this.f60546g;
    }

    /* JADX INFO: renamed from: k */
    public String m54047k() {
        return this.f60548i;
    }
}
