package com.yandex.mobile.ads.impl;

import java.io.IOException;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.net.HttpHeaders;

/* JADX INFO: loaded from: classes.dex */
public final class yl0 implements InterfaceC21605fg {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yl0$a */
    /* JADX INFO: loaded from: classes3.dex */
    public /* synthetic */ class C22846a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f161455a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f161455a = iArr;
        }
    }

    public yl0(@NotNull s00 defaultDns) {
        Intrinsics.m151744j(defaultDns, "defaultDns");
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21605fg
    @Nullable
    /* JADX INFO: renamed from: a */
    public final lj1 mo135786a(@Nullable gm1 gm1Var, @NotNull ik1 response) throws IOException {
        Proxy proxyM136765b;
        s00 s00VarM141956c;
        InetAddress address;
        PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication;
        InetAddress address2;
        C22620v9 c22620v9M136764a;
        Intrinsics.m151744j(response, "response");
        List<C21353bm> listM137506c = response.m137506c();
        lj1 lj1VarM137518o = response.m137518o();
        be0 be0VarM138601g = lj1VarM137518o.m138601g();
        boolean z2 = response.m137507d() == 407;
        if (gm1Var == null || (proxyM136765b = gm1Var.m136765b()) == null) {
            proxyM136765b = Proxy.NO_PROXY;
        }
        for (C21353bm c21353bm : listM137506c) {
            if (StringsKt.m157954A("Basic", c21353bm.m134535c(), true)) {
                if (gm1Var == null || (c22620v9M136764a = gm1Var.m136764a()) == null || (s00VarM141956c = c22620v9M136764a.m141956c()) == null) {
                    s00VarM141956c = s00.f158160a;
                }
                if (z2) {
                    SocketAddress socketAddressAddress = proxyM136765b.address();
                    Intrinsics.m151742h(socketAddressAddress, "null cannot be cast to non-null type java.net.InetSocketAddress");
                    InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                    String hostName = inetSocketAddress.getHostName();
                    Intrinsics.m151741g(proxyM136765b);
                    Proxy.Type type = proxyM136765b.type();
                    if (type != null && C22846a.f161455a[type.ordinal()] == 1) {
                        address2 = (InetAddress) CollectionsKt.m151148u0(s00VarM141956c.mo140212a(be0VarM138601g.m134366g()));
                    } else {
                        SocketAddress socketAddressAddress2 = proxyM136765b.address();
                        Intrinsics.m151742h(socketAddressAddress2, "null cannot be cast to non-null type java.net.InetSocketAddress");
                        address2 = ((InetSocketAddress) socketAddressAddress2).getAddress();
                        Intrinsics.m151743i(address2, "getAddress(...)");
                    }
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(hostName, address2, inetSocketAddress.getPort(), be0VarM138601g.m134370k(), c21353bm.m134534b(), c21353bm.m134535c(), be0VarM138601g.m134372m(), Authenticator.RequestorType.PROXY);
                } else {
                    String strM134366g = be0VarM138601g.m134366g();
                    Intrinsics.m151741g(proxyM136765b);
                    Proxy.Type type2 = proxyM136765b.type();
                    if (type2 != null && C22846a.f161455a[type2.ordinal()] == 1) {
                        address = (InetAddress) CollectionsKt.m151148u0(s00VarM141956c.mo140212a(be0VarM138601g.m134366g()));
                    } else {
                        SocketAddress socketAddressAddress3 = proxyM136765b.address();
                        Intrinsics.m151742h(socketAddressAddress3, "null cannot be cast to non-null type java.net.InetSocketAddress");
                        address = ((InetSocketAddress) socketAddressAddress3).getAddress();
                        Intrinsics.m151743i(address, "getAddress(...)");
                    }
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(strM134366g, address, be0VarM138601g.m134368i(), be0VarM138601g.m134370k(), c21353bm.m134534b(), c21353bm.m134535c(), be0VarM138601g.m134372m(), Authenticator.RequestorType.SERVER);
                }
                if (passwordAuthenticationRequestPasswordAuthentication != null) {
                    String str = z2 ? "Proxy-Authorization" : HttpHeaders.AUTHORIZATION;
                    String userName = passwordAuthenticationRequestPasswordAuthentication.getUserName();
                    Intrinsics.m151743i(userName, "getUserName(...)");
                    char[] password = passwordAuthenticationRequestPasswordAuthentication.getPassword();
                    Intrinsics.m151743i(password, "getPassword(...)");
                    return new lj1.C22008a(lj1VarM137518o).m138610b(str, C22267ps.m139860a(userName, new String(password), c21353bm.m134533a())).m138606a();
                }
            }
        }
        return null;
    }
}
