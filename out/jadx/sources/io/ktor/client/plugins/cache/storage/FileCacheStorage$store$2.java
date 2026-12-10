package io.ktor.client.plugins.cache.storage;

import io.ktor.http.Url;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.cache.storage.FileCacheStorage$store$2", m151441f = "FileCacheStorage.kt", m151442l = {68, 69}, m151443m = "invokeSuspend")
final class FileCacheStorage$store$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f167153l;

    /* JADX INFO: renamed from: m */
    int f167154m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ FileCacheStorage f167155n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Url f167156o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ CachedResponseData f167157p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileCacheStorage$store$2(FileCacheStorage fileCacheStorage, Url url, CachedResponseData cachedResponseData, Continuation continuation) {
        super(2, continuation);
        this.f167155n = fileCacheStorage;
        this.f167156o = url;
        this.f167157p = cachedResponseData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FileCacheStorage$store$2(this.f167155n, this.f167156o, this.f167157p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((FileCacheStorage$store$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String strM146562k;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f167154m;
        if (i3 != 0) {
            if (i3 == 1) {
                strM146562k = (String) this.f167153l;
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        strM146562k = this.f167155n.m146562k(this.f167156o);
        FileCacheStorage fileCacheStorage = this.f167155n;
        this.f167153l = strM146562k;
        this.f167154m = 1;
        obj = fileCacheStorage.m146564m(strM146562k, this);
        if (obj == objF) {
            return objF;
        }
        CachedResponseData cachedResponseData = this.f167157p;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) obj) {
            if (!Intrinsics.m151739e(((CachedResponseData) obj2).getVaryKeys(), cachedResponseData.getVaryKeys())) {
                arrayList.add(obj2);
            }
        }
        List listU0 = CollectionsKt.m151107U0(arrayList, this.f167157p);
        FileCacheStorage fileCacheStorage2 = this.f167155n;
        this.f167153l = null;
        this.f167154m = 2;
        if (fileCacheStorage2.m146566o(strM146562k, listU0, this) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}
