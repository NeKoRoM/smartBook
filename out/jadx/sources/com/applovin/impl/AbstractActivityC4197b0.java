package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxDebuggerAdUnitDetailActivity;
import com.applovin.mediation.MaxDebuggerWaterfallSegmentsActivity;
import com.applovin.sdk.C5388R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.b0 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractActivityC4197b0 extends AbstractActivityC4910re {

    /* JADX INFO: renamed from: a */
    private C5336z f53211a;

    /* JADX INFO: renamed from: b */
    private C5018j f53212b;

    /* JADX INFO: renamed from: c */
    private AbstractViewOnClickListenerC4284dc f53213c;

    /* JADX INFO: renamed from: com.applovin.impl.b0$a */
    /* JADX INFO: loaded from: classes11.dex */
    class a extends AbstractViewOnClickListenerC4284dc {

        /* JADX INFO: renamed from: f */
        final /* synthetic */ C5336z f53214f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, C5336z c5336z) {
            super(context);
            this.f53214f = c5336z;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: b */
        protected int mo46357b() {
            return this.f53214f.m54299g().size();
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: c */
        protected List mo46358c(int i3) {
            ArrayList arrayList = new ArrayList();
            C4119a0 c4119a0 = (C4119a0) this.f53214f.m54299g().get(i3);
            arrayList.add(AbstractActivityC4197b0.this.m46353c(c4119a0.m45726c()));
            if (c4119a0.m45725b() != null) {
                arrayList.add(AbstractActivityC4197b0.this.m46344a("AB Test Experiment Name", c4119a0.m45725b()));
            }
            C4557kr c4557krM45727d = c4119a0.m45727d();
            AbstractActivityC4197b0 abstractActivityC4197b0 = AbstractActivityC4197b0.this;
            arrayList.add(abstractActivityC4197b0.m46344a("Device ID Targeting", abstractActivityC4197b0.m46346a(c4557krM45727d.m49335a())));
            AbstractActivityC4197b0 abstractActivityC4197b1 = AbstractActivityC4197b0.this;
            arrayList.add(abstractActivityC4197b1.m46344a("Device Type Targeting", abstractActivityC4197b1.m46351b(c4557krM45727d.m49336b())));
            if (c4557krM45727d.m49337c() != null) {
                arrayList.add(AbstractActivityC4197b0.this.m46345a(c4557krM45727d.m49337c()));
            }
            return arrayList;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: d */
        protected int mo46359d(int i3) {
            C4119a0 c4119a0 = (C4119a0) this.f53214f.m54299g().get(i3);
            return (c4119a0.m45725b() != null ? 1 : 0) + 3 + (c4119a0.m45727d().m49337c() != null ? 1 : 0);
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: e */
        protected C4245cc mo46360e(int i3) {
            if (i3 == b.TARGETED_WATERFALL.ordinal()) {
                return new C4365fj("TARGETED WATERFALL FOR CURRENT DEVICE");
            }
            return i3 == b.OTHER_WATERFALLS.ordinal() ? new C4365fj("OTHER WATERFALLS") : new C4365fj("");
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.b0$b */
    /* JADX INFO: loaded from: classes6.dex */
    public enum b {
        TARGETED_WATERFALL,
        OTHER_WATERFALLS
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public C4245cc m46344a(String str, String str2) {
        return C4245cc.m46814a(C4245cc.c.RIGHT_DETAIL).m46839d(str).m46837c(str2).m46831a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public C4245cc m46345a(List list) {
        return C4245cc.m46814a(C4245cc.c.DETAIL).m46839d("Segment Targeting").m46828a(StringUtils.createSpannedString(list.size() + " segment group(s)", -7829368, 14)).m46827a(this).m46830a(true).m46831a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public String m46346a(String str) {
        if (str.equals("idfa")) {
            return "IDFA Only";
        }
        return str.equals("dnt") ? "No IDFA Only" : "All";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m46347a(final C5018j c5018j, final C5336z c5336z, final C4541kb c4541kb, C4245cc c4245cc) {
        if (c4541kb.m49242a() == 0) {
            AbstractC4895r.m50934a(this, MaxDebuggerAdUnitDetailActivity.class, c5018j.m52054e(), new AbstractC4895r.b() { // from class: com.applovin.impl.xs
                @Override // com.applovin.impl.AbstractC4895r.b
                /* JADX INFO: renamed from: a */
                public final void mo49144a(Activity activity) {
                    AbstractActivityC4197b0.m46348a(c5336z, c4541kb, c5018j, (MaxDebuggerAdUnitDetailActivity) activity);
                }
            });
        } else {
            AbstractC4895r.m50934a(this, MaxDebuggerWaterfallSegmentsActivity.class, c5018j.m52054e(), new AbstractC4895r.b() { // from class: com.applovin.impl.ys
                @Override // com.applovin.impl.AbstractC4895r.b
                /* JADX INFO: renamed from: a */
                public final void mo49144a(Activity activity) {
                    AbstractActivityC4197b0.m46349a(c5336z, c4541kb, c5018j, (MaxDebuggerWaterfallSegmentsActivity) activity);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m46348a(C5336z c5336z, C4541kb c4541kb, C5018j c5018j, MaxDebuggerAdUnitDetailActivity maxDebuggerAdUnitDetailActivity) {
        maxDebuggerAdUnitDetailActivity.initialize(c5336z, (C4119a0) c5336z.m54299g().get(c4541kb.m49243b()), null, c5018j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m46349a(C5336z c5336z, C4541kb c4541kb, C5018j c5018j, MaxDebuggerWaterfallSegmentsActivity maxDebuggerWaterfallSegmentsActivity) {
        C4119a0 c4119a0 = (C4119a0) c5336z.m54299g().get(c4541kb.m49243b());
        maxDebuggerWaterfallSegmentsActivity.initialize(c4119a0.m45726c(), c4119a0.m45727d().m49337c(), c5018j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public String m46351b(String str) {
        if (str.equals("phone")) {
            return "Phones";
        }
        return str.equals("tablet") ? "Tablets" : "All";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public C4245cc m46353c(String str) {
        return C4245cc.m46814a(C4245cc.c.RIGHT_DETAIL).m46833b(StringUtils.createSpannedString(str, -16777216, 18, 1)).m46827a(this).m46830a(true).m46831a();
    }

    @Override // com.applovin.impl.AbstractActivityC4910re
    protected C5018j getSdk() {
        return this.f53212b;
    }

    public void initialize(final C5336z c5336z, final C5018j c5018j) {
        this.f53211a = c5336z;
        this.f53212b = c5018j;
        a aVar = new a(this, c5336z);
        this.f53213c = aVar;
        aVar.m47281a(new AbstractViewOnClickListenerC4284dc.a() { // from class: com.applovin.impl.ws
            @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc.a
            /* JADX INFO: renamed from: a */
            public final void mo47284a(C4541kb c4541kb, C4245cc c4245cc) {
                this.f60155a.m46347a(c5018j, c5336z, c4541kb, c4245cc);
            }
        });
        this.f53213c.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.AbstractActivityC4910re, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C5388R.layout.mediation_debugger_list_view);
        setTitle(this.f53211a.m54296d());
        ListView listView = (ListView) findViewById(C5388R.id.listView);
        listView.setAdapter((ListAdapter) this.f53213c);
        listView.setDividerHeight(0);
    }

    @Override // com.applovin.impl.AbstractActivityC4910re, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        AbstractViewOnClickListenerC4284dc abstractViewOnClickListenerC4284dc = this.f53213c;
        if (abstractViewOnClickListenerC4284dc != null) {
            abstractViewOnClickListenerC4284dc.m47281a((AbstractViewOnClickListenerC4284dc.a) null);
        }
    }
}
