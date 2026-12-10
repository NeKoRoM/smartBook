package com.json;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.sdk.IronSourceNetwork;
import com.json.sdk.controller.C14038e;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.bg */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t*\u0002\u0006\t\u0018\u0000 42\u00020\u0001:\u0001\u0011B#\b\u0000\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0015\u0012\u0006\u0010\u001b\u001a\u00020\u0018\u0012\u0006\u0010\u001e\u001a\u00020\u001c¢\u0006\u0004\b2\u00103J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0016R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR(\u0010$\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u001f8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0019\u0010#R(\u0010'\u001a\u0004\u0018\u00010\u00152\b\u0010 \u001a\u0004\u0018\u00010\u00158\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b%\u0010&R(\u0010)\u001a\u0004\u0018\u00010\u00152\b\u0010 \u001a\u0004\u0018\u00010\u00158\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b(\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010*R$\u00100\u001a\u0004\u0018\u00010,8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b(\u0010-\u001a\u0004\b\u0011\u0010.\"\u0004\b\u0011\u0010/R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u00101¨\u00065"}, m150671d2 = {"Lcom/ironsource/bg;", "Lcom/ironsource/fg;", "Lcom/ironsource/sf;", "c", "", "i", "com/ironsource/bg$b", "e", "()Lcom/ironsource/bg$b;", "com/ironsource/bg$c", "f", "()Lcom/ironsource/bg$c;", "Landroid/app/Activity;", "activity", "Lorg/json/JSONObject;", "loadParams", "", "a", "Lcom/ironsource/gg;", "viewHolder", "destroy", "", "Ljava/lang/String;", "id", "Lcom/ironsource/nl;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/nl;", "controller", "Lcom/ironsource/tf;", "Lcom/ironsource/tf;", "eventTracker", "Lcom/ironsource/dg;", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/dg;", "()Lcom/ironsource/dg;", "adData", "g", "()Ljava/lang/String;", "demandSourceName", "h", "isBidding", "Ljava/lang/Long;", "startTime", "Lcom/ironsource/fg$a;", "Lcom/ironsource/fg$a;", "()Lcom/ironsource/fg$a;", "(Lcom/ironsource/fg$a;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/ironsource/gg;", "<init>", "(Ljava/lang/String;Lcom/ironsource/nl;Lcom/ironsource/tf;)V", "j", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13324bg implements InterfaceC13478fg {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13842nl controller;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC14103tf eventTracker;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private ISNNativeAdData adData;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private String demandSourceName;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    private String isBidding;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private Long startTime;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    private InterfaceC13478fg.a listener;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    private ISNNativeAdViewHolder viewHolder;

    /* JADX INFO: renamed from: com.ironsource.bg$a, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\u0006"}, m150671d2 = {"Lcom/ironsource/bg$a;", "", "Lcom/ironsource/bg;", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public final C13324bg m93709a() {
            String string = UUID.randomUUID().toString();
            Intrinsics.m151743i(string, "randomUUID().toString()");
            C14038e controllerManager = IronSourceNetwork.getControllerManager();
            Intrinsics.m151743i(controllerManager, "controllerManager");
            return new C13324bg(string, new C13805ml(string, controllerManager, null, null, 12, null), new C14140uf());
        }
    }

    /* JADX INFO: renamed from: com.ironsource.bg$b */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\t"}, m150671d2 = {"com/ironsource/bg$b", "Lcom/ironsource/nl$a;", "Lcom/ironsource/dg;", "adData", "", "a", "", "reason", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b implements InterfaceC13842nl.a {
        b() {
        }

        @Override // com.json.InterfaceC13842nl.a
        /* JADX INFO: renamed from: a */
        public void mo93710a() {
            InterfaceC13478fg.a listener = C13324bg.this.getListener();
            if (listener != null) {
                listener.onNativeAdShown();
            }
        }

        @Override // com.json.InterfaceC13842nl.a
        /* JADX INFO: renamed from: a */
        public void mo93711a(@NotNull ISNNativeAdData adData) {
            Intrinsics.m151744j(adData, "adData");
            C13324bg.this.adData = adData;
            InterfaceC14103tf interfaceC14103tf = C13324bg.this.eventTracker;
            C14187vp.a loadAdSuccess = C14187vp.f104355l;
            Intrinsics.m151743i(loadAdSuccess, "loadAdSuccess");
            HashMap<String, Object> mapM98234a = C13324bg.this.m93696c().m98234a();
            Intrinsics.m151743i(mapM98234a, "baseEventParams().data");
            interfaceC14103tf.mo98382a(loadAdSuccess, mapM98234a);
            InterfaceC13478fg.a listener = C13324bg.this.getListener();
            if (listener != null) {
                listener.onNativeAdLoadSuccess(adData);
            }
        }

        @Override // com.json.InterfaceC13842nl.a
        /* JADX INFO: renamed from: a */
        public void mo93712a(@NotNull String reason) {
            Intrinsics.m151744j(reason, "reason");
            C14066sf c14066sfM98233a = C13324bg.this.m93696c().m98233a(C13832nb.f102259A, reason);
            InterfaceC14103tf interfaceC14103tf = C13324bg.this.eventTracker;
            C14187vp.a loadAdFailed = C14187vp.f104350g;
            Intrinsics.m151743i(loadAdFailed, "loadAdFailed");
            HashMap<String, Object> mapM98234a = c14066sfM98233a.m98234a();
            Intrinsics.m151743i(mapM98234a, "eventParams.data");
            interfaceC14103tf.mo98382a(loadAdFailed, mapM98234a);
            InterfaceC13478fg.a listener = C13324bg.this.getListener();
            if (listener != null) {
                listener.onNativeAdLoadFailed(reason);
            }
        }

        @Override // com.json.InterfaceC13842nl.a
        /* JADX INFO: renamed from: b */
        public void mo93713b() {
            InterfaceC13478fg.a listener = C13324bg.this.getListener();
            if (listener != null) {
                listener.onNativeAdClicked();
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.bg$c */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\b"}, m150671d2 = {"com/ironsource/bg$c", "Lcom/ironsource/gg$a;", "Lcom/ironsource/gg$b;", "viewName", "", "a", "Lcom/ironsource/fu;", "viewVisibilityParams", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class c implements ISNNativeAdViewHolder.a {

        /* JADX INFO: renamed from: com.ironsource.bg$c$a */
        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f99405a;

            static {
                int[] iArr = new int[ISNNativeAdViewHolder.b.values().length];
                try {
                    iArr[ISNNativeAdViewHolder.b.PrivacyIcon.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f99405a = iArr;
            }
        }

        c() {
        }

        @Override // com.json.ISNNativeAdViewHolder.a
        /* JADX INFO: renamed from: a */
        public void mo93714a(@NotNull ViewVisibilityParams viewVisibilityParams) {
            Intrinsics.m151744j(viewVisibilityParams, "viewVisibilityParams");
            C13324bg.this.controller.mo97010a(viewVisibilityParams);
        }

        @Override // com.json.ISNNativeAdViewHolder.a
        /* JADX INFO: renamed from: a */
        public void mo93715a(@NotNull ISNNativeAdViewHolder.b viewName) throws JSONException {
            Intrinsics.m151744j(viewName, "viewName");
            if (a.f99405a[viewName.ordinal()] == 1) {
                C13324bg.this.controller.mo97014b();
                return;
            }
            JSONObject clickParams = new JSONObject().put("viewName", viewName.getValue());
            InterfaceC13842nl interfaceC13842nl = C13324bg.this.controller;
            Intrinsics.m151743i(clickParams, "clickParams");
            interfaceC13842nl.mo97013a(clickParams);
        }
    }

    public C13324bg(@NotNull String id, @NotNull InterfaceC13842nl controller, @NotNull InterfaceC14103tf eventTracker) {
        Intrinsics.m151744j(id, "id");
        Intrinsics.m151744j(controller, "controller");
        Intrinsics.m151744j(eventTracker, "eventTracker");
        this.id = id;
        this.controller = controller;
        this.eventTracker = eventTracker;
        controller.mo97012a(m93699e());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C13324bg(String str, InterfaceC13842nl interfaceC13842nl, InterfaceC14103tf interfaceC14103tf, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 1) != 0) {
            str = UUID.randomUUID().toString();
            Intrinsics.m151743i(str, "randomUUID().toString()");
        }
        this(str, interfaceC13842nl, interfaceC14103tf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final C14066sf m93696c() {
        C14066sf c14066sfM98233a = new C14066sf().m98233a(C13832nb.f102303x, this.isBidding).m98233a(C13832nb.f102301v, this.demandSourceName).m98233a(C13832nb.f102302w, C13947qf.e.NativeAd.toString()).m98233a(C13832nb.f102267I, Long.valueOf(m93701i()));
        Intrinsics.m151743i(c14066sfM98233a, "ISNEventParams()\n       …CUSTOM_C, loadDuration())");
        return c14066sfM98233a;
    }

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: d */
    public static final C13324bg m93698d() {
        return INSTANCE.m93709a();
    }

    /* JADX INFO: renamed from: e */
    private final b m93699e() {
        return new b();
    }

    /* JADX INFO: renamed from: f */
    private final c m93700f() {
        return new c();
    }

    /* JADX INFO: renamed from: i */
    private final long m93701i() {
        Long l2 = this.startTime;
        if (l2 == null) {
            return -1L;
        }
        return Calendar.getInstance().getTimeInMillis() - l2.longValue();
    }

    @Override // com.json.InterfaceC13478fg
    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public InterfaceC13478fg.a getListener() {
        return this.listener;
    }

    @Override // com.json.InterfaceC13478fg
    /* JADX INFO: renamed from: a */
    public void mo93703a(@NotNull Activity activity, @NotNull JSONObject loadParams) throws JSONException {
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(loadParams, "loadParams");
        this.startTime = Long.valueOf(Calendar.getInstance().getTimeInMillis());
        this.demandSourceName = loadParams.optString("demandSourceName");
        this.isBidding = loadParams.optString("inAppBidding");
        InterfaceC14103tf interfaceC14103tf = this.eventTracker;
        C14187vp.a loadAd = C14187vp.f104349f;
        Intrinsics.m151743i(loadAd, "loadAd");
        HashMap<String, Object> mapM98234a = m93696c().m98234a();
        Intrinsics.m151743i(mapM98234a, "baseEventParams().data");
        interfaceC14103tf.mo98382a(loadAd, mapM98234a);
        JSONObject jSONObject = new JSONObject(loadParams.toString());
        jSONObject.put(C14170v8.h.f104211y0, String.valueOf(this.startTime));
        this.controller.mo97009a(activity, jSONObject);
    }

    @Override // com.json.InterfaceC13478fg
    /* JADX INFO: renamed from: a */
    public void mo93704a(@Nullable InterfaceC13478fg.a aVar) {
        this.listener = aVar;
    }

    @Override // com.json.InterfaceC13478fg
    /* JADX INFO: renamed from: a */
    public void mo93705a(@NotNull ISNNativeAdViewHolder viewHolder) {
        Intrinsics.m151744j(viewHolder, "viewHolder");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap<String, Object> mapM98234a = m93696c().m98234a();
        Intrinsics.m151743i(mapM98234a, "baseEventParams().data");
        linkedHashMap.putAll(mapM98234a);
        String string = viewHolder.m94900t().toString();
        Intrinsics.m151743i(string, "viewHolder.viewsStatus().toString()");
        linkedHashMap.put(C13832nb.f102304y, string);
        InterfaceC14103tf interfaceC14103tf = this.eventTracker;
        C14187vp.a registerAd = C14187vp.f104357n;
        Intrinsics.m151743i(registerAd, "registerAd");
        interfaceC14103tf.mo98382a(registerAd, linkedHashMap);
        this.viewHolder = viewHolder;
        viewHolder.m94877a(m93700f());
        this.controller.mo97011a(viewHolder);
    }

    @Override // com.json.InterfaceC13478fg
    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public ISNNativeAdData getAdData() {
        return this.adData;
    }

    @Override // com.json.InterfaceC13478fg
    public void destroy() {
        ISNNativeAdViewHolder c13515gg = this.viewHolder;
        if (c13515gg != null) {
            c13515gg.m94877a((ISNNativeAdViewHolder.a) null);
        }
        this.controller.destroy();
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getDemandSourceName() {
        return this.demandSourceName;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getIsBidding() {
        return this.isBidding;
    }
}
