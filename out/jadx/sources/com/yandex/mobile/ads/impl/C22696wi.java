package com.yandex.mobile.ads.impl;

import java.security.cert.X509Certificate;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wi */
/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class C22696wi implements b02 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final LinkedHashMap f160540a;

    public C22696wi(@NotNull X509Certificate... caCerts) {
        Intrinsics.m151744j(caCerts, "caCerts");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (X509Certificate x509Certificate : caCerts) {
            X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
            Intrinsics.m151743i(subjectX500Principal, "getSubjectX500Principal(...)");
            Object linkedHashSet = linkedHashMap.get(subjectX500Principal);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet();
                linkedHashMap.put(subjectX500Principal, linkedHashSet);
            }
            ((Set) linkedHashSet).add(x509Certificate);
        }
        this.f160540a = linkedHashMap;
    }

    @Override // com.yandex.mobile.ads.impl.b02
    @Nullable
    /* JADX INFO: renamed from: a */
    public final X509Certificate mo134145a(@NotNull X509Certificate cert) {
        Intrinsics.m151744j(cert, "cert");
        Set set = (Set) this.f160540a.get(cert.getIssuerX500Principal());
        Object obj = null;
        if (set == null) {
            return null;
        }
        for (Object obj2 : set) {
            try {
                cert.verify(((X509Certificate) obj2).getPublicKey());
                obj = obj2;
                break;
            } catch (Exception unused) {
            }
        }
        return (X509Certificate) obj;
    }

    public final boolean equals(@Nullable Object obj) {
        return obj == this || ((obj instanceof C22696wi) && Intrinsics.m151739e(((C22696wi) obj).f160540a, this.f160540a));
    }

    public final int hashCode() {
        return this.f160540a.hashCode();
    }
}
