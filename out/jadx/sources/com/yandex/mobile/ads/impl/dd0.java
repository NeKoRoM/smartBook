package com.yandex.mobile.ads.impl;

import com.json.C14170v8;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Settings;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class dd0 implements Closeable {

    /* JADX INFO: renamed from: D */
    @NotNull
    private static final fr1 f151422D;

    /* JADX INFO: renamed from: A */
    @NotNull
    private final ld0 f151423A;

    /* JADX INFO: renamed from: B */
    @NotNull
    private final C21466c f151424B;

    /* JADX INFO: renamed from: C */
    @NotNull
    private final LinkedHashSet f151425C;

    /* JADX INFO: renamed from: b */
    private final boolean f151426b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final AbstractC21465b f151427c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final LinkedHashMap f151428d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final String f151429e;

    /* JADX INFO: renamed from: f */
    private int f151430f;

    /* JADX INFO: renamed from: g */
    private int f151431g;

    /* JADX INFO: renamed from: h */
    private boolean f151432h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final ix1 f151433i;

    /* JADX INFO: renamed from: j */
    @NotNull
    private final hx1 f151434j;

    /* JADX INFO: renamed from: k */
    @NotNull
    private final hx1 f151435k;

    /* JADX INFO: renamed from: l */
    @NotNull
    private final hx1 f151436l;

    /* JADX INFO: renamed from: m */
    @NotNull
    private final vg1 f151437m;

    /* JADX INFO: renamed from: n */
    private long f151438n;

    /* JADX INFO: renamed from: o */
    private long f151439o;

    /* JADX INFO: renamed from: p */
    private long f151440p;

    /* JADX INFO: renamed from: q */
    private long f151441q;

    /* JADX INFO: renamed from: r */
    private long f151442r;

    /* JADX INFO: renamed from: s */
    private long f151443s;

    /* JADX INFO: renamed from: t */
    @NotNull
    private final fr1 f151444t;

    /* JADX INFO: renamed from: u */
    @NotNull
    private fr1 f151445u;

    /* JADX INFO: renamed from: v */
    private long f151446v;

    /* JADX INFO: renamed from: w */
    private long f151447w;

    /* JADX INFO: renamed from: x */
    private long f151448x;

    /* JADX INFO: renamed from: y */
    private long f151449y;

    /* JADX INFO: renamed from: z */
    @NotNull
    private final Socket f151450z;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dd0$a */
    public static final class C21464a {

        /* JADX INFO: renamed from: a */
        private boolean f151451a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final ix1 f151452b;

        /* JADX INFO: renamed from: c */
        public Socket f151453c;

        /* JADX INFO: renamed from: d */
        public String f151454d;

        /* JADX INFO: renamed from: e */
        public BufferedSource f151455e;

        /* JADX INFO: renamed from: f */
        public BufferedSink f151456f;

        /* JADX INFO: renamed from: g */
        @NotNull
        private AbstractC21465b f151457g;

        /* JADX INFO: renamed from: h */
        @NotNull
        private vg1 f151458h;

        /* JADX INFO: renamed from: i */
        private int f151459i;

        public C21464a(@NotNull ix1 taskRunner) {
            Intrinsics.m151744j(taskRunner, "taskRunner");
            this.f151451a = true;
            this.f151452b = taskRunner;
            this.f151457g = AbstractC21465b.f151460a;
            this.f151458h = vg1.f159872a;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21464a m135408a(@NotNull AbstractC21465b listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f151457g = listener;
            return this;
        }

        @JvmOverloads
        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21464a m135409a(@NotNull Socket socket, @NotNull String peerName, @NotNull BufferedSource source, @NotNull BufferedSink sink) throws IOException {
            String str;
            Intrinsics.m151744j(socket, "socket");
            Intrinsics.m151744j(peerName, "peerName");
            Intrinsics.m151744j(source, "source");
            Intrinsics.m151744j(sink, "sink");
            Intrinsics.m151744j(socket, "<set-?>");
            this.f151453c = socket;
            if (this.f151451a) {
                str = v12.f159688g + " " + peerName;
            } else {
                str = "MockWebServer " + peerName;
            }
            Intrinsics.m151744j(str, "<set-?>");
            this.f151454d = str;
            Intrinsics.m151744j(source, "<set-?>");
            this.f151455e = source;
            Intrinsics.m151744j(sink, "<set-?>");
            this.f151456f = sink;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m135410a() {
            return this.f151451a;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final String m135411b() {
            String str = this.f151454d;
            if (str != null) {
                return str;
            }
            Intrinsics.m151734B("connectionName");
            return null;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final AbstractC21465b m135412c() {
            return this.f151457g;
        }

        /* JADX INFO: renamed from: d */
        public final int m135413d() {
            return this.f151459i;
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final vg1 m135414e() {
            return this.f151458h;
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final BufferedSink m135415f() {
            BufferedSink bufferedSink = this.f151456f;
            if (bufferedSink != null) {
                return bufferedSink;
            }
            Intrinsics.m151734B("sink");
            return null;
        }

        @NotNull
        /* JADX INFO: renamed from: g */
        public final Socket m135416g() {
            Socket socket = this.f151453c;
            if (socket != null) {
                return socket;
            }
            Intrinsics.m151734B("socket");
            return null;
        }

        @NotNull
        /* JADX INFO: renamed from: h */
        public final BufferedSource m135417h() {
            BufferedSource bufferedSource = this.f151455e;
            if (bufferedSource != null) {
                return bufferedSource;
            }
            Intrinsics.m151734B("source");
            return null;
        }

        @NotNull
        /* JADX INFO: renamed from: i */
        public final ix1 m135418i() {
            return this.f151452b;
        }

        @NotNull
        /* JADX INFO: renamed from: j */
        public final C21464a m135419j() {
            this.f151459i = 0;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dd0$b */
    /* JADX INFO: loaded from: classes6.dex */
    public static abstract class AbstractC21465b {

        /* JADX INFO: renamed from: a */
        @JvmField
        @NotNull
        public static final a f151460a = new a();

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dd0$b$a */
        /* JADX INFO: loaded from: classes9.dex */
        public static final class a extends AbstractC21465b {
            a() {
            }

            @Override // com.yandex.mobile.ads.impl.dd0.AbstractC21465b
            /* JADX INFO: renamed from: a */
            public final void mo135421a(@NotNull kd0 stream) throws IOException {
                Intrinsics.m151744j(stream, "stream");
                stream.m138136a(g20.f152619h, (IOException) null);
            }
        }

        /* JADX INFO: renamed from: a */
        public void mo135420a(@NotNull dd0 connection, @NotNull fr1 settings) {
            Intrinsics.m151744j(connection, "connection");
            Intrinsics.m151744j(settings, "settings");
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo135421a(@NotNull kd0 kd0Var) throws IOException;
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dd0$c */
    /* JADX INFO: loaded from: classes12.dex */
    @SourceDebugExtension
    public final class C21466c implements jd0.InterfaceC21862c, Function0<Unit> {

        /* JADX INFO: renamed from: b */
        @NotNull
        private final jd0 f151461b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ dd0 f151462c;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dd0$c$a */
        @SourceDebugExtension
        public static final class a extends ex1 {

            /* JADX INFO: renamed from: e */
            final /* synthetic */ dd0 f151463e;

            /* JADX INFO: renamed from: f */
            final /* synthetic */ Ref.ObjectRef f151464f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, dd0 dd0Var, Ref.ObjectRef objectRef) {
                super(str, true);
                this.f151463e = dd0Var;
                this.f151464f = objectRef;
            }

            @Override // com.yandex.mobile.ads.impl.ex1
            /* JADX INFO: renamed from: e */
            public final long mo135431e() {
                this.f151463e.m135400e().mo135420a(this.f151463e, (fr1) this.f151464f.f175969b);
                return -1L;
            }
        }

        public C21466c(dd0 dd0Var, @NotNull jd0 reader) {
            Intrinsics.m151744j(reader, "reader");
            this.f151462c = dd0Var;
            this.f151461b = reader;
        }

        @Override // com.yandex.mobile.ads.impl.jd0.InterfaceC21862c
        /* JADX INFO: renamed from: a */
        public final void mo135422a(int i3, int i4, @NotNull BufferedSource source, boolean z2) throws IOException {
            Intrinsics.m151744j(source, "source");
            this.f151462c.getClass();
            if (dd0.m135365b(i3)) {
                this.f151462c.m135381a(i3, i4, source, z2);
                return;
            }
            kd0 kd0VarM135379a = this.f151462c.m135379a(i3);
            if (kd0VarM135379a == null) {
                this.f151462c.m135397c(i3, g20.f152616e);
                long j3 = i4;
                this.f151462c.m135393b(j3);
                source.skip(j3);
                return;
            }
            kd0VarM135379a.m138138a(source, i4);
            if (z2) {
                kd0VarM135379a.m138137a(v12.f159683b, true);
            }
        }

        @Override // com.yandex.mobile.ads.impl.jd0.InterfaceC21862c
        /* JADX INFO: renamed from: a */
        public final void mo135423a(int i3, int i4, boolean z2) {
            if (!z2) {
                this.f151462c.f151434j.m137110a(new fd0(this.f151462c.m135396c() + " ping", this.f151462c, i3, i4), 0L);
                return;
            }
            dd0 dd0Var = this.f151462c;
            synchronized (dd0Var) {
                try {
                    if (i3 == 1) {
                        dd0Var.f151439o++;
                    } else if (i3 != 2) {
                        if (i3 == 3) {
                            dd0Var.f151442r++;
                            Intrinsics.m151742h(dd0Var, "null cannot be cast to non-null type java.lang.Object");
                            dd0Var.notifyAll();
                        }
                        Unit unit = Unit.f175455a;
                    } else {
                        dd0Var.f151441q++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.yandex.mobile.ads.impl.jd0.InterfaceC21862c
        /* JADX INFO: renamed from: a */
        public final void mo135424a(int i3, long j3) {
            if (i3 == 0) {
                dd0 dd0Var = this.f151462c;
                synchronized (dd0Var) {
                    dd0Var.f151449y = dd0Var.m135405j() + j3;
                    Intrinsics.m151742h(dd0Var, "null cannot be cast to non-null type java.lang.Object");
                    dd0Var.notifyAll();
                    Unit unit = Unit.f175455a;
                }
                return;
            }
            kd0 kd0VarM135379a = this.f151462c.m135379a(i3);
            if (kd0VarM135379a != null) {
                synchronized (kd0VarM135379a) {
                    kd0VarM135379a.m138134a(j3);
                    Unit unit2 = Unit.f175455a;
                }
            }
        }

        @Override // com.yandex.mobile.ads.impl.jd0.InterfaceC21862c
        /* JADX INFO: renamed from: a */
        public final void mo135425a(int i3, @NotNull g20 errorCode) {
            Intrinsics.m151744j(errorCode, "errorCode");
            this.f151462c.getClass();
            if (dd0.m135365b(i3)) {
                this.f151462c.m135384a(i3, errorCode);
                return;
            }
            kd0 kd0VarM135395c = this.f151462c.m135395c(i3);
            if (kd0VarM135395c != null) {
                kd0VarM135395c.m138141b(errorCode);
            }
        }

        @Override // com.yandex.mobile.ads.impl.jd0.InterfaceC21862c
        /* JADX INFO: renamed from: a */
        public final void mo135426a(int i3, @NotNull g20 errorCode, @NotNull ByteString debugData) {
            int i4;
            Object[] array;
            Intrinsics.m151744j(errorCode, "errorCode");
            Intrinsics.m151744j(debugData, "debugData");
            debugData.size();
            dd0 dd0Var = this.f151462c;
            synchronized (dd0Var) {
                array = dd0Var.m135404i().values().toArray(new kd0[0]);
                dd0Var.f151432h = true;
                Unit unit = Unit.f175455a;
            }
            for (kd0 kd0Var : (kd0[]) array) {
                if (kd0Var.m138147f() > i3 && kd0Var.m138157p()) {
                    kd0Var.m138141b(g20.f152619h);
                    this.f151462c.m135395c(kd0Var.m138147f());
                }
            }
        }

        @Override // com.yandex.mobile.ads.impl.jd0.InterfaceC21862c
        /* JADX INFO: renamed from: a */
        public final void mo135427a(int i3, @NotNull List requestHeaders) {
            Intrinsics.m151744j(requestHeaders, "requestHeaders");
            this.f151462c.m135385a(i3, (List<ib0>) requestHeaders);
        }

        @Override // com.yandex.mobile.ads.impl.jd0.InterfaceC21862c
        /* JADX INFO: renamed from: a */
        public final void mo135428a(@NotNull fr1 settings) {
            Intrinsics.m151744j(settings, "settings");
            this.f151462c.f151434j.m137110a(new gd0(this.f151462c.m135396c() + " applyAndAckSettings", this, settings), 0L);
        }

        @Override // com.yandex.mobile.ads.impl.jd0.InterfaceC21862c
        /* JADX INFO: renamed from: a */
        public final void mo135429a(boolean z2, int i3, @NotNull List headerBlock) {
            Intrinsics.m151744j(headerBlock, "headerBlock");
            this.f151462c.getClass();
            if (dd0.m135365b(i3)) {
                this.f151462c.m135386a(i3, (List<ib0>) headerBlock, z2);
                return;
            }
            dd0 dd0Var = this.f151462c;
            synchronized (dd0Var) {
                kd0 kd0VarM135379a = dd0Var.m135379a(i3);
                if (kd0VarM135379a != null) {
                    Unit unit = Unit.f175455a;
                    kd0VarM135379a.m138137a(v12.m141836a((List<ib0>) headerBlock), z2);
                    return;
                }
                if (dd0Var.f151432h) {
                    return;
                }
                if (i3 <= dd0Var.m135398d()) {
                    return;
                }
                if (i3 % 2 == dd0Var.m135401f() % 2) {
                    return;
                }
                kd0 kd0Var = new kd0(i3, dd0Var, false, z2, v12.m141836a((List<ib0>) headerBlock));
                dd0Var.m135399d(i3);
                dd0Var.m135404i().put(Integer.valueOf(i3), kd0Var);
                dd0Var.f151433i.m137625e().m137110a(new ed0(dd0Var.m135396c() + C14170v8.i.f104246d + i3 + "] onStream", dd0Var, kd0Var), 0L);
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m135430a(boolean z2, @NotNull fr1 settings) {
            long jM136437b;
            int i3;
            kd0[] kd0VarArr;
            Intrinsics.m151744j(settings, "settings");
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ld0 ld0VarM135406k = this.f151462c.m135406k();
            dd0 dd0Var = this.f151462c;
            synchronized (ld0VarM135406k) {
                synchronized (dd0Var) {
                    try {
                        fr1 fr1VarM135403h = dd0Var.m135403h();
                        if (!z2) {
                            fr1 fr1Var = new fr1();
                            fr1Var.m136436a(fr1VarM135403h);
                            fr1Var.m136436a(settings);
                            settings = fr1Var;
                        }
                        objectRef.f175969b = settings;
                        jM136437b = ((long) settings.m136437b()) - ((long) fr1VarM135403h.m136437b());
                        kd0VarArr = (jM136437b == 0 || dd0Var.m135404i().isEmpty()) ? null : (kd0[]) dd0Var.m135404i().values().toArray(new kd0[0]);
                        dd0Var.m135388a((fr1) objectRef.f175969b);
                        dd0Var.f151436l.m137110a(new a(dd0Var.m135396c() + " onSettings", dd0Var, objectRef), 0L);
                        Unit unit = Unit.f175455a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                try {
                    dd0Var.m135406k().m138522a((fr1) objectRef.f175969b);
                } catch (IOException e3) {
                    dd0.m135362a(dd0Var, e3);
                }
                Unit unit2 = Unit.f175455a;
            }
            if (kd0VarArr != null) {
                for (kd0 kd0Var : kd0VarArr) {
                    synchronized (kd0Var) {
                        kd0Var.m138134a(jM136437b);
                        Unit unit3 = Unit.f175455a;
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [com.yandex.mobile.ads.impl.g20] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, kotlin.Unit] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() throws Throwable {
            Throwable th;
            g20 g20Var;
            g20 g20Var2 = g20.f152617f;
            IOException e3 = null;
            try {
                try {
                    this.f151461b.m137743a(this);
                    while (this.f151461b.m137744a(false, this)) {
                    }
                    g20 g20Var3 = g20.f152615d;
                    try {
                        this.f151462c.m135390a(g20Var3, g20.f152620i, (IOException) null);
                        v12.m141843a(this.f151461b);
                        g20Var = g20Var3;
                    } catch (IOException e4) {
                        e3 = e4;
                        g20 g20Var4 = g20.f152616e;
                        dd0 dd0Var = this.f151462c;
                        dd0Var.m135390a(g20Var4, g20Var4, e3);
                        v12.m141843a(this.f151461b);
                        g20Var = dd0Var;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    this.f151462c.m135390a(g20Var, g20Var2, e3);
                    v12.m141843a(this.f151461b);
                    throw th;
                }
            } catch (IOException e5) {
                e3 = e5;
            } catch (Throwable th3) {
                th = th3;
                g20Var = g20Var2;
                this.f151462c.m135390a(g20Var, g20Var2, e3);
                v12.m141843a(this.f151461b);
                throw th;
            }
            g20Var2 = Unit.f175455a;
            return g20Var2;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dd0$d */
    /* JADX INFO: loaded from: classes6.dex */
    @SourceDebugExtension
    public static final class C21467d extends ex1 {

        /* JADX INFO: renamed from: e */
        final /* synthetic */ dd0 f151465e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ int f151466f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ List f151467g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21467d(String str, dd0 dd0Var, int i3, List list, boolean z2) {
            super(str, true);
            this.f151465e = dd0Var;
            this.f151466f = i3;
            this.f151467g = list;
        }

        @Override // com.yandex.mobile.ads.impl.ex1
        /* JADX INFO: renamed from: e */
        public final long mo135431e() {
            vg1 vg1Var = this.f151465e.f151437m;
            List responseHeaders = this.f151467g;
            ((ug1) vg1Var).getClass();
            Intrinsics.m151744j(responseHeaders, "responseHeaders");
            try {
                this.f151465e.m135406k().m138519a(this.f151466f, g20.f152620i);
                synchronized (this.f151465e) {
                    this.f151465e.f151425C.remove(Integer.valueOf(this.f151466f));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dd0$e */
    /* JADX INFO: loaded from: classes2.dex */
    @SourceDebugExtension
    public static final class C21468e extends ex1 {

        /* JADX INFO: renamed from: e */
        final /* synthetic */ dd0 f151468e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ int f151469f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ List f151470g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21468e(String str, dd0 dd0Var, int i3, List list) {
            super(str, true);
            this.f151468e = dd0Var;
            this.f151469f = i3;
            this.f151470g = list;
        }

        @Override // com.yandex.mobile.ads.impl.ex1
        /* JADX INFO: renamed from: e */
        public final long mo135431e() {
            vg1 vg1Var = this.f151468e.f151437m;
            List requestHeaders = this.f151470g;
            ((ug1) vg1Var).getClass();
            Intrinsics.m151744j(requestHeaders, "requestHeaders");
            try {
                this.f151468e.m135406k().m138519a(this.f151469f, g20.f152620i);
                synchronized (this.f151468e) {
                    this.f151468e.f151425C.remove(Integer.valueOf(this.f151469f));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dd0$f */
    /* JADX INFO: loaded from: classes10.dex */
    @SourceDebugExtension
    public static final class C21469f extends ex1 {

        /* JADX INFO: renamed from: e */
        final /* synthetic */ dd0 f151471e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ int f151472f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ g20 f151473g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21469f(String str, dd0 dd0Var, int i3, g20 g20Var) {
            super(str, true);
            this.f151471e = dd0Var;
            this.f151472f = i3;
            this.f151473g = g20Var;
        }

        @Override // com.yandex.mobile.ads.impl.ex1
        /* JADX INFO: renamed from: e */
        public final long mo135431e() {
            vg1 vg1Var = this.f151471e.f151437m;
            g20 errorCode = this.f151473g;
            ((ug1) vg1Var).getClass();
            Intrinsics.m151744j(errorCode, "errorCode");
            synchronized (this.f151471e) {
                this.f151471e.f151425C.remove(Integer.valueOf(this.f151472f));
                Unit unit = Unit.f175455a;
            }
            return -1L;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dd0$g */
    /* JADX INFO: loaded from: classes8.dex */
    @SourceDebugExtension
    public static final class C21470g extends ex1 {

        /* JADX INFO: renamed from: e */
        final /* synthetic */ dd0 f151474e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21470g(String str, dd0 dd0Var) {
            super(str, true);
            this.f151474e = dd0Var;
        }

        @Override // com.yandex.mobile.ads.impl.ex1
        /* JADX INFO: renamed from: e */
        public final long mo135431e() {
            this.f151474e.m135382a(2, 0, false);
            return -1L;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dd0$h */
    /* JADX INFO: loaded from: classes5.dex */
    @SourceDebugExtension
    public static final class C21471h extends ex1 {

        /* JADX INFO: renamed from: e */
        final /* synthetic */ dd0 f151475e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ long f151476f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21471h(String str, dd0 dd0Var, long j3) {
            super(str);
            this.f151475e = dd0Var;
            this.f151476f = j3;
        }

        @Override // com.yandex.mobile.ads.impl.ex1
        /* JADX INFO: renamed from: e */
        public final long mo135431e() {
            boolean z2;
            synchronized (this.f151475e) {
                if (this.f151475e.f151439o < this.f151475e.f151438n) {
                    z2 = true;
                } else {
                    this.f151475e.f151438n++;
                    z2 = false;
                }
            }
            if (z2) {
                dd0.m135362a(this.f151475e, (IOException) null);
                return -1L;
            }
            this.f151475e.m135382a(1, 0, false);
            return this.f151476f;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dd0$i */
    /* JADX INFO: loaded from: classes6.dex */
    @SourceDebugExtension
    public static final class C21472i extends ex1 {

        /* JADX INFO: renamed from: e */
        final /* synthetic */ dd0 f151477e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ int f151478f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ g20 f151479g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21472i(String str, dd0 dd0Var, int i3, g20 g20Var) {
            super(str, true);
            this.f151477e = dd0Var;
            this.f151478f = i3;
            this.f151479g = g20Var;
        }

        @Override // com.yandex.mobile.ads.impl.ex1
        /* JADX INFO: renamed from: e */
        public final long mo135431e() {
            try {
                this.f151477e.m135392b(this.f151478f, this.f151479g);
                return -1L;
            } catch (IOException e3) {
                dd0.m135362a(this.f151477e, e3);
                return -1L;
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dd0$j */
    /* JADX INFO: loaded from: classes9.dex */
    @SourceDebugExtension
    public static final class C21473j extends ex1 {

        /* JADX INFO: renamed from: e */
        final /* synthetic */ dd0 f151480e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ int f151481f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ long f151482g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21473j(String str, dd0 dd0Var, int i3, long j3) {
            super(str, true);
            this.f151480e = dd0Var;
            this.f151481f = i3;
            this.f151482g = j3;
        }

        @Override // com.yandex.mobile.ads.impl.ex1
        /* JADX INFO: renamed from: e */
        public final long mo135431e() {
            try {
                this.f151480e.m135406k().m138518a(this.f151481f, this.f151482g);
                return -1L;
            } catch (IOException e3) {
                dd0.m135362a(this.f151480e, e3);
                return -1L;
            }
        }
    }

    static {
        fr1 fr1Var = new fr1();
        fr1Var.m136435a(7, Settings.DEFAULT_INITIAL_WINDOW_SIZE);
        fr1Var.m136435a(5, Http2.INITIAL_MAX_FRAME_SIZE);
        f151422D = fr1Var;
    }

    public dd0(@NotNull C21464a builder) {
        Intrinsics.m151744j(builder, "builder");
        boolean zM135410a = builder.m135410a();
        this.f151426b = zM135410a;
        this.f151427c = builder.m135412c();
        this.f151428d = new LinkedHashMap();
        String strM135411b = builder.m135411b();
        this.f151429e = strM135411b;
        this.f151431g = builder.m135410a() ? 3 : 2;
        ix1 ix1VarM135418i = builder.m135418i();
        this.f151433i = ix1VarM135418i;
        hx1 hx1VarM137625e = ix1VarM135418i.m137625e();
        this.f151434j = hx1VarM137625e;
        this.f151435k = ix1VarM135418i.m137625e();
        this.f151436l = ix1VarM135418i.m137625e();
        this.f151437m = builder.m135414e();
        fr1 fr1Var = new fr1();
        if (builder.m135410a()) {
            fr1Var.m136435a(7, 16777216);
        }
        this.f151444t = fr1Var;
        fr1 fr1Var2 = f151422D;
        this.f151445u = fr1Var2;
        this.f151449y = fr1Var2.m136437b();
        this.f151450z = builder.m135416g();
        this.f151423A = new ld0(builder.m135415f(), zM135410a);
        this.f151424B = new C21466c(this, new jd0(builder.m135417h(), zM135410a));
        this.f151425C = new LinkedHashSet();
        if (builder.m135413d() != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(builder.m135413d());
            hx1VarM137625e.m137110a(new C21471h(strM135411b + " ping", this, nanos), nanos);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m135362a(dd0 dd0Var, IOException iOException) {
        dd0Var.getClass();
        g20 g20Var = g20.f152616e;
        dd0Var.m135390a(g20Var, g20Var, iOException);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m135365b(int i3) {
        return i3 != 0 && (i3 & 1) == 0;
    }

    /* JADX INFO: renamed from: l */
    public static void m135378l(dd0 dd0Var) throws IOException {
        ix1 taskRunner = ix1.f153966h;
        Intrinsics.m151744j(taskRunner, "taskRunner");
        dd0Var.f151423A.m138515a();
        dd0Var.f151423A.m138525b(dd0Var.f151444t);
        int iM136437b = dd0Var.f151444t.m136437b();
        if (iM136437b != 65535) {
            dd0Var.f151423A.m138518a(0, iM136437b - Settings.DEFAULT_INITIAL_WINDOW_SIZE);
        }
        taskRunner.m137625e().m137110a(new gx1(dd0Var.f151429e, dd0Var.f151424B), 0L);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final synchronized kd0 m135379a(int i3) {
        return (kd0) this.f151428d.get(Integer.valueOf(i3));
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final kd0 m135380a(@NotNull ArrayList requestHeaders, boolean z2) throws IOException {
        int i3;
        kd0 kd0Var;
        Intrinsics.m151744j(requestHeaders, "requestHeaders");
        boolean z3 = true;
        boolean z4 = !z2;
        synchronized (this.f151423A) {
            synchronized (this) {
                try {
                    if (this.f151431g > 1073741823) {
                        m135389a(g20.f152619h);
                    }
                    if (this.f151432h) {
                        throw new C21561ep();
                    }
                    i3 = this.f151431g;
                    this.f151431g = i3 + 2;
                    kd0Var = new kd0(i3, this, z4, false, null);
                    if (z2 && this.f151448x < this.f151449y && kd0Var.m138155n() < kd0Var.m138154m()) {
                        z3 = false;
                    }
                    if (kd0Var.m138158q()) {
                        this.f151428d.put(Integer.valueOf(i3), kd0Var);
                    }
                    Unit unit = Unit.f175455a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f151423A.m138521a(i3, requestHeaders, z4);
        }
        if (z3) {
            this.f151423A.flush();
        }
        return kd0Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m135381a(int i3, int i4, @NotNull BufferedSource source, boolean z2) throws IOException {
        Intrinsics.m151744j(source, "source");
        Buffer buffer = new Buffer();
        long j3 = i4;
        source.require(j3);
        source.read(buffer, j3);
        this.f151435k.m137110a(new hd0(this.f151429e + C14170v8.i.f104246d + i3 + "] onData", this, i3, buffer, i4, z2), 0L);
    }

    /* JADX INFO: renamed from: a */
    public final void m135382a(int i3, int i4, boolean z2) {
        try {
            this.f151423A.m138517a(i3, i4, z2);
        } catch (IOException e3) {
            g20 g20Var = g20.f152616e;
            m135390a(g20Var, g20Var, e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m135383a(int i3, long j3) {
        this.f151434j.m137110a(new C21473j(this.f151429e + C14170v8.i.f104246d + i3 + "] windowUpdate", this, i3, j3), 0L);
    }

    /* JADX INFO: renamed from: a */
    public final void m135384a(int i3, @NotNull g20 errorCode) {
        Intrinsics.m151744j(errorCode, "errorCode");
        this.f151435k.m137110a(new C21469f(this.f151429e + C14170v8.i.f104246d + i3 + "] onReset", this, i3, errorCode), 0L);
    }

    /* JADX INFO: renamed from: a */
    public final void m135385a(int i3, @NotNull List<ib0> requestHeaders) {
        Intrinsics.m151744j(requestHeaders, "requestHeaders");
        synchronized (this) {
            if (this.f151425C.contains(Integer.valueOf(i3))) {
                m135397c(i3, g20.f152616e);
                return;
            }
            this.f151425C.add(Integer.valueOf(i3));
            this.f151435k.m137110a(new C21468e(this.f151429e + C14170v8.i.f104246d + i3 + "] onRequest", this, i3, requestHeaders), 0L);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m135386a(int i3, @NotNull List<ib0> requestHeaders, boolean z2) {
        Intrinsics.m151744j(requestHeaders, "requestHeaders");
        this.f151435k.m137110a(new C21467d(this.f151429e + C14170v8.i.f104246d + i3 + "] onHeaders", this, i3, requestHeaders, z2), 0L);
    }

    /* JADX INFO: renamed from: a */
    public final void m135387a(int i3, boolean z2, @Nullable Buffer buffer, long j3) throws IOException {
        long j4;
        long j5;
        int iMin;
        long j6;
        if (j3 == 0) {
            this.f151423A.m138523a(z2, i3, buffer, 0);
            return;
        }
        while (j3 > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j4 = this.f151448x;
                            j5 = this.f151449y;
                            if (j4 >= j5) {
                                if (!this.f151428d.containsKey(Integer.valueOf(i3))) {
                                    throw new IOException("stream closed");
                                }
                                Intrinsics.m151742h(this, "null cannot be cast to non-null type java.lang.Object");
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    throw th;
                }
                iMin = Math.min((int) Math.min(j3, j5 - j4), this.f151423A.m138524b());
                j6 = iMin;
                this.f151448x += j6;
                Unit unit = Unit.f175455a;
            }
            j3 -= j6;
            this.f151423A.m138523a(z2 && j3 == 0, i3, buffer, iMin);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m135388a(@NotNull fr1 fr1Var) {
        Intrinsics.m151744j(fr1Var, "<set-?>");
        this.f151445u = fr1Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m135389a(@NotNull g20 statusCode) throws IOException {
        Intrinsics.m151744j(statusCode, "statusCode");
        synchronized (this.f151423A) {
            Ref.IntRef intRef = new Ref.IntRef();
            synchronized (this) {
                if (this.f151432h) {
                    return;
                }
                this.f151432h = true;
                int i3 = this.f151430f;
                intRef.f175967b = i3;
                Unit unit = Unit.f175455a;
                this.f151423A.m138520a(i3, statusCode, v12.f159682a);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m135390a(@NotNull g20 connectionCode, @NotNull g20 streamCode, @Nullable IOException iOException) {
        int i3;
        Object[] array;
        Intrinsics.m151744j(connectionCode, "connectionCode");
        Intrinsics.m151744j(streamCode, "streamCode");
        if (v12.f159687f && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        try {
            m135389a(connectionCode);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (this.f151428d.isEmpty()) {
                    array = null;
                } else {
                    array = this.f151428d.values().toArray(new kd0[0]);
                    this.f151428d.clear();
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
        kd0[] kd0VarArr = (kd0[]) array;
        if (kd0VarArr != null) {
            for (kd0 kd0Var : kd0VarArr) {
                try {
                    kd0Var.m138136a(streamCode, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.f151423A.close();
        } catch (IOException unused3) {
        }
        try {
            this.f151450z.close();
        } catch (IOException unused4) {
        }
        this.f151434j.m137120j();
        this.f151435k.m137120j();
        this.f151436l.m137120j();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized boolean m135391a(long j3) {
        if (this.f151432h) {
            return false;
        }
        return this.f151441q >= this.f151440p || j3 < this.f151443s;
    }

    /* JADX INFO: renamed from: b */
    public final void m135392b(int i3, @NotNull g20 statusCode) throws IOException {
        Intrinsics.m151744j(statusCode, "statusCode");
        this.f151423A.m138519a(i3, statusCode);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m135393b(long j3) {
        long j4 = this.f151446v + j3;
        this.f151446v = j4;
        long j5 = j4 - this.f151447w;
        if (j5 >= this.f151444t.m136437b() / 2) {
            m135383a(0, j5);
            this.f151447w += j5;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m135394b() {
        return this.f151426b;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final synchronized kd0 m135395c(int i3) {
        kd0 kd0Var;
        kd0Var = (kd0) this.f151428d.remove(Integer.valueOf(i3));
        Intrinsics.m151742h(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return kd0Var;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m135396c() {
        return this.f151429e;
    }

    /* JADX INFO: renamed from: c */
    public final void m135397c(int i3, @NotNull g20 errorCode) {
        Intrinsics.m151744j(errorCode, "errorCode");
        this.f151434j.m137110a(new C21472i(this.f151429e + C14170v8.i.f104246d + i3 + "] writeSynReset", this, i3, errorCode), 0L);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m135390a(g20.f152615d, g20.f152620i, (IOException) null);
    }

    /* JADX INFO: renamed from: d */
    public final int m135398d() {
        return this.f151430f;
    }

    /* JADX INFO: renamed from: d */
    public final void m135399d(int i3) {
        this.f151430f = i3;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final AbstractC21465b m135400e() {
        return this.f151427c;
    }

    /* JADX INFO: renamed from: f */
    public final int m135401f() {
        return this.f151431g;
    }

    public final void flush() throws IOException {
        this.f151423A.flush();
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final fr1 m135402g() {
        return this.f151444t;
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final fr1 m135403h() {
        return this.f151445u;
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public final LinkedHashMap m135404i() {
        return this.f151428d;
    }

    /* JADX INFO: renamed from: j */
    public final long m135405j() {
        return this.f151449y;
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public final ld0 m135406k() {
        return this.f151423A;
    }

    /* JADX INFO: renamed from: l */
    public final void m135407l() {
        synchronized (this) {
            long j3 = this.f151441q;
            long j4 = this.f151440p;
            if (j3 < j4) {
                return;
            }
            this.f151440p = j4 + 1;
            this.f151443s = System.nanoTime() + ((long) Http2Connection.DEGRADED_PONG_TIMEOUT_NS);
            Unit unit = Unit.f175455a;
            this.f151434j.m137110a(new C21470g(this.f151429e + " ping", this), 0L);
        }
    }
}
