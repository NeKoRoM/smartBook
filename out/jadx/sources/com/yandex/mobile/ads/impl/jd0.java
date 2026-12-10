package com.yandex.mobile.ads.impl;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Source;
import okio.Timeout;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class jd0 implements Closeable {

    /* JADX INFO: renamed from: f */
    @NotNull
    private static final Logger f154164f;

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f154165g = 0;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final BufferedSource f154166b;

    /* JADX INFO: renamed from: c */
    private final boolean f154167c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C21861b f154168d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final hc0.C21724a f154169e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jd0$a */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C21860a {
        /* JADX INFO: renamed from: a */
        public static int m137745a(int i3, int i4, int i5) throws IOException {
            if ((i4 & 8) != 0) {
                i3--;
            }
            if (i5 <= i3) {
                return i3 - i5;
            }
            throw new IOException("PROTOCOL_ERROR padding " + i5 + " > remaining length " + i3);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public static Logger m137746a() {
            return jd0.f154164f;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jd0$b */
    /* JADX INFO: loaded from: classes.dex */
    public static final class C21861b implements Source {

        /* JADX INFO: renamed from: b */
        @NotNull
        private final BufferedSource f154170b;

        /* JADX INFO: renamed from: c */
        private int f154171c;

        /* JADX INFO: renamed from: d */
        private int f154172d;

        /* JADX INFO: renamed from: e */
        private int f154173e;

        /* JADX INFO: renamed from: f */
        private int f154174f;

        /* JADX INFO: renamed from: g */
        private int f154175g;

        public C21861b(@NotNull BufferedSource source) {
            Intrinsics.m151744j(source, "source");
            this.f154170b = source;
        }

        /* JADX INFO: renamed from: b */
        private final void m137747b() throws IOException {
            int i3 = this.f154173e;
            int iM141830a = v12.m141830a(this.f154170b);
            this.f154174f = iM141830a;
            this.f154171c = iM141830a;
            int iM141821a = v12.m141821a(this.f154170b.readByte());
            this.f154172d = v12.m141821a(this.f154170b.readByte());
            int i4 = jd0.f154165g;
            if (C21860a.m137746a().isLoggable(Level.FINE)) {
                Logger loggerM137746a = C21860a.m137746a();
                cd0 cd0Var = cd0.f150935a;
                int i5 = this.f154173e;
                int i6 = this.f154171c;
                int i7 = this.f154172d;
                cd0Var.getClass();
                loggerM137746a.fine(cd0.m134875a(true, i5, i6, iM141821a, i7));
            }
            int i8 = this.f154170b.readInt() & Integer.MAX_VALUE;
            this.f154173e = i8;
            if (iM141821a == 9) {
                if (i8 != i3) {
                    throw new IOException("TYPE_CONTINUATION streamId changed");
                }
            } else {
                throw new IOException(iM141821a + " != TYPE_CONTINUATION");
            }
        }

        /* JADX INFO: renamed from: a */
        public final int m137748a() {
            return this.f154174f;
        }

        /* JADX INFO: renamed from: a */
        public final void m137749a(int i3) {
            this.f154172d = i3;
        }

        /* JADX INFO: renamed from: b */
        public final void m137750b(int i3) {
            this.f154174f = i3;
        }

        /* JADX INFO: renamed from: c */
        public final void m137751c(int i3) {
            this.f154171c = i3;
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
        }

        /* JADX INFO: renamed from: d */
        public final void m137752d(int i3) {
            this.f154175g = i3;
        }

        /* JADX INFO: renamed from: e */
        public final void m137753e(int i3) {
            this.f154173e = i3;
        }

        @Override // okio.Source
        public final long read(@NotNull Buffer sink, long j3) throws IOException {
            Intrinsics.m151744j(sink, "sink");
            while (true) {
                int i3 = this.f154174f;
                if (i3 != 0) {
                    long j4 = this.f154170b.read(sink, Math.min(j3, i3));
                    if (j4 == -1) {
                        return -1L;
                    }
                    this.f154174f -= (int) j4;
                    return j4;
                }
                this.f154170b.skip(this.f154175g);
                this.f154175g = 0;
                if ((this.f154172d & 4) != 0) {
                    return -1L;
                }
                m137747b();
            }
        }

        @Override // okio.Source
        @NotNull
        /* JADX INFO: renamed from: timeout */
        public final Timeout getTimeout() {
            return this.f154170b.getTimeout();
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jd0$c */
    /* JADX INFO: loaded from: classes9.dex */
    public interface InterfaceC21862c {
        /* JADX INFO: renamed from: a */
        void mo135422a(int i3, int i4, @NotNull BufferedSource bufferedSource, boolean z2) throws IOException;

        /* JADX INFO: renamed from: a */
        void mo135423a(int i3, int i4, boolean z2);

        /* JADX INFO: renamed from: a */
        void mo135424a(int i3, long j3);

        /* JADX INFO: renamed from: a */
        void mo135425a(int i3, @NotNull g20 g20Var);

        /* JADX INFO: renamed from: a */
        void mo135426a(int i3, @NotNull g20 g20Var, @NotNull ByteString byteString);

        /* JADX INFO: renamed from: a */
        void mo135427a(int i3, @NotNull List list) throws IOException;

        /* JADX INFO: renamed from: a */
        void mo135428a(@NotNull fr1 fr1Var);

        /* JADX INFO: renamed from: a */
        void mo135429a(boolean z2, int i3, @NotNull List list);
    }

    static {
        Logger logger = Logger.getLogger(cd0.class.getName());
        Intrinsics.m151743i(logger, "getLogger(...)");
        f154164f = logger;
    }

    public jd0(@NotNull BufferedSource source, boolean z2) {
        Intrinsics.m151744j(source, "source");
        this.f154166b = source;
        this.f154167c = z2;
        C21861b c21861b = new C21861b(source);
        this.f154168d = c21861b;
        this.f154169e = new hc0.C21724a(c21861b);
    }

    /* JADX INFO: renamed from: a */
    private final void m137737a(InterfaceC21862c interfaceC21862c, int i3, int i4) throws IOException {
        if (i3 < 8) {
            throw new IOException("TYPE_GOAWAY length < 8: " + i3);
        }
        if (i4 != 0) {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
        int i5 = this.f154166b.readInt();
        int i6 = this.f154166b.readInt();
        int i7 = i3 - 8;
        g20.f152614c.getClass();
        g20 g20VarM136539a = g20.C21644a.m136539a(i6);
        if (g20VarM136539a == null) {
            throw new IOException("TYPE_GOAWAY unexpected error code: " + i6);
        }
        ByteString byteString = ByteString.EMPTY;
        if (i7 > 0) {
            byteString = this.f154166b.readByteString(i7);
        }
        interfaceC21862c.mo135426a(i5, g20VarM136539a, byteString);
    }

    /* JADX INFO: renamed from: a */
    private final void m137738a(InterfaceC21862c interfaceC21862c, int i3, int i4, int i5) throws IOException {
        if (i3 == 8) {
            if (i5 != 0) {
                throw new IOException("TYPE_PING streamId != 0");
            }
            interfaceC21862c.mo135423a(this.f154166b.readInt(), this.f154166b.readInt(), (i4 & 1) != 0);
        } else {
            throw new IOException("TYPE_PING length != 8: " + i3);
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m137739b(InterfaceC21862c interfaceC21862c, int i3, int i4) throws IOException {
        if (i3 != 5) {
            throw new IOException("TYPE_PRIORITY length: " + i3 + " != 5");
        }
        if (i4 == 0) {
            throw new IOException("TYPE_PRIORITY streamId == 0");
        }
        this.f154166b.readInt();
        this.f154166b.readByte();
        byte[] bArr = v12.f159682a;
        interfaceC21862c.getClass();
    }

    /* JADX INFO: renamed from: b */
    private final void m137740b(InterfaceC21862c interfaceC21862c, int i3, int i4, int i5) throws IOException {
        if (i5 != 0) {
            throw new IOException("TYPE_SETTINGS streamId != 0");
        }
        if ((i4 & 1) != 0) {
            if (i3 != 0) {
                throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
            }
            interfaceC21862c.getClass();
            return;
        }
        if (i3 % 6 != 0) {
            throw new IOException("TYPE_SETTINGS length % 6 != 0: " + i3);
        }
        fr1 fr1Var = new fr1();
        IntProgression intProgressionT = RangesKt.m151919t(RangesKt.m151920u(0, i3), 6);
        int first = intProgressionT.getFirst();
        int last = intProgressionT.getLast();
        int step = intProgressionT.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                int iM141831a = v12.m141831a(this.f154166b.readShort());
                int i6 = this.f154166b.readInt();
                if (iM141831a != 2) {
                    if (iM141831a == 3) {
                        iM141831a = 4;
                    } else if (iM141831a != 4) {
                        if (iM141831a == 5 && (i6 < 16384 || i6 > 16777215)) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: " + i6);
                        }
                    } else {
                        if (i6 < 0) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                        }
                        iM141831a = 7;
                    }
                } else if (i6 != 0 && i6 != 1) {
                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                }
                fr1Var.m136435a(iM141831a, i6);
                if (first != last) {
                    first += step;
                }
            }
        }
        interfaceC21862c.mo135428a(fr1Var);
    }

    /* JADX INFO: renamed from: c */
    private final void m137741c(InterfaceC21862c interfaceC21862c, int i3, int i4) throws IOException {
        if (i3 != 4) {
            throw new IOException("TYPE_RST_STREAM length: " + i3 + " != 4");
        }
        if (i4 == 0) {
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        }
        int i5 = this.f154166b.readInt();
        g20.f152614c.getClass();
        g20 g20VarM136539a = g20.C21644a.m136539a(i5);
        if (g20VarM136539a != null) {
            interfaceC21862c.mo135425a(i4, g20VarM136539a);
            return;
        }
        throw new IOException("TYPE_RST_STREAM unexpected error code: " + i5);
    }

    /* JADX INFO: renamed from: d */
    private final void m137742d(InterfaceC21862c interfaceC21862c, int i3, int i4) throws IOException {
        if (i3 != 4) {
            throw new IOException("TYPE_WINDOW_UPDATE length !=4: " + i3);
        }
        long jM141832a = v12.m141832a(this.f154166b.readInt());
        if (jM141832a == 0) {
            throw new IOException("windowSizeIncrement was 0");
        }
        interfaceC21862c.mo135424a(i4, jM141832a);
    }

    /* JADX INFO: renamed from: a */
    public final void m137743a(@NotNull InterfaceC21862c handler) throws IOException {
        Intrinsics.m151744j(handler, "handler");
        if (this.f154167c) {
            if (!m137744a(true, handler)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        BufferedSource bufferedSource = this.f154166b;
        ByteString byteString = cd0.f150936b;
        ByteString byteString2 = bufferedSource.readByteString(byteString.size());
        Logger logger = f154164f;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(v12.m141839a("<< CONNECTION " + byteString2.hex(), new Object[0]));
        }
        if (Intrinsics.m151739e(byteString, byteString2)) {
            return;
        }
        throw new IOException("Expected a connection header but was " + byteString2.utf8());
    }

    /* JADX INFO: renamed from: a */
    public final boolean m137744a(boolean z2, @NotNull InterfaceC21862c handler) throws IOException {
        int i3;
        Intrinsics.m151744j(handler, "handler");
        try {
            this.f154166b.require(9L);
            int iM141830a = v12.m141830a(this.f154166b);
            if (iM141830a > 16384) {
                throw new IOException("FRAME_SIZE_ERROR: " + iM141830a);
            }
            int iM141821a = v12.m141821a(this.f154166b.readByte());
            int iM141821a2 = v12.m141821a(this.f154166b.readByte());
            int i4 = this.f154166b.readInt() & Integer.MAX_VALUE;
            Logger logger = f154164f;
            if (logger.isLoggable(Level.FINE)) {
                cd0.f150935a.getClass();
                logger.fine(cd0.m134875a(true, i4, iM141830a, iM141821a, iM141821a2));
            }
            if (z2 && iM141821a != 4) {
                cd0.f150935a.getClass();
                throw new IOException("Expected a SETTINGS frame but was " + cd0.m134874a(iM141821a));
            }
            switch (iM141821a) {
                case 0:
                    if (i4 == 0) {
                        throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
                    }
                    boolean z3 = (iM141821a2 & 1) != 0;
                    if ((iM141821a2 & 32) != 0) {
                        throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
                    }
                    i3 = (iM141821a2 & 8) != 0 ? this.f154166b.readByte() & 255 : 0;
                    handler.mo135422a(i4, C21860a.m137745a(iM141830a, iM141821a2, i3), this.f154166b, z3);
                    this.f154166b.skip(i3);
                    return true;
                case 1:
                    if (i4 == 0) {
                        throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
                    }
                    boolean z4 = (iM141821a2 & 1) != 0;
                    i3 = (iM141821a2 & 8) != 0 ? this.f154166b.readByte() & 255 : 0;
                    if ((iM141821a2 & 32) != 0) {
                        this.f154166b.readInt();
                        this.f154166b.readByte();
                        handler.getClass();
                        iM141830a -= 5;
                    }
                    this.f154168d.m137750b(C21860a.m137745a(iM141830a, iM141821a2, i3));
                    C21861b c21861b = this.f154168d;
                    c21861b.m137751c(c21861b.m137748a());
                    this.f154168d.m137752d(i3);
                    this.f154168d.m137749a(iM141821a2);
                    this.f154168d.m137753e(i4);
                    this.f154169e.m136957c();
                    handler.mo135429a(z4, i4, this.f154169e.m136955a());
                    return true;
                case 2:
                    m137739b(handler, iM141830a, i4);
                    return true;
                case 3:
                    m137741c(handler, iM141830a, i4);
                    return true;
                case 4:
                    m137740b(handler, iM141830a, iM141821a2, i4);
                    return true;
                case 5:
                    if (i4 == 0) {
                        throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
                    }
                    i3 = (iM141821a2 & 8) != 0 ? this.f154166b.readByte() & 255 : 0;
                    int i5 = this.f154166b.readInt() & Integer.MAX_VALUE;
                    this.f154168d.m137750b(C21860a.m137745a(iM141830a - 4, iM141821a2, i3));
                    C21861b c21861b2 = this.f154168d;
                    c21861b2.m137751c(c21861b2.m137748a());
                    this.f154168d.m137752d(i3);
                    this.f154168d.m137749a(iM141821a2);
                    this.f154168d.m137753e(i4);
                    this.f154169e.m136957c();
                    handler.mo135427a(i5, this.f154169e.m136955a());
                    return true;
                case 6:
                    m137738a(handler, iM141830a, iM141821a2, i4);
                    return true;
                case 7:
                    m137737a(handler, iM141830a, i4);
                    return true;
                case 8:
                    m137742d(handler, iM141830a, i4);
                    return true;
                default:
                    this.f154166b.skip(iM141830a);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f154166b.close();
    }
}
