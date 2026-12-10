package io.reactivex.internal.fuseable;

/* JADX INFO: loaded from: classes13.dex */
public interface SimpleQueue<T> {
    void clear();

    boolean isEmpty();

    boolean offer(Object obj);

    Object poll();
}
