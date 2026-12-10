package com.yandex.mobile.ads.impl;

import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class jg2 implements sf2 {

    /* JADX INFO: renamed from: a */
    private final sf2 f154205a;

    public jg2(ng2 ng2Var) {
        this.f154205a = ng2Var;
    }

    @Override // com.yandex.mobile.ads.impl.sf2
    /* JADX INFO: renamed from: a */
    public final JSONObject mo137776a(View view) {
        return dg2.m135460a(0, 0, 0, 0);
    }

    @Override // com.yandex.mobile.ads.impl.sf2
    /* JADX INFO: renamed from: a */
    public final void mo137777a(View view, JSONObject jSONObject, sf2.InterfaceC22444a interfaceC22444a, boolean z2, boolean z3) {
        View rootView;
        ArrayList arrayList = new ArrayList();
        rf2 rf2VarM140302a = rf2.m140302a();
        if (rf2VarM140302a != null) {
            Collection<qf2> collectionM140306c = rf2VarM140302a.m140306c();
            IdentityHashMap identityHashMap = new IdentityHashMap((collectionM140306c.size() * 2) + 3);
            Iterator<qf2> it = collectionM140306c.iterator();
            while (it.hasNext()) {
                View viewM140054f = it.next().m140054f();
                if (viewM140054f != null && vg2.m141999b(viewM140054f) && (rootView = viewM140054f.getRootView()) != null && !identityHashMap.containsKey(rootView)) {
                    identityHashMap.put(rootView, rootView);
                    float fM141998a = vg2.m141998a(rootView);
                    int size = arrayList.size();
                    while (size > 0 && vg2.m141998a((View) arrayList.get(size - 1)) > fM141998a) {
                        size--;
                    }
                    arrayList.add(size, rootView);
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((xz1) interfaceC22444a).m142932a((View) it2.next(), this.f154205a, jSONObject, z3);
        }
    }
}
