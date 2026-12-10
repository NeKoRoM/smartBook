package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.DoNotMock;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
@GwtCompatible
@DoNotMock
@ElementTypesAreNonnullByDefault
public interface MapDifference<K, V> {

    /* JADX INFO: loaded from: classes12.dex */
    @DoNotMock
    public interface ValueDifference<V> {
        /* JADX INFO: renamed from: a */
        Object mo80531a();

        /* JADX INFO: renamed from: b */
        Object mo80532b();
    }

    /* JADX INFO: renamed from: a */
    Map mo80527a();

    /* JADX INFO: renamed from: b */
    Map mo80528b();

    /* JADX INFO: renamed from: c */
    Map mo80529c();

    /* JADX INFO: renamed from: d */
    Map mo80530d();
}
