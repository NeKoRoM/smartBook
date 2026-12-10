package com.apm.insight.p029g;

import android.os.Looper;
import android.os.SystemClock;
import com.apm.insight.C3902b;
import com.apm.insight.C3915c;
import com.apm.insight.C3944i;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.ICrashFilter;
import com.apm.insight.IOOMCallback;
import com.apm.insight.entity.C3926a;
import com.apm.insight.entity.C3927b;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.p021a.C3899a;
import com.apm.insight.p033k.C3954b;
import com.apm.insight.p033k.C3956d;
import com.apm.insight.p033k.RunnableC3961i;
import com.apm.insight.p034l.C3966a;
import com.apm.insight.p034l.C3970e;
import com.apm.insight.p034l.C3971f;
import com.apm.insight.p034l.C3973h;
import com.apm.insight.p034l.C3975j;
import com.apm.insight.p034l.C3979n;
import com.apm.insight.p034l.C3981p;
import com.apm.insight.p034l.C3982q;
import com.apm.insight.p034l.C3986u;
import com.apm.insight.runtime.C3999a;
import com.apm.insight.runtime.C4025o;
import com.apm.insight.runtime.C4026p;
import com.apm.insight.runtime.p035a.C4005f;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.apm.insight.g.a */
/* JADX INFO: loaded from: classes9.dex */
public class C3935a implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a */
    private static C3935a f52070a;

    /* JADX INFO: renamed from: i */
    private static volatile boolean f52071i;

    /* JADX INFO: renamed from: j */
    private static volatile ThreadLocal<Boolean> f52072j = new ThreadLocal<>();

    /* JADX INFO: renamed from: l */
    private static ArrayList<AbstractC3936b> f52073l = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    private Thread.UncaughtExceptionHandler f52074b;

    /* JADX INFO: renamed from: c */
    private InterfaceC3937c f52075c;

    /* JADX INFO: renamed from: d */
    private InterfaceC3937c f52076d;

    /* JADX INFO: renamed from: e */
    private volatile int f52077e = 0;

    /* JADX INFO: renamed from: f */
    private volatile int f52078f = 0;

    /* JADX INFO: renamed from: g */
    private ConcurrentHashMap<String, Object> f52079g = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: h */
    private ConcurrentHashMap<String, Object> f52080h = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: k */
    private JSONArray f52081k;

    private C3935a() {
        m44679d();
    }

    /* JADX INFO: renamed from: a */
    private static int m44666a(Throwable th, Thread thread) {
        int iM44689a = 0;
        for (int i3 = 0; i3 < f52073l.size(); i3++) {
            try {
                try {
                    iM44689a |= f52073l.get(i3).m44689a(th, thread);
                } catch (Throwable th2) {
                    C3915c.m44529a().m44537a("NPTH_CATCH", th2);
                }
            } catch (Throwable unused) {
            }
        }
        return iM44689a;
    }

    /* JADX INFO: renamed from: a */
    public static C3935a m44667a() {
        if (f52070a == null) {
            f52070a = new C3935a();
        }
        return f52070a;
    }

    /* JADX INFO: renamed from: a */
    private String m44668a(File file, boolean z2, Throwable th, String str, Thread thread, boolean z3) {
        String absolutePath = file.getAbsolutePath();
        this.f52080h.put(file.getName(), file);
        try {
            file.getParentFile().mkdirs();
            file.createNewFile();
            NativeImpl.m45123c(absolutePath);
        } catch (Throwable unused) {
        }
        String strM45075a = null;
        if (z3) {
            int iM45135h = NativeImpl.m45135h(absolutePath);
            if (iM45135h > 0) {
                try {
                    NativeImpl.m45112a(iM45135h, C3966a.m44902c(C3944i.m44756g()));
                    NativeImpl.m45112a(iM45135h, "\n");
                    NativeImpl.m45112a(iM45135h, th.getMessage());
                    NativeImpl.m45112a(iM45135h, "\n");
                    NativeImpl.m45112a(iM45135h, th.getClass().getName());
                    if (th.getMessage() != null) {
                        NativeImpl.m45112a(iM45135h, ": ");
                        NativeImpl.m45112a(iM45135h, th.getMessage());
                    }
                    NativeImpl.m45112a(iM45135h, "\n");
                    NativeImpl.m45112a(iM45135h, thread.getName());
                    NativeImpl.m45112a(iM45135h, "\n");
                } catch (Throwable unused2) {
                }
                try {
                    NativeImpl.m45112a(iM45135h, "stack:");
                    NativeImpl.m45112a(iM45135h, "\n");
                } catch (Throwable unused3) {
                }
                C3986u.m45083a(th, iM45135h);
                NativeImpl.m45120b(iM45135h);
            }
        } else {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file, true);
                if (C3982q.m45053a(32768)) {
                    throw new RuntimeException("test exception before write stack");
                }
                fileOutputStream.write((C3966a.m44902c(C3944i.m44756g()) + "\n").getBytes());
                fileOutputStream.write((th.getMessage() + "\n").getBytes());
                fileOutputStream.write((th + "\n").getBytes());
                fileOutputStream.write((thread.getName() + "\n").getBytes());
                try {
                    fileOutputStream.write("stack:\n".getBytes());
                } catch (Throwable unused4) {
                }
                try {
                    if (C3982q.m45053a(Segment.SIZE)) {
                        throw new RuntimeException("test exception npth write stack");
                    }
                    strM45075a = C3986u.m45075a(th, thread, new PrintStream(fileOutputStream), Looper.getMainLooper() == Looper.myLooper() ? new C3970e.a() { // from class: com.apm.insight.g.a.1

                        /* JADX INFO: renamed from: a */
                        boolean f52082a = false;

                        @Override // com.apm.insight.p034l.C3970e.a
                        /* JADX INFO: renamed from: a */
                        public boolean mo44688a(String str2) {
                            if (!this.f52082a && str2.contains("android.os.Looper.loop")) {
                                this.f52082a = true;
                            }
                            return !this.f52082a;
                        }
                    } : new C3970e.a());
                    C3975j.m44967a(fileOutputStream);
                    C3975j.m44967a(fileOutputStream);
                } catch (Throwable th2) {
                    try {
                        if (C3982q.m45053a(Http2.INITIAL_MAX_FRAME_SIZE)) {
                            throw new RuntimeException("test exception system write stack");
                        }
                        th.printStackTrace(new PrintStream(fileOutputStream));
                    } catch (Throwable th3) {
                        try {
                            fileOutputStream.write("err:\n".getBytes());
                            fileOutputStream.write((th2 + "\n").getBytes());
                            fileOutputStream.write((th3 + "\n").getBytes());
                        } catch (Throwable unused5) {
                        }
                    }
                }
            } catch (Throwable unused6) {
            }
        }
        return strM45075a;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0203 A[Catch: all -> 0x0207, TRY_LEAVE, TryCatch #3 {all -> 0x0207, blocks: (B:107:0x01fd, B:109:0x0203), top: B:152:0x01fd }] */
    /* JADX WARN: Code duplicated, block: B:114:0x020b  */
    /* JADX WARN: Code duplicated, block: B:115:0x020d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:121:0x021d  */
    /* JADX WARN: Code duplicated, block: B:148:0x0193 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x021e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x01ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    /* JADX WARN: Code duplicated, block: B:74:0x0183  */
    /* JADX WARN: Code duplicated, block: B:90:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:94:0x01db  */
    /* JADX WARN: Code duplicated, block: B:98:0x01e7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [int] */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    /* JADX WARN: Type inference failed for: r0v20, types: [int] */
    /* JADX WARN: Type inference failed for: r0v22, types: [int] */
    /* JADX WARN: Type inference failed for: r0v36, types: [int] */
    /* JADX WARN: Type inference failed for: r0v38, types: [int] */
    /* JADX WARN: Type inference failed for: r1v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26, types: [com.apm.insight.g.c] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [int] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v8, types: [com.apm.insight.a.a] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Thread] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v9 */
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
    /* JADX INFO: renamed from: a */
    private Throwable m44669a(Thread thread, Throwable th) {
        boolean zM45095c;
        boolean z2;
        long j3;
        boolean z3;
        ?? r9;
        ?? r7;
        ?? r2;
        boolean zM44682g;
        boolean z4;
        String strM44737a;
        String str;
        long j4;
        boolean z5;
        ?? r3;
        ?? r4;
        Thread thread2;
        ?? r5;
        boolean z6;
        Thread threadM44675b = thread;
        if (this.f52077e >= 3 && !C3982q.m45053a(65536)) {
            return null;
        }
        this.f52077e++;
        this.f52078f++;
        if (f52071i) {
            f52072j.set(Boolean.TRUE);
        }
        f52071i = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zM44672a = m44672a(jCurrentTimeMillis);
        try {
            zM45095c = C3986u.m45095c(th);
            if (zM45095c) {
                try {
                    if (C3986u.m45096d(th)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                } catch (Throwable unused) {
                    z2 = false;
                }
            } else {
                z6 = false;
            }
            z2 = z6;
        } catch (Throwable unused2) {
            zM45095c = false;
        }
        try {
            try {
                String strM44737a2 = C3944i.m44737a(jCurrentTimeMillis, zM44672a ? CrashType.LAUNCH : CrashType.JAVA, zM45095c, false);
                File file = new File(C3979n.m45001a(C3944i.m44756g()), strM44737a2);
                File file2 = new File(file, "logEventStack");
                Throwable th2 = th;
                File file3 = file2;
                String str2 = strM44737a2;
                String strM44668a = m44668a(file2, zM45095c, th2, str2, thread, z2);
                z4 = (m44666a(th, threadM44675b) & 1) != 0 || (strM44668a != null && C3944i.m44758i().isCrashIgnored(strM44668a));
                try {
                    JSONArray jSONArrayM44621a = C3927b.m44621a(th, threadM44675b, file);
                    this.f52081k = jSONArrayM44621a;
                    if (jSONArrayM44621a == null || z4) {
                        strM44737a = C3944i.m44737a(jCurrentTimeMillis, zM44672a ? CrashType.LAUNCH : CrashType.JAVA, zM45095c, true);
                        File file4 = new File(C3979n.m45001a(C3944i.m44756g()), strM44737a);
                        file.renameTo(file4);
                        file3 = new File(file4, "logEventStack");
                    } else {
                        strM44737a = strM44737a2;
                    }
                    C3971f.m44925a();
                    C3954b.m44795a().m44817b();
                    zM44682g = m44682g();
                    boolean z7 = th2;
                    z7 = th2;
                    long j5 = str2;
                    j5 = str2;
                    if (z2 && zM44682g) {
                        boolean z8 = zM44672a;
                        long j6 = jCurrentTimeMillis;
                        try {
                            m44670a(thread, th, z8, j6);
                            z7 = z8;
                            j5 = j6;
                        } catch (Throwable th3) {
                            th = th3;
                            j3 = jCurrentTimeMillis;
                            z3 = zM44672a;
                            r9 = th;
                            r7 = threadM44675b;
                            r2 = 1;
                            try {
                                if (!C3986u.m45095c(th)) {
                                    C3981p.m45046a(th);
                                }
                                if (!z4) {
                                    synchronized (this) {
                                        this.f52078f -= r2;
                                        this.f52077e -= r2;
                                    }
                                    return m44673b((Throwable) r9, (Thread) r7);
                                }
                                if (z2 && !zM44682g) {
                                    m44670a(thread, th, z3, j3);
                                }
                                m44681f();
                                m44680e();
                                m44677c(thread, th);
                                return null;
                            } catch (Throwable th4) {
                                if (z4) {
                                    synchronized (this) {
                                        this.f52078f -= r2;
                                        this.f52077e -= r2;
                                        return m44673b((Throwable) r9, (Thread) r7);
                                    }
                                }
                                if (z2 && !zM44682g) {
                                    try {
                                        m44670a(thread, th, z3, j3);
                                    } catch (Throwable unused3) {
                                        throw th4;
                                    }
                                }
                                m44681f();
                                m44680e();
                                m44677c(thread, th);
                                throw th4;
                            }
                        }
                    }
                    if (C3982q.m45053a(1)) {
                        this.f52080h.clear();
                    }
                    CrashType crashType = zM44672a ? CrashType.LAUNCH : CrashType.JAVA;
                    StringBuilder sb = new StringBuilder();
                    ?? r6 = "[uncaughtException] isLaunchCrash=";
                    sb.append("[uncaughtException] isLaunchCrash=");
                    sb.append(zM44672a);
                    C3981p.m45041a((Object) sb.toString());
                    ?? M44421a = C3899a.m44421a();
                    M44421a.m44422a(crashType, jCurrentTimeMillis, strM44737a);
                    threadM44675b = m44675b(thread, th);
                    try {
                        if (threadM44675b != 0) {
                            try {
                                InterfaceC3937c interfaceC3937c = this.f52075c;
                                if (interfaceC3937c != null && zM44672a && interfaceC3937c.mo44692a(th)) {
                                    try {
                                        j5 = jCurrentTimeMillis;
                                        z7 = zM44672a;
                                        M44421a = 1;
                                        r6 = th;
                                        this.f52075c.mo44691a(jCurrentTimeMillis, thread, th, strM44737a, file3, strM44668a, z4);
                                        str = "[uncaughtException] mLaunchCrashDisposer " + th.toString();
                                        C3981p.m45041a((Object) str);
                                        thread2 = threadM44675b;
                                        r4 = M44421a;
                                        r3 = r6;
                                        z5 = z7;
                                        j4 = j5;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        j5 = jCurrentTimeMillis;
                                        z7 = zM44672a;
                                        r6 = th;
                                        threadM44675b = threadM44675b;
                                        M44421a = 1;
                                        r7 = threadM44675b;
                                        r9 = r6;
                                        r2 = M44421a;
                                        z3 = z7;
                                        j3 = j5;
                                        if (!C3986u.m45095c(th)) {
                                            C3981p.m45046a(th);
                                        }
                                        if (!z4) {
                                            synchronized (this) {
                                                this.f52078f -= r2;
                                                this.f52077e -= r2;
                                                return m44673b((Throwable) r9, (Thread) r7);
                                            }
                                        }
                                        if (z2) {
                                            m44670a(thread, th, z3, j3);
                                        }
                                        m44681f();
                                    }
                                } else {
                                    j5 = jCurrentTimeMillis;
                                    z7 = zM44672a;
                                    r6 = th;
                                    M44421a = 1;
                                    r4 = 1;
                                    M44421a = 1;
                                    if (threadM44675b != 0) {
                                        try {
                                            r5 = this.f52076d;
                                            if (r5 == 0 && r5.mo44692a(r6)) {
                                                this.f52076d.mo44691a(j5, thread, th, strM44737a, file3, strM44668a, z4);
                                                str = "[uncaughtException] mLaunchCrashDisposer " + th.toString();
                                                r6 = r6;
                                                z7 = z7;
                                                j5 = j5;
                                                C3981p.m45041a((Object) str);
                                                thread2 = threadM44675b;
                                                r4 = M44421a;
                                                r3 = r6;
                                                z5 = z7;
                                                j4 = j5;
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            threadM44675b = threadM44675b;
                                            r7 = threadM44675b;
                                            r9 = r6;
                                            r2 = M44421a;
                                            z3 = z7;
                                            j3 = j5;
                                            if (!C3986u.m45095c(th)) {
                                                C3981p.m45046a(th);
                                            }
                                            if (!z4) {
                                                synchronized (this) {
                                                    this.f52078f -= r2;
                                                    this.f52077e -= r2;
                                                    return m44673b((Throwable) r9, (Thread) r7);
                                                }
                                            }
                                            if (z2) {
                                                m44670a(thread, th, z3, j3);
                                            }
                                            m44681f();
                                        }
                                    }
                                    thread2 = threadM44675b;
                                    r3 = r6;
                                    z5 = z7;
                                    j4 = j5;
                                }
                                if (!z4) {
                                    Thread thread3 = thread2;
                                    ?? r10 = r3;
                                    synchronized (this) {
                                        this.f52078f -= r4;
                                        this.f52077e -= r4;
                                    }
                                    return m44673b((Throwable) r10, thread3);
                                }
                                if (!z2 && !zM44682g) {
                                    m44670a(thread, th, z5, j4);
                                }
                                m44681f();
                                m44680e();
                                m44677c(thread, th);
                            } catch (Throwable th7) {
                                th = th7;
                                j3 = jCurrentTimeMillis;
                                z3 = zM44672a;
                                r2 = 1;
                                r9 = th;
                                r7 = threadM44675b;
                                if (!C3986u.m45095c(th)) {
                                    C3981p.m45046a(th);
                                }
                                if (!z4) {
                                    synchronized (this) {
                                        this.f52078f -= r2;
                                        this.f52077e -= r2;
                                        return m44673b((Throwable) r9, (Thread) r7);
                                    }
                                }
                                if (z2) {
                                    m44670a(thread, th, z3, j3);
                                }
                                m44681f();
                            }
                        } else {
                            j5 = jCurrentTimeMillis;
                            z7 = zM44672a;
                            r6 = th;
                            M44421a = 1;
                            r4 = 1;
                            M44421a = 1;
                            if (threadM44675b != 0) {
                                r5 = this.f52076d;
                                if (r5 == 0) {
                                }
                            }
                            thread2 = threadM44675b;
                            r3 = r6;
                            z5 = z7;
                            j4 = j5;
                            if (!z4) {
                                Thread thread4 = thread2;
                                ?? r11 = r3;
                                synchronized (this) {
                                    this.f52078f -= r4;
                                    this.f52077e -= r4;
                                    return m44673b((Throwable) r11, thread4);
                                }
                            }
                            if (!z2) {
                            }
                            m44681f();
                            m44680e();
                            m44677c(thread, th);
                        }
                    } catch (Throwable th8) {
                        th = th8;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    j3 = jCurrentTimeMillis;
                    z3 = zM44672a;
                    r9 = th;
                    r7 = threadM44675b;
                    r2 = 1;
                    zM44682g = false;
                }
            } catch (Throwable th10) {
                th = th10;
                j3 = jCurrentTimeMillis;
                z3 = zM44672a;
                r9 = th;
                r7 = threadM44675b;
                r2 = 1;
                zM44682g = false;
                z4 = false;
            }
        } catch (Throwable unused4) {
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private void m44670a(Thread thread, Throwable th, boolean z2, long j3) {
        List<IOOMCallback> listM45306a = C4025o.m45367a().m45306a();
        CrashType crashType = z2 ? CrashType.LAUNCH : CrashType.JAVA;
        for (IOOMCallback iOOMCallback : listM45306a) {
            try {
                if (iOOMCallback instanceof C3902b) {
                    ((C3902b) iOOMCallback).m44428a(crashType, th, thread, j3, this.f52081k);
                } else {
                    iOOMCallback.onCrash(crashType, th, thread, j3);
                }
            } catch (Throwable th2) {
                C3981p.m45048b(th2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m44671a(final Throwable th) {
        if (th == null) {
            return;
        }
        try {
            C4026p.m45415b().m45466a(new Runnable() { // from class: com.apm.insight.g.a.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C3926a c3926aM44580a = C3926a.m44580a(System.currentTimeMillis(), C3944i.m44756g(), (Thread) null, th);
                        c3926aM44580a.m44599a("userdefine", (Object) 1);
                        C3926a c3926aM45299a = C4005f.m45298a().m45299a(CrashType.CUSTOM_JAVA, c3926aM44580a);
                        if (c3926aM45299a != null) {
                            C3956d.m44824a().m44829b(c3926aM45299a.m44613h());
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m44672a(long j3) {
        return C3939e.m44698a(j3);
    }

    /* JADX INFO: renamed from: b */
    private static Throwable m44673b(Throwable th, Thread thread) {
        for (int i3 = 0; i3 < f52073l.size(); i3++) {
            try {
                try {
                    f52073l.get(i3).m44690b(th, thread);
                } catch (Throwable th2) {
                    return th2;
                }
            } catch (Throwable unused) {
            }
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return null;
        }
        try {
            Looper.loop();
            return null;
        } catch (Throwable th3) {
            return th3;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m44674b() {
        return f52071i;
    }

    /* JADX INFO: renamed from: b */
    private boolean m44675b(Thread thread, Throwable th) {
        ICrashFilter iCrashFilterM44417b = C3944i.m44746b().m44417b();
        if (iCrashFilterM44417b == null) {
            return true;
        }
        try {
            return iCrashFilterM44417b.onJavaCrashFilter(th, thread);
        } catch (Throwable unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m44676c(final String str) {
        if (str == null) {
            return;
        }
        try {
            C4026p.m45415b().m45466a(new Runnable() { // from class: com.apm.insight.g.a.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C3926a c3926a = new C3926a();
                        c3926a.m44599a("data", (Object) str);
                        c3926a.m44599a("userdefine", (Object) 1);
                        C3926a c3926aM45299a = C4005f.m45298a().m45299a(CrashType.CUSTOM_JAVA, c3926a);
                        if (c3926aM45299a != null) {
                            C3956d.m44824a().m44829b(c3926aM45299a.m44613h());
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    private void m44677c(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f52074b;
        if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == this || C3982q.m45053a(512)) {
            return;
        }
        this.f52074b.uncaughtException(thread, th);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m44678c() {
        Boolean bool = f52072j.get();
        return bool != null && bool.booleanValue();
    }

    /* JADX INFO: renamed from: d */
    private void m44679d() {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != this) {
            this.f52074b = defaultUncaughtExceptionHandler;
            Thread.setDefaultUncaughtExceptionHandler(this);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m44680e() {
        synchronized (this) {
            this.f52078f--;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        while (this.f52078f != 0 && SystemClock.uptimeMillis() - jUptimeMillis < 10000) {
            SystemClock.sleep(50L);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m44681f() {
        File fileM45001a = C3979n.m45001a(C3944i.m44756g());
        File fileM45000a = C3979n.m45000a();
        if (C3973h.m44955b(fileM45001a) && C3973h.m44955b(fileM45000a)) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        while (!RunnableC3961i.m44872a() && SystemClock.uptimeMillis() - jUptimeMillis < 10000) {
            try {
                SystemClock.sleep(500L);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private boolean m44682g() {
        return C3999a.m45204a("exception_modules", "oom_callback") == 1;
    }

    /* JADX INFO: renamed from: a */
    public void m44683a(InterfaceC3937c interfaceC3937c) {
        this.f52075c = interfaceC3937c;
    }

    /* JADX INFO: renamed from: a */
    public void m44684a(String str) {
        this.f52079g.put(str, new Object());
    }

    /* JADX INFO: renamed from: a */
    public void m44685a(Thread thread, Throwable th, boolean z2, C3926a c3926a) {
        List<ICrashCallback> listM45312c;
        CrashType crashType;
        if (z2) {
            listM45312c = C4025o.m45367a().m45309b();
            crashType = CrashType.LAUNCH;
        } else {
            listM45312c = C4025o.m45367a().m45312c();
            crashType = CrashType.JAVA;
        }
        for (ICrashCallback iCrashCallback : listM45312c) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            try {
                if (iCrashCallback instanceof C3902b) {
                    ((C3902b) iCrashCallback).m44427a(crashType, C3986u.m45074a(th), thread, this.f52081k);
                } else {
                    iCrashCallback.onCrash(crashType, C3986u.m45074a(th), thread);
                }
                c3926a.m44601b("callback_cost_" + iCrashCallback.getClass().getName(), String.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
            } catch (Throwable th2) {
                C3981p.m45048b(th2);
                c3926a.m44601b("callback_err_" + iCrashCallback.getClass().getName(), String.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m44686b(InterfaceC3937c interfaceC3937c) {
        this.f52076d = interfaceC3937c;
    }

    /* JADX INFO: renamed from: b */
    public boolean m44687b(String str) {
        return this.f52079g.containsKey(str);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        do {
            th = m44669a(thread, th);
        } while (th != null);
    }
}
