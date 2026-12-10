package com.yandex.metrica.impl.p356ob;

import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.mbridge.msdk.out.reveue.MBridgeRevenueParamsEntity;
import com.yandex.metrica.C21197j;
import com.yandex.metrica.plugins.PluginErrorDetails;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ug */
/* JADX INFO: loaded from: classes9.dex */
public final class C21052ug {

    /* JADX INFO: renamed from: a */
    private final InterfaceExecutorC21005sn f148873a;

    /* JADX INFO: renamed from: b */
    private final C21025tg f148874b;

    /* JADX INFO: renamed from: c */
    private final C20836mg f148875c;

    /* JADX INFO: renamed from: d */
    private final C21160yg f148876d;

    /* JADX INFO: renamed from: e */
    private final C21197j f148877e;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ug$a */
    /* JADX INFO: loaded from: classes2.dex */
    static final class a implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ PluginErrorDetails f148879b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f148880c;

        a(PluginErrorDetails pluginErrorDetails, String str) {
            this.f148879b = pluginErrorDetails;
            this.f148880c = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C21052ug.m133116a(C21052ug.this).getPluginExtension().reportError(this.f148879b, this.f148880c);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ug$b */
    /* JADX INFO: loaded from: classes.dex */
    static final class b implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f148882b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f148883c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ PluginErrorDetails f148884d;

        b(String str, String str2, PluginErrorDetails pluginErrorDetails) {
            this.f148882b = str;
            this.f148883c = str2;
            this.f148884d = pluginErrorDetails;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C21052ug.m133116a(C21052ug.this).getPluginExtension().reportError(this.f148882b, this.f148883c, this.f148884d);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ug$c */
    /* JADX INFO: loaded from: classes10.dex */
    static final class c implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ PluginErrorDetails f148886b;

        c(PluginErrorDetails pluginErrorDetails) {
            this.f148886b = pluginErrorDetails;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C21052ug.m133116a(C21052ug.this).getPluginExtension().reportUnhandledException(this.f148886b);
        }
    }

    public C21052ug(@NotNull InterfaceExecutorC21005sn interfaceExecutorC21005sn) {
        this(interfaceExecutorC21005sn, new C21025tg());
    }

    private C21052ug(InterfaceExecutorC21005sn interfaceExecutorC21005sn, C21025tg c21025tg) {
        this(interfaceExecutorC21005sn, c21025tg, new C20836mg(c21025tg), new C21160yg(), new C21197j(c21025tg, new C20420X2()));
    }

    @VisibleForTesting
    public C21052ug(@NotNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NotNull C21025tg c21025tg, @NotNull C20836mg c20836mg, @NotNull C21160yg c21160yg, @NotNull C21197j c21197j) {
        this.f148873a = interfaceExecutorC21005sn;
        this.f148874b = c21025tg;
        this.f148875c = c20836mg;
        this.f148876d = c21160yg;
        this.f148877e = c21197j;
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC20343U0 m133116a(C21052ug c21052ug) {
        c21052ug.f148874b.getClass();
        C20796l3 c20796l3M132551k = C20796l3.m132551k();
        Intrinsics.m151741g(c20796l3M132551k);
        Intrinsics.m151743i(c20796l3M132551k, "provider.peekInitializedImpl()!!");
        C21010t1 c21010t1M132563d = c20796l3M132551k.m132563d();
        Intrinsics.m151741g(c21010t1M132563d);
        Intrinsics.m151743i(c21010t1M132563d, "provider.peekInitialized…rterApiConsumerProvider!!");
        InterfaceC20343U0 interfaceC20343U0M133001b = c21010t1M132563d.m133001b();
        Intrinsics.m151743i(interfaceC20343U0M133001b, "provider.peekInitialized…erProvider!!.mainReporter");
        return interfaceC20343U0M133001b;
    }

    /* JADX INFO: renamed from: a */
    public final void m133117a(@Nullable PluginErrorDetails pluginErrorDetails) {
        this.f148875c.mo130566a(null);
        this.f148876d.m130039a().reportUnhandledException(pluginErrorDetails);
        C21197j c21197j = this.f148877e;
        Intrinsics.m151741g(pluginErrorDetails);
        c21197j.getClass();
        ((C20978rn) this.f148873a).execute(new c(pluginErrorDetails));
    }

    /* JADX INFO: renamed from: a */
    public final void m133118a(@Nullable PluginErrorDetails pluginErrorDetails, @Nullable String str) {
        this.f148875c.mo130566a(null);
        if (!this.f148876d.m130039a().m133529a(pluginErrorDetails, str)) {
            Log.w(MBridgeRevenueParamsEntity.ATTRIBUTION_PLATFORM_APP_METRICA, "Error stacktrace must be non empty");
            return;
        }
        C21197j c21197j = this.f148877e;
        Intrinsics.m151741g(pluginErrorDetails);
        c21197j.getClass();
        ((C20978rn) this.f148873a).execute(new a(pluginErrorDetails, str));
    }

    /* JADX INFO: renamed from: a */
    public final void m133119a(@Nullable String str, @Nullable String str2, @Nullable PluginErrorDetails pluginErrorDetails) {
        this.f148875c.mo130566a(null);
        this.f148876d.m130039a().reportError(str, str2, pluginErrorDetails);
        C21197j c21197j = this.f148877e;
        Intrinsics.m151741g(str);
        c21197j.getClass();
        ((C20978rn) this.f148873a).execute(new b(str, str2, pluginErrorDetails));
    }
}
