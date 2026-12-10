package com.yandex.mobile.ads.impl;

import com.json.mediationsdk.logger.IronSourceError;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class fb0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ky1 f152335a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21804im f152336b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final List<Certificate> f152337c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Lazy f152338d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fb0$a */
    /* JADX INFO: loaded from: classes6.dex */
    @SourceDebugExtension
    public static final class C21594a {

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fb0$a$a */
        /* JADX INFO: loaded from: classes8.dex */
        static final class a extends Lambda implements Function0<List<? extends Certificate>> {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ List<Certificate> f152339b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(List<? extends Certificate> list) {
                super(0);
                this.f152339b = list;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f152339b;
            }
        }

        @JvmStatic
        @JvmName
        @NotNull
        /* JADX INFO: renamed from: a */
        public static fb0 m136129a(@NotNull SSLSession sSLSession) throws IOException {
            List listN;
            Intrinsics.m151744j(sSLSession, "<this>");
            String cipherSuite = sSLSession.getCipherSuite();
            if (cipherSuite == null) {
                throw new IllegalStateException("cipherSuite == null");
            }
            if (Intrinsics.m151739e(cipherSuite, "TLS_NULL_WITH_NULL_NULL") || Intrinsics.m151739e(cipherSuite, "SSL_NULL_WITH_NULL_NULL")) {
                throw new IOException("cipherSuite == " + cipherSuite);
            }
            C21804im c21804imM137544a = C21804im.f153840b.m137544a(cipherSuite);
            String protocol = sSLSession.getProtocol();
            if (protocol == null) {
                throw new IllegalStateException("tlsVersion == null");
            }
            if (Intrinsics.m151739e("NONE", protocol)) {
                throw new IOException("tlsVersion == NONE");
            }
            ky1.f154821c.getClass();
            ky1 ky1VarM138338a = ky1.C21960a.m138338a(protocol);
            try {
                Certificate[] peerCertificates = sSLSession.getPeerCertificates();
                listN = peerCertificates != null ? v12.m141841a(Arrays.copyOf(peerCertificates, peerCertificates.length)) : CollectionsKt.m151042n();
            } catch (SSLPeerUnverifiedException unused) {
                listN = CollectionsKt.m151042n();
            }
            Certificate[] localCertificates = sSLSession.getLocalCertificates();
            return new fb0(ky1VarM138338a, c21804imM137544a, localCertificates != null ? v12.m141841a(Arrays.copyOf(localCertificates, localCertificates.length)) : CollectionsKt.m151042n(), new a(listN));
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fb0$b */
    static final class C21595b extends Lambda implements Function0<List<? extends Certificate>> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Function0<List<Certificate>> f152340b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C21595b(Function0<? extends List<? extends Certificate>> function0) {
            super(0);
            this.f152340b = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            try {
                return (List) this.f152340b.invoke();
            } catch (SSLPeerUnverifiedException unused) {
                return CollectionsKt.m151042n();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public fb0(@NotNull ky1 tlsVersion, @NotNull C21804im cipherSuite, @NotNull List<? extends Certificate> localCertificates, @NotNull Function0<? extends List<? extends Certificate>> peerCertificatesFn) {
        Intrinsics.m151744j(tlsVersion, "tlsVersion");
        Intrinsics.m151744j(cipherSuite, "cipherSuite");
        Intrinsics.m151744j(localCertificates, "localCertificates");
        Intrinsics.m151744j(peerCertificatesFn, "peerCertificatesFn");
        this.f152335a = tlsVersion;
        this.f152336b = cipherSuite;
        this.f152337c = localCertificates;
        this.f152338d = LazyKt.m150666b(new C21595b(peerCertificatesFn));
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: a */
    public final C21804im m136125a() {
        return this.f152336b;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<Certificate> m136126b() {
        return this.f152337c;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: c */
    public final List<Certificate> m136127c() {
        return (List) this.f152338d.getValue();
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: d */
    public final ky1 m136128d() {
        return this.f152335a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof fb0) {
            fb0 fb0Var = (fb0) obj;
            if (fb0Var.f152335a == this.f152335a && Intrinsics.m151739e(fb0Var.f152336b, this.f152336b) && Intrinsics.m151739e((List) fb0Var.f152338d.getValue(), (List) this.f152338d.getValue()) && Intrinsics.m151739e(fb0Var.f152337c, this.f152337c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f152337c.hashCode() + C22677w8.m142350a((List) this.f152338d.getValue(), (this.f152336b.hashCode() + ((this.f152335a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31)) * 31, 31);
    }

    @NotNull
    public final String toString() {
        String type;
        String type2;
        List<Certificate> list = (List) this.f152338d.getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        for (Certificate certificate : list) {
            if (certificate instanceof X509Certificate) {
                type2 = ((X509Certificate) certificate).getSubjectDN().toString();
            } else {
                type2 = certificate.getType();
                Intrinsics.m151743i(type2, "getType(...)");
            }
            arrayList.add(type2);
        }
        String string = arrayList.toString();
        ky1 ky1Var = this.f152335a;
        C21804im c21804im = this.f152336b;
        List<Certificate> list2 = this.f152337c;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(list2, 10));
        for (Certificate certificate2 : list2) {
            if (certificate2 instanceof X509Certificate) {
                type = ((X509Certificate) certificate2).getSubjectDN().toString();
            } else {
                type = certificate2.getType();
                Intrinsics.m151743i(type, "getType(...)");
            }
            arrayList2.add(type);
        }
        return "Handshake{tlsVersion=" + ky1Var + " cipherSuite=" + c21804im + " peerCertificates=" + string + " localCertificates=" + arrayList2 + "}";
    }
}
