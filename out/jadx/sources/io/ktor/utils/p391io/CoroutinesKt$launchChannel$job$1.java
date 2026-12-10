package io.ktor.utils.p391io;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "S", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.CoroutinesKt$launchChannel$job$1", m151441f = "Coroutines.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_SPLICE_INFO}, m151443m = "invokeSuspend")
final class CoroutinesKt$launchChannel$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f170025l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f170026m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ boolean f170027n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ByteChannel f170028o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Function2 f170029p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ CoroutineDispatcher f170030q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CoroutinesKt$launchChannel$job$1(boolean z2, ByteChannel byteChannel, Function2 function2, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
        super(2, continuation);
        this.f170027n = z2;
        this.f170028o = byteChannel;
        this.f170029p = function2;
        this.f170030q = coroutineDispatcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CoroutinesKt$launchChannel$job$1 coroutinesKt$launchChannel$job$1 = new CoroutinesKt$launchChannel$job$1(this.f170027n, this.f170028o, this.f170029p, this.f170030q, continuation);
        coroutinesKt$launchChannel$job$1.f170026m = obj;
        return coroutinesKt$launchChannel$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((CoroutinesKt$launchChannel$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f170025l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.f170026m;
                if (this.f170027n) {
                    ByteChannel byteChannel = this.f170028o;
                    CoroutineContext.Element element = coroutineScope.getCoroutineContext().get(Job.INSTANCE);
                    Intrinsics.m151741g(element);
                    byteChannel.mo148425L((Job) element);
                }
                ChannelScope channelScope = new ChannelScope(coroutineScope, this.f170028o);
                Function2 function2 = this.f170029p;
                this.f170025l = 1;
                if (function2.invoke(channelScope, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
        } catch (Throwable th) {
            if (!Intrinsics.m151739e(this.f170030q, Dispatchers.m158456d()) && this.f170030q != null) {
                throw th;
            }
            this.f170028o.mo148462m(th);
        }
        return Unit.f175455a;
    }
}
