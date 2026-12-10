package com.yandex.mobile.ads.impl;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class ng2 implements sf2 {

    /* JADX INFO: renamed from: a */
    private final int[] f155906a = new int[2];

    @Override // com.yandex.mobile.ads.impl.sf2
    /* JADX INFO: renamed from: a */
    public final JSONObject mo137776a(View view) {
        if (view == null) {
            return dg2.m135460a(0, 0, 0, 0);
        }
        int width = view.getWidth();
        int height = view.getHeight();
        view.getLocationOnScreen(this.f155906a);
        int[] iArr = this.f155906a;
        return dg2.m135460a(iArr[0], iArr[1], width, height);
    }

    @Override // com.yandex.mobile.ads.impl.sf2
    /* JADX INFO: renamed from: a */
    public final void mo137777a(View view, JSONObject jSONObject, sf2.InterfaceC22444a interfaceC22444a, boolean z2, boolean z3) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int i3 = 0;
            if (!z2) {
                while (i3 < viewGroup.getChildCount()) {
                    ((xz1) interfaceC22444a).m142932a(viewGroup.getChildAt(i3), this, jSONObject, z3);
                    i3++;
                }
                return;
            }
            HashMap map = new HashMap();
            while (i3 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i3);
                ArrayList arrayList = (ArrayList) map.get(Float.valueOf(childAt.getZ()));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(Float.valueOf(childAt.getZ()), arrayList);
                }
                arrayList.add(childAt);
                i3++;
            }
            ArrayList arrayList2 = new ArrayList(map.keySet());
            Collections.sort(arrayList2);
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Iterator it2 = ((ArrayList) map.get((Float) it.next())).iterator();
                while (it2.hasNext()) {
                    ((xz1) interfaceC22444a).m142932a((View) it2.next(), this, jSONObject, z3);
                }
            }
        }
    }
}
