package io.ktor.utils.p391io.internal;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.ByteBufferChannel;
import io.ktor.utils.p391io.SuspendableReadSession;
import io.ktor.utils.p391io.core.BufferUtilsJvmKt;
import io.ktor.utils.p391io.core.internal.ChunkBuffer;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\rH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001f"}, m150671d2 = {"Lio/ktor/utils/io/internal/ReadSessionImpl;", "Lio/ktor/utils/io/SuspendableReadSession;", "Lio/ktor/utils/io/ByteBufferChannel;", "channel", "<init>", "(Lio/ktor/utils/io/ByteBufferChannel;)V", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "newView", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)V", "c", "()V", "", C13832nb.f102296q, "e", "(I)I", "atLeast", "a", "(I)Lio/ktor/utils/io/core/internal/ChunkBuffer;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/ByteBufferChannel;", "I", "lastAvailable", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "lastView", "f", "()I", "availableForRead", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ReadSessionImpl implements SuspendableReadSession {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ByteBufferChannel channel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int lastAvailable;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private ChunkBuffer lastView;

    public ReadSessionImpl(ByteBufferChannel channel) {
        Intrinsics.m151744j(channel, "channel");
        this.channel = channel;
        this.lastView = ChunkBuffer.INSTANCE.m148993a();
    }

    /* JADX INFO: renamed from: d */
    private final void m149067d(ChunkBuffer newView) {
        int i3 = this.lastAvailable;
        ChunkBuffer chunkBuffer = this.lastView;
        int writePosition = i3 - (chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition());
        if (writePosition > 0) {
            this.channel.mo148449e(writePosition);
        }
        this.lastView = newView;
        this.lastAvailable = newView.getWritePosition() - newView.getReadPosition();
    }

    @Override // io.ktor.utils.p391io.ReadSession
    /* JADX INFO: renamed from: a */
    public ChunkBuffer mo148575a(int atLeast) {
        ByteBuffer byteBufferMo148443a = this.channel.mo148443a(0, atLeast);
        if (byteBufferMo148443a == null) {
            return null;
        }
        ChunkBuffer chunkBufferM148804b = BufferUtilsJvmKt.m148804b(byteBufferMo148443a, null, 2, null);
        chunkBufferM148804b.m148773s();
        m149067d(chunkBufferM148804b);
        return chunkBufferM148804b;
    }

    @Override // io.ktor.utils.p391io.SuspendableReadSession
    /* JADX INFO: renamed from: b */
    public Object mo148576b(int i3, Continuation continuation) {
        m149068c();
        return this.channel.mo148445b(i3, continuation);
    }

    /* JADX INFO: renamed from: c */
    public final void m149068c() {
        m149067d(ChunkBuffer.INSTANCE.m148993a());
    }

    @Override // io.ktor.utils.p391io.ReadSession
    /* JADX INFO: renamed from: e */
    public int mo148577e(int n2) {
        m149068c();
        int iMin = Math.min(m149069f(), n2);
        this.channel.mo148449e(iMin);
        return iMin;
    }

    /* JADX INFO: renamed from: f */
    public int m149069f() {
        return this.channel.mo148465p();
    }
}
