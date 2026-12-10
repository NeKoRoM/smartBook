package kotlin.reflect.jvm.internal.impl.util;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractArrayMapOwner<K, V> implements Iterable<V>, KMappedMarker {

    public static abstract class AbstractArrayMapAccessor<K, V, T extends V> {

        /* JADX INFO: renamed from: a */
        private final KClass f180108a;

        /* JADX INFO: renamed from: b */
        private final int f180109b;

        public AbstractArrayMapAccessor(KClass key, int i3) {
            Intrinsics.m151744j(key, "key");
            this.f180108a = key;
            this.f180109b = i3;
        }

        /* JADX INFO: renamed from: a */
        protected final Object m157650a(AbstractArrayMapOwner thisRef) {
            Intrinsics.m151744j(thisRef, "thisRef");
            return thisRef.mo157649b().get(this.f180109b);
        }
    }

    /* JADX INFO: renamed from: b */
    protected abstract ArrayMap mo157649b();

    /* JADX INFO: renamed from: d */
    protected abstract TypeRegistry mo157297d();

    public final boolean isEmpty() {
        return mo157649b().mo157653b() == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return mo157649b().iterator();
    }
}
