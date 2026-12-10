package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"kotlinx/coroutines/BuildersKt__BuildersKt", "kotlinx/coroutines/BuildersKt__Builders_commonKt"}, m150672k = 4, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class BuildersKt {
    /* JADX INFO: renamed from: a */
    public static final Deferred m158282a(CoroutineScope coroutineScope, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2) {
        return BuildersKt__Builders_commonKt.m158291a(coroutineScope, coroutineContext, coroutineStart, function2);
    }

    /* JADX INFO: renamed from: c */
    public static final Job m158284c(CoroutineScope coroutineScope, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2) {
        return BuildersKt__Builders_commonKt.m158293c(coroutineScope, coroutineContext, coroutineStart, function2);
    }

    /* JADX INFO: renamed from: e */
    public static final Object m158286e(CoroutineContext coroutineContext, Function2 function2) {
        return BuildersKt__BuildersKt.m158289a(coroutineContext, function2);
    }

    /* JADX INFO: renamed from: g */
    public static final Object m158288g(CoroutineContext coroutineContext, Function2 function2, Continuation continuation) {
        return BuildersKt__Builders_commonKt.m158295e(coroutineContext, function2, continuation);
    }
}
