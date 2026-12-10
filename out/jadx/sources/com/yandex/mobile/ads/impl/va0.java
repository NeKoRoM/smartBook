package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.json.C14170v8;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class va0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final yh1 f159834a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21256ab f159835b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Context f159836c;

    public /* synthetic */ va0(Context context) {
        this(context, new yh1(), new C21256ab());
    }

    public va0(@NotNull Context context, @NotNull yh1 reflectHelper, @NotNull C21256ab advertisingInfoCreator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(reflectHelper, "reflectHelper");
        Intrinsics.m151744j(advertisingInfoCreator, "advertisingInfoCreator");
        this.f159834a = reflectHelper;
        this.f159835b = advertisingInfoCreator;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this.f159836c = applicationContext;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 4 */
    @Nullable
    /* JADX INFO: renamed from: a */
    public final C22881za m141966a() {
        try {
            this.f159834a.getClass();
            Intrinsics.m151744j("com.google.android.gms.ads.identifier.AdvertisingIdClient", "className");
            if (AdvertisingIdClient.class == 0) {
                return null;
            }
            yh1 yh1Var = this.f159834a;
            Object[] objArr = {this.f159836c};
            yh1Var.getClass();
            Object objM143249a = yh1.m143249a(AdvertisingIdClient.class, "getAdvertisingIdInfo", objArr);
            if (objM143249a == null) {
                return null;
            }
            String str = (String) yh1.C22841a.m143251a(objM143249a, "getId", new Object[0]);
            Boolean bool = (Boolean) yh1.C22841a.m143251a(objM143249a, C14170v8.i.f104227M, new Object[0]);
            this.f159835b.getClass();
            if (bool == null || str == null) {
                return null;
            }
            return new C22881za(str, bool.booleanValue());
        } catch (Throwable unused) {
            dl0.m135498c(new Object[0]);
            return null;
        }
    }
}
