package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.l6 */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC20799l6 implements InterfaceC20880o6<C20934q6> {

    /* JADX INFO: renamed from: a */
    private final C20635f4 f148130a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C21042u6 f148131b;

    /* JADX INFO: renamed from: c */
    private final C21150y6 f148132c;

    /* JADX INFO: renamed from: d */
    private final C21015t6 f148133d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final InterfaceC20393W0 f148134e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final C20191Nm f148135f;

    public AbstractC20799l6(@NonNull C20635f4 c20635f4, @NonNull C21042u6 c21042u6, @NonNull C21150y6 c21150y6, @NonNull C21015t6 c21015t6, @NonNull InterfaceC20393W0 interfaceC20393W0, @NonNull C20191Nm c20191Nm) {
        this.f148130a = c20635f4;
        this.f148131b = c21042u6;
        this.f148132c = c21150y6;
        this.f148133d = c21015t6;
        this.f148134e = interfaceC20393W0;
        this.f148135f = c20191Nm;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20907p6 m132565a(@NonNull Object obj) {
        C20934q6 c20934q6 = (C20934q6) obj;
        if (this.f148132c.m133428h()) {
            this.f148134e.reportEvent("create session with non-empty storage");
        }
        C20635f4 c20635f4 = this.f148130a;
        C21150y6 c21150y6 = this.f148132c;
        long jM133096a = this.f148131b.m133096a();
        C21150y6 c21150y6M133422d = this.f148132c.m133422d(jM133096a);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c21150y6M133422d.m133424e(timeUnit.toSeconds(c20934q6.f148493a)).m133415a(c20934q6.f148493a).m133420c(0L).m133416a(true).m133419b();
        this.f148130a.m132092i().m133028a(jM133096a, this.f148133d.m133004b(), timeUnit.toSeconds(c20934q6.f148494b));
        return new C20907p6(c20635f4, c21150y6, m132566a(), new C20191Nm());
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    C20961r6 m132566a() {
        C20961r6.b bVarM132866d = new C20961r6.b(this.f148133d).m132862a(this.f148132c.m133429i()).m132864b(this.f148132c.m133425e()).m132863a(this.f148132c.m133421c()).m132865c(this.f148132c.m133426f()).m132866d(this.f148132c.m133427g());
        bVarM132866d.f148551a = this.f148132c.m133423d();
        return new C20961r6(bVarM132866d);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final C20907p6 m132567b() {
        if (this.f148132c.m133428h()) {
            return new C20907p6(this.f148130a, this.f148132c, m132566a(), this.f148135f);
        }
        return null;
    }
}
