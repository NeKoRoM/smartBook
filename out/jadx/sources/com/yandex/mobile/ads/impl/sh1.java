package com.yandex.mobile.ads.impl;

import java.io.IOException;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@SourceDebugExtension
public final class sh1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final oh1 f158357a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final List<yk0> f158358b;

    /* JADX INFO: renamed from: c */
    private final int f158359c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final m20 f158360d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final lj1 f158361e;

    /* JADX INFO: renamed from: f */
    private final int f158362f;

    /* JADX INFO: renamed from: g */
    private final int f158363g;

    /* JADX INFO: renamed from: h */
    private final int f158364h;

    /* JADX INFO: renamed from: i */
    private int f158365i;

    /* JADX WARN: Multi-variable type inference failed */
    public sh1(@NotNull oh1 call, @NotNull List<? extends yk0> interceptors, int i3, @Nullable m20 m20Var, @NotNull lj1 request, int i4, int i5, int i6) {
        Intrinsics.m151744j(call, "call");
        Intrinsics.m151744j(interceptors, "interceptors");
        Intrinsics.m151744j(request, "request");
        this.f158357a = call;
        this.f158358b = interceptors;
        this.f158359c = i3;
        this.f158360d = m20Var;
        this.f158361e = request;
        this.f158362f = i4;
        this.f158363g = i5;
        this.f158364h = i6;
    }

    /* JADX INFO: renamed from: a */
    public static sh1 m140731a(sh1 sh1Var, int i3, m20 m20Var, lj1 lj1Var, int i4) {
        if ((i4 & 1) != 0) {
            i3 = sh1Var.f158359c;
        }
        int i5 = i3;
        if ((i4 & 2) != 0) {
            m20Var = sh1Var.f158360d;
        }
        m20 m20Var2 = m20Var;
        if ((i4 & 4) != 0) {
            lj1Var = sh1Var.f158361e;
        }
        lj1 request = lj1Var;
        int i6 = sh1Var.f158362f;
        int i7 = sh1Var.f158363g;
        int i8 = sh1Var.f158364h;
        Intrinsics.m151744j(request, "request");
        return new sh1(sh1Var.f158357a, sh1Var.f158358b, i5, m20Var2, request, i6, i7, i8);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ik1 m140732a(@NotNull lj1 request) throws IOException {
        Intrinsics.m151744j(request, "request");
        if (this.f158359c >= this.f158358b.size()) {
            throw new IllegalStateException("Check failed.");
        }
        this.f158365i++;
        m20 m20Var = this.f158360d;
        if (m20Var != null) {
            if (!m20Var.m138777h().m139337a(request.m138601g())) {
                throw new IllegalStateException(("network interceptor " + this.f158358b.get(this.f158359c - 1) + " must retain the same host and port").toString());
            }
            if (this.f158365i != 1) {
                throw new IllegalStateException(("network interceptor " + this.f158358b.get(this.f158359c - 1) + " must call proceed() exactly once").toString());
            }
        }
        sh1 sh1VarM140731a = m140731a(this, this.f158359c + 1, null, request, 58);
        yk0 yk0Var = this.f158358b.get(this.f158359c);
        ik1 ik1VarMo134983a = yk0Var.mo134983a(sh1VarM140731a);
        if (ik1VarMo134983a == null) {
            throw new NullPointerException("interceptor " + yk0Var + " returned null");
        }
        if (this.f158360d != null && this.f158359c + 1 < this.f158358b.size() && sh1VarM140731a.f158365i != 1) {
            throw new IllegalStateException(("network interceptor " + yk0Var + " must call proceed() exactly once").toString());
        }
        if (ik1VarMo134983a.m137504a() != null) {
            return ik1VarMo134983a;
        }
        throw new IllegalStateException(("interceptor " + yk0Var + " returned a response with no body").toString());
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final oh1 m140733a() {
        return this.f158357a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final oh1 m140734b() {
        return this.f158357a;
    }

    /* JADX INFO: renamed from: c */
    public final int m140735c() {
        return this.f158362f;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final m20 m140736d() {
        return this.f158360d;
    }

    /* JADX INFO: renamed from: e */
    public final int m140737e() {
        return this.f158363g;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final lj1 m140738f() {
        return this.f158361e;
    }

    /* JADX INFO: renamed from: g */
    public final int m140739g() {
        return this.f158364h;
    }

    /* JADX INFO: renamed from: h */
    public final int m140740h() {
        return this.f158363g;
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public final lj1 m140741i() {
        return this.f158361e;
    }
}
