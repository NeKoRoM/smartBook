package kotlin.reflect.jvm.internal.impl.storage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public interface StorageManager {
    /* JADX INFO: renamed from: a */
    NotNullLazyValue mo157054a(Function0 function0, Object obj);

    /* JADX INFO: renamed from: b */
    NotNullLazyValue mo157055b(Function0 function0, Function1 function1, Function1 function2);

    /* JADX INFO: renamed from: c */
    MemoizedFunctionToNullable mo157056c(Function1 function1);

    /* JADX INFO: renamed from: d */
    CacheWithNotNullValues mo157057d();

    /* JADX INFO: renamed from: e */
    NotNullLazyValue mo157058e(Function0 function0);

    /* JADX INFO: renamed from: f */
    Object mo157059f(Function0 function0);

    /* JADX INFO: renamed from: g */
    NullableLazyValue mo157060g(Function0 function0);

    /* JADX INFO: renamed from: h */
    CacheWithNullableValues mo157061h();

    /* JADX INFO: renamed from: i */
    MemoizedFunctionToNotNull mo157062i(Function1 function1);
}
