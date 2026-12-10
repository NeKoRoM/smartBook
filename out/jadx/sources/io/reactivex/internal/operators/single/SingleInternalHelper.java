package io.reactivex.internal.operators.single;

import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes10.dex */
public final class SingleInternalHelper {

    /* JADX INFO: loaded from: classes11.dex */
    enum NoSuchElementCallable implements Callable<NoSuchElementException> {
        INSTANCE;

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoSuchElementException call() {
            return new NoSuchElementException();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    enum ToFlowable implements Function<SingleSource, Publisher> {
        INSTANCE;

        @Override // io.reactivex.functions.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Publisher apply(SingleSource singleSource) {
            return new SingleToFlowable(singleSource);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class ToFlowableIterable<T> implements Iterable<Flowable<T>> {

        /* JADX INFO: renamed from: b */
        private final Iterable f174732b;

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new ToFlowableIterator(this.f174732b.iterator());
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class ToFlowableIterator<T> implements Iterator<Flowable<T>> {

        /* JADX INFO: renamed from: b */
        private final Iterator f174733b;

        ToFlowableIterator(Iterator it) {
            this.f174733b = it;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Flowable next() {
            return new SingleToFlowable((SingleSource) this.f174733b.next());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f174733b.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    enum ToObservable implements Function<SingleSource, Observable> {
        INSTANCE;

        @Override // io.reactivex.functions.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Observable apply(SingleSource singleSource) {
            return new SingleToObservable(singleSource);
        }
    }
}
