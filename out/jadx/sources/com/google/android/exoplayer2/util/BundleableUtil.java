package com.google.android.exoplayer2.util;

import android.os.Bundle;
import android.util.SparseArray;
import com.google.android.exoplayer2.Bundleable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public final class BundleableUtil {
    /* JADX INFO: renamed from: a */
    public static HashMap m73602a(Bundle bundle) {
        HashMap map = new HashMap();
        if (bundle == Bundle.EMPTY) {
            return map;
        }
        for (String str : bundle.keySet()) {
            String string = bundle.getString(str);
            if (string != null) {
                map.put(str, string);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: b */
    public static ImmutableMap m73603b(Bundle bundle) {
        return bundle == Bundle.EMPTY ? ImmutableMap.m80234p() : ImmutableMap.m80233c(m73602a(bundle));
    }

    /* JADX INFO: renamed from: c */
    public static void m73604c(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader((ClassLoader) Util.m74036j(BundleableUtil.class.getClassLoader()));
        }
    }

    /* JADX INFO: renamed from: d */
    public static ImmutableList m73605d(Bundleable.Creator creator, List list) {
        ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
        for (int i3 = 0; i3 < list.size(); i3++) {
            builderM80202o.mo80186a(creator.fromBundle((Bundle) Assertions.m73586e((Bundle) list.get(i3))));
        }
        return builderM80202o.m80218m();
    }

    /* JADX INFO: renamed from: e */
    public static SparseArray m73606e(Bundleable.Creator creator, SparseArray sparseArray) {
        SparseArray sparseArray2 = new SparseArray(sparseArray.size());
        for (int i3 = 0; i3 < sparseArray.size(); i3++) {
            sparseArray2.put(sparseArray.keyAt(i3), creator.fromBundle((Bundle) sparseArray.valueAt(i3)));
        }
        return sparseArray2;
    }

    /* JADX INFO: renamed from: f */
    public static Bundle m73607f(Bundle bundle, String str, Bundle bundle2) {
        Bundle bundle3 = bundle.getBundle(str);
        return bundle3 != null ? bundle3 : bundle2;
    }

    /* JADX INFO: renamed from: g */
    public static ArrayList m73608g(Bundle bundle, String str, ArrayList arrayList) {
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(str);
        return integerArrayList != null ? integerArrayList : arrayList;
    }

    /* JADX INFO: renamed from: h */
    public static Bundle m73609h(Map map) {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : map.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        return bundle;
    }

    /* JADX INFO: renamed from: i */
    public static ArrayList m73610i(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((Bundleable) it.next()).toBundle());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public static SparseArray m73611j(SparseArray sparseArray) {
        SparseArray sparseArray2 = new SparseArray(sparseArray.size());
        for (int i3 = 0; i3 < sparseArray.size(); i3++) {
            sparseArray2.put(sparseArray.keyAt(i3), ((Bundleable) sparseArray.valueAt(i3)).toBundle());
        }
        return sparseArray2;
    }
}
