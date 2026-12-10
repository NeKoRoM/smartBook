package org.apache.commons.lang3;

import java.lang.reflect.Array;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public class Streams {

    /* JADX INFO: loaded from: classes14.dex */
    @Deprecated
    public static class ArrayCollector<O> implements Collector<O, List<O>, O[]> {

        /* JADX INFO: renamed from: b */
        private static final Set f185382b = Collections.emptySet();

        /* JADX INFO: renamed from: a */
        private final Class f185383a;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static /* synthetic */ List m163087c(List list, List list2) {
            list.addAll(list2);
            return list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object[] m163088d(List list) {
            return list.toArray((Object[]) Array.newInstance((Class<?>) this.f185383a, list.size()));
        }

        @Override // java.util.stream.Collector
        public BiConsumer accumulator() {
            return new C25744d();
        }

        @Override // java.util.stream.Collector
        public Set characteristics() {
            return f185382b;
        }

        @Override // java.util.stream.Collector
        public BinaryOperator combiner() {
            return new BinaryOperator() { // from class: org.apache.commons.lang3.c
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    return Streams.ArrayCollector.m163087c((List) obj, (List) obj2);
                }
            };
        }

        @Override // java.util.stream.Collector
        public Function finisher() {
            return new Function() { // from class: org.apache.commons.lang3.b
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return this.f185524a.m163088d((List) obj);
                }
            };
        }

        @Override // java.util.stream.Collector
        public Supplier supplier() {
            return new C25745e();
        }
    }

    @Deprecated
    public static class FailableStream<O> {
    }
}
