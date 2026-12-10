package com.google.android.gms.common.data;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import org.jsoup.nodes.Element;

/* JADX INFO: loaded from: classes2.dex */
public final class FreezableUtils {
    @NonNull
    public static <T, E extends Freezable<T>> ArrayList<T> freeze(@NonNull ArrayList<E> arrayList) {
        Element.NodeList nodeList = (ArrayList<T>) new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            nodeList.add(arrayList.get(i3).freeze());
        }
        return nodeList;
    }

    @NonNull
    public static <T, E extends Freezable<T>> ArrayList<T> freeze(@NonNull E[] eArr) {
        Element.NodeList nodeList = (ArrayList<T>) new ArrayList(eArr.length);
        for (E e3 : eArr) {
            nodeList.add(e3.freeze());
        }
        return nodeList;
    }

    @NonNull
    public static <T, E extends Freezable<T>> ArrayList<T> freezeIterable(@NonNull Iterable<E> iterable) {
        Element.NodeList nodeList = (ArrayList<T>) new ArrayList();
        Iterator<E> it = iterable.iterator();
        while (it.hasNext()) {
            nodeList.add(it.next().freeze());
        }
        return nodeList;
    }
}
