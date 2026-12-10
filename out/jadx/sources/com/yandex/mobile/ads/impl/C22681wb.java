package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wb */
/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class C22681wb extends qb1 {

    /* JADX INFO: renamed from: e */
    private static final boolean f160469e;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final ArrayList f160470d;

    static {
        f160469e = Intrinsics.m151739e("Dalvik", System.getProperty("java.vm.name")) && Build.VERSION.SDK_INT >= 29;
    }

    public C22681wb() {
        C22738xb c22738xbM142697a = C22738xb.a.m142697a();
        int i3 = C21462dc.f151410g;
        List listS = CollectionsKt.m151047s(c22738xbM142697a, new C21574ey(C21462dc.a.m135350a()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listS) {
            if (((pu1) obj).mo135347a()) {
                arrayList.add(obj);
            }
        }
        this.f160470d = arrayList;
    }

    @Override // com.yandex.mobile.ads.impl.qb1
    @NotNull
    /* JADX INFO: renamed from: a */
    public final AbstractC22898zl mo134308a(@NotNull X509TrustManager trustManager) {
        Intrinsics.m151744j(trustManager, "trustManager");
        C22824yb c22824ybM143134a = C22824yb.a.m143134a(trustManager);
        if (c22824ybM143134a != null) {
            return c22824ybM143134a;
        }
        Intrinsics.m151744j(trustManager, "trustManager");
        return new C22560ui(mo134312b(trustManager));
    }

    @Override // com.yandex.mobile.ads.impl.qb1
    /* JADX INFO: renamed from: a */
    public final void mo134024a(@NotNull SSLSocket sslSocket, @Nullable String str, @NotNull List<? extends fg1> protocols) {
        Object next;
        Intrinsics.m151744j(sslSocket, "sslSocket");
        Intrinsics.m151744j(protocols, "protocols");
        Iterator it = this.f160470d.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((pu1) next).mo135348a(sslSocket));
        pu1 pu1Var = (pu1) next;
        if (pu1Var != null) {
            pu1Var.mo135346a(sslSocket, str, protocols);
        }
    }

    @Override // com.yandex.mobile.ads.impl.qb1
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a */
    public final boolean mo134311a(@NotNull String hostname) {
        Intrinsics.m151744j(hostname, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(hostname);
    }

    @Override // com.yandex.mobile.ads.impl.qb1
    @Nullable
    /* JADX INFO: renamed from: b */
    public final String mo134025b(@NotNull SSLSocket sslSocket) {
        Object next;
        Intrinsics.m151744j(sslSocket, "sslSocket");
        Iterator it = this.f160470d.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((pu1) next).mo135348a(sslSocket));
        pu1 pu1Var = (pu1) next;
        if (pu1Var != null) {
            return pu1Var.mo135349b(sslSocket);
        }
        return null;
    }
}
