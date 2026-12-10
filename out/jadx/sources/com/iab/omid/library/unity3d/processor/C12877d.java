package com.iab.omid.library.unity3d.processor;

import android.annotation.TargetApi;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.unity3d.utils.C12883c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.unity3d.processor.d */
/* JADX INFO: loaded from: classes7.dex */
public class C12877d implements InterfaceC12874a {

    /* JADX INFO: renamed from: a */
    private final int[] f95223a = new int[2];

    /* JADX INFO: renamed from: a */
    private void m90476a(ViewGroup viewGroup, JSONObject jSONObject, InterfaceC12874a.a aVar, boolean z2) {
        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
            aVar.mo90472a(viewGroup.getChildAt(i3), this, jSONObject, z2);
        }
    }

    @TargetApi(21)
    /* JADX INFO: renamed from: b */
    private void m90477b(ViewGroup viewGroup, JSONObject jSONObject, InterfaceC12874a.a aVar, boolean z2) {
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
                aVar.mo90472a((View) it2.next(), this, jSONObject, z2);
            }
        }
    }

    @Override // com.iab.omid.library.unity3d.processor.InterfaceC12874a
    /* JADX INFO: renamed from: a */
    public JSONObject mo90470a(View view) {
        if (view == null) {
            return C12883c.m90512a(0, 0, 0, 0);
        }
        int width = view.getWidth();
        int height = view.getHeight();
        view.getLocationOnScreen(this.f95223a);
        int[] iArr = this.f95223a;
        return C12883c.m90512a(iArr[0], iArr[1], width, height);
    }

    @Override // com.iab.omid.library.unity3d.processor.InterfaceC12874a
    /* JADX INFO: renamed from: a */
    public void mo90471a(View view, JSONObject jSONObject, InterfaceC12874a.a aVar, boolean z2, boolean z3) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (z2) {
                m90477b(viewGroup, jSONObject, aVar, z3);
            } else {
                m90476a(viewGroup, jSONObject, aVar, z3);
            }
        }
    }
}
