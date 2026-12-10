package com.bytedance.sdk.component.adexpress.dynamic.p122wN;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.wN.nc */
/* JADX INFO: loaded from: classes8.dex */
public class C6071nc {
    public static float YFl(float f3) {
        return (float) Math.ceil((f3 * 16.0f) / 16.0f);
    }

    public static List<C6069Sg.YFl> YFl(float f3, List<C6069Sg.YFl> list) {
        ArrayList<C6069Sg.YFl> arrayList = new ArrayList();
        Iterator<C6069Sg.YFl> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((C6069Sg.YFl) it.next().clone());
        }
        boolean z2 = true;
        int i3 = 0;
        int i4 = 0;
        for (C6069Sg.YFl yFl : arrayList) {
            if (yFl.f64426Sg) {
                i3 = (int) (i3 + yFl.YFl);
            } else {
                i4 = (int) (i4 + yFl.YFl);
                z2 = false;
            }
        }
        if (z2 && f3 > i3) {
            return arrayList;
        }
        float f4 = i3;
        float f5 = f3 < f4 ? f3 / f4 : 1.0f;
        float f6 = f3 > f4 ? (f3 - f4) / i4 : 0.0f;
        if (f6 > 1.0f) {
            ArrayList arrayList2 = new ArrayList();
            boolean z3 = false;
            for (C6069Sg.YFl yFl2 : arrayList) {
                if (!yFl2.f64426Sg) {
                    float f7 = yFl2.f64427tN;
                    if (f7 != 0.0f && yFl2.YFl * f6 > f7) {
                        yFl2.YFl = f7;
                        yFl2.f64426Sg = true;
                        z3 = true;
                    }
                }
                arrayList2.add(yFl2);
            }
            if (z3) {
                return YFl(f3, arrayList2);
            }
        }
        int i5 = 0;
        for (C6069Sg.YFl yFl3 : arrayList) {
            if (yFl3.f64426Sg) {
                yFl3.YFl = YFl(yFl3.YFl * f5);
            } else {
                yFl3.YFl = YFl(yFl3.YFl * f6);
            }
            i5 = (int) (i5 + yFl3.YFl);
        }
        float f8 = i5;
        if (f8 < f3) {
            float f9 = f3 - f8;
            for (int size = 0; size < arrayList.size() && f9 > 0.0f; size = (size + 1) % arrayList.size()) {
                C6069Sg.YFl yFl4 = (C6069Sg.YFl) arrayList.get(size);
                if ((f3 < f4 && yFl4.f64426Sg) || (f3 > f4 && !yFl4.f64426Sg)) {
                    yFl4.YFl += 0.0625f;
                    f9 -= 0.0625f;
                }
            }
        }
        return arrayList;
    }
}
