package io.ktor.client.plugins;

import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ByteReadChannelJVMKt;
import io.ktor.utils.p391io.ByteWriteChannel;
import io.ktor.utils.p391io.WriterScope;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$2$channel$1", m151441f = "DefaultTransform.kt", m151442l = {94}, m151443m = "invokeSuspend")
final class DefaultTransformKt$defaultTransformers$2$channel$1 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f166739l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f166740m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Object f166741n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ HttpResponse f166742o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DefaultTransformKt$defaultTransformers$2$channel$1(Object obj, HttpResponse httpResponse, Continuation continuation) {
        super(2, continuation);
        this.f166741n = obj;
        this.f166742o = httpResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DefaultTransformKt$defaultTransformers$2$channel$1 defaultTransformKt$defaultTransformers$2$channel$1 = new DefaultTransformKt$defaultTransformers$2$channel$1(this.f166741n, this.f166742o, continuation);
        defaultTransformKt$defaultTransformers$2$channel$1.f166740m = obj;
        return defaultTransformKt$defaultTransformers$2$channel$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(WriterScope writerScope, Continuation continuation) {
        return ((DefaultTransformKt$defaultTransformers$2$channel$1) create(writerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f166739l;
        try {
            if (i3 != 0) {
                try {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                } catch (Throwable th) {
                    HttpResponseKt.m146803d(this.f166742o);
                    throw th;
                }
            } else {
                ResultKt.m150695b(obj);
                WriterScope writerScope = (WriterScope) this.f166740m;
                ByteReadChannel byteReadChannel = (ByteReadChannel) this.f166741n;
                ByteWriteChannel byteWriteChannelMo148651y = writerScope.mo148651y();
                this.f166739l = 1;
                if (ByteReadChannelJVMKt.m148610c(byteReadChannel, byteWriteChannelMo148651y, Long.MAX_VALUE, this) == objF) {
                    return objF;
                }
            }
            HttpResponseKt.m146803d(this.f166742o);
            return Unit.f175455a;
        } catch (CancellationException e3) {
            CoroutineScopeKt.m158410d(this.f166742o, e3);
            throw e3;
        } catch (Throwable th2) {
            CoroutineScopeKt.m158409c(this.f166742o, "Receive failed", th2);
            throw th2;
        }
    }
}
