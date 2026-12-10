package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.UnknownServiceException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.internal.connection.RealConnection;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import okio.Timeout;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class ph1 extends dd0.AbstractC21465b {

    /* JADX INFO: renamed from: b */
    @NotNull
    private final gm1 f156728b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private Socket f156729c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private Socket f156730d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private fb0 f156731e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private fg1 f156732f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private dd0 f156733g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private BufferedSource f156734h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private BufferedSink f156735i;

    /* JADX INFO: renamed from: j */
    private boolean f156736j;

    /* JADX INFO: renamed from: k */
    private boolean f156737k;

    /* JADX INFO: renamed from: l */
    private int f156738l;

    /* JADX INFO: renamed from: m */
    private int f156739m;

    /* JADX INFO: renamed from: n */
    private int f156740n;

    /* JADX INFO: renamed from: o */
    private int f156741o;

    /* JADX INFO: renamed from: p */
    @NotNull
    private final ArrayList f156742p;

    /* JADX INFO: renamed from: q */
    private long f156743q;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ph1$a */
    /* JADX INFO: loaded from: classes8.dex */
    public /* synthetic */ class C22248a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f156744a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Proxy.Type.HTTP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f156744a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ph1$b */
    /* JADX INFO: loaded from: classes7.dex */
    static final class C22249b extends Lambda implements Function0<List<? extends Certificate>> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C21282am f156745b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ fb0 f156746c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C22620v9 f156747d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22249b(C21282am c21282am, fb0 fb0Var, C22620v9 c22620v9) {
            super(0);
            this.f156745b = c21282am;
            this.f156746c = fb0Var;
            this.f156747d = c22620v9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            AbstractC22898zl abstractC22898zlM134016a = this.f156745b.m134016a();
            Intrinsics.m151741g(abstractC22898zlM134016a);
            return abstractC22898zlM134016a.mo141419a(this.f156747d.m141964k().m134366g(), this.f156746c.m136127c());
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ph1$c */
    /* JADX INFO: loaded from: classes12.dex */
    @SourceDebugExtension
    static final class C22250c extends Lambda implements Function0<List<? extends X509Certificate>> {
        C22250c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            fb0 fb0Var = ph1.this.f156731e;
            Intrinsics.m151741g(fb0Var);
            List<Certificate> listM136127c = fb0Var.m136127c();
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM136127c, 10));
            for (Certificate certificate : listM136127c) {
                Intrinsics.m151742h(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                arrayList.add((X509Certificate) certificate);
            }
            return arrayList;
        }
    }

    public ph1(@NotNull rh1 connectionPool, @NotNull gm1 route) {
        Intrinsics.m151744j(connectionPool, "connectionPool");
        Intrinsics.m151744j(route, "route");
        this.f156728b = route;
        this.f156741o = 1;
        this.f156742p = new ArrayList();
        this.f156743q = Long.MAX_VALUE;
    }

    /* JADX INFO: renamed from: a */
    private final lj1 m139804a(int i3, int i4, lj1 lj1Var, be0 be0Var) throws IOException {
        String str = "CONNECT " + v12.m141838a(be0Var, true) + " HTTP/1.1";
        while (true) {
            BufferedSource bufferedSource = this.f156734h;
            Intrinsics.m151741g(bufferedSource);
            BufferedSink bufferedSink = this.f156735i;
            Intrinsics.m151741g(bufferedSink);
            bd0 bd0Var = new bd0(null, this, bufferedSource, bufferedSink);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            bufferedSource.getTimeout().timeout(i3, timeUnit);
            bufferedSink.getTimeout().timeout(i4, timeUnit);
            bd0Var.m134341a(lj1Var.m138598d(), str);
            bd0Var.mo134339a();
            ik1.C21802a c21802aMo134336a = bd0Var.mo134336a(false);
            Intrinsics.m151741g(c21802aMo134336a);
            ik1 ik1VarM137530a = c21802aMo134336a.m137526a(lj1Var).m137530a();
            bd0Var.m134345c(ik1VarM137530a);
            int iM137507d = ik1VarM137530a.m137507d();
            if (iM137507d == 200) {
                if (bufferedSource.getBuffer().exhausted() && bufferedSink.getBuffer().exhausted()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
            if (iM137507d != 407) {
                throw new IOException("Unexpected response code for CONNECT: " + ik1VarM137530a.m137507d());
            }
            lj1 lj1VarMo135786a = this.f156728b.m136764a().m141960g().mo135786a(this.f156728b, ik1VarM137530a);
            if (lj1VarMo135786a == null) {
                throw new IOException("Failed to authenticate with proxy");
            }
            if (StringsKt.m157954A(CampaignEx.JSON_NATIVE_VIDEO_CLOSE, ik1.m137503a(ik1VarM137530a, "Connection"), true)) {
                return lj1VarMo135786a;
            }
            lj1Var = lj1VarMo135786a;
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m139805a(int i3, int i4, int i5, oh1 call, i20 i20Var) throws IOException {
        lj1 lj1VarM138606a = new lj1.C22008a().m138602a(this.f156728b.m136764a().m141964k()).m138604a("CONNECT", (oj1) null).m138610b("Host", v12.m141838a(this.f156728b.m136764a().m141964k(), true)).m138610b("Proxy-Connection", "Keep-Alive").m138610b("User-Agent", "okhttp/4.9.3").m138606a();
        lj1 lj1VarMo135786a = this.f156728b.m136764a().m141960g().mo135786a(this.f156728b, new ik1.C21802a().m137526a(lj1VarM138606a).m137524a(fg1.f152392e).m137521a(407).m137529a("Preemptive Authenticate").m137527a(v12.f159684c).m137533b(-1L).m137522a(-1L).m137535c().m137530a());
        if (lj1VarMo135786a != null) {
            lj1VarM138606a = lj1VarMo135786a;
        }
        be0 be0VarM138601g = lj1VarM138606a.m138601g();
        for (int i6 = 0; i6 < 21; i6++) {
            m139806a(i3, i4, call, i20Var);
            lj1VarM138606a = m139804a(i4, i5, lj1VarM138606a, be0VarM138601g);
            if (lj1VarM138606a == null) {
                return;
            }
            Socket socket = this.f156729c;
            if (socket != null) {
                v12.m141844a(socket);
            }
            this.f156729c = null;
            this.f156735i = null;
            this.f156734h = null;
            InetSocketAddress inetSocketAddress = this.f156728b.m136767d();
            Proxy proxy = this.f156728b.m136765b();
            Intrinsics.m151744j(call, "call");
            Intrinsics.m151744j(inetSocketAddress, "inetSocketAddress");
            Intrinsics.m151744j(proxy, "proxy");
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m139806a(int i3, int i4, oh1 oh1Var, i20 i20Var) throws IOException {
        Socket socketCreateSocket;
        Proxy proxyM136765b = this.f156728b.m136765b();
        C22620v9 c22620v9M136764a = this.f156728b.m136764a();
        Proxy.Type type = proxyM136765b.type();
        int i5 = type == null ? -1 : C22248a.f156744a[type.ordinal()];
        if (i5 == 1 || i5 == 2) {
            socketCreateSocket = c22620v9M136764a.m141962i().createSocket();
            Intrinsics.m151741g(socketCreateSocket);
        } else {
            socketCreateSocket = new Socket(proxyM136765b);
        }
        this.f156729c = socketCreateSocket;
        InetSocketAddress inetSocketAddressM136767d = this.f156728b.m136767d();
        i20Var.getClass();
        i20.m137197b(oh1Var, inetSocketAddressM136767d, proxyM136765b);
        socketCreateSocket.setSoTimeout(i4);
        try {
            int i6 = qb1.f157239c;
            qb1.C22308a.m140023a().mo134310a(socketCreateSocket, this.f156728b.m136767d(), i3);
            try {
                this.f156734h = Okio.buffer(Okio.source(socketCreateSocket));
                this.f156735i = Okio.buffer(Okio.sink(socketCreateSocket));
            } catch (NullPointerException e3) {
                if (Intrinsics.m151739e(e3.getMessage(), "throw with null exception")) {
                    throw new IOException(e3);
                }
            }
        } catch (ConnectException e4) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f156728b.m136767d());
            connectException.initCause(e4);
            throw connectException;
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m139807a(C21683gp c21683gp) throws Throwable {
        fg1 fg1VarM136174a;
        C22620v9 c22620v9M136764a = this.f156728b.m136764a();
        SSLSocketFactory sSLSocketFactoryM141963j = c22620v9M136764a.m141963j();
        SSLSocket sSLSocket = null;
        String strMo134025b = null;
        try {
            Intrinsics.m151741g(sSLSocketFactoryM141963j);
            Socket socketCreateSocket = sSLSocketFactoryM141963j.createSocket(this.f156729c, c22620v9M136764a.m141964k().m134366g(), c22620v9M136764a.m141964k().m134368i(), true);
            Intrinsics.m151742h(socketCreateSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                C21622fp c21622fpM136776a = c21683gp.m136776a(sSLSocket2);
                if (c21622fpM136776a.m136258b()) {
                    int i3 = qb1.f157239c;
                    qb1.C22308a.m140023a().mo134024a(sSLSocket2, c22620v9M136764a.m141964k().m134366g(), c22620v9M136764a.m141958e());
                }
                sSLSocket2.startHandshake();
                SSLSession session = sSLSocket2.getSession();
                Intrinsics.m151741g(session);
                fb0 fb0VarM136129a = fb0.C21594a.m136129a(session);
                HostnameVerifier hostnameVerifierM141957d = c22620v9M136764a.m141957d();
                Intrinsics.m151741g(hostnameVerifierM141957d);
                if (hostnameVerifierM141957d.verify(c22620v9M136764a.m141964k().m134366g(), session)) {
                    C21282am c21282amM141953a = c22620v9M136764a.m141953a();
                    Intrinsics.m151741g(c21282amM141953a);
                    this.f156731e = new fb0(fb0VarM136129a.m136128d(), fb0VarM136129a.m136125a(), fb0VarM136129a.m136126b(), new C22249b(c21282amM141953a, fb0VarM136129a, c22620v9M136764a));
                    c21282amM141953a.m134018a(c22620v9M136764a.m141964k().m134366g(), new C22250c());
                    if (c21622fpM136776a.m136258b()) {
                        int i4 = qb1.f157239c;
                        strMo134025b = qb1.C22308a.m140023a().mo134025b(sSLSocket2);
                    }
                    this.f156730d = sSLSocket2;
                    this.f156734h = Okio.buffer(Okio.source(sSLSocket2));
                    this.f156735i = Okio.buffer(Okio.sink(sSLSocket2));
                    if (strMo134025b != null) {
                        fg1.f152390c.getClass();
                        fg1VarM136174a = fg1.C21606a.m136174a(strMo134025b);
                    } else {
                        fg1VarM136174a = fg1.f152392e;
                    }
                    this.f156732f = fg1VarM136174a;
                    int i5 = qb1.f157239c;
                    qb1.C22308a.m140023a().mo134023a(sSLSocket2);
                    return;
                }
                List<Certificate> listM136127c = fb0VarM136129a.m136127c();
                if (listM136127c.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + c22620v9M136764a.m141964k().m134366g() + " not verified (no certificates)");
                }
                Certificate certificate = listM136127c.get(0);
                Intrinsics.m151742h(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                X509Certificate x509Certificate = (X509Certificate) certificate;
                String strM134366g = c22620v9M136764a.m141964k().m134366g();
                C21282am c21282am = C21282am.f149990c;
                throw new SSLPeerUnverifiedException(StringsKt.m157941h("\n              |Hostname " + strM134366g + " not verified:\n              |    certificate: " + C21282am.b.m134020a(x509Certificate) + "\n              |    DN: " + x509Certificate.getSubjectDN().getName() + "\n              |    subjectAltNames: " + j81.m137703a(x509Certificate) + "\n              ", null, 1, null));
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    int i6 = qb1.f157239c;
                    qb1.C22308a.m140023a().mo134023a(sSLSocket);
                }
                if (sSLSocket != null) {
                    v12.m141844a((Socket) sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m139808a(C21683gp c21683gp, oh1 call, i20 i20Var) throws Throwable {
        if (this.f156728b.m136764a().m141963j() != null) {
            i20Var.getClass();
            Intrinsics.m151744j(call, "call");
            m139807a(c21683gp);
            Intrinsics.m151744j(call, "call");
            if (this.f156732f == fg1.f152394g) {
                m139810n();
                return;
            }
            return;
        }
        List<fg1> listM141958e = this.f156728b.m136764a().m141958e();
        fg1 fg1Var = fg1.f152395h;
        if (!listM141958e.contains(fg1Var)) {
            this.f156730d = this.f156729c;
            this.f156732f = fg1.f152392e;
        } else {
            this.f156730d = this.f156729c;
            this.f156732f = fg1Var;
            m139810n();
        }
    }

    /* JADX INFO: renamed from: a */
    private final boolean m139809a(be0 be0Var) {
        fb0 fb0Var;
        if (v12.f159687f && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        be0 be0VarM141964k = this.f156728b.m136764a().m141964k();
        if (be0Var.m134368i() != be0VarM141964k.m134368i()) {
            return false;
        }
        if (Intrinsics.m151739e(be0Var.m134366g(), be0VarM141964k.m134366g())) {
            return true;
        }
        if (this.f156737k || (fb0Var = this.f156731e) == null) {
            return false;
        }
        Intrinsics.m151741g(fb0Var);
        List<Certificate> listM136127c = fb0Var.m136127c();
        if (listM136127c.isEmpty()) {
            return false;
        }
        String strM134366g = be0Var.m134366g();
        Certificate certificate = listM136127c.get(0);
        Intrinsics.m151742h(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
        return j81.m137706a(strM134366g, (X509Certificate) certificate);
    }

    /* JADX INFO: renamed from: n */
    private final void m139810n() throws IOException {
        Socket socket = this.f156730d;
        Intrinsics.m151741g(socket);
        BufferedSource bufferedSource = this.f156734h;
        Intrinsics.m151741g(bufferedSource);
        BufferedSink bufferedSink = this.f156735i;
        Intrinsics.m151741g(bufferedSink);
        socket.setSoTimeout(0);
        dd0 dd0Var = new dd0(new dd0.C21464a(ix1.f153966h).m135409a(socket, this.f156728b.m136764a().m141964k().m134366g(), bufferedSource, bufferedSink).m135408a(this).m135419j());
        this.f156733g = dd0Var;
        this.f156741o = dd0.f151422D.m136439c();
        dd0.m135378l(dd0Var);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final n20 m139811a(@NotNull k81 client, @NotNull sh1 chain) throws SocketException {
        Intrinsics.m151744j(client, "client");
        Intrinsics.m151744j(chain, "chain");
        Socket socket = this.f156730d;
        Intrinsics.m151741g(socket);
        BufferedSource bufferedSource = this.f156734h;
        Intrinsics.m151741g(bufferedSource);
        BufferedSink bufferedSink = this.f156735i;
        Intrinsics.m151741g(bufferedSink);
        dd0 dd0Var = this.f156733g;
        if (dd0Var != null) {
            return new id0(client, this, chain, dd0Var);
        }
        socket.setSoTimeout(chain.m140740h());
        Timeout timeout = bufferedSource.getTimeout();
        long jM140737e = chain.m140737e();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeout.timeout(jM140737e, timeUnit);
        bufferedSink.getTimeout().timeout(chain.m140739g(), timeUnit);
        return new bd0(client, this, bufferedSource, bufferedSink);
    }

    /* JADX INFO: renamed from: a */
    public final void m139812a() {
        Socket socket = this.f156729c;
        if (socket != null) {
            v12.m141844a(socket);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m139813a(int i3, int i4, int i5, boolean z2, @NotNull oh1 call, @NotNull i20 eventListener) throws Throwable {
        Intrinsics.m151744j(call, "call");
        Intrinsics.m151744j(eventListener, "eventListener");
        if (this.f156732f != null) {
            throw new IllegalStateException("already connected");
        }
        List<C21622fp> listM141955b = this.f156728b.m136764a().m141955b();
        C21683gp c21683gp = new C21683gp(listM141955b);
        if (this.f156728b.m136764a().m141963j() == null) {
            if (!listM141955b.contains(C21622fp.f152483f)) {
                throw new im1(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String strM134366g = this.f156728b.m136764a().m141964k().m134366g();
            int i6 = qb1.f157239c;
            if (!qb1.C22308a.m140023a().mo134311a(strM134366g)) {
                throw new im1(new UnknownServiceException("CLEARTEXT communication to " + strM134366g + " not permitted by network security policy"));
            }
        } else if (this.f156728b.m136764a().m141958e().contains(fg1.f152395h)) {
            throw new im1(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        im1 im1Var = null;
        while (true) {
            try {
                if (this.f156728b.m136766c()) {
                    m139805a(i3, i4, i5, call, eventListener);
                    if (this.f156729c != null) {
                        break;
                    } else {
                        break;
                    }
                }
                m139806a(i3, i4, call, eventListener);
                m139808a(c21683gp, call, eventListener);
                InetSocketAddress inetSocketAddressM136767d = this.f156728b.m136767d();
                Proxy proxyM136765b = this.f156728b.m136765b();
                eventListener.getClass();
                i20.m137195a(call, inetSocketAddressM136767d, proxyM136765b);
                break;
            } catch (IOException e3) {
                Socket socket = this.f156730d;
                if (socket != null) {
                    v12.m141844a(socket);
                }
                Socket socket2 = this.f156729c;
                if (socket2 != null) {
                    v12.m141844a(socket2);
                }
                this.f156730d = null;
                this.f156729c = null;
                this.f156734h = null;
                this.f156735i = null;
                this.f156731e = null;
                this.f156732f = null;
                this.f156733g = null;
                this.f156741o = 1;
                InetSocketAddress inetSocketAddressM136767d2 = this.f156728b.m136767d();
                Proxy proxyM136765b2 = this.f156728b.m136765b();
                eventListener.getClass();
                i20.m137196a(call, inetSocketAddressM136767d2, proxyM136765b2, e3);
                if (im1Var == null) {
                    im1Var = new im1(e3);
                } else {
                    im1Var.m137546a(e3);
                }
                if (!z2) {
                    throw im1Var;
                }
                if (!c21683gp.m136777a(e3)) {
                    throw im1Var;
                }
            }
        }
        if (this.f156728b.m136766c() && this.f156729c == null) {
            throw new im1(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        this.f156743q = System.nanoTime();
    }

    /* JADX INFO: renamed from: a */
    public final void m139814a(long j3) {
        this.f156743q = j3;
    }

    @Override // com.yandex.mobile.ads.impl.dd0.AbstractC21465b
    /* JADX INFO: renamed from: a */
    public final synchronized void mo135420a(@NotNull dd0 connection, @NotNull fr1 settings) {
        Intrinsics.m151744j(connection, "connection");
        Intrinsics.m151744j(settings, "settings");
        this.f156741o = settings.m136439c();
    }

    @Override // com.yandex.mobile.ads.impl.dd0.AbstractC21465b
    /* JADX INFO: renamed from: a */
    public final void mo135421a(@NotNull kd0 stream) throws IOException {
        Intrinsics.m151744j(stream, "stream");
        stream.m138136a(g20.f152619h, (IOException) null);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m139815a(@NotNull oh1 call, @Nullable IOException failure) {
        try {
            Intrinsics.m151744j(call, "call");
            if (failure instanceof wv1) {
                g20 g20Var = ((wv1) failure).f160672b;
                if (g20Var == g20.f152619h) {
                    int i3 = this.f156740n + 1;
                    this.f156740n = i3;
                    if (i3 > 1) {
                        this.f156736j = true;
                        this.f156738l++;
                    }
                } else if (g20Var != g20.f152620i || !call.m139457j()) {
                    this.f156736j = true;
                    this.f156738l++;
                }
            } else if (!m139824h() || (failure instanceof C21561ep)) {
                this.f156736j = true;
                if (this.f156739m == 0) {
                    if (failure != null) {
                        k81 client = call.m139450c();
                        gm1 failedRoute = this.f156728b;
                        Intrinsics.m151744j(client, "client");
                        Intrinsics.m151744j(failedRoute, "failedRoute");
                        Intrinsics.m151744j(failure, "failure");
                        if (failedRoute.m136765b().type() != Proxy.Type.DIRECT) {
                            C22620v9 c22620v9M136764a = failedRoute.m136764a();
                            c22620v9M136764a.m141961h().connectFailed(c22620v9M136764a.m141964k().m134371l(), failedRoute.m136765b().address(), failure);
                        }
                        client.m138062n().m137061b(failedRoute);
                    }
                    this.f156738l++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m139816a(@NotNull C22620v9 address, @Nullable List<gm1> list) {
        Intrinsics.m151744j(address, "address");
        if (v12.f159687f && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        if (this.f156742p.size() >= this.f156741o || this.f156736j || !this.f156728b.m136764a().m141954a(address)) {
            return false;
        }
        if (Intrinsics.m151739e(address.m141964k().m134366g(), this.f156728b.m136764a().m141964k().m134366g())) {
            return true;
        }
        if (this.f156733g != null && list != null && !list.isEmpty()) {
            for (gm1 gm1Var : list) {
                Proxy.Type type = gm1Var.m136765b().type();
                Proxy.Type type2 = Proxy.Type.DIRECT;
                if (type == type2 && this.f156728b.m136765b().type() == type2 && Intrinsics.m151739e(this.f156728b.m136767d(), gm1Var.m136767d())) {
                    if (address.m141957d() != j81.f154099a || !m139809a(address.m141964k())) {
                        return false;
                    }
                    try {
                        C21282am c21282amM141953a = address.m141953a();
                        Intrinsics.m151741g(c21282amM141953a);
                        String strM134366g = address.m141964k().m134366g();
                        fb0 fb0Var = this.f156731e;
                        Intrinsics.m151741g(fb0Var);
                        c21282amM141953a.m134017a(strM134366g, fb0Var.m136127c());
                        return true;
                    } catch (SSLPeerUnverifiedException unused) {
                        break;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m139817a(boolean z2) {
        long j3;
        if (v12.f159687f && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        long jNanoTime = System.nanoTime();
        Socket socket = this.f156729c;
        Intrinsics.m151741g(socket);
        Socket socket2 = this.f156730d;
        Intrinsics.m151741g(socket2);
        BufferedSource bufferedSource = this.f156734h;
        Intrinsics.m151741g(bufferedSource);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        dd0 dd0Var = this.f156733g;
        if (dd0Var != null) {
            return dd0Var.m135391a(jNanoTime);
        }
        synchronized (this) {
            j3 = jNanoTime - this.f156743q;
        }
        if (j3 < RealConnection.IDLE_CONNECTION_HEALTHY_NS || !z2) {
            return true;
        }
        return v12.m141848a(socket2, bufferedSource);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final ArrayList m139818b() {
        return this.f156742p;
    }

    /* JADX INFO: renamed from: c */
    public final long m139819c() {
        return this.f156743q;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m139820d() {
        return this.f156736j;
    }

    /* JADX INFO: renamed from: e */
    public final int m139821e() {
        return this.f156738l;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final fb0 m139822f() {
        return this.f156731e;
    }

    /* JADX INFO: renamed from: g */
    public final synchronized void m139823g() {
        this.f156739m++;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m139824h() {
        return this.f156733g != null;
    }

    /* JADX INFO: renamed from: i */
    public final synchronized void m139825i() {
        this.f156737k = true;
    }

    /* JADX INFO: renamed from: j */
    public final synchronized void m139826j() {
        this.f156736j = true;
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public final gm1 m139827k() {
        return this.f156728b;
    }

    /* JADX INFO: renamed from: l */
    public final void m139828l() {
        this.f156736j = true;
    }

    @NotNull
    /* JADX INFO: renamed from: m */
    public final Socket m139829m() {
        Socket socket = this.f156730d;
        Intrinsics.m151741g(socket);
        return socket;
    }

    @NotNull
    public final String toString() {
        Object objM136125a;
        String strM134366g = this.f156728b.m136764a().m141964k().m134366g();
        int iM134368i = this.f156728b.m136764a().m141964k().m134368i();
        Proxy proxyM136765b = this.f156728b.m136765b();
        InetSocketAddress inetSocketAddressM136767d = this.f156728b.m136767d();
        fb0 fb0Var = this.f156731e;
        if (fb0Var == null || (objM136125a = fb0Var.m136125a()) == null) {
            objM136125a = "none";
        }
        return "Connection{" + strM134366g + StringUtils.PROCESS_POSTFIX_DELIMITER + iM134368i + ", proxy=" + proxyM136765b + " hostAddress=" + inetSocketAddressM136767d + " cipherSuite=" + objM136125a + " protocol=" + this.f156732f + "}";
    }
}
