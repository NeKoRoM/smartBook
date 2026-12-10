package com.monetization.ads.core.identifiers.p343ad.huawei;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.yandex.mobile.ads.impl.dl0;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.monetization.ads.core.identifiers.ad.huawei.a */
/* JADX INFO: loaded from: classes6.dex */
public final class ServiceConnectionC17563a implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final LinkedBlockingQueue f127345a = new LinkedBlockingQueue();

    @Nullable
    /* JADX INFO: renamed from: a */
    public final OpenDeviceIdentifierService m116082a() throws InterruptedException {
        return (OpenDeviceIdentifierService) this.f127345a.poll(5L, TimeUnit.SECONDS);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(@NotNull ComponentName componentName, @NotNull IBinder binder) {
        IInterface proxy;
        Intrinsics.m151744j(componentName, "componentName");
        Intrinsics.m151744j(binder, "binder");
        try {
            int i3 = OpenDeviceIdentifierService.Stub.f127343a;
            if (binder == null) {
                proxy = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = binder.queryLocalInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                proxy = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof OpenDeviceIdentifierService)) ? new OpenDeviceIdentifierService.Stub.Proxy(binder) : (OpenDeviceIdentifierService) iInterfaceQueryLocalInterface;
            }
            this.f127345a.put(proxy);
        } catch (Exception unused) {
            dl0.m135498c(new Object[0]);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(@NotNull ComponentName componentName) {
        Intrinsics.m151744j(componentName, "componentName");
        try {
            this.f127345a.clear();
        } catch (UnsupportedOperationException unused) {
            dl0.m135498c(new Object[0]);
        }
    }
}
