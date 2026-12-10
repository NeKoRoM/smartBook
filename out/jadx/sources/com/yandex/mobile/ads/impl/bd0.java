package com.yandex.mobile.ads.impl;

import com.kursx.smartbook.p211db.model.Word;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ForwardingTimeout;
import okio.Sink;
import okio.Source;
import okio.Timeout;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class bd0 implements n20 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final k81 f150318a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ph1 f150319b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final BufferedSource f150320c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final BufferedSink f150321d;

    /* JADX INFO: renamed from: e */
    private int f150322e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final ob0 f150323f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private nb0 f150324g;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bd0$a */
    /* JADX INFO: loaded from: classes.dex */
    private abstract class AbstractC21326a implements Source {

        /* JADX INFO: renamed from: b */
        @NotNull
        private final ForwardingTimeout f150325b;

        /* JADX INFO: renamed from: c */
        private boolean f150326c;

        public AbstractC21326a() {
            this.f150325b = new ForwardingTimeout(bd0.this.f150320c.getTimeout());
        }

        /* JADX INFO: renamed from: a */
        protected final boolean m134346a() {
            return this.f150326c;
        }

        /* JADX INFO: renamed from: b */
        public final void m134347b() {
            if (bd0.this.f150322e == 6) {
                return;
            }
            if (bd0.this.f150322e == 5) {
                bd0.m134327a(bd0.this, this.f150325b);
                bd0.this.f150322e = 6;
            } else {
                throw new IllegalStateException("state: " + bd0.this.f150322e);
            }
        }

        /* JADX INFO: renamed from: c */
        protected final void m134348c() {
            this.f150326c = true;
        }

        @Override // okio.Source
        public long read(@NotNull Buffer sink, long j3) throws IOException {
            Intrinsics.m151744j(sink, "sink");
            try {
                return bd0.this.f150320c.read(sink, j3);
            } catch (IOException e3) {
                bd0.this.mo134344c().m139826j();
                m134347b();
                throw e3;
            }
        }

        @Override // okio.Source
        @NotNull
        /* JADX INFO: renamed from: timeout */
        public final Timeout getTimeout() {
            return this.f150325b;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bd0$b */
    /* JADX INFO: loaded from: classes12.dex */
    @SourceDebugExtension
    private final class C21327b implements Sink {

        /* JADX INFO: renamed from: b */
        @NotNull
        private final ForwardingTimeout f150328b;

        /* JADX INFO: renamed from: c */
        private boolean f150329c;

        public C21327b() {
            this.f150328b = new ForwardingTimeout(bd0.this.f150321d.getTimeout());
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public final synchronized void close() {
            if (this.f150329c) {
                return;
            }
            this.f150329c = true;
            bd0.this.f150321d.writeUtf8("0\r\n\r\n");
            bd0.m134327a(bd0.this, this.f150328b);
            bd0.this.f150322e = 3;
        }

        @Override // okio.Sink, java.io.Flushable
        public final synchronized void flush() {
            if (this.f150329c) {
                return;
            }
            bd0.this.f150321d.flush();
        }

        @Override // okio.Sink
        @NotNull
        /* JADX INFO: renamed from: timeout */
        public final Timeout getTimeout() {
            return this.f150328b;
        }

        @Override // okio.Sink
        public final void write(@NotNull Buffer source, long j3) throws IOException {
            Intrinsics.m151744j(source, "source");
            if (this.f150329c) {
                throw new IllegalStateException("closed");
            }
            if (j3 == 0) {
                return;
            }
            bd0.this.f150321d.writeHexadecimalUnsignedLong(j3);
            bd0.this.f150321d.writeUtf8("\r\n");
            bd0.this.f150321d.write(source, j3);
            bd0.this.f150321d.writeUtf8("\r\n");
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bd0$c */
    /* JADX INFO: loaded from: classes13.dex */
    @SourceDebugExtension
    private final class C21328c extends AbstractC21326a {

        /* JADX INFO: renamed from: e */
        @NotNull
        private final be0 f150331e;

        /* JADX INFO: renamed from: f */
        private long f150332f;

        /* JADX INFO: renamed from: g */
        private boolean f150333g;

        /* JADX INFO: renamed from: h */
        final /* synthetic */ bd0 f150334h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21328c(bd0 bd0Var, @NotNull be0 url) {
            super();
            Intrinsics.m151744j(url, "url");
            this.f150334h = bd0Var;
            this.f150331e = url;
            this.f150332f = -1L;
            this.f150333g = true;
        }

        /* JADX INFO: renamed from: d */
        private final void m134349d() throws IOException {
            if (this.f150332f != -1) {
                this.f150334h.f150320c.readUtf8LineStrict();
            }
            try {
                this.f150332f = this.f150334h.f150320c.readHexadecimalUnsignedLong();
                String string = StringsKt.m158044o1(this.f150334h.f150320c.readUtf8LineStrict()).toString();
                if (this.f150332f < 0 || (string.length() > 0 && !StringsKt.m157971R(string, Word.TAGS_SPLITTER, false, 2, null))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f150332f + string + "\"");
                }
                if (this.f150332f == 0) {
                    this.f150333g = false;
                    bd0 bd0Var = this.f150334h;
                    bd0Var.f150324g = bd0Var.f150323f.m139399a();
                    k81 k81Var = this.f150334h.f150318a;
                    Intrinsics.m151741g(k81Var);
                    InterfaceC21562eq interfaceC21562eqM138056h = k81Var.m138056h();
                    be0 be0Var = this.f150331e;
                    nb0 nb0Var = this.f150334h.f150324g;
                    Intrinsics.m151741g(nb0Var);
                    td0.m141059a(interfaceC21562eqM138056h, be0Var, nb0Var);
                    m134347b();
                }
            } catch (NumberFormatException e3) {
                throw new ProtocolException(e3.getMessage());
            }
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (m134346a()) {
                return;
            }
            if (this.f150333g) {
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                byte[] bArr = v12.f159682a;
                Intrinsics.m151744j(this, "<this>");
                Intrinsics.m151744j(timeUnit, "timeUnit");
                try {
                    if (!v12.m141849a(this, 100, timeUnit)) {
                        this.f150334h.mo134344c().m139826j();
                        m134347b();
                    }
                } catch (IOException unused) {
                }
            }
            m134348c();
        }

        @Override // com.yandex.mobile.ads.impl.bd0.AbstractC21326a, okio.Source
        public final long read(@NotNull Buffer sink, long j3) throws IOException {
            Intrinsics.m151744j(sink, "sink");
            if (j3 < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + j3).toString());
            }
            if (m134346a()) {
                throw new IllegalStateException("closed");
            }
            if (!this.f150333g) {
                return -1L;
            }
            long j4 = this.f150332f;
            if (j4 == 0 || j4 == -1) {
                m134349d();
                if (!this.f150333g) {
                    return -1L;
                }
            }
            long j5 = super.read(sink, Math.min(j3, this.f150332f));
            if (j5 != -1) {
                this.f150332f -= j5;
                return j5;
            }
            this.f150334h.mo134344c().m139826j();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            m134347b();
            throw protocolException;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bd0$d */
    @SourceDebugExtension
    private final class C21329d extends AbstractC21326a {

        /* JADX INFO: renamed from: e */
        private long f150335e;

        public C21329d(long j3) {
            super();
            this.f150335e = j3;
            if (j3 == 0) {
                m134347b();
            }
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (m134346a()) {
                return;
            }
            if (this.f150335e != 0) {
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                byte[] bArr = v12.f159682a;
                Intrinsics.m151744j(this, "<this>");
                Intrinsics.m151744j(timeUnit, "timeUnit");
                try {
                    if (!v12.m141849a(this, 100, timeUnit)) {
                        bd0.this.mo134344c().m139826j();
                        m134347b();
                    }
                } catch (IOException unused) {
                }
            }
            m134348c();
        }

        @Override // com.yandex.mobile.ads.impl.bd0.AbstractC21326a, okio.Source
        public final long read(@NotNull Buffer sink, long j3) throws IOException {
            Intrinsics.m151744j(sink, "sink");
            if (j3 < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + j3).toString());
            }
            if (m134346a()) {
                throw new IllegalStateException("closed");
            }
            long j4 = this.f150335e;
            if (j4 == 0) {
                return -1L;
            }
            long j5 = super.read(sink, Math.min(j4, j3));
            if (j5 == -1) {
                bd0.this.mo134344c().m139826j();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                m134347b();
                throw protocolException;
            }
            long j6 = this.f150335e - j5;
            this.f150335e = j6;
            if (j6 == 0) {
                m134347b();
            }
            return j5;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bd0$e */
    /* JADX INFO: loaded from: classes10.dex */
    @SourceDebugExtension
    private final class C21330e implements Sink {

        /* JADX INFO: renamed from: b */
        @NotNull
        private final ForwardingTimeout f150337b;

        /* JADX INFO: renamed from: c */
        private boolean f150338c;

        public C21330e() {
            this.f150337b = new ForwardingTimeout(bd0.this.f150321d.getTimeout());
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f150338c) {
                return;
            }
            this.f150338c = true;
            bd0.m134327a(bd0.this, this.f150337b);
            bd0.this.f150322e = 3;
        }

        @Override // okio.Sink, java.io.Flushable
        public final void flush() throws IOException {
            if (this.f150338c) {
                return;
            }
            bd0.this.f150321d.flush();
        }

        @Override // okio.Sink
        @NotNull
        /* JADX INFO: renamed from: timeout */
        public final Timeout getTimeout() {
            return this.f150337b;
        }

        @Override // okio.Sink
        public final void write(@NotNull Buffer source, long j3) throws IOException {
            Intrinsics.m151744j(source, "source");
            if (this.f150338c) {
                throw new IllegalStateException("closed");
            }
            long size = source.size();
            byte[] bArr = v12.f159682a;
            if (j3 < 0 || 0 > size || size < j3) {
                throw new ArrayIndexOutOfBoundsException();
            }
            bd0.this.f150321d.write(source, j3);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bd0$f */
    /* JADX INFO: loaded from: classes6.dex */
    @SourceDebugExtension
    private final class C21331f extends AbstractC21326a {

        /* JADX INFO: renamed from: e */
        private boolean f150340e;

        public C21331f(bd0 bd0Var) {
            super();
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (m134346a()) {
                return;
            }
            if (!this.f150340e) {
                m134347b();
            }
            m134348c();
        }

        @Override // com.yandex.mobile.ads.impl.bd0.AbstractC21326a, okio.Source
        public final long read(@NotNull Buffer sink, long j3) throws IOException {
            Intrinsics.m151744j(sink, "sink");
            if (j3 < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + j3).toString());
            }
            if (m134346a()) {
                throw new IllegalStateException("closed");
            }
            if (this.f150340e) {
                return -1L;
            }
            long j4 = super.read(sink, j3);
            if (j4 != -1) {
                return j4;
            }
            this.f150340e = true;
            m134347b();
            return -1L;
        }
    }

    public bd0(@Nullable k81 k81Var, @NotNull ph1 connection, @NotNull BufferedSource source, @NotNull BufferedSink sink) {
        Intrinsics.m151744j(connection, "connection");
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(sink, "sink");
        this.f150318a = k81Var;
        this.f150319b = connection;
        this.f150320c = source;
        this.f150321d = sink;
        this.f150323f = new ob0(source);
    }

    /* JADX INFO: renamed from: a */
    private final Source m134323a(long j3) {
        int i3 = this.f150322e;
        if (i3 == 4) {
            this.f150322e = 5;
            return new C21329d(j3);
        }
        throw new IllegalStateException(("state: " + i3).toString());
    }

    /* JADX INFO: renamed from: a */
    private final Source m134324a(be0 be0Var) {
        int i3 = this.f150322e;
        if (i3 == 4) {
            this.f150322e = 5;
            return new C21328c(this, be0Var);
        }
        throw new IllegalStateException(("state: " + i3).toString());
    }

    /* JADX INFO: renamed from: a */
    public static final void m134327a(bd0 bd0Var, ForwardingTimeout forwardingTimeout) {
        bd0Var.getClass();
        Timeout delegate = forwardingTimeout.getDelegate();
        forwardingTimeout.setDelegate(Timeout.NONE);
        delegate.clearDeadline();
        delegate.clearTimeout();
    }

    /* JADX INFO: renamed from: d */
    private final Sink m134331d() {
        int i3 = this.f150322e;
        if (i3 == 1) {
            this.f150322e = 2;
            return new C21327b();
        }
        throw new IllegalStateException(("state: " + i3).toString());
    }

    /* JADX INFO: renamed from: e */
    private final Sink m134333e() {
        int i3 = this.f150322e;
        if (i3 == 1) {
            this.f150322e = 2;
            return new C21330e();
        }
        throw new IllegalStateException(("state: " + i3).toString());
    }

    /* JADX INFO: renamed from: f */
    private final Source m134335f() {
        int i3 = this.f150322e;
        if (i3 == 4) {
            this.f150322e = 5;
            this.f150319b.m139826j();
            return new C21331f(this);
        }
        throw new IllegalStateException(("state: " + i3).toString());
    }

    @Override // com.yandex.mobile.ads.impl.n20
    @Nullable
    /* JADX INFO: renamed from: a */
    public final ik1.C21802a mo134336a(boolean z2) {
        int i3 = this.f150322e;
        if (i3 != 1 && i3 != 3) {
            throw new IllegalStateException(("state: " + i3).toString());
        }
        try {
            rv1 rv1VarM140511a = rv1.C22409a.m140511a(this.f150323f.m139400b());
            ik1.C21802a c21802aM137528a = new ik1.C21802a().m137524a(rv1VarM140511a.f158015a).m137521a(rv1VarM140511a.f158016b).m137529a(rv1VarM140511a.f158017c).m137528a(this.f150323f.m139399a());
            if (z2 && rv1VarM140511a.f158016b == 100) {
                return null;
            }
            if (rv1VarM140511a.f158016b == 100) {
                this.f150322e = 3;
                return c21802aM137528a;
            }
            this.f150322e = 4;
            return c21802aM137528a;
        } catch (EOFException e3) {
            throw new IOException("unexpected end of stream on " + this.f150319b.m139827k().m136764a().m141964k().m134369j(), e3);
        }
    }

    @Override // com.yandex.mobile.ads.impl.n20
    @NotNull
    /* JADX INFO: renamed from: a */
    public final Sink mo134337a(@NotNull lj1 request, long j3) {
        Intrinsics.m151744j(request, "request");
        if (request.m138594a() != null) {
            request.m138594a().getClass();
        }
        if (StringsKt.m157954A("chunked", request.m138595a("Transfer-Encoding"), true)) {
            return m134331d();
        }
        if (j3 != -1) {
            return m134333e();
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // com.yandex.mobile.ads.impl.n20
    @NotNull
    /* JADX INFO: renamed from: a */
    public final Source mo134338a(@NotNull ik1 response) {
        Intrinsics.m151744j(response, "response");
        if (!td0.m141061a(response)) {
            return m134323a(0L);
        }
        if (StringsKt.m157954A("chunked", ik1.m137503a(response, "Transfer-Encoding"), true)) {
            return m134324a(response.m137518o().m138601g());
        }
        long jM141833a = v12.m141833a(response);
        return jM141833a != -1 ? m134323a(jM141833a) : m134335f();
    }

    @Override // com.yandex.mobile.ads.impl.n20
    /* JADX INFO: renamed from: a */
    public final void mo134339a() {
        this.f150321d.flush();
    }

    @Override // com.yandex.mobile.ads.impl.n20
    /* JADX INFO: renamed from: a */
    public final void mo134340a(@NotNull lj1 request) {
        Intrinsics.m151744j(request, "request");
        Proxy.Type proxyType = this.f150319b.m139827k().m136765b().type();
        Intrinsics.m151743i(proxyType, "type(...)");
        Intrinsics.m151744j(request, "request");
        Intrinsics.m151744j(proxyType, "proxyType");
        StringBuilder sb = new StringBuilder();
        sb.append(request.m138600f());
        sb.append(' ');
        if (request.m138599e() || proxyType != Proxy.Type.HTTP) {
            sb.append(rj1.m140351a(request.m138601g()));
        } else {
            sb.append(request.m138601g());
        }
        sb.append(" HTTP/1.1");
        String string = sb.toString();
        Intrinsics.m151743i(string, "toString(...)");
        m134341a(request.m138598d(), string);
    }

    /* JADX INFO: renamed from: a */
    public final void m134341a(@NotNull nb0 headers, @NotNull String requestLine) {
        Intrinsics.m151744j(headers, "headers");
        Intrinsics.m151744j(requestLine, "requestLine");
        int i3 = this.f150322e;
        if (i3 != 0) {
            throw new IllegalStateException(("state: " + i3).toString());
        }
        this.f150321d.writeUtf8(requestLine).writeUtf8("\r\n");
        int size = headers.size();
        for (int i4 = 0; i4 < size; i4++) {
            this.f150321d.writeUtf8(headers.m139095a(i4)).writeUtf8(": ").writeUtf8(headers.m139098b(i4)).writeUtf8("\r\n");
        }
        this.f150321d.writeUtf8("\r\n");
        this.f150322e = 1;
    }

    @Override // com.yandex.mobile.ads.impl.n20
    /* JADX INFO: renamed from: b */
    public final long mo134342b(@NotNull ik1 response) {
        Intrinsics.m151744j(response, "response");
        if (!td0.m141061a(response)) {
            return 0L;
        }
        if (StringsKt.m157954A("chunked", ik1.m137503a(response, "Transfer-Encoding"), true)) {
            return -1L;
        }
        return v12.m141833a(response);
    }

    @Override // com.yandex.mobile.ads.impl.n20
    /* JADX INFO: renamed from: b */
    public final void mo134343b() throws IOException {
        this.f150321d.flush();
    }

    @Override // com.yandex.mobile.ads.impl.n20
    @NotNull
    /* JADX INFO: renamed from: c */
    public final ph1 mo134344c() {
        return this.f150319b;
    }

    /* JADX INFO: renamed from: c */
    public final void m134345c(@NotNull ik1 response) {
        Intrinsics.m151744j(response, "response");
        long jM141833a = v12.m141833a(response);
        if (jM141833a == -1) {
            return;
        }
        Source sourceM134323a = m134323a(jM141833a);
        v12.m141849a(sourceM134323a, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
        ((C21329d) sourceM134323a).close();
    }

    @Override // com.yandex.mobile.ads.impl.n20
    public final void cancel() {
        this.f150319b.m139812a();
    }
}
