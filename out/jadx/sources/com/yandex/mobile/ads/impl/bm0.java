package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class bm0 extends qb1 {

    /* JADX INFO: renamed from: d */
    private static final boolean f150478d;

    static {
        boolean z2;
        String property = System.getProperty("java.specification.version");
        Integer numN = property != null ? StringsKt.m157950n(property) : null;
        if (numN != null) {
            if (numN.intValue() < 9) {
                z2 = false;
            }
            f150478d = z2;
        }
        try {
            SSLSocket.class.getMethod("getApplicationProtocol", null);
        } catch (NoSuchMethodException unused) {
            z2 = false;
        }
        z2 = true;
        f150478d = z2;
    }

    @Override // com.yandex.mobile.ads.impl.qb1
    /* JADX INFO: renamed from: a */
    public final void mo134024a(@NotNull SSLSocket sslSocket, @Nullable String str, @NotNull List<fg1> protocols) {
        Intrinsics.m151744j(sslSocket, "sslSocket");
        Intrinsics.m151744j(protocols, "protocols");
        SSLParameters sSLParameters = sslSocket.getSSLParameters();
        Intrinsics.m151744j(protocols, "protocols");
        ArrayList arrayList = new ArrayList();
        for (Object obj : protocols) {
            if (((fg1) obj) != fg1.f152391d) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((fg1) it.next()).toString());
        }
        sSLParameters.setApplicationProtocols((String[]) arrayList2.toArray(new String[0]));
        sslSocket.setSSLParameters(sSLParameters);
    }

    @Override // com.yandex.mobile.ads.impl.qb1
    @Nullable
    /* JADX INFO: renamed from: b */
    public final String mo134025b(@NotNull SSLSocket sslSocket) {
        Intrinsics.m151744j(sslSocket, "sslSocket");
        try {
            String applicationProtocol = sslSocket.getApplicationProtocol();
            if (applicationProtocol == null || Intrinsics.m151739e(applicationProtocol, "")) {
                return null;
            }
            return applicationProtocol;
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }
}
