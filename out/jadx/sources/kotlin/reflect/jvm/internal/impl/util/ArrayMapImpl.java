package kotlin.reflect.jvm.internal.impl.util;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.collections.AbstractIterator;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class ArrayMapImpl<T> extends ArrayMap<T> {

    /* JADX INFO: renamed from: d */
    public static final Companion f180110d = new Companion(null);

    /* JADX INFO: renamed from: b */
    private Object[] f180111b;

    /* JADX INFO: renamed from: c */
    private int f180112c;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ArrayMapImpl() {
        this(new Object[20], 0);
    }

    private ArrayMapImpl(Object[] objArr, int i3) {
        super(null);
        this.f180111b = objArr;
        this.f180112c = i3;
    }

    /* JADX INFO: renamed from: g */
    private final void m157656g(int i3) {
        Object[] objArr = this.f180111b;
        if (objArr.length <= i3) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length * 2);
            Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
            this.f180111b = objArrCopyOf;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap
    /* JADX INFO: renamed from: b */
    public int mo157653b() {
        return this.f180112c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap
    /* JADX INFO: renamed from: d */
    public void mo157654d(int i3, Object value) {
        Intrinsics.m151744j(value, "value");
        m157656g(i3);
        if (this.f180111b[i3] == null) {
            this.f180112c = mo157653b() + 1;
        }
        this.f180111b[i3] = value;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap
    public Object get(int i3) {
        return ArraysKt.m151012y0(this.f180111b, i3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap, java.lang.Iterable
    public Iterator iterator() {
        return new AbstractIterator<T>() { // from class: kotlin.reflect.jvm.internal.impl.util.ArrayMapImpl.iterator.1

            /* JADX INFO: renamed from: d */
            private int f180113d = -1;

            @Override // kotlin.collections.AbstractIterator
            /* JADX INFO: renamed from: a */
            protected void mo120763a() {
                do {
                    int i3 = this.f180113d + 1;
                    this.f180113d = i3;
                    if (i3 >= ArrayMapImpl.this.f180111b.length) {
                        break;
                    }
                } while (ArrayMapImpl.this.f180111b[this.f180113d] == null);
                if (this.f180113d >= ArrayMapImpl.this.f180111b.length) {
                    m150806b();
                    return;
                }
                Object obj = ArrayMapImpl.this.f180111b[this.f180113d];
                Intrinsics.m151742h(obj, "null cannot be cast to non-null type T of org.jetbrains.kotlin.util.ArrayMapImpl");
                m150807d(obj);
            }
        };
    }
}
