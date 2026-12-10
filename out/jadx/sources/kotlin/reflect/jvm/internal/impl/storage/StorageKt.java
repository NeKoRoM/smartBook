package kotlin.reflect.jvm.internal.impl.storage;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
public final class StorageKt {
    /* JADX INFO: renamed from: a */
    public static final Object m157096a(NotNullLazyValue notNullLazyValue, Object obj, KProperty p2) {
        Intrinsics.m151744j(notNullLazyValue, "<this>");
        Intrinsics.m151744j(p2, "p");
        return notNullLazyValue.invoke();
    }

    /* JADX INFO: renamed from: b */
    public static final Object m157097b(NullableLazyValue nullableLazyValue, Object obj, KProperty p2) {
        Intrinsics.m151744j(nullableLazyValue, "<this>");
        Intrinsics.m151744j(p2, "p");
        return nullableLazyValue.invoke();
    }
}
