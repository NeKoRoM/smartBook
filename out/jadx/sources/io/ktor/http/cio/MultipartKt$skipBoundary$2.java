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

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/utils/io/LookAheadSuspendSession;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.http.cio.MultipartKt$skipBoundary$2", m151441f = "Multipart.kt", m151442l = {204, 215}, m151443m = "invokeSuspend")
final class MultipartKt$skipBoundary$2 extends SuspendLambda implements Function2<LookAheadSuspendSession, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f168235l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f168236m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Ref.BooleanRef f168237n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MultipartKt$skipBoundary$2(Ref.BooleanRef booleanRef, Continuation continuation) {
        super(2, continuation);
        this.f168237n = booleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MultipartKt$skipBoundary$2 multipartKt$skipBoundary$2 = new MultipartKt$skipBoundary$2(this.f168237n, continuation);
        multipartKt$skipBoundary$2.f168236m = obj;
        return multipartKt$skipBoundary$2;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(LookAheadSuspendSession lookAheadSuspendSession, Continuation continuation) {
        return ((MultipartKt$skipBoundary$2) create(lookAheadSuspendSession, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0088  */
    /* JADX WARN: Code duplicated, block: B:35:0x0092  */
    /* JADX WARN: Code duplicated, block: B:37:0x0095  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        LookAheadSuspendSession lookAheadSuspendSession;
        LookAheadSuspendSession lookAheadSuspendSession2;
        ByteBuffer byteBufferMo148443a;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f168235l;
        if (i3 != 0) {
            if (i3 == 1) {
                LookAheadSuspendSession lookAheadSuspendSession3 = (LookAheadSuspendSession) this.f168236m;
                ResultKt.m150695b(obj);
                lookAheadSuspendSession = lookAheadSuspendSession3;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                lookAheadSuspendSession2 = (LookAheadSuspendSession) this.f168236m;
                ResultKt.m150695b(obj);
            }
            byteBufferMo148443a = lookAheadSuspendSession2.mo148443a(1, 1);
            if (byteBufferMo148443a != null) {
                throw new IOException("Failed to pass multipart boundary: unexpected end of stream");
            }
            if (byteBufferMo148443a.get(byteBufferMo148443a.position()) == 45) {
                return Unit.f175455a;
            }
            this.f168237n.f175962b = true;
            lookAheadSuspendSession2.mo148449e(2);
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        lookAheadSuspendSession = (LookAheadSuspendSession) this.f168236m;
        this.f168236m = lookAheadSuspendSession;
        this.f168235l = 1;
        if (lookAheadSuspendSession.mo148445b(1, this) == objF) {
            return objF;
        }
        ByteBuffer byteBufferMo148443a2 = lookAheadSuspendSession.mo148443a(0, 1);
        if (byteBufferMo148443a2 == null) {
            throw new IOException("Failed to pass multipart boundary: unexpected end of stream");
        }
        if (byteBufferMo148443a2.get(byteBufferMo148443a2.position()) != 45) {
            return Unit.f175455a;
        }
        if (byteBufferMo148443a2.remaining() > 1 && byteBufferMo148443a2.get(byteBufferMo148443a2.position() + 1) == 45) {
            this.f168237n.f175962b = true;
            lookAheadSuspendSession.mo148449e(2);
            return Unit.f175455a;
        }
        this.f168236m = lookAheadSuspendSession;
        this.f168235l = 2;
        if (lookAheadSuspendSession.mo148445b(2, this) == objF) {
            return objF;
        }
        lookAheadSuspendSession2 = lookAheadSuspendSession;
        byteBufferMo148443a = lookAheadSuspendSession2.mo148443a(1, 1);
        if (byteBufferMo148443a != null) {
            throw new IOException("Failed to pass multipart boundary: unexpected end of stream");
        }
        if (byteBufferMo148443a.get(byteBufferMo148443a.position()) == 45) {
            return Unit.f175455a;
        }
        this.f168237n.f175962b = true;
        lookAheadSuspendSession2.mo148449e(2);
        return Unit.f175455a;
    }
}
