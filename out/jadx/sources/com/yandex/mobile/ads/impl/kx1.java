package com.yandex.mobile.ads.impl;

import java.net.InetSocketAddress;
import java.net.Socket;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class kx1 implements InterfaceC22335qq {
    @Override // com.yandex.mobile.ads.impl.InterfaceC22335qq
    /* JADX INFO: renamed from: a */
    public final boolean mo138335a(@NotNull String host) {
        Socket socket;
        Intrinsics.m151744j(host, "host");
        try {
            socket = new Socket();
            try {
                socket.connect(new InetSocketAddress(host, 80), 5000);
                boolean zIsConnected = socket.isConnected();
                try {
                    socket.close();
                } catch (Throwable unused) {
                    dl0.m135498c(new Object[0]);
                }
                return zIsConnected;
            } catch (Throwable unused2) {
                try {
                    dl0.m135498c(new Object[0]);
                    if (socket != null) {
                        try {
                        } catch (Throwable unused3) {
                            dl0.m135498c(new Object[0]);
                        }
                    }
                    return false;
                } finally {
                    if (socket != null) {
                        try {
                            socket.close();
                        } catch (Throwable unused4) {
                            dl0.m135498c(new Object[0]);
                        }
                    }
                }
            }
        } catch (Throwable unused5) {
            socket = null;
        }
    }
}
