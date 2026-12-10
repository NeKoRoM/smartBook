package com.yandex.mobile.ads.impl;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Buffer;
import okio.BufferedSink;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class ld0 implements Closeable {

    /* JADX INFO: renamed from: h */
    private static final Logger f155044h = Logger.getLogger(cd0.class.getName());

    /* JADX INFO: renamed from: b */
    @NotNull
    private final BufferedSink f155045b;

    /* JADX INFO: renamed from: c */
    private final boolean f155046c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Buffer f155047d;

    /* JADX INFO: renamed from: e */
    private int f155048e;

    /* JADX INFO: renamed from: f */
    private boolean f155049f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final hc0.C21725b f155050g;

    public ld0(@NotNull BufferedSink sink, boolean z2) {
        Intrinsics.m151744j(sink, "sink");
        this.f155045b = sink;
        this.f155046c = z2;
        Buffer buffer = new Buffer();
        this.f155047d = buffer;
        this.f155048e = Http2.INITIAL_MAX_FRAME_SIZE;
        this.f155050g = new hc0.C21725b(buffer);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m138515a() throws IOException {
        try {
            if (this.f155049f) {
                throw new IOException("closed");
            }
            if (this.f155046c) {
                Logger logger = f155044h;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(v12.m141839a(">> CONNECTION " + cd0.f150936b.hex(), new Object[0]));
                }
                this.f155045b.write(cd0.f150936b);
                this.f155045b.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m138516a(int i3, int i4, int i5, int i6) throws IOException {
        Logger logger = f155044h;
        if (logger.isLoggable(Level.FINE)) {
            cd0.f150935a.getClass();
            logger.fine(cd0.m134875a(false, i3, i4, i5, i6));
        }
        int i7 = this.f155048e;
        if (i4 > i7) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + i7 + ": " + i4).toString());
        }
        if ((Integer.MIN_VALUE & i3) != 0) {
            throw new IllegalArgumentException(("reserved bit set: " + i3).toString());
        }
        v12.m141846a(this.f155045b, i4);
        this.f155045b.writeByte(i5 & 255);
        this.f155045b.writeByte(i6 & 255);
        this.f155045b.writeInt(i3 & Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m138517a(int i3, int i4, boolean z2) throws IOException {
        if (this.f155049f) {
            throw new IOException("closed");
        }
        m138516a(0, 8, 6, z2 ? 1 : 0);
        this.f155045b.writeInt(i3);
        this.f155045b.writeInt(i4);
        this.f155045b.flush();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m138518a(int i3, long j3) throws IOException {
        if (this.f155049f) {
            throw new IOException("closed");
        }
        if (j3 == 0 || j3 > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j3).toString());
        }
        m138516a(i3, 4, 8, 0);
        this.f155045b.writeInt((int) j3);
        this.f155045b.flush();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m138519a(int i3, @NotNull g20 errorCode) throws IOException {
        Intrinsics.m151744j(errorCode, "errorCode");
        if (this.f155049f) {
            throw new IOException("closed");
        }
        if (errorCode.m136538a() == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        m138516a(i3, 4, 3, 0);
        this.f155045b.writeInt(errorCode.m136538a());
        this.f155045b.flush();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m138520a(int i3, @NotNull g20 errorCode, @NotNull byte[] debugData) throws IOException {
        try {
            Intrinsics.m151744j(errorCode, "errorCode");
            Intrinsics.m151744j(debugData, "debugData");
            if (this.f155049f) {
                throw new IOException("closed");
            }
            if (errorCode.m136538a() == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
            m138516a(0, debugData.length + 8, 7, 0);
            this.f155045b.writeInt(i3);
            this.f155045b.writeInt(errorCode.m136538a());
            if (!(debugData.length == 0)) {
                this.f155045b.write(debugData);
            }
            this.f155045b.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m138521a(int i3, @NotNull ArrayList headerBlock, boolean z2) throws IOException {
        Intrinsics.m151744j(headerBlock, "headerBlock");
        if (this.f155049f) {
            throw new IOException("closed");
        }
        this.f155050g.m136961a(headerBlock);
        long size = this.f155047d.size();
        long jMin = Math.min(this.f155048e, size);
        int i4 = size == jMin ? 4 : 0;
        if (z2) {
            i4 |= 1;
        }
        m138516a(i3, (int) jMin, 1, i4);
        this.f155045b.write(this.f155047d, jMin);
        if (size > jMin) {
            long j3 = size - jMin;
            while (j3 > 0) {
                long jMin2 = Math.min(this.f155048e, j3);
                j3 -= jMin2;
                m138516a(i3, (int) jMin2, 9, j3 == 0 ? 4 : 0);
                this.f155045b.write(this.f155047d, jMin2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m138522a(@NotNull fr1 peerSettings) throws IOException {
        try {
            Intrinsics.m151744j(peerSettings, "peerSettings");
            if (this.f155049f) {
                throw new IOException("closed");
            }
            this.f155048e = peerSettings.m136438b(this.f155048e);
            if (peerSettings.m136433a() != -1) {
                this.f155050g.m136963b(peerSettings.m136433a());
            }
            m138516a(0, 0, 4, 1);
            this.f155045b.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m138523a(boolean z2, int i3, @Nullable Buffer buffer, int i4) throws IOException {
        if (this.f155049f) {
            throw new IOException("closed");
        }
        m138516a(i3, i4, 0, z2 ? 1 : 0);
        if (i4 > 0) {
            BufferedSink bufferedSink = this.f155045b;
            Intrinsics.m151741g(buffer);
            bufferedSink.write(buffer, i4);
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m138524b() {
        return this.f155048e;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m138525b(@NotNull fr1 settings) throws IOException {
        int i3;
        try {
            Intrinsics.m151744j(settings, "settings");
            if (this.f155049f) {
                throw new IOException("closed");
            }
            int i4 = 0;
            m138516a(0, settings.m136441d() * 6, 4, 0);
            while (i4 < 10) {
                if (settings.m136440c(i4)) {
                    if (i4 != 4) {
                        i3 = i4 != 7 ? i4 : 4;
                    } else {
                        i3 = 3;
                    }
                    this.f155045b.writeShort(i3);
                    this.f155045b.writeInt(settings.m136434a(i4));
                }
                i4++;
            }
            this.f155045b.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        this.f155049f = true;
        this.f155045b.close();
    }

    public final synchronized void flush() throws IOException {
        if (this.f155049f) {
            throw new IOException("closed");
        }
        this.f155045b.flush();
    }
}
