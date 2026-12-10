package com.applovin.impl;

import android.os.Bundle;
import android.util.SparseArray;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.p2 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC4818p2 {
    /* JADX INFO: renamed from: a */
    public static SparseArray m50627a(InterfaceC4781o2.a aVar, SparseArray sparseArray, SparseArray sparseArray2) {
        if (sparseArray == null) {
            return sparseArray2;
        }
        SparseArray sparseArray3 = new SparseArray(sparseArray.size());
        for (int i3 = 0; i3 < sparseArray.size(); i3++) {
            sparseArray3.put(sparseArray.keyAt(i3), aVar.mo46319a((Bundle) sparseArray.valueAt(i3)));
        }
        return sparseArray3;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC4283db m50628a(InterfaceC4781o2.a aVar, List list) {
        AbstractC4283db.a aVarM47270f = AbstractC4283db.m47270f();
        for (int i3 = 0; i3 < list.size(); i3++) {
            aVarM47270f.m47277b(aVar.mo46319a((Bundle) AbstractC4198b1.m46363a((Bundle) list.get(i3))));
        }
        return aVarM47270f.m47276a();
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC4781o2 m50629a(InterfaceC4781o2.a aVar, Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        return aVar.mo46319a(bundle);
    }

    /* JADX INFO: renamed from: a */
    public static List m50630a(InterfaceC4781o2.a aVar, List list, List list2) {
        return list == null ? list2 : m50628a(aVar, list);
    }

    /* JADX INFO: renamed from: a */
    public static void m50631a(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader((ClassLoader) AbstractC5288xp.m53932a(AbstractC4818p2.class.getClassLoader()));
        }
    }
}
