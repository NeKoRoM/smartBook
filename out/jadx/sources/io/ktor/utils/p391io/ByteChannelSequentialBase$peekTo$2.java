package io.ktor.utils.p391io;

import io.ktor.utils.p391io.bits.Memory;
import io.ktor.utils.p391io.core.internal.ChunkBuffer;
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
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/utils/io/SuspendableReadSession;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialBase$peekTo$2", m151441f = "ByteChannelSequential.kt", m151442l = {814}, m151443m = "invokeSuspend")
final class ByteChannelSequentialBase$peekTo$2 extends SuspendLambda implements Function2<SuspendableReadSession, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f169756l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f169757m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ long f169758n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ long f169759o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Ref.LongRef f169760p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ long f169761q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ ByteBuffer f169762r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ long f169763s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$peekTo$2(long j3, long j4, Ref.LongRef longRef, long j5, ByteBuffer byteBuffer, long j6, Continuation continuation) {
        super(2, continuation);
        this.f169758n = j3;
        this.f169759o = j4;
        this.f169760p = longRef;
        this.f169761q = j5;
        this.f169762r = byteBuffer;
        this.f169763s = j6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ByteChannelSequentialBase$peekTo$2 byteChannelSequentialBase$peekTo$2 = new ByteChannelSequentialBase$peekTo$2(this.f169758n, this.f169759o, this.f169760p, this.f169761q, this.f169762r, this.f169763s, continuation);
        byteChannelSequentialBase$peekTo$2.f169757m = obj;
        return byteChannelSequentialBase$peekTo$2;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(SuspendableReadSession suspendableReadSession, Continuation continuation) {
        return ((ByteChannelSequentialBase$peekTo$2) create(suspendableReadSession, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SuspendableReadSession suspendableReadSession;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f169756l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            SuspendableReadSession suspendableReadSession2 = (SuspendableReadSession) this.f169757m;
            int i4 = (int) RangesKt.m151908i(this.f169758n + this.f169759o, 4088L);
            this.f169757m = suspendableReadSession2;
            this.f169756l = 1;
            if (suspendableReadSession2.mo148576b(i4, this) == objF) {
                return objF;
            }
            suspendableReadSession = suspendableReadSession2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            suspendableReadSession = (SuspendableReadSession) this.f169757m;
            ResultKt.m150695b(obj);
        }
        ChunkBuffer chunkBufferMo148575a = suspendableReadSession.mo148575a(1);
        if (chunkBufferMo148575a == null) {
            chunkBufferMo148575a = ChunkBuffer.INSTANCE.m148993a();
        }
        if (chunkBufferMo148575a.getWritePosition() - chunkBufferMo148575a.getReadPosition() > this.f169759o) {
            this.f169760p.f175968b = Math.min(((long) (chunkBufferMo148575a.getWritePosition() - chunkBufferMo148575a.getReadPosition())) - this.f169759o, Math.min(this.f169761q, ((long) this.f169762r.limit()) - this.f169763s));
            Memory.m148713e(chunkBufferMo148575a.getMemory(), this.f169762r, this.f169759o, this.f169760p.f175968b, this.f169763s);
        }
        return Unit.f175455a;
    }
}
