package com.mbridge.msdk.thrid.okhttp.internal.http2;

import com.mbridge.msdk.thrid.okhttp.internal.Util;
import com.mbridge.msdk.thrid.okio.Buffer;
import com.mbridge.msdk.thrid.okio.BufferedSink;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
final class Http2Writer implements Closeable {
    private static final Logger logger = Logger.getLogger(Http2.class.getName());
    private final boolean client;
    private boolean closed;
    private final Buffer hpackBuffer;
    final Hpack.Writer hpackWriter;
    private int maxFrameSize;
    private final BufferedSink sink;

    Http2Writer(BufferedSink bufferedSink, boolean z2) {
        this.sink = bufferedSink;
        this.client = z2;
        Buffer buffer = new Buffer();
        this.hpackBuffer = buffer;
        this.hpackWriter = new Hpack.Writer(buffer);
        this.maxFrameSize = okhttp3.internal.http2.Http2.INITIAL_MAX_FRAME_SIZE;
    }

    private void writeContinuationFrames(int i3, long j3) throws IOException {
        while (j3 > 0) {
            int iMin = (int) Math.min(this.maxFrameSize, j3);
            long j4 = iMin;
            j3 -= j4;
            frameHeader(i3, iMin, (byte) 9, j3 == 0 ? (byte) 4 : (byte) 0);
            this.sink.write(this.hpackBuffer, j4);
        }
    }

    private static void writeMedium(BufferedSink bufferedSink, int i3) throws IOException {
        bufferedSink.writeByte((i3 >>> 16) & 255);
        bufferedSink.writeByte((i3 >>> 8) & 255);
        bufferedSink.writeByte(i3 & 255);
    }

    public synchronized void applyAndAckSettings(Settings settings) throws IOException {
        try {
            if (this.closed) {
                throw new IOException("closed");
            }
            this.maxFrameSize = settings.getMaxFrameSize(this.maxFrameSize);
            if (settings.getHeaderTableSize() != -1) {
                this.hpackWriter.setHeaderTableSizeSetting(settings.getHeaderTableSize());
            }
            frameHeader(0, 0, (byte) 4, (byte) 1);
            this.sink.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.closed = true;
        this.sink.close();
    }

    public synchronized void connectionPreface() throws IOException {
        try {
            if (this.closed) {
                throw new IOException("closed");
            }
            if (this.client) {
                Logger logger2 = logger;
                if (logger2.isLoggable(Level.FINE)) {
                    logger2.fine(Util.format(">> CONNECTION %s", Http2.CONNECTION_PREFACE.hex()));
                }
                this.sink.write(Http2.CONNECTION_PREFACE.toByteArray());
                this.sink.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void data(boolean z2, int i3, Buffer buffer, int i4) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        dataFrame(i3, z2 ? (byte) 1 : (byte) 0, buffer, i4);
    }

    void dataFrame(int i3, byte b3, Buffer buffer, int i4) throws IOException {
        frameHeader(i3, i4, (byte) 0, b3);
        if (i4 > 0) {
            this.sink.write(buffer, i4);
        }
    }

    public synchronized void flush() throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        this.sink.flush();
    }

    public void frameHeader(int i3, int i4, byte b3, byte b4) throws IOException {
        Logger logger2 = logger;
        if (logger2.isLoggable(Level.FINE)) {
            logger2.fine(Http2.frameLog(false, i3, i4, b3, b4));
        }
        int i5 = this.maxFrameSize;
        if (i4 > i5) {
            throw Http2.illegalArgument("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i5), Integer.valueOf(i4));
        }
        if ((Integer.MIN_VALUE & i3) != 0) {
            throw Http2.illegalArgument("reserved bit set: %s", Integer.valueOf(i3));
        }
        writeMedium(this.sink, i4);
        this.sink.writeByte(b3 & 255);
        this.sink.writeByte(b4 & 255);
        this.sink.writeInt(i3 & Integer.MAX_VALUE);
    }

    public synchronized void goAway(int i3, ErrorCode errorCode, byte[] bArr) throws IOException {
        try {
            if (this.closed) {
                throw new IOException("closed");
            }
            if (errorCode.httpCode == -1) {
                throw Http2.illegalArgument("errorCode.httpCode == -1", new Object[0]);
            }
            frameHeader(0, bArr.length + 8, (byte) 7, (byte) 0);
            this.sink.writeInt(i3);
            this.sink.writeInt(errorCode.httpCode);
            if (bArr.length > 0) {
                this.sink.write(bArr);
            }
            this.sink.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void headers(int i3, List<Header> list) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        headers(false, i3, list);
    }

    void headers(boolean z2, int i3, List<Header> list) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        this.hpackWriter.writeHeaders(list);
        long size = this.hpackBuffer.size();
        int iMin = (int) Math.min(this.maxFrameSize, size);
        long j3 = iMin;
        byte b3 = size == j3 ? (byte) 4 : (byte) 0;
        if (z2) {
            b3 = (byte) (b3 | 1);
        }
        frameHeader(i3, iMin, (byte) 1, b3);
        this.sink.write(this.hpackBuffer, j3);
        if (size > j3) {
            writeContinuationFrames(i3, size - j3);
        }
    }

    public int maxDataLength() {
        return this.maxFrameSize;
    }

    public synchronized void ping(boolean z2, int i3, int i4) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        frameHeader(0, 8, (byte) 6, z2 ? (byte) 1 : (byte) 0);
        this.sink.writeInt(i3);
        this.sink.writeInt(i4);
        this.sink.flush();
    }

    public synchronized void pushPromise(int i3, int i4, List<Header> list) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        this.hpackWriter.writeHeaders(list);
        long size = this.hpackBuffer.size();
        int iMin = (int) Math.min(this.maxFrameSize - 4, size);
        long j3 = iMin;
        frameHeader(i3, iMin + 4, (byte) 5, size == j3 ? (byte) 4 : (byte) 0);
        this.sink.writeInt(i4 & Integer.MAX_VALUE);
        this.sink.write(this.hpackBuffer, j3);
        if (size > j3) {
            writeContinuationFrames(i3, size - j3);
        }
    }

    public synchronized void rstStream(int i3, ErrorCode errorCode) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        if (errorCode.httpCode == -1) {
            throw new IllegalArgumentException();
        }
        frameHeader(i3, 4, (byte) 3, (byte) 0);
        this.sink.writeInt(errorCode.httpCode);
        this.sink.flush();
    }

    public synchronized void settings(Settings settings) throws IOException {
        int i3;
        try {
            if (this.closed) {
                throw new IOException("closed");
            }
            int i4 = 0;
            frameHeader(0, settings.size() * 6, (byte) 4, (byte) 0);
            while (i4 < 10) {
                if (settings.isSet(i4)) {
                    if (i4 == 4) {
                        i3 = 3;
                    } else {
                        i3 = i4 == 7 ? 4 : i4;
                    }
                    this.sink.writeShort(i3);
                    this.sink.writeInt(settings.get(i4));
                }
                i4++;
            }
            this.sink.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void synReply(boolean z2, int i3, List<Header> list) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        headers(z2, i3, list);
    }

    public synchronized void synStream(boolean z2, int i3, int i4, List<Header> list) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        headers(z2, i3, list);
    }

    public synchronized void windowUpdate(int i3, long j3) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        if (j3 == 0 || j3 > 2147483647L) {
            throw Http2.illegalArgument("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j3));
        }
        frameHeader(i3, 4, (byte) 8, (byte) 0);
        this.sink.writeInt((int) j3);
        this.sink.flush();
    }
}
