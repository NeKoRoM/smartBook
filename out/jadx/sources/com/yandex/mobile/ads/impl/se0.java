package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class se0 implements te0 {

    /* JADX INFO: renamed from: h */
    @NotNull
    private static final Object f158321h = new Object();

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC22884zc f158322a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22055md f158323b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21921kd f158324c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Context f158325d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private C21785id f158326e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final ue0 f158327f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final String f158328g;

    public se0(@NotNull Context context, @NotNull InterfaceC22884zc appMetricaAdapter, @NotNull C22055md appMetricaIdentifiersValidator, @NotNull C21921kd appMetricaIdentifiersLoader, @NotNull xp0 mauidManager) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(appMetricaAdapter, "appMetricaAdapter");
        Intrinsics.m151744j(appMetricaIdentifiersValidator, "appMetricaIdentifiersValidator");
        Intrinsics.m151744j(appMetricaIdentifiersLoader, "appMetricaIdentifiersLoader");
        Intrinsics.m151744j(mauidManager, "mauidManager");
        this.f158322a = appMetricaAdapter;
        this.f158323b = appMetricaIdentifiersValidator;
        this.f158324c = appMetricaIdentifiersLoader;
        this.f158327f = ue0.f159186b;
        this.f158328g = mauidManager.m142811a();
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this.f158325d = applicationContext;
    }

    @Override // com.yandex.mobile.ads.impl.te0
    @NotNull
    /* JADX INFO: renamed from: a */
    public final String mo140703a() {
        return this.f158328g;
    }

    /* JADX INFO: renamed from: a */
    public final void m140704a(@NotNull C21785id appMetricaIdentifiers) {
        Intrinsics.m151744j(appMetricaIdentifiers, "appMetricaIdentifiers");
        synchronized (f158321h) {
            try {
                this.f158323b.getClass();
                if (C22055md.m138842a(appMetricaIdentifiers)) {
                    this.f158326e = appMetricaIdentifiers;
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.te0
    @NotNull
    /* JADX INFO: renamed from: b */
    public final C21785id mo140705b() {
        C21785id c21785id;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (f158321h) {
            try {
                c21785id = this.f158326e;
                if (c21785id == null) {
                    C21785id c21785id2 = new C21785id(null, this.f158322a.mo141056b(this.f158325d), this.f158322a.mo141053a(this.f158325d));
                    this.f158324c.m138129a(this.f158325d, this);
                    c21785id = c21785id2;
                }
                objectRef.f175969b = c21785id;
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c21785id;
    }

    @Override // com.yandex.mobile.ads.impl.te0
    @NotNull
    /* JADX INFO: renamed from: c */
    public final ue0 mo140706c() {
        return this.f158327f;
    }
}
