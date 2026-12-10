package kotlin.reflect.jvm.internal.impl.utils;

import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class SmartSet<T> extends AbstractSet<T> {

    /* JADX INFO: renamed from: d */
    public static final Companion f180234d = new Companion(null);

    /* JADX INFO: renamed from: b */
    private Object f180235b;

    /* JADX INFO: renamed from: c */
    private int f180236c;

    /* JADX INFO: loaded from: classes.dex */
    private static final class ArrayIterator<T> implements Iterator<T>, KMutableIterator {

        /* JADX INFO: renamed from: b */
        private final Iterator f180237b;

        public ArrayIterator(Object[] array) {
            Intrinsics.m151744j(array, "array");
            this.f180237b = ArrayIteratorKt.m151696a(array);
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f180237b.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return this.f180237b.next();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final SmartSet m157734a() {
            return new SmartSet(null);
        }

        /* JADX INFO: renamed from: b */
        public final SmartSet m157735b(Collection set) {
            Intrinsics.m151744j(set, "set");
            SmartSet smartSet = new SmartSet(null);
            smartSet.addAll(set);
            return smartSet;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class SingletonIterator<T> implements Iterator<T>, KMutableIterator {

        /* JADX INFO: renamed from: b */
        private final Object f180238b;

        /* JADX INFO: renamed from: c */
        private boolean f180239c = true;

        public SingletonIterator(Object obj) {
            this.f180238b = obj;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f180239c;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f180239c) {
                throw new NoSuchElementException();
            }
            this.f180239c = false;
            return this.f180238b;
        }
    }

    private SmartSet() {
    }

    public /* synthetic */ SmartSet(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: b */
    public static final SmartSet m157730b() {
        return f180234d.m157734a();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        Object obj2;
        if (size() == 0) {
            this.f180235b = obj;
        } else if (size() == 1) {
            if (Intrinsics.m151739e(this.f180235b, obj)) {
                return false;
            }
            this.f180235b = new Object[]{this.f180235b, obj};
        } else if (size() < 5) {
            Object obj3 = this.f180235b;
            Intrinsics.m151742h(obj3, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            Object[] objArr = (Object[]) obj3;
            if (ArraysKt.m150978h0(objArr, obj)) {
                return false;
            }
            if (size() == 4) {
                LinkedHashSet linkedHashSetF = SetsKt.m151243f(Arrays.copyOf(objArr, objArr.length));
                linkedHashSetF.add(obj);
                obj2 = linkedHashSetF;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr, size() + 1);
                Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
                objArrCopyOf[objArrCopyOf.length - 1] = obj;
                obj2 = objArrCopyOf;
            }
            this.f180235b = obj2;
        } else {
            Object obj4 = this.f180235b;
            Intrinsics.m151742h(obj4, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
            if (!TypeIntrinsics.m151801e(obj4).add(obj)) {
                return false;
            }
        }
        m157732e(size() + 1);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f180235b = null;
        m157732e(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (size() == 0) {
            return false;
        }
        if (size() == 1) {
            return Intrinsics.m151739e(this.f180235b, obj);
        }
        if (size() < 5) {
            Object obj2 = this.f180235b;
            Intrinsics.m151742h(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return ArraysKt.m150978h0((Object[]) obj2, obj);
        }
        Object obj3 = this.f180235b;
        Intrinsics.m151742h(obj3, "null cannot be cast to non-null type kotlin.collections.Set<T of org.jetbrains.kotlin.utils.SmartSet>");
        return ((Set) obj3).contains(obj);
    }

    /* JADX INFO: renamed from: d */
    public int m157731d() {
        return this.f180236c;
    }

    /* JADX INFO: renamed from: e */
    public void m157732e(int i3) {
        this.f180236c = i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        if (size() == 0) {
            return Collections.emptySet().iterator();
        }
        if (size() == 1) {
            return new SingletonIterator(this.f180235b);
        }
        if (size() < 5) {
            Object obj = this.f180235b;
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return new ArrayIterator((Object[]) obj);
        }
        Object obj2 = this.f180235b;
        Intrinsics.m151742h(obj2, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
        return TypeIntrinsics.m151801e(obj2).iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return m157731d();
    }
}
