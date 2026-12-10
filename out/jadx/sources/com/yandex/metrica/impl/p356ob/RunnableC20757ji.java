package com.yandex.metrica.impl.p356ob;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.TrafficStats;
import android.net.Uri;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.metrica.MetricaService;
import java.io.IOException;
import java.net.BindException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ji */
/* JADX INFO: loaded from: classes9.dex */
public class RunnableC20757ji implements Runnable, InterfaceC20676gi {

    /* JADX INFO: renamed from: a */
    private final ServiceConnection f147725a;

    /* JADX INFO: renamed from: b */
    private final Handler f147726b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final Runnable f147727c;

    /* JADX INFO: renamed from: d */
    private final HashMap<String, InterfaceC20539bi> f147728d;

    /* JADX INFO: renamed from: e */
    private final Context f147729e;

    /* JADX INFO: renamed from: f */
    private volatile boolean f147730f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private ServerSocket f147731g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private C19962Ei f147732h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private C21086vn f147733i;

    /* JADX INFO: renamed from: j */
    @NonNull
    private final InterfaceC20393W0 f147734j;

    /* JADX INFO: renamed from: k */
    @NonNull
    private final C20144M0.d f147735k;

    /* JADX INFO: renamed from: l */
    @NonNull
    private final C20485Zh f147736l;

    /* JADX INFO: renamed from: m */
    @NonNull
    private final C20485Zh f147737m;

    /* JADX INFO: renamed from: n */
    @NonNull
    private final InterfaceC20649fi f147738n;

    /* JADX INFO: renamed from: o */
    @NonNull
    private final C21194zn f147739o;

    /* JADX INFO: renamed from: p */
    @NonNull
    private final InterfaceC20390Vm<C19962Ei, List<Integer>> f147740p;

    /* JADX INFO: renamed from: q */
    @NonNull
    private final C20460Yh f147741q;

    /* JADX INFO: renamed from: r */
    @NonNull
    private final C20730ii f147742r;

    /* JADX INFO: renamed from: s */
    private final String f147743s;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ji$a */
    /* JADX INFO: loaded from: classes8.dex */
    class a implements ServiceConnection {
        a(RunnableC20757ji runnableC20757ji) {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ji$b */
    /* JADX INFO: loaded from: classes14.dex */
    class b extends Handler {
        b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 100) {
                return;
            }
            RunnableC20757ji.this.m132375c();
            try {
                RunnableC20757ji.this.f147729e.unbindService(RunnableC20757ji.this.f147725a);
            } catch (Throwable unused) {
                RunnableC20757ji.this.f147734j.reportEvent("socket_unbind_has_thrown_exception");
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ji$c */
    /* JADX INFO: loaded from: classes8.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RunnableC20757ji runnableC20757ji = RunnableC20757ji.this;
            RunnableC20757ji.m132356a(runnableC20757ji, runnableC20757ji.f147732h);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ji$d */
    /* JADX INFO: loaded from: classes12.dex */
    class d extends HashMap<String, InterfaceC20539bi> {

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ji$d$a */
        /* JADX INFO: loaded from: classes8.dex */
        class a implements InterfaceC20539bi {
            a() {
            }

            @Override // com.yandex.metrica.impl.p356ob.InterfaceC20539bi
            @NonNull
            /* JADX INFO: renamed from: a */
            public AbstractC20511ai mo131869a(@NonNull Socket socket, @NonNull Uri uri, @NonNull C20703hi c20703hi) {
                RunnableC20757ji runnableC20757ji = RunnableC20757ji.this;
                return new C20261Qh(socket, uri, runnableC20757ji, runnableC20757ji.f147732h, RunnableC20757ji.this.f147741q.m131687a(), c20703hi);
            }
        }

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ji$d$b */
        /* JADX INFO: loaded from: classes4.dex */
        class b implements InterfaceC20539bi {
            b() {
            }

            @Override // com.yandex.metrica.impl.p356ob.InterfaceC20539bi
            @NonNull
            /* JADX INFO: renamed from: a */
            public AbstractC20511ai mo131869a(@NonNull Socket socket, @NonNull Uri uri, @NonNull C20703hi c20703hi) {
                RunnableC20757ji runnableC20757ji = RunnableC20757ji.this;
                return new C20595di(socket, uri, runnableC20757ji, runnableC20757ji.f147732h, c20703hi);
            }
        }

        d() {
            put(TtmlNode.TAG_P, new a());
            put("i", new b());
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ji$e */
    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RunnableC20757ji.m132364f(RunnableC20757ji.this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ji$f */
    /* JADX INFO: loaded from: classes12.dex */
    private enum f {
        OK,
        SHOULD_RETRY,
        ORDINARY_FAIL
    }

    @VisibleForTesting
    RunnableC20757ji(@NonNull Context context, @NonNull C20262Qi c20262Qi, @NonNull C20144M0 c20144m0, @NonNull C21194zn c21194zn, @NonNull InterfaceC20393W0 interfaceC20393W0, @NonNull C20485Zh c20485Zh, @NonNull C20485Zh c20485Zh2, @NonNull C20460Yh c20460Yh, @NonNull C20730ii c20730ii, @NonNull InterfaceC20649fi interfaceC20649fi, @NonNull InterfaceC20390Vm<C19962Ei, List<Integer>> interfaceC20390Vm, @NonNull String str) {
        this.f147725a = new a(this);
        this.f147726b = new b(Looper.getMainLooper());
        this.f147727c = new c();
        this.f147728d = new d();
        this.f147729e = context;
        this.f147734j = interfaceC20393W0;
        this.f147736l = c20485Zh;
        this.f147737m = c20485Zh2;
        this.f147738n = interfaceC20649fi;
        this.f147740p = interfaceC20390Vm;
        this.f147739o = c21194zn;
        this.f147741q = c20460Yh;
        this.f147742r = c20730ii;
        String str2 = String.format("[YandexUID%sServer]", str);
        this.f147743s = str2;
        this.f147735k = c20144m0.m130745a(new e(), c21194zn.m133549b(), str2);
        m132359b(c20262Qi.m131038M());
        C19962Ei c19962Ei = this.f147732h;
        if (c19962Ei != null) {
            m132361c(c19962Ei);
        }
    }

    RunnableC20757ji(@NonNull Context context, @NonNull C20262Qi c20262Qi, @NonNull InterfaceC20649fi interfaceC20649fi, @NonNull InterfaceC20390Vm<C19962Ei, List<Integer>> interfaceC20390Vm, @NonNull C20410Wh c20410Wh, @NonNull C20410Wh c20410Wh2, @NonNull String str) {
        this(context, c20262Qi, C20219P0.m130902i().m130912h(), C20219P0.m130902i().m130922s(), C20211Oh.m130885a(), new C20485Zh("open", c20410Wh), new C20485Zh("port_already_in_use", c20410Wh2), new C20460Yh(context, c20262Qi), new C20730ii(), interfaceC20649fi, interfaceC20390Vm, str);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private synchronized f m132353a(@NonNull C19962Ei c19962Ei) {
        f fVar;
        Integer next;
        Throwable th;
        InterfaceC20649fi.a e3;
        try {
            Iterator<Integer> it = this.f147740p.mo130123a(c19962Ei).iterator();
            fVar = f.ORDINARY_FAIL;
            Integer num = null;
            while (this.f147731g == null && it.hasNext()) {
                try {
                    next = it.next();
                    if (next != null) {
                        try {
                            this.f147731g = this.f147738n.mo131196a(next.intValue());
                            fVar = f.OK;
                            this.f147736l.m131730a(this, next.intValue(), c19962Ei);
                        } catch (InterfaceC20649fi.a e4) {
                            e3 = e4;
                            String message = e3.getMessage();
                            Throwable cause = e3.getCause();
                            if (cause != null && message != null) {
                                Map<String, Object> mapM132355a = m132355a(next);
                                ((HashMap) mapM132355a).put("exception", Log.getStackTraceString(cause));
                                this.f147734j.reportEvent(m132358b(message), mapM132355a);
                            }
                        } catch (BindException unused) {
                            num = next;
                            fVar = f.SHOULD_RETRY;
                            this.f147737m.m131730a(this, num.intValue(), c19962Ei);
                        } catch (Throwable th2) {
                            th = th2;
                            Map<String, Object> mapM132355a2 = m132355a(next);
                            ((HashMap) mapM132355a2).put("exception", Log.getStackTraceString(th));
                            this.f147734j.reportEvent(m132358b("open_error"), mapM132355a2);
                        }
                    }
                } catch (InterfaceC20649fi.a e5) {
                    next = num;
                    e3 = e5;
                } catch (BindException unused2) {
                } catch (Throwable th3) {
                    next = num;
                    th = th3;
                }
                num = next;
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return fVar;
    }

    /* JADX INFO: renamed from: a */
    private Map<String, Object> m132354a(int i3, @NonNull C20703hi c20703hi) {
        Map<String, Object> mapM132355a = m132355a(Integer.valueOf(i3));
        HashMap map = (HashMap) mapM132355a;
        map.put("idle_interval", Double.valueOf(this.f147742r.m132279b()));
        map.put("background_interval", Double.valueOf(this.f147742r.m132278a()));
        map.put("request_read_time", Long.valueOf(c20703hi.m132237d()));
        map.put("response_form_time", Long.valueOf(c20703hi.m132238e()));
        map.put("response_send_time", Long.valueOf(c20703hi.m132239f()));
        return mapM132355a;
    }

    /* JADX INFO: renamed from: a */
    private Map<String, Object> m132355a(@Nullable Integer num) {
        HashMap map = new HashMap();
        map.put("port", num == null ? "" : String.valueOf(num));
        return map;
    }

    /* JADX INFO: renamed from: a */
    static void m132356a(RunnableC20757ji runnableC20757ji, C19962Ei c19962Ei) {
        synchronized (runnableC20757ji) {
            if (c19962Ei != null) {
                runnableC20757ji.m132361c(c19962Ei);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private String m132358b(@NonNull String str) {
        return "socket_" + str;
    }

    /* JADX INFO: renamed from: b */
    private void m132359b(@Nullable C19962Ei c19962Ei) {
        this.f147732h = c19962Ei;
        if (c19962Ei != null) {
            this.f147735k.m130751a(c19962Ei.f145084e);
        }
    }

    /* JADX INFO: renamed from: c */
    private synchronized void m132361c(@NonNull C19962Ei c19962Ei) {
        if (!this.f147730f && this.f147735k.m130753a(c19962Ei.f145085f)) {
            this.f147730f = true;
        }
    }

    /* JADX INFO: renamed from: f */
    static void m132364f(RunnableC20757ji runnableC20757ji) {
        runnableC20757ji.getClass();
        Intent intent = new Intent(runnableC20757ji.f147729e, (Class<?>) MetricaService.class);
        intent.setAction("com.yandex.metrica.ACTION_BIND_TO_LOCAL_SERVER");
        try {
            if (!runnableC20757ji.f147729e.bindService(intent, runnableC20757ji.f147725a, 1)) {
                runnableC20757ji.f147734j.reportEvent("socket_bind_has_failed");
            }
        } catch (Throwable unused) {
            runnableC20757ji.f147734j.reportEvent("socket_bind_has_thrown_exception");
        }
        C21086vn c21086vnM133550b = runnableC20757ji.f147739o.m133550b(runnableC20757ji);
        runnableC20757ji.f147733i = c21086vnM133550b;
        c21086vnM133550b.start();
        runnableC20757ji.f147742r.m132281d();
    }

    /* JADX INFO: renamed from: a */
    public void m132365a() {
        this.f147726b.removeMessages(100);
        this.f147742r.m132282e();
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m132366a(@NonNull C20262Qi c20262Qi) {
        try {
            C19962Ei c19962EiM131038M = c20262Qi.m131038M();
            synchronized (this) {
                if (c19962EiM131038M != null) {
                    m132361c(c19962EiM131038M);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m132367a(@NonNull String str) {
        this.f147734j.reportEvent(m132358b(str));
    }

    /* JADX INFO: renamed from: a */
    public void m132368a(@NonNull String str, @Nullable Integer num) {
        this.f147734j.reportEvent(m132358b(str), m132355a(num));
    }

    /* JADX INFO: renamed from: a */
    public void m132369a(@NonNull String str, String str2) {
        HashMap map = new HashMap();
        map.put("uri", str2);
        this.f147734j.reportEvent("socket_" + str, map);
    }

    /* JADX INFO: renamed from: a */
    public void m132370a(@NonNull String str, Throwable th) {
        this.f147734j.reportError(m132358b(str), th);
    }

    /* JADX INFO: renamed from: a */
    public void m132371a(@NonNull Map<String, Object> map, int i3, @NonNull C20703hi c20703hi) {
        Map<String, Object> mapM132354a = m132354a(i3, c20703hi);
        ((HashMap) mapM132354a).put("params", map);
        this.f147734j.reportEvent(m132358b("reversed_sync_succeed"), mapM132354a);
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m132372b() {
        if (this.f147730f) {
            m132365a();
            Handler handler = this.f147726b;
            handler.sendMessageDelayed(handler.obtainMessage(100), TimeUnit.SECONDS.toMillis(this.f147732h.f145080a));
            this.f147742r.m132280c();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m132373b(int i3, @NonNull C20703hi c20703hi) {
        this.f147734j.reportEvent(m132358b("sync_succeed"), m132354a(i3, c20703hi));
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m132374b(@NonNull C20262Qi c20262Qi) {
        try {
            this.f147741q.m131688a(c20262Qi);
            C19962Ei c19962EiM131038M = c20262Qi.m131038M();
            if (c19962EiM131038M != null) {
                this.f147732h = c19962EiM131038M;
                this.f147735k.m130751a(c19962EiM131038M.f145084e);
                m132361c(c19962EiM131038M);
            } else {
                m132375c();
                m132359b((C19962Ei) null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: c */
    synchronized void m132375c() {
        try {
            this.f147730f = false;
            C21086vn c21086vn = this.f147733i;
            if (c21086vn != null) {
                c21086vn.m133296d();
                this.f147733i = null;
            }
            ServerSocket serverSocket = this.f147731g;
            if (serverSocket != null) {
                serverSocket.close();
                this.f147731g = null;
            }
        } catch (IOException unused) {
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        Socket socketAccept;
        ServerSocket serverSocket;
        synchronized (this) {
            try {
                C19962Ei c19962Ei = this.f147732h;
                if (c19962Ei != null && m132353a(c19962Ei) == f.SHOULD_RETRY) {
                    this.f147730f = false;
                    long j3 = this.f147732h.f145089j;
                    C20978rn c20978rn = (C20978rn) this.f147739o.m133549b();
                    c20978rn.m132897a(this.f147727c);
                    c20978rn.m132899a(this.f147727c, j3, TimeUnit.SECONDS);
                    return;
                }
                if (C20345U2.m131417a(26)) {
                    TrafficStats.setThreadStatsTag(40230);
                }
                if (this.f147731g != null) {
                    while (this.f147730f) {
                        synchronized (this) {
                            try {
                                socketAccept = null;
                                serverSocket = this.f147730f ? this.f147731g : null;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (serverSocket != null) {
                            try {
                                socketAccept = serverSocket.accept();
                                C20703hi c20703hi = new C20703hi(new C20191Nm(), new C20166Mm());
                                if (C20345U2.m131417a(26)) {
                                    TrafficStats.tagSocket(socketAccept);
                                }
                                new C20567ci(socketAccept, this, this.f147728d, c20703hi).m131890a();
                                if (socketAccept != null) {
                                    try {
                                        socketAccept.close();
                                    } catch (IOException unused) {
                                    }
                                }
                            } catch (Throwable unused2) {
                                if (socketAccept != null) {
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
