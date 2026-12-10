package io.ktor.utils.p391io;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.utils.p391io.internal.UtilsKt;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a'\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\n\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0082@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\t\u001a/\u0010\f\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0004H\u0082@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u000f\u001a\u00020\u0004*\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0011\u001a\u00020\u0004*\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001b\u0010\u0013\u001a\u00020\u0004*\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0013\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, m150671d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "Ljava/nio/ByteBuffer;", "delimiter", "dst", "", "e", "(Lio/ktor/utils/io/ByteReadChannel;Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "g", "(Lio/ktor/utils/io/ByteReadChannel;Ljava/nio/ByteBuffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "copied0", "f", "(Lio/ktor/utils/io/ByteReadChannel;Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/LookAheadSession;", "j", "(Lio/ktor/utils/io/LookAheadSession;Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;)I", CampaignEx.JSON_KEY_AD_K, "(Lio/ktor/utils/io/LookAheadSession;Ljava/nio/ByteBuffer;)I", "i", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class DelimitedKt {
    /* JADX INFO: renamed from: e */
    public static final Object m148666e(ByteReadChannel byteReadChannel, final ByteBuffer byteBuffer, final ByteBuffer byteBuffer2, Continuation continuation) {
        int i3;
        if (!byteBuffer.hasRemaining()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (byteBuffer == byteBuffer2) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        byteReadChannel.mo148476y(new Function1<LookAheadSession, Unit>() { // from class: io.ktor.utils.io.DelimitedKt$readUntilDelimiter$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m148673b(LookAheadSession lookAhead) {
                Intrinsics.m151744j(lookAhead, "$this$lookAhead");
                do {
                    int iM148671j = DelimitedKt.m148671j(lookAhead, byteBuffer, byteBuffer2);
                    if (iM148671j == 0) {
                        return;
                    }
                    if (iM148671j < 0) {
                        booleanRef.f175962b = true;
                        iM148671j = -iM148671j;
                    }
                    intRef.f175967b += iM148671j;
                    if (!byteBuffer2.hasRemaining()) {
                        return;
                    }
                } while (!booleanRef.f175962b);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m148673b((LookAheadSession) obj);
                return Unit.f175455a;
            }
        });
        if (intRef.f175967b == 0 && byteReadChannel.mo148439U()) {
            i3 = -1;
        } else {
            if (byteBuffer2.hasRemaining() && !booleanRef.f175962b) {
                return m148667f(byteReadChannel, byteBuffer, byteBuffer2, intRef.f175967b, continuation);
            }
            i3 = intRef.f175967b;
        }
        return Boxing.m151437e(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX INFO: renamed from: f */
    public static final Object m148667f(ByteReadChannel byteReadChannel, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i3, Continuation continuation) {
        DelimitedKt$readUntilDelimiterSuspend$1 delimitedKt$readUntilDelimiterSuspend$1;
        ByteReadChannel byteReadChannel2;
        ByteBuffer byteBuffer3;
        Ref.BooleanRef booleanRef;
        int iIntValue;
        int i4;
        if (continuation instanceof DelimitedKt$readUntilDelimiterSuspend$1) {
            delimitedKt$readUntilDelimiterSuspend$1 = (DelimitedKt$readUntilDelimiterSuspend$1) continuation;
            int i5 = delimitedKt$readUntilDelimiterSuspend$1.f170040q;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                delimitedKt$readUntilDelimiterSuspend$1.f170040q = i5 - Integer.MIN_VALUE;
            } else {
                delimitedKt$readUntilDelimiterSuspend$1 = new DelimitedKt$readUntilDelimiterSuspend$1(continuation);
            }
        } else {
            delimitedKt$readUntilDelimiterSuspend$1 = new DelimitedKt$readUntilDelimiterSuspend$1(continuation);
        }
        DelimitedKt$readUntilDelimiterSuspend$1 delimitedKt$readUntilDelimiterSuspend$2 = delimitedKt$readUntilDelimiterSuspend$1;
        Object objMo148469s = delimitedKt$readUntilDelimiterSuspend$2.f170039p;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = delimitedKt$readUntilDelimiterSuspend$2.f170040q;
        if (i6 != 0) {
            if (i6 == 1) {
                booleanRef = (Ref.BooleanRef) delimitedKt$readUntilDelimiterSuspend$2.f170037n;
                byteBuffer3 = (ByteBuffer) delimitedKt$readUntilDelimiterSuspend$2.f170036m;
                byteReadChannel2 = (ByteReadChannel) delimitedKt$readUntilDelimiterSuspend$2.f170035l;
                ResultKt.m150695b(objMo148469s);
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i4 = delimitedKt$readUntilDelimiterSuspend$2.f170038o;
                ResultKt.m150695b(objMo148469s);
            }
            iIntValue = RangesKt.m151903d(((Number) objMo148469s).intValue(), 0) + i4;
            return Boxing.m151437e(iIntValue);
        }
        ResultKt.m150695b(objMo148469s);
        if (byteBuffer == byteBuffer2) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i3 < 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        DelimitedKt$readUntilDelimiterSuspend$copied$1 delimitedKt$readUntilDelimiterSuspend$copied$1 = new DelimitedKt$readUntilDelimiterSuspend$copied$1(i3, byteBuffer, byteBuffer2, booleanRef2, byteReadChannel, null);
        delimitedKt$readUntilDelimiterSuspend$2.f170035l = byteReadChannel;
        delimitedKt$readUntilDelimiterSuspend$2.f170036m = byteBuffer2;
        delimitedKt$readUntilDelimiterSuspend$2.f170037n = booleanRef2;
        delimitedKt$readUntilDelimiterSuspend$2.f170040q = 1;
        objMo148469s = byteReadChannel.mo148469s(delimitedKt$readUntilDelimiterSuspend$copied$1, delimitedKt$readUntilDelimiterSuspend$2);
        if (objMo148469s == objF) {
            return objF;
        }
        byteReadChannel2 = byteReadChannel;
        byteBuffer3 = byteBuffer2;
        booleanRef = booleanRef2;
        iIntValue = ((Number) objMo148469s).intValue();
        if (iIntValue > 0 && byteReadChannel2.mo148464o() && !booleanRef.f175962b) {
            delimitedKt$readUntilDelimiterSuspend$2.f170035l = null;
            delimitedKt$readUntilDelimiterSuspend$2.f170036m = null;
            delimitedKt$readUntilDelimiterSuspend$2.f170037n = null;
            delimitedKt$readUntilDelimiterSuspend$2.f170038o = iIntValue;
            delimitedKt$readUntilDelimiterSuspend$2.f170040q = 2;
            Object objMo148477z = byteReadChannel2.mo148477z(byteBuffer3, delimitedKt$readUntilDelimiterSuspend$2);
            if (objMo148477z == objF) {
                return objF;
            }
            i4 = iIntValue;
            objMo148469s = objMo148477z;
            iIntValue = RangesKt.m151903d(((Number) objMo148469s).intValue(), 0) + i4;
        } else if (iIntValue == 0 && byteReadChannel2.mo148439U()) {
            iIntValue = -1;
        }
        return Boxing.m151437e(iIntValue);
    }

    /* JADX INFO: renamed from: g */
    public static final Object m148668g(ByteReadChannel byteReadChannel, final ByteBuffer byteBuffer, Continuation continuation) {
        Object objM148669h;
        if (!byteBuffer.hasRemaining()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        byteReadChannel.mo148476y(new Function1<LookAheadSession, Unit>() { // from class: io.ktor.utils.io.DelimitedKt$skipDelimiter$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m148675b(LookAheadSession lookAhead) {
                Intrinsics.m151744j(lookAhead, "$this$lookAhead");
                booleanRef.f175962b = DelimitedKt.m148672k(lookAhead, byteBuffer) == byteBuffer.remaining();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m148675b((LookAheadSession) obj);
                return Unit.f175455a;
            }
        });
        return (booleanRef.f175962b || (objM148669h = m148669h(byteReadChannel, byteBuffer, continuation)) != IntrinsicsKt.m151432f()) ? Unit.f175455a : objM148669h;
    }

    /* JADX INFO: renamed from: h */
    private static final Object m148669h(ByteReadChannel byteReadChannel, ByteBuffer byteBuffer, Continuation continuation) {
        Object objMo148469s = byteReadChannel.mo148469s(new DelimitedKt$skipDelimiterSuspend$2(byteBuffer, null), continuation);
        return objMo148469s == IntrinsicsKt.m151432f() ? objMo148469s : Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final int m148670i(LookAheadSession lookAheadSession, ByteBuffer byteBuffer) {
        ByteBuffer byteBufferMo148443a = lookAheadSession.mo148443a(0, 1);
        if (byteBufferMo148443a == null) {
            return 0;
        }
        int iM149118b = UtilsKt.m149118b(byteBufferMo148443a, byteBuffer);
        if (iM149118b != 0) {
            return -1;
        }
        int iMin = Math.min(byteBufferMo148443a.remaining() - iM149118b, byteBuffer.remaining());
        int iRemaining = byteBuffer.remaining() - iMin;
        if (iRemaining > 0) {
            ByteBuffer byteBufferMo148443a2 = lookAheadSession.mo148443a(iM149118b + iMin, iRemaining);
            if (byteBufferMo148443a2 == null) {
                return iMin;
            }
            if (!UtilsKt.m149122f(byteBufferMo148443a2, byteBuffer, iMin)) {
                return -1;
            }
        }
        return byteBuffer.remaining();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final int m148671j(LookAheadSession lookAheadSession, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        int iM149120d;
        boolean z2 = false;
        ByteBuffer byteBufferMo148443a = lookAheadSession.mo148443a(0, 1);
        if (byteBufferMo148443a == null) {
            return 0;
        }
        int iM149118b = UtilsKt.m149118b(byteBufferMo148443a, byteBuffer);
        if (iM149118b != -1) {
            int iMin = Math.min(byteBufferMo148443a.remaining() - iM149118b, byteBuffer.remaining());
            int iRemaining = byteBuffer.remaining() - iMin;
            if (iRemaining == 0) {
                iM149120d = UtilsKt.m149121e(byteBuffer2, byteBufferMo148443a, byteBufferMo148443a.position() + iM149118b);
            } else {
                ByteBuffer remembered = byteBufferMo148443a.duplicate();
                ByteBuffer byteBufferMo148443a2 = lookAheadSession.mo148443a(iM149118b + iMin, 1);
                if (byteBufferMo148443a2 == null) {
                    Intrinsics.m151743i(remembered, "remembered");
                    iM149120d = UtilsKt.m149121e(byteBuffer2, remembered, remembered.position() + iM149118b);
                } else if (!UtilsKt.m149122f(byteBufferMo148443a2, byteBuffer, iMin)) {
                    Intrinsics.m151743i(remembered, "remembered");
                    iM149120d = UtilsKt.m149121e(byteBuffer2, remembered, remembered.position() + iM149118b + 1);
                } else if (byteBufferMo148443a2.remaining() >= iRemaining) {
                    Intrinsics.m151743i(remembered, "remembered");
                    iM149120d = UtilsKt.m149121e(byteBuffer2, remembered, remembered.position() + iM149118b);
                } else {
                    Intrinsics.m151743i(remembered, "remembered");
                    iM149120d = UtilsKt.m149121e(byteBuffer2, remembered, remembered.position() + iM149118b);
                }
            }
            z2 = true;
        } else {
            iM149120d = UtilsKt.m149120d(byteBuffer2, byteBufferMo148443a, 0, 2, null);
        }
        lookAheadSession.mo148449e(iM149120d);
        return z2 ? -iM149120d : iM149120d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final int m148672k(LookAheadSession lookAheadSession, ByteBuffer byteBuffer) throws IOException {
        int iM148670i = m148670i(lookAheadSession, byteBuffer);
        if (iM148670i == -1) {
            throw new IOException("Failed to skip delimiter: actual bytes differ from delimiter bytes");
        }
        if (iM148670i < byteBuffer.remaining()) {
            return iM148670i;
        }
        lookAheadSession.mo148449e(byteBuffer.remaining());
        return byteBuffer.remaining();
    }
}
