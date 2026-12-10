package com.json;

import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

/* JADX INFO: renamed from: com.ironsource.a */
/* JADX INFO: loaded from: classes5.dex */
public class C12904a extends Thread {

    /* JADX INFO: renamed from: l */
    private static final int f95329l = 1;

    /* JADX INFO: renamed from: m */
    private static final InterfaceC13307b f95330m = new a();

    /* JADX INFO: renamed from: n */
    private static final InterfaceC13590ih f95331n = new b();

    /* JADX INFO: renamed from: d */
    private final int f95335d;

    /* JADX INFO: renamed from: a */
    private InterfaceC13307b f95332a = f95330m;

    /* JADX INFO: renamed from: b */
    private InterfaceC13590ih f95333b = f95331n;

    /* JADX INFO: renamed from: c */
    private final Handler f95334c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: e */
    private String f95336e = "";

    /* JADX INFO: renamed from: f */
    private boolean f95337f = false;

    /* JADX INFO: renamed from: g */
    private boolean f95338g = false;

    /* JADX INFO: renamed from: h */
    private volatile int f95339h = 0;

    /* JADX INFO: renamed from: i */
    private int f95340i = 1;

    /* JADX INFO: renamed from: j */
    private int f95341j = 0;

    /* JADX INFO: renamed from: k */
    private final Runnable f95342k = new c();

    /* JADX INFO: renamed from: com.ironsource.a$a */
    /* JADX INFO: loaded from: classes3.dex */
    class a implements InterfaceC13307b {
        a() {
        }

        @Override // com.json.InterfaceC13307b
        /* JADX INFO: renamed from: a */
        public void mo90651a() {
        }

        @Override // com.json.InterfaceC13307b
        /* JADX INFO: renamed from: b */
        public void mo90652b() {
            throw new RuntimeException("ANRHandler has given up");
        }
    }

    /* JADX INFO: renamed from: com.ironsource.a$b */
    /* JADX INFO: loaded from: classes13.dex */
    class b implements InterfaceC13590ih {
        b() {
        }

        @Override // com.json.InterfaceC13590ih
        /* JADX INFO: renamed from: a */
        public void mo90653a(InterruptedException interruptedException) {
            Log.w("ANRHandler", "Interrupted: " + interruptedException.getMessage());
        }
    }

    /* JADX INFO: renamed from: com.ironsource.a$c */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C12904a c12904a = C12904a.this;
            c12904a.f95339h = (c12904a.f95339h + 1) % Integer.MAX_VALUE;
        }
    }

    public C12904a(int i3) {
        this.f95335d = i3;
    }

    /* JADX INFO: renamed from: a */
    private String m90641a(StackTraceElement[] stackTraceElementArr) {
        String str = "";
        if (stackTraceElementArr != null && stackTraceElementArr.length > 0) {
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                if (stackTraceElement != null) {
                    str = str + stackTraceElement.toString() + ";\n";
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    public int m90642a() {
        return this.f95341j;
    }

    /* JADX INFO: renamed from: a */
    public C12904a m90643a(InterfaceC13307b interfaceC13307b) {
        if (interfaceC13307b == null) {
            interfaceC13307b = f95330m;
        }
        this.f95332a = interfaceC13307b;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C12904a m90644a(InterfaceC13590ih interfaceC13590ih) {
        if (interfaceC13590ih == null) {
            interfaceC13590ih = f95331n;
        }
        this.f95333b = interfaceC13590ih;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C12904a m90645a(String str) {
        if (str == null) {
            str = "";
        }
        this.f95336e = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C12904a m90646a(boolean z2) {
        this.f95338g = z2;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public void m90647a(int i3) {
        this.f95340i = i3;
    }

    /* JADX INFO: renamed from: b */
    public int m90648b() {
        return this.f95340i;
    }

    /* JADX INFO: renamed from: b */
    public C12904a m90649b(boolean z2) {
        this.f95337f = z2;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public C12904a m90650c() {
        this.f95336e = null;
        return this;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        setName("|ANR-ANRHandler|");
        int i3 = -1;
        while (!isInterrupted() && this.f95341j < this.f95340i) {
            int i4 = this.f95339h;
            this.f95334c.post(this.f95342k);
            try {
                Thread.sleep(this.f95335d);
                if (this.f95339h != i4) {
                    this.f95341j = 0;
                } else if (this.f95338g || !Debug.isDebuggerConnected()) {
                    this.f95341j++;
                    this.f95332a.mo90651a();
                    String str = C13582i9.f100655l;
                    if (str != null && !str.trim().isEmpty()) {
                        new C14210wb(C13582i9.f100655l, String.valueOf(System.currentTimeMillis()), "ANR").m98761a();
                    }
                } else {
                    if (this.f95339h != i3) {
                        Log.w("ANRHandler", "An ANR was detected but ignored because the debugger is connected (you can prevent this with setIgnoreDebugger(true))");
                    }
                    i3 = this.f95339h;
                }
            } catch (InterruptedException e3) {
                this.f95333b.mo90653a(e3);
                return;
            }
        }
        if (this.f95341j >= this.f95340i) {
            this.f95332a.mo90652b();
        }
    }
}
