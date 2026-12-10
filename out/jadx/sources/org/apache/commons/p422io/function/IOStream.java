package org.apache.commons.p422io.function;

import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.function.BiFunction;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes9.dex */
public interface IOStream<T> extends IOBaseStream<T, IOStream<T>, Stream<T>> {

    /* JADX INFO: renamed from: org.apache.commons.io.function.IOStream$1 */
    /* JADX INFO: loaded from: classes7.dex */
    class C255211 implements Iterator<Object> {

        /* JADX INFO: renamed from: b */
        Object f184854b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Object f184855c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ IOUnaryOperator f184856d;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return true;
        }

        @Override // java.util.Iterator
        public Object next() {
            try {
                Object obj = this.f184854b;
                Object objApply = obj == IOStreams.f184857a ? this.f184855c : this.f184856d.apply(obj);
                this.f184854b = objApply;
                return objApply;
            } catch (IOException e3) {
                NoSuchElementException noSuchElementException = new NoSuchElementException();
                noSuchElementException.initCause(e3);
                throw noSuchElementException;
            }
        }
    }

    /* JADX INFO: renamed from: N0 */
    void mo162534N0(IOConsumer iOConsumer, BiFunction biFunction);
}
