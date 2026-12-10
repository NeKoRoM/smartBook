package p000a;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: renamed from: a.l4 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC0120l4<Y> {
    /* JADX INFO: renamed from: a */
    public static Object m112a(AbstractC0120l4 abstractC0120l4, Object obj, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
        Object objMo15c = abstractC0120l4.mo15c(obj, coroutineDispatcher, true, continuation);
        return objMo15c == IntrinsicsKt.m151432f() ? objMo15c : Unit.f175455a;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m113b(AbstractC0120l4 abstractC0120l4, Object obj, boolean z2, Continuation continuation, int i3) {
        CoroutineDispatcher coroutineDispatcherM158454b = (i3 & 2) != 0 ? Dispatchers.m158454b() : null;
        if ((i3 & 4) != 0) {
            z2 = true;
        }
        return abstractC0120l4.mo15c(obj, coroutineDispatcherM158454b, z2, continuation);
    }

    /* JADX INFO: renamed from: c */
    public abstract Object mo15c(Object obj, CoroutineDispatcher coroutineDispatcher, boolean z2, Continuation continuation);
}
