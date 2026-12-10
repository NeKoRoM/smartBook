package io.ktor.utils.p391io.internal;

import com.json.C13832nb;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.ByteBufferChannel;
import io.ktor.utils.p391io.WriterSuspendSession;
import io.ktor.utils.p391io.core.BufferUtilsJvmKt;
import io.ktor.utils.p391io.core.internal.ChunkBuffer;
import java.nio.ByteBuffer;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000fJ\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\rJ\u000f\u0010\u0018\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u000fR\u0016\u0010\u001a\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001eR\u0016\u0010\"\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010%\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010$\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006&"}, m150671d2 = {"Lio/ktor/utils/io/internal/WriteSessionImpl;", "Lio/ktor/utils/io/WriterSuspendSession;", "Lio/ktor/utils/io/ByteBufferChannel;", "channel", "<init>", "(Lio/ktor/utils/io/ByteBufferChannel;)V", "", C13832nb.f102296q, "", "i", "(I)Ljava/lang/Void;", "", "h", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "()V", "f", "min", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "a", "(I)Lio/ktor/utils/io/core/internal/ChunkBuffer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)V", "c", "g", "I", "locked", "Lio/ktor/utils/io/ByteBufferChannel;", "current", "Ljava/nio/ByteBuffer;", "Ljava/nio/ByteBuffer;", "byteBuffer", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lio/ktor/utils/io/core/internal/ChunkBuffer;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lio/ktor/utils/io/internal/RingBufferCapacity;", "Lio/ktor/utils/io/internal/RingBufferCapacity;", "ringBufferCapacity", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class WriteSessionImpl implements WriterSuspendSession {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int locked;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private ByteBufferChannel current;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private ByteBuffer byteBuffer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private ChunkBuffer view;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private RingBufferCapacity ringBufferCapacity;

    public WriteSessionImpl(ByteBufferChannel channel) {
        Intrinsics.m151744j(channel, "channel");
        this.current = channel.m148422J1();
        ChunkBuffer.Companion companion = ChunkBuffer.INSTANCE;
        this.byteBuffer = companion.m148993a().getMemory();
        this.view = companion.m148993a();
        this.ringBufferCapacity = this.current.m148431O0().capacity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public final Object m149124h(int i3, Continuation continuation) throws Throwable {
        WriteSessionImpl$tryAwaitJoinSwitch$1 writeSessionImpl$tryAwaitJoinSwitch$1;
        WriteSessionImpl writeSessionImpl;
        if (continuation instanceof WriteSessionImpl$tryAwaitJoinSwitch$1) {
            writeSessionImpl$tryAwaitJoinSwitch$1 = (WriteSessionImpl$tryAwaitJoinSwitch$1) continuation;
            int i4 = writeSessionImpl$tryAwaitJoinSwitch$1.f170245o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                writeSessionImpl$tryAwaitJoinSwitch$1.f170245o = i4 - Integer.MIN_VALUE;
            } else {
                writeSessionImpl$tryAwaitJoinSwitch$1 = new WriteSessionImpl$tryAwaitJoinSwitch$1(this, continuation);
            }
        } else {
            writeSessionImpl$tryAwaitJoinSwitch$1 = new WriteSessionImpl$tryAwaitJoinSwitch$1(this, continuation);
        }
        Object obj = writeSessionImpl$tryAwaitJoinSwitch$1.f170243m;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = writeSessionImpl$tryAwaitJoinSwitch$1.f170245o;
        if (i5 == 0) {
            ResultKt.m150695b(obj);
            int i6 = this.locked;
            if (i6 > 0) {
                this.ringBufferCapacity.m149099d(i6);
                this.locked = 0;
            }
            m149128g();
            this.current.m148427M1();
            this.current.m148444a2();
            ByteBufferChannel byteBufferChannel = this.current;
            writeSessionImpl$tryAwaitJoinSwitch$1.f170242l = this;
            writeSessionImpl$tryAwaitJoinSwitch$1.f170245o = 1;
            if (byteBufferChannel.m148447c2(i3, writeSessionImpl$tryAwaitJoinSwitch$1) == objF) {
                return objF;
            }
            writeSessionImpl = this;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            writeSessionImpl = (WriteSessionImpl) writeSessionImpl$tryAwaitJoinSwitch$1.f170242l;
            ResultKt.m150695b(obj);
        }
        ByteBufferChannel byteBufferChannelM148422J1 = writeSessionImpl.current.m148422J1();
        writeSessionImpl.current = byteBufferChannelM148422J1;
        ByteBuffer byteBufferM148441V1 = byteBufferChannelM148422J1.m148441V1();
        if (byteBufferM148441V1 != null) {
            writeSessionImpl.byteBuffer = byteBufferM148441V1;
            ChunkBuffer chunkBufferM148804b = BufferUtilsJvmKt.m148804b(writeSessionImpl.current.m148431O0().backingBuffer, null, 2, null);
            writeSessionImpl.view = chunkBufferM148804b;
            BufferUtilsJvmKt.m148806d(chunkBufferM148804b, writeSessionImpl.byteBuffer);
            writeSessionImpl.ringBufferCapacity = writeSessionImpl.current.m148431O0().capacity;
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: i */
    private final Void m149125i(int n2) {
        if (n2 < 0) {
            throw new IllegalArgumentException("Written bytes count shouldn't be negative: " + n2);
        }
        throw new IllegalStateException("Unable to mark " + n2 + " bytes as written: only " + this.locked + " were pre-locked.");
    }

    @Override // io.ktor.utils.p391io.WriterSession
    /* JADX INFO: renamed from: a */
    public ChunkBuffer mo148588a(int min) {
        int iM149110q = this.locked + this.ringBufferCapacity.m149110q(0);
        this.locked = iM149110q;
        if (iM149110q < min) {
            return null;
        }
        this.current.m148450e1(this.byteBuffer, iM149110q);
        if (this.byteBuffer.remaining() < min) {
            return null;
        }
        BufferUtilsJvmKt.m148806d(this.view, this.byteBuffer);
        return this.view;
    }

    @Override // io.ktor.utils.p391io.WriterSession
    /* JADX INFO: renamed from: b */
    public void mo148589b(int n2) {
        int i3;
        if (n2 < 0 || n2 > (i3 = this.locked)) {
            m149125i(n2);
            throw new KotlinNothingValueException();
        }
        this.locked = i3 - n2;
        this.current.m148424K0(this.byteBuffer, this.ringBufferCapacity, n2);
    }

    @Override // io.ktor.utils.p391io.WriterSuspendSession
    /* JADX INFO: renamed from: c */
    public Object mo148590c(int i3, Continuation continuation) throws Throwable {
        if (this.current.getJoining() != null) {
            Object objM149124h = m149124h(i3, continuation);
            return objM149124h == IntrinsicsKt.m151432f() ? objM149124h : Unit.f175455a;
        }
        int i4 = this.locked;
        if (i4 >= i3) {
            return Unit.f175455a;
        }
        if (i4 > 0) {
            this.ringBufferCapacity.m149099d(i4);
            this.locked = 0;
        }
        Object objM148447c2 = this.current.m148447c2(i3, continuation);
        return objM148447c2 == IntrinsicsKt.m151432f() ? objM148447c2 : Unit.f175455a;
    }

    /* JADX INFO: renamed from: e */
    public final void m149126e() {
        ByteBufferChannel byteBufferChannelM148422J1 = this.current.m148422J1();
        this.current = byteBufferChannelM148422J1;
        ByteBuffer byteBufferM148441V1 = byteBufferChannelM148422J1.m148441V1();
        if (byteBufferM148441V1 == null) {
            return;
        }
        this.byteBuffer = byteBufferM148441V1;
        ChunkBuffer chunkBufferM148804b = BufferUtilsJvmKt.m148804b(this.current.m148431O0().backingBuffer, null, 2, null);
        this.view = chunkBufferM148804b;
        BufferUtilsJvmKt.m148806d(chunkBufferM148804b, this.byteBuffer);
        this.ringBufferCapacity = this.current.m148431O0().capacity;
    }

    /* JADX INFO: renamed from: f */
    public final void m149127f() {
        int i3 = this.locked;
        if (i3 > 0) {
            this.ringBufferCapacity.m149099d(i3);
            this.locked = 0;
        }
        this.current.m148427M1();
        this.current.m148444a2();
    }

    /* JADX INFO: renamed from: g */
    public void m149128g() {
        this.current.flush();
    }
}
