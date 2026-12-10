package io.ktor.http.cio;

import io.ktor.utils.p391io.ByteReadChannel;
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

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$1", m151441f = "ChunkedTransferEncoding.kt", m151442l = {46}, m151443m = "invokeSuspend")
final class ChunkedTransferEncodingKt$decodeChunked$1 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f168108l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f168109m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ByteReadChannel f168110n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChunkedTransferEncodingKt$decodeChunked$1(ByteReadChannel byteReadChannel, Continuation continuation) {
        super(2, continuation);
        this.f168110n = byteReadChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ChunkedTransferEncodingKt$decodeChunked$1 chunkedTransferEncodingKt$decodeChunked$1 = new ChunkedTransferEncodingKt$decodeChunked$1(this.f168110n, continuation);
        chunkedTransferEncodingKt$decodeChunked$1.f168109m = obj;
        return chunkedTransferEncodingKt$decodeChunked$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(WriterScope writerScope, Continuation continuation) {
        return ((ChunkedTransferEncodingKt$decodeChunked$1) create(writerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f168108l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            WriterScope writerScope = (WriterScope) this.f168109m;
            ByteReadChannel byteReadChannel = this.f168110n;
            ByteWriteChannel byteWriteChannelMo148651y = writerScope.mo148651y();
            this.f168108l = 1;
            if (ChunkedTransferEncodingKt.m147318c(byteReadChannel, byteWriteChannelMo148651y, this) == objF) {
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
