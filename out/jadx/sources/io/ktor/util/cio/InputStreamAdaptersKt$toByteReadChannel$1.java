package io.ktor.util.cio;

import com.google.protobuf.DescriptorProtos;
import io.ktor.utils.p391io.ByteWriteChannel;
import io.ktor.utils.p391io.WriterScope;
import io.ktor.utils.p391io.pool.ObjectPool;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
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
@DebugMetadata(m151440c = "io.ktor.util.cio.InputStreamAdaptersKt$toByteReadChannel$1", m151441f = "InputStreamAdapters.kt", m151442l = {DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER}, m151443m = "invokeSuspend")
final class InputStreamAdaptersKt$toByteReadChannel$1 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f169272l;

    /* JADX INFO: renamed from: m */
    int f169273m;

    /* JADX INFO: renamed from: n */
    private /* synthetic */ Object f169274n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ObjectPool f169275o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ InputStream f169276p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InputStreamAdaptersKt$toByteReadChannel$1(ObjectPool objectPool, InputStream inputStream, Continuation continuation) {
        super(2, continuation);
        this.f169275o = objectPool;
        this.f169276p = inputStream;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        InputStreamAdaptersKt$toByteReadChannel$1 inputStreamAdaptersKt$toByteReadChannel$1 = new InputStreamAdaptersKt$toByteReadChannel$1(this.f169275o, this.f169276p, continuation);
        inputStreamAdaptersKt$toByteReadChannel$1.f169274n = obj;
        return inputStreamAdaptersKt$toByteReadChannel$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(WriterScope writerScope, Continuation continuation) {
        return ((InputStreamAdaptersKt$toByteReadChannel$1) create(writerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        ByteBuffer byteBuffer;
        WriterScope writerScope;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f169273m;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            WriterScope writerScope2 = (WriterScope) this.f169274n;
            byteBuffer = (ByteBuffer) this.f169275o.mo147450E1();
            writerScope = writerScope2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteBuffer = (ByteBuffer) this.f169272l;
            writerScope = (WriterScope) this.f169274n;
            try {
                ResultKt.m150695b(obj);
            } catch (Throwable th) {
                try {
                    writerScope.mo148651y().mo148451f(th);
                } finally {
                    this.f169275o.mo148996J0(byteBuffer);
                    this.f169276p.close();
                }
            }
        }
        while (true) {
            byteBuffer.clear();
            int i4 = this.f169276p.read(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            if (i4 < 0) {
                return Unit.f175455a;
            }
            if (i4 != 0) {
                byteBuffer.position(byteBuffer.position() + i4);
                byteBuffer.flip();
                ByteWriteChannel byteWriteChannelMo148651y = writerScope.mo148651y();
                this.f169274n = writerScope;
                this.f169272l = byteBuffer;
                this.f169273m = 1;
                if (byteWriteChannelMo148651y.mo148452g(byteBuffer, this) == objF) {
                    return objF;
                }
            }
        }
    }
}
