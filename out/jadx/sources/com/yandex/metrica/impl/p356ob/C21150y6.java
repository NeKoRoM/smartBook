package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.impl.C23904Xj;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.y6 */
/* JADX INFO: loaded from: classes13.dex */
public class C21150y6 implements InterfaceC21123x6 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final String f149254a;

    /* JADX INFO: renamed from: b */
    @NonNull
    protected final C20003G9 f149255b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private C21166ym.a f149256c;

    public C21150y6(@NonNull C20003G9 c20003g9, @NonNull String str) {
        this.f149255b = c20003g9;
        this.f149254a = str;
        C21166ym.a aVar = new C21166ym.a();
        try {
            String strM130348f = c20003g9.m130348f(str);
            if (!TextUtils.isEmpty(strM130348f)) {
                aVar = new C21166ym.a(strM130348f);
            }
        } catch (Throwable unused) {
        }
        this.f149256c = aVar;
    }

    /* JADX INFO: renamed from: a */
    private void m133414a(String str, Object obj) {
        try {
            this.f149256c.put(str, obj);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public C21150y6 m133415a(long j3) {
        m133414a(C23904Xj.f164155h, Long.valueOf(j3));
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C21150y6 m133416a(boolean z2) {
        m133414a(C23904Xj.f164156i, Boolean.valueOf(z2));
        return this;
    }

    /* JADX INFO: renamed from: a */
    public void m133417a() {
        this.f149256c = new C21166ym.a();
        m133419b();
    }

    /* JADX INFO: renamed from: b */
    public C21150y6 m133418b(long j3) {
        m133414a(C23904Xj.f164152e, Long.valueOf(j3));
        return this;
    }

    /* JADX INFO: renamed from: b */
    public void m133419b() {
        this.f149255b.m130343c(this.f149254a, this.f149256c.toString());
        this.f149255b.m130433c();
    }

    /* JADX INFO: renamed from: c */
    public C21150y6 m133420c(long j3) {
        m133414a(C23904Xj.f164154g, Long.valueOf(j3));
        return this;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public Long m133421c() {
        return this.f149256c.m133507a(C23904Xj.f164155h);
    }

    /* JADX INFO: renamed from: d */
    public C21150y6 m133422d(long j3) {
        m133414a(C23904Xj.f164153f, Long.valueOf(j3));
        return this;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public Long m133423d() {
        return this.f149256c.m133507a(C23904Xj.f164152e);
    }

    /* JADX INFO: renamed from: e */
    public C21150y6 m133424e(long j3) {
        m133414a(C23904Xj.f164151d, Long.valueOf(j3));
        return this;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public Long m133425e() {
        return this.f149256c.m133507a(C23904Xj.f164154g);
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public Long m133426f() {
        return this.f149256c.m133507a(C23904Xj.f164153f);
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public Long m133427g() {
        return this.f149256c.m133507a(C23904Xj.f164151d);
    }

    /* JADX INFO: renamed from: h */
    public boolean m133428h() {
        return this.f149256c.length() > 0;
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public Boolean m133429i() {
        C21166ym.a aVar = this.f149256c;
        aVar.getClass();
        try {
            return Boolean.valueOf(aVar.getBoolean(C23904Xj.f164156i));
        } catch (Throwable unused) {
            return null;
        }
    }
}
