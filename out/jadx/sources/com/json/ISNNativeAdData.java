package com.json;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.dg, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0003\u0004BK\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b)\u0010*J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\f\u001a\u00020\u000bHÆ\u0003J[\u0010\u0003\u001a\u00020\u00002\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0013\u001a\u00020\u000bHÆ\u0001J\t\u0010\u0014\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0015HÖ\u0001J\u0013\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001f\u0010\u001cR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0013\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010&\u001a\u0004\b'\u0010(¨\u0006+"}, m150671d2 = {"Lcom/ironsource/dg;", "", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/graphics/drawable/Drawable;", "e", "Landroid/webkit/WebView;", "f", "Landroid/view/View;", "g", "title", C14170v8.h.f104136F0, "body", C14170v8.h.f104138G0, "icon", "mediaView", C14170v8.h.f104144J0, "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", C13832nb.f102296q, "()Ljava/lang/String;", "h", "i", "j", "Landroid/graphics/drawable/Drawable;", CampaignEx.JSON_KEY_AD_K, "()Landroid/graphics/drawable/Drawable;", "Landroid/webkit/WebView;", "l", "()Landroid/webkit/WebView;", "Landroid/view/View;", "m", "()Landroid/view/View;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Landroid/webkit/WebView;Landroid/view/View;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class ISNNativeAdData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    private final String title;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    private final String advertiser;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    private final String body;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    private final String cta;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    private final Drawable icon;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    private final WebView mediaView;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    private final View privacyIcon;

    /* JADX INFO: renamed from: com.ironsource.dg$a */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0012\u001a\u00020\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\n\u0010\u0007J\u0016\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0014\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0018"}, m150671d2 = {"Lcom/ironsource/dg$a;", "", "", "adViewId", "Lkotlin/Result;", "Landroid/webkit/WebView;", "a", "(Ljava/lang/String;)Lkotlin/Result;", "iconUrl", "Landroid/graphics/drawable/Drawable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/content/Context;", "activityContext", "Lorg/json/JSONObject;", "json", "Lcom/ironsource/dg$b;", "Lcom/ironsource/sg;", "Lcom/ironsource/sg;", "imageLoader", "Lcom/ironsource/u2;", "Lcom/ironsource/u2;", "adViewManagement", "<init>", "(Lcom/ironsource/sg;Lcom/ironsource/u2;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final InterfaceC14067sg imageLoader;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final InterfaceC14127u2 adViewManagement;

        public a(@NotNull InterfaceC14067sg imageLoader, @NotNull InterfaceC14127u2 adViewManagement) {
            Intrinsics.m151744j(imageLoader, "imageLoader");
            Intrinsics.m151744j(adViewManagement, "adViewManagement");
            this.imageLoader = imageLoader;
            this.adViewManagement = adViewManagement;
        }

        /* JADX INFO: renamed from: a */
        private final Result<WebView> m94242a(String adViewId) {
            Object objM150685b;
            if (adViewId == null) {
                return null;
            }
            InterfaceC13552hg interfaceC13552hgMo97429a = this.adViewManagement.mo97429a(adViewId);
            WebView presentingView = interfaceC13552hgMo97429a != null ? interfaceC13552hgMo97429a.getPresentingView() : null;
            if (presentingView == null) {
                Result.Companion companion = Result.INSTANCE;
                objM150685b = Result.m150685b(ResultKt.m150694a(new Exception("missing adview for id: '" + adViewId + '\'')));
            } else {
                objM150685b = Result.m150685b(presentingView);
            }
            return Result.m150684a(objM150685b);
        }

        /* JADX INFO: renamed from: b */
        private final Result<Drawable> m94243b(String iconUrl) {
            if (iconUrl == null) {
                return null;
            }
            return Result.m150684a(this.imageLoader.mo97739a(iconUrl));
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final b m94244a(@NotNull Context activityContext, @NotNull JSONObject json) {
            Intrinsics.m151744j(activityContext, "activityContext");
            Intrinsics.m151744j(json, "json");
            JSONObject jSONObjectOptJSONObject = json.optJSONObject("title");
            String strM94395b = jSONObjectOptJSONObject != null ? JSONObject.m94395b(jSONObjectOptJSONObject, "text") : null;
            JSONObject jSONObjectOptJSONObject2 = json.optJSONObject(C14170v8.h.f104136F0);
            String strM94395b2 = jSONObjectOptJSONObject2 != null ? JSONObject.m94395b(jSONObjectOptJSONObject2, "text") : null;
            JSONObject jSONObjectOptJSONObject3 = json.optJSONObject("body");
            String strM94395b3 = jSONObjectOptJSONObject3 != null ? JSONObject.m94395b(jSONObjectOptJSONObject3, "text") : null;
            JSONObject jSONObjectOptJSONObject4 = json.optJSONObject(C14170v8.h.f104138G0);
            String strM94395b4 = jSONObjectOptJSONObject4 != null ? JSONObject.m94395b(jSONObjectOptJSONObject4, "text") : null;
            JSONObject jSONObjectOptJSONObject5 = json.optJSONObject("icon");
            String strM94395b5 = jSONObjectOptJSONObject5 != null ? JSONObject.m94395b(jSONObjectOptJSONObject5, "url") : null;
            JSONObject jSONObjectOptJSONObject6 = json.optJSONObject(C14170v8.h.f104142I0);
            String strM94395b6 = jSONObjectOptJSONObject6 != null ? JSONObject.m94395b(jSONObjectOptJSONObject6, "adViewId") : null;
            JSONObject jSONObjectOptJSONObject7 = json.optJSONObject(C14170v8.h.f104144J0);
            return new b(new b.Data(strM94395b, strM94395b2, strM94395b3, strM94395b4, m94243b(strM94395b5), m94242a(strM94395b6), C13714lo.INSTANCE.m95960a(activityContext, jSONObjectOptJSONObject7 != null ? JSONObject.m94395b(jSONObjectOptJSONObject7, "url") : null, this.imageLoader)));
        }
    }

    /* JADX INFO: renamed from: com.ironsource.dg$b */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0005B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007¨\u0006\u000b"}, m150671d2 = {"Lcom/ironsource/dg$b;", "", "Lorg/json/JSONObject;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/dg$b$a;", "a", "Lcom/ironsource/dg$b$a;", "()Lcom/ironsource/dg$b$a;", "data", "<init>", "(Lcom/ironsource/dg$b$a;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    @SourceDebugExtension
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final Data data;

        /* JADX INFO: renamed from: com.ironsource.dg$b$a, reason: from toString */
        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001BZ\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\t\u0012\u0006\u0010\u0017\u001a\u00020\u000fø\u0001\u0002¢\u0006\u0004\b*\u0010+J\u0006\u0010\u0003\u001a\u00020\u0002J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0004HÆ\u0003J!\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\tHÆ\u0003ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u000e\u0010\fJ\t\u0010\u0010\u001a\u00020\u000fHÆ\u0003Jj\u0010\u0005\u001a\u00020\u00002\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\t2\b\b\u0002\u0010\u0017\u001a\u00020\u000fHÆ\u0001ø\u0001\u0002J\t\u0010\u0018\u001a\u00020\u0004HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0019HÖ\u0001J\u0013\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b!\u0010 R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\"\u0010 R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b#\u0010 R(\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006ø\u0001\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b%\u0010\fR(\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\t8\u0006ø\u0001\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u000e\u0010$\u001a\u0004\b&\u0010\fR\u0017\u0010\u0017\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010'\u001a\u0004\b(\u0010)\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006,"}, m150671d2 = {"Lcom/ironsource/dg$b$a;", "", "Lcom/ironsource/dg;", "h", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/Result;", "Landroid/graphics/drawable/Drawable;", "e", "()Lkotlin/Result;", "Landroid/webkit/WebView;", "f", "Landroid/view/View;", "g", "title", C14170v8.h.f104136F0, "body", C14170v8.h.f104138G0, "icon", C14170v8.h.f104142I0, C14170v8.h.f104144J0, "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "o", "()Ljava/lang/String;", "i", "j", CampaignEx.JSON_KEY_AD_K, "Lkotlin/Result;", "l", "m", "Landroid/view/View;", C13832nb.f102296q, "()Landroid/view/View;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/Result;Lkotlin/Result;Landroid/view/View;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
        public static final /* data */ class Data {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @Nullable
            private final String title;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @Nullable
            private final String advertiser;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            @Nullable
            private final String body;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            @Nullable
            private final String cta;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
            @Nullable
            private final Result<Drawable> icon;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
            @Nullable
            private final Result<WebView> media;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
            @NotNull
            private final View privacyIcon;

            /* JADX WARN: Multi-variable type inference failed */
            public Data(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Result<? extends Drawable> result, @Nullable Result<? extends WebView> result2, @NotNull View privacyIcon) {
                Intrinsics.m151744j(privacyIcon, "privacyIcon");
                this.title = str;
                this.advertiser = str2;
                this.body = str3;
                this.cta = str4;
                this.icon = result;
                this.media = result2;
                this.privacyIcon = privacyIcon;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: a */
            public static /* synthetic */ Data m94249a(Data data, String str, String str2, String str3, String str4, Result result, Result result2, View view, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = data.title;
                }
                if ((i3 & 2) != 0) {
                    str2 = data.advertiser;
                }
                String str5 = str2;
                if ((i3 & 4) != 0) {
                    str3 = data.body;
                }
                String str6 = str3;
                if ((i3 & 8) != 0) {
                    str4 = data.cta;
                }
                String str7 = str4;
                if ((i3 & 16) != 0) {
                    result = data.icon;
                }
                Result result3 = result;
                if ((i3 & 32) != 0) {
                    result2 = data.media;
                }
                Result result4 = result2;
                if ((i3 & 64) != 0) {
                    view = data.privacyIcon;
                }
                return data.m94250a(str, str5, str6, str7, result3, result4, view);
            }

            @NotNull
            /* JADX INFO: renamed from: a */
            public final Data m94250a(@Nullable String title, @Nullable String advertiser, @Nullable String body, @Nullable String cta, @Nullable Result<? extends Drawable> icon, @Nullable Result<? extends WebView> media, @NotNull View privacyIcon) {
                Intrinsics.m151744j(privacyIcon, "privacyIcon");
                return new Data(title, advertiser, body, cta, icon, media, privacyIcon);
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            @Nullable
            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getAdvertiser() {
                return this.advertiser;
            }

            @Nullable
            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getBody() {
                return this.body;
            }

            @Nullable
            /* JADX INFO: renamed from: d, reason: from getter */
            public final String getCta() {
                return this.cta;
            }

            @Nullable
            /* JADX INFO: renamed from: e */
            public final Result<Drawable> m94255e() {
                return this.icon;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Data)) {
                    return false;
                }
                Data data = (Data) other;
                return Intrinsics.m151739e(this.title, data.title) && Intrinsics.m151739e(this.advertiser, data.advertiser) && Intrinsics.m151739e(this.body, data.body) && Intrinsics.m151739e(this.cta, data.cta) && Intrinsics.m151739e(this.icon, data.icon) && Intrinsics.m151739e(this.media, data.media) && Intrinsics.m151739e(this.privacyIcon, data.privacyIcon);
            }

            @Nullable
            /* JADX INFO: renamed from: f */
            public final Result<WebView> m94256f() {
                return this.media;
            }

            @NotNull
            /* JADX INFO: renamed from: g, reason: from getter */
            public final View getPrivacyIcon() {
                return this.privacyIcon;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r7v0, types: [android.webkit.WebView] */
            @NotNull
            /* JADX INFO: renamed from: h */
            public final ISNNativeAdData m94258h() {
                Drawable drawable;
                String str = this.title;
                String str2 = this.advertiser;
                String str3 = this.body;
                String str4 = this.cta;
                Result<Drawable> result = this.icon;
                Object obj = null;
                if (result != null) {
                    Object value = result.getValue();
                    if (Result.m150690g(value)) {
                        value = null;
                    }
                    drawable = (Drawable) value;
                } else {
                    drawable = null;
                }
                Result<WebView> result2 = this.media;
                if (result2 != null) {
                    Object value2 = result2.getValue();
                    obj = (WebView) (Result.m150690g(value2) ? null : value2);
                }
                return new ISNNativeAdData(str, str2, str3, str4, drawable, obj, this.privacyIcon);
            }

            public int hashCode() {
                String str = this.title;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.advertiser;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.body;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.cta;
                int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                Result<Drawable> result = this.icon;
                int iM150689f = (iHashCode4 + (result == null ? 0 : Result.m150689f(result.getValue()))) * 31;
                Result<WebView> result2 = this.media;
                return ((iM150689f + (result2 != null ? Result.m150689f(result2.getValue()) : 0)) * 31) + this.privacyIcon.hashCode();
            }

            @Nullable
            /* JADX INFO: renamed from: i */
            public final String m94259i() {
                return this.advertiser;
            }

            @Nullable
            /* JADX INFO: renamed from: j */
            public final String m94260j() {
                return this.body;
            }

            @Nullable
            /* JADX INFO: renamed from: k */
            public final String m94261k() {
                return this.cta;
            }

            @Nullable
            /* JADX INFO: renamed from: l */
            public final Result<Drawable> m94262l() {
                return this.icon;
            }

            @Nullable
            /* JADX INFO: renamed from: m */
            public final Result<WebView> m94263m() {
                return this.media;
            }

            @NotNull
            /* JADX INFO: renamed from: n */
            public final View m94264n() {
                return this.privacyIcon;
            }

            @Nullable
            /* JADX INFO: renamed from: o */
            public final String m94265o() {
                return this.title;
            }

            @NotNull
            public String toString() {
                return "Data(title=" + this.title + ", advertiser=" + this.advertiser + ", body=" + this.body + ", cta=" + this.cta + ", icon=" + this.icon + ", media=" + this.media + ", privacyIcon=" + this.privacyIcon + ')';
            }
        }

        public b(@NotNull Data data) {
            Intrinsics.m151744j(data, "data");
            this.data = data;
        }

        /* JADX INFO: renamed from: a */
        private static final void m94245a(JSONObject jSONObject, String str) throws JSONException {
            jSONObject.put(str, new JSONObject().put("success", true));
        }

        /* JADX INFO: renamed from: a */
        private static final <T> void m94246a(JSONObject jSONObject, String str, Object obj) throws JSONException {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", Result.m150691i(obj));
            Throwable thM150688e = Result.m150688e(obj);
            if (thM150688e != null) {
                String message = thM150688e.getMessage();
                if (message == null) {
                    message = "unknown reason";
                }
                jSONObject2.put("reason", message);
            }
            Unit unit = Unit.f175455a;
            jSONObject.put(str, jSONObject2);
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final Data getData() {
            return this.data;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final JSONObject m94248b() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            if (this.data.m94265o() != null) {
                m94245a(jSONObject, "title");
            }
            if (this.data.m94259i() != null) {
                m94245a(jSONObject, C14170v8.h.f104136F0);
            }
            if (this.data.m94260j() != null) {
                m94245a(jSONObject, "body");
            }
            if (this.data.m94261k() != null) {
                m94245a(jSONObject, C14170v8.h.f104138G0);
            }
            Result<Drawable> resultM94262l = this.data.m94262l();
            if (resultM94262l != null) {
                m94246a(jSONObject, "icon", resultM94262l.getValue());
            }
            Result<WebView> resultM94263m = this.data.m94263m();
            if (resultM94263m != null) {
                m94246a(jSONObject, C14170v8.h.f104142I0, resultM94263m.getValue());
            }
            return jSONObject;
        }
    }

    public ISNNativeAdData(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Drawable drawable, @Nullable WebView webView, @NotNull View privacyIcon) {
        Intrinsics.m151744j(privacyIcon, "privacyIcon");
        this.title = str;
        this.advertiser = str2;
        this.body = str3;
        this.cta = str4;
        this.icon = drawable;
        this.mediaView = webView;
        this.privacyIcon = privacyIcon;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ ISNNativeAdData m94226a(ISNNativeAdData iSNNativeAdData, String str, String str2, String str3, String str4, Drawable drawable, WebView webView, View view, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = iSNNativeAdData.title;
        }
        if ((i3 & 2) != 0) {
            str2 = iSNNativeAdData.advertiser;
        }
        String str5 = str2;
        if ((i3 & 4) != 0) {
            str3 = iSNNativeAdData.body;
        }
        String str6 = str3;
        if ((i3 & 8) != 0) {
            str4 = iSNNativeAdData.cta;
        }
        String str7 = str4;
        if ((i3 & 16) != 0) {
            drawable = iSNNativeAdData.icon;
        }
        Drawable drawable2 = drawable;
        if ((i3 & 32) != 0) {
            webView = iSNNativeAdData.mediaView;
        }
        WebView webView2 = webView;
        if ((i3 & 64) != 0) {
            view = iSNNativeAdData.privacyIcon;
        }
        return iSNNativeAdData.m94227a(str, str5, str6, str7, drawable2, webView2, view);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ISNNativeAdData m94227a(@Nullable String title, @Nullable String advertiser, @Nullable String body, @Nullable String cta, @Nullable Drawable icon, @Nullable WebView mediaView, @NotNull View privacyIcon) {
        Intrinsics.m151744j(privacyIcon, "privacyIcon");
        return new ISNNativeAdData(title, advertiser, body, cta, icon, mediaView, privacyIcon);
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAdvertiser() {
        return this.advertiser;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getCta() {
        return this.cta;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final Drawable getIcon() {
        return this.icon;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ISNNativeAdData)) {
            return false;
        }
        ISNNativeAdData iSNNativeAdData = (ISNNativeAdData) other;
        return Intrinsics.m151739e(this.title, iSNNativeAdData.title) && Intrinsics.m151739e(this.advertiser, iSNNativeAdData.advertiser) && Intrinsics.m151739e(this.body, iSNNativeAdData.body) && Intrinsics.m151739e(this.cta, iSNNativeAdData.cta) && Intrinsics.m151739e(this.icon, iSNNativeAdData.icon) && Intrinsics.m151739e(this.mediaView, iSNNativeAdData.mediaView) && Intrinsics.m151739e(this.privacyIcon, iSNNativeAdData.privacyIcon);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final WebView getMediaView() {
        return this.mediaView;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final View getPrivacyIcon() {
        return this.privacyIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: h */
    public final String m94235h() {
        return this.advertiser;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.advertiser;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.body;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.cta;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Drawable drawable = this.icon;
        int iHashCode5 = (iHashCode4 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        WebView webView = this.mediaView;
        return ((iHashCode5 + (webView != null ? webView.hashCode() : 0)) * 31) + this.privacyIcon.hashCode();
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public final String m94236i() {
        return this.body;
    }

    @Nullable
    /* JADX INFO: renamed from: j */
    public final String m94237j() {
        return this.cta;
    }

    @Nullable
    /* JADX INFO: renamed from: k */
    public final Drawable m94238k() {
        return this.icon;
    }

    @Nullable
    /* JADX INFO: renamed from: l */
    public final WebView m94239l() {
        return this.mediaView;
    }

    @NotNull
    /* JADX INFO: renamed from: m */
    public final View m94240m() {
        return this.privacyIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: n */
    public final String m94241n() {
        return this.title;
    }

    @NotNull
    public String toString() {
        return "ISNNativeAdData(title=" + this.title + ", advertiser=" + this.advertiser + ", body=" + this.body + ", cta=" + this.cta + ", icon=" + this.icon + ", mediaView=" + this.mediaView + ", privacyIcon=" + this.privacyIcon + ')';
    }
}
