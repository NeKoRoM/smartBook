package com.yandex.metrica.impl.p356ob;

import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pc */
/* JADX INFO: loaded from: classes11.dex */
public class C20913pc {

    /* JADX INFO: renamed from: a */
    public static final Map<String, C20505ac.a> f148399a;

    static {
        HashMap map = new HashMap();
        map.put(AndroidStaticDeviceInfoDataSource.STORE_GOOGLE, C20505ac.a.GOOGLE);
        map.put("huawei", C20505ac.a.HMS);
        map.put("yandex", C20505ac.a.YANDEX);
        f148399a = Collections.unmodifiableMap(map);
    }
}
