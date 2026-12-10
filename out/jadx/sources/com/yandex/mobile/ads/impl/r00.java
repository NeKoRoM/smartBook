package com.yandex.mobile.ads.impl;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class r00 implements s00 {
    @Override // com.yandex.mobile.ads.impl.s00
    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<InetAddress> mo140212a(@NotNull String hostname) throws UnknownHostException {
        Intrinsics.m151744j(hostname, "hostname");
        try {
            InetAddress[] allByName = InetAddress.getAllByName(hostname);
            Intrinsics.m151743i(allByName, "getAllByName(...)");
            return ArraysKt.m151013y1(allByName);
        } catch (NullPointerException e3) {
            UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of " + hostname);
            unknownHostException.initCause(e3);
            throw unknownHostException;
        }
    }
}
