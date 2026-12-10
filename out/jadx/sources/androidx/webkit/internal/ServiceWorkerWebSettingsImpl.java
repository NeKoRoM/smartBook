package androidx.webkit.internal;

import android.webkit.ServiceWorkerWebSettings;
import androidx.webkit.ServiceWorkerWebSettingsCompat;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.ServiceWorkerWebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes9.dex */
public class ServiceWorkerWebSettingsImpl extends ServiceWorkerWebSettingsCompat {

    /* JADX INFO: renamed from: a */
    private ServiceWorkerWebSettings f48354a;

    /* JADX INFO: renamed from: b */
    private ServiceWorkerWebSettingsBoundaryInterface f48355b;

    public ServiceWorkerWebSettingsImpl(ServiceWorkerWebSettings serviceWorkerWebSettings) {
        this.f48354a = serviceWorkerWebSettings;
    }

    public ServiceWorkerWebSettingsImpl(InvocationHandler invocationHandler) {
        this.f48355b = (ServiceWorkerWebSettingsBoundaryInterface) BoundaryInterfaceReflectionUtil.m163602a(ServiceWorkerWebSettingsBoundaryInterface.class, invocationHandler);
    }
}
