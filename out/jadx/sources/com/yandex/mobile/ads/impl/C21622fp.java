package com.yandex.mobile.ads.impl;

import com.json.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import kotlin.Deprecated;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fp */
/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class C21622fp {

    /* JADX INFO: renamed from: e */
    @JvmField
    @NotNull
    public static final C21622fp f152482e;

    /* JADX INFO: renamed from: f */
    @JvmField
    @NotNull
    public static final C21622fp f152483f;

    /* JADX INFO: renamed from: a */
    private final boolean f152484a;

    /* JADX INFO: renamed from: b */
    private final boolean f152485b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final String[] f152486c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final String[] f152487d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fp$a */
    /* JADX INFO: loaded from: classes14.dex */
    @SourceDebugExtension
    public static final class a {

        /* JADX INFO: renamed from: a */
        private boolean f152488a;

        /* JADX INFO: renamed from: b */
        @Nullable
        private String[] f152489b;

        /* JADX INFO: renamed from: c */
        @Nullable
        private String[] f152490c;

        /* JADX INFO: renamed from: d */
        private boolean f152491d;

        public a(@NotNull C21622fp connectionSpec) {
            Intrinsics.m151744j(connectionSpec, "connectionSpec");
            this.f152488a = connectionSpec.m136256a();
            this.f152489b = connectionSpec.f152486c;
            this.f152490c = connectionSpec.f152487d;
            this.f152491d = connectionSpec.m136258b();
        }

        public a(boolean z2) {
            this.f152488a = z2;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final a m136259a(@NotNull C21804im... cipherSuites) {
            Intrinsics.m151744j(cipherSuites, "cipherSuites");
            if (!this.f152488a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections");
            }
            ArrayList arrayList = new ArrayList(cipherSuites.length);
            for (C21804im c21804im : cipherSuites) {
                arrayList.add(c21804im.m137542c());
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            return m136261a((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final a m136260a(@NotNull ky1... tlsVersions) {
            Intrinsics.m151744j(tlsVersions, "tlsVersions");
            if (!this.f152488a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections");
            }
            ArrayList arrayList = new ArrayList(tlsVersions.length);
            for (ky1 ky1Var : tlsVersions) {
                arrayList.add(ky1Var.m138337a());
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            return m136264b((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final a m136261a(@NotNull String... cipherSuites) {
            Intrinsics.m151744j(cipherSuites, "cipherSuites");
            if (!this.f152488a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections");
            }
            if (cipherSuites.length == 0) {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            this.f152489b = (String[]) cipherSuites.clone();
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21622fp m136262a() {
            return new C21622fp(this.f152488a, this.f152491d, this.f152489b, this.f152490c);
        }

        @Deprecated
        @NotNull
        /* JADX INFO: renamed from: b */
        public final a m136263b() {
            if (!this.f152488a) {
                throw new IllegalArgumentException("no TLS extensions for cleartext connections");
            }
            this.f152491d = true;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final a m136264b(@NotNull String... tlsVersions) {
            Intrinsics.m151744j(tlsVersions, "tlsVersions");
            if (!this.f152488a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections");
            }
            if (tlsVersions.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            this.f152490c = (String[]) tlsVersions.clone();
            return this;
        }
    }

    static {
        C21804im c21804im = C21804im.f153856r;
        C21804im c21804im2 = C21804im.f153857s;
        C21804im c21804im3 = C21804im.f153858t;
        C21804im c21804im4 = C21804im.f153850l;
        C21804im c21804im5 = C21804im.f153852n;
        C21804im c21804im6 = C21804im.f153851m;
        C21804im c21804im7 = C21804im.f153853o;
        C21804im c21804im8 = C21804im.f153855q;
        C21804im c21804im9 = C21804im.f153854p;
        C21804im[] c21804imArr = {c21804im, c21804im2, c21804im3, c21804im4, c21804im5, c21804im6, c21804im7, c21804im8, c21804im9, C21804im.f153848j, C21804im.f153849k, C21804im.f153846h, C21804im.f153847i, C21804im.f153844f, C21804im.f153845g, C21804im.f153843e};
        a aVarM136259a = new a(true).m136259a((C21804im[]) Arrays.copyOf(new C21804im[]{c21804im, c21804im2, c21804im3, c21804im4, c21804im5, c21804im6, c21804im7, c21804im8, c21804im9}, 9));
        ky1 ky1Var = ky1.f154822d;
        ky1 ky1Var2 = ky1.f154823e;
        aVarM136259a.m136260a(ky1Var, ky1Var2).m136263b().m136262a();
        f152482e = new a(true).m136259a((C21804im[]) Arrays.copyOf(c21804imArr, 16)).m136260a(ky1Var, ky1Var2).m136263b().m136262a();
        new a(true).m136259a((C21804im[]) Arrays.copyOf(c21804imArr, 16)).m136260a(ky1Var, ky1Var2, ky1.f154824f, ky1.f154825g).m136263b().m136262a();
        f152483f = new a(false).m136262a();
    }

    public C21622fp(boolean z2, boolean z3, @Nullable String[] strArr, @Nullable String[] strArr2) {
        this.f152484a = z2;
        this.f152485b = z3;
        this.f152486c = strArr;
        this.f152487d = strArr2;
    }

    /* JADX INFO: renamed from: a */
    public final void m136255a(@NotNull SSLSocket sslSocket, boolean z2) {
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        List listO1;
        Intrinsics.m151744j(sslSocket, "sslSocket");
        if (this.f152486c != null) {
            String[] enabledCipherSuites2 = sslSocket.getEnabledCipherSuites();
            Intrinsics.m151743i(enabledCipherSuites2, "getEnabledCipherSuites(...)");
            enabledCipherSuites = v12.m141855b(enabledCipherSuites2, this.f152486c, C21804im.f153841c);
        } else {
            enabledCipherSuites = sslSocket.getEnabledCipherSuites();
        }
        if (this.f152487d != null) {
            String[] enabledProtocols2 = sslSocket.getEnabledProtocols();
            Intrinsics.m151743i(enabledProtocols2, "getEnabledProtocols(...)");
            enabledProtocols = v12.m141855b(enabledProtocols2, this.f152487d, (Comparator<? super String>) ComparisonsKt.m151397g());
        } else {
            enabledProtocols = sslSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sslSocket.getSupportedCipherSuites();
        Intrinsics.m151741g(supportedCipherSuites);
        C21804im.a comparator = C21804im.f153841c;
        byte[] bArr = v12.f159682a;
        Intrinsics.m151744j(supportedCipherSuites, "<this>");
        Intrinsics.m151744j("TLS_FALLBACK_SCSV", "value");
        Intrinsics.m151744j(comparator, "comparator");
        int length = supportedCipherSuites.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                i3 = -1;
                break;
            } else if (comparator.compare(supportedCipherSuites[i3], "TLS_FALLBACK_SCSV") == 0) {
                break;
            } else {
                i3++;
            }
        }
        if (z2 && i3 != -1) {
            Intrinsics.m151741g(enabledCipherSuites);
            String value = supportedCipherSuites[i3];
            Intrinsics.m151743i(value, "get(...)");
            Intrinsics.m151744j(enabledCipherSuites, "<this>");
            Intrinsics.m151744j(value, "value");
            Object[] objArrCopyOf = Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length + 1);
            Intrinsics.m151743i(objArrCopyOf, "copyOf(...)");
            enabledCipherSuites = (String[]) objArrCopyOf;
            enabledCipherSuites[ArraysKt.m151008w0(enabledCipherSuites)] = value;
        }
        a aVar = new a(this);
        Intrinsics.m151741g(enabledCipherSuites);
        a aVarM136261a = aVar.m136261a((String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length));
        Intrinsics.m151741g(enabledProtocols);
        C21622fp c21622fpM136262a = aVarM136261a.m136264b((String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length)).m136262a();
        String[] strArr = c21622fpM136262a.f152487d;
        List listO2 = null;
        if (strArr != null) {
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                ky1.f154821c.getClass();
                arrayList.add(ky1.C21960a.m138338a(str));
            }
            listO1 = CollectionsKt.m151137o1(arrayList);
        } else {
            listO1 = null;
        }
        if (listO1 != null) {
            sslSocket.setEnabledProtocols(c21622fpM136262a.f152487d);
        }
        String[] strArr2 = c21622fpM136262a.f152486c;
        if (strArr2 != null) {
            ArrayList arrayList2 = new ArrayList(strArr2.length);
            for (String str2 : strArr2) {
                arrayList2.add(C21804im.f153840b.m137544a(str2));
            }
            listO2 = CollectionsKt.m151137o1(arrayList2);
        }
        if (listO2 != null) {
            sslSocket.setEnabledCipherSuites(c21622fpM136262a.f152486c);
        }
    }

    @JvmName
    /* JADX INFO: renamed from: a */
    public final boolean m136256a() {
        return this.f152484a;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m136257a(@NotNull SSLSocket socket) {
        Intrinsics.m151744j(socket, "socket");
        if (!this.f152484a) {
            return false;
        }
        String[] strArr = this.f152487d;
        if (strArr != null && !v12.m141850a(strArr, socket.getEnabledProtocols(), (Comparator<? super String>) ComparisonsKt.m151397g())) {
            return false;
        }
        String[] strArr2 = this.f152486c;
        return strArr2 == null || v12.m141850a(strArr2, socket.getEnabledCipherSuites(), C21804im.f153841c);
    }

    @JvmName
    /* JADX INFO: renamed from: b */
    public final boolean m136258b() {
        return this.f152485b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof C21622fp)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        boolean z2 = this.f152484a;
        C21622fp c21622fp = (C21622fp) obj;
        if (z2 != c21622fp.f152484a) {
            return false;
        }
        return !z2 || (Arrays.equals(this.f152486c, c21622fp.f152486c) && Arrays.equals(this.f152487d, c21622fp.f152487d) && this.f152485b == c21622fp.f152485b);
    }

    public final int hashCode() {
        if (!this.f152484a) {
            return 17;
        }
        String[] strArr = this.f152486c;
        int iHashCode = ((strArr != null ? Arrays.hashCode(strArr) : 0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        String[] strArr2 = this.f152487d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f152485b ? 1 : 0);
    }

    @NotNull
    public final String toString() {
        List listO1;
        if (!this.f152484a) {
            return "ConnectionSpec()";
        }
        String[] strArr = this.f152486c;
        List listO2 = null;
        if (strArr != null) {
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                arrayList.add(C21804im.f153840b.m137544a(str));
            }
            listO1 = CollectionsKt.m151137o1(arrayList);
        } else {
            listO1 = null;
        }
        String string = Objects.toString(listO1, "[all enabled]");
        String[] strArr2 = this.f152487d;
        if (strArr2 != null) {
            ArrayList arrayList2 = new ArrayList(strArr2.length);
            for (String str2 : strArr2) {
                ky1.f154821c.getClass();
                arrayList2.add(ky1.C21960a.m138338a(str2));
            }
            listO2 = CollectionsKt.m151137o1(arrayList2);
        }
        return "ConnectionSpec(cipherSuites=" + string + ", tlsVersions=" + Objects.toString(listO2, "[all enabled]") + ", supportsTlsExtensions=" + this.f152485b + ")";
    }
}
