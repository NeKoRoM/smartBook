package com.iab.omid.library.corpmailru.p205c;

import android.annotation.TargetApi;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.corpmailru.p206d.C12738b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.corpmailru.c.d */
/* JADX INFO: loaded from: classes13.dex */
public class C12736d implements InterfaceC12733a {

    /* JADX INFO: renamed from: a */
    private final int[] f94843a = new int[2];

    /* JADX INFO: renamed from: a */
    private void m89768a(ViewGroup viewGroup, JSONObject jSONObject, InterfaceC12733a.a aVar) {
        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
            aVar.mo89764a(viewGroup.getChildAt(i3), this, jSONObject);
        }
    }

    @TargetApi(21)
    /* JADX INFO: renamed from: b */
    private void m89769b(ViewGroup viewGroup, JSONObject jSONObject, InterfaceC12733a.a aVar) {
        HashMap map = new HashMap();
        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
            View childAt = viewGroup.getChildAt(i3);
            ArrayList arrayList = (ArrayList) map.get(Float.valueOf(childAt.getZ()));
            if (arrayList == null) {
                arrayList = new ArrayList();
                map.put(Float.valueOf(childAt.getZ()), arrayList);
            }
            arrayList.add(childAt);
        }
        ArrayList arrayList2 = new ArrayList(map.keySet());
        Collections.sort(arrayList2);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((ArrayList) map.get((Float) it.next())).iterator();
            while (it2.hasNext()) {
                aVar.mo89764a((View) it2.next(), this, jSONObject);
            }
        }
    }

    @Override // com.iab.omid.library.corpmailru.p205c.InterfaceC12733a
    /* JADX INFO: renamed from: a */
    public JSONObject mo89762a(View view) {
        if (view == null) {
            return C12738b.m89775a(0, 0, 0, 0);
        }
        int width = view.getWidth();
        int height = view.getHeight();
        view.getLocationOnScreen(this.f94843a);
        int[] iArr = this.f94843a;
        return C12738b.m89775a(iArr[0], iArr[1], width, height);
    }

    @Override // com.iab.omid.library.corpmailru.p205c.InterfaceC12733a
    /* JADX INFO: renamed from: a */
    public void mo89763a(View view, JSONObject jSONObject, InterfaceC12733a.a aVar, boolean z2) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (z2) {
                m89769b(viewGroup, jSONObject, aVar);
            } else {
                m89768a(viewGroup, jSONObject, aVar);
            }
        }
    }
}
