package com.yandex.metrica.impl.p356ob;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.out.reveue.MBridgeRevenueParamsEntity;
import com.yandex.metrica.C21197j;
import com.yandex.metrica.plugins.IPluginReporter;
import com.yandex.metrica.plugins.PluginErrorDetails;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.og */
/* JADX INFO: loaded from: classes11.dex */
public class C20890og implements IPluginReporter {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C21187zg f148336a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C21197j f148337b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final InterfaceExecutorC21005sn f148338c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final InterfaceC20465Ym<InterfaceC20393W0> f148339d;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.og$a */
    /* JADX INFO: loaded from: classes5.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ PluginErrorDetails f148340a;

        a(PluginErrorDetails pluginErrorDetails) {
            this.f148340a = pluginErrorDetails;
        }

        @Override // java.lang.Runnable
        public void run() {
            C20890og.m132734a(C20890og.this).reportUnhandledException(this.f148340a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.og$b */
    /* JADX INFO: loaded from: classes2.dex */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ PluginErrorDetails f148342a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f148343b;

        b(PluginErrorDetails pluginErrorDetails, String str) {
            this.f148342a = pluginErrorDetails;
            this.f148343b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C20890og.m132734a(C20890og.this).reportError(this.f148342a, this.f148343b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.og$c */
    class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f148345a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f148346b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ PluginErrorDetails f148347c;

        c(String str, String str2, PluginErrorDetails pluginErrorDetails) {
            this.f148345a = str;
            this.f148346b = str2;
            this.f148347c = pluginErrorDetails;
        }

        @Override // java.lang.Runnable
        public void run() {
            C20890og.m132734a(C20890og.this).reportError(this.f148345a, this.f148346b, this.f148347c);
        }
    }

    public C20890og(@NonNull C21187zg c21187zg, @NonNull C21197j c21197j, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull InterfaceC20465Ym<InterfaceC20393W0> interfaceC20465Ym) {
        this.f148336a = c21187zg;
        this.f148337b = c21197j;
        this.f148338c = interfaceExecutorC21005sn;
        this.f148339d = interfaceC20465Ym;
    }

    /* JADX INFO: renamed from: a */
    static IPluginReporter m132734a(C20890og c20890og) {
        return c20890og.f148339d.mo131693a().getPluginExtension();
    }

    @Override // com.yandex.metrica.plugins.IPluginReporter
    public void reportError(@NonNull PluginErrorDetails pluginErrorDetails, @Nullable String str) {
        if (!this.f148336a.m133529a(pluginErrorDetails, str)) {
            Log.w(MBridgeRevenueParamsEntity.ATTRIBUTION_PLATFORM_APP_METRICA, "Error stacktrace must be non empty");
            return;
        }
        this.f148337b.getClass();
        ((C20978rn) this.f148338c).execute(new b(pluginErrorDetails, str));
    }

    @Override // com.yandex.metrica.plugins.IPluginReporter
    public void reportError(@NonNull String str, @Nullable String str2, @Nullable PluginErrorDetails pluginErrorDetails) {
        this.f148336a.reportError(str, str2, pluginErrorDetails);
        this.f148337b.getClass();
        ((C20978rn) this.f148338c).execute(new c(str, str2, pluginErrorDetails));
    }

    @Override // com.yandex.metrica.plugins.IPluginReporter
    public void reportUnhandledException(@NonNull PluginErrorDetails pluginErrorDetails) {
        this.f148336a.reportUnhandledException(pluginErrorDetails);
        this.f148337b.getClass();
        ((C20978rn) this.f148338c).execute(new a(pluginErrorDetails));
    }
}
