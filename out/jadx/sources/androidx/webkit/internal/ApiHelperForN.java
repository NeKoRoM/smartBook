package androidx.webkit.internal;

import android.content.Context;
import android.webkit.ServiceWorkerClient;
import android.webkit.ServiceWorkerController;
import android.webkit.ServiceWorkerWebSettings;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.webkit.ServiceWorkerClientCompat;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
@RequiresApi
public class ApiHelperForN {
    @DoNotInline
    /* JADX INFO: renamed from: a */
    public static boolean m41491a(@NonNull ServiceWorkerWebSettings serviceWorkerWebSettings) {
        return serviceWorkerWebSettings.getAllowContentAccess();
    }

    @DoNotInline
    /* JADX INFO: renamed from: b */
    public static boolean m41492b(@NonNull ServiceWorkerWebSettings serviceWorkerWebSettings) {
        return serviceWorkerWebSettings.getAllowFileAccess();
    }

    @DoNotInline
    /* JADX INFO: renamed from: c */
    public static boolean m41493c(@NonNull ServiceWorkerWebSettings serviceWorkerWebSettings) {
        return serviceWorkerWebSettings.getBlockNetworkLoads();
    }

    @DoNotInline
    /* JADX INFO: renamed from: d */
    public static int m41494d(@NonNull ServiceWorkerWebSettings serviceWorkerWebSettings) {
        return serviceWorkerWebSettings.getCacheMode();
    }

    @NonNull
    @DoNotInline
    /* JADX INFO: renamed from: e */
    public static File m41495e(@NonNull Context context) {
        return context.getDataDir();
    }

    @DoNotInline
    /* JADX INFO: renamed from: f */
    public static int m41496f(@NonNull WebSettings webSettings) {
        return webSettings.getDisabledActionModeMenuItems();
    }

    @NonNull
    @DoNotInline
    /* JADX INFO: renamed from: g */
    public static ServiceWorkerController m41497g() {
        return ServiceWorkerController.getInstance();
    }

    @NonNull
    @DoNotInline
    /* JADX INFO: renamed from: h */
    public static ServiceWorkerWebSettings m41498h(@NonNull ServiceWorkerController serviceWorkerController) {
        return serviceWorkerController.getServiceWorkerWebSettings();
    }

    @NonNull
    @DoNotInline
    /* JADX INFO: renamed from: i */
    public static ServiceWorkerWebSettingsImpl m41499i(@NonNull ServiceWorkerController serviceWorkerController) {
        return new ServiceWorkerWebSettingsImpl(m41498h(serviceWorkerController));
    }

    @DoNotInline
    /* JADX INFO: renamed from: j */
    public static boolean m41500j(@NonNull WebResourceRequest webResourceRequest) {
        return webResourceRequest.isRedirect();
    }

    @DoNotInline
    /* JADX INFO: renamed from: k */
    public static void m41501k(@NonNull ServiceWorkerWebSettings serviceWorkerWebSettings, boolean z2) {
        serviceWorkerWebSettings.setAllowContentAccess(z2);
    }

    @DoNotInline
    /* JADX INFO: renamed from: l */
    public static void m41502l(@NonNull ServiceWorkerWebSettings serviceWorkerWebSettings, boolean z2) {
        serviceWorkerWebSettings.setAllowFileAccess(z2);
    }

    @DoNotInline
    /* JADX INFO: renamed from: m */
    public static void m41503m(@NonNull ServiceWorkerWebSettings serviceWorkerWebSettings, boolean z2) {
        serviceWorkerWebSettings.setBlockNetworkLoads(z2);
    }

    @DoNotInline
    /* JADX INFO: renamed from: n */
    public static void m41504n(@NonNull ServiceWorkerWebSettings serviceWorkerWebSettings, int i3) {
        serviceWorkerWebSettings.setCacheMode(i3);
    }

    @DoNotInline
    /* JADX INFO: renamed from: o */
    public static void m41505o(@NonNull WebSettings webSettings, int i3) {
        webSettings.setDisabledActionModeMenuItems(i3);
    }

    @DoNotInline
    /* JADX INFO: renamed from: p */
    public static void m41506p(@NonNull ServiceWorkerController serviceWorkerController, @Nullable ServiceWorkerClient serviceWorkerClient) {
        serviceWorkerController.setServiceWorkerClient(serviceWorkerClient);
    }

    @DoNotInline
    /* JADX INFO: renamed from: q */
    public static void m41507q(@NonNull ServiceWorkerController serviceWorkerController, @NonNull ServiceWorkerClientCompat serviceWorkerClientCompat) {
        serviceWorkerController.setServiceWorkerClient(new FrameworkServiceWorkerClient(serviceWorkerClientCompat));
    }
}
