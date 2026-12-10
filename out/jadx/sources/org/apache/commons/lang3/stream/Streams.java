package org.apache.commons.lang3.stream;

import java.lang.reflect.Array;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;
import org.apache.commons.lang3.C25744d;
import org.apache.commons.lang3.C25745e;
import org.apache.commons.lang3.stream.Streams;

/* JADX INFO: loaded from: classes6.dex */
public class Streams {

    /* JADX INFO: loaded from: classes12.dex */
    public static class ArrayCollector<O> implements Collector<O, List<O>, O[]> {

        /* JADX INFO: renamed from: b */
        private static final Set f185716b = Collections.emptySet();

        /* JADX INFO: renamed from: a */
        private final Class f185717a;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static /* synthetic */ List m163422c(List list, List list2) {
            list.addAll(list2);
            return list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object[] m163423d(List list) {
            return list.toArray((Object[]) Array.newInstance((Class<?>) this.f185717a, list.size()));
        }

        @Override // java.util.stream.Collector
        public BiConsumer accumulator() {
            return new C25744d();
        }

        @Override // java.util.stream.Collector
        public Set characteristics() {
            return f185716b;
        }

        @Override // java.util.stream.Collector
        public BinaryOperator combiner() {
            return new BinaryOperator() { // from class: f2.b
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    return Streams.ArrayCollector.m163422c((List) obj, (List) obj2);
                }
            };
        }

        @Override // java.util.stream.Collector
        public Function finisher() {
            return new Function() { // from class: f2.a
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return this.f162426a.m163423d((List) obj);
                }
            };
        }

        @Override // java.util.stream.Collector
        public Supplier supplier() {
            return new C25745e();
        }
    }

    public static class FailableStream<O> {
    }
}
