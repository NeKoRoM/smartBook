package io.ktor.client.engine.cio;

import io.ktor.http.cio.ConnectionOptions;
import io.ktor.http.cio.HttpBodyKt;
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

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.engine.cio.UtilsKt$readResponse$2$1$body$httpBodyParser$1", m151441f = "utils.kt", m151442l = {158}, m151443m = "invokeSuspend")
final class UtilsKt$readResponse$2$1$body$httpBodyParser$1 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f166655l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f166656m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ long f166657n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f166658o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ConnectionOptions f166659p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ ByteReadChannel f166660q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UtilsKt$readResponse$2$1$body$httpBodyParser$1(long j3, String str, ConnectionOptions connectionOptions, ByteReadChannel byteReadChannel, Continuation continuation) {
        super(2, continuation);
        this.f166657n = j3;
        this.f166658o = str;
        this.f166659p = connectionOptions;
        this.f166660q = byteReadChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        UtilsKt$readResponse$2$1$body$httpBodyParser$1 utilsKt$readResponse$2$1$body$httpBodyParser$1 = new UtilsKt$readResponse$2$1$body$httpBodyParser$1(this.f166657n, this.f166658o, this.f166659p, this.f166660q, continuation);
        utilsKt$readResponse$2$1$body$httpBodyParser$1.f166656m = obj;
        return utilsKt$readResponse$2$1$body$httpBodyParser$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(WriterScope writerScope, Continuation continuation) {
        return ((UtilsKt$readResponse$2$1$body$httpBodyParser$1) create(writerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f166655l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            WriterScope writerScope = (WriterScope) this.f166656m;
            long j3 = this.f166657n;
            String str = this.f166658o;
            ConnectionOptions connectionOptions = this.f166659p;
            ByteReadChannel byteReadChannel = this.f166660q;
            ByteWriteChannel byteWriteChannelMo148651y = writerScope.mo148651y();
            this.f166655l = 1;
            if (HttpBodyKt.m147343b(j3, str, connectionOptions, byteReadChannel, byteWriteChannelMo148651y, this) == objF) {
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
