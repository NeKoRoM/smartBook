package com.yandex.mobile.ads.impl;

import java.io.IOException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class ge0 extends AbstractC22006li {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final SSLSocketFactory f152762a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final p81 f152763b;

    public ge0(@Nullable j12 j12Var, @Nullable SSLSocketFactory sSLSocketFactory) {
        this.f152762a = sSLSocketFactory;
        this.f152763b = new p81(j12Var);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22006li
    @NotNull
    /* JADX INFO: renamed from: a */
    public final xd0 mo133932a(@NotNull kj1<?> request, @NotNull Map<String, String> additionalHeaders) throws C21478dg, NoSuchAlgorithmException, IOException, KeyStoreException {
        Intrinsics.m151744j(request, "request");
        Intrinsics.m151744j(additionalHeaders, "additionalHeaders");
        int iM138254j = request.m138254j();
        int i3 = l81.f155018c;
        k81 k81VarM138496a = l81.m138496a(iM138254j, iM138254j, this.f152762a);
        lj1 request2 = this.f152763b.m139753a(request, additionalHeaders);
        Intrinsics.m151744j(request2, "request");
        ik1 response = new oh1(k81VarM138496a, request2, false).m139447b();
        int iM137507d = response.m137507d();
        TreeMap requestHeaders = response.m137510g().m139099c();
        Intrinsics.m151744j(requestHeaders, "requestHeaders");
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : requestHeaders.entrySet()) {
            String str = (String) entry.getKey();
            Iterator it = ((List) entry.getValue()).iterator();
            while (it.hasNext()) {
                arrayList.add(new hb0(str, (String) it.next()));
            }
        }
        if (request.m138251f() == 4 || ((100 <= iM137507d && iM137507d < 200) || iM137507d == 204 || iM137507d == 304)) {
            return new xd0(iM137507d, arrayList, -1, null);
        }
        mk1 mk1VarM137504a = response.m137504a();
        int iMo138615a = mk1VarM137504a != null ? (int) mk1VarM137504a.mo138615a() : 0;
        Intrinsics.m151744j(response, "response");
        mk1 mk1VarM137504a2 = response.m137504a();
        return new xd0(iM137507d, arrayList, iMo138615a, mk1VarM137504a2 != null ? mk1VarM137504a2.mo138617c().inputStream() : null);
    }
}
