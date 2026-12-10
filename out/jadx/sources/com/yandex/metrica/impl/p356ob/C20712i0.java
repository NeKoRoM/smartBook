package com.yandex.metrica.impl.p356ob;

import android.app.Activity;
import android.content.Context;
import com.yandex.metrica.IReporter;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.i0 */
/* JADX INFO: loaded from: classes14.dex */
public final class C20712i0 {

    /* JADX INFO: renamed from: a */
    private Context f147572a;

    /* JADX INFO: renamed from: b */
    private final C21143y.b f147573b;

    /* JADX INFO: renamed from: c */
    private final C21143y f147574c;

    /* JADX INFO: renamed from: d */
    private final IReporter f147575d;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.i0$a */
    /* JADX INFO: loaded from: classes11.dex */
    static final class a implements C21143y.b {
        a() {
        }

        @Override // com.yandex.metrica.impl.p356ob.C21143y.b
        /* JADX INFO: renamed from: a */
        public final void mo130118a(@NotNull Activity activity, @NotNull C21143y.a aVar) {
            int iOrdinal = aVar.ordinal();
            if (iOrdinal == 1) {
                C20712i0.this.f147575d.resumeSession();
            } else {
                if (iOrdinal != 2) {
                    return;
                }
                C20712i0.this.f147575d.pauseSession();
            }
        }
    }

    @JvmOverloads
    public C20712i0(@NotNull C21143y c21143y) {
        this(c21143y, null, 2);
    }

    @JvmOverloads
    public C20712i0(@NotNull C21143y c21143y, @NotNull IReporter iReporter) {
        this.f147574c = c21143y;
        this.f147575d = iReporter;
        this.f147573b = new a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C20712i0(C21143y c21143y, IReporter iReporter, int i3) {
        InterfaceC20393W0 interfaceC20393W0M130885a;
        if ((i3 & 2) != 0) {
            interfaceC20393W0M130885a = C20211Oh.m130885a();
            Intrinsics.m151743i(interfaceC20393W0M130885a, "YandexMetricaSelfReportFacade.getReporter()");
        } else {
            interfaceC20393W0M130885a = null;
        }
        this(c21143y, interfaceC20393W0M130885a);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m132259a(@NotNull Context context) {
        if (this.f147572a == null) {
            Context applicationContext = context.getApplicationContext();
            this.f147574c.m133401a(applicationContext);
            this.f147574c.m133402a(this.f147573b, C21143y.a.RESUMED, C21143y.a.PAUSED);
            this.f147572a = applicationContext;
        }
    }
}
