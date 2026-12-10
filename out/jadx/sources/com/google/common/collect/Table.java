package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.DoNotMock;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
@GwtCompatible
@DoNotMock
@ElementTypesAreNonnullByDefault
public interface Table<R, C, V> {

    /* JADX INFO: loaded from: classes6.dex */
    public interface Cell<R, C, V> {
        /* JADX INFO: renamed from: a */
        Object mo79745a();

        /* JADX INFO: renamed from: b */
        Object mo79746b();

        Object getValue();
    }

    void clear();

    boolean containsValue(Object obj);

    /* JADX INFO: renamed from: d */
    Map mo79740d();

    boolean equals(Object obj);

    /* JADX INFO: renamed from: g */
    Map mo79741g();

    int hashCode();

    int size();

    Collection values();

    /* JADX INFO: renamed from: w */
    Set mo79726w();
}
