package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class wa1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final List<String> f160466a = CollectionsKt.m151045q("android.permission.ACCESS_NETWORK_STATE", "android.permission.INTERNET");

    /* JADX INFO: renamed from: a */
    public static void m142379a(@NotNull Context context) throws nk0 {
        Intrinsics.m151744j(context, "context");
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096);
            List listR1 = CollectionsKt.m151143r1(f160466a);
            String[] requestedPermissions = packageInfo.requestedPermissions;
            if (requestedPermissions != null) {
                Intrinsics.m151743i(requestedPermissions, "requestedPermissions");
                listR1.removeAll(ArraysKt.m151013y1(requestedPermissions));
                if (listR1.size() <= 0) {
                    return;
                }
                StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
                String str = String.format("Please, check %s permission in AndroidManifest file.", Arrays.copyOf(new Object[]{listR1}, 1));
                Intrinsics.m151743i(str, "format(...)");
                throw new nk0(str, str);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }
}
