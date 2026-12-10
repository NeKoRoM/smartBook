package kotlin.reflect.jvm.internal.impl.util;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes10.dex */
public final class OneElementArrayMap<T> extends ArrayMap<T> {

    /* JADX INFO: renamed from: b */
    private final Object f180137b;

    /* JADX INFO: renamed from: c */
    private final int f180138c;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.util.OneElementArrayMap$iterator$1 */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C251071 implements Iterator<T>, KMappedMarker {

        /* JADX INFO: renamed from: b */
        private boolean f180139b = true;

        C251071() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f180139b;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f180139b) {
                throw new NoSuchElementException();
            }
            this.f180139b = false;
            return OneElementArrayMap.this.getValue();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneElementArrayMap(Object value, int i3) {
        super(null);
        Intrinsics.m151744j(value, "value");
        this.f180137b = value;
        this.f180138c = i3;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap
    /* JADX INFO: renamed from: b */
    public int mo157653b() {
        return 1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap
    /* JADX INFO: renamed from: d */
    public void mo157654d(int i3, Object value) {
        Intrinsics.m151744j(value, "value");
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: f */
    public final int m157672f() {
        return this.f180138c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap
    public Object get(int i3) {
        if (i3 == this.f180138c) {
            return this.f180137b;
        }
        return null;
    }

    public final Object getValue() {
        return this.f180137b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap, java.lang.Iterable
    public Iterator iterator() {
        return new C251071();
    }
}
