package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.m8 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0005BO\b\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u001e\u0012\b\u0010&\u001a\u0004\u0018\u00010#¢\u0006\u0004\b'\u0010(J\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\r\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u000b\u0010\u001cR\u0019\u0010\"\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010&\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\b \u0010$\u001a\u0004\b\u0005\u0010%¨\u0006)"}, m150671d2 = {"Lcom/ironsource/m8;", "", "", "toString", "Lcom/ironsource/pp;", "a", "Lcom/ironsource/pp;", "f", "()Lcom/ironsource/pp;", "rewardedVideoConfigurations", "Lcom/ironsource/hi;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/hi;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/ironsource/hi;", "interstitialConfigurations", "Lcom/ironsource/n6;", "c", "Lcom/ironsource/n6;", "()Lcom/ironsource/n6;", "bannerConfigurations", "Lcom/ironsource/jl;", "Lcom/ironsource/jl;", "e", "()Lcom/ironsource/jl;", "nativeAdConfigurations", "Lcom/ironsource/t3;", "Lcom/ironsource/t3;", "()Lcom/ironsource/t3;", "applicationConfigurations", "Lcom/ironsource/dt;", "Lcom/ironsource/dt;", "g", "()Lcom/ironsource/dt;", "testSuiteSettings", "Lcom/ironsource/c1;", "Lcom/ironsource/c1;", "()Lcom/ironsource/c1;", "adQualityConfigurations", "<init>", "(Lcom/ironsource/pp;Lcom/ironsource/hi;Lcom/ironsource/n6;Lcom/ironsource/jl;Lcom/ironsource/t3;Lcom/ironsource/dt;Lcom/ironsource/c1;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13735m8 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final C13920pp rewardedVideoConfigurations;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final C13554hi interstitialConfigurations;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final C13827n6 bannerConfigurations;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private final C13630jl nativeAdConfigurations;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private final C14091t3 applicationConfigurations;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    private final TestSuiteSettings testSuiteSettings;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private final C13345c1 adQualityConfigurations;

    /* JADX INFO: renamed from: com.ironsource.m8$a, reason: from toString */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b<\u0010=J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\rJ\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010J\u0006\u0010\u0004\u001a\u00020\u0012J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0010HÆ\u0003J]\u0010\u0004\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\t\u0010\u001a\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001bHÖ\u0001J\u0013\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b\u000f\u0010#R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010$\u001a\u0004\b%\u0010&\"\u0004\b\u000f\u0010'R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010(\u001a\u0004\b)\u0010*\"\u0004\b\u000f\u0010+R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010,\u001a\u0004\b-\u0010.\"\u0004\b\u000f\u0010/R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u00100\u001a\u0004\b1\u00102\"\u0004\b\u000f\u00103R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u00104\u001a\u0004\b5\u00106\"\u0004\b\u0004\u00107R$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u00108\u001a\u0004\b9\u0010:\"\u0004\b\u000f\u0010;¨\u0006>"}, m150671d2 = {"Lcom/ironsource/m8$a;", "", "Lcom/ironsource/pp;", "rewardedVideoConfigurations", "a", "Lcom/ironsource/hi;", "interstitialConfigurations", "Lcom/ironsource/n6;", "bannerConfigurations", "Lcom/ironsource/jl;", "nativeAdConfigurations", "Lcom/ironsource/t3;", "applicationConfigurations", "Lcom/ironsource/dt;", "testSuiteSettings", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/c1;", "adQualityConfigurations", "Lcom/ironsource/m8;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "f", "g", "h", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/ironsource/pp;", C13832nb.f102296q, "()Lcom/ironsource/pp;", "(Lcom/ironsource/pp;)V", "Lcom/ironsource/hi;", "l", "()Lcom/ironsource/hi;", "(Lcom/ironsource/hi;)V", "Lcom/ironsource/n6;", CampaignEx.JSON_KEY_AD_K, "()Lcom/ironsource/n6;", "(Lcom/ironsource/n6;)V", "Lcom/ironsource/jl;", "m", "()Lcom/ironsource/jl;", "(Lcom/ironsource/jl;)V", "Lcom/ironsource/t3;", "j", "()Lcom/ironsource/t3;", "(Lcom/ironsource/t3;)V", "Lcom/ironsource/dt;", "o", "()Lcom/ironsource/dt;", "(Lcom/ironsource/dt;)V", "Lcom/ironsource/c1;", "i", "()Lcom/ironsource/c1;", "(Lcom/ironsource/c1;)V", "<init>", "(Lcom/ironsource/pp;Lcom/ironsource/hi;Lcom/ironsource/n6;Lcom/ironsource/jl;Lcom/ironsource/t3;Lcom/ironsource/dt;Lcom/ironsource/c1;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class Builder {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        private C13920pp rewardedVideoConfigurations;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        private C13554hi interstitialConfigurations;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        private C13827n6 bannerConfigurations;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @Nullable
        private C13630jl nativeAdConfigurations;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @Nullable
        private C14091t3 applicationConfigurations;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        @Nullable
        private TestSuiteSettings testSuiteSettings;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @Nullable
        private C13345c1 adQualityConfigurations;

        public Builder() {
            this(null, null, null, null, null, null, null, 127, null);
        }

        public Builder(@Nullable C13920pp c13920pp, @Nullable C13554hi c13554hi, @Nullable C13827n6 c13827n6, @Nullable C13630jl c13630jl, @Nullable C14091t3 c14091t3, @Nullable TestSuiteSettings testSuiteSettings, @Nullable C13345c1 c13345c1) {
            this.rewardedVideoConfigurations = c13920pp;
            this.interstitialConfigurations = c13554hi;
            this.bannerConfigurations = c13827n6;
            this.nativeAdConfigurations = c13630jl;
            this.applicationConfigurations = c14091t3;
            this.testSuiteSettings = testSuiteSettings;
            this.adQualityConfigurations = c13345c1;
        }

        public /* synthetic */ Builder(C13920pp c13920pp, C13554hi c13554hi, C13827n6 c13827n6, C13630jl c13630jl, C14091t3 c14091t3, TestSuiteSettings testSuiteSettings, C13345c1 c13345c1, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? null : c13920pp, (i3 & 2) != 0 ? null : c13554hi, (i3 & 4) != 0 ? null : c13827n6, (i3 & 8) != 0 ? null : c13630jl, (i3 & 16) != 0 ? null : c14091t3, (i3 & 32) != 0 ? null : testSuiteSettings, (i3 & 64) != 0 ? null : c13345c1);
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Builder m96117a(Builder builder, C13920pp c13920pp, C13554hi c13554hi, C13827n6 c13827n6, C13630jl c13630jl, C14091t3 c14091t3, TestSuiteSettings testSuiteSettings, C13345c1 c13345c1, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                c13920pp = builder.rewardedVideoConfigurations;
            }
            if ((i3 & 2) != 0) {
                c13554hi = builder.interstitialConfigurations;
            }
            C13554hi c13554hi2 = c13554hi;
            if ((i3 & 4) != 0) {
                c13827n6 = builder.bannerConfigurations;
            }
            C13827n6 c13827n7 = c13827n6;
            if ((i3 & 8) != 0) {
                c13630jl = builder.nativeAdConfigurations;
            }
            C13630jl c13630jl2 = c13630jl;
            if ((i3 & 16) != 0) {
                c14091t3 = builder.applicationConfigurations;
            }
            C14091t3 c14091t4 = c14091t3;
            if ((i3 & 32) != 0) {
                testSuiteSettings = builder.testSuiteSettings;
            }
            TestSuiteSettings testSuiteSettings2 = testSuiteSettings;
            if ((i3 & 64) != 0) {
                c13345c1 = builder.adQualityConfigurations;
            }
            return builder.m96123a(c13920pp, c13554hi2, c13827n7, c13630jl2, c14091t4, testSuiteSettings2, c13345c1);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Builder m96118a(@Nullable C13345c1 adQualityConfigurations) {
            this.adQualityConfigurations = adQualityConfigurations;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Builder m96119a(@Nullable C13554hi interstitialConfigurations) {
            this.interstitialConfigurations = interstitialConfigurations;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Builder m96120a(@Nullable C13630jl nativeAdConfigurations) {
            this.nativeAdConfigurations = nativeAdConfigurations;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Builder m96121a(@Nullable C13827n6 bannerConfigurations) {
            this.bannerConfigurations = bannerConfigurations;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Builder m96122a(@Nullable C13920pp rewardedVideoConfigurations) {
            this.rewardedVideoConfigurations = rewardedVideoConfigurations;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Builder m96123a(@Nullable C13920pp rewardedVideoConfigurations, @Nullable C13554hi interstitialConfigurations, @Nullable C13827n6 bannerConfigurations, @Nullable C13630jl nativeAdConfigurations, @Nullable C14091t3 applicationConfigurations, @Nullable TestSuiteSettings testSuiteSettings, @Nullable C13345c1 adQualityConfigurations) {
            return new Builder(rewardedVideoConfigurations, interstitialConfigurations, bannerConfigurations, nativeAdConfigurations, applicationConfigurations, testSuiteSettings, adQualityConfigurations);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Builder m96124a(@Nullable C14091t3 applicationConfigurations) {
            this.applicationConfigurations = applicationConfigurations;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C13735m8 m96125a() {
            return new C13735m8(this.rewardedVideoConfigurations, this.interstitialConfigurations, this.bannerConfigurations, this.nativeAdConfigurations, this.applicationConfigurations, this.testSuiteSettings, this.adQualityConfigurations, null);
        }

        /* JADX INFO: renamed from: a */
        public final void m96126a(@Nullable TestSuiteSettings testSuiteSettings) {
            this.testSuiteSettings = testSuiteSettings;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final Builder m96127b(@Nullable TestSuiteSettings testSuiteSettings) {
            this.testSuiteSettings = testSuiteSettings;
            return this;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final C13920pp getRewardedVideoConfigurations() {
            return this.rewardedVideoConfigurations;
        }

        /* JADX INFO: renamed from: b */
        public final void m96129b(@Nullable C13345c1 c13345c1) {
            this.adQualityConfigurations = c13345c1;
        }

        /* JADX INFO: renamed from: b */
        public final void m96130b(@Nullable C13554hi c13554hi) {
            this.interstitialConfigurations = c13554hi;
        }

        /* JADX INFO: renamed from: b */
        public final void m96131b(@Nullable C13630jl c13630jl) {
            this.nativeAdConfigurations = c13630jl;
        }

        /* JADX INFO: renamed from: b */
        public final void m96132b(@Nullable C13827n6 c13827n6) {
            this.bannerConfigurations = c13827n6;
        }

        /* JADX INFO: renamed from: b */
        public final void m96133b(@Nullable C13920pp c13920pp) {
            this.rewardedVideoConfigurations = c13920pp;
        }

        /* JADX INFO: renamed from: b */
        public final void m96134b(@Nullable C14091t3 c14091t3) {
            this.applicationConfigurations = c14091t3;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final C13554hi getInterstitialConfigurations() {
            return this.interstitialConfigurations;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final C13827n6 getBannerConfigurations() {
            return this.bannerConfigurations;
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final C13630jl getNativeAdConfigurations() {
            return this.nativeAdConfigurations;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Builder)) {
                return false;
            }
            Builder builder = (Builder) other;
            return Intrinsics.m151739e(this.rewardedVideoConfigurations, builder.rewardedVideoConfigurations) && Intrinsics.m151739e(this.interstitialConfigurations, builder.interstitialConfigurations) && Intrinsics.m151739e(this.bannerConfigurations, builder.bannerConfigurations) && Intrinsics.m151739e(this.nativeAdConfigurations, builder.nativeAdConfigurations) && Intrinsics.m151739e(this.applicationConfigurations, builder.applicationConfigurations) && Intrinsics.m151739e(this.testSuiteSettings, builder.testSuiteSettings) && Intrinsics.m151739e(this.adQualityConfigurations, builder.adQualityConfigurations);
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: from getter */
        public final C14091t3 getApplicationConfigurations() {
            return this.applicationConfigurations;
        }

        @Nullable
        /* JADX INFO: renamed from: g, reason: from getter */
        public final TestSuiteSettings getTestSuiteSettings() {
            return this.testSuiteSettings;
        }

        @Nullable
        /* JADX INFO: renamed from: h, reason: from getter */
        public final C13345c1 getAdQualityConfigurations() {
            return this.adQualityConfigurations;
        }

        public int hashCode() {
            C13920pp c13920pp = this.rewardedVideoConfigurations;
            int iHashCode = (c13920pp == null ? 0 : c13920pp.hashCode()) * 31;
            C13554hi c13554hi = this.interstitialConfigurations;
            int iHashCode2 = (iHashCode + (c13554hi == null ? 0 : c13554hi.hashCode())) * 31;
            C13827n6 c13827n6 = this.bannerConfigurations;
            int iHashCode3 = (iHashCode2 + (c13827n6 == null ? 0 : c13827n6.hashCode())) * 31;
            C13630jl c13630jl = this.nativeAdConfigurations;
            int iHashCode4 = (iHashCode3 + (c13630jl == null ? 0 : c13630jl.hashCode())) * 31;
            C14091t3 c14091t3 = this.applicationConfigurations;
            int iHashCode5 = (iHashCode4 + (c14091t3 == null ? 0 : c14091t3.hashCode())) * 31;
            TestSuiteSettings testSuiteSettings = this.testSuiteSettings;
            int iHashCode6 = (iHashCode5 + (testSuiteSettings == null ? 0 : testSuiteSettings.hashCode())) * 31;
            C13345c1 c13345c1 = this.adQualityConfigurations;
            return iHashCode6 + (c13345c1 != null ? c13345c1.hashCode() : 0);
        }

        @Nullable
        /* JADX INFO: renamed from: i */
        public final C13345c1 m96141i() {
            return this.adQualityConfigurations;
        }

        @Nullable
        /* JADX INFO: renamed from: j */
        public final C14091t3 m96142j() {
            return this.applicationConfigurations;
        }

        @Nullable
        /* JADX INFO: renamed from: k */
        public final C13827n6 m96143k() {
            return this.bannerConfigurations;
        }

        @Nullable
        /* JADX INFO: renamed from: l */
        public final C13554hi m96144l() {
            return this.interstitialConfigurations;
        }

        @Nullable
        /* JADX INFO: renamed from: m */
        public final C13630jl m96145m() {
            return this.nativeAdConfigurations;
        }

        @Nullable
        /* JADX INFO: renamed from: n */
        public final C13920pp m96146n() {
            return this.rewardedVideoConfigurations;
        }

        @Nullable
        /* JADX INFO: renamed from: o */
        public final TestSuiteSettings m96147o() {
            return this.testSuiteSettings;
        }

        @NotNull
        public String toString() {
            return "Builder(rewardedVideoConfigurations=" + this.rewardedVideoConfigurations + ", interstitialConfigurations=" + this.interstitialConfigurations + ", bannerConfigurations=" + this.bannerConfigurations + ", nativeAdConfigurations=" + this.nativeAdConfigurations + ", applicationConfigurations=" + this.applicationConfigurations + ", testSuiteSettings=" + this.testSuiteSettings + ", adQualityConfigurations=" + this.adQualityConfigurations + ')';
        }
    }

    private C13735m8(C13920pp c13920pp, C13554hi c13554hi, C13827n6 c13827n6, C13630jl c13630jl, C14091t3 c14091t3, TestSuiteSettings testSuiteSettings, C13345c1 c13345c1) {
        this.rewardedVideoConfigurations = c13920pp;
        this.interstitialConfigurations = c13554hi;
        this.bannerConfigurations = c13827n6;
        this.nativeAdConfigurations = c13630jl;
        this.applicationConfigurations = c14091t3;
        this.testSuiteSettings = testSuiteSettings;
        this.adQualityConfigurations = c13345c1;
    }

    public /* synthetic */ C13735m8(C13920pp c13920pp, C13554hi c13554hi, C13827n6 c13827n6, C13630jl c13630jl, C14091t3 c14091t3, TestSuiteSettings testSuiteSettings, C13345c1 c13345c1, DefaultConstructorMarker defaultConstructorMarker) {
        this(c13920pp, c13554hi, c13827n6, c13630jl, c14091t3, testSuiteSettings, c13345c1);
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final C13345c1 getAdQualityConfigurations() {
        return this.adQualityConfigurations;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final C14091t3 getApplicationConfigurations() {
        return this.applicationConfigurations;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final C13827n6 getBannerConfigurations() {
        return this.bannerConfigurations;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final C13554hi getInterstitialConfigurations() {
        return this.interstitialConfigurations;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final C13630jl getNativeAdConfigurations() {
        return this.nativeAdConfigurations;
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final C13920pp getRewardedVideoConfigurations() {
        return this.rewardedVideoConfigurations;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final TestSuiteSettings getTestSuiteSettings() {
        return this.testSuiteSettings;
    }

    @NotNull
    public String toString() {
        return "configurations(\n" + this.rewardedVideoConfigurations + '\n' + this.interstitialConfigurations + '\n' + this.bannerConfigurations + '\n' + this.nativeAdConfigurations + ')';
    }
}
