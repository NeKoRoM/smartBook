package com.yandex.mobile.ads.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.am */
/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class C21282am {

    /* JADX INFO: renamed from: c */
    @JvmField
    @NotNull
    public static final C21282am f149990c = new a().m134019a();

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Set<c> f149991a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final AbstractC22898zl f149992b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.am$a */
    /* JADX INFO: loaded from: classes.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final ArrayList f149993a = new ArrayList();

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21282am m134019a() {
            return new C21282am(CollectionsKt.m151147t1(this.f149993a), null);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.am$b */
    /* JADX INFO: loaded from: classes2.dex */
    @SourceDebugExtension
    public static final class b {
        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static String m134020a(@NotNull X509Certificate certificate) {
            Intrinsics.m151744j(certificate, "certificate");
            if (!(certificate instanceof X509Certificate)) {
                throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
            }
            return "sha256/" + m134022c(certificate).base64();
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: b */
        public static ByteString m134021b(@NotNull X509Certificate x509Certificate) {
            Intrinsics.m151744j(x509Certificate, "<this>");
            ByteString.Companion companion = ByteString.INSTANCE;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            Intrinsics.m151743i(encoded, "getEncoded(...)");
            return ByteString.Companion.of$default(companion, encoded, 0, 0, 3, null).sha1();
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: c */
        public static ByteString m134022c(@NotNull X509Certificate x509Certificate) {
            Intrinsics.m151744j(x509Certificate, "<this>");
            ByteString.Companion companion = ByteString.INSTANCE;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            Intrinsics.m151743i(encoded, "getEncoded(...)");
            return ByteString.Companion.of$default(companion, encoded, 0, 0, 3, null).sha256();
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.am$c */
    public static final class c {
        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            ((c) obj).getClass();
            return Intrinsics.m151739e(null, null) && Intrinsics.m151739e(null, null) && Intrinsics.m151739e(null, null);
        }

        public final int hashCode() {
            throw null;
        }

        @NotNull
        public final String toString() {
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.am$d */
    /* JADX INFO: loaded from: classes7.dex */
    @SourceDebugExtension
    static final class d extends Lambda implements Function0<List<? extends X509Certificate>> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ List<Certificate> f149995c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String f149996d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(List<? extends Certificate> list, String str) {
            super(0);
            this.f149995c = list;
            this.f149996d = str;
        }

        /* JADX WARN: Code duplicated, block: B:6:0x0012  */
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() throws SSLPeerUnverifiedException {
            List<Certificate> listMo141419a;
            AbstractC22898zl abstractC22898zlM134016a = C21282am.this.m134016a();
            if (abstractC22898zlM134016a != null) {
                listMo141419a = abstractC22898zlM134016a.mo141419a(this.f149996d, this.f149995c);
                if (listMo141419a == null) {
                    listMo141419a = this.f149995c;
                }
            } else {
                listMo141419a = this.f149995c;
            }
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listMo141419a, 10));
            for (Certificate certificate : listMo141419a) {
                Intrinsics.m151742h(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                arrayList.add((X509Certificate) certificate);
            }
            return arrayList;
        }
    }

    public C21282am(@NotNull Set<c> pins, @Nullable AbstractC22898zl abstractC22898zl) {
        Intrinsics.m151744j(pins, "pins");
        this.f149991a = pins;
        this.f149992b = abstractC22898zl;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C21282am m134015a(@NotNull AbstractC22898zl certificateChainCleaner) {
        Intrinsics.m151744j(certificateChainCleaner, "certificateChainCleaner");
        return Intrinsics.m151739e(this.f149992b, certificateChainCleaner) ? this : new C21282am(this.f149991a, certificateChainCleaner);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final AbstractC22898zl m134016a() {
        return this.f149992b;
    }

    /* JADX INFO: renamed from: a */
    public final void m134017a(@NotNull String hostname, @NotNull List<? extends Certificate> peerCertificates) throws SSLPeerUnverifiedException {
        Intrinsics.m151744j(hostname, "hostname");
        Intrinsics.m151744j(peerCertificates, "peerCertificates");
        m134018a(hostname, new d(peerCertificates, hostname));
    }

    /* JADX INFO: renamed from: a */
    public final void m134018a(@NotNull String hostname, @NotNull Function0<? extends List<? extends X509Certificate>> cleanedPeerCertificatesFn) throws SSLPeerUnverifiedException {
        Intrinsics.m151744j(hostname, "hostname");
        Intrinsics.m151744j(cleanedPeerCertificatesFn, "cleanedPeerCertificatesFn");
        Intrinsics.m151744j(hostname, "hostname");
        Set<c> set = this.f149991a;
        List<c> listN = CollectionsKt.m151042n();
        for (Object obj : set) {
            ((c) obj).getClass();
            Intrinsics.m151744j(hostname, "hostname");
            if (StringsKt.m157971R(null, "**.", false, 2, null)) {
                throw null;
            }
            if (StringsKt.m157971R(null, "*.", false, 2, null)) {
                throw null;
            }
            if (Intrinsics.m151739e(hostname, null)) {
                if (listN.isEmpty()) {
                    listN = new ArrayList();
                }
                Intrinsics.m151742h(listN, "null cannot be cast to non-null type kotlin.collections.MutableList<T of com.monetization.ads.embedded.okhttp.src.main.kotlin.okhttp3.internal.Util.filterList>");
                TypeIntrinsics.m151799c(listN).add(obj);
            }
        }
        if (listN.isEmpty()) {
            return;
        }
        List<X509Certificate> list = (List) cleanedPeerCertificatesFn.invoke();
        for (X509Certificate x509Certificate : list) {
            Iterator it = listN.iterator();
            ByteString byteStringM134022c = null;
            ByteString byteStringM134021b = null;
            while (it.hasNext()) {
                ((c) it.next()).getClass();
                if (Intrinsics.m151739e(null, "sha256")) {
                    if (byteStringM134022c == null) {
                        byteStringM134022c = b.m134022c(x509Certificate);
                    }
                    if (Intrinsics.m151739e(null, byteStringM134022c)) {
                        return;
                    }
                } else {
                    if (!Intrinsics.m151739e(null, "sha1")) {
                        throw new AssertionError("unsupported hashAlgorithm: " + ((String) null));
                    }
                    if (byteStringM134021b == null) {
                        byteStringM134021b = b.m134021b(x509Certificate);
                    }
                    if (Intrinsics.m151739e(null, byteStringM134021b)) {
                        return;
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder("Certificate pinning failure!\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : list) {
            sb.append("\n    ");
            sb.append(b.m134020a(x509Certificate2));
            sb.append(": ");
            sb.append(x509Certificate2.getSubjectDN().getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(hostname);
        sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        for (c cVar : listN) {
            sb.append("\n    ");
            sb.append(cVar);
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "toString(...)");
        throw new SSLPeerUnverifiedException(string);
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof C21282am) {
            C21282am c21282am = (C21282am) obj;
            if (Intrinsics.m151739e(c21282am.f149991a, this.f149991a) && Intrinsics.m151739e(c21282am.f149992b, this.f149992b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f149991a.hashCode() + 1517) * 41;
        AbstractC22898zl abstractC22898zl = this.f149992b;
        return iHashCode + (abstractC22898zl != null ? abstractC22898zl.hashCode() : 0);
    }
}
