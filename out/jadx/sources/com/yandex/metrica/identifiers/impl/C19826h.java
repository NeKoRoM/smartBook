package com.yandex.metrica.identifiers.impl;

import android.content.Context;
import android.os.Bundle;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.yandex.metrica.identifiers.impl.h */
/* JADX INFO: loaded from: classes10.dex */
public final class C19826h {

    /* JADX INFO: renamed from: a */
    private final Map f144764a;

    public C19826h(Map providers) {
        Intrinsics.m151744j(providers, "providers");
        this.f144764a = providers;
    }

    public /* synthetic */ C19826h(Map map, int i3) {
        this((i3 & 1) != 0 ? MapsKt.m151210o(TuplesKt.m150704a(AndroidStaticDeviceInfoDataSource.STORE_GOOGLE, new C19829k()), TuplesKt.m150704a("huawei", new C19836r()), TuplesKt.m150704a("yandex", new C19833o())) : null);
    }

    /* JADX INFO: renamed from: a */
    public final Bundle m130000a(Context context, String str) {
        C19825g c19825gMo130001a;
        Intrinsics.m151744j(context, "context");
        InterfaceC19827i interfaceC19827i = (InterfaceC19827i) this.f144764a.get(str);
        if (interfaceC19827i == null || (c19825gMo130001a = interfaceC19827i.mo130001a(context)) == null) {
            return null;
        }
        return c19825gMo130001a.m129999a();
    }
}
