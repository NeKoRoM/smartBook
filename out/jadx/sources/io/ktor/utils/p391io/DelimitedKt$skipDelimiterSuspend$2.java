package io.ktor.utils.p391io;

import com.json.C13864o6;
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

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/utils/io/LookAheadSuspendSession;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.DelimitedKt$skipDelimiterSuspend$2", m151441f = "Delimited.kt", m151442l = {C13864o6.f102389f}, m151443m = "invokeSuspend")
final class DelimitedKt$skipDelimiterSuspend$2 extends SuspendLambda implements Function2<LookAheadSuspendSession, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f170051l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f170052m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ByteBuffer f170053n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelimitedKt$skipDelimiterSuspend$2(ByteBuffer byteBuffer, Continuation continuation) {
        super(2, continuation);
        this.f170053n = byteBuffer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DelimitedKt$skipDelimiterSuspend$2 delimitedKt$skipDelimiterSuspend$2 = new DelimitedKt$skipDelimiterSuspend$2(this.f170053n, continuation);
        delimitedKt$skipDelimiterSuspend$2.f170052m = obj;
        return delimitedKt$skipDelimiterSuspend$2;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(LookAheadSuspendSession lookAheadSuspendSession, Continuation continuation) {
        return ((DelimitedKt$skipDelimiterSuspend$2) create(lookAheadSuspendSession, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        LookAheadSuspendSession lookAheadSuspendSession;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f170051l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            LookAheadSuspendSession lookAheadSuspendSession2 = (LookAheadSuspendSession) this.f170052m;
            int iRemaining = this.f170053n.remaining();
            this.f170052m = lookAheadSuspendSession2;
            this.f170051l = 1;
            if (lookAheadSuspendSession2.mo148445b(iRemaining, this) == objF) {
                return objF;
            }
            lookAheadSuspendSession = lookAheadSuspendSession2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lookAheadSuspendSession = (LookAheadSuspendSession) this.f170052m;
            ResultKt.m150695b(obj);
        }
        if (DelimitedKt.m148672k(lookAheadSuspendSession, this.f170053n) == this.f170053n.remaining()) {
            return Unit.f175455a;
        }
        throw new IOException("Broken delimiter occurred");
    }
}
