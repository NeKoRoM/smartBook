package com.yandex.mobile.ads.impl;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ao */
/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class C21287ao implements InterfaceC22848yn, ao0.InterfaceC21288a {

    /* JADX INFO: renamed from: j */
    @NotNull
    private static final Object f150009j = new Object();

    /* JADX INFO: renamed from: b */
    @NotNull
    private final wz1 f150010b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final wz1 f150011c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private String f150012d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private String f150013e;

    /* JADX INFO: renamed from: f */
    private boolean f150014f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private String f150015g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private String f150016h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private String f150017i;

    public C21287ao(@NotNull C21355bo cmpV1, @NotNull C21418co cmpV2, @NotNull ao0 preferences) {
        Intrinsics.m151744j(cmpV1, "cmpV1");
        Intrinsics.m151744j(cmpV2, "cmpV2");
        Intrinsics.m151744j(preferences, "preferences");
        this.f150010b = cmpV1;
        this.f150011c = cmpV2;
        for (EnumC22704wn enumC22704wn : EnumC22704wn.values()) {
            m134036a(preferences, enumC22704wn);
        }
        preferences.mo134048a(this);
    }

    /* JADX INFO: renamed from: a */
    private final void m134036a(ao0 ao0Var, EnumC22704wn enumC22704wn) {
        AbstractC21490do abstractC21490doMo134540a = this.f150011c.mo134540a(ao0Var, enumC22704wn);
        if (abstractC21490doMo134540a == null) {
            abstractC21490doMo134540a = this.f150010b.mo134540a(ao0Var, enumC22704wn);
        }
        m134037a(abstractC21490doMo134540a);
    }

    /* JADX INFO: renamed from: a */
    private final void m134037a(AbstractC21490do abstractC21490do) {
        if (abstractC21490do instanceof AbstractC21490do.b) {
            this.f150014f = ((AbstractC21490do.b) abstractC21490do).m135518a();
            return;
        }
        if (abstractC21490do instanceof AbstractC21490do.c) {
            this.f150012d = ((AbstractC21490do.c) abstractC21490do).m135519a();
            return;
        }
        if (abstractC21490do instanceof AbstractC21490do.d) {
            this.f150013e = ((AbstractC21490do.d) abstractC21490do).m135520a();
            return;
        }
        if (abstractC21490do instanceof AbstractC21490do.e) {
            this.f150015g = ((AbstractC21490do.e) abstractC21490do).m135521a();
        } else if (abstractC21490do instanceof AbstractC21490do.f) {
            this.f150016h = ((AbstractC21490do.f) abstractC21490do).m135522a();
        } else if (abstractC21490do instanceof AbstractC21490do.a) {
            this.f150017i = ((AbstractC21490do.a) abstractC21490do).m135517a();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22848yn
    @Nullable
    /* JADX INFO: renamed from: a */
    public final String mo134038a() {
        String str;
        synchronized (f150009j) {
            str = this.f150013e;
        }
        return str;
    }

    @Override // com.yandex.mobile.ads.impl.ao0.InterfaceC21288a
    /* JADX INFO: renamed from: a */
    public final void mo134039a(@NotNull ao0 localStorage, @NotNull String key) {
        Intrinsics.m151744j(localStorage, "localStorage");
        Intrinsics.m151744j(key, "key");
        synchronized (f150009j) {
            try {
                AbstractC21490do abstractC21490doMo134541a = this.f150011c.mo134541a(localStorage, key);
                if (abstractC21490doMo134541a == null) {
                    abstractC21490doMo134541a = this.f150010b.mo134541a(localStorage, key);
                }
                if (abstractC21490doMo134541a != null) {
                    m134037a(abstractC21490doMo134541a);
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22848yn
    @Nullable
    /* JADX INFO: renamed from: b */
    public final String mo134040b() {
        String str;
        synchronized (f150009j) {
            str = this.f150012d;
        }
        return str;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22848yn
    @Nullable
    /* JADX INFO: renamed from: c */
    public final String mo134041c() {
        String str;
        synchronized (f150009j) {
            str = this.f150015g;
        }
        return str;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final String m134042d() {
        String str;
        synchronized (f150009j) {
            str = this.f150017i;
        }
        return str;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m134043e() {
        boolean z2;
        synchronized (f150009j) {
            z2 = this.f150014f;
        }
        return z2;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final String m134044f() {
        String str;
        synchronized (f150009j) {
            str = this.f150016h;
        }
        return str;
    }
}
