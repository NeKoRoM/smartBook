package io.ktor.client.plugins.cache.storage;

import io.ktor.utils.p391io.ByteChannel;
import io.ktor.utils.p391io.ByteWriteChannelKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.cache.storage.FileCacheStorage$writeCache$2$1$1$1", m151441f = "FileCacheStorage.kt", m151442l = {88, 90}, m151443m = "invokeSuspend")
final class FileCacheStorage$writeCache$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f167168l;

    /* JADX INFO: renamed from: m */
    int f167169m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ByteChannel f167170n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ List f167171o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ FileCacheStorage f167172p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileCacheStorage$writeCache$2$1$1$1(ByteChannel byteChannel, List list, FileCacheStorage fileCacheStorage, Continuation continuation) {
        super(2, continuation);
        this.f167170n = byteChannel;
        this.f167171o = list;
        this.f167172p = fileCacheStorage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FileCacheStorage$writeCache$2$1$1$1(this.f167170n, this.f167171o, this.f167172p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((FileCacheStorage$writeCache$2$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    /* JADX WARN: Code duplicated, block: B:21:0x0057 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:? A[LOOP:0: B:14:0x003d->B:24:?, LOOP_END, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        CachedResponseData cachedResponseData;
        FileCacheStorage fileCacheStorage;
        ByteChannel byteChannel;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f167169m;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) this.f167168l;
                ResultKt.m150695b(obj);
            }
            while (it.hasNext()) {
                cachedResponseData = (CachedResponseData) it.next();
                fileCacheStorage = this.f167172p;
                byteChannel = this.f167170n;
                this.f167168l = it;
                this.f167169m = 2;
                if (fileCacheStorage.m146565n(byteChannel, cachedResponseData, this) == objF) {
                    return objF;
                }
            }
            ByteWriteChannelKt.m148623a(this.f167170n);
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        ByteChannel byteChannel2 = this.f167170n;
        int size = this.f167171o.size();
        this.f167169m = 1;
        if (byteChannel2.mo148435S(size, this) == objF) {
            return objF;
        }
        it = this.f167171o.iterator();
        while (it.hasNext()) {
            cachedResponseData = (CachedResponseData) it.next();
            fileCacheStorage = this.f167172p;
            byteChannel = this.f167170n;
            this.f167168l = it;
            this.f167169m = 2;
            if (fileCacheStorage.m146565n(byteChannel, cachedResponseData, this) == objF) {
                return objF;
            }
        }
        ByteWriteChannelKt.m148623a(this.f167170n);
        return Unit.f175455a;
    }
}
