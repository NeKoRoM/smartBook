package io.ktor.utils.p391io;

import io.ktor.utils.p391io.internal.ReadSessionImpl;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/utils/io/LookAheadSuspendSession;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel$readSuspendableSession$2", m151441f = "ByteBufferChannel.kt", m151442l = {1625}, m151443m = "invokeSuspend")
final class ByteBufferChannel$readSuspendableSession$2 extends SuspendLambda implements Function2<LookAheadSuspendSession, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f169582l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Function2 f169583m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ByteBufferChannel f169584n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$readSuspendableSession$2(Function2 function2, ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(2, continuation);
        this.f169583m = function2;
        this.f169584n = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ByteBufferChannel$readSuspendableSession$2(this.f169583m, this.f169584n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(LookAheadSuspendSession lookAheadSuspendSession, Continuation continuation) {
        return ((ByteBufferChannel$readSuspendableSession$2) create(lookAheadSuspendSession, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f169582l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Function2 function2 = this.f169583m;
                ReadSessionImpl readSessionImpl = this.f169584n.readSession;
                this.f169582l = 1;
                if (function2.invoke(readSessionImpl, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            this.f169584n.readSession.m149068c();
            return Unit.f175455a;
        } catch (Throwable th) {
            this.f169584n.readSession.m149068c();
            throw th;
        }
    }
}
