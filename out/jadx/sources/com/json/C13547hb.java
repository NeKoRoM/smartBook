package com.json;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.hb */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0018\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001c\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u001a\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\u0006\u0010\n\u001a\u00020\u0004J\u0006\u0010\u000b\u001a\u00020\u0004J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\f\u001a\u00020\u0004J\u0006\u0010\r\u001a\u00020\u0004J\u0006\u0010\u000e\u001a\u00020\u0004J\u0006\u0010\u000f\u001a\u00020\u0004J\u0006\u0010\u0010\u001a\u00020\u0004J\u0006\u0010\u0011\u001a\u00020\u0004J\u0006\u0010\u0012\u001a\u00020\u0004J\u0006\u0010\u0013\u001a\u00020\u0004J\u0006\u0010\u0014\u001a\u00020\u0004J\u0006\u0010\u0015\u001a\u00020\u0004J\u0006\u0010\u0016\u001a\u00020\u0004J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004J\u0006\u0010\u0017\u001a\u00020\u0004J\u0006\u0010\u0018\u001a\u00020\u0004J\u0006\u0010\u0019\u001a\u00020\u0004J\u0006\u0010\u001a\u001a\u00020\u0004J\u0006\u0010\u001b\u001a\u00020\u0004J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u001c\u001a\u00020\u0004J\u0012\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\bJ\u0012\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\bJ\u0012\u0010\f\u001a\u00020\u00042\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\b¨\u0006 "}, m150671d2 = {"Lcom/ironsource/hb;", "", "Lcom/ironsource/df;", "errorCode", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "networkError", "a", "error", "", "description", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "f", "h", "i", "j", "g", CampaignEx.JSON_KEY_AD_K, "m", "l", "o", TtmlNode.TAG_P, C13832nb.f102296q, CampaignEx.JSON_KEY_AD_Q, "r", "s", "t", PglCryptUtils.KEY_MESSAGE, "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13547hb {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C13547hb f100549a = new C13547hb();

    private C13547hb() {
    }

    /* JADX INFO: renamed from: a */
    private final IronSourceError m95111a(EnumC13396df errorCode, IronSourceError networkError) {
        String message;
        if (networkError != null) {
            message = errorCode.getMessage() + " Underlying network error: '" + networkError.getErrorCode() + ':' + networkError.getErrorMessage() + '\'';
        } else {
            message = errorCode.getMessage();
        }
        return new IronSourceError(errorCode.getErrorCode(), message);
    }

    /* JADX INFO: renamed from: a */
    private final IronSourceError m95112a(EnumC13396df error, String description) {
        if (description == null || description.length() == 0) {
            description = error.getMessage();
        }
        return new IronSourceError(error.getErrorCode(), description);
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ IronSourceError m95113a(C13547hb c13547hb, EnumC13396df enumC13396df, IronSourceError ironSourceError, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            ironSourceError = null;
        }
        return c13547hb.m95111a(enumC13396df, ironSourceError);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ IronSourceError m95114a(C13547hb c13547hb, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = "";
        }
        return c13547hb.m95119a(str);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ IronSourceError m95115b(C13547hb c13547hb, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = "";
        }
        return c13547hb.m95122b(str);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ IronSourceError m95116c(C13547hb c13547hb, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = "";
        }
        return c13547hb.m95127d(str);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final IronSourceError m95117a() {
        return m95113a(this, EnumC13396df.ISErrorInitDecryptionFailure, null, 2, null);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final IronSourceError m95118a(@NotNull IronSourceError networkError) {
        Intrinsics.m151744j(networkError, "networkError");
        return m95111a(EnumC13396df.ISErrorInitNetworkFailed, networkError);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final IronSourceError m95119a(@Nullable String message) {
        return m95112a(EnumC13396df.ISErrorBannerLoadNoConfig, message);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final IronSourceError m95120b() {
        return m95113a(this, EnumC13396df.ISErrorInitHttpRequestFailed, null, 2, null);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final IronSourceError m95121b(@NotNull IronSourceError error) {
        Intrinsics.m151744j(error, "error");
        return m95111a(EnumC13396df.ISErrorLoadNetworkFailed, error);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final IronSourceError m95122b(@Nullable String message) {
        return m95112a(EnumC13396df.ISErrorInterstitialLoadNoConfig, message);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final IronSourceError m95123c() {
        return m95113a(this, EnumC13396df.ISErrorInitInvalidResponse, null, 2, null);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final IronSourceError m95124c(@NotNull IronSourceError networkError) {
        Intrinsics.m151744j(networkError, "networkError");
        return m95111a(EnumC13396df.ISErrorShowNetworkFailed, networkError);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final IronSourceError m95125c(@NotNull String description) {
        Intrinsics.m151744j(description, "description");
        return m95112a(EnumC13396df.ISErrorLoadNetworkFailed, description);
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final IronSourceError m95126d() {
        return m95113a(this, EnumC13396df.ISErrorLoadADMDecryptionFailure, null, 2, null);
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final IronSourceError m95127d(@Nullable String message) {
        return m95112a(EnumC13396df.ISErrorRewardedLoadNoConfig, message);
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final IronSourceError m95128e() {
        return m95113a(this, EnumC13396df.ISErrorLoadADMEmptyServerData, null, 2, null);
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final IronSourceError m95129f() {
        return m95113a(this, EnumC13396df.ISErrorLoadADMEmptyWaterfall, null, 2, null);
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final IronSourceError m95130g() {
        return m95113a(this, EnumC13396df.ISErrorLoadADMInvalidConfigurationForRequestedNetwork, null, 2, null);
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final IronSourceError m95131h() {
        return m95113a(this, EnumC13396df.ISErrorLoadADMInvalidJSON, null, 2, null);
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public final IronSourceError m95132i() {
        return m95113a(this, EnumC13396df.ISErrorLoadADMNoAuctionID, null, 2, null);
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final IronSourceError m95133j() {
        return m95113a(this, EnumC13396df.ISErrorLoadADMNoConfigurationForRequestedNetwork, null, 2, null);
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public final IronSourceError m95134k() {
        return m95113a(this, EnumC13396df.ISErrorLoadBannerNetworkViewIsNull, null, 2, null);
    }

    @NotNull
    /* JADX INFO: renamed from: l */
    public final IronSourceError m95135l() {
        return m95113a(this, EnumC13396df.ISErrorLoadBannerNotSupportedSize, null, 2, null);
    }

    @NotNull
    /* JADX INFO: renamed from: m */
    public final IronSourceError m95136m() {
        return m95113a(this, EnumC13396df.ISErrorLoadBannerSizeIsNull, null, 2, null);
    }

    @NotNull
    /* JADX INFO: renamed from: n */
    public final IronSourceError m95137n() {
        return m95113a(this, EnumC13396df.ISErrorLoadBiddingInNonBidding, null, 2, null);
    }

    @NotNull
    /* JADX INFO: renamed from: o */
    public final IronSourceError m95138o() {
        return m95113a(this, EnumC13396df.ISErrorLoadInstanceNotInInitResponse, null, 2, null);
    }

    @NotNull
    /* JADX INFO: renamed from: p */
    public final IronSourceError m95139p() {
        return m95113a(this, EnumC13396df.ISErrorLoadNoAdFormatConfigurations, null, 2, null);
    }

    @NotNull
    /* JADX INFO: renamed from: q */
    public final IronSourceError m95140q() {
        return m95113a(this, EnumC13396df.ISErrorLoadNullADM, null, 2, null);
    }

    @NotNull
    /* JADX INFO: renamed from: r */
    public final IronSourceError m95141r() {
        return m95113a(this, EnumC13396df.ISErrorLoadSDKNotInitialized, null, 2, null);
    }

    @NotNull
    /* JADX INFO: renamed from: s */
    public final IronSourceError m95142s() {
        return m95113a(this, EnumC13396df.ISErrorLoadTimedOut, null, 2, null);
    }

    @NotNull
    /* JADX INFO: renamed from: t */
    public final IronSourceError m95143t() {
        return m95113a(this, EnumC13396df.ISErrorShowNotReadyToShowAd, null, 2, null);
    }
}
