package io.ktor.utils.p391io;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.utils.p391io.bits.Memory;
import io.ktor.utils.p391io.core.ByteBuffersKt;
import io.ktor.utils.p391io.core.BytePacketBuilder;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.OutputArraysJVMKt;
import io.ktor.utils.p391io.core.StringsKt;
import io.ktor.utils.p391io.core.internal.ChunkBuffer;
import java.io.EOFException;
import java.nio.ByteBuffer;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u00010J\u001b\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0082@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0002H\u0082@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u0006J#\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0004H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\nJ\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0006J\u001b\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0006J\u001b\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0006J.\u0010\u001d\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00182\u0017\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00028\u00000\u0019¢\u0006\u0002\b\u001bH\u0017¢\u0006\u0004\b\u001d\u0010\u001eJB\u0010#\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00182'\u0010\u001c\u001a#\b\u0001\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000!\u0012\u0006\u0012\u0004\u0018\u00010\"0\u001f¢\u0006\u0002\b\u001bH\u0097@ø\u0001\u0000¢\u0006\u0004\b#\u0010$J/\u0010'\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00042\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0019H\u0096@ø\u0001\u0000¢\u0006\u0004\b'\u0010(J/\u0010*\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00042\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0019H\u0096@ø\u0001\u0000¢\u0006\u0004\b*\u0010(J'\u0010,\u001a\u00020\u00072\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020+0\u0019H\u0096@ø\u0001\u0000¢\u0006\u0004\b,\u0010-R\u0018\u0010.\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/\u0082\u0002\u0004\n\u0002\b\u0019¨\u00061"}, m150671d2 = {"Lio/ktor/utils/io/ByteChannelSequentialJVM;", "Lio/ktor/utils/io/ByteChannelSequentialBase;", "Ljava/nio/ByteBuffer;", "src", "", "U1", "(Ljava/nio/ByteBuffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "V1", "S1", "(Ljava/nio/ByteBuffer;)I", "dst", "P1", "rc0", "Q1", "(Ljava/nio/ByteBuffer;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "R1", "Lkotlinx/coroutines/Job;", "job", "L", "(Lkotlinx/coroutines/Job;)V", "T1", "g", "z", "R", "Lkotlin/Function1;", "Lio/ktor/utils/io/LookAheadSession;", "Lkotlin/ExtensionFunctionType;", "visitor", "y", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lio/ktor/utils/io/LookAheadSuspendSession;", "Lkotlin/coroutines/Continuation;", "", "s", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "min", "consumer", "N", "(ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "block", "j", "", CampaignEx.JSON_KEY_AD_K, "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "attachedJob", "Lkotlinx/coroutines/Job;", "Session", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ByteChannelSequentialJVM extends ByteChannelSequentialBase {

    @Nullable
    private volatile Job attachedJob;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, m150671d2 = {"Lio/ktor/utils/io/ByteChannelSequentialJVM$Session;", "Lio/ktor/utils/io/LookAheadSuspendSession;", "Lio/ktor/utils/io/ByteChannelSequentialJVM;", "channel", "<init>", "(Lio/ktor/utils/io/ByteChannelSequentialJVM;)V", "", C13832nb.f102296q, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "e", "(I)V", "skip", "atLeast", "Ljava/nio/ByteBuffer;", "a", "(II)Ljava/nio/ByteBuffer;", "Lio/ktor/utils/io/ByteChannelSequentialJVM;", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    private static final class Session implements LookAheadSuspendSession {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final ByteChannelSequentialJVM channel;

        public Session(ByteChannelSequentialJVM channel) {
            Intrinsics.m151744j(channel, "channel");
            this.channel = channel;
        }

        @Override // io.ktor.utils.p391io.LookAheadSession
        /* JADX INFO: renamed from: a */
        public ByteBuffer mo148443a(int skip, int atLeast) throws Throwable {
            Throwable thMo148463n = this.channel.mo148463n();
            if (thMo148463n != null) {
                throw thMo148463n;
            }
            if (this.channel.mo148439U()) {
                return null;
            }
            if (this.channel.getReadable().m148892w()) {
                this.channel.m148572K0();
            }
            ChunkBuffer chunkBufferM148894x = this.channel.getReadable().m148894x();
            if (chunkBufferM148894x.getWritePosition() - chunkBufferM148894x.getReadPosition() < atLeast + skip) {
                return null;
            }
            ByteBuffer byteBufferSlice = chunkBufferM148894x.getMemory().slice();
            byteBufferSlice.position(chunkBufferM148894x.getReadPosition() + skip);
            byteBufferSlice.limit(chunkBufferM148894x.getWritePosition());
            return byteBufferSlice;
        }

        @Override // io.ktor.utils.p391io.LookAheadSuspendSession
        /* JADX INFO: renamed from: b */
        public Object mo148445b(int i3, Continuation continuation) throws Throwable {
            Throwable thMo148463n = this.channel.mo148463n();
            if (thMo148463n == null) {
                return this.channel.mo148576b(i3, continuation);
            }
            throw thMo148463n;
        }

        @Override // io.ktor.utils.p391io.LookAheadSession
        /* JADX INFO: renamed from: e */
        public void mo148449e(int n2) throws Throwable {
            Throwable thMo148463n = this.channel.mo148463n();
            if (thMo148463n != null) {
                throw thMo148463n;
            }
            this.channel.mo148577e(n2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: P1 */
    public final Object m148598P1(ByteBuffer byteBuffer, Continuation continuation) throws Throwable {
        ByteChannelSequentialJVM$readAvailableSuspend$1 byteChannelSequentialJVM$readAvailableSuspend$1;
        ByteChannelSequentialJVM byteChannelSequentialJVM;
        if (continuation instanceof ByteChannelSequentialJVM$readAvailableSuspend$1) {
            byteChannelSequentialJVM$readAvailableSuspend$1 = (ByteChannelSequentialJVM$readAvailableSuspend$1) continuation;
            int i3 = byteChannelSequentialJVM$readAvailableSuspend$1.f169927p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialJVM$readAvailableSuspend$1.f169927p = i3 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialJVM$readAvailableSuspend$1 = new ByteChannelSequentialJVM$readAvailableSuspend$1(this, continuation);
            }
        } else {
            byteChannelSequentialJVM$readAvailableSuspend$1 = new ByteChannelSequentialJVM$readAvailableSuspend$1(this, continuation);
        }
        Object objMo148576b = byteChannelSequentialJVM$readAvailableSuspend$1.f169925n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteChannelSequentialJVM$readAvailableSuspend$1.f169927p;
        if (i4 != 0) {
            if (i4 == 1) {
                byteBuffer = (ByteBuffer) byteChannelSequentialJVM$readAvailableSuspend$1.f169924m;
                byteChannelSequentialJVM = (ByteChannelSequentialJVM) byteChannelSequentialJVM$readAvailableSuspend$1.f169923l;
                ResultKt.m150695b(objMo148576b);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objMo148576b);
            }
        }
        ResultKt.m150695b(objMo148576b);
        byteChannelSequentialJVM$readAvailableSuspend$1.f169923l = this;
        byteChannelSequentialJVM$readAvailableSuspend$1.f169924m = byteBuffer;
        byteChannelSequentialJVM$readAvailableSuspend$1.f169927p = 1;
        objMo148576b = mo148576b(1, byteChannelSequentialJVM$readAvailableSuspend$1);
        if (objMo148576b == objF) {
            return objF;
        }
        byteChannelSequentialJVM = this;
        if (!((Boolean) objMo148576b).booleanValue()) {
            return Boxing.m151437e(-1);
        }
        byteChannelSequentialJVM$readAvailableSuspend$1.f169923l = null;
        byteChannelSequentialJVM$readAvailableSuspend$1.f169924m = null;
        byteChannelSequentialJVM$readAvailableSuspend$1.f169927p = 2;
        objMo148576b = byteChannelSequentialJVM.mo148477z(byteBuffer, byteChannelSequentialJVM$readAvailableSuspend$1);
        return objMo148576b == objF ? objF : objMo148576b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    /* JADX WARN: Code duplicated, block: B:19:0x0056 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0061  */
    /* JADX WARN: Code duplicated, block: B:24:0x0068  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0054 -> B:20:0x0057). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: Q1 */
    public final java.lang.Object m148599Q1(java.nio.ByteBuffer r8, int r9, kotlin.coroutines.Continuation r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof io.ktor.utils.p391io.ByteChannelSequentialJVM$readFullySuspend$1
            if (r0 == 0) goto L13
            r0 = r10
            io.ktor.utils.io.ByteChannelSequentialJVM$readFullySuspend$1 r0 = (io.ktor.utils.p391io.ByteChannelSequentialJVM$readFullySuspend$1) r0
            int r1 = r0.f169933q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f169933q = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteChannelSequentialJVM$readFullySuspend$1 r0 = new io.ktor.utils.io.ByteChannelSequentialJVM$readFullySuspend$1
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.f169931o
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f169933q
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            int r8 = r0.f169930n
            java.lang.Object r9 = r0.f169929m
            java.nio.ByteBuffer r9 = (java.nio.ByteBuffer) r9
            java.lang.Object r2 = r0.f169928l
            io.ktor.utils.io.ByteChannelSequentialJVM r2 = (io.ktor.utils.p391io.ByteChannelSequentialJVM) r2
            kotlin.ResultKt.m150695b(r10)
            r6 = r9
            r9 = r8
            r8 = r6
            goto L57
        L36:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3e:
            kotlin.ResultKt.m150695b(r10)
            r2 = r7
        L42:
            boolean r10 = r8.hasRemaining()
            if (r10 == 0) goto L76
            r0.f169928l = r2
            r0.f169929m = r8
            r0.f169930n = r9
            r0.f169933q = r3
            java.lang.Object r10 = r2.mo148576b(r3, r0)
            if (r10 != r1) goto L57
            return r1
        L57:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            java.lang.String r4 = "Channel closed"
            if (r10 == 0) goto L70
            int r10 = r2.m148600R1(r8)
            r5 = -1
            if (r10 == r5) goto L6a
            int r9 = r9 + r10
            goto L42
        L6a:
            java.io.EOFException r8 = new java.io.EOFException
            r8.<init>(r4)
            throw r8
        L70:
            java.io.EOFException r8 = new java.io.EOFException
            r8.<init>(r4)
            throw r8
        L76:
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.m151437e(r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.ByteChannelSequentialJVM.m148599Q1(java.nio.ByteBuffer, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: R1 */
    private final int m148600R1(ByteBuffer dst) throws Throwable {
        Throwable thMo148463n = mo148463n();
        if (thMo148463n != null) {
            throw thMo148463n;
        }
        if (m148569E0() && mo148465p() == 0) {
            return -1;
        }
        if (!getReadable().m148883e()) {
            m148572K0();
        }
        int iM148814b = ByteBuffersKt.m148814b(getReadable(), dst);
        m148578l0(iM148814b);
        return iM148814b;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX INFO: renamed from: S1 */
    private final int m148601S1(ByteBuffer src) throws Throwable {
        int iRemaining = src.remaining();
        int iM148568D0 = m148568D0();
        if (m148569E0()) {
            Throwable thMo148463n = mo148463n();
            if (thMo148463n == null) {
                throw new ClosedSendChannelException("Channel closed for write");
            }
            throw thMo148463n;
        }
        if (iRemaining == 0) {
            iRemaining = 0;
        } else if (iRemaining <= iM148568D0) {
            OutputArraysJVMKt.m148940a(getWritable(), src);
        } else if (iM148568D0 == 0) {
            iRemaining = 0;
        } else {
            int iLimit = src.limit();
            src.limit(src.position() + iM148568D0);
            OutputArraysJVMKt.m148940a(getWritable(), src);
            src.limit(iLimit);
            iRemaining = iM148568D0;
        }
        m148580m0(iRemaining);
        return iRemaining;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: U1 */
    public final Object m148602U1(ByteBuffer byteBuffer, Continuation continuation) throws Throwable {
        ByteChannelSequentialJVM$writeAvailableSuspend$1 byteChannelSequentialJVM$writeAvailableSuspend$1;
        ByteChannelSequentialJVM byteChannelSequentialJVM;
        if (continuation instanceof ByteChannelSequentialJVM$writeAvailableSuspend$1) {
            byteChannelSequentialJVM$writeAvailableSuspend$1 = (ByteChannelSequentialJVM$writeAvailableSuspend$1) continuation;
            int i3 = byteChannelSequentialJVM$writeAvailableSuspend$1.f169944p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialJVM$writeAvailableSuspend$1.f169944p = i3 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialJVM$writeAvailableSuspend$1 = new ByteChannelSequentialJVM$writeAvailableSuspend$1(this, continuation);
            }
        } else {
            byteChannelSequentialJVM$writeAvailableSuspend$1 = new ByteChannelSequentialJVM$writeAvailableSuspend$1(this, continuation);
        }
        Object objM148604T1 = byteChannelSequentialJVM$writeAvailableSuspend$1.f169942n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteChannelSequentialJVM$writeAvailableSuspend$1.f169944p;
        if (i4 != 0) {
            if (i4 == 1) {
                byteBuffer = (ByteBuffer) byteChannelSequentialJVM$writeAvailableSuspend$1.f169941m;
                byteChannelSequentialJVM = (ByteChannelSequentialJVM) byteChannelSequentialJVM$writeAvailableSuspend$1.f169940l;
                ResultKt.m150695b(objM148604T1);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objM148604T1);
            }
        }
        ResultKt.m150695b(objM148604T1);
        byteChannelSequentialJVM$writeAvailableSuspend$1.f169940l = this;
        byteChannelSequentialJVM$writeAvailableSuspend$1.f169941m = byteBuffer;
        byteChannelSequentialJVM$writeAvailableSuspend$1.f169944p = 1;
        if (m148582p0(1, byteChannelSequentialJVM$writeAvailableSuspend$1) == objF) {
            return objF;
        }
        byteChannelSequentialJVM = this;
        byteChannelSequentialJVM$writeAvailableSuspend$1.f169940l = null;
        byteChannelSequentialJVM$writeAvailableSuspend$1.f169941m = null;
        byteChannelSequentialJVM$writeAvailableSuspend$1.f169944p = 2;
        objM148604T1 = byteChannelSequentialJVM.m148604T1(byteBuffer, byteChannelSequentialJVM$writeAvailableSuspend$1);
        return objM148604T1 == objF ? objF : objM148604T1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0043  */
    /* JADX WARN: Code duplicated, block: B:19:0x004f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x004d -> B:20:0x0050). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: V1 */
    public final java.lang.Object m148603V1(java.nio.ByteBuffer r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof io.ktor.utils.p391io.ByteChannelSequentialJVM$writeFullySuspend$1
            if (r0 == 0) goto L13
            r0 = r6
            io.ktor.utils.io.ByteChannelSequentialJVM$writeFullySuspend$1 r0 = (io.ktor.utils.p391io.ByteChannelSequentialJVM$writeFullySuspend$1) r0
            int r1 = r0.f169949p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f169949p = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteChannelSequentialJVM$writeFullySuspend$1 r0 = new io.ktor.utils.io.ByteChannelSequentialJVM$writeFullySuspend$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f169947n
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f169949p
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.f169946m
            java.nio.ByteBuffer r5 = (java.nio.ByteBuffer) r5
            java.lang.Object r2 = r0.f169945l
            io.ktor.utils.io.ByteChannelSequentialJVM r2 = (io.ktor.utils.p391io.ByteChannelSequentialJVM) r2
            kotlin.ResultKt.m150695b(r6)
            goto L50
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            kotlin.ResultKt.m150695b(r6)
            r2 = r4
        L3d:
            boolean r6 = r5.hasRemaining()
            if (r6 == 0) goto L58
            r0.f169945l = r2
            r0.f169946m = r5
            r0.f169949p = r3
            java.lang.Object r6 = r2.m148582p0(r3, r0)
            if (r6 != r1) goto L50
            return r1
        L50:
            int r6 = r2.m148601S1(r5)
            r2.m148580m0(r6)
            goto L3d
        L58:
            kotlin.Unit r5 = kotlin.Unit.f175455a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.ByteChannelSequentialJVM.m148603V1(java.nio.ByteBuffer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // io.ktor.utils.p391io.ByteChannel
    /* JADX INFO: renamed from: L */
    public void mo148425L(Job job) {
        Intrinsics.m151744j(job, "job");
        Job job2 = this.attachedJob;
        if (job2 != null) {
            Job.DefaultImpls.m158513a(job2, null, 1, null);
        }
        this.attachedJob = job;
        Job.DefaultImpls.m158516d(job, true, false, new Function1<Throwable, Unit>() { // from class: io.ktor.utils.io.ByteChannelSequentialJVM$attachJob$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f175455a;
            }

            public final void invoke(Throwable th) {
                this.f169916g.attachedJob = null;
                if (th != null) {
                    this.f169916g.mo148462m(ExceptionUtilsKt.m148689a(th));
                }
            }
        }, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: N */
    public Object mo148428N(int i3, Function1 function1, Continuation continuation) throws EOFException {
        ByteChannelSequentialJVM$read$1 byteChannelSequentialJVM$read$1;
        ByteChannelSequentialJVM byteChannelSequentialJVM;
        if (continuation instanceof ByteChannelSequentialJVM$read$1) {
            byteChannelSequentialJVM$read$1 = (ByteChannelSequentialJVM$read$1) continuation;
            int i4 = byteChannelSequentialJVM$read$1.f169922q;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialJVM$read$1.f169922q = i4 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialJVM$read$1 = new ByteChannelSequentialJVM$read$1(this, continuation);
            }
        } else {
            byteChannelSequentialJVM$read$1 = new ByteChannelSequentialJVM$read$1(this, continuation);
        }
        Object objMo148576b = byteChannelSequentialJVM$read$1.f169920o;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = byteChannelSequentialJVM$read$1.f169922q;
        if (i5 == 0) {
            ResultKt.m150695b(objMo148576b);
            if (i3 < 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            byteChannelSequentialJVM$read$1.f169917l = this;
            byteChannelSequentialJVM$read$1.f169918m = function1;
            byteChannelSequentialJVM$read$1.f169919n = i3;
            byteChannelSequentialJVM$read$1.f169922q = 1;
            objMo148576b = mo148576b(i3, byteChannelSequentialJVM$read$1);
            if (objMo148576b == objF) {
                return objF;
            }
            byteChannelSequentialJVM = this;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = byteChannelSequentialJVM$read$1.f169919n;
            function1 = (Function1) byteChannelSequentialJVM$read$1.f169918m;
            byteChannelSequentialJVM = (ByteChannelSequentialJVM) byteChannelSequentialJVM$read$1.f169917l;
            ResultKt.m150695b(objMo148576b);
        }
        if (!((Boolean) objMo148576b).booleanValue()) {
            throw new EOFException("Channel closed while " + i3 + " bytes expected");
        }
        ByteReadPacket readable = byteChannelSequentialJVM.getReadable();
        ChunkBuffer chunkBufferM148886k0 = readable.m148886k0(i3);
        if (chunkBufferM148886k0 == null) {
            StringsKt.m148962a(i3);
            throw new KotlinNothingValueException();
        }
        int readPosition = chunkBufferM148886k0.getReadPosition();
        try {
            ByteBuffer memory = chunkBufferM148886k0.getMemory();
            int readPosition2 = chunkBufferM148886k0.getReadPosition();
            int writePosition = chunkBufferM148886k0.getWritePosition() - readPosition2;
            ByteBuffer byteBufferM148716h = Memory.m148716h(memory, readPosition2, writePosition);
            function1.invoke(byteBufferM148716h);
            if (byteBufferM148716h.limit() != writePosition) {
                throw new IllegalStateException("Buffer's limit change is not allowed");
            }
            chunkBufferM148886k0.m148757c(byteBufferM148716h.position());
            int readPosition3 = chunkBufferM148886k0.getReadPosition();
            if (readPosition3 < readPosition) {
                throw new IllegalStateException("Buffer's position shouldn't be rewinded");
            }
            if (readPosition3 == chunkBufferM148886k0.getWritePosition()) {
                readable.m148889n(chunkBufferM148886k0);
            } else {
                readable.m148870H0(readPosition3);
            }
            return Unit.f175455a;
        } catch (Throwable th) {
            int readPosition4 = chunkBufferM148886k0.getReadPosition();
            if (readPosition4 < readPosition) {
                throw new IllegalStateException("Buffer's position shouldn't be rewinded");
            }
            if (readPosition4 == chunkBufferM148886k0.getWritePosition()) {
                readable.m148889n(chunkBufferM148886k0);
            } else {
                readable.m148870H0(readPosition4);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: T1 */
    public Object m148604T1(ByteBuffer byteBuffer, Continuation continuation) throws Throwable {
        int iM148601S1 = m148601S1(byteBuffer);
        if (iM148601S1 <= 0) {
            if (byteBuffer.hasRemaining()) {
                return m148602U1(byteBuffer, continuation);
            }
            iM148601S1 = 0;
        }
        return Boxing.m151437e(iM148601S1);
    }

    @Override // io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: g */
    public Object mo148452g(ByteBuffer byteBuffer, Continuation continuation) throws Throwable {
        Object objM148603V1;
        m148601S1(byteBuffer);
        return (byteBuffer.hasRemaining() && (objM148603V1 = m148603V1(byteBuffer, continuation)) == IntrinsicsKt.m151432f()) ? objM148603V1 : Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: j */
    public Object mo148457j(int i3, Function1 function1, Continuation continuation) throws Throwable {
        ByteChannelSequentialJVM$write$1 byteChannelSequentialJVM$write$1;
        ByteChannelSequentialJVM byteChannelSequentialJVM;
        if (continuation instanceof ByteChannelSequentialJVM$write$1) {
            byteChannelSequentialJVM$write$1 = (ByteChannelSequentialJVM$write$1) continuation;
            int i4 = byteChannelSequentialJVM$write$1.f169939q;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                byteChannelSequentialJVM$write$1.f169939q = i4 - Integer.MIN_VALUE;
            } else {
                byteChannelSequentialJVM$write$1 = new ByteChannelSequentialJVM$write$1(this, continuation);
            }
        } else {
            byteChannelSequentialJVM$write$1 = new ByteChannelSequentialJVM$write$1(this, continuation);
        }
        Object obj = byteChannelSequentialJVM$write$1.f169937o;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = byteChannelSequentialJVM$write$1.f169939q;
        if (i5 == 0) {
            ResultKt.m150695b(obj);
            if (m148569E0()) {
                Throwable thMo148463n = mo148463n();
                if (thMo148463n == null) {
                    throw new ClosedSendChannelException("Channel closed for write");
                }
                throw thMo148463n;
            }
            byteChannelSequentialJVM$write$1.f169934l = this;
            byteChannelSequentialJVM$write$1.f169935m = function1;
            byteChannelSequentialJVM$write$1.f169936n = i3;
            byteChannelSequentialJVM$write$1.f169939q = 1;
            if (m148582p0(i3, byteChannelSequentialJVM$write$1) == objF) {
                return objF;
            }
            byteChannelSequentialJVM = this;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = byteChannelSequentialJVM$write$1.f169936n;
            function1 = (Function1) byteChannelSequentialJVM$write$1.f169935m;
            byteChannelSequentialJVM = (ByteChannelSequentialJVM) byteChannelSequentialJVM$write$1.f169934l;
            ResultKt.m150695b(obj);
        }
        BytePacketBuilder writable = byteChannelSequentialJVM.getWritable();
        ChunkBuffer chunkBufferM148938w = writable.m148938w(i3);
        try {
            ByteBuffer memory = chunkBufferM148938w.getMemory();
            int writePosition = chunkBufferM148938w.getWritePosition();
            int limit = chunkBufferM148938w.getLimit() - writePosition;
            ByteBuffer byteBufferM148716h = Memory.m148716h(memory, writePosition, limit);
            function1.invoke(byteBufferM148716h);
            if (byteBufferM148716h.limit() != limit) {
                throw new IllegalStateException("Buffer's limit change is not allowed");
            }
            int iPosition = byteBufferM148716h.position();
            chunkBufferM148938w.m148755a(iPosition);
            if (iPosition < 0) {
                throw new IllegalStateException("The returned value shouldn't be negative");
            }
            writable.m148927b();
            byteChannelSequentialJVM.m148580m0(iPosition);
            return Unit.f175455a;
        } catch (Throwable th) {
            writable.m148927b();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    /* JADX WARN: Code duplicated, block: B:19:0x004d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    /* JADX WARN: Code duplicated, block: B:23:0x0068 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0069  */
    /* JADX WARN: Code duplicated, block: B:28:0x0096 A[Catch: all -> 0x00b6, TRY_LEAVE, TryCatch #0 {all -> 0x00b6, blocks: (B:26:0x0073, B:28:0x0096, B:35:0x00ae, B:36:0x00b5, B:39:0x00b8, B:40:0x00bf), top: B:43:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x009f  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0069 -> B:25:0x006b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // io.ktor.utils.p391io.ByteWriteChannel
    /* JADX INFO: renamed from: k */
    public java.lang.Object mo148459k(kotlin.jvm.functions.Function1 r10, kotlin.coroutines.Continuation r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof io.ktor.utils.p391io.ByteChannelSequentialJVM$writeWhile$1
            if (r0 == 0) goto L13
            r0 = r11
            io.ktor.utils.io.ByteChannelSequentialJVM$writeWhile$1 r0 = (io.ktor.utils.p391io.ByteChannelSequentialJVM$writeWhile$1) r0
            int r1 = r0.f169955q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f169955q = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteChannelSequentialJVM$writeWhile$1 r0 = new io.ktor.utils.io.ByteChannelSequentialJVM$writeWhile$1
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.f169953o
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f169955q
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r10 = r0.f169952n
            kotlin.jvm.internal.Ref$BooleanRef r10 = (kotlin.jvm.internal.Ref.BooleanRef) r10
            java.lang.Object r2 = r0.f169951m
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            java.lang.Object r4 = r0.f169950l
            io.ktor.utils.io.ByteChannelSequentialJVM r4 = (io.ktor.utils.p391io.ByteChannelSequentialJVM) r4
            kotlin.ResultKt.m150695b(r11)
            goto L6b
        L35:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3d:
            kotlin.ResultKt.m150695b(r11)
            r4 = r9
        L41:
            boolean r11 = r4.m148569E0()
            if (r11 == 0) goto L55
            java.lang.Throwable r10 = r4.mo148463n()
            if (r10 != 0) goto L54
            kotlinx.coroutines.channels.ClosedSendChannelException r10 = new kotlinx.coroutines.channels.ClosedSendChannelException
            java.lang.String r11 = "Channel closed for write"
            r10.<init>(r11)
        L54:
            throw r10
        L55:
            kotlin.jvm.internal.Ref$BooleanRef r11 = new kotlin.jvm.internal.Ref$BooleanRef
            r11.<init>()
            r0.f169950l = r4
            r0.f169951m = r10
            r0.f169952n = r11
            r0.f169955q = r3
            java.lang.Object r2 = r4.m148582p0(r3, r0)
            if (r2 != r1) goto L69
            return r1
        L69:
            r2 = r10
            r10 = r11
        L6b:
            io.ktor.utils.io.core.BytePacketBuilder r11 = r4.getWritable()
            io.ktor.utils.io.core.internal.ChunkBuffer r5 = r11.m148938w(r3)
            java.nio.ByteBuffer r6 = r5.getMemory()     // Catch: java.lang.Throwable -> Lb6
            int r7 = r5.getWritePosition()     // Catch: java.lang.Throwable -> Lb6
            int r8 = r5.getLimit()     // Catch: java.lang.Throwable -> Lb6
            int r8 = r8 - r7
            java.nio.ByteBuffer r6 = io.ktor.utils.p391io.bits.Memory.m148716h(r6, r7, r8)     // Catch: java.lang.Throwable -> Lb6
            java.lang.Object r7 = r2.invoke(r6)     // Catch: java.lang.Throwable -> Lb6
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> Lb6
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> Lb6
            r10.f175962b = r7     // Catch: java.lang.Throwable -> Lb6
            int r7 = r6.limit()     // Catch: java.lang.Throwable -> Lb6
            if (r7 != r8) goto Lb8
            int r6 = r6.position()     // Catch: java.lang.Throwable -> Lb6
            r5.m148755a(r6)     // Catch: java.lang.Throwable -> Lb6
            if (r6 < 0) goto Lae
            r11.m148927b()
            r4.m148580m0(r6)
            boolean r10 = r10.f175962b
            if (r10 != 0) goto Lac
            kotlin.Unit r10 = kotlin.Unit.f175455a
            return r10
        Lac:
            r10 = r2
            goto L41
        Lae:
            java.lang.String r10 = "The returned value shouldn't be negative"
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lb6
            r0.<init>(r10)     // Catch: java.lang.Throwable -> Lb6
            throw r0     // Catch: java.lang.Throwable -> Lb6
        Lb6:
            r10 = move-exception
            goto Lc0
        Lb8:
            java.lang.String r10 = "Buffer's limit change is not allowed"
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lb6
            r0.<init>(r10)     // Catch: java.lang.Throwable -> Lb6
            throw r0     // Catch: java.lang.Throwable -> Lb6
        Lc0:
            r11.m148927b()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.ByteChannelSequentialJVM.mo148459k(kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: s */
    public Object mo148469s(Function2 function2, Continuation continuation) {
        return function2.invoke(new Session(this), continuation);
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: y */
    public Object mo148476y(Function1 visitor) {
        Intrinsics.m151744j(visitor, "visitor");
        return visitor.invoke(new Session(this));
    }

    @Override // io.ktor.utils.p391io.ByteReadChannel
    /* JADX INFO: renamed from: z */
    public Object mo148477z(ByteBuffer byteBuffer, Continuation continuation) throws Throwable {
        int iM148600R1 = m148600R1(byteBuffer);
        if (iM148600R1 != 0) {
            return Boxing.m151437e(iM148600R1);
        }
        return !byteBuffer.hasRemaining() ? Boxing.m151437e(0) : m148598P1(byteBuffer, continuation);
    }
}
