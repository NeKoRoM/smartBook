package org.apache.commons.p422io.function;

import java.util.Iterator;

/* JADX INFO: loaded from: classes12.dex */
public interface IOIterator<E> {
    /* JADX INFO: renamed from: C */
    Iterator mo162528C();

    Iterator asIterator();

    boolean hasNext();

    Object next();

    void remove();
}
