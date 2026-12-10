package com.p346my.tracker.obfuscated;

import android.content.Context;
import android.text.TextUtils;
import com.p346my.tracker.MyTrackerConfig;
import java.net.InetAddress;
import java.net.URL;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.d0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C18167d0 {

    /* JADX INFO: renamed from: b */
    final String f129794b;

    /* JADX INFO: renamed from: c */
    final MyTrackerConfig.OkHttpClientProvider f129795c;

    /* JADX INFO: renamed from: a */
    final AtomicReference<byte[]> f129793a = new AtomicReference<>();

    /* JADX INFO: renamed from: d */
    boolean f129796d = false;

    public C18167d0(C18153a1 c18153a1) {
        this.f129794b = m118545a(c18153a1.m118475l());
        this.f129795c = c18153a1.m118474k();
    }

    /* JADX INFO: renamed from: a */
    static String m118545a(String str) {
        try {
            URL url = new URL(str);
            return url.getProtocol() + "://ip4." + url.getAuthority();
        } catch (Throwable th) {
            C18276z0.m119115a("Ipv4DataProvider: error occurred while creating IPv4 url", th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m118546a() {
        C18276z0.m119114a("Ipv4DataProvider: get IPv4 address");
        byte[] bArr = C18196j.f129914a;
        try {
            AbstractC18275z.b<String> bVarMo118725a = AbstractC18275z.m119108a(this.f129795c).mo118725a(this.f129794b);
            if (!bVarMo118725a.m119113b()) {
                C18276z0.m119114a("Ipv4DataProvider: unsuccessful response from server");
                synchronized (this.f129793a) {
                    this.f129793a.set(bArr);
                    this.f129793a.notify();
                }
                return;
            }
            String strM119112a = bVarMo118725a.m119112a();
            if (TextUtils.isEmpty(strM119112a)) {
                C18276z0.m119114a("Ipv4DataProvider: empty response from server");
                synchronized (this.f129793a) {
                    this.f129793a.set(bArr);
                    this.f129793a.notify();
                }
                return;
            }
            String strOptString = new JSONObject(strM119112a).optString("ip");
            if (TextUtils.isEmpty(strOptString)) {
                C18276z0.m119114a("Ipv4DataProvider: IP is empty");
                synchronized (this.f129793a) {
                    this.f129793a.set(bArr);
                    this.f129793a.notify();
                }
                return;
            }
            C18276z0.m119114a("Ipv4DataProvider: IPv4 address is received " + strOptString);
            byte[] address = InetAddress.getByName(strOptString).getAddress();
            synchronized (this.f129793a) {
                this.f129793a.set(address);
                this.f129793a.notify();
            }
        } catch (Throwable th) {
            try {
                C18276z0.m119119b("Ipv4DataProvider: failed to get IPv4 address", th);
            } finally {
                synchronized (this.f129793a) {
                    this.f129793a.set(bArr);
                    this.f129793a.notify();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118548a(Context context) {
        if (this.f129796d) {
            return;
        }
        this.f129796d = true;
        if (TextUtils.isEmpty(this.f129794b)) {
            C18276z0.m119114a("Ipv4DataProvider: no IPv4 url");
            this.f129793a.set(C18196j.f129914a);
        } else {
            C18181g.m118570b(new Runnable() { // from class: com.my.tracker.obfuscated.t1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f130269b.m118546a();
                }
            });
            this.f129796d = true;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118549a(C18242s0 c18242s0, Context context) {
        String str;
        byte[] bArr = this.f129793a.get();
        if (bArr == null) {
            try {
                C18276z0.m119114a("Ipv4DataProvider: waiting for collecting data");
                synchronized (this.f129793a) {
                    this.f129793a.wait(1000L);
                }
                C18276z0.m119114a("Ipv4DataProvider: timeout for collecting IPv4 has exceeded");
                bArr = this.f129793a.get();
            } catch (Throwable unused) {
                C18276z0.m119114a("Ipv4DataProvider: attempt to block thread retrieving IPv4 finished unsuccessfully");
            }
        }
        if (bArr == null) {
            str = "Ipv4DataProvider: data hasn't been collected yet";
        } else {
            if (bArr != C18196j.f129914a) {
                c18242s0.m118952b(bArr);
                return;
            }
            str = "Ipv4DataProvider: error occurred while collecting data";
        }
        C18276z0.m119114a(str);
    }

    /* JADX INFO: renamed from: b */
    public void m118550b(Context context) {
    }
}
