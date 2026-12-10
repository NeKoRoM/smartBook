package com.yandex.mobile.ads.impl;

import java.io.IOException;
import java.net.URL;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class p81 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final j12 f156627a;

    public p81(@Nullable j12 j12Var) {
        this.f156627a = j12Var;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final lj1 m139753a(@NotNull kj1<?> request, @NotNull Map<String, String> additionalHeaders) throws C21478dg, IOException {
        pv0 pv0Var;
        Intrinsics.m151744j(request, "request");
        Intrinsics.m151744j(additionalHeaders, "additionalHeaders");
        URL urlM138812a = m71.m138812a(request, this.f156627a);
        Map<String, String> mapMo135231e = request.mo135231e();
        Intrinsics.m151743i(mapMo135231e, "getHeaders(...)");
        Map mapF = MapsKt.m151205F(MapsKt.m151216u(additionalHeaders, mapMo135231e));
        if (!mapF.containsKey("Content-Type")) {
            mapF.put("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
        }
        nb0 nb0VarM139105a = nb0.C22121b.m139105a(mapF);
        pv0.f156972c.getClass();
        Intrinsics.m151744j(request, "request");
        if (request.m138251f() == -1) {
            pv0Var = pv0.f156973d;
        } else {
            switch (request.m138251f()) {
                case 0:
                    pv0Var = pv0.f156973d;
                    break;
                case 1:
                    pv0Var = pv0.f156974e;
                    break;
                case 2:
                    pv0Var = pv0.f156975f;
                    break;
                case 3:
                    pv0Var = pv0.f156976g;
                    break;
                case 4:
                    pv0Var = pv0.f156977h;
                    break;
                case 5:
                    pv0Var = pv0.f156978i;
                    break;
                case 6:
                    pv0Var = pv0.f156979j;
                    break;
                case 7:
                    pv0Var = pv0.f156980k;
                    break;
                default:
                    throw new IllegalStateException("Unknown method type.");
            }
        }
        byte[] bArrMo138247b = request.mo138247b();
        return new lj1.C22008a().m138605a(urlM138812a).m138603a(nb0VarM139105a).m138604a(pv0Var.m139907a(), bArrMo138247b != null ? oj1.C22193a.m139487a(bArrMo138247b) : null).m138606a();
    }
}
