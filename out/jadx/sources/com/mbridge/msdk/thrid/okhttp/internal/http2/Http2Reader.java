package com.mbridge.msdk.thrid.okhttp.internal.http2;

import com.mbridge.msdk.thrid.okhttp.internal.Util;
import com.mbridge.msdk.thrid.okio.Buffer;
import com.mbridge.msdk.thrid.okio.BufferedSource;
import com.mbridge.msdk.thrid.okio.ByteString;
import com.mbridge.msdk.thrid.okio.Source;
import com.mbridge.msdk.thrid.okio.Timeout;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes8.dex */
final class Http2Reader implements Closeable {
    static final Logger logger = Logger.getLogger(Http2.class.getName());
    private final boolean client;
    private final ContinuationSource continuation;
    final Hpack.Reader hpackReader;
    private final BufferedSource source;

    /* JADX INFO: loaded from: classes14.dex */
    static final class ContinuationSource implements Source {
        byte flags;
        int left;
        int length;
        short padding;
        private final BufferedSource source;
        int streamId;

        ContinuationSource(BufferedSource bufferedSource) {
            this.source = bufferedSource;
        }

        private void readContinuationHeader() throws IOException {
            int i3 = this.streamId;
            int medium = Http2Reader.readMedium(this.source);
            this.left = medium;
            this.length = medium;
            byte b3 = (byte) (this.source.readByte() & 255);
            this.flags = (byte) (this.source.readByte() & 255);
            Logger logger = Http2Reader.logger;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(Http2.frameLog(true, this.streamId, this.length, b3, this.flags));
            }
            int i4 = this.source.readInt() & Integer.MAX_VALUE;
            this.streamId = i4;
            if (b3 != 9) {
                throw Http2.ioException("%s != TYPE_CONTINUATION", Byte.valueOf(b3));
            }
            if (i4 != i3) {
                throw Http2.ioException("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }

        @Override // com.mbridge.msdk.thrid.okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // com.mbridge.msdk.thrid.okio.Source
        public long read(Buffer buffer, long j3) throws IOException {
            while (true) {
                int i3 = this.left;
                if (i3 != 0) {
                    long j4 = this.source.read(buffer, Math.min(j3, i3));
                    if (j4 == -1) {
                        return -1L;
                    }
                    this.left = (int) (((long) this.left) - j4);
                    return j4;
                }
                this.source.skip(this.padding);
                this.padding = (short) 0;
                if ((this.flags & 4) != 0) {
                    return -1L;
                }
                readContinuationHeader();
            }
        }

        @Override // com.mbridge.msdk.thrid.okio.Source
        public Timeout timeout() {
            return this.source.timeout();
        }
    }

    interface Handler {
        void ackSettings();

        void alternateService(int i3, String str, ByteString byteString, String str2, int i4, long j3);

        void data(boolean z2, int i3, BufferedSource bufferedSource, int i4) throws IOException;

        void goAway(int i3, ErrorCode errorCode, ByteString byteString);

        void headers(boolean z2, int i3, int i4, List<Header> list);

        void ping(boolean z2, int i3, int i4);

        void priority(int i3, int i4, int i5, boolean z2);

        void pushPromise(int i3, int i4, List<Header> list) throws IOException;

        void rstStream(int i3, ErrorCode errorCode);

        void settings(boolean z2, Settings settings);

        void windowUpdate(int i3, long j3);
    }

    Http2Reader(BufferedSource bufferedSource, boolean z2) {
        this.source = bufferedSource;
        this.client = z2;
        ContinuationSource continuationSource = new ContinuationSource(bufferedSource);
        this.continuation = continuationSource;
        this.hpackReader = new Hpack.Reader(4096, continuationSource);
    }

    static int lengthWithoutPadding(int i3, byte b3, short s2) throws IOException {
        if ((b3 & 8) != 0) {
            i3--;
        }
        if (s2 <= i3) {
            return (short) (i3 - s2);
        }
        throw Http2.ioException("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s2), Integer.valueOf(i3));
    }

    private void readData(Handler handler, int i3, byte b3, int i4) throws IOException {
        if (i4 == 0) {
            throw Http2.ioException("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
        }
        boolean z2 = (b3 & 1) != 0;
        if ((b3 & 32) != 0) {
            throw Http2.ioException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        }
        short s2 = (b3 & 8) != 0 ? (short) (this.source.readByte() & 255) : (short) 0;
        handler.data(z2, i4, this.source, lengthWithoutPadding(i3, b3, s2));
        this.source.skip(s2);
    }

    private void readGoAway(Handler handler, int i3, byte b3, int i4) throws IOException {
        if (i3 < 8) {
            throw Http2.ioException("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i3));
        }
        if (i4 != 0) {
            throw Http2.ioException("TYPE_GOAWAY streamId != 0", new Object[0]);
        }
        int i5 = this.source.readInt();
        int i6 = this.source.readInt();
        int i7 = i3 - 8;
        ErrorCode errorCodeFromHttp2 = ErrorCode.fromHttp2(i6);
        if (errorCodeFromHttp2 == null) {
            throw Http2.ioException("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(i6));
        }
        ByteString byteString = ByteString.EMPTY;
        if (i7 > 0) {
            byteString = this.source.readByteString(i7);
        }
        handler.goAway(i5, errorCodeFromHttp2, byteString);
    }

    private List<Header> readHeaderBlock(int i3, short s2, byte b3, int i4) throws IOException {
        ContinuationSource continuationSource = this.continuation;
        continuationSource.left = i3;
        continuationSource.length = i3;
        continuationSource.padding = s2;
        continuationSource.flags = b3;
        continuationSource.streamId = i4;
        this.hpackReader.readHeaders();
        return this.hpackReader.getAndResetHeaderList();
    }

    private void readHeaders(Handler handler, int i3, byte b3, int i4) throws IOException {
        if (i4 == 0) {
            throw Http2.ioException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
        }
        boolean z2 = (b3 & 1) != 0;
        short s2 = (b3 & 8) != 0 ? (short) (this.source.readByte() & 255) : (short) 0;
        if ((b3 & 32) != 0) {
            readPriority(handler, i4);
            i3 -= 5;
        }
        handler.headers(z2, i4, -1, readHeaderBlock(lengthWithoutPadding(i3, b3, s2), s2, b3, i4));
    }

    static int readMedium(BufferedSource bufferedSource) throws IOException {
        return (bufferedSource.readByte() & 255) | ((bufferedSource.readByte() & 255) << 16) | ((bufferedSource.readByte() & 255) << 8);
    }

    private void readPing(Handler handler, int i3, byte b3, int i4) throws IOException {
        if (i3 != 8) {
            throw Http2.ioException("TYPE_PING length != 8: %s", Integer.valueOf(i3));
        }
        if (i4 != 0) {
            throw Http2.ioException("TYPE_PING streamId != 0", new Object[0]);
        }
        handler.ping((b3 & 1) != 0, this.source.readInt(), this.source.readInt());
    }

    private void readPriority(Handler handler, int i3) throws IOException {
        int i4 = this.source.readInt();
        handler.priority(i3, i4 & Integer.MAX_VALUE, (this.source.readByte() & 255) + 1, (Integer.MIN_VALUE & i4) != 0);
    }

    private void readPriority(Handler handler, int i3, byte b3, int i4) throws IOException {
        if (i3 != 5) {
            throw Http2.ioException("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i3));
        }
        if (i4 == 0) {
            throw Http2.ioException("TYPE_PRIORITY streamId == 0", new Object[0]);
        }
        readPriority(handler, i4);
    }

    private void readPushPromise(Handler handler, int i3, byte b3, int i4) throws IOException {
        if (i4 == 0) {
            throw Http2.ioException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
        }
        short s2 = (b3 & 8) != 0 ? (short) (this.source.readByte() & 255) : (short) 0;
        handler.pushPromise(i4, this.source.readInt() & Integer.MAX_VALUE, readHeaderBlock(lengthWithoutPadding(i3 - 4, b3, s2), s2, b3, i4));
    }

    private void readRstStream(Handler handler, int i3, byte b3, int i4) throws IOException {
        if (i3 != 4) {
            throw Http2.ioException("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i3));
        }
        if (i4 == 0) {
            throw Http2.ioException("TYPE_RST_STREAM streamId == 0", new Object[0]);
        }
        int i5 = this.source.readInt();
        ErrorCode errorCodeFromHttp2 = ErrorCode.fromHttp2(i5);
        if (errorCodeFromHttp2 == null) {
            throw Http2.ioException("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(i5));
        }
        handler.rstStream(i4, errorCodeFromHttp2);
    }

    private void readSettings(Handler handler, int i3, byte b3, int i4) throws IOException {
        if (i4 != 0) {
            throw Http2.ioException("TYPE_SETTINGS streamId != 0", new Object[0]);
        }
        if ((b3 & 1) != 0) {
            if (i3 != 0) {
                throw Http2.ioException("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
            }
            handler.ackSettings();
            return;
        }
        if (i3 % 6 != 0) {
            throw Http2.ioException("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i3));
        }
        Settings settings = new Settings();
        for (int i5 = 0; i5 < i3; i5 += 6) {
            int i6 = this.source.readShort() & 65535;
            int i7 = this.source.readInt();
            if (i6 == 2) {
                if (i7 != 0 && i7 != 1) {
                    throw Http2.ioException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                }
            } else if (i6 == 3) {
                i6 = 4;
            } else if (i6 != 4) {
                if (i6 == 5 && (i7 < 16384 || i7 > 16777215)) {
                    throw Http2.ioException("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(i7));
                }
            } else {
                if (i7 < 0) {
                    throw Http2.ioException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                }
                i6 = 7;
            }
            settings.set(i6, i7);
        }
        handler.settings(false, settings);
    }

    private void readWindowUpdate(Handler handler, int i3, byte b3, int i4) throws IOException {
        if (i3 != 4) {
            throw Http2.ioException("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i3));
        }
        long j3 = ((long) this.source.readInt()) & 2147483647L;
        if (j3 == 0) {
            throw Http2.ioException("windowSizeIncrement was 0", Long.valueOf(j3));
        }
        handler.windowUpdate(i4, j3);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.source.close();
    }

    public boolean nextFrame(boolean z2, Handler handler) throws IOException {
        try {
            this.source.require(9L);
            int medium = readMedium(this.source);
            if (medium < 0 || medium > 16384) {
                throw Http2.ioException("FRAME_SIZE_ERROR: %s", Integer.valueOf(medium));
            }
            byte b3 = (byte) (this.source.readByte() & 255);
            if (z2 && b3 != 4) {
                throw Http2.ioException("Expected a SETTINGS frame but was %s", Byte.valueOf(b3));
            }
            byte b4 = (byte) (this.source.readByte() & 255);
            int i3 = this.source.readInt() & Integer.MAX_VALUE;
            Logger logger2 = logger;
            if (logger2.isLoggable(Level.FINE)) {
                logger2.fine(Http2.frameLog(true, i3, medium, b3, b4));
            }
            switch (b3) {
                case 0:
                    readData(handler, medium, b4, i3);
                    return true;
                case 1:
                    readHeaders(handler, medium, b4, i3);
                    return true;
                case 2:
                    readPriority(handler, medium, b4, i3);
                    return true;
                case 3:
                    readRstStream(handler, medium, b4, i3);
                    return true;
                case 4:
                    readSettings(handler, medium, b4, i3);
                    return true;
                case 5:
                    readPushPromise(handler, medium, b4, i3);
                    return true;
                case 6:
                    readPing(handler, medium, b4, i3);
                    return true;
                case 7:
                    readGoAway(handler, medium, b4, i3);
                    return true;
                case 8:
                    readWindowUpdate(handler, medium, b4, i3);
                    return true;
                default:
                    this.source.skip(medium);
                    return true;
            }
        } catch (IOException unused) {
            return false;
        }
    }

    public void readConnectionPreface(Handler handler) throws IOException {
        if (this.client) {
            if (!nextFrame(true, handler)) {
                throw Http2.ioException("Required SETTINGS preface not received", new Object[0]);
            }
            return;
        }
        BufferedSource bufferedSource = this.source;
        ByteString byteString = Http2.CONNECTION_PREFACE;
        ByteString byteString2 = bufferedSource.readByteString(byteString.size());
        Logger logger2 = logger;
        if (logger2.isLoggable(Level.FINE)) {
            logger2.fine(Util.format("<< CONNECTION %s", byteString2.hex()));
        }
        if (!byteString.equals(byteString2)) {
            throw Http2.ioException("Expected a connection header but was %s", byteString2.utf8());
        }
    }
}
