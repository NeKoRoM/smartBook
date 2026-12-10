package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes8.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class MultimapBuilder<K0, V0> {

    /* JADX INFO: renamed from: com.google.common.collect.MultimapBuilder$2 */
    /* JADX INFO: loaded from: classes14.dex */
    class C111792 extends MultimapBuilderWithKeys<Object> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f87076a;

        @Override // com.google.common.collect.MultimapBuilder.MultimapBuilderWithKeys
        /* JADX INFO: renamed from: c */
        Map mo80789c() {
            return Platform.m80915e(this.f87076a);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.MultimapBuilder$4 */
    /* JADX INFO: loaded from: classes11.dex */
    class C111814 extends MultimapBuilderWithKeys<Enum<Object>> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Class f87078a;

        @Override // com.google.common.collect.MultimapBuilder.MultimapBuilderWithKeys
        /* JADX INFO: renamed from: c */
        Map mo80789c() {
            return new EnumMap(this.f87078a);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class ArrayListSupplier<V> implements Supplier<List<V>>, Serializable {

        /* JADX INFO: renamed from: b */
        private final int f87079b;

        ArrayListSupplier(int i3) {
            this.f87079b = CollectPreconditions.m79768b(i3, "expectedValuesPerKey");
        }

        @Override // com.google.common.base.Supplier
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List get() {
            return new ArrayList(this.f87079b);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static final class EnumSetSupplier<V extends Enum<V>> implements Supplier<Set<V>>, Serializable {

        /* JADX INFO: renamed from: b */
        private final Class f87080b;

        @Override // com.google.common.base.Supplier
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Set get() {
            return EnumSet.noneOf(this.f87080b);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class HashSetSupplier<V> implements Supplier<Set<V>>, Serializable {

        /* JADX INFO: renamed from: b */
        private final int f87081b;

        @Override // com.google.common.base.Supplier
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Set get() {
            return Platform.m80914d(this.f87081b);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class LinkedHashSetSupplier<V> implements Supplier<Set<V>>, Serializable {

        /* JADX INFO: renamed from: b */
        private final int f87082b;

        @Override // com.google.common.base.Supplier
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Set get() {
            return Platform.m80916f(this.f87082b);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private enum LinkedListSupplier implements Supplier<List<?>> {
        INSTANCE;

        /* JADX INFO: renamed from: c */
        public static Supplier m80795c() {
            return INSTANCE;
        }

        @Override // com.google.common.base.Supplier
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public List get() {
            return new LinkedList();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static abstract class ListMultimapBuilder<K0, V0> extends MultimapBuilder<K0, V0> {
        ListMultimapBuilder() {
            super();
        }

        /* JADX INFO: renamed from: e */
        public abstract ListMultimap mo80797e();
    }

    /* JADX INFO: loaded from: classes.dex */
    public static abstract class MultimapBuilderWithKeys<K0> {

        /* JADX INFO: renamed from: com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys$2 */
        /* JADX INFO: loaded from: classes11.dex */
        class C111832 extends ListMultimapBuilder<Object, Object> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ MultimapBuilderWithKeys f87087a;

            @Override // com.google.common.collect.MultimapBuilder.ListMultimapBuilder
            /* JADX INFO: renamed from: e */
            public ListMultimap mo80797e() {
                return Multimaps.m80804d(this.f87087a.mo80789c(), LinkedListSupplier.m80795c());
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys$3 */
        /* JADX INFO: loaded from: classes4.dex */
        class C111843 extends SetMultimapBuilder<Object, Object> {
        }

        /* JADX INFO: renamed from: com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys$4 */
        /* JADX INFO: loaded from: classes4.dex */
        class C111854 extends SetMultimapBuilder<Object, Object> {
        }

        /* JADX INFO: renamed from: com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys$5 */
        /* JADX INFO: loaded from: classes4.dex */
        class C111865 extends SortedSetMultimapBuilder<Object, Object> {
        }

        /* JADX INFO: renamed from: com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys$6 */
        /* JADX INFO: loaded from: classes4.dex */
        class C111876 extends SetMultimapBuilder<Object, Enum<Object>> {
        }

        MultimapBuilderWithKeys() {
        }

        /* JADX INFO: renamed from: a */
        public ListMultimapBuilder m80798a() {
            return m80799b(2);
        }

        /* JADX INFO: renamed from: b */
        public ListMultimapBuilder m80799b(final int i3) {
            CollectPreconditions.m79768b(i3, "expectedValuesPerKey");
            return new ListMultimapBuilder<K0, Object>() { // from class: com.google.common.collect.MultimapBuilder.MultimapBuilderWithKeys.1
                @Override // com.google.common.collect.MultimapBuilder.ListMultimapBuilder
                /* JADX INFO: renamed from: e */
                public ListMultimap mo80797e() {
                    return Multimaps.m80804d(MultimapBuilderWithKeys.this.mo80789c(), new ArrayListSupplier(i3));
                }
            };
        }

        /* JADX INFO: renamed from: c */
        abstract Map mo80789c();
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static abstract class SetMultimapBuilder<K0, V0> extends MultimapBuilder<K0, V0> {
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static abstract class SortedSetMultimapBuilder<K0, V0> extends SetMultimapBuilder<K0, V0> {
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class TreeSetSupplier<V> implements Supplier<SortedSet<V>>, Serializable {

        /* JADX INFO: renamed from: b */
        private final Comparator f87088b;

        @Override // com.google.common.base.Supplier
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SortedSet get() {
            return new TreeSet(this.f87088b);
        }
    }

    private MultimapBuilder() {
    }

    /* JADX INFO: renamed from: a */
    public static MultimapBuilderWithKeys m80785a() {
        return m80786b(8);
    }

    /* JADX INFO: renamed from: b */
    public static MultimapBuilderWithKeys m80786b(final int i3) {
        CollectPreconditions.m79768b(i3, "expectedKeys");
        return new MultimapBuilderWithKeys<Object>() { // from class: com.google.common.collect.MultimapBuilder.1
            @Override // com.google.common.collect.MultimapBuilder.MultimapBuilderWithKeys
            /* JADX INFO: renamed from: c */
            Map mo80789c() {
                return Platform.m80913c(i3);
            }
        };
    }

    /* JADX INFO: renamed from: c */
    public static MultimapBuilderWithKeys m80787c() {
        return m80788d(Ordering.m80903f());
    }

    /* JADX INFO: renamed from: d */
    public static MultimapBuilderWithKeys m80788d(final Comparator comparator) {
        Preconditions.m79303q(comparator);
        return new MultimapBuilderWithKeys<Object>() { // from class: com.google.common.collect.MultimapBuilder.3
            @Override // com.google.common.collect.MultimapBuilder.MultimapBuilderWithKeys
            /* JADX INFO: renamed from: c */
            Map mo80789c() {
                return new TreeMap(comparator);
            }
        };
    }
}
