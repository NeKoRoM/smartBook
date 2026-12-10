package io.ktor.http.cio;

import io.ktor.utils.p391io.core.BytePacketBuilder;
import io.ktor.utils.p391io.core.OutputArraysJVMKt;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "it", "Ljava/nio/ByteBuffer;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.http.cio.MultipartKt$parsePreambleImpl$2", m151441f = "Multipart.kt", m151442l = {}, m151443m = "invokeSuspend")
final class MultipartKt$parsePreambleImpl$2 extends SuspendLambda implements Function2<ByteBuffer, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f168229l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f168230m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BytePacketBuilder f168231n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MultipartKt$parsePreambleImpl$2(BytePacketBuilder bytePacketBuilder, Continuation continuation) {
        super(2, continuation);
        this.f168231n = bytePacketBuilder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MultipartKt$parsePreambleImpl$2 multipartKt$parsePreambleImpl$2 = new MultipartKt$parsePreambleImpl$2(this.f168231n, continuation);
        multipartKt$parsePreambleImpl$2.f168230m = obj;
        return multipartKt$parsePreambleImpl$2;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ByteBuffer byteBuffer, Continuation continuation) {
        return ((MultipartKt$parsePreambleImpl$2) create(byteBuffer, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f168229l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        OutputArraysJVMKt.m148940a(this.f168231n, (ByteBuffer) this.f168230m);
        return Unit.f175455a;
    }
}
