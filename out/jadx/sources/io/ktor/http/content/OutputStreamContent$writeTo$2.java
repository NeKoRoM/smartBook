package io.ktor.http.content;

import com.google.api.Service;
import io.ktor.utils.p391io.ByteWriteChannel;
import io.ktor.utils.p391io.jvm.javaio.BlockingKt;
import java.io.Closeable;
import java.io.OutputStream;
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

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, m150671d2 = {"<anonymous>", ""}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.http.content.OutputStreamContent$writeTo$2", m151441f = "OutputStreamContent.kt", m151442l = {Service.MONITORING_FIELD_NUMBER}, m151443m = "invokeSuspend")
final class OutputStreamContent$writeTo$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f168324l;

    /* JADX INFO: renamed from: m */
    int f168325m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ByteWriteChannel f168326n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ OutputStreamContent f168327o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OutputStreamContent$writeTo$2(ByteWriteChannel byteWriteChannel, OutputStreamContent outputStreamContent, Continuation continuation) {
        super(1, continuation);
        this.f168326n = byteWriteChannel;
        this.f168327o = outputStreamContent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new OutputStreamContent$writeTo$2(this.f168326n, this.f168327o, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((OutputStreamContent$writeTo$2) create(continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Closeable closeable;
        Throwable th;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f168325m;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            OutputStream outputStreamM149151g = BlockingKt.m149151g(this.f168326n, null, 1, null);
            try {
                Function2 function2 = this.f168327o.body;
                this.f168324l = outputStreamM149151g;
                this.f168325m = 1;
                if (function2.invoke(outputStreamM149151g, this) == objF) {
                    return objF;
                }
                closeable = outputStreamM149151g;
            } catch (Throwable th2) {
                closeable = outputStreamM149151g;
                th = th2;
                throw th;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            closeable = (Closeable) this.f168324l;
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
