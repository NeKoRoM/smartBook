package com.yandex.metrica.impl.p356ob;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.yandex.metrica.AppMetricaDeviceIDListener;
import com.yandex.metrica.C19817i;
import com.yandex.metrica.C21199l;
import com.yandex.metrica.DeferredDeeplinkListener;
import com.yandex.metrica.DeferredDeeplinkParametersListener;
import com.yandex.metrica.IIdentifierCallback;
import com.yandex.metrica.YandexMetricaConfig;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.l3 */
/* JADX INFO: loaded from: classes11.dex */
public class C20796l3 implements InterfaceC20443Y0 {

    /* JADX INFO: renamed from: f */
    @Nullable
    @SuppressLint({"StaticFieldLeak"})
    private static volatile C20796l3 f148120f;

    /* JADX INFO: renamed from: g */
    private static volatile boolean f148121g;

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f148122a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20769k3 f148123b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final FutureTask<InterfaceC20578d1> f148124c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final InterfaceC20550c1 f148125d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C20951qn f148126e;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.l3$a */
    /* JADX INFO: loaded from: classes.dex */
    class a implements Callable<InterfaceC20578d1> {
        a() {
        }

        @Override // java.util.concurrent.Callable
        public InterfaceC20578d1 call() throws Exception {
            return C20796l3.m132536a(C20796l3.this);
        }
    }

    @VisibleForTesting
    C20796l3(@NonNull Context context, @NonNull C20769k3 c20769k3, @NonNull InterfaceC20550c1 interfaceC20550c1, @NonNull C20951qn c20951qn) {
        this.f148122a = context;
        this.f148123b = c20769k3;
        this.f148125d = interfaceC20550c1;
        this.f148126e = c20951qn;
        FutureTask<InterfaceC20578d1> futureTask = new FutureTask<>(new a());
        this.f148124c = futureTask;
        c20951qn.m132831b().execute(futureTask);
    }

    private C20796l3(@NonNull Context context, @NonNull C20769k3 c20769k3, @NonNull C20951qn c20951qn) {
        this(context, c20769k3, c20769k3.m132447a(context, c20951qn), c20951qn);
    }

    /* JADX INFO: renamed from: a */
    static InterfaceC20578d1 m132536a(C20796l3 c20796l3) {
        return c20796l3.f148123b.m132448a(c20796l3.f148122a, c20796l3.f148125d);
    }

    @NonNull
    @AnyThread
    /* JADX INFO: renamed from: a */
    public static C20796l3 m132537a(@NonNull Context context) {
        if (f148120f == null) {
            synchronized (C20796l3.class) {
                try {
                    if (f148120f == null) {
                        f148120f = new C20796l3(context.getApplicationContext(), new C20769k3(), C20442Y.m131616g().m131620d());
                        C20796l3 c20796l3 = f148120f;
                        c20796l3.f148126e.m132831b().execute(new RunnableC20823m3(c20796l3));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f148120f;
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public static void m132538a(@Nullable Location location) {
        m132546f().mo130658a(location);
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public static void m132539a(@Nullable String str) {
        m132546f().setUserProfileID(str);
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public static void m132540a(String str, String str2) {
        m132546f().mo130560c(str, str2);
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public static void m132541a(boolean z2) {
        m132546f().mo130668b(z2);
    }

    @WorkerThread
    /* JADX INFO: renamed from: b */
    public static void m132543b(boolean z2) {
        m132546f().mo130665a(z2);
    }

    @WorkerThread
    /* JADX INFO: renamed from: c */
    public static void m132545c(boolean z2) {
        m132546f().setStatisticsSending(z2);
    }

    @AnyThread
    /* JADX INFO: renamed from: f */
    private static InterfaceC21091w1 m132546f() {
        return m132549i() ? f148120f.m132547g() : C20442Y.m131616g().m131622f();
    }

    @NonNull
    @AnyThread
    /* JADX INFO: renamed from: g */
    private InterfaceC20578d1 m132547g() {
        try {
            return this.f148124c.get();
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    @AnyThread
    /* JADX INFO: renamed from: h */
    public static synchronized boolean m132548h() {
        return f148121g;
    }

    @AnyThread
    /* JADX INFO: renamed from: i */
    public static synchronized boolean m132549i() {
        return (f148120f == null || !f148120f.f148124c.isDone() || f148120f.m132547g().mo130974d() == null) ? false : true;
    }

    @AnyThread
    /* JADX INFO: renamed from: j */
    public static synchronized void m132550j() {
        f148121g = true;
    }

    @Nullable
    @AnyThread
    /* JADX INFO: renamed from: k */
    public static C20796l3 m132551k() {
        return f148120f;
    }

    @NonNull
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public InterfaceC20393W0 m132552a(@NonNull C19817i c19817i) {
        return m132547g().mo130965a(c19817i);
    }

    @Nullable
    @AnyThread
    /* JADX INFO: renamed from: a */
    public String m132553a() {
        return m132547g().mo130966a();
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public void m132554a(DeferredDeeplinkListener deferredDeeplinkListener) {
        m132547g().mo130968a(deferredDeeplinkListener);
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public void m132555a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        m132547g().mo130969a(deferredDeeplinkParametersListener);
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public void m132556a(@NonNull IIdentifierCallback iIdentifierCallback, @NonNull List<String> list) {
        m132547g().mo130970a(iIdentifierCallback, list);
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public void m132557a(@Nullable Map<String, Object> map) {
        this.f148125d.mo130895a(map);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20443Y0
    @NonNull
    /* JADX INFO: renamed from: b */
    public InterfaceC20418X0 mo130845b() {
        return m132547g().mo130845b();
    }

    @WorkerThread
    /* JADX INFO: renamed from: b */
    public void m132558b(@NonNull AppMetricaDeviceIDListener appMetricaDeviceIDListener) {
        m132547g().mo130967a(appMetricaDeviceIDListener);
    }

    @WorkerThread
    /* JADX INFO: renamed from: b */
    public void m132559b(@NonNull YandexMetricaConfig yandexMetricaConfig, @NonNull C21199l c21199l) {
        m132547g().mo130971a(yandexMetricaConfig, c21199l);
    }

    @AnyThread
    /* JADX INFO: renamed from: b */
    public void m132560b(@NonNull C21199l c21199l) {
        this.f148125d.mo130894a(c21199l, this);
    }

    @Nullable
    @AnyThread
    /* JADX INFO: renamed from: c */
    public String m132561c() {
        return m132547g().mo130972c();
    }

    @WorkerThread
    /* JADX INFO: renamed from: c */
    public void m132562c(@NonNull C19817i c19817i) {
        m132547g().mo130973c(c19817i);
    }

    @Nullable
    @WorkerThread
    /* JADX INFO: renamed from: d */
    public C21010t1 m132563d() {
        return m132547g().mo130974d();
    }

    @NonNull
    @AnyThread
    /* JADX INFO: renamed from: e */
    public InterfaceC20805lc m132564e() {
        return this.f148125d.mo130898d();
    }
}
