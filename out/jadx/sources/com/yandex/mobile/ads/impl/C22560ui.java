package com.yandex.mobile.ads.impl;

import java.security.GeneralSecurityException;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ui */
/* JADX INFO: loaded from: classes11.dex */
public final class C22560ui extends AbstractC22898zl {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final b02 f159212a;

    public C22560ui(@NotNull b02 trustRootIndex) {
        Intrinsics.m151744j(trustRootIndex, "trustRootIndex");
        this.f159212a = trustRootIndex;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22898zl
    @NotNull
    /* JADX INFO: renamed from: a */
    public final List mo141419a(@NotNull String hostname, @NotNull List chain) throws SSLPeerUnverifiedException {
        Intrinsics.m151744j(chain, "chain");
        Intrinsics.m151744j(hostname, "hostname");
        ArrayDeque arrayDeque = new ArrayDeque(chain);
        ArrayList arrayList = new ArrayList();
        Object objRemoveFirst = arrayDeque.removeFirst();
        Intrinsics.m151743i(objRemoveFirst, "removeFirst(...)");
        arrayList.add(objRemoveFirst);
        boolean z2 = false;
        for (int i3 = 0; i3 < 9; i3++) {
            Object obj = arrayList.get(arrayList.size() - 1);
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            X509Certificate x509Certificate = (X509Certificate) obj;
            X509Certificate x509CertificateMo134145a = this.f159212a.mo134145a(x509Certificate);
            if (x509CertificateMo134145a != null) {
                if (arrayList.size() > 1 || !Intrinsics.m151739e(x509Certificate, x509CertificateMo134145a)) {
                    arrayList.add(x509CertificateMo134145a);
                }
                if (Intrinsics.m151739e(x509CertificateMo134145a.getIssuerDN(), x509CertificateMo134145a.getSubjectDN())) {
                    try {
                        x509CertificateMo134145a.verify(x509CertificateMo134145a.getPublicKey());
                        return arrayList;
                    } catch (GeneralSecurityException unused) {
                    }
                }
                z2 = true;
            } else {
                Iterator it = arrayDeque.iterator();
                Intrinsics.m151743i(it, "iterator(...)");
                while (true) {
                    if (!it.hasNext()) {
                        if (z2) {
                            return arrayList;
                        }
                        throw new SSLPeerUnverifiedException("Failed to find a trusted cert that signed " + x509Certificate);
                    }
                    Object next = it.next();
                    Intrinsics.m151742h(next, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    X509Certificate x509Certificate2 = (X509Certificate) next;
                    if (Intrinsics.m151739e(x509Certificate.getIssuerDN(), x509Certificate2.getSubjectDN())) {
                        try {
                            x509Certificate.verify(x509Certificate2.getPublicKey());
                            it.remove();
                            arrayList.add(x509Certificate2);
                            break;
                        } catch (GeneralSecurityException unused2) {
                        }
                    }
                }
            }
        }
        throw new SSLPeerUnverifiedException("Certificate chain too long: " + arrayList);
    }

    public final boolean equals(@Nullable Object obj) {
        return obj == this || ((obj instanceof C22560ui) && Intrinsics.m151739e(((C22560ui) obj).f159212a, this.f159212a));
    }

    public final int hashCode() {
        return this.f159212a.hashCode();
    }
}
