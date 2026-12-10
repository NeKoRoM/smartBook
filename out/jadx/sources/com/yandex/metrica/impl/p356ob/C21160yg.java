package com.yandex.metrica.impl.p356ob;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.AppMetricaDeviceIDListener;
import com.yandex.metrica.DeferredDeeplinkListener;
import com.yandex.metrica.DeferredDeeplinkParametersListener;
import com.yandex.metrica.ReporterConfig;
import com.yandex.metrica.YandexMetricaConfig;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg */
/* JADX INFO: loaded from: classes9.dex */
public class C21160yg extends C19885Bg {

    /* JADX INFO: renamed from: i */
    private static final InterfaceC21060uo<YandexMetricaConfig> f149273i = new C20979ro(new C20952qo("Config"));

    /* JADX INFO: renamed from: j */
    private static final InterfaceC21060uo<String> f149274j = new C20979ro(new C20925po("Native crash"));

    /* JADX INFO: renamed from: k */
    private static final InterfaceC21060uo<Activity> f149275k = new C20979ro(new C20952qo("Activity"));

    /* JADX INFO: renamed from: l */
    private static final InterfaceC21060uo<Intent> f149276l = new C20979ro(new C20952qo("Intent"));

    /* JADX INFO: renamed from: m */
    private static final InterfaceC21060uo<Application> f149277m = new C20979ro(new C20952qo("Application"));

    /* JADX INFO: renamed from: n */
    private static final InterfaceC21060uo<Context> f149278n = new C20979ro(new C20952qo("Context"));

    /* JADX INFO: renamed from: o */
    private static final InterfaceC21060uo<Object> f149279o = new C20979ro(new C20952qo("Deeplink listener"));

    /* JADX INFO: renamed from: p */
    private static final InterfaceC21060uo<AppMetricaDeviceIDListener> f149280p = new C20979ro(new C20952qo("DeviceID listener"));

    /* JADX INFO: renamed from: q */
    private static final InterfaceC21060uo<ReporterConfig> f149281q = new C20979ro(new C20952qo("Reporter Config"));

    /* JADX INFO: renamed from: r */
    private static final InterfaceC21060uo<String> f149282r = new C20979ro(new C20925po("Deeplink"));

    /* JADX INFO: renamed from: s */
    private static final InterfaceC21060uo<String> f149283s = new C20979ro(new C20925po("Referral url"));

    /* JADX INFO: renamed from: t */
    private static final InterfaceC21060uo<String> f149284t = new C20979ro(new C21087vo());

    /* JADX INFO: renamed from: u */
    private static final InterfaceC21060uo<String> f149285u = new C20979ro(new C20952qo("Key"));

    /* JADX INFO: renamed from: v */
    private static final InterfaceC21060uo<WebView> f149286v = new C20979ro(new C20952qo("WebView"));

    /* JADX INFO: renamed from: w */
    private static final InterfaceC21060uo<String> f149287w = new C20925po("value");

    /* JADX INFO: renamed from: x */
    private static final InterfaceC21060uo<String> f149288x = new C20925po("name");

    /* JADX INFO: renamed from: a */
    public void m133442a(@NonNull Application application) {
        ((C20979ro) f149277m).mo130566a(application);
    }

    /* JADX INFO: renamed from: a */
    public void m133443a(@NonNull Context context) {
        ((C20979ro) f149278n).mo130566a(context);
    }

    /* JADX INFO: renamed from: a */
    public void m133444a(@NonNull Context context, @NonNull ReporterConfig reporterConfig) {
        ((C20979ro) f149278n).mo130566a(context);
        ((C20979ro) f149281q).mo130566a(reporterConfig);
    }

    /* JADX INFO: renamed from: a */
    public void m133445a(@NonNull Context context, @NonNull YandexMetricaConfig yandexMetricaConfig) {
        ((C20979ro) f149278n).mo130566a(context);
        ((C20979ro) f149273i).mo130566a(yandexMetricaConfig);
    }

    /* JADX INFO: renamed from: a */
    public void m133446a(@NonNull Context context, @NonNull String str) {
        ((C20979ro) f149278n).mo130566a(context);
        ((C20979ro) f149284t).mo130566a(str);
    }

    /* JADX INFO: renamed from: a */
    public void m133447a(@NonNull Intent intent) {
        ((C20979ro) f149276l).mo130566a(intent);
    }

    /* JADX INFO: renamed from: a */
    public void m133448a(@Nullable WebView webView) {
        ((C20979ro) f149286v).mo130566a(webView);
    }

    /* JADX INFO: renamed from: a */
    public void m133449a(@NonNull AppMetricaDeviceIDListener appMetricaDeviceIDListener) {
        ((C20979ro) f149280p).mo130566a(appMetricaDeviceIDListener);
    }

    /* JADX INFO: renamed from: a */
    public void m133450a(@NonNull DeferredDeeplinkListener deferredDeeplinkListener) {
        ((C20979ro) f149279o).mo130566a(deferredDeeplinkListener);
    }

    /* JADX INFO: renamed from: a */
    public void m133451a(@NonNull DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        ((C20979ro) f149279o).mo130566a(deferredDeeplinkParametersListener);
    }

    /* JADX INFO: renamed from: a */
    public void m133452a(@NonNull String str) {
        ((C20979ro) f149283s).mo130566a(str);
    }

    /* JADX INFO: renamed from: b */
    public void m133453b(@NonNull Context context) {
        ((C20979ro) f149278n).mo130566a(context);
    }

    /* JADX INFO: renamed from: c */
    public void m133454c(@NonNull Activity activity) {
        ((C20979ro) f149275k).mo130566a(activity);
    }

    /* JADX INFO: renamed from: c */
    public void m133455c(String str) {
        ((C20979ro) f149274j).mo130566a(str);
    }

    /* JADX INFO: renamed from: d */
    public void m133456d(@NonNull String str) {
        ((C20979ro) f149285u).mo130566a(str);
    }

    /* JADX INFO: renamed from: e */
    public void m133457e(@NonNull String str) {
        ((C20979ro) f149282r).mo130566a(str);
    }

    /* JADX INFO: renamed from: f */
    public boolean m133458f(@Nullable String str) {
        return ((C20925po) f149288x).mo130566a(str).m132998b();
    }

    /* JADX INFO: renamed from: g */
    public boolean m133459g(@Nullable String str) {
        return ((C20925po) f149287w).mo130566a(str).m132998b();
    }
}
