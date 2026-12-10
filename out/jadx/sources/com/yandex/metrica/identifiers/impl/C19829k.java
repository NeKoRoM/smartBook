package com.yandex.metrica.identifiers.impl;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.yandex.metrica.identifiers.impl.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C19829k implements InterfaceC19827i {
    @Override // com.yandex.metrica.identifiers.impl.InterfaceC19827i
    /* JADX INFO: renamed from: a */
    public C19825g mo130001a(Context context) {
        Intrinsics.m151744j(context, "context");
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
            Intrinsics.m151743i(advertisingIdInfo, "AdvertisingIdClient.getAdvertisingIdInfo(context)");
            return new C19825g(EnumC19830l.f144765c, new C19824f(AndroidStaticDeviceInfoDataSource.STORE_GOOGLE, advertisingIdInfo.getId(), Boolean.valueOf(advertisingIdInfo.isLimitAdTrackingEnabled())), null, 4);
        } catch (GooglePlayServicesNotAvailableException unused) {
            return new C19825g(EnumC19830l.f144766d, null, "could not resolve google services", 2);
        } catch (Throwable th) {
            return new C19825g(EnumC19830l.f144767f, null, "exception while fetching google adv_id: " + th.getMessage(), 2);
        }
    }
}
