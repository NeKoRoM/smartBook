package kotlin.reflect.jvm.internal.impl.util;

import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes8.dex */
public abstract class TypeRegistry<K, V> {

    /* JADX INFO: renamed from: a */
    private final ConcurrentHashMap f180204a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    private final AtomicInteger f180205b = new AtomicInteger(0);

    /* JADX INFO: renamed from: b */
    public abstract int mo157304b(ConcurrentHashMap concurrentHashMap, String str, Function1 function1);

    /* JADX INFO: renamed from: c */
    public final NullableArrayMapAccessor m157683c(KClass kClass) {
        Intrinsics.m151744j(kClass, "kClass");
        return new NullableArrayMapAccessor(kClass, m157684d(kClass));
    }

    /* JADX INFO: renamed from: d */
    public final int m157684d(KClass kClass) {
        Intrinsics.m151744j(kClass, "kClass");
        ConcurrentHashMap concurrentHashMap = this.f180204a;
        String strMo151720u = kClass.mo151720u();
        Intrinsics.m151741g(strMo151720u);
        return mo157304b(concurrentHashMap, strMo151720u, new Function1<String, Integer>() { // from class: kotlin.reflect.jvm.internal.impl.util.TypeRegistry$getId$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Integer invoke(String it) {
                Intrinsics.m151744j(it, "it");
                return Integer.valueOf(this.f180206g.f180205b.getAndIncrement());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: e */
    public final Collection m157685e() {
        Collection<V> collectionValues = this.f180204a.values();
        Intrinsics.m151743i(collectionValues, "idPerType.values");
        return collectionValues;
    }
}
