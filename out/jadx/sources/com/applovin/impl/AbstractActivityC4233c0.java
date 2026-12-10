package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxDebuggerAdUnitDetailActivity;
import com.applovin.mediation.MaxDebuggerAdUnitWaterfallsListActivity;
import com.applovin.sdk.C5388R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.c0 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractActivityC4233c0 extends AbstractActivityC4910re {

    /* JADX INFO: renamed from: a */
    private C5018j f53501a;

    /* JADX INFO: renamed from: b */
    private AbstractViewOnClickListenerC4284dc f53502b;

    /* JADX INFO: renamed from: c */
    private List f53503c;

    /* JADX INFO: renamed from: d */
    private boolean f53504d;

    /* JADX INFO: renamed from: f */
    private ListView f53505f;

    /* JADX INFO: renamed from: com.applovin.impl.c0$a */
    class a extends AbstractViewOnClickListenerC4284dc {

        /* JADX INFO: renamed from: f */
        final /* synthetic */ List f53506f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, List list) {
            super(context);
            this.f53506f = list;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: b */
        protected int mo46357b() {
            return 1;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: c */
        protected List mo46358c(int i3) {
            return AbstractActivityC4233c0.this.f53503c;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: d */
        protected int mo46359d(int i3) {
            return this.f53506f.size();
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: e */
        protected C4245cc mo46360e(int i3) {
            return new C4365fj("");
        }
    }

    /* JADX INFO: renamed from: a */
    private List m46742a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C5336z c5336z = (C5336z) it.next();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringUtils.createListItemDetailSubSpannedString("ID\t\t\t\t\t\t", -7829368));
            spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSpannedString(c5336z.m54295c(), -16777216));
            spannableStringBuilder.append((CharSequence) new SpannedString("\n"));
            spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSubSpannedString("FORMAT  ", -7829368));
            spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSpannedString(c5336z.m54294b(), -16777216));
            arrayList.add(C4245cc.m46814a(C4245cc.c.DETAIL).m46833b(StringUtils.createSpannedString(c5336z.m54296d(), -16777216, 18, 1)).m46828a(new SpannedString(spannableStringBuilder)).m46827a(this).m46830a(true).m46831a());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m46745a(List list, final C5018j c5018j, C4541kb c4541kb, C4245cc c4245cc) {
        final C5336z c5336z = (C5336z) list.get(c4541kb.m49242a());
        if (c5336z.m54299g().size() == 1) {
            AbstractC4895r.m50934a(this, MaxDebuggerAdUnitDetailActivity.class, c5018j.m52054e(), new AbstractC4895r.b() { // from class: com.applovin.impl.ju
                @Override // com.applovin.impl.AbstractC4895r.b
                /* JADX INFO: renamed from: a */
                public final void mo49144a(Activity activity) {
                    ((MaxDebuggerAdUnitDetailActivity) activity).initialize(c5336z, null, null, c5018j);
                }
            });
        } else {
            AbstractC4895r.m50934a(this, MaxDebuggerAdUnitWaterfallsListActivity.class, c5018j.m52054e(), new AbstractC4895r.b() { // from class: com.applovin.impl.ku
                @Override // com.applovin.impl.AbstractC4895r.b
                /* JADX INFO: renamed from: a */
                public final void mo49144a(Activity activity) {
                    ((MaxDebuggerAdUnitWaterfallsListActivity) activity).initialize(c5336z, c5018j);
                }
            });
        }
    }

    @Override // com.applovin.impl.AbstractActivityC4910re
    protected C5018j getSdk() {
        return this.f53501a;
    }

    public void initialize(final List<C5336z> list, boolean z2, final C5018j c5018j) {
        this.f53504d = z2;
        this.f53501a = c5018j;
        this.f53503c = m46742a(list);
        a aVar = new a(this, list);
        this.f53502b = aVar;
        aVar.m47281a(new AbstractViewOnClickListenerC4284dc.a() { // from class: com.applovin.impl.iu
            @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc.a
            /* JADX INFO: renamed from: a */
            public final void mo47284a(C4541kb c4541kb, C4245cc c4245cc) {
                this.f55303a.m46745a(list, c5018j, c4541kb, c4245cc);
            }
        });
        this.f53502b.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.AbstractActivityC4910re, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        StringBuilder sb = new StringBuilder();
        sb.append(this.f53504d ? "Selective Init " : "");
        sb.append("Ad Units");
        setTitle(sb.toString());
        setContentView(C5388R.layout.mediation_debugger_list_view);
        ListView listView = (ListView) findViewById(C5388R.id.listView);
        this.f53505f = listView;
        listView.setAdapter((ListAdapter) this.f53502b);
    }
}
