package com.yandex.metrica.impl.p356ob;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Zl */
/* JADX INFO: loaded from: classes5.dex */
public class C20489Zl implements InterfaceC20090Jl {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C21192zl f146963a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C21057ul f146964b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C19978F9 f146965c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20514al f146966d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C20868nl f146967e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private Activity f146968f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private C20065Il f146969g;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Zl$a */
    class a implements InterfaceC20365Um<Activity> {
        a() {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20365Um
        /* JADX INFO: renamed from: b */
        public void mo130081b(Activity activity) {
            C20489Zl.this.f146963a.m133541a(activity);
        }
    }

    public C20489Zl(@NonNull Context context, @NonNull C19978F9 c19978f9, @NonNull InterfaceC20761jm interfaceC20761jm, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @Nullable C20065Il c20065Il) {
        this(context, c19978f9, interfaceC20761jm, interfaceExecutorC21005sn, c20065Il, new C20514al(c20065Il));
    }

    private C20489Zl(@NonNull Context context, @NonNull C19978F9 c19978f9, @NonNull InterfaceC20761jm interfaceC20761jm, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @Nullable C20065Il c20065Il, @NonNull C20514al c20514al) {
        this(c19978f9, interfaceC20761jm, c20065Il, c20514al, new C20139Lk(1, c19978f9), new C20680gm(interfaceExecutorC21005sn, new C20164Mk(c19978f9), c20514al), new C20064Ik(context));
    }

    @VisibleForTesting
    C20489Zl(@NonNull C19978F9 c19978f9, @Nullable C20065Il c20065Il, @NonNull InterfaceC20761jm interfaceC20761jm, @NonNull C20680gm c20680gm, @NonNull C20514al c20514al, @NonNull C21192zl c21192zl, @NonNull C21057ul c21057ul, @NonNull C20189Nk c20189Nk) {
        this.f146965c = c19978f9;
        this.f146969g = c20065Il;
        this.f146966d = c20514al;
        this.f146963a = c21192zl;
        this.f146964b = c21057ul;
        C20868nl c20868nl = new C20868nl(new a(), interfaceC20761jm);
        this.f146967e = c20868nl;
        c20680gm.m132198a(c20189Nk, c20868nl);
    }

    private C20489Zl(@NonNull C19978F9 c19978f9, @NonNull InterfaceC20761jm interfaceC20761jm, @Nullable C20065Il c20065Il, @NonNull C20514al c20514al, @NonNull C20139Lk c20139Lk, @NonNull C20680gm c20680gm, @NonNull C20064Ik c20064Ik) {
        this(c19978f9, c20065Il, interfaceC20761jm, c20680gm, c20514al, new C21192zl(c20065Il, c20139Lk, c19978f9, c20680gm, c20064Ik), new C21057ul(c20065Il, c20139Lk, c19978f9, c20680gm, c20064Ik), new C20189Nk());
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m131737a(@NonNull Activity activity) {
        this.f146967e.m132688a(activity);
        this.f146968f = null;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20090Jl
    /* JADX INFO: renamed from: a */
    public synchronized void mo130621a(@NonNull C20065Il c20065Il) {
        if (!c20065Il.equals(this.f146969g)) {
            this.f146966d.m131792a(c20065Il);
            this.f146964b.m133132a(c20065Il);
            this.f146963a.m133542a(c20065Il);
            this.f146969g = c20065Il;
            Activity activity = this.f146968f;
            if (activity != null) {
                this.f146963a.m133543b(activity);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m131738a(@NonNull InterfaceC20215Ol interfaceC20215Ol, boolean z2) {
        this.f146964b.m133131a(this.f146968f, interfaceC20215Ol, z2);
        this.f146965c.m130257c(true);
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m131739b(@NonNull Activity activity) {
        this.f146968f = activity;
        this.f146963a.m133541a(activity);
    }
}
