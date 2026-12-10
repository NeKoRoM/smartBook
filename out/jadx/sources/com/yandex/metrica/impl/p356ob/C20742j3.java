package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.os.Handler;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.C21199l;
import com.yandex.metrica.InterfaceC19812f;
import com.yandex.metrica.rtm.wrapper.InterfaceC21209e;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.j3 */
/* JADX INFO: loaded from: classes11.dex */
@AnyThread
public class C20742j3 implements InterfaceC20550c1 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f147652a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final Handler f147653b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20467Z f147654c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20616ec f147655d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final InterfaceExecutorC21005sn f147656e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final C19893C f147657f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private volatile C20220P1 f147658g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private AbstractC20665g7 f147659h;

    /* JADX INFO: renamed from: i */
    @NonNull
    private final InterfaceC21209e f147660i;

    /* JADX INFO: renamed from: j */
    @NonNull
    private final C20929q1 f147661j;

    /* JADX INFO: renamed from: k */
    private boolean f147662k;

    @VisibleForTesting
    C20742j3(@NonNull Context context, @NonNull C20616ec c20616ec, @NonNull C20978rn c20978rn, @NonNull C20467Z c20467z, @NonNull C19893C c19893c, @NonNull C21134xh c21134xh, @NonNull C20929q1 c20929q1) {
        this.f147662k = false;
        this.f147652a = context;
        this.f147656e = c20978rn;
        this.f147657f = c19893c;
        this.f147661j = c20929q1;
        AbstractC19866Am.m130048a(context);
        C19871B2.m130088b();
        this.f147655d = c20616ec;
        c20616ec.m132025c(context);
        this.f147653b = c20978rn.m132895a();
        this.f147654c = c20467z;
        c20467z.m131696a();
        this.f147660i = c21134xh.m133385a(context);
        m132299e();
    }

    C20742j3(@NonNull Context context, @NonNull C20951qn c20951qn) {
        this(context.getApplicationContext(), c20951qn.m132831b(), c20951qn.m132830a());
    }

    private C20742j3(@NonNull Context context, @NonNull C20978rn c20978rn, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn) {
        this(context, new C20616ec(new C20616ec.c(), new C20616ec.e(), new C20616ec.e(), c20978rn, "Client"), c20978rn, new C20467Z(), new C19893C(interfaceExecutorC21005sn), new C21134xh(), new C20929q1());
    }

    /* JADX INFO: renamed from: e */
    private void m132299e() {
        if (!C20740j1.m132295a("com.yandex.metrica.CounterConfiguration")) {
            throw new C20740j1.a("\nClass com.yandex.metrica.CounterConfiguration isn't found.\nPerhaps this is due to obfuscation.\nIf you build your application with ProGuard,\nyou need to keep the Metrica for Apps.\nPlease try to use the following lines of code:\n##########################################\n-keep class com.yandex.metrica.** { *; }\n-dontwarn com.yandex.metrica.**\n##########################################");
        }
        ((C20978rn) this.f147656e).execute(new RunnableC19966Em(this.f147652a));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20550c1
    @NonNull
    /* JADX INFO: renamed from: a */
    public C19893C mo130893a() {
        return this.f147657f;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20550c1
    /* JADX INFO: renamed from: a */
    public synchronized void mo130894a(@NonNull C21199l c21199l, @NonNull InterfaceC20443Y0 interfaceC20443Y0) {
        try {
            if (!this.f147662k) {
                Boolean bool = c21199l.crashReporting;
                Boolean bool2 = Boolean.TRUE;
                if (bool == null) {
                    bool = bool2;
                }
                if (bool.booleanValue() && this.f147658g == null) {
                    C21080vh c21080vh = new C21080vh(this.f147660i);
                    C20773k7 c20773k7 = new C20773k7(this.f147652a, new C20295S2(interfaceC20443Y0, "20799a27-fa80-4b36-b2db-0f8141f24180"), new C20661g3(this), (InterfaceC19812f) null);
                    C20773k7 c20773k8 = new C20773k7(this.f147652a, new C20295S2(interfaceC20443Y0, "0e5e9c33-f8c3-4568-86c5-2e4f57523f72"), new C20688h3(this), (InterfaceC19812f) null);
                    if (this.f147659h == null) {
                        this.f147659h = new C20773k7(this.f147652a, new C20956r1(interfaceC20443Y0, c21199l), new C20715i3(this), c21199l.f149443l);
                    }
                    this.f147658g = new C20220P1(Thread.getDefaultUncaughtExceptionHandler(), Arrays.asList(c21080vh, c20773k7, c20773k8, this.f147659h), C20442Y.m131616g().m131625j(), new C19897C3(), new C19947E3());
                    Thread.setDefaultUncaughtExceptionHandler(this.f147658g);
                }
                Boolean bool3 = c21199l.appOpenTrackingEnabled;
                if (bool3 != null) {
                    bool2 = bool3;
                }
                if (bool2.booleanValue()) {
                    this.f147657f.m130117a();
                }
                this.f147662k = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20550c1
    /* JADX INFO: renamed from: a */
    public void mo130895a(@Nullable Map<String, Object> map) {
        this.f147661j.m132791a(map);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20550c1
    @NonNull
    /* JADX INFO: renamed from: b */
    public InterfaceExecutorC21005sn mo130896b() {
        return this.f147656e;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20550c1
    @NonNull
    /* JADX INFO: renamed from: c */
    public Handler mo130897c() {
        return this.f147653b;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20550c1
    @NonNull
    /* JADX INFO: renamed from: d */
    public InterfaceC20805lc mo130898d() {
        return this.f147655d;
    }
}
