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

/* JADX INFO: renamed from: com.applovin.impl.jr */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractActivityC4520jr extends AbstractActivityC4910re {

    /* JADX INFO: renamed from: a */
    private String f55589a;

    /* JADX INFO: renamed from: b */
    private C5018j f55590b;

    /* JADX INFO: renamed from: c */
    private AbstractViewOnClickListenerC4284dc f55591c;

    /* JADX INFO: renamed from: com.applovin.impl.jr$a */
    /* JADX INFO: loaded from: classes12.dex */
    class a extends AbstractViewOnClickListenerC4284dc {

        /* JADX INFO: renamed from: f */
        final /* synthetic */ List f55592f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, List list) {
            super(context);
            this.f55592f = list;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: a */
        protected C4245cc mo47280a() {
            return new C4245cc.b(C4245cc.c.SECTION_CENTERED).m46839d("A plus in front of each segment indicates inclusion and a minus indicates exclusion. The comma in comma-separated values functions as an ∨ (or) operator, and a new row functions as an ∧ (and) operator.").m46831a();
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: b */
        protected int mo46357b() {
            return 1;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: c */
        protected List mo46358c(int i3) {
            return this.f55592f;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: d */
        protected int mo46359d(int i3) {
            return this.f55592f.size();
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: e */
        protected C4245cc mo46360e(int i3) {
            return new C4365fj("SEGMENT TARGETING");
        }
    }

    /* JADX INFO: renamed from: a */
    private List m49143a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C4245cc.m46814a(C4245cc.c.DETAIL).m46839d((String) it.next()).m46831a());
        }
        return arrayList;
    }

    @Override // com.applovin.impl.AbstractActivityC4910re
    protected C5018j getSdk() {
        return this.f55590b;
    }

    public void initialize(String str, List<String> list, C5018j c5018j) {
        this.f55589a = str;
        this.f55590b = c5018j;
        a aVar = new a(this, m49143a(list));
        this.f55591c = aVar;
        aVar.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.AbstractActivityC4910re, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C5388R.layout.mediation_debugger_list_view);
        setTitle(this.f55589a);
        ((ListView) findViewById(C5388R.id.listView)).setAdapter((ListAdapter) this.f55591c);
    }
}
