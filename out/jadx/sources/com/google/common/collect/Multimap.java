package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.DoNotMock;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@DoNotMock
@GwtCompatible
@ElementTypesAreNonnullByDefault
public interface Multimap<K, V> {
    /* JADX INFO: renamed from: a */
    Collection mo79619a(Object obj);

    /* JADX INFO: renamed from: b */
    Collection mo79632b();

    void clear();

    boolean containsKey(Object obj);

    boolean containsValue(Object obj);

    boolean equals(Object obj);

    Collection get(Object obj);

    int hashCode();

    boolean isEmpty();

    Set keySet();

    boolean put(Object obj, Object obj2);

    boolean remove(Object obj, Object obj2);

    int size();

    Collection values();

    /* JADX INFO: renamed from: x */
    Map mo79621x();

    /* JADX INFO: renamed from: y */
    boolean mo79693y(Object obj, Object obj2);
}
