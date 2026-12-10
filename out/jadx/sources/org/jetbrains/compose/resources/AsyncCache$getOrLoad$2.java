package org.jetbrains.compose.resources;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\b\u0003\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0001*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "V", "K", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "org.jetbrains.compose.resources.AsyncCache$getOrLoad$2", m151441f = "AsyncCache.kt", m151442l = {36, 24}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class AsyncCache$getOrLoad$2<V> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super V>, Object> {

    /* JADX INFO: renamed from: l */
    Object f186046l;

    /* JADX INFO: renamed from: m */
    Object f186047m;

    /* JADX INFO: renamed from: n */
    Object f186048n;

    /* JADX INFO: renamed from: o */
    Object f186049o;

    /* JADX INFO: renamed from: p */
    int f186050p;

    /* JADX INFO: renamed from: q */
    private /* synthetic */ Object f186051q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ AsyncCache f186052r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ Object f186053s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ Function1 f186054t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncCache$getOrLoad$2(AsyncCache asyncCache, Object obj, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f186052r = asyncCache;
        this.f186053s = obj;
        this.f186054t = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AsyncCache$getOrLoad$2 asyncCache$getOrLoad$2 = new AsyncCache$getOrLoad$2(this.f186052r, this.f186053s, this.f186054t, continuation);
        asyncCache$getOrLoad$2.f186051q = obj;
        return asyncCache$getOrLoad$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((AsyncCache$getOrLoad$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Mutex mutex;
        AsyncCache asyncCache;
        Function1 function1;
        Object obj2;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f186050p;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    function1 = (Function1) this.f186049o;
                    obj2 = this.f186048n;
                    asyncCache = (AsyncCache) this.f186047m;
                    mutex = (Mutex) this.f186046l;
                    coroutineScope = (CoroutineScope) this.f186051q;
                    ResultKt.m150695b(obj);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
            }
            ResultKt.m150695b(obj);
            coroutineScope = (CoroutineScope) this.f186051q;
            mutex = this.f186052r.mutex;
            asyncCache = this.f186052r;
            Object obj3 = this.f186053s;
            function1 = this.f186054t;
            this.f186051q = coroutineScope;
            this.f186046l = mutex;
            this.f186047m = asyncCache;
            this.f186048n = obj3;
            this.f186049o = function1;
            this.f186050p = 1;
            if (mutex.mo159705d(null, this) == objF) {
                return objF;
            }
            obj2 = obj3;
            Deferred deferredM158292b = (Deferred) asyncCache.cache.get(obj2);
            if (deferredM158292b == null || deferredM158292b.isCancelled()) {
                deferredM158292b = BuildersKt__Builders_commonKt.m158292b(coroutineScope, null, CoroutineStart.LAZY, new AsyncCache$getOrLoad$2$deferred$1$1(function1, null), 1, null);
                asyncCache.cache.put(obj2, deferredM158292b);
            }
            mutex.mo159706e(null);
            this.f186051q = null;
            this.f186046l = null;
            this.f186047m = null;
            this.f186048n = null;
            this.f186049o = null;
            this.f186050p = 2;
            obj = deferredM158292b.mo158357d(this);
            return obj == objF ? objF : obj;
        } catch (Throwable th) {
            mutex.mo159706e(null);
            throw th;
        }
    }
}
