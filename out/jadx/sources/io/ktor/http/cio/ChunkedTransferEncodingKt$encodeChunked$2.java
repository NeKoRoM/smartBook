package io.ktor.http.cio;

import io.ktor.utils.p391io.ByteReadChannel;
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

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/utils/io/ReaderScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.http.cio.ChunkedTransferEncodingKt$encodeChunked$2", m151441f = "ChunkedTransferEncoding.kt", m151442l = {123}, m151443m = "invokeSuspend")
final class ChunkedTransferEncodingKt$encodeChunked$2 extends SuspendLambda implements Function2<ReaderScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f168118l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f168119m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ByteWriteChannel f168120n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChunkedTransferEncodingKt$encodeChunked$2(ByteWriteChannel byteWriteChannel, Continuation continuation) {
        super(2, continuation);
        this.f168120n = byteWriteChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ChunkedTransferEncodingKt$encodeChunked$2 chunkedTransferEncodingKt$encodeChunked$2 = new ChunkedTransferEncodingKt$encodeChunked$2(this.f168120n, continuation);
        chunkedTransferEncodingKt$encodeChunked$2.f168119m = obj;
        return chunkedTransferEncodingKt$encodeChunked$2;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ReaderScope readerScope, Continuation continuation) {
        return ((ChunkedTransferEncodingKt$encodeChunked$2) create(readerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f168118l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ReaderScope readerScope = (ReaderScope) this.f168119m;
            ByteWriteChannel byteWriteChannel = this.f168120n;
            ByteReadChannel byteReadChannelMo148651y = readerScope.mo148651y();
            this.f168118l = 1;
            if (ChunkedTransferEncodingKt.m147319d(byteWriteChannel, byteReadChannelMo148651y, this) == objF) {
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
