package io.ktor.network.tls;

import io.ktor.utils.p391io.ByteWriteChannel;
import io.ktor.utils.p391io.WriterScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.tls.TLSSocket$attachForReading$1", m151441f = "TLSClientSessionJvm.kt", m151442l = {42}, m151443m = "invokeSuspend")
final class TLSSocket$attachForReading$1 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f168937l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f168938m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ TLSSocket f168939n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TLSSocket$attachForReading$1(TLSSocket tLSSocket, Continuation continuation) {
        super(2, continuation);
        this.f168939n = tLSSocket;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TLSSocket$attachForReading$1 tLSSocket$attachForReading$1 = new TLSSocket$attachForReading$1(this.f168939n, continuation);
        tLSSocket$attachForReading$1.f168938m = obj;
        return tLSSocket$attachForReading$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(WriterScope writerScope, Continuation continuation) {
        return ((TLSSocket$attachForReading$1) create(writerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f168937l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            WriterScope writerScope = (WriterScope) this.f168938m;
            TLSSocket tLSSocket = this.f168939n;
            ByteWriteChannel byteWriteChannelMo148651y = writerScope.mo148651y();
            this.f168937l = 1;
            if (tLSSocket.m147949g(byteWriteChannelMo148651y, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
