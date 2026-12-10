package io.ktor.http.cio;

import io.ktor.utils.p391io.LookAheadSuspendSession;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/utils/io/LookAheadSuspendSession;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.http.cio.MultipartKt$trySkipDelimiterSuspend$2", m151441f = "Multipart.kt", m151442l = {576, 576}, m151443m = "invokeSuspend")
final class MultipartKt$trySkipDelimiterSuspend$2 extends SuspendLambda implements Function2<LookAheadSuspendSession, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f168243l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f168244m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ByteBuffer f168245n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Ref.BooleanRef f168246o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MultipartKt$trySkipDelimiterSuspend$2(ByteBuffer byteBuffer, Ref.BooleanRef booleanRef, Continuation continuation) {
        super(2, continuation);
        this.f168245n = byteBuffer;
        this.f168246o = booleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MultipartKt$trySkipDelimiterSuspend$2 multipartKt$trySkipDelimiterSuspend$2 = new MultipartKt$trySkipDelimiterSuspend$2(this.f168245n, this.f168246o, continuation);
        multipartKt$trySkipDelimiterSuspend$2.f168244m = obj;
        return multipartKt$trySkipDelimiterSuspend$2;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(LookAheadSuspendSession lookAheadSuspendSession, Continuation continuation) {
        return ((MultipartKt$trySkipDelimiterSuspend$2) create(lookAheadSuspendSession, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0065  */
    /* JADX WARN: Code duplicated, block: B:27:0x0074  */
    /* JADX WARN: Code duplicated, block: B:29:0x0077  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        LookAheadSuspendSession lookAheadSuspendSession;
        LookAheadSuspendSession lookAheadSuspendSession2;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f168243l;
        if (i3 != 0) {
            if (i3 == 1) {
                lookAheadSuspendSession = (LookAheadSuspendSession) this.f168244m;
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                lookAheadSuspendSession2 = (LookAheadSuspendSession) this.f168244m;
                ResultKt.m150695b(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                this.f168246o.f175962b = false;
                return Unit.f175455a;
            }
            lookAheadSuspendSession = lookAheadSuspendSession2;
            if (MultipartKt.m147406u(lookAheadSuspendSession, this.f168245n) == this.f168245n.remaining()) {
                return Unit.f175455a;
            }
            throw new IOException("Broken delimiter occurred");
        }
        ResultKt.m150695b(obj);
        LookAheadSuspendSession lookAheadSuspendSession3 = (LookAheadSuspendSession) this.f168244m;
        int iRemaining = this.f168245n.remaining();
        this.f168244m = lookAheadSuspendSession3;
        this.f168243l = 1;
        Object objMo148445b = lookAheadSuspendSession3.mo148445b(iRemaining, this);
        if (objMo148445b == objF) {
            return objF;
        }
        lookAheadSuspendSession = lookAheadSuspendSession3;
        obj = objMo148445b;
        if (!((Boolean) obj).booleanValue()) {
            this.f168244m = lookAheadSuspendSession;
            this.f168243l = 2;
            obj = lookAheadSuspendSession.mo148445b(1, this);
            if (obj == objF) {
                return objF;
            }
            lookAheadSuspendSession2 = lookAheadSuspendSession;
            if (!((Boolean) obj).booleanValue()) {
                this.f168246o.f175962b = false;
                return Unit.f175455a;
            }
            lookAheadSuspendSession = lookAheadSuspendSession2;
        }
        if (MultipartKt.m147406u(lookAheadSuspendSession, this.f168245n) == this.f168245n.remaining()) {
            return Unit.f175455a;
        }
        throw new IOException("Broken delimiter occurred");
    }
}
