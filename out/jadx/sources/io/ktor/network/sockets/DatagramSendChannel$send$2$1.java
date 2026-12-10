package io.ktor.network.sockets;

import io.ktor.network.selector.SelectInterest;
import io.ktor.network.util.PoolsKt;
import io.ktor.utils.p391io.pool.ObjectPool;
import java.nio.ByteBuffer;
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
@DebugMetadata(m151440c = "io.ktor.network.sockets.DatagramSendChannel$send$2$1", m151441f = "DatagramSendChannel.kt", m151442l = {86}, m151443m = "invokeSuspend")
final class DatagramSendChannel$send$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f168540l;

    /* JADX INFO: renamed from: m */
    Object f168541m;

    /* JADX INFO: renamed from: n */
    int f168542n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Datagram f168543o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ DatagramSendChannel f168544p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DatagramSendChannel$send$2$1(Datagram datagram, DatagramSendChannel datagramSendChannel, Continuation continuation) {
        super(2, continuation);
        this.f168543o = datagram;
        this.f168544p = datagramSendChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DatagramSendChannel$send$2$1(this.f168543o, this.f168544p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DatagramSendChannel$send$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        ObjectPool objectPoolM148021b;
        Object obj2;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f168542n;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            objectPoolM148021b = PoolsKt.m148021b();
            Datagram datagram = this.f168543o;
            DatagramSendChannel datagramSendChannel = this.f168544p;
            Object objMo147450E1 = objectPoolM148021b.mo147450E1();
            try {
                ByteBuffer byteBuffer = (ByteBuffer) objMo147450E1;
                DatagramSendChannelKt.m147643f(datagram, byteBuffer);
                if (datagramSendChannel.getChannel().send(byteBuffer, JavaSocketAddressUtilsKt.m147652a(datagram.getAddress())) != 0) {
                    datagramSendChannel.getSocket().mo147576e0(SelectInterest.WRITE, false);
                } else {
                    SocketAddress address = datagram.getAddress();
                    this.f168540l = objectPoolM148021b;
                    this.f168541m = objMo147450E1;
                    this.f168542n = 1;
                    if (datagramSendChannel.m147628h(byteBuffer, address, this) == objF) {
                        return objF;
                    }
                }
                obj2 = objMo147450E1;
            } catch (Throwable th) {
                th = th;
                obj2 = objMo147450E1;
                objectPoolM148021b.mo148996J0(obj2);
                throw th;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj2 = this.f168541m;
            objectPoolM148021b = (ObjectPool) this.f168540l;
            try {
                ResultKt.m150695b(obj);
            } catch (Throwable th2) {
                th = th2;
                objectPoolM148021b.mo148996J0(obj2);
                throw th;
            }
        }
        Unit unit = Unit.f175455a;
        objectPoolM148021b.mo148996J0(obj2);
        return Unit.f175455a;
    }
}
