package com.yandex.mobile.ads.impl;

import com.monetization.ads.core.identifiers.p343ad.huawei.OpenDeviceIdentifierService;
import com.monetization.ads.core.identifiers.p343ad.huawei.ServiceConnectionC17563a;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class tb0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21256ab f158725a;

    public /* synthetic */ tb0() {
        this(new C21256ab());
    }

    public tb0(@NotNull C21256ab advertisingInfoCreator) {
        Intrinsics.m151744j(advertisingInfoCreator, "advertisingInfoCreator");
        this.f158725a = advertisingInfoCreator;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C22881za m141039a(@NotNull ServiceConnectionC17563a serviceConnection) {
        Intrinsics.m151744j(serviceConnection, "serviceConnection");
        try {
            OpenDeviceIdentifierService openDeviceIdentifierServiceM116082a = serviceConnection.m116082a();
            if (openDeviceIdentifierServiceM116082a == null) {
                return null;
            }
            String oaid = openDeviceIdentifierServiceM116082a.getOaid();
            boolean oaidTrackLimited = openDeviceIdentifierServiceM116082a.getOaidTrackLimited();
            this.f158725a.getClass();
            if (oaid != null) {
                return new C22881za(oaid, oaidTrackLimited);
            }
            return null;
        } catch (Exception unused) {
            dl0.m135498c(new Object[0]);
            return null;
        }
    }
}
