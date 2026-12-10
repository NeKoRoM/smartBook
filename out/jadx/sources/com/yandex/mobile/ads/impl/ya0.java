package com.yandex.mobile.ads.impl;

import android.os.IBinder;
import android.os.IInterface;
import com.monetization.ads.core.identifiers.p343ad.gms.service.GmsServiceAdvertisingInfoReader;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class ya0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21256ab f161334a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ta0 f161335b;

    public /* synthetic */ ya0() {
        this(new C21256ab(), new ta0());
    }

    public ya0(@NotNull C21256ab advertisingInfoCreator, @NotNull ta0 gmsAdvertisingInfoReaderProvider) {
        Intrinsics.m151744j(advertisingInfoCreator, "advertisingInfoCreator");
        Intrinsics.m151744j(gmsAdvertisingInfoReaderProvider, "gmsAdvertisingInfoReaderProvider");
        this.f161334a = advertisingInfoCreator;
        this.f161335b = gmsAdvertisingInfoReaderProvider;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C22881za m143117a(@NotNull ua0 connection) {
        Intrinsics.m151744j(connection, "connection");
        try {
            IBinder binder = connection.m141379a();
            if (binder == null) {
                return null;
            }
            this.f161335b.getClass();
            Intrinsics.m151744j(binder, "binder");
            IInterface iInterfaceQueryLocalInterface = binder.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
            InterfaceC21593fb gmsServiceAdvertisingInfoReader = iInterfaceQueryLocalInterface instanceof InterfaceC21593fb ? (InterfaceC21593fb) iInterfaceQueryLocalInterface : null;
            if (gmsServiceAdvertisingInfoReader == null) {
                gmsServiceAdvertisingInfoReader = new GmsServiceAdvertisingInfoReader(binder);
            }
            String advertisingId = gmsServiceAdvertisingInfoReader.readAdvertisingId();
            Boolean adTrackingLimited = gmsServiceAdvertisingInfoReader.readAdTrackingLimited();
            this.f161334a.getClass();
            C22881za c22881za = (adTrackingLimited == null || advertisingId == null) ? null : new C22881za(advertisingId, adTrackingLimited.booleanValue());
            dl0.m135495a(new Object[0]);
            return c22881za;
        } catch (InterruptedException unused) {
            dl0.m135498c(new Object[0]);
            return null;
        }
    }
}
