package com.apm.insight.runtime;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.C3915c;
import com.apm.insight.C3918d;
import com.apm.insight.C3944i;
import com.apm.insight.C3947j;
import com.apm.insight.C3952k;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.IOOMCallback;
import com.apm.insight.InterfaceC3920e;
import com.apm.insight.InterfaceC3931f;
import com.apm.insight.InterfaceC3934g;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.p021a.C3899a;
import com.apm.insight.p021a.InterfaceC3900b;
import com.apm.insight.p021a.InterfaceC3901c;
import com.apm.insight.p022b.C3905c;
import com.apm.insight.p022b.C3906d;
import com.apm.insight.p022b.C3909g;
import com.apm.insight.p024d.C3919a;
import com.apm.insight.p025e.C3921a;
import com.apm.insight.p029g.C3935a;
import com.apm.insight.p029g.C3938d;
import com.apm.insight.p031i.C3946b;
import com.apm.insight.p033k.C3957e;
import com.apm.insight.p033k.C3959g;
import com.apm.insight.p033k.C3963k;
import com.apm.insight.p033k.InterfaceC3960h;
import com.apm.insight.p033k.RunnableC3961i;
import com.apm.insight.p034l.C3966a;
import com.apm.insight.p034l.C3979n;
import com.apm.insight.p034l.C3981p;
import com.apm.insight.runtime.p035a.C4005f;
import java.io.File;
import java.util.Map;

/* JADX INFO: renamed from: com.apm.insight.runtime.o */
/* JADX INFO: loaded from: classes14.dex */
public class C4025o {

    /* JADX INFO: renamed from: a */
    private static boolean f52406a;

    /* JADX INFO: renamed from: b */
    private static boolean f52407b;

    /* JADX INFO: renamed from: c */
    private static boolean f52408c;

    /* JADX INFO: renamed from: d */
    private static boolean f52409d;

    /* JADX INFO: renamed from: e */
    private static boolean f52410e;

    /* JADX INFO: renamed from: f */
    private static C4013c f52411f = new C4013c();

    /* JADX INFO: renamed from: g */
    private static volatile boolean f52412g = false;

    /* JADX INFO: renamed from: h */
    private static boolean f52413h = false;

    /* JADX INFO: renamed from: a */
    public static C4013c m45367a() {
        return f52411f;
    }

    /* JADX INFO: renamed from: a */
    public static void m45368a(long j3) {
        NativeImpl.m45113a(j3);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m45369a(@NonNull Application application, @NonNull Context context, boolean z2, boolean z3, boolean z4, boolean z5, long j3) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (f52406a) {
                return;
            }
            f52406a = true;
            if (context == null || application == null) {
                throw new IllegalArgumentException("context or Application must be not null.");
            }
            C3944i.m44741a(application, context);
            if (!C3944i.m44769t() || (!m45384a(application) && !m45390b(application) && !m45413q())) {
                if (z2 || z3) {
                    C3935a c3935aM44667a = C3935a.m44667a();
                    if (z3) {
                        c3935aM44667a.m44683a(new C3946b(context));
                    }
                    if (z2) {
                        c3935aM44667a.m44686b(new C3938d(context));
                    }
                    f52407b = true;
                }
                NativeImpl.m45117a();
                if (z4) {
                    boolean zM45118a = NativeImpl.m45118a(context);
                    f52409d = zM45118a;
                    if (!zM45118a) {
                        f52410e = true;
                    }
                }
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    f52412g = true;
                    NativeImpl.m45136h();
                }
                m45402g(z5);
                C3981p.m45041a((Object) ("Npth.init takes " + (SystemClock.uptimeMillis() - jUptimeMillis) + " ms."));
                return;
            }
            Log.e("apminsight", "Inner npth checked.");
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m45370a(@NonNull Context context, boolean z2, boolean z3, boolean z4, boolean z5, long j3) {
        Application applicationM44757h;
        try {
            if (C3944i.m44757h() != null) {
                applicationM44757h = C3944i.m44757h();
            } else if (context instanceof Application) {
                applicationM44757h = (Application) context;
                if (applicationM44757h.getBaseContext() == null) {
                    throw new IllegalArgumentException("The Application passed in when init has not been attached, please pass a attachBaseContext as param and call Npth.setApplication(Application) before init.");
                }
            } else {
                try {
                    applicationM44757h = (Application) context.getApplicationContext();
                    if (applicationM44757h == null) {
                        throw new IllegalArgumentException("Can not get the Application instance since a baseContext was passed in when init, please call Npth.setApplication(Application) before init.");
                    }
                    if (applicationM44757h.getBaseContext() != null) {
                        context = applicationM44757h.getBaseContext();
                    }
                } catch (Throwable unused) {
                    throw new IllegalArgumentException("Can not get the Application instance since a baseContext was passed in when init, please call Npth.setApplication(Application) before init.");
                }
            }
            m45369a(applicationM44757h, context, z2, z3, z4, z5, j3);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m45371a(ICrashCallback iCrashCallback, CrashType crashType) {
        m45367a().m45307a(iCrashCallback, crashType);
    }

    /* JADX INFO: renamed from: a */
    public static void m45372a(IOOMCallback iOOMCallback) {
        m45367a().m45308a(iOOMCallback);
    }

    /* JADX INFO: renamed from: a */
    public static void m45373a(IOOMCallback iOOMCallback, CrashType crashType) {
        m45367a().m45311b(iOOMCallback);
    }

    /* JADX INFO: renamed from: a */
    public static void m45374a(@NonNull InterfaceC3920e interfaceC3920e) {
        C3944i.m44758i().setEncryptImpl(interfaceC3920e);
    }

    /* JADX INFO: renamed from: a */
    public static void m45375a(InterfaceC3960h interfaceC3960h) {
        C3957e.m44836a(interfaceC3960h);
    }

    /* JADX INFO: renamed from: a */
    public static void m45376a(InterfaceC4020j interfaceC4020j) {
        C4021k.m45348a(interfaceC4020j);
    }

    /* JADX INFO: renamed from: a */
    public static void m45377a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C3919a.m44540a(str);
    }

    /* JADX INFO: renamed from: a */
    public static void m45378a(String str, InterfaceC3900b interfaceC3900b, InterfaceC3901c interfaceC3901c) {
        if (TextUtils.isEmpty(str) || !new File(str).exists()) {
            return;
        }
        C3899a.m44421a().m44424a(str, interfaceC3900b, interfaceC3901c);
    }

    /* JADX INFO: renamed from: a */
    public static void m45379a(final String str, final InterfaceC3931f interfaceC3931f) {
        C4026p.m45415b().m45466a(new Runnable() { // from class: com.apm.insight.runtime.o.1
            @Override // java.lang.Runnable
            public void run() {
                if (C3966a.m44901b(C3944i.m44756g())) {
                    C3906d.m44468a(str, interfaceC3931f);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m45380a(String str, @Nullable Map<? extends String, ? extends String> map, @Nullable Map<String, String> map2, @Nullable InterfaceC3934g interfaceC3934g) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C3919a.m44541a(str, map, map2, interfaceC3934g);
    }

    /* JADX INFO: renamed from: a */
    public static void m45381a(String str, @Nullable Map<? extends String, ? extends String> map, @Nullable Map<String, String> map2, @Nullable Map<String, String> map3, @Nullable InterfaceC3934g interfaceC3934g) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C3919a.m44542a(str, map, map2, map3, interfaceC3934g);
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static void m45382a(@NonNull Throwable th) {
        if (C3944i.m44758i().isReportErrorEnable()) {
            C3935a.m44671a(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m45383a(boolean z2) {
        C3944i.m44748b(z2);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m45384a(Context context) {
        try {
            return new File(C3979n.m45031j(context), "npth").exists();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m45385b(long j3) {
        NativeImpl.m45121b(j3);
    }

    /* JADX INFO: renamed from: b */
    public static void m45386b(ICrashCallback iCrashCallback, CrashType crashType) {
        m45367a().m45310b(iCrashCallback, crashType);
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public static void m45387b(String str) {
        if (C3944i.m44758i().isReportErrorEnable()) {
            C3935a.m44676c(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m45388b(boolean z2) {
        C3944i.m44750c(z2);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m45389b() {
        return f52407b;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m45390b(Context context) {
        try {
            return new File(context.getApplicationInfo().nativeLibraryDir, "libnpth.so").exists();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m45391c(long j3) {
        NativeImpl.m45126c(j3);
    }

    /* JADX INFO: renamed from: c */
    public static void m45392c(String str) {
        NativeImpl.m45122b(str);
    }

    /* JADX INFO: renamed from: c */
    public static void m45393c(boolean z2) {
        C3944i.m44751d(z2);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m45394c() {
        return f52408c;
    }

    /* JADX INFO: renamed from: d */
    public static void m45395d(boolean z2) {
        C3944i.m44754e(z2);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m45396d() {
        return f52409d;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m45397e() {
        return f52406a;
    }

    /* JADX INFO: renamed from: f */
    public static void m45399f() {
        if (!f52406a || f52407b) {
            return;
        }
        Context contextM44756g = C3944i.m44756g();
        C3935a c3935aM44667a = C3935a.m44667a();
        c3935aM44667a.m44683a(new C3946b(contextM44756g));
        c3935aM44667a.m44686b(new C3938d(contextM44756g));
    }

    /* JADX INFO: renamed from: g */
    public static void m45401g() {
        if (f52406a) {
            C3909g.m44477a(C3944i.m44756g()).m44480c();
            f52408c = true;
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m45402g(final boolean z2) {
        C4026p.m45415b().m45467a(new Runnable() { // from class: com.apm.insight.runtime.o.2
            @Override // java.lang.Runnable
            public void run() {
                if (!C4025o.f52412g) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.apm.insight.runtime.o.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            boolean unused = C4025o.f52412g = true;
                            NativeImpl.m45136h();
                        }
                    });
                }
                C4025o.m45403h(z2);
            }
        }, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x004f  */
    /* JADX INFO: renamed from: h */
    public static void m45403h(boolean z2) {
        C3918d c3918dM44529a;
        String str;
        Context contextM44756g = C3944i.m44756g();
        C4005f.m45298a();
        C4023m.m45357a();
        C3952k.m44784a("Npth.initAsync-createCallbackThread");
        int iM45119b = NativeImpl.m45119b();
        C3952k.m44783a();
        NativeImpl.m45125c();
        if (!f52410e) {
            if (iM45119b < 0) {
                c3918dM44529a = C3915c.m44529a();
                str = "createCallbackThread faild";
            }
            C3952k.m44784a("Npth.initAsync-NpthDataManager");
            C3921a.m44544a().m44546a(contextM44756g);
            C3952k.m44783a();
            C3915c.m44529a();
            C3952k.m44784a("Npth.initAsync-LaunchScanner");
            RunnableC3961i.m44870a(contextM44756g);
            C3952k.m44783a();
            if (z2) {
                C3952k.m44784a("Npth.initAsync-CrashANRHandler");
                C3909g.m44477a(contextM44756g).m44480c();
                C3952k.m44783a();
                f52408c = z2;
            }
            C3952k.m44784a("Npth.initAsync-EventUploadQueue");
            C3959g.m44856a().m44867b();
            C3952k.m44783a();
            C3952k.m44784a("Npth.initAsync-BlockMonitor");
            C3952k.m44783a();
            C3952k.m44784a("Npth.initAsync-OriginExceptionMonitor");
            C3952k.m44783a();
            NativeImpl.m45131f();
            C3947j.m44775a();
            C3963k.m44884d();
            NativeImpl.m45139j();
            C4028r.m45425a("afterNpthInitAsync", "noValue");
        }
        c3918dM44529a = C3915c.m44529a();
        str = "NativeLibraryLoad faild";
        c3918dM44529a.m44535a(str);
        C3952k.m44784a("Npth.initAsync-NpthDataManager");
        C3921a.m44544a().m44546a(contextM44756g);
        C3952k.m44783a();
        C3915c.m44529a();
        C3952k.m44784a("Npth.initAsync-LaunchScanner");
        RunnableC3961i.m44870a(contextM44756g);
        C3952k.m44783a();
        if (z2) {
            C3952k.m44784a("Npth.initAsync-CrashANRHandler");
            C3909g.m44477a(contextM44756g).m44480c();
            C3952k.m44783a();
            f52408c = z2;
        }
        C3952k.m44784a("Npth.initAsync-EventUploadQueue");
        C3959g.m44856a().m44867b();
        C3952k.m44783a();
        C3952k.m44784a("Npth.initAsync-BlockMonitor");
        C3952k.m44783a();
        C3952k.m44784a("Npth.initAsync-OriginExceptionMonitor");
        C3952k.m44783a();
        NativeImpl.m45131f();
        C3947j.m44775a();
        C3963k.m44884d();
        NativeImpl.m45139j();
        C4028r.m45425a("afterNpthInitAsync", "noValue");
    }

    /* JADX INFO: renamed from: h */
    public static boolean m45404h() {
        if (f52406a && !f52409d) {
            boolean zM45118a = NativeImpl.m45118a(C3944i.m44756g());
            f52409d = zM45118a;
            if (!zM45118a) {
                f52410e = true;
            }
        }
        return f52409d;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m45405i() {
        return C3905c.m44461c();
    }

    /* JADX INFO: renamed from: j */
    public static void m45406j() {
        if (f52406a) {
            C3909g.m44477a(C3944i.m44756g()).m44481d();
            f52408c = false;
        }
    }

    /* JADX INFO: renamed from: k */
    public static boolean m45407k() {
        return C3935a.m44674b() || NativeImpl.m45128d();
    }

    /* JADX INFO: renamed from: l */
    public static boolean m45408l() {
        return C3935a.m44678c() || NativeImpl.m45128d();
    }

    /* JADX INFO: renamed from: m */
    public static boolean m45409m() {
        return C3935a.m44674b();
    }

    /* JADX INFO: renamed from: n */
    public static boolean m45410n() {
        return f52413h;
    }

    /* JADX INFO: renamed from: o */
    public static void m45411o() {
        f52413h = true;
    }

    /* JADX INFO: renamed from: q */
    private static boolean m45413q() {
        return false;
    }
}
