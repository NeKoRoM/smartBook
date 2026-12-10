package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class pn1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22874z4 f156802a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final rq1 f156803b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final aw1 f156804c;

    public /* synthetic */ pn1(C22874z4 c22874z4) {
        this(c22874z4, new rq1(), new aw1());
    }

    public pn1(@NotNull C22874z4 adLoadingPhasesManager, @NotNull rq1 sensitiveModeChecker, @NotNull aw1 stringEncryptor) {
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(sensitiveModeChecker, "sensitiveModeChecker");
        Intrinsics.m151744j(stringEncryptor, "stringEncryptor");
        this.f156802a = adLoadingPhasesManager;
        this.f156803b = sensitiveModeChecker;
        this.f156804c = stringEncryptor;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m139847a(@NotNull Context context, @NotNull C22737xa advertisingConfiguration, @NotNull b20 environmentConfiguration, @Nullable C21279aj c21279aj, @Nullable sn1 sn1Var) {
        String hostAddress;
        int i3;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(advertisingConfiguration, "advertisingConfiguration");
        Intrinsics.m151744j(environmentConfiguration, "environmentConfiguration");
        C22874z4 c22874z4 = this.f156802a;
        EnumC22809y4 adLoadingPhaseType = EnumC22809y4.f161276w;
        c22874z4.getClass();
        Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
        c22874z4.m143499a(adLoadingPhaseType, null);
        C21879jo configuration = new C21879jo(advertisingConfiguration, environmentConfiguration);
        yq1.f161531a.getClass();
        String strMo143311a = ((zq1) yq1.C22855a.m143313a(context)).mo143311a();
        String strMo140218a = C22119nb.m139094a().mo140218a();
        vq1.f160230a.getClass();
        String strMo142215a = vq1.C22648a.m142217a(context).mo142215a();
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            Intrinsics.m151743i(networkInterfaces, "getNetworkInterfaces(...)");
            Iterator itB = CollectionsKt.m151057B(networkInterfaces);
            while (true) {
                if (itB.hasNext()) {
                    Enumeration<InetAddress> inetAddresses = ((NetworkInterface) itB.next()).getInetAddresses();
                    Intrinsics.m151743i(inetAddresses, "getInetAddresses(...)");
                    Iterator itB2 = CollectionsKt.m151057B(inetAddresses);
                    while (true) {
                        if (itB2.hasNext()) {
                            InetAddress inetAddress = (InetAddress) itB2.next();
                            if (inetAddress instanceof Inet6Address) {
                                Inet6Address inet6Address = (Inet6Address) inetAddress;
                                Intrinsics.m151744j(inet6Address, "<this>");
                                byte[] address = inet6Address.getAddress();
                                if (address != null && ((i3 = address[0] & 240) == 32 || i3 == 48)) {
                                    hostAddress = ((Inet6Address) inetAddress).getHostAddress();
                                }
                            }
                        }
                        hostAddress = null;
                    }
                } else {
                    hostAddress = null;
                }
                rq1 sensitiveModeChecker = this.f156803b;
                hk1 resourceUtils = new hk1();
                Intrinsics.m151744j(context, "context");
                Intrinsics.m151744j(sensitiveModeChecker, "sensitiveModeChecker");
                Intrinsics.m151744j(configuration, "configuration");
                Intrinsics.m151744j(resourceUtils, "resourceUtils");
                String strM134104a = this.f156804c.m134104a(context, new i70(i70.C21776b.m137367a(context, sensitiveModeChecker, configuration, resourceUtils).m137279a(c21279aj != null ? c21279aj.m134000a() : null).m137277a(context, c21279aj != null ? c21279aj.m134002c() : null).m137319h(strMo143311a).m137323i(strMo140218a).m137315g(strMo142215a).m137303d(hostAddress).m137283a(sn1Var).m137289a(c21279aj != null ? c21279aj.m134001b() : null), 0).toString());
                c22874z4.m143497a(adLoadingPhaseType);
                return strM134104a;
            }
        } catch (Throwable unused) {
        }
    }
}
