package io.ktor.http.content;

import io.ktor.util.cio.OutputStreamAdaptersKt;
import io.ktor.utils.p391io.ByteWriteChannel;
import java.io.Closeable;
import java.io.Writer;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.p400io.CloseableKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, m150671d2 = {"<anonymous>", ""}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.http.content.WriterContent$writeTo$2", m151441f = "WriterContent.kt", m151442l = {26}, m151443m = "invokeSuspend")
final class WriterContent$writeTo$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f168354l;

    /* JADX INFO: renamed from: m */
    int f168355m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ByteWriteChannel f168356n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Charset f168357o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ WriterContent f168358p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WriterContent$writeTo$2(ByteWriteChannel byteWriteChannel, Charset charset, WriterContent writerContent, Continuation continuation) {
        super(1, continuation);
        this.f168356n = byteWriteChannel;
        this.f168357o = charset;
        this.f168358p = writerContent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new WriterContent$writeTo$2(this.f168356n, this.f168357o, this.f168358p, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((WriterContent$writeTo$2) create(continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Closeable closeable;
        Throwable th;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f168355m;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Writer writerM148182a = OutputStreamAdaptersKt.m148182a(this.f168356n, this.f168357o);
            try {
                Function2 function2 = this.f168358p.body;
                this.f168354l = writerM148182a;
                this.f168355m = 1;
                if (function2.invoke(writerM148182a, this) == objF) {
                    return objF;
                }
                closeable = writerM148182a;
            } catch (Throwable th2) {
                closeable = writerM148182a;
                th = th2;
                throw th;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            closeable = (Closeable) this.f168354l;
            try {
                ResultKt.m150695b(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    CloseableKt.m151481a(closeable, th);
                    throw th4;
                }
            }
        }
        Unit unit = Unit.f175455a;
        CloseableKt.m151481a(closeable, null);
        return Unit.f175455a;
    }
}
