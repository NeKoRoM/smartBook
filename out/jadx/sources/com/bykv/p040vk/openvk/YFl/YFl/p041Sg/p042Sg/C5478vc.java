package com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.DSW.C5495Sg;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.YFl.C5471Sg;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.YFl.C5472tN;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p043Sg.C5469tN;
import com.bytedance.sdk.component.qsH.C6119vc;
import com.bytedance.sdk.component.qsH.DSW;
import com.bytedance.sdk.component.qsH.qsH;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.vc */
/* JADX INFO: loaded from: classes7.dex */
public class C5478vc {

    /* JADX INFO: renamed from: m */
    private static volatile C5478vc f62168m;

    /* JADX INFO: renamed from: a */
    private volatile ServerSocket f62169a;

    /* JADX INFO: renamed from: b */
    private volatile int f62170b;

    /* JADX INFO: renamed from: c */
    private final AtomicInteger f62171c = new AtomicInteger(0);

    /* JADX INFO: renamed from: d */
    private volatile C5469tN f62172d;

    /* JADX INFO: renamed from: e */
    private volatile C5472tN f62173e;

    /* JADX INFO: renamed from: f */
    private volatile C5471Sg f62174f;

    /* JADX INFO: renamed from: g */
    private final SparseArray f62175g;

    /* JADX INFO: renamed from: h */
    private final DSW.InterfaceC5464tN f62176h;

    /* JADX INFO: renamed from: i */
    private volatile C5475tN f62177i;

    /* JADX INFO: renamed from: j */
    private volatile C5475tN f62178j;

    /* JADX INFO: renamed from: k */
    private final Runnable f62179k;

    /* JADX INFO: renamed from: l */
    private final AtomicBoolean f62180l;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.vc$YFl */
    private static final class YFl implements Callable<Boolean> {

        /* JADX INFO: renamed from: b */
        private final String f62185b;

        /* JADX INFO: renamed from: c */
        private final int f62186c;

        YFl(String str, int i3) {
            this.f62185b = str;
            this.f62186c = i3;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() {
            Socket socket;
            Throwable th;
            try {
                socket = new Socket(this.f62185b, this.f62186c);
                try {
                    socket.setSoTimeout(2000);
                    OutputStream outputStream = socket.getOutputStream();
                    outputStream.write("Ping\n".getBytes(com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.f62265b));
                    outputStream.flush();
                    if ("OK".equals(new BufferedReader(new InputStreamReader(socket.getInputStream())).readLine())) {
                        Boolean bool = Boolean.TRUE;
                        com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55646v(socket);
                        return bool;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        th.getMessage();
                        C5478vc.m55516p("ping error", Log.getStackTraceString(th));
                    } finally {
                        com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55646v(socket);
                    }
                }
            } catch (Throwable th3) {
                socket = null;
                th = th3;
            }
            return Boolean.FALSE;
        }
    }

    private C5478vc() {
        SparseArray sparseArray = new SparseArray(2);
        this.f62175g = sparseArray;
        this.f62176h = new DSW.InterfaceC5464tN() { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.vc.1
            @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.DSW.InterfaceC5464tN
            /* JADX INFO: renamed from: a */
            public void mo55434a(DSW dsw) {
                synchronized (C5478vc.this.f62175g) {
                    try {
                        Set set = (Set) C5478vc.this.f62175g.get(dsw.m55474i());
                        if (set != null) {
                            set.add(dsw);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.DSW.InterfaceC5464tN
            /* JADX INFO: renamed from: b */
            public void mo55435b(DSW dsw) {
                if (C5481wN.f62206d) {
                    Log.d("ProxyServer", "afterExecute, ProxyTask: ".concat(String.valueOf(dsw)));
                }
                int iM55474i = dsw.m55474i();
                synchronized (C5478vc.this.f62175g) {
                    try {
                        Set set = (Set) C5478vc.this.f62175g.get(iM55474i);
                        if (set != null) {
                            set.remove(dsw);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        };
        this.f62179k = new Runnable() { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.vc.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    int i3 = 0;
                    C5478vc.this.f62169a = new ServerSocket(0, 50, InetAddress.getByName(C5478vc.this.m55510f()));
                    C5478vc c5478vc = C5478vc.this;
                    c5478vc.f62170b = c5478vc.f62169a.getLocalPort();
                    if (C5478vc.this.f62170b == -1) {
                        C5478vc.m55516p("socket not bound", "");
                        C5478vc.this.m55523y();
                        return;
                    }
                    C5474nc.m55501a(C5478vc.this.m55510f(), C5478vc.this.f62170b);
                    if (C5478vc.this.m55508d()) {
                        AtomicInteger unused = C5478vc.this.f62171c;
                        if (C5478vc.this.f62171c.compareAndSet(0, 1)) {
                            AtomicInteger unused2 = C5478vc.this.f62171c;
                            boolean z2 = C5481wN.f62206d;
                            while (C5478vc.this.f62171c.get() == 1) {
                                try {
                                    try {
                                        Socket socketAccept = C5478vc.this.f62169a.accept();
                                        C5469tN c5469tN = C5478vc.this.f62172d;
                                        if (c5469tN != null) {
                                            final DSW dswM55433d = new DSW.YFl().m55431b(c5469tN).m55432c(socketAccept).m55430a(C5478vc.this.f62176h).m55433d();
                                            C6119vc.m57451tN().execute(new qsH("ProxyTask", 10) { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.vc.2.1
                                                @Override // java.lang.Runnable
                                                public void run() {
                                                    dswM55433d.run();
                                                }
                                            });
                                        } else {
                                            com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55646v(socketAccept);
                                        }
                                    } catch (IOException e3) {
                                        C5478vc.m55516p("accept error", Log.getStackTraceString(e3));
                                        i3++;
                                        if (i3 > 3) {
                                            boolean z3 = C5481wN.f62206d;
                                            C5478vc.this.m55523y();
                                        }
                                    }
                                } catch (Throwable th) {
                                    String stackTraceString = Log.getStackTraceString(th);
                                    Log.e("ProxyServer", "proxy server crashed!  ".concat(String.valueOf(stackTraceString)));
                                    C5478vc.m55516p("error", stackTraceString);
                                }
                            }
                            boolean z4 = C5481wN.f62206d;
                            C5478vc.this.m55523y();
                        }
                    }
                } catch (IOException e4) {
                    if (C5481wN.f62206d) {
                        Log.e("ProxyServer", "create ServerSocket error!  " + Log.getStackTraceString(e4));
                    }
                    C5478vc.m55516p("create ServerSocket error", Log.getStackTraceString(e4));
                    C5478vc.this.m55523y();
                }
            }
        };
        this.f62180l = new AtomicBoolean();
        sparseArray.put(0, new HashSet());
        sparseArray.put(1, new HashSet());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public boolean m55508d() {
        DSW dsw = new DSW(new YFl(m55510f(), this.f62170b), 5, 1);
        C6119vc.m57451tN().submit(dsw);
        m55518s();
        try {
            if (((Boolean) dsw.get()).booleanValue()) {
                boolean z2 = C5481wN.f62206d;
                return true;
            }
            Log.e("ProxyServer", "Ping error");
            m55523y();
            return false;
        } catch (Throwable th) {
            Log.getStackTraceString(th);
            m55523y();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public String m55510f() {
        return new String(Base64.decode("MTI3LjAuMC4x".getBytes(), 0));
    }

    /* JADX INFO: renamed from: k */
    public static C5478vc m55514k() {
        if (f62168m == null) {
            synchronized (C5478vc.class) {
                try {
                    if (f62168m == null) {
                        f62168m = new C5478vc();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f62168m;
    }

    /* JADX INFO: renamed from: p */
    static /* synthetic */ void m55516p(String str, String str2) {
    }

    /* JADX INFO: renamed from: s */
    private void m55518s() {
        Socket socketAccept = null;
        try {
            socketAccept = this.f62169a.accept();
            socketAccept.setSoTimeout(2000);
            if ("Ping".equals(new BufferedReader(new InputStreamReader(socketAccept.getInputStream())).readLine())) {
                OutputStream outputStream = socketAccept.getOutputStream();
                outputStream.write("OK\n".getBytes(com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.f62265b));
                outputStream.flush();
            }
        } catch (IOException e3) {
            Log.getStackTraceString(e3);
        } finally {
            com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55646v(socketAccept);
        }
    }

    /* JADX INFO: renamed from: v */
    private void m55520v() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f62175g) {
            try {
                int size = this.f62175g.size();
                for (int i3 = 0; i3 < size; i3++) {
                    SparseArray sparseArray = this.f62175g;
                    Set set = (Set) sparseArray.get(sparseArray.keyAt(i3));
                    if (set != null) {
                        arrayList.addAll(set);
                        set.clear();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((DSW) it.next()).mo55425f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public void m55523y() {
        if (this.f62171c.compareAndSet(1, 2) || this.f62171c.compareAndSet(0, 2)) {
            com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55645u(this.f62169a);
            m55520v();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m55524b() {
        if (this.f62180l.compareAndSet(false, true)) {
            Thread thread = new Thread(this.f62179k);
            thread.setName("csj_proxy_server");
            thread.start();
        }
    }

    /* JADX INFO: renamed from: g */
    C5475tN m55525g() {
        return this.f62177i;
    }

    /* JADX INFO: renamed from: l */
    public String m55526l(boolean z2, boolean z3, String str, String... strArr) {
        List listM55640p;
        String str2;
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        if (!TextUtils.isEmpty(str) && this.f62172d != null) {
            if ((z2 ? this.f62174f : this.f62173e) != null && this.f62171c.get() == 1 && (listM55640p = com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55640p(strArr)) != null) {
                String strM55437b = NjR.m55437b(str, z3 ? str : C5495Sg.m55679a(str), listM55640p);
                if (strM55437b == null) {
                    return strArr[0];
                }
                if (z2) {
                    str2 = "https://" + m55510f() + StringUtils.PROCESS_POSTFIX_DELIMITER + this.f62170b + "?f=1&" + strM55437b;
                } else {
                    str2 = "https://" + m55510f() + StringUtils.PROCESS_POSTFIX_DELIMITER + this.f62170b + "?" + strM55437b;
                }
                return str2.replaceFirst("s", "");
            }
            return strArr[0];
        }
        return strArr[0];
    }

    /* JADX INFO: renamed from: n */
    void m55527n(C5469tN c5469tN) {
        this.f62172d = c5469tN;
    }

    /* JADX INFO: renamed from: o */
    void m55528o(C5472tN c5472tN) {
        this.f62173e = c5472tN;
    }

    /* JADX INFO: renamed from: q */
    boolean m55529q(int i3, String str) {
        if (str == null) {
            return false;
        }
        synchronized (this.f62175g) {
            Set<DSW> set = (Set) this.f62175g.get(i3);
            if (set != null) {
                for (DSW dsw : set) {
                    if (dsw != null && str.equals(dsw.f62125j)) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: t */
    C5475tN m55530t() {
        return this.f62178j;
    }
}
