package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.webkit.JavascriptInterface;
import androidx.annotation.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Objects;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public abstract class sc0 extends aa1 implements ad0 {

    /* JADX INFO: renamed from: j */
    @NotNull
    private final C21976l7<?> f158292j;

    /* JADX INFO: renamed from: k */
    @NotNull
    private final ia1 f158293k;

    /* JADX INFO: renamed from: l */
    @Nullable
    private zc0 f158294l;

    /* JADX INFO: renamed from: m */
    @NotNull
    private final LinkedHashMap f158295m;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.sc0$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class C22433a {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final ia1 f158296a;

        public C22433a(@NotNull Context context, @NotNull ia1 partnerCodeAdRenderer) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(partnerCodeAdRenderer, "partnerCodeAdRenderer");
            this.f158296a = partnerCodeAdRenderer;
            new WeakReference(context);
        }

        @JavascriptInterface
        @NotNull
        public final String getBannerInfo() {
            return "{\"isDelicate\": false}";
        }

        @JavascriptInterface
        public final void onAdRender(int i3, @Nullable String str) {
            this.f158296a.m137397a(i3, str);
        }
    }

    public /* synthetic */ sc0(Context context, C21976l7 c21976l7, C21645g3 c21645g3) {
        this(context, c21976l7, c21645g3, new ja1());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    protected sc0(@NotNull Context context, @NotNull C21976l7<?> adResponse, @NotNull C21645g3 adConfiguration, @NotNull ja1 partnerCodeAdRendererFactory) {
        super(context);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(partnerCodeAdRendererFactory, "partnerCodeAdRendererFactory");
        this.f158292j = adResponse;
        partnerCodeAdRendererFactory.getClass();
        this.f158293k = ja1.m137719a(this);
        this.f158295m = new LinkedHashMap();
        mo139388a(context, adConfiguration);
    }

    @Override // com.yandex.mobile.ads.impl.aa1, com.yandex.mobile.ads.impl.xc0
    /* JADX INFO: renamed from: a */
    public final void mo133880a() {
        if (Intrinsics.m151739e("partner-code", this.f158292j.m138422k())) {
            this.f158293k.m137399b();
        } else {
            super.mo133880a();
        }
    }

    @Override // com.yandex.mobile.ads.impl.ad0
    /* JADX INFO: renamed from: a */
    public final void mo133920a(int i3, @Nullable String str) {
        dl0.m135499d(new Object[0]);
        mo140683b(i3, str);
        super.mo133880a();
    }

    @SuppressLint({"AddJavascriptInterface"})
    /* JADX INFO: renamed from: a */
    protected abstract void mo139388a(@NotNull Context context, @NotNull C21645g3 c21645g3);

    @VisibleForTesting
    @NotNull
    /* JADX INFO: renamed from: b */
    public final C22433a m140682b(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return new C22433a(context, this.f158293k);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: b */
    public void mo140683b(int i3, @Nullable String str) {
        if (str == null || str.length() == 0 || Intrinsics.m151739e(str, "undefined")) {
            return;
        }
        this.f158295m.put("test-tag", str);
    }

    @Override // com.yandex.mobile.ads.impl.aa1, com.yandex.mobile.ads.impl.AbstractC22501ti
    @VisibleForTesting
    @NotNull
    /* JADX INFO: renamed from: c */
    public String mo133886c() {
        String strMo133886c = super.mo133886c();
        String strM139769b = pb2.m139769b();
        if (!Intrinsics.m151739e("partner-code", this.f158292j.m138422k())) {
            strM139769b = null;
        }
        if (strM139769b == null) {
            strM139769b = "";
        }
        return strMo133886c + strM139769b;
    }

    @Override // com.yandex.mobile.ads.impl.aa1, com.yandex.mobile.ads.impl.AbstractC22501ti
    /* JADX INFO: renamed from: d */
    public final void mo133887d() {
        this.f158293k.m137396a();
        super.mo133887d();
    }

    @Override // com.yandex.mobile.ads.impl.aa1
    @Nullable
    /* JADX INFO: renamed from: i */
    public final zc0 mo133889i() {
        return this.f158294l;
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final C21976l7<?> m140684j() {
        return this.f158292j;
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public final LinkedHashMap m140685k() {
        return this.f158295m;
    }

    /* JADX INFO: renamed from: l */
    protected final boolean m140686l() {
        return Intrinsics.m151739e("partner-code", this.f158292j.m138422k());
    }

    @Override // android.webkit.WebView, android.view.View
    @VisibleForTesting
    public final void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.m151744j(newConfig, "newConfig");
        Objects.toString(newConfig);
        dl0.m135499d(new Object[0]);
        Intrinsics.m151744j("AdPerformActionsJSI", "jsName");
        Object obj = this.f158782a.get("AdPerformActionsJSI");
        if (obj != null && (obj instanceof C22433a)) {
            dl0.m135499d(new Object[0]);
        }
        super.onConfigurationChanged(newConfig);
    }

    @Override // com.yandex.mobile.ads.impl.aa1
    public void setHtmlWebViewListener(@Nullable zc0 zc0Var) {
        this.f158293k.m137398a(zc0Var);
        this.f158294l = zc0Var;
    }
}
