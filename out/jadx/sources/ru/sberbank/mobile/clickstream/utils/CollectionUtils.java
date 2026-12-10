package ru.sberbank.mobile.clickstream.utils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
public final class CollectionUtils {

    /* JADX INFO: loaded from: classes7.dex */
    public interface TransformFunction<F, T> {
        Object apply(Object obj);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m165877a(Collection collection) {
        return collection == null || collection.isEmpty();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m165878b(Map map) {
        return map == null || map.isEmpty();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m165879c(Collection collection) {
        return !m165877a(collection);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m165880d(Map map) {
        return !m165878b(map);
    }

    /* JADX INFO: renamed from: e */
    public static Object m165881e(Iterable iterable) {
        Object next = null;
        if (iterable == null) {
            return null;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    /* JADX INFO: renamed from: f */
    public static List m165882f(List list, TransformFunction transformFunction) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(transformFunction.apply(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public static List m165883g(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            arrayList.addAll(list);
        }
        return arrayList;
    }
}
