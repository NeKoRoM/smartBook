package org.apache.commons.p422io.function;

import java.util.Spliterator;

/* JADX INFO: loaded from: classes8.dex */
public interface IOSpliterator<T> {
    /* JADX INFO: renamed from: C */
    Spliterator mo162530C();

    /* JADX INFO: renamed from: a */
    void mo162531a(IOConsumer iOConsumer);

    /* JADX INFO: renamed from: b */
    boolean mo162532b(IOConsumer iOConsumer);

    int characteristics();

    long estimateSize();

    IOComparator getComparator();

    long getExactSizeIfKnown();

    boolean hasCharacteristics(int i3);

    IOSpliterator trySplit();
}
