package io.ktor.http.cio;

import io.ktor.utils.p391io.ByteWriteChannel;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "it", "Ljava/nio/ByteBuffer;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.http.cio.MultipartKt$parsePartBodyImpl$size$1", m151441f = "Multipart.kt", m151442l = {177}, m151443m = "invokeSuspend")
final class MultipartKt$parsePartBodyImpl$size$1 extends SuspendLambda implements Function2<ByteBuffer, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f168223l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f168224m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ByteWriteChannel f168225n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MultipartKt$parsePartBodyImpl$size$1(ByteWriteChannel byteWriteChannel, Continuation continuation) {
        super(2, continuation);
        this.f168225n = byteWriteChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MultipartKt$parsePartBodyImpl$size$1 multipartKt$parsePartBodyImpl$size$1 = new MultipartKt$parsePartBodyImpl$size$1(this.f168225n, continuation);
        multipartKt$parsePartBodyImpl$size$1.f168224m = obj;
        return multipartKt$parsePartBodyImpl$size$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ByteBuffer byteBuffer, Continuation continuation) {
        return ((MultipartKt$parsePartBodyImpl$size$1) create(byteBuffer, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f168223l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ByteBuffer byteBuffer = (ByteBuffer) this.f168224m;
            ByteWriteChannel byteWriteChannel = this.f168225n;
            this.f168223l = 1;
            if (byteWriteChannel.mo148452g(byteBuffer, this) == objF) {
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
