package com.yandex.mobile.ads.impl;

import com.json.mediationsdk.logger.IronSourceError;
import java.net.InetSocketAddress;
import java.net.Proxy;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class gm1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22620v9 f152855a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Proxy f152856b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InetSocketAddress f152857c;

    public gm1(@NotNull C22620v9 address, @NotNull Proxy proxy, @NotNull InetSocketAddress socketAddress) {
        Intrinsics.m151744j(address, "address");
        Intrinsics.m151744j(proxy, "proxy");
        Intrinsics.m151744j(socketAddress, "socketAddress");
        this.f152855a = address;
        this.f152856b = proxy;
        this.f152857c = socketAddress;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22620v9 m136764a() {
        return this.f152855a;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: b */
    public final Proxy m136765b() {
        return this.f152856b;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m136766c() {
        return this.f152855a.m141963j() != null && this.f152856b.type() == Proxy.Type.HTTP;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: d */
    public final InetSocketAddress m136767d() {
        return this.f152857c;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof gm1) {
            gm1 gm1Var = (gm1) obj;
            if (Intrinsics.m151739e(gm1Var.f152855a, this.f152855a) && Intrinsics.m151739e(gm1Var.f152856b, this.f152856b) && Intrinsics.m151739e(gm1Var.f152857c, this.f152857c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f152857c.hashCode() + ((this.f152856b.hashCode() + ((this.f152855a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "Route{" + this.f152857c + "}";
    }
}
