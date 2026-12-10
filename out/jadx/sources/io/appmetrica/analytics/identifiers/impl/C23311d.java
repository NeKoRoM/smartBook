package io.appmetrica.analytics.identifiers.impl;

import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.identifiers.impl.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C23311d {

    /* JADX INFO: renamed from: a */
    public final Map f162914a;

    public /* synthetic */ C23311d() {
        this(MapsKt.m151210o(TuplesKt.m150704a(AndroidStaticDeviceInfoDataSource.STORE_GOOGLE, new C23315h()), TuplesKt.m150704a("huawei", new C23317j()), TuplesKt.m150704a("yandex", new C23324q())));
    }

    public C23311d(Map map) {
        this.f162914a = map;
    }
}
