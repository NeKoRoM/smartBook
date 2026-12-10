package io.ktor.client.engine.cio;

import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ByteReadChannelJVMKt;
import io.ktor.utils.p391io.ByteWriteChannel;
import io.ktor.utils.p391io.ReaderScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/utils/io/ReaderScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.engine.cio.UtilsKt$withoutClosePropagation$2", m151441f = "utils.kt", m151442l = {243}, m151443m = "invokeSuspend")
final class UtilsKt$withoutClosePropagation$2 extends SuspendLambda implements Function2<ReaderScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f166668l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f166669m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ByteWriteChannel f166670n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UtilsKt$withoutClosePropagation$2(ByteWriteChannel byteWriteChannel, Continuation continuation) {
        super(2, continuation);
        this.f166670n = byteWriteChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        UtilsKt$withoutClosePropagation$2 utilsKt$withoutClosePropagation$2 = new UtilsKt$withoutClosePropagation$2(this.f166670n, continuation);
        utilsKt$withoutClosePropagation$2.f166669m = obj;
        return utilsKt$withoutClosePropagation$2;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ReaderScope readerScope, Continuation continuation) {
        return ((UtilsKt$withoutClosePropagation$2) create(readerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f166668l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ByteReadChannel byteReadChannelMo148651y = ((ReaderScope) this.f166669m).mo148651y();
            ByteWriteChannel byteWriteChannel = this.f166670n;
            this.f166668l = 1;
            if (ByteReadChannelJVMKt.m148610c(byteReadChannelMo148651y, byteWriteChannel, Long.MAX_VALUE, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        this.f166670n.flush();
        return Unit.f175455a;
    }
}
