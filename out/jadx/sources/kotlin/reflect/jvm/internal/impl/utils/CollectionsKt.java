package kotlin.reflect.jvm.internal.impl.utils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class CollectionsKt {
    /* JADX INFO: renamed from: a */
    public static final void m157695a(Collection collection, Object obj) {
        Intrinsics.m151744j(collection, "<this>");
        if (obj != null) {
            collection.add(obj);
        }
    }

    /* JADX INFO: renamed from: b */
    private static final int m157696b(int i3) {
        if (i3 < 3) {
            return 3;
        }
        return i3 + (i3 / 3) + 1;
    }

    /* JADX INFO: renamed from: c */
    public static final List m157697c(ArrayList arrayList) {
        Intrinsics.m151744j(arrayList, "<this>");
        int size = arrayList.size();
        if (size == 0) {
            return kotlin.collections.CollectionsKt.m151042n();
        }
        if (size == 1) {
            return kotlin.collections.CollectionsKt.m151033e(kotlin.collections.CollectionsKt.m151148u0(arrayList));
        }
        arrayList.trimToSize();
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public static final Map m157698d(Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = iterable.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), Integer.valueOf(i3));
            i3++;
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: e */
    public static final HashMap m157699e(int i3) {
        return new HashMap(m157696b(i3));
    }

    /* JADX INFO: renamed from: f */
    public static final HashSet m157700f(int i3) {
        return new HashSet(m157696b(i3));
    }

    /* JADX INFO: renamed from: g */
    public static final LinkedHashSet m157701g(int i3) {
        return new LinkedHashSet(m157696b(i3));
    }
}
