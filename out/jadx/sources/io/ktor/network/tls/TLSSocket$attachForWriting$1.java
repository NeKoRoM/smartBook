package io.ktor.network.tls;

import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ReaderScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/utils/io/ReaderScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.tls.TLSSocket$attachForWriting$1", m151441f = "TLSClientSessionJvm.kt", m151442l = {47}, m151443m = "invokeSuspend")
final class TLSSocket$attachForWriting$1 extends SuspendLambda implements Function2<ReaderScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f168940l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f168941m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ TLSSocket f168942n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TLSSocket$attachForWriting$1(TLSSocket tLSSocket, Continuation continuation) {
        super(2, continuation);
        this.f168942n = tLSSocket;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TLSSocket$attachForWriting$1 tLSSocket$attachForWriting$1 = new TLSSocket$attachForWriting$1(this.f168942n, continuation);
        tLSSocket$attachForWriting$1.f168941m = obj;
        return tLSSocket$attachForWriting$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ReaderScope readerScope, Continuation continuation) {
        return ((TLSSocket$attachForWriting$1) create(readerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f168940l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ReaderScope readerScope = (ReaderScope) this.f168941m;
            TLSSocket tLSSocket = this.f168942n;
            ByteReadChannel byteReadChannelMo148651y = readerScope.mo148651y();
            this.f168940l = 1;
            if (tLSSocket.m147950i(byteReadChannelMo148651y, this) == objF) {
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
