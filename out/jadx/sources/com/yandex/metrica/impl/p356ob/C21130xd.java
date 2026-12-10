package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xd */
/* JADX INFO: loaded from: classes6.dex */
class C21130xd {

    /* JADX INFO: renamed from: a */
    @NonNull
    private c f149195a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private a f149196b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private b f149197c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private Context f149198d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private C20355Uc f149199e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private C21184zd f149200f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private C19857Ad f149201g;

    /* JADX INFO: renamed from: h */
    @NonNull
    private C21156yc f149202h;

    /* JADX INFO: renamed from: i */
    @NonNull
    private final C20644fd f149203i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private C19981Fc f149204j;

    /* JADX INFO: renamed from: k */
    @NonNull
    private Map<String, C20671gd> f149205k;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xd$a */
    /* JADX INFO: loaded from: classes2.dex */
    public static class a {
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xd$b */
    /* JADX INFO: loaded from: classes5.dex */
    public static class b {
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xd$c */
    /* JADX INFO: loaded from: classes11.dex */
    public static class c {
    }

    public C21130xd(@NonNull Context context, @Nullable C20355Uc c20355Uc, @NonNull C19857Ad c19857Ad, @NonNull C21156yc c21156yc, @Nullable C20919pi c20919pi) {
        this(context, c20355Uc, new c(), new C20644fd(c20919pi), new a(), new b(), c19857Ad, c21156yc);
    }

    @VisibleForTesting
    C21130xd(@NonNull Context context, @Nullable C20355Uc c20355Uc, @NonNull c cVar, @NonNull C20644fd c20644fd, @NonNull a aVar, @NonNull b bVar, @NonNull C19857Ad c19857Ad, @NonNull C21156yc c21156yc) {
        this.f149205k = new HashMap();
        this.f149198d = context;
        this.f149199e = c20355Uc;
        this.f149195a = cVar;
        this.f149203i = c20644fd;
        this.f149196b = aVar;
        this.f149197c = bVar;
        this.f149201g = c19857Ad;
        this.f149202h = c21156yc;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public Location m133373a() {
        return this.f149203i.mo130931a();
    }

    /* JADX INFO: renamed from: a */
    public void m133374a(@NonNull Location location) {
        String provider = location.getProvider();
        C20671gd c20671gd = this.f149205k.get(provider);
        if (c20671gd == null) {
            if (this.f149200f == null) {
                c cVar = this.f149195a;
                Context context = this.f149198d;
                cVar.getClass();
                this.f149200f = new C21184zd(null, C20254Qa.m130989a(context).m131004f(), new C19906Cc(context), new C20191Nm(), C20219P0.m130902i().m130908d(), C20219P0.m130902i().m130907c());
            }
            if (this.f149204j == null) {
                a aVar = this.f149196b;
                C21184zd c21184zd = this.f149200f;
                C20644fd c20644fd = this.f149203i;
                aVar.getClass();
                this.f149204j = new C19981Fc(c21184zd, c20644fd);
            }
            b bVar = this.f149197c;
            C20355Uc c20355Uc = this.f149199e;
            C19981Fc c19981Fc = this.f149204j;
            C19857Ad c19857Ad = this.f149201g;
            C21156yc c21156yc = this.f149202h;
            bVar.getClass();
            c20671gd = new C20671gd(c20355Uc, c19981Fc, null, 0L, new C20270R2(), c19857Ad, c21156yc);
            this.f149205k.put(provider, c20671gd);
        } else {
            c20671gd.m132178a(this.f149199e);
        }
        c20671gd.m132177a(location);
    }

    /* JADX INFO: renamed from: a */
    public void m133375a(@NonNull C20262Qi c20262Qi) {
        if (c20262Qi.m131052d() != null) {
            this.f149203i.m130980c(c20262Qi.m131052d());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m133376a(@Nullable C20355Uc c20355Uc) {
        this.f149199e = c20355Uc;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public C20644fd m133377b() {
        return this.f149203i;
    }
}
