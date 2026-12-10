package com.yandex.metrica.impl.p356ob;

import android.net.LocalServerSocket;
import android.net.LocalSocket;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.p355ac.CrashpadServiceHelper;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e8 */
/* JADX INFO: loaded from: classes5.dex */
@RequiresApi
public class C20612e8 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final String f147288a;

    /* JADX INFO: renamed from: b */
    private LocalServerSocket f147289b;

    /* JADX INFO: renamed from: c */
    private volatile boolean f147290c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20747j8 f147291d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final InterfaceC20365Um<String> f147292e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private final String f147293f;

    /* JADX INFO: renamed from: g */
    private List<InterfaceC20365Um<String>> f147294g;

    /* JADX INFO: renamed from: h */
    private final Thread f147295h;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e8$a */
    /* JADX INFO: loaded from: classes3.dex */
    class a extends Thread {
        a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (C20612e8.this.f147290c) {
                try {
                    LocalSocket localSocketAccept = C20612e8.this.f147289b.accept();
                    byte[] bArr = new byte[256];
                    int i3 = localSocketAccept.getInputStream().read(bArr);
                    localSocketAccept.close();
                    byte[] bArr2 = new byte[i3];
                    System.arraycopy(bArr, 0, bArr2, 0, i3);
                    C20612e8.m132005a(C20612e8.this, new String(bArr2));
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e8$b */
    /* JADX INFO: loaded from: classes11.dex */
    class b implements InterfaceC20365Um<String> {
        b() {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20365Um
        /* JADX INFO: renamed from: b */
        public void mo130081b(@NonNull String str) {
            CrashpadServiceHelper.setUpServiceHelper(str);
        }
    }

    public C20612e8(@NonNull String str, @Nullable String str2) {
        this(str, str2, C20747j8.m132300a(), new b());
    }

    @VisibleForTesting
    C20612e8(@NonNull String str, @Nullable String str2, @NonNull C20747j8 c20747j8, @NonNull InterfaceC20365Um<String> interfaceC20365Um) {
        this.f147290c = false;
        this.f147294g = new LinkedList();
        this.f147295h = new a();
        this.f147288a = str;
        this.f147293f = str2;
        this.f147291d = c20747j8;
        this.f147292e = interfaceC20365Um;
    }

    /* JADX INFO: renamed from: a */
    static void m132005a(C20612e8 c20612e8, String str) {
        synchronized (c20612e8) {
            Iterator<InterfaceC20365Um<String>> it = c20612e8.f147294g.iterator();
            while (it.hasNext()) {
                it.next().mo130081b(str);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m132008a(@NonNull InterfaceC20365Um<String> interfaceC20365Um) {
        synchronized (this) {
            this.f147294g.add(interfaceC20365Um);
        }
        if (this.f147290c || this.f147293f == null) {
            return;
        }
        synchronized (this) {
            if (!this.f147290c) {
                try {
                    if (this.f147291d.m132301b()) {
                        this.f147289b = new LocalServerSocket(this.f147288a);
                        this.f147290c = true;
                        this.f147292e.mo130081b(this.f147293f);
                        this.f147295h.start();
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m132009b(@NonNull InterfaceC20365Um<String> interfaceC20365Um) {
        this.f147294g.remove(interfaceC20365Um);
    }
}
