package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.net.Uri;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class lx0 implements f91 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final aa1 f155246a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final fx0 f155247b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final sx0 f155248c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final y92 f155249d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final l12 f155250e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final x30 f155251f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final yx0 f155252g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final z30<?> f155253h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final String f155254i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private tx0 f155255j;

    /* JADX INFO: renamed from: k */
    @Nullable
    private sw0 f155256k;

    /* JADX INFO: renamed from: l */
    @Nullable
    private rw0 f155257l;

    /* JADX INFO: renamed from: m */
    @Nullable
    private e91 f155258m;

    /* JADX INFO: renamed from: n */
    @Nullable
    private x62 f155259n;

    /* JADX INFO: renamed from: o */
    @NotNull
    private t92 f155260o;

    /* JADX INFO: renamed from: p */
    @Nullable
    private w30 f155261p;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lx0$a */
    /* JADX INFO: loaded from: classes7.dex */
    private final class C22027a implements xc0 {
        public C22027a() {
        }

        @Override // com.yandex.mobile.ads.impl.xc0
        /* JADX INFO: renamed from: a */
        public final void mo133880a() {
            lx0.this.f155246a.mo133880a();
        }

        @Override // com.yandex.mobile.ads.impl.xc0
        /* JADX INFO: renamed from: a */
        public final void mo133881a(int i3) {
            lx0.this.f155246a.mo133881a(i3);
        }

        @Override // com.yandex.mobile.ads.impl.xc0
        /* JADX INFO: renamed from: a */
        public final void mo133883a(@NotNull Context context, @NotNull String url) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(url, "url");
            lx0.this.f155246a.mo133883a(context, url);
        }
    }

    public /* synthetic */ lx0(aa1 aa1Var) {
        this(aa1Var, new fx0(aa1Var), new sx0(), new y92(), new l12(), new x30());
    }

    public lx0(@NotNull aa1 mraidWebView, @NotNull fx0 mraidBridge, @NotNull sx0 mraidJsControllerLoader, @NotNull y92 viewableChecker, @NotNull l12 urlUtils, @NotNull x30 exposureProvider) {
        Intrinsics.m151744j(mraidWebView, "mraidWebView");
        Intrinsics.m151744j(mraidBridge, "mraidBridge");
        Intrinsics.m151744j(mraidJsControllerLoader, "mraidJsControllerLoader");
        Intrinsics.m151744j(viewableChecker, "viewableChecker");
        Intrinsics.m151744j(urlUtils, "urlUtils");
        Intrinsics.m151744j(exposureProvider, "exposureProvider");
        this.f155246a = mraidWebView;
        this.f155247b = mraidBridge;
        this.f155248c = mraidJsControllerLoader;
        this.f155249d = viewableChecker;
        this.f155250e = urlUtils;
        this.f155251f = exposureProvider;
        yx0 yx0Var = new yx0(new C22027a());
        this.f155252g = yx0Var;
        this.f155260o = t92.f158700d;
        mraidWebView.setWebViewClient(yx0Var);
        this.f155253h = new z30<>(mraidWebView, exposureProvider, this);
        this.f155254i = C21850j9.m137711a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m138666a(lx0 this$0, String htmlResponse, String mraidJavascript) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(htmlResponse, "$htmlResponse");
        Intrinsics.m151744j(mraidJavascript, "mraidJavascript");
        this$0.f155252g.m143445a(mraidJavascript);
        this$0.f155247b.m136481b(htmlResponse);
    }

    /* JADX INFO: renamed from: a */
    private final void m138667a(rx0 rx0Var, LinkedHashMap linkedHashMap) throws jx0 {
        if (this.f155255j == null) {
            throw new jx0("Invalid state to execute this command");
        }
        switch (rx0Var.ordinal()) {
            case 0:
                x62 x62Var = this.f155259n;
                if (x62Var != null) {
                    x62Var.onVideoComplete();
                    return;
                }
                return;
            case 1:
                rw0 rw0Var = this.f155257l;
                if (rw0Var != null) {
                    rw0Var.mo135455e();
                    return;
                }
                return;
            case 2:
                rw0 rw0Var2 = this.f155257l;
                if (rw0Var2 != null) {
                    rw0Var2.mo135450b();
                    return;
                }
                return;
            case 3:
                if (t92.f158699c == this.f155260o) {
                    t92 t92Var = t92.f158701e;
                    this.f155260o = t92Var;
                    this.f155247b.m136480a(t92Var);
                    e91 e91Var = this.f155258m;
                    if (e91Var != null) {
                        e91Var.mo135733c();
                        return;
                    }
                    return;
                }
                return;
            case 4:
                if (this.f155255j != null) {
                    String str = (String) linkedHashMap.get("url");
                    if (str == null || str.length() <= 0) {
                        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
                        throw new jx0(C22666w0.m142272a(new Object[]{str}, 1, "Mraid open command sent an invalid URL: %s", "format(...)"));
                    }
                    tx0 tx0Var = this.f155255j;
                    if (tx0Var != null) {
                        tx0Var.mo141251a(str);
                    }
                    Object[] args = {str};
                    int i3 = dl0.f151601b;
                    Intrinsics.m151744j(args, "args");
                    return;
                }
                return;
            case 5:
                sw0 sw0Var = this.f155256k;
                if (sw0Var != null) {
                    sw0Var.mo138105a();
                    return;
                }
                return;
            case 6:
                boolean z2 = Boolean.parseBoolean((String) linkedHashMap.get("shouldUseCustomClose"));
                e91 e91Var2 = this.f155258m;
                if (e91Var2 != null) {
                    e91Var2.mo135732a(z2);
                    return;
                }
                return;
            default:
                throw new jx0("Unspecified MRAID Javascript command");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m138669a() {
        this.f155253h.m143493b();
        sx0 sx0Var = this.f155248c;
        Context context = this.f155246a.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        String requestTag = this.f155254i;
        sx0Var.getClass();
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(requestTag, "requestTag");
        int i3 = uj1.f159247c;
        uj1.C22563a.m141448a();
        uj1.m141443a(context, requestTag);
        this.f155255j = null;
        this.f155256k = null;
        this.f155257l = null;
        this.f155258m = null;
        this.f155259n = null;
    }

    /* JADX INFO: renamed from: a */
    public final void m138670a(@NotNull aa1 webView, @NotNull Map trackingParameters) {
        Intrinsics.m151744j(webView, "webView");
        Intrinsics.m151744j(trackingParameters, "trackingParameters");
        rw1 rw1Var = new rw1(this.f155246a);
        y92 y92Var = this.f155249d;
        aa1 aa1Var = this.f155246a;
        y92Var.getClass();
        ca2 ca2Var = new ca2(y92.m143116a(aa1Var));
        w30 w30VarM142604a = this.f155251f.m142604a(this.f155246a);
        y30 y30Var = new y30(w30VarM142604a.m142288a(), w30VarM142604a.m142289b());
        t92 t92Var = t92.f158699c;
        this.f155260o = t92Var;
        this.f155247b.m136480a(t92Var, ca2Var, y30Var, rw1Var);
        this.f155247b.m136477a();
        tx0 tx0Var = this.f155255j;
        if (tx0Var != null) {
            tx0Var.mo141250a(webView, trackingParameters);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m138671a(@Nullable e91 e91Var) {
        this.f155258m = e91Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m138672a(@Nullable rw0 rw0Var) {
        this.f155257l = rw0Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m138673a(@Nullable sw0 sw0Var) {
        this.f155256k = sw0Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m138674a(@Nullable tx0 tx0Var) {
        this.f155255j = tx0Var;
    }

    @Override // com.yandex.mobile.ads.impl.f91
    /* JADX INFO: renamed from: a */
    public final void mo136123a(@NotNull w30 exposure) {
        Intrinsics.m151744j(exposure, "exposure");
        if (Intrinsics.m151739e(exposure, this.f155261p)) {
            return;
        }
        this.f155261p = exposure;
        this.f155247b.m136480a(new y30(exposure.m142288a(), exposure.m142289b()));
    }

    /* JADX INFO: renamed from: a */
    public final void m138675a(@Nullable x62 x62Var) {
        this.f155259n = x62Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m138676a(@NotNull final String htmlResponse) {
        Intrinsics.m151744j(htmlResponse, "htmlResponse");
        Context context = this.f155246a.getContext();
        sx0 sx0Var = this.f155248c;
        Intrinsics.m151741g(context);
        String str = this.f155254i;
        sx0.InterfaceC22469a interfaceC22469a = new sx0.InterfaceC22469a() { // from class: com.yandex.mobile.ads.impl.gn2
            @Override // com.yandex.mobile.ads.impl.sx0.InterfaceC22469a
            /* JADX INFO: renamed from: a */
            public final void mo136773a(String str2) {
                lx0.m138666a(this.f152863a, htmlResponse, str2);
            }
        };
        sx0Var.getClass();
        sx0.m140886a(context, str, interfaceC22469a);
    }

    /* JADX INFO: renamed from: a */
    public final void m138677a(boolean z2) {
        this.f155247b.m136480a(new ca2(z2));
        if (z2) {
            this.f155253h.m143492a();
            return;
        }
        this.f155253h.m143493b();
        w30 w30VarM142604a = this.f155251f.m142604a(this.f155246a);
        if (Intrinsics.m151739e(w30VarM142604a, this.f155261p)) {
            return;
        }
        this.f155261p = w30VarM142604a;
        this.f155247b.m136480a(new y30(w30VarM142604a.m142288a(), w30VarM142604a.m142289b()));
    }

    /* JADX INFO: renamed from: b */
    public final void m138678b() {
        if (t92.f158699c == this.f155260o) {
            t92 t92Var = t92.f158701e;
            this.f155260o = t92Var;
            this.f155247b.m136480a(t92Var);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m138679b(@NotNull String url) {
        Intrinsics.m151744j(url, "url");
        this.f155250e.getClass();
        if (!l12.m138363a(url)) {
            dl0.m135501f(new Object[0]);
            this.f155247b.m136479a(rx0.f158109d, "Mraid command sent an invalid URL");
            return;
        }
        Uri uri = Uri.parse(url);
        String scheme = uri.getScheme();
        String host = uri.getHost();
        if (Intrinsics.m151739e(CampaignEx.JSON_KEY_MRAID, scheme) || Intrinsics.m151739e("mobileads", scheme)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str : uri.getQueryParameterNames()) {
                String queryParameter = uri.getQueryParameter(str);
                Intrinsics.m151741g(str);
                linkedHashMap.put(str, queryParameter);
            }
            rx0.f158108c.getClass();
            rx0 rx0VarM140575a = rx0.C22412a.m140575a(host);
            try {
                m138667a(rx0VarM140575a, linkedHashMap);
            } catch (Exception e3) {
                String message = e3.getMessage();
                if (message == null) {
                    message = "Unknown exception";
                }
                this.f155247b.m136479a(rx0VarM140575a, message);
            }
            this.f155247b.m136478a(rx0VarM140575a);
        }
    }
}
