package com.iab.omid.library.bytedance2.processor;

import android.annotation.TargetApi;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.bytedance2.utils.C12698c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.bytedance2.processor.d */
/* JADX INFO: loaded from: classes10.dex */
public class C12692d implements InterfaceC12689a {

    /* JADX INFO: renamed from: a */
    private final int[] f94724a = new int[2];

    /* JADX INFO: renamed from: a */
    private void m89545a(ViewGroup viewGroup, JSONObject jSONObject, InterfaceC12689a.a aVar, boolean z2) {
        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
            aVar.mo89541a(viewGroup.getChildAt(i3), this, jSONObject, z2);
        }
    }

    @TargetApi(21)
    /* JADX INFO: renamed from: b */
    private void m89546b(ViewGroup viewGroup, JSONObject jSONObject, InterfaceC12689a.a aVar, boolean z2) {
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
                aVar.mo89541a((View) it2.next(), this, jSONObject, z2);
            }
        }
    }

    @Override // com.iab.omid.library.bytedance2.processor.InterfaceC12689a
    /* JADX INFO: renamed from: a */
    public JSONObject mo89539a(View view) {
        if (view == null) {
            return C12698c.m89581a(0, 0, 0, 0);
        }
        int width = view.getWidth();
        int height = view.getHeight();
        view.getLocationOnScreen(this.f94724a);
        int[] iArr = this.f94724a;
        return C12698c.m89581a(iArr[0], iArr[1], width, height);
    }

    @Override // com.iab.omid.library.bytedance2.processor.InterfaceC12689a
    /* JADX INFO: renamed from: a */
    public void mo89540a(View view, JSONObject jSONObject, InterfaceC12689a.a aVar, boolean z2, boolean z3) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (z2) {
                m89546b(viewGroup, jSONObject, aVar, z3);
            } else {
                m89545a(viewGroup, jSONObject, aVar, z3);
            }
        }
    }
}
