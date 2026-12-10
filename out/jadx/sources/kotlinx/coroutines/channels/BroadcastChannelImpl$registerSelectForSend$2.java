package kotlinx.coroutines.channels;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.selects.SelectImplementation;
import kotlinx.coroutines.selects.SelectInstance;
import kotlinx.coroutines.selects.TrySelectDetailedResult;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.channels.BroadcastChannelImpl$registerSelectForSend$2", m151441f = "BroadcastChannel.kt", m151442l = {288}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class BroadcastChannelImpl$registerSelectForSend$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f180846l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ BroadcastChannelImpl f180847m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Object f180848n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ SelectInstance f180849o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BroadcastChannelImpl$registerSelectForSend$2(BroadcastChannelImpl broadcastChannelImpl, Object obj, SelectInstance selectInstance, Continuation continuation) {
        super(2, continuation);
        this.f180847m = broadcastChannelImpl;
        this.f180848n = obj;
        this.f180849o = selectInstance;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BroadcastChannelImpl$registerSelectForSend$2(this.f180847m, this.f180848n, this.f180849o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((BroadcastChannelImpl$registerSelectForSend$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f180846l;
        boolean z2 = true;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BroadcastChannelImpl broadcastChannelImpl = this.f180847m;
                Object obj2 = this.f180848n;
                this.f180846l = 1;
                if (broadcastChannelImpl.mo147631H(obj2, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
        } catch (Throwable th) {
            if (!this.f180847m.mo147630E() || (!(th instanceof ClosedSendChannelException) && this.f180847m.m158829s0() != th)) {
                throw th;
            }
            z2 = false;
        }
        ReentrantLock reentrantLock = this.f180847m.lock;
        BroadcastChannelImpl broadcastChannelImpl2 = this.f180847m;
        SelectInstance selectInstance = this.f180849o;
        reentrantLock.lock();
        try {
            broadcastChannelImpl2.onSendInternalResult.put(selectInstance, z2 ? Unit.f175455a : BufferedChannelKt.m158884z());
            Intrinsics.m151742h(selectInstance, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
            Unit unit = Unit.f175455a;
            if (((SelectImplementation) selectInstance).m159672z(broadcastChannelImpl2, unit) != TrySelectDetailedResult.REREGISTER) {
                broadcastChannelImpl2.onSendInternalResult.remove(selectInstance);
            }
            return unit;
        } finally {
            reentrantLock.unlock();
        }
    }
}
