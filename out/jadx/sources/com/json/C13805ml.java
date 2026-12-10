package com.json;

import android.app.Activity;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.sdk.controller.C14038e;
import com.json.sdk.controller.InterfaceC14040f;
import com.json.sdk.controller.InterfaceC14047l;
import com.json.sdk.utils.Logger;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.ml */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0007B+\u0012\u0006\u0010\u001c\u001a\u00020\u001a\u0012\u0006\u0010\u001f\u001a\u00020\u001d\u0012\b\b\u0002\u0010\"\u001a\u00020 \u0012\b\b\u0002\u0010%\u001a\u00020#¢\u0006\u0004\b/\u00100J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\fH\u0016J\b\u0010\u0014\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\u0006H\u0016R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001eR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010$R\u001c\u0010(\u001a\n &*\u0004\u0018\u00010\u001a0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u001bR$\u0010.\u001a\u0004\u0018\u00010)8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b\u0007\u0010,\"\u0004\b\u0007\u0010-¨\u00061"}, m150671d2 = {"Lcom/ironsource/ml;", "Lcom/ironsource/nl;", "Landroid/app/Activity;", "activity", "Lcom/ironsource/sdk/controller/f$a;", C13371cr.f99728n, "", "a", "Lcom/ironsource/dg$b;", "report", "Lcom/ironsource/dg;", "adData", "Lorg/json/JSONObject;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/sdk/controller/l$b;", "c", "Lcom/ironsource/gl;", NotificationCompat.CATEGORY_MESSAGE, "loadParams", "destroy", "Lcom/ironsource/gg;", "viewHolder", "Lcom/ironsource/fu;", "viewVisibilityParams", "clickParams", "", "Ljava/lang/String;", "id", "Lcom/ironsource/sdk/controller/e;", "Lcom/ironsource/sdk/controller/e;", "controllerManager", "Lcom/ironsource/sg;", "Lcom/ironsource/sg;", "imageLoader", "Lcom/ironsource/u2;", "Lcom/ironsource/u2;", "adViewManagement", "kotlin.jvm.PlatformType", "e", "logTag", "Lcom/ironsource/nl$a;", "f", "Lcom/ironsource/nl$a;", "()Lcom/ironsource/nl$a;", "(Lcom/ironsource/nl$a;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Ljava/lang/String;Lcom/ironsource/sdk/controller/e;Lcom/ironsource/sg;Lcom/ironsource/u2;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13805ml implements InterfaceC13842nl {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final C14038e controllerManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC14067sg imageLoader;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC14127u2 adViewManagement;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final String logTag;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    private InterfaceC13842nl.a listener;

    /* JADX INFO: renamed from: com.ironsource.ml$a */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004¨\u0006\u0014"}, m150671d2 = {"Lcom/ironsource/ml$a;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "LOAD", "c", "LOAD_REPORT", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "REGISTER", "e", "CLICK", "f", "PRIVACY_CLICK", "g", "VISIBILITY_CHANGED", "h", "DESTROY", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final a f102177a = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final String LOAD = "nativeAd.load";

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final String LOAD_REPORT = "nativeAd.loadReport";

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final String REGISTER = "nativeAd.register";

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final String CLICK = "nativeAd.click";

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @NotNull
        public static final String PRIVACY_CLICK = "nativeAd.privacyClick";

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @NotNull
        public static final String VISIBILITY_CHANGED = "nativeAd.visibilityChanged";

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @NotNull
        public static final String DESTROY = "nativeAd.destroy";

        private a() {
        }
    }

    public C13805ml(@NotNull String id, @NotNull C14038e controllerManager, @NotNull InterfaceC14067sg imageLoader, @NotNull InterfaceC14127u2 adViewManagement) {
        Intrinsics.m151744j(id, "id");
        Intrinsics.m151744j(controllerManager, "controllerManager");
        Intrinsics.m151744j(imageLoader, "imageLoader");
        Intrinsics.m151744j(adViewManagement, "adViewManagement");
        this.id = id;
        this.controllerManager = controllerManager;
        this.imageLoader = imageLoader;
        this.adViewManagement = adViewManagement;
        this.logTag = C13805ml.class.getSimpleName();
        controllerManager.m97949a(id, m97002c());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C13805ml(String str, C14038e c14038e, InterfaceC14067sg interfaceC14067sg, InterfaceC14127u2 interfaceC14127u2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        interfaceC14067sg = (i3 & 4) != 0 ? new C13985rg(null, 1, null) : interfaceC14067sg;
        if ((i3 & 8) != 0) {
            interfaceC14127u2 = C13910pf.m97425a();
            Intrinsics.m151743i(interfaceC14127u2, "getInstance()");
        }
        this(str, c14038e, interfaceC14067sg, interfaceC14127u2);
    }

    /* JADX INFO: renamed from: a */
    private final void m96990a(Activity activity, InterfaceC14040f.CallbackToNative response) {
        if (response.m97973d() == null) {
            InterfaceC13842nl.a listener = getListener();
            if (listener != null) {
                listener.mo93712a("failed to load native ad: missing params");
                return;
            }
            return;
        }
        if (response.m97973d().optBoolean("success", false)) {
            ISNNativeAdData.b bVarM94244a = new ISNNativeAdData.a(this.imageLoader, this.adViewManagement).m94244a(activity, response.m97973d());
            m96991a(bVarM94244a, bVarM94244a.getData().m94258h());
            return;
        }
        String reason = response.m97973d().optString("reason", "failed to load native ad: unexpected error");
        InterfaceC13842nl.a listener2 = getListener();
        if (listener2 != null) {
            Intrinsics.m151743i(reason, "reason");
            listener2.mo93712a(reason);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m96991a(ISNNativeAdData.b report, final ISNNativeAdData adData) {
        this.controllerManager.mo97946a(new InterfaceC14040f.MessageToController(this.id, "nativeAd.loadReport." + this.id, report.m94248b()), new InterfaceC14047l.a() { // from class: com.ironsource.ey
            @Override // com.json.sdk.controller.InterfaceC14047l.a
            /* JADX INFO: renamed from: a */
            public final void mo94145a(InterfaceC14040f.CallbackToNative callbackToNative) {
                C13805ml.m96995a(this.f100079a, adData, callbackToNative);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private final void m96992a(ISNNativeAdData adData, InterfaceC14040f.CallbackToNative response) {
        if (response.m97973d() == null) {
            InterfaceC13842nl.a listener = getListener();
            if (listener != null) {
                listener.mo93712a("failed to load native ad: missing report params");
                return;
            }
            return;
        }
        if (response.m97973d().optBoolean("success", false)) {
            InterfaceC13842nl.a listener2 = getListener();
            if (listener2 != null) {
                listener2.mo93711a(adData);
                return;
            }
            return;
        }
        String reason = response.m97973d().optString("reason", "failed to load native ad: unexpected error");
        InterfaceC13842nl.a listener3 = getListener();
        if (listener3 != null) {
            Intrinsics.m151743i(reason, "reason");
            listener3.mo93712a(reason);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m96993a(MessageToNative msg) {
        if (msg.m94926f() == null) {
            Logger.m98226i(this.logTag, "failed to handle click on native ad: missing params");
            return;
        }
        if (msg.m94926f().optBoolean("success", false)) {
            InterfaceC13842nl.a listener = getListener();
            if (listener != null) {
                listener.mo93713b();
                return;
            }
            return;
        }
        String strOptString = msg.m94926f().optString("reason", "unexpected error");
        Logger.m98226i(this.logTag, "failed to handle click on native ad: " + strOptString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m96994a(C13805ml this$0, Activity activity, InterfaceC14040f.CallbackToNative it) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(activity, "$activity");
        Intrinsics.m151744j(it, "it");
        this$0.m96990a(activity, it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m96995a(C13805ml this$0, ISNNativeAdData adData, InterfaceC14040f.CallbackToNative it) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adData, "$adData");
        Intrinsics.m151744j(it, "it");
        this$0.m96992a(adData, it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m96996a(C13805ml this$0, MessageToNative msg) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(msg, "msg");
        if (Intrinsics.m151739e(msg.m94925e(), a.CLICK)) {
            this$0.m96993a(msg);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m96997a(C13805ml this$0, InterfaceC14040f.CallbackToNative it) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(it, "it");
        this$0.m96998a(it);
    }

    /* JADX INFO: renamed from: a */
    private final void m96998a(InterfaceC14040f.CallbackToNative response) {
        if (response.m97973d() == null) {
            Logger.m98226i(this.logTag, "failed to handle click on native ad: missing params");
            return;
        }
        if (response.m97973d().optBoolean("success", false)) {
            InterfaceC13842nl.a listener = getListener();
            if (listener != null) {
                listener.mo93713b();
                return;
            }
            return;
        }
        String strOptString = response.m97973d().optString("reason", "unexpected error");
        Logger.m98226i(this.logTag, "failed to handle click on native ad: " + strOptString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m97000b(C13805ml this$0, InterfaceC14040f.CallbackToNative it) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(it, "it");
        this$0.m97001b(it);
    }

    /* JADX INFO: renamed from: b */
    private final void m97001b(InterfaceC14040f.CallbackToNative response) {
        if (response.m97973d() == null) {
            Logger.m98226i(this.logTag, "failed to handle show on native ad: missing params");
            return;
        }
        if (response.m97973d().optBoolean("success", false)) {
            InterfaceC13842nl.a listener = getListener();
            if (listener != null) {
                listener.mo93710a();
                return;
            }
            return;
        }
        String strOptString = response.m97973d().optString("reason", "unexpected error");
        Logger.m98226i(this.logTag, "failed to handle show on native ad: " + strOptString);
    }

    /* JADX INFO: renamed from: c */
    private final InterfaceC14047l.b m97002c() {
        return new InterfaceC14047l.b() { // from class: com.ironsource.ay
            @Override // com.json.sdk.controller.InterfaceC14047l.b
            /* JADX INFO: renamed from: a */
            public final void mo93606a(MessageToNative messageToNative) {
                C13805ml.m96996a(this.f99319a, messageToNative);
            }
        };
    }

    /* JADX INFO: renamed from: d */
    private final JSONObject m97004d() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put(InterfaceC14040f.b.COMMAND, a.CLICK).put("sdkCallback", C14170v8.g.f104088T);
        Intrinsics.m151743i(jSONObjectPut, "JSONObject()\n        .pu…hods.ON_RECEIVED_MESSAGE)");
        return jSONObjectPut;
    }

    @Override // com.json.InterfaceC13842nl
    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public InterfaceC13842nl.a getListener() {
        return this.listener;
    }

    @Override // com.json.InterfaceC13842nl
    /* JADX INFO: renamed from: a */
    public void mo97009a(@NotNull final Activity activity, @NotNull JSONObject loadParams) {
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(loadParams, "loadParams");
        this.controllerManager.mo97941a(activity);
        this.controllerManager.mo97946a(new InterfaceC14040f.MessageToController(this.id, a.LOAD, loadParams), new InterfaceC14047l.a() { // from class: com.ironsource.dy
            @Override // com.json.sdk.controller.InterfaceC14047l.a
            /* JADX INFO: renamed from: a */
            public final void mo94145a(InterfaceC14040f.CallbackToNative callbackToNative) {
                C13805ml.m96994a(this.f99945a, activity, callbackToNative);
            }
        });
    }

    @Override // com.json.InterfaceC13842nl
    /* JADX INFO: renamed from: a */
    public void mo97010a(@NotNull ViewVisibilityParams viewVisibilityParams) {
        Intrinsics.m151744j(viewVisibilityParams, "viewVisibilityParams");
        this.controllerManager.mo97946a(new InterfaceC14040f.MessageToController(this.id, a.VISIBILITY_CHANGED, viewVisibilityParams.m94760g()), new InterfaceC14047l.a() { // from class: com.ironsource.fy
            @Override // com.json.sdk.controller.InterfaceC14047l.a
            /* JADX INFO: renamed from: a */
            public final void mo94145a(InterfaceC14040f.CallbackToNative callbackToNative) {
                C13805ml.m97000b(this.f100273a, callbackToNative);
            }
        });
    }

    @Override // com.json.InterfaceC13842nl
    /* JADX INFO: renamed from: a */
    public void mo97011a(@NotNull ISNNativeAdViewHolder viewHolder) throws JSONException {
        Intrinsics.m151744j(viewHolder, "viewHolder");
        JSONObject params = new JSONObject().put("assetViews", viewHolder.m94900t()).put("adViewClickCommand", m97004d());
        String str = this.id;
        Intrinsics.m151743i(params, "params");
        this.controllerManager.mo97946a(new InterfaceC14040f.MessageToController(str, a.REGISTER, params), (InterfaceC14047l.a) null);
    }

    @Override // com.json.InterfaceC13842nl
    /* JADX INFO: renamed from: a */
    public void mo97012a(@Nullable InterfaceC13842nl.a aVar) {
        this.listener = aVar;
    }

    @Override // com.json.InterfaceC13842nl
    /* JADX INFO: renamed from: a */
    public void mo97013a(@NotNull JSONObject clickParams) {
        Intrinsics.m151744j(clickParams, "clickParams");
        this.controllerManager.mo97946a(new InterfaceC14040f.MessageToController(this.id, a.CLICK, clickParams), new InterfaceC14047l.a() { // from class: com.ironsource.cy
            @Override // com.json.sdk.controller.InterfaceC14047l.a
            /* JADX INFO: renamed from: a */
            public final void mo94145a(InterfaceC14040f.CallbackToNative callbackToNative) {
                C13805ml.m96997a(this.f99796a, callbackToNative);
            }
        });
    }

    @Override // com.json.InterfaceC13842nl
    /* JADX INFO: renamed from: b */
    public void mo97014b() {
        this.controllerManager.mo97946a(new InterfaceC14040f.MessageToController(this.id, a.PRIVACY_CLICK, new JSONObject()), (InterfaceC14047l.a) null);
    }

    @Override // com.json.InterfaceC13842nl
    public void destroy() {
        this.controllerManager.mo97946a(new InterfaceC14040f.MessageToController(this.id, a.DESTROY, new JSONObject()), (InterfaceC14047l.a) null);
    }
}
