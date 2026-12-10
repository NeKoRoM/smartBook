package com.json;

import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.gg, reason: from toString */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\t\u000bB_\u0012\u0006\u0010\u0012\u001a\u00020\b\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b5\u00106J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u000f\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\t\u001a\u00020\bHÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\u0011\u001a\u00020\nHÆ\u0003Je\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0019\u001a\u00020\nHÆ\u0001J\t\u0010\u001b\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001cHÖ\u0001J\u0013\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0012\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b\t\u0010$R$\u0010\u0013\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010%\u001a\u0004\b&\u0010'\"\u0004\b\u0010\u0010(R$\u0010\u0014\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010%\u001a\u0004\b)\u0010'\"\u0004\b\t\u0010(R$\u0010\u0015\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010%\u001a\u0004\b*\u0010'\"\u0004\b\r\u0010(R$\u0010\u0016\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010%\u001a\u0004\b+\u0010'\"\u0004\b\u000b\u0010(R$\u0010\u0017\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010%\u001a\u0004\b,\u0010'\"\u0004\b\u000e\u0010(R$\u0010\u0018\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010%\u001a\u0004\b-\u0010'\"\u0004\b\f\u0010(R\"\u0010\u0019\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010%\u001a\u0004\b.\u0010'\"\u0004\b\u000f\u0010(R$\u00104\u001a\u0004\u0018\u00010/8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b)\u00100\u001a\u0004\b1\u00102\"\u0004\b\t\u00103¨\u00067"}, m150671d2 = {"Lcom/ironsource/gg;", "", "", "r", "s", "Lorg/json/JSONObject;", "t", "()Lorg/json/JSONObject;", "Lcom/ironsource/cg;", "a", "Landroid/view/View;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "f", "g", "h", "containerView", "titleView", "advertiserView", "iconView", "bodyView", "mediaView", "ctaView", "privacyIconView", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/ironsource/cg;", CampaignEx.JSON_KEY_AD_K, "()Lcom/ironsource/cg;", "(Lcom/ironsource/cg;)V", "Landroid/view/View;", CampaignEx.JSON_KEY_AD_Q, "()Landroid/view/View;", "(Landroid/view/View;)V", "i", "m", "j", "o", "l", TtmlNode.TAG_P, "Lcom/ironsource/gg$a;", "Lcom/ironsource/gg$a;", C13832nb.f102296q, "()Lcom/ironsource/gg$a;", "(Lcom/ironsource/gg$a;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lcom/ironsource/cg;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class ISNNativeAdViewHolder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private C13360cg containerView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    private View titleView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    private View advertiserView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    private View iconView;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    private View bodyView;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    private View mediaView;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    private View ctaView;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    private View privacyIconView;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    private a listener;

    /* JADX INFO: renamed from: com.ironsource.gg$a */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/gg$a;", "", "Lcom/ironsource/gg$b;", "viewName", "", "a", "Lcom/ironsource/fu;", "viewVisibilityParams", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo93714a(@NotNull ViewVisibilityParams viewVisibilityParams);

        /* JADX INFO: renamed from: a */
        void mo93715a(@NotNull b viewName);
    }

    /* JADX INFO: renamed from: com.ironsource.gg$b */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0005j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/ironsource/gg$b;", "", "", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "f", "g", "h", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public enum b {
        Title("title"),
        Advertiser(C14170v8.h.f104136F0),
        Body("body"),
        Cta(C14170v8.h.f104138G0),
        Icon("icon"),
        Container("container"),
        PrivacyIcon(C14170v8.h.f104144J0);


        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final String value;

        b(String str) {
            this.value = str;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.gg$c */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, m150671d2 = {"com/ironsource/gg$c", "Lcom/ironsource/cg$a;", "Lcom/ironsource/fu;", "viewVisibilityParams", "", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class c implements C13360cg.a {
        c() {
        }

        @Override // com.json.C13360cg.a
        /* JADX INFO: renamed from: a */
        public void mo93963a(@NotNull ViewVisibilityParams viewVisibilityParams) {
            Intrinsics.m151744j(viewVisibilityParams, "viewVisibilityParams");
            a listener = ISNNativeAdViewHolder.this.getListener();
            if (listener != null) {
                listener.mo93714a(viewVisibilityParams);
            }
        }
    }

    public ISNNativeAdViewHolder(@NotNull C13360cg containerView, @Nullable View view, @Nullable View view2, @Nullable View view3, @Nullable View view4, @Nullable View view5, @Nullable View view6, @NotNull View privacyIconView) {
        Intrinsics.m151744j(containerView, "containerView");
        Intrinsics.m151744j(privacyIconView, "privacyIconView");
        this.containerView = containerView;
        this.titleView = view;
        this.advertiserView = view2;
        this.iconView = view3;
        this.bodyView = view4;
        this.mediaView = view5;
        this.ctaView = view6;
        this.privacyIconView = privacyIconView;
        m94871r();
        m94872s();
    }

    public /* synthetic */ ISNNativeAdViewHolder(C13360cg c13360cg, View view, View view2, View view3, View view4, View view5, View view6, View view7, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(c13360cg, (i3 & 2) != 0 ? null : view, (i3 & 4) != 0 ? null : view2, (i3 & 8) != 0 ? null : view3, (i3 & 16) != 0 ? null : view4, (i3 & 32) != 0 ? null : view5, (i3 & 64) != 0 ? null : view6, view7);
    }

    /* JADX INFO: renamed from: a */
    private static final void m94868a(final ISNNativeAdViewHolder iSNNativeAdViewHolder, View view, final b bVar) {
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.ironsource.kw
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ISNNativeAdViewHolder.m94869a(this.f101018b, bVar, view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m94869a(ISNNativeAdViewHolder this$0, b viewName, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(viewName, "$viewName");
        a aVar = this$0.listener;
        if (aVar != null) {
            aVar.mo93715a(viewName);
        }
    }

    /* JADX INFO: renamed from: r */
    private final void m94871r() {
        m94868a(this, this.titleView, b.Title);
        m94868a(this, this.advertiserView, b.Advertiser);
        m94868a(this, this.bodyView, b.Body);
        m94868a(this, this.ctaView, b.Cta);
        m94868a(this, this.iconView, b.Icon);
        m94868a(this, this.containerView, b.Container);
        m94868a(this, this.privacyIconView, b.PrivacyIcon);
    }

    /* JADX INFO: renamed from: s */
    private final void m94872s() {
        this.containerView.setListener$mediationsdk_release(new c());
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final C13360cg getContainerView() {
        return this.containerView;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ISNNativeAdViewHolder m94874a(@NotNull C13360cg containerView, @Nullable View titleView, @Nullable View advertiserView, @Nullable View iconView, @Nullable View bodyView, @Nullable View mediaView, @Nullable View ctaView, @NotNull View privacyIconView) {
        Intrinsics.m151744j(containerView, "containerView");
        Intrinsics.m151744j(privacyIconView, "privacyIconView");
        return new ISNNativeAdViewHolder(containerView, titleView, advertiserView, iconView, bodyView, mediaView, ctaView, privacyIconView);
    }

    /* JADX INFO: renamed from: a */
    public final void m94875a(@Nullable View view) {
        this.advertiserView = view;
    }

    /* JADX INFO: renamed from: a */
    public final void m94876a(@NotNull C13360cg c13360cg) {
        Intrinsics.m151744j(c13360cg, "<set-?>");
        this.containerView = c13360cg;
    }

    /* JADX INFO: renamed from: a */
    public final void m94877a(@Nullable a aVar) {
        this.listener = aVar;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final View getTitleView() {
        return this.titleView;
    }

    /* JADX INFO: renamed from: b */
    public final void m94879b(@Nullable View view) {
        this.bodyView = view;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final View getAdvertiserView() {
        return this.advertiserView;
    }

    /* JADX INFO: renamed from: c */
    public final void m94881c(@Nullable View view) {
        this.ctaView = view;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final View getIconView() {
        return this.iconView;
    }

    /* JADX INFO: renamed from: d */
    public final void m94883d(@Nullable View view) {
        this.iconView = view;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final View getBodyView() {
        return this.bodyView;
    }

    /* JADX INFO: renamed from: e */
    public final void m94885e(@Nullable View view) {
        this.mediaView = view;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ISNNativeAdViewHolder)) {
            return false;
        }
        ISNNativeAdViewHolder iSNNativeAdViewHolder = (ISNNativeAdViewHolder) other;
        return Intrinsics.m151739e(this.containerView, iSNNativeAdViewHolder.containerView) && Intrinsics.m151739e(this.titleView, iSNNativeAdViewHolder.titleView) && Intrinsics.m151739e(this.advertiserView, iSNNativeAdViewHolder.advertiserView) && Intrinsics.m151739e(this.iconView, iSNNativeAdViewHolder.iconView) && Intrinsics.m151739e(this.bodyView, iSNNativeAdViewHolder.bodyView) && Intrinsics.m151739e(this.mediaView, iSNNativeAdViewHolder.mediaView) && Intrinsics.m151739e(this.ctaView, iSNNativeAdViewHolder.ctaView) && Intrinsics.m151739e(this.privacyIconView, iSNNativeAdViewHolder.privacyIconView);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final View getMediaView() {
        return this.mediaView;
    }

    /* JADX INFO: renamed from: f */
    public final void m94887f(@NotNull View view) {
        Intrinsics.m151744j(view, "<set-?>");
        this.privacyIconView = view;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final View getCtaView() {
        return this.ctaView;
    }

    /* JADX INFO: renamed from: g */
    public final void m94889g(@Nullable View view) {
        this.titleView = view;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final View getPrivacyIconView() {
        return this.privacyIconView;
    }

    public int hashCode() {
        int iHashCode = this.containerView.hashCode() * 31;
        View view = this.titleView;
        int iHashCode2 = (iHashCode + (view == null ? 0 : view.hashCode())) * 31;
        View view2 = this.advertiserView;
        int iHashCode3 = (iHashCode2 + (view2 == null ? 0 : view2.hashCode())) * 31;
        View view3 = this.iconView;
        int iHashCode4 = (iHashCode3 + (view3 == null ? 0 : view3.hashCode())) * 31;
        View view4 = this.bodyView;
        int iHashCode5 = (iHashCode4 + (view4 == null ? 0 : view4.hashCode())) * 31;
        View view5 = this.mediaView;
        int iHashCode6 = (iHashCode5 + (view5 == null ? 0 : view5.hashCode())) * 31;
        View view6 = this.ctaView;
        return ((iHashCode6 + (view6 != null ? view6.hashCode() : 0)) * 31) + this.privacyIconView.hashCode();
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public final View m94891i() {
        return this.advertiserView;
    }

    @Nullable
    /* JADX INFO: renamed from: j */
    public final View m94892j() {
        return this.bodyView;
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public final C13360cg m94893k() {
        return this.containerView;
    }

    @Nullable
    /* JADX INFO: renamed from: l */
    public final View m94894l() {
        return this.ctaView;
    }

    @Nullable
    /* JADX INFO: renamed from: m */
    public final View m94895m() {
        return this.iconView;
    }

    @Nullable
    /* JADX INFO: renamed from: n, reason: from getter */
    public final a getListener() {
        return this.listener;
    }

    @Nullable
    /* JADX INFO: renamed from: o */
    public final View m94897o() {
        return this.mediaView;
    }

    @NotNull
    /* JADX INFO: renamed from: p */
    public final View m94898p() {
        return this.privacyIconView;
    }

    @Nullable
    /* JADX INFO: renamed from: q */
    public final View m94899q() {
        return this.titleView;
    }

    @NotNull
    /* JADX INFO: renamed from: t */
    public final JSONObject m94900t() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("title", this.titleView != null).put(C14170v8.h.f104136F0, this.advertiserView != null).put("body", this.bodyView != null).put(C14170v8.h.f104138G0, this.ctaView != null).put(C14170v8.h.f104142I0, this.mediaView != null).put("icon", this.iconView != null);
        Intrinsics.m151743i(jSONObjectPut, "JSONObject()\n        .pu…\"icon\", iconView != null)");
        return jSONObjectPut;
    }

    @NotNull
    public String toString() {
        return "ISNNativeAdViewHolder(containerView=" + this.containerView + ", titleView=" + this.titleView + ", advertiserView=" + this.advertiserView + ", iconView=" + this.iconView + ", bodyView=" + this.bodyView + ", mediaView=" + this.mediaView + ", ctaView=" + this.ctaView + ", privacyIconView=" + this.privacyIconView + ')';
    }
}
