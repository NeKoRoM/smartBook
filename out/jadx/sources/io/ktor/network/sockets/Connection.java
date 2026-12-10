package io.ktor.network.sockets;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ByteWriteChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\u0011\u001a\u0004\b\u000e\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lio/ktor/network/sockets/Connection;", "", "Lio/ktor/network/sockets/Socket;", "socket", "Lio/ktor/utils/io/ByteReadChannel;", "input", "Lio/ktor/utils/io/ByteWriteChannel;", "output", "<init>", "(Lio/ktor/network/sockets/Socket;Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;)V", "a", "Lio/ktor/network/sockets/Socket;", "c", "()Lio/ktor/network/sockets/Socket;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/utils/io/ByteReadChannel;", "()Lio/ktor/utils/io/ByteReadChannel;", "Lio/ktor/utils/io/ByteWriteChannel;", "()Lio/ktor/utils/io/ByteWriteChannel;", "ktor-network"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class Connection {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Socket socket;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ByteReadChannel input;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ByteWriteChannel output;

    public Connection(Socket socket, ByteReadChannel input, ByteWriteChannel output) {
        Intrinsics.m151744j(socket, "socket");
        Intrinsics.m151744j(input, "input");
        Intrinsics.m151744j(output, "output");
        this.socket = socket;
        this.input = input;
        this.output = output;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ByteReadChannel getInput() {
        return this.input;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ByteWriteChannel getOutput() {
        return this.output;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Socket getSocket() {
        return this.socket;
    }
}
