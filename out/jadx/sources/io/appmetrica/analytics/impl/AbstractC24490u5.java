package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.networktasks.internal.ArgumentsMerger;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.u5 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC24490u5 implements InterfaceC24477ti {

    /* JADX INFO: renamed from: a */
    public BaseRequestConfig f165811a;

    /* JADX INFO: renamed from: b */
    public final BaseRequestConfig.RequestConfigLoader f165812b;

    /* JADX INFO: renamed from: c */
    public C23699P5 f165813c;

    public AbstractC24490u5(@NonNull BaseRequestConfig.RequestConfigLoader<Object, C23699P5> requestConfigLoader, @NonNull C24139gl c24139gl, @NonNull ArgumentsMerger<Object, Object> argumentsMerger) {
        this.f165812b = requestConfigLoader;
        C24235ka.m145367h().m145387s().m145889a(this);
        m145869a(new C23699P5(c24139gl, C24235ka.m145367h().m145387s(), C24235ka.m145367h().m145384p(), argumentsMerger));
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final synchronized BaseRequestConfig m145868a() {
        try {
            if (this.f165811a == null) {
                this.f165811a = this.f165812b.load(this.f165813c);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f165811a;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m145869a(@NonNull C23699P5 c23699p5) {
        this.f165813c = c23699p5;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m145870a(@NonNull C24139gl c24139gl) {
        m145869a(new C23699P5(c24139gl, C24235ka.f165164C.m145387s(), C24235ka.f165164C.m145384p(), m145871b()));
        m145874e();
    }

    /* JADX INFO: renamed from: a */
    public synchronized void mo144288a(@NonNull Object obj) {
        if (!((ArgumentsMerger) this.f165813c.componentArguments).compareWithOtherArguments(obj)) {
            m145869a(new C23699P5(m145872c(), C24235ka.f165164C.m145387s(), C24235ka.f165164C.m145384p(), (ArgumentsMerger) ((ArgumentsMerger) this.f165813c.componentArguments).mergeFrom(obj)));
            m145874e();
        }
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: b */
    public final synchronized ArgumentsMerger<Object, Object> m145871b() {
        return (ArgumentsMerger) this.f165813c.componentArguments;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public final synchronized C24139gl m145872c() {
        return this.f165813c.f163699a;
    }

    /* JADX INFO: renamed from: d */
    public final void m145873d() {
        synchronized (this) {
            this.f165811a = null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m145874e() {
        this.f165811a = null;
    }
}
