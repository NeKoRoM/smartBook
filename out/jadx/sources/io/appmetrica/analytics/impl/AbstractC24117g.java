package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.g */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC24117g {

    /* JADX INFO: renamed from: a */
    public final C24123g5 f164814a;

    /* JADX INFO: renamed from: b */
    public final C23808Tj f164815b;

    /* JADX INFO: renamed from: c */
    public final C23904Xj f164816c;

    /* JADX INFO: renamed from: d */
    public final C23784Sj f164817d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC23680Oa f164818e;

    /* JADX INFO: renamed from: f */
    public final SystemTimeProvider f164819f;

    public AbstractC24117g(@NonNull C24123g5 c24123g5, @NonNull C23808Tj c23808Tj, @NonNull C23904Xj c23904Xj, @NonNull C23784Sj c23784Sj, @NonNull InterfaceC23680Oa interfaceC23680Oa, @NonNull SystemTimeProvider systemTimeProvider) {
        this.f164814a = c24123g5;
        this.f164815b = c23808Tj;
        this.f164816c = c23904Xj;
        this.f164817d = c23784Sj;
        this.f164818e = interfaceC23680Oa;
        this.f164819f = systemTimeProvider;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C23497Gj m145150a(@NonNull C23521Hj c23521Hj) {
        if (this.f164816c.m144748h()) {
            this.f164818e.reportEvent("create session with non-empty storage");
        }
        C24123g5 c24123g5 = this.f164814a;
        C23904Xj c23904Xj = this.f164816c;
        long jM144630a = this.f164815b.m144630a();
        C23904Xj c23904Xj2 = this.f164816c;
        c23904Xj2.m144737a(C23904Xj.f164153f, Long.valueOf(jM144630a));
        c23904Xj2.m144737a(C23904Xj.f164151d, Long.valueOf(c23521Hj.f163357a));
        c23904Xj2.m144737a(C23904Xj.f164155h, Long.valueOf(c23521Hj.f163357a));
        c23904Xj2.m144737a(C23904Xj.f164154g, 0L);
        c23904Xj2.m144737a(C23904Xj.f164156i, Boolean.TRUE);
        c23904Xj2.m144739b();
        this.f164814a.f164842f.m144337a(jM144630a, this.f164817d.f163844a, TimeUnit.MILLISECONDS.toSeconds(c23521Hj.f163358b));
        return new C23497Gj(c24123g5, c23904Xj, m145152a(), new SystemTimeProvider());
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final /* bridge */ C23497Gj m145151a(@NonNull Object obj) {
        return m145150a((C23521Hj) obj);
    }

    /* JADX INFO: renamed from: a */
    public final C23569Jj m145152a() {
        C23545Ij c23545Ij = new C23545Ij(this.f164817d);
        c23545Ij.f163413g = this.f164816c.m144749i();
        c23545Ij.f163412f = this.f164816c.f164159c.m144870a(C23904Xj.f164154g);
        c23545Ij.f163410d = this.f164816c.f164159c.m144870a(C23904Xj.f164155h);
        c23545Ij.f163409c = this.f164816c.f164159c.m144870a(C23904Xj.f164153f);
        c23545Ij.f163414h = this.f164816c.f164159c.m144870a(C23904Xj.f164151d);
        c23545Ij.f163407a = this.f164816c.f164159c.m144870a(C23904Xj.f164152e);
        return new C23569Jj(c23545Ij);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final C23497Gj m145153b() {
        if (this.f164816c.m144748h()) {
            return new C23497Gj(this.f164814a, this.f164816c, m145152a(), this.f164819f);
        }
        return null;
    }
}
