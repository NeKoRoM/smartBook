package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.P1 */
/* JADX INFO: loaded from: classes11.dex */
public final class C23695P1 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: e */
    public static final AtomicBoolean f163690e = new AtomicBoolean();

    /* JADX INFO: renamed from: a */
    public final InterfaceC23390Ca f163691a;

    /* JADX INFO: renamed from: b */
    public final C23824Ub f163692b = C24385q4.m145682i().m145695l();

    /* JADX INFO: renamed from: c */
    public final C24387q6 f163693c = new C24387q6();

    /* JADX INFO: renamed from: d */
    public final C24637zm f163694d = new C24637zm();

    public C23695P1(C24309n6 c24309n6) {
        this.f163691a = c24309n6;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        StackTraceElement[] stackTrace;
        try {
            f163690e.set(true);
            InterfaceC23390Ca interfaceC23390Ca = this.f163691a;
            C24455sm c24455smApply = this.f163693c.apply(thread);
            C24637zm c24637zm = this.f163694d;
            Thread threadM145943a = ((C24559wm) c24637zm.f166081a).m145943a();
            ArrayList arrayListM146004a = c24637zm.m146004a(threadM145943a, thread);
            if (thread != threadM145943a) {
                try {
                    stackTrace = threadM145943a.getStackTrace();
                } catch (SecurityException unused) {
                    stackTrace = null;
                }
                arrayListM146004a.add(0, (C24455sm) c24637zm.f166082b.apply(threadM145943a, stackTrace));
            }
            interfaceC23390Ca.mo144017a(th, new C23788T(c24455smApply, arrayListM146004a, this.f163692b.m144637b()));
        } catch (Throwable th2) {
            LoggerStorage.getMainPublicOrAnonymousLogger().error(th2, th2.getMessage(), new Object[0]);
        }
    }
}
