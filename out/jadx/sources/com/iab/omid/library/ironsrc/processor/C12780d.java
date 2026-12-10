package com.iab.omid.library.ironsrc.processor;

import android.annotation.TargetApi;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.ironsrc.utils.C12786c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.ironsrc.processor.d */
/* JADX INFO: loaded from: classes6.dex */
public class C12780d implements InterfaceC12777a {

    /* JADX INFO: renamed from: a */
    private final int[] f94962a = new int[2];

    /* JADX INFO: renamed from: a */
    private void m89989a(ViewGroup viewGroup, JSONObject jSONObject, InterfaceC12777a.a aVar, boolean z2) {
        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
            aVar.mo89985a(viewGroup.getChildAt(i3), this, jSONObject, z2);
        }
    }

    @TargetApi(21)
    /* JADX INFO: renamed from: b */
    private void m89990b(ViewGroup viewGroup, JSONObject jSONObject, InterfaceC12777a.a aVar, boolean z2) {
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
                aVar.mo89985a((View) it2.next(), this, jSONObject, z2);
            }
        }
    }

    @Override // com.iab.omid.library.ironsrc.processor.InterfaceC12777a
    /* JADX INFO: renamed from: a */
    public JSONObject mo89983a(View view) {
        if (view == null) {
            return C12786c.m90025a(0, 0, 0, 0);
        }
        int width = view.getWidth();
        int height = view.getHeight();
        view.getLocationOnScreen(this.f94962a);
        int[] iArr = this.f94962a;
        return C12786c.m90025a(iArr[0], iArr[1], width, height);
    }

    @Override // com.iab.omid.library.ironsrc.processor.InterfaceC12777a
    /* JADX INFO: renamed from: a */
    public void mo89984a(View view, JSONObject jSONObject, InterfaceC12777a.a aVar, boolean z2, boolean z3) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (z2) {
                m89990b(viewGroup, jSONObject, aVar, z3);
            } else {
                m89989a(viewGroup, jSONObject, aVar, z3);
            }
        }
    }
}
