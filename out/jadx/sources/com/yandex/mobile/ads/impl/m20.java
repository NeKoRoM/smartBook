package com.yandex.mobile.ads.impl;

import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Buffer;
import okio.ForwardingSink;
import okio.ForwardingSource;
import okio.Okio;
import okio.Sink;
import okio.Source;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class m20 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final oh1 f155334a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final i20 f155335b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final o20 f155336c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final n20 f155337d;

    /* JADX INFO: renamed from: e */
    private boolean f155338e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final ph1 f155339f;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.m20$a */
    /* JADX INFO: loaded from: classes9.dex */
    @SourceDebugExtension
    private final class C22036a extends ForwardingSink {

        /* JADX INFO: renamed from: b */
        private final long f155340b;

        /* JADX INFO: renamed from: c */
        private boolean f155341c;

        /* JADX INFO: renamed from: d */
        private long f155342d;

        /* JADX INFO: renamed from: e */
        private boolean f155343e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ m20 f155344f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22036a(m20 m20Var, @NotNull Sink delegate, long j3) {
            super(delegate);
            Intrinsics.m151744j(delegate, "delegate");
            this.f155344f = m20Var;
            this.f155340b = j3;
        }

        @Override // okio.ForwardingSink, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.f155343e) {
                return;
            }
            this.f155343e = true;
            long j3 = this.f155340b;
            if (j3 != -1 && this.f155342d != j3) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                if (this.f155341c) {
                    return;
                }
                this.f155341c = true;
                this.f155344f.m138766a(false, true, null);
            } catch (IOException e3) {
                if (this.f155341c) {
                    throw e3;
                }
                this.f155341c = true;
                throw this.f155344f.m138766a(false, true, e3);
            }
        }

        @Override // okio.ForwardingSink, okio.Sink, java.io.Flushable
        public final void flush() throws IOException {
            try {
                super.flush();
            } catch (IOException e3) {
                if (this.f155341c) {
                    throw e3;
                }
                this.f155341c = true;
                throw this.f155344f.m138766a(false, true, e3);
            }
        }

        @Override // okio.ForwardingSink, okio.Sink
        public final void write(@NotNull Buffer source, long j3) throws IOException {
            Intrinsics.m151744j(source, "source");
            if (this.f155343e) {
                throw new IllegalStateException("closed");
            }
            long j4 = this.f155340b;
            if (j4 == -1 || this.f155342d + j3 <= j4) {
                try {
                    super.write(source, j3);
                    this.f155342d += j3;
                    return;
                } catch (IOException e3) {
                    if (this.f155341c) {
                        throw e3;
                    }
                    this.f155341c = true;
                    throw this.f155344f.m138766a(false, true, e3);
                }
            }
            throw new ProtocolException("expected " + this.f155340b + " bytes but received " + (this.f155342d + j3));
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.m20$b */
    /* JADX INFO: loaded from: classes13.dex */
    @SourceDebugExtension
    public final class C22037b extends ForwardingSource {

        /* JADX INFO: renamed from: b */
        private final long f155345b;

        /* JADX INFO: renamed from: c */
        private long f155346c;

        /* JADX INFO: renamed from: d */
        private boolean f155347d;

        /* JADX INFO: renamed from: e */
        private boolean f155348e;

        /* JADX INFO: renamed from: f */
        private boolean f155349f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ m20 f155350g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22037b(m20 m20Var, @NotNull Source delegate, long j3) {
            super(delegate);
            Intrinsics.m151744j(delegate, "delegate");
            this.f155350g = m20Var;
            this.f155345b = j3;
            this.f155347d = true;
            if (j3 == 0) {
                m138783a(null);
            }
        }

        /* JADX INFO: renamed from: a */
        public final <E extends IOException> E m138783a(E e3) {
            if (this.f155348e) {
                return e3;
            }
            this.f155348e = true;
            if (e3 == null && this.f155347d) {
                this.f155347d = false;
                i20 i20VarM138776g = this.f155350g.m138776g();
                oh1 call = this.f155350g.m138774e();
                i20VarM138776g.getClass();
                Intrinsics.m151744j(call, "call");
            }
            return (E) this.f155350g.m138766a(true, false, e3);
        }

        @Override // okio.ForwardingSource, okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.f155349f) {
                return;
            }
            this.f155349f = true;
            try {
                super.close();
                m138783a(null);
            } catch (IOException e3) {
                throw m138783a(e3);
            }
        }

        @Override // okio.ForwardingSource, okio.Source
        public final long read(@NotNull Buffer sink, long j3) throws IOException {
            Intrinsics.m151744j(sink, "sink");
            if (this.f155349f) {
                throw new IllegalStateException("closed");
            }
            try {
                long j4 = delegate().read(sink, j3);
                if (this.f155347d) {
                    this.f155347d = false;
                    i20 i20VarM138776g = this.f155350g.m138776g();
                    oh1 oh1VarM138774e = this.f155350g.m138774e();
                    i20VarM138776g.getClass();
                    i20.m137194a(oh1VarM138774e);
                }
                if (j4 == -1) {
                    m138783a(null);
                    return -1L;
                }
                long j5 = this.f155346c + j4;
                long j6 = this.f155345b;
                if (j6 != -1 && j5 > j6) {
                    throw new ProtocolException("expected " + this.f155345b + " bytes but received " + j5);
                }
                this.f155346c = j5;
                if (j5 == j6) {
                    m138783a(null);
                }
                return j4;
            } catch (IOException e3) {
                throw m138783a(e3);
            }
        }
    }

    public m20(@NotNull oh1 call, @NotNull i20 eventListener, @NotNull o20 finder, @NotNull n20 codec) {
        Intrinsics.m151744j(call, "call");
        Intrinsics.m151744j(eventListener, "eventListener");
        Intrinsics.m151744j(finder, "finder");
        Intrinsics.m151744j(codec, "codec");
        this.f155334a = call;
        this.f155335b = eventListener;
        this.f155336c = finder;
        this.f155337d = codec;
        this.f155339f = codec.mo134344c();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final ik1.C21802a m138764a(boolean z2) throws IOException {
        try {
            ik1.C21802a c21802aMo134336a = this.f155337d.mo134336a(z2);
            if (c21802aMo134336a != null) {
                c21802aMo134336a.m137531a(this);
            }
            return c21802aMo134336a;
        } catch (IOException ioe) {
            i20 i20Var = this.f155335b;
            oh1 call = this.f155334a;
            i20Var.getClass();
            Intrinsics.m151744j(call, "call");
            Intrinsics.m151744j(ioe, "ioe");
            this.f155336c.m139336a(ioe);
            this.f155337d.mo134344c().m139815a(this.f155334a, ioe);
            throw ioe;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final th1 m138765a(@NotNull ik1 response) throws IOException {
        Intrinsics.m151744j(response, "response");
        try {
            String strM137503a = ik1.m137503a(response, "Content-Type");
            long jMo134342b = this.f155337d.mo134342b(response);
            return new th1(strM137503a, jMo134342b, Okio.buffer(new C22037b(this, this.f155337d.mo134338a(response), jMo134342b)));
        } catch (IOException ioe) {
            i20 i20Var = this.f155335b;
            oh1 call = this.f155334a;
            i20Var.getClass();
            Intrinsics.m151744j(call, "call");
            Intrinsics.m151744j(ioe, "ioe");
            this.f155336c.m139336a(ioe);
            this.f155337d.mo134344c().m139815a(this.f155334a, ioe);
            throw ioe;
        }
    }

    /* JADX INFO: renamed from: a */
    public final IOException m138766a(boolean z2, boolean z3, IOException ioe) {
        if (ioe != null) {
            this.f155336c.m139336a(ioe);
            this.f155337d.mo134344c().m139815a(this.f155334a, ioe);
        }
        if (z3) {
            if (ioe != null) {
                i20 i20Var = this.f155335b;
                oh1 call = this.f155334a;
                i20Var.getClass();
                Intrinsics.m151744j(call, "call");
                Intrinsics.m151744j(ioe, "ioe");
            } else {
                i20 i20Var2 = this.f155335b;
                oh1 call2 = this.f155334a;
                i20Var2.getClass();
                Intrinsics.m151744j(call2, "call");
            }
        }
        if (z2) {
            if (ioe != null) {
                i20 i20Var3 = this.f155335b;
                oh1 call3 = this.f155334a;
                i20Var3.getClass();
                Intrinsics.m151744j(call3, "call");
                Intrinsics.m151744j(ioe, "ioe");
            } else {
                i20 i20Var4 = this.f155335b;
                oh1 call4 = this.f155334a;
                i20Var4.getClass();
                Intrinsics.m151744j(call4, "call");
            }
        }
        return this.f155334a.m139441a(this, z3, z2, ioe);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Sink m138767a(@NotNull lj1 request) throws IOException {
        Intrinsics.m151744j(request, "request");
        this.f155338e = false;
        oj1 oj1VarM138594a = request.m138594a();
        Intrinsics.m151741g(oj1VarM138594a);
        long jMo139170a = oj1VarM138594a.mo139170a();
        i20 i20Var = this.f155335b;
        oh1 call = this.f155334a;
        i20Var.getClass();
        Intrinsics.m151744j(call, "call");
        return new C22036a(this, this.f155337d.mo134337a(request, jMo139170a), jMo139170a);
    }

    /* JADX INFO: renamed from: a */
    public final void m138768a() {
        this.f155337d.cancel();
    }

    /* JADX INFO: renamed from: b */
    public final void m138769b() {
        this.f155337d.cancel();
        this.f155334a.m139441a(this, true, true, null);
    }

    /* JADX INFO: renamed from: b */
    public final void m138770b(@NotNull ik1 response) {
        Intrinsics.m151744j(response, "response");
        i20 i20Var = this.f155335b;
        oh1 call = this.f155334a;
        i20Var.getClass();
        Intrinsics.m151744j(call, "call");
        Intrinsics.m151744j(response, "response");
    }

    /* JADX INFO: renamed from: b */
    public final void m138771b(@NotNull lj1 request) throws IOException {
        Intrinsics.m151744j(request, "request");
        try {
            i20 i20Var = this.f155335b;
            oh1 call = this.f155334a;
            i20Var.getClass();
            Intrinsics.m151744j(call, "call");
            this.f155337d.mo134340a(request);
            i20 i20Var2 = this.f155335b;
            oh1 call2 = this.f155334a;
            i20Var2.getClass();
            Intrinsics.m151744j(call2, "call");
            Intrinsics.m151744j(request, "request");
        } catch (IOException ioe) {
            i20 i20Var3 = this.f155335b;
            oh1 call3 = this.f155334a;
            i20Var3.getClass();
            Intrinsics.m151744j(call3, "call");
            Intrinsics.m151744j(ioe, "ioe");
            this.f155336c.m139336a(ioe);
            this.f155337d.mo134344c().m139815a(this.f155334a, ioe);
            throw ioe;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m138772c() throws IOException {
        try {
            this.f155337d.mo134339a();
        } catch (IOException ioe) {
            i20 i20Var = this.f155335b;
            oh1 call = this.f155334a;
            i20Var.getClass();
            Intrinsics.m151744j(call, "call");
            Intrinsics.m151744j(ioe, "ioe");
            this.f155336c.m139336a(ioe);
            this.f155337d.mo134344c().m139815a(this.f155334a, ioe);
            throw ioe;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m138773d() throws IOException {
        try {
            this.f155337d.mo134343b();
        } catch (IOException ioe) {
            i20 i20Var = this.f155335b;
            oh1 call = this.f155334a;
            i20Var.getClass();
            Intrinsics.m151744j(call, "call");
            Intrinsics.m151744j(ioe, "ioe");
            this.f155336c.m139336a(ioe);
            this.f155337d.mo134344c().m139815a(this.f155334a, ioe);
            throw ioe;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final oh1 m138774e() {
        return this.f155334a;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final ph1 m138775f() {
        return this.f155339f;
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final i20 m138776g() {
        return this.f155335b;
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final o20 m138777h() {
        return this.f155336c;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m138778i() {
        return !Intrinsics.m151739e(this.f155336c.m139335a().m141964k().m134366g(), this.f155339f.m139827k().m136764a().m141964k().m134366g());
    }

    /* JADX INFO: renamed from: j */
    public final boolean m138779j() {
        return this.f155338e;
    }

    /* JADX INFO: renamed from: k */
    public final void m138780k() {
        this.f155337d.mo134344c().m139826j();
    }

    /* JADX INFO: renamed from: l */
    public final void m138781l() {
        this.f155334a.m139441a(this, true, false, null);
    }

    /* JADX INFO: renamed from: m */
    public final void m138782m() {
        i20 i20Var = this.f155335b;
        oh1 call = this.f155334a;
        i20Var.getClass();
        Intrinsics.m151744j(call, "call");
    }
}
