package com.yandex.mobile.ads.nativeads.template.appearance;

import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.mobile.ads.impl.InterfaceC22459sr;
import com.yandex.mobile.ads.impl.w92;
import com.yandex.mobile.ads.nativeads.template.HorizontalOffset;
import com.yandex.mobile.ads.nativeads.template.SizeConstraint;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001EJ\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000b\u0010\nJ \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0017\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001d\u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010 \u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u001cR\u001a\u0010#\u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b\"\u0010\u001cR\u001a\u0010&\u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010\u001cR\u001a\u0010)\u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010\u001a\u001a\u0004\b(\u0010\u001cR\u001a\u0010,\u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010\u001a\u001a\u0004\b+\u0010\u001cR\u001a\u0010/\u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010\u001a\u001a\u0004\b.\u0010\u001cR\u001a\u00105\u001a\u0002008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001a\u00108\u001a\u0002008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00102\u001a\u0004\b7\u00104R\u001a\u0010>\u001a\u0002098\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001a\u0010D\u001a\u00020?8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C¨\u0006F"}, m150671d2 = {"Lcom/yandex/mobile/ads/nativeads/template/appearance/NativeTemplateAppearance;", "Landroid/os/Parcelable;", "Lcom/yandex/mobile/ads/impl/sr;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lcom/yandex/mobile/ads/nativeads/template/appearance/BannerAppearance;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/mobile/ads/nativeads/template/appearance/BannerAppearance;", "getBannerAppearance", "()Lcom/yandex/mobile/ads/nativeads/template/appearance/BannerAppearance;", "bannerAppearance", "Lcom/yandex/mobile/ads/nativeads/template/appearance/TextAppearance;", "c", "Lcom/yandex/mobile/ads/nativeads/template/appearance/TextAppearance;", "getAgeAppearance", "()Lcom/yandex/mobile/ads/nativeads/template/appearance/TextAppearance;", "ageAppearance", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getBodyAppearance", "bodyAppearance", "e", "getDomainAppearance", "domainAppearance", "f", "getReviewCountAppearance", "reviewCountAppearance", "g", "getSponsoredAppearance", "sponsoredAppearance", "h", "getTitleAppearance", "titleAppearance", "i", "getWarningAppearance", "warningAppearance", "Lcom/yandex/mobile/ads/nativeads/template/appearance/ImageAppearance;", "j", "Lcom/yandex/mobile/ads/nativeads/template/appearance/ImageAppearance;", "getFaviconAppearance", "()Lcom/yandex/mobile/ads/nativeads/template/appearance/ImageAppearance;", "faviconAppearance", CampaignEx.JSON_KEY_AD_K, "getImageAppearance", "imageAppearance", "Lcom/yandex/mobile/ads/nativeads/template/appearance/ButtonAppearance;", "l", "Lcom/yandex/mobile/ads/nativeads/template/appearance/ButtonAppearance;", "getCallToActionAppearance", "()Lcom/yandex/mobile/ads/nativeads/template/appearance/ButtonAppearance;", "callToActionAppearance", "Lcom/yandex/mobile/ads/nativeads/template/appearance/RatingAppearance;", "m", "Lcom/yandex/mobile/ads/nativeads/template/appearance/RatingAppearance;", "getRatingAppearance", "()Lcom/yandex/mobile/ads/nativeads/template/appearance/RatingAppearance;", "ratingAppearance", "Builder", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final class NativeTemplateAppearance implements Parcelable, InterfaceC22459sr {

    @NotNull
    public static final Parcelable.Creator<NativeTemplateAppearance> CREATOR = new C22930a();

    /* JADX INFO: renamed from: n */
    private static final int f162193n = Color.parseColor("#7f7f7f");

    /* JADX INFO: renamed from: o */
    private static final int f162194o = Color.parseColor("#ffd200");

    /* JADX INFO: renamed from: p */
    private static final int f162195p = Color.parseColor("#ffd200");

    /* JADX INFO: renamed from: q */
    private static final int f162196q = Color.parseColor("#f4c900");

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final BannerAppearance bannerAppearance;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final TextAppearance ageAppearance;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final TextAppearance bodyAppearance;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final TextAppearance domainAppearance;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final TextAppearance reviewCountAppearance;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final TextAppearance sponsoredAppearance;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final TextAppearance titleAppearance;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final TextAppearance warningAppearance;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final ImageAppearance faviconAppearance;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final ImageAppearance imageAppearance;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private final ButtonAppearance callToActionAppearance;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    private final RatingAppearance ratingAppearance;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b'\u0010(J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\bJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\bJ\u0015\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u0018J\u0015\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u0005¢\u0006\u0004\b \u0010\bJ\u0015\u0010\"\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u0005¢\u0006\u0004\b\"\u0010\bJ\u0015\u0010$\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u0005¢\u0006\u0004\b$\u0010\bJ\u0015\u0010&\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u0005¢\u0006\u0004\b&\u0010\b¨\u0006)"}, m150671d2 = {"Lcom/yandex/mobile/ads/nativeads/template/appearance/NativeTemplateAppearance$Builder;", "", "Lcom/yandex/mobile/ads/nativeads/template/appearance/NativeTemplateAppearance;", "build", "()Lcom/yandex/mobile/ads/nativeads/template/appearance/NativeTemplateAppearance;", "Lcom/yandex/mobile/ads/nativeads/template/appearance/TextAppearance;", "ageAppearance", "withAgeAppearance", "(Lcom/yandex/mobile/ads/nativeads/template/appearance/TextAppearance;)Lcom/yandex/mobile/ads/nativeads/template/appearance/NativeTemplateAppearance$Builder;", "Lcom/yandex/mobile/ads/nativeads/template/appearance/BannerAppearance;", "bannerAppearance", "withBannerAppearance", "(Lcom/yandex/mobile/ads/nativeads/template/appearance/BannerAppearance;)Lcom/yandex/mobile/ads/nativeads/template/appearance/NativeTemplateAppearance$Builder;", "bodyAppearance", "withBodyAppearance", "Lcom/yandex/mobile/ads/nativeads/template/appearance/ButtonAppearance;", "appearance", "withCallToActionAppearance", "(Lcom/yandex/mobile/ads/nativeads/template/appearance/ButtonAppearance;)Lcom/yandex/mobile/ads/nativeads/template/appearance/NativeTemplateAppearance$Builder;", "domainAppearance", "withDomainAppearance", "Lcom/yandex/mobile/ads/nativeads/template/appearance/ImageAppearance;", "faviconAppearance", "withFaviconAppearance", "(Lcom/yandex/mobile/ads/nativeads/template/appearance/ImageAppearance;)Lcom/yandex/mobile/ads/nativeads/template/appearance/NativeTemplateAppearance$Builder;", "imageAppearance", "withImageAppearance", "Lcom/yandex/mobile/ads/nativeads/template/appearance/RatingAppearance;", "ratingAppearance", "withRatingAppearance", "(Lcom/yandex/mobile/ads/nativeads/template/appearance/RatingAppearance;)Lcom/yandex/mobile/ads/nativeads/template/appearance/NativeTemplateAppearance$Builder;", "reviewCountAppearance", "withReviewCountAppearance", "sponsoredAppearance", "withSponsoredAppearance", "titleAppearance", "withTitleAppearance", "warningAppearance", "withWarningAppearance", "<init>", "()V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        @NotNull
        private BannerAppearance f162209a = m143656b();

        /* JADX INFO: renamed from: k */
        @NotNull
        private ButtonAppearance f162219k = m143658d();

        /* JADX INFO: renamed from: i */
        @NotNull
        private ImageAppearance f162217i = m143661g();

        /* JADX INFO: renamed from: j */
        @NotNull
        private ImageAppearance f162218j = m143660f();

        /* JADX INFO: renamed from: l */
        @NotNull
        private RatingAppearance f162220l = m143662h();

        /* JADX INFO: renamed from: b */
        @NotNull
        private TextAppearance f162210b = m143655a();

        /* JADX INFO: renamed from: c */
        @NotNull
        private TextAppearance f162211c = m143657c();

        /* JADX INFO: renamed from: d */
        @NotNull
        private TextAppearance f162212d = m143659e();

        /* JADX INFO: renamed from: e */
        @NotNull
        private TextAppearance f162213e = m143663i();

        /* JADX INFO: renamed from: f */
        @NotNull
        private TextAppearance f162214f = m143664j();

        /* JADX INFO: renamed from: g */
        @NotNull
        private TextAppearance f162215g = m143665k();

        /* JADX INFO: renamed from: h */
        @NotNull
        private TextAppearance f162216h = m143666l();

        /* JADX INFO: renamed from: a */
        private static TextAppearance m143655a() {
            return new TextAppearance.Builder().setTextColor(NativeTemplateAppearance.f162193n).setTextSize(15.0f).setFontFamilyName(null).setFontStyle(0).build();
        }

        /* JADX INFO: renamed from: b */
        private static BannerAppearance m143656b() {
            return new BannerAppearance.Builder().setBackgroundColor(-1).setBorderColor(w92.m142362a(-16777216, 90.0f)).setBorderWidth(1.0f).setContentPadding(new HorizontalOffset(10.0f, 10.0f)).setImageMargins(new HorizontalOffset(0.0f, 10.0f)).build();
        }

        /* JADX INFO: renamed from: c */
        private static TextAppearance m143657c() {
            return new TextAppearance.Builder().setTextColor(-16777216).setTextSize(13.0f).setFontFamilyName(null).setFontStyle(0).build();
        }

        /* JADX INFO: renamed from: d */
        private static ButtonAppearance m143658d() {
            return new ButtonAppearance.Builder().setBorderColor(NativeTemplateAppearance.f162194o).setBorderWidth(1.0f).setNormalColor(-1).setPressedColor(NativeTemplateAppearance.f162195p).setTextAppearance(new TextAppearance.Builder().setTextColor(-16777216).setTextSize(13.0f).setFontFamilyName(null).setFontStyle(0).build()).build();
        }

        /* JADX INFO: renamed from: e */
        private static TextAppearance m143659e() {
            return new TextAppearance.Builder().setTextColor(NativeTemplateAppearance.f162193n).setTextSize(13.0f).setFontFamilyName(null).setFontStyle(0).build();
        }

        /* JADX INFO: renamed from: f */
        private static ImageAppearance m143660f() {
            return new ImageAppearance.Builder().setWidthConstraint(new SizeConstraint(SizeConstraint.SizeConstraintType.FIXED, 16.0f)).build();
        }

        /* JADX INFO: renamed from: g */
        private static ImageAppearance m143661g() {
            return new ImageAppearance.Builder().setWidthConstraint(new SizeConstraint(SizeConstraint.SizeConstraintType.PREFERRED_RATIO, 0.3f)).build();
        }

        /* JADX INFO: renamed from: h */
        private static RatingAppearance m143662h() {
            return new RatingAppearance.Builder().setBackgroundStarColor(-3355444).setProgressStarColor(NativeTemplateAppearance.f162196q).build();
        }

        /* JADX INFO: renamed from: i */
        private static TextAppearance m143663i() {
            return new TextAppearance.Builder().setTextColor(NativeTemplateAppearance.f162193n).setTextSize(13.0f).setFontFamilyName(null).setFontStyle(0).build();
        }

        /* JADX INFO: renamed from: j */
        private static TextAppearance m143664j() {
            return new TextAppearance.Builder().setTextColor(NativeTemplateAppearance.f162193n).setTextSize(11.0f).setFontFamilyName(null).setFontStyle(0).build();
        }

        /* JADX INFO: renamed from: k */
        private static TextAppearance m143665k() {
            return new TextAppearance.Builder().setTextColor(-16777216).setTextSize(15.0f).setFontFamilyName(null).setFontStyle(1).build();
        }

        /* JADX INFO: renamed from: l */
        private static TextAppearance m143666l() {
            return new TextAppearance.Builder().setTextColor(NativeTemplateAppearance.f162193n).setTextSize(13.0f).setFontFamilyName(null).setFontStyle(0).build();
        }

        @NotNull
        public final NativeTemplateAppearance build() {
            return new NativeTemplateAppearance(this.f162209a, this.f162210b, this.f162211c, this.f162212d, this.f162213e, this.f162214f, this.f162215g, this.f162216h, this.f162218j, this.f162217i, this.f162219k, this.f162220l, null);
        }

        @NotNull
        public final Builder withAgeAppearance(@NotNull TextAppearance ageAppearance) {
            Intrinsics.m151744j(ageAppearance, "ageAppearance");
            TextAppearance textAppearance = this.f162210b;
            Intrinsics.m151744j(textAppearance, "textAppearance");
            if (ageAppearance != null && !Intrinsics.m151739e(textAppearance, ageAppearance)) {
                int textColor = ageAppearance.getTextColor();
                float textSize = ageAppearance.getTextSize();
                String fontFamilyName = ageAppearance.getFontFamilyName();
                int fontStyle = ageAppearance.getFontStyle();
                if (fontFamilyName == null || fontFamilyName.length() <= 0) {
                    fontFamilyName = textAppearance.getFontFamilyName();
                }
                TextAppearance.Builder builder = new TextAppearance.Builder();
                if (textColor == 0) {
                    textColor = textAppearance.getTextColor();
                }
                TextAppearance.Builder textColor2 = builder.setTextColor(textColor);
                if (textSize < 1.0f) {
                    textSize = textAppearance.getTextSize();
                }
                textAppearance = textColor2.setTextSize(textSize).setFontFamilyName(fontFamilyName).setFontStyle(fontStyle).build();
            }
            this.f162210b = textAppearance;
            return this;
        }

        @NotNull
        public final Builder withBannerAppearance(@NotNull BannerAppearance bannerAppearance) {
            Intrinsics.m151744j(bannerAppearance, "bannerAppearance");
            BannerAppearance bannerAppearance2 = this.f162209a;
            Intrinsics.m151744j(bannerAppearance2, "bannerAppearance");
            if (bannerAppearance != null && !Intrinsics.m151739e(bannerAppearance2, bannerAppearance)) {
                int backgroundColor = bannerAppearance.getBackgroundColor();
                if (backgroundColor == 0) {
                    backgroundColor = bannerAppearance2.getBackgroundColor();
                }
                int borderColor = bannerAppearance.getBorderColor();
                if (borderColor == 0) {
                    borderColor = bannerAppearance2.getBorderColor();
                }
                float borderWidth = bannerAppearance.getBorderWidth();
                if (borderWidth < 0.0f) {
                    borderWidth = bannerAppearance2.getBorderWidth();
                }
                HorizontalOffset contentPadding = bannerAppearance2.getContentPadding();
                if (contentPadding != null) {
                    HorizontalOffset contentPadding2 = bannerAppearance.getContentPadding();
                    if (contentPadding2 != null && !Intrinsics.m151739e(contentPadding, contentPadding2)) {
                        contentPadding = new HorizontalOffset(contentPadding2.getLeft() >= 0.0f ? contentPadding2.getLeft() : 0.0f, contentPadding2.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String() >= 0.0f ? contentPadding2.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String() : 0.0f);
                    }
                } else {
                    contentPadding = null;
                }
                HorizontalOffset imageMargins = bannerAppearance.getImageMargins();
                if (imageMargins == null) {
                    imageMargins = bannerAppearance2.getImageMargins();
                }
                BannerAppearance.Builder builder = new BannerAppearance.Builder();
                builder.setBackgroundColor(backgroundColor);
                builder.setBorderColor(borderColor);
                builder.setBorderWidth(borderWidth);
                if (contentPadding != null) {
                    builder.setContentPadding(contentPadding);
                }
                if (imageMargins != null) {
                    builder.setImageMargins(imageMargins);
                }
                bannerAppearance2 = builder.build();
            }
            this.f162209a = bannerAppearance2;
            return this;
        }

        @NotNull
        public final Builder withBodyAppearance(@NotNull TextAppearance bodyAppearance) {
            Intrinsics.m151744j(bodyAppearance, "bodyAppearance");
            TextAppearance textAppearance = this.f162211c;
            Intrinsics.m151744j(textAppearance, "textAppearance");
            if (bodyAppearance != null && !Intrinsics.m151739e(textAppearance, bodyAppearance)) {
                int textColor = bodyAppearance.getTextColor();
                float textSize = bodyAppearance.getTextSize();
                String fontFamilyName = bodyAppearance.getFontFamilyName();
                int fontStyle = bodyAppearance.getFontStyle();
                if (fontFamilyName == null || fontFamilyName.length() <= 0) {
                    fontFamilyName = textAppearance.getFontFamilyName();
                }
                TextAppearance.Builder builder = new TextAppearance.Builder();
                if (textColor == 0) {
                    textColor = textAppearance.getTextColor();
                }
                TextAppearance.Builder textColor2 = builder.setTextColor(textColor);
                if (textSize < 1.0f) {
                    textSize = textAppearance.getTextSize();
                }
                textAppearance = textColor2.setTextSize(textSize).setFontFamilyName(fontFamilyName).setFontStyle(fontStyle).build();
            }
            this.f162211c = textAppearance;
            return this;
        }

        @NotNull
        public final Builder withCallToActionAppearance(@NotNull ButtonAppearance appearance) {
            Intrinsics.m151744j(appearance, "appearance");
            ButtonAppearance buttonAppearance = this.f162219k;
            Intrinsics.m151744j(buttonAppearance, "buttonAppearance");
            if (appearance != null && !Intrinsics.m151739e(buttonAppearance, appearance)) {
                TextAppearance textAppearance = buttonAppearance.getTextAppearance();
                if (textAppearance != null) {
                    TextAppearance textAppearance2 = appearance.getTextAppearance();
                    Intrinsics.m151744j(textAppearance, "textAppearance");
                    if (textAppearance2 != null && !Intrinsics.m151739e(textAppearance, textAppearance2)) {
                        int textColor = textAppearance2.getTextColor();
                        float textSize = textAppearance2.getTextSize();
                        String fontFamilyName = textAppearance2.getFontFamilyName();
                        int fontStyle = textAppearance2.getFontStyle();
                        if (fontFamilyName == null || fontFamilyName.length() <= 0) {
                            fontFamilyName = textAppearance.getFontFamilyName();
                        }
                        TextAppearance.Builder builder = new TextAppearance.Builder();
                        if (textColor == 0) {
                            textColor = textAppearance.getTextColor();
                        }
                        TextAppearance.Builder textColor2 = builder.setTextColor(textColor);
                        if (textSize < 1.0f) {
                            textSize = textAppearance.getTextSize();
                        }
                        textAppearance = textColor2.setTextSize(textSize).setFontFamilyName(fontFamilyName).setFontStyle(fontStyle).build();
                    }
                } else {
                    textAppearance = null;
                }
                int borderColor = appearance.getBorderColor();
                float borderWidth = appearance.getBorderWidth();
                int normalColor = appearance.getNormalColor();
                int pressedColor = appearance.getPressedColor();
                ButtonAppearance.Builder builder2 = new ButtonAppearance.Builder();
                if (textAppearance != null) {
                    builder2.setTextAppearance(textAppearance);
                }
                if (borderColor == 0) {
                    borderColor = buttonAppearance.getBorderColor();
                }
                builder2.setBorderColor(borderColor);
                if (borderWidth < 0.0f) {
                    borderWidth = buttonAppearance.getBorderWidth();
                }
                builder2.setBorderWidth(borderWidth);
                if (normalColor == 0) {
                    normalColor = buttonAppearance.getNormalColor();
                }
                builder2.setNormalColor(normalColor);
                if (pressedColor == 0) {
                    pressedColor = buttonAppearance.getPressedColor();
                }
                builder2.setPressedColor(pressedColor);
                buttonAppearance = builder2.build();
            }
            this.f162219k = buttonAppearance;
            return this;
        }

        @NotNull
        public final Builder withDomainAppearance(@NotNull TextAppearance domainAppearance) {
            Intrinsics.m151744j(domainAppearance, "domainAppearance");
            TextAppearance textAppearance = this.f162212d;
            Intrinsics.m151744j(textAppearance, "textAppearance");
            if (domainAppearance != null && !Intrinsics.m151739e(textAppearance, domainAppearance)) {
                int textColor = domainAppearance.getTextColor();
                float textSize = domainAppearance.getTextSize();
                String fontFamilyName = domainAppearance.getFontFamilyName();
                int fontStyle = domainAppearance.getFontStyle();
                if (fontFamilyName == null || fontFamilyName.length() <= 0) {
                    fontFamilyName = textAppearance.getFontFamilyName();
                }
                TextAppearance.Builder builder = new TextAppearance.Builder();
                if (textColor == 0) {
                    textColor = textAppearance.getTextColor();
                }
                TextAppearance.Builder textColor2 = builder.setTextColor(textColor);
                if (textSize < 1.0f) {
                    textSize = textAppearance.getTextSize();
                }
                textAppearance = textColor2.setTextSize(textSize).setFontFamilyName(fontFamilyName).setFontStyle(fontStyle).build();
            }
            this.f162212d = textAppearance;
            return this;
        }

        @NotNull
        public final Builder withFaviconAppearance(@NotNull ImageAppearance faviconAppearance) {
            Intrinsics.m151744j(faviconAppearance, "faviconAppearance");
            ImageAppearance imageAppearance = this.f162218j;
            Intrinsics.m151744j(imageAppearance, "imageAppearance");
            if (faviconAppearance != null && !Intrinsics.m151739e(imageAppearance, faviconAppearance)) {
                SizeConstraint widthConstraint = faviconAppearance.getWidthConstraint();
                if (widthConstraint == null) {
                    widthConstraint = imageAppearance.getWidthConstraint();
                }
                ImageAppearance.Builder builder = new ImageAppearance.Builder();
                if (widthConstraint != null) {
                    builder.setWidthConstraint(widthConstraint);
                }
                imageAppearance = builder.build();
            }
            this.f162218j = imageAppearance;
            return this;
        }

        @NotNull
        public final Builder withImageAppearance(@NotNull ImageAppearance imageAppearance) {
            Intrinsics.m151744j(imageAppearance, "imageAppearance");
            ImageAppearance imageAppearance2 = this.f162217i;
            Intrinsics.m151744j(imageAppearance2, "imageAppearance");
            if (imageAppearance != null && !Intrinsics.m151739e(imageAppearance2, imageAppearance)) {
                SizeConstraint widthConstraint = imageAppearance.getWidthConstraint();
                if (widthConstraint == null) {
                    widthConstraint = imageAppearance2.getWidthConstraint();
                }
                ImageAppearance.Builder builder = new ImageAppearance.Builder();
                if (widthConstraint != null) {
                    builder.setWidthConstraint(widthConstraint);
                }
                imageAppearance2 = builder.build();
            }
            this.f162217i = imageAppearance2;
            return this;
        }

        @NotNull
        public final Builder withRatingAppearance(@NotNull RatingAppearance ratingAppearance) {
            Intrinsics.m151744j(ratingAppearance, "ratingAppearance");
            RatingAppearance ratingAppearance2 = this.f162220l;
            Intrinsics.m151744j(ratingAppearance2, "ratingAppearance");
            if (ratingAppearance != null && !Intrinsics.m151739e(ratingAppearance2, ratingAppearance)) {
                int backgroundStarColor = ratingAppearance.getBackgroundStarColor();
                int progressStarColor = ratingAppearance.getProgressStarColor();
                if (backgroundStarColor == 0) {
                    backgroundStarColor = ratingAppearance2.getBackgroundStarColor();
                }
                if (progressStarColor == 0) {
                    progressStarColor = ratingAppearance2.getProgressStarColor();
                }
                ratingAppearance2 = new RatingAppearance.Builder().setBackgroundStarColor(backgroundStarColor).setProgressStarColor(progressStarColor).build();
            }
            this.f162220l = ratingAppearance2;
            return this;
        }

        @NotNull
        public final Builder withReviewCountAppearance(@NotNull TextAppearance reviewCountAppearance) {
            Intrinsics.m151744j(reviewCountAppearance, "reviewCountAppearance");
            TextAppearance textAppearance = this.f162213e;
            Intrinsics.m151744j(textAppearance, "textAppearance");
            if (reviewCountAppearance != null && !Intrinsics.m151739e(textAppearance, reviewCountAppearance)) {
                int textColor = reviewCountAppearance.getTextColor();
                float textSize = reviewCountAppearance.getTextSize();
                String fontFamilyName = reviewCountAppearance.getFontFamilyName();
                int fontStyle = reviewCountAppearance.getFontStyle();
                if (fontFamilyName == null || fontFamilyName.length() <= 0) {
                    fontFamilyName = textAppearance.getFontFamilyName();
                }
                TextAppearance.Builder builder = new TextAppearance.Builder();
                if (textColor == 0) {
                    textColor = textAppearance.getTextColor();
                }
                TextAppearance.Builder textColor2 = builder.setTextColor(textColor);
                if (textSize < 1.0f) {
                    textSize = textAppearance.getTextSize();
                }
                textAppearance = textColor2.setTextSize(textSize).setFontFamilyName(fontFamilyName).setFontStyle(fontStyle).build();
            }
            this.f162213e = textAppearance;
            return this;
        }

        @NotNull
        public final Builder withSponsoredAppearance(@NotNull TextAppearance sponsoredAppearance) {
            Intrinsics.m151744j(sponsoredAppearance, "sponsoredAppearance");
            TextAppearance textAppearance = this.f162214f;
            Intrinsics.m151744j(textAppearance, "textAppearance");
            if (sponsoredAppearance != null && !Intrinsics.m151739e(textAppearance, sponsoredAppearance)) {
                int textColor = sponsoredAppearance.getTextColor();
                float textSize = sponsoredAppearance.getTextSize();
                String fontFamilyName = sponsoredAppearance.getFontFamilyName();
                int fontStyle = sponsoredAppearance.getFontStyle();
                if (fontFamilyName == null || fontFamilyName.length() <= 0) {
                    fontFamilyName = textAppearance.getFontFamilyName();
                }
                TextAppearance.Builder builder = new TextAppearance.Builder();
                if (textColor == 0) {
                    textColor = textAppearance.getTextColor();
                }
                TextAppearance.Builder textColor2 = builder.setTextColor(textColor);
                if (textSize < 1.0f) {
                    textSize = textAppearance.getTextSize();
                }
                textAppearance = textColor2.setTextSize(textSize).setFontFamilyName(fontFamilyName).setFontStyle(fontStyle).build();
            }
            this.f162214f = textAppearance;
            return this;
        }

        @NotNull
        public final Builder withTitleAppearance(@NotNull TextAppearance titleAppearance) {
            Intrinsics.m151744j(titleAppearance, "titleAppearance");
            TextAppearance textAppearance = this.f162215g;
            Intrinsics.m151744j(textAppearance, "textAppearance");
            if (titleAppearance != null && !Intrinsics.m151739e(textAppearance, titleAppearance)) {
                int textColor = titleAppearance.getTextColor();
                float textSize = titleAppearance.getTextSize();
                String fontFamilyName = titleAppearance.getFontFamilyName();
                int fontStyle = titleAppearance.getFontStyle();
                if (fontFamilyName == null || fontFamilyName.length() <= 0) {
                    fontFamilyName = textAppearance.getFontFamilyName();
                }
                TextAppearance.Builder builder = new TextAppearance.Builder();
                if (textColor == 0) {
                    textColor = textAppearance.getTextColor();
                }
                TextAppearance.Builder textColor2 = builder.setTextColor(textColor);
                if (textSize < 1.0f) {
                    textSize = textAppearance.getTextSize();
                }
                textAppearance = textColor2.setTextSize(textSize).setFontFamilyName(fontFamilyName).setFontStyle(fontStyle).build();
            }
            this.f162215g = textAppearance;
            return this;
        }

        @NotNull
        public final Builder withWarningAppearance(@NotNull TextAppearance warningAppearance) {
            Intrinsics.m151744j(warningAppearance, "warningAppearance");
            TextAppearance textAppearance = this.f162216h;
            Intrinsics.m151744j(textAppearance, "textAppearance");
            if (warningAppearance != null && !Intrinsics.m151739e(textAppearance, warningAppearance)) {
                int textColor = warningAppearance.getTextColor();
                float textSize = warningAppearance.getTextSize();
                String fontFamilyName = warningAppearance.getFontFamilyName();
                int fontStyle = warningAppearance.getFontStyle();
                if (fontFamilyName == null || fontFamilyName.length() <= 0) {
                    fontFamilyName = textAppearance.getFontFamilyName();
                }
                TextAppearance.Builder builder = new TextAppearance.Builder();
                if (textColor == 0) {
                    textColor = textAppearance.getTextColor();
                }
                TextAppearance.Builder textColor2 = builder.setTextColor(textColor);
                if (textSize < 1.0f) {
                    textSize = textAppearance.getTextSize();
                }
                textAppearance = textColor2.setTextSize(textSize).setFontFamilyName(fontFamilyName).setFontStyle(fontStyle).build();
            }
            this.f162216h = textAppearance;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.nativeads.template.appearance.NativeTemplateAppearance$a */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C22930a implements Parcelable.Creator<NativeTemplateAppearance> {
        @Override // android.os.Parcelable.Creator
        public final NativeTemplateAppearance createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            BannerAppearance bannerAppearanceCreateFromParcel = BannerAppearance.CREATOR.createFromParcel(parcel);
            Parcelable.Creator<TextAppearance> creator = TextAppearance.CREATOR;
            TextAppearance textAppearanceCreateFromParcel = creator.createFromParcel(parcel);
            TextAppearance textAppearanceCreateFromParcel2 = creator.createFromParcel(parcel);
            TextAppearance textAppearanceCreateFromParcel3 = creator.createFromParcel(parcel);
            TextAppearance textAppearanceCreateFromParcel4 = creator.createFromParcel(parcel);
            TextAppearance textAppearanceCreateFromParcel5 = creator.createFromParcel(parcel);
            TextAppearance textAppearanceCreateFromParcel6 = creator.createFromParcel(parcel);
            TextAppearance textAppearanceCreateFromParcel7 = creator.createFromParcel(parcel);
            Parcelable.Creator<ImageAppearance> creator2 = ImageAppearance.CREATOR;
            return new NativeTemplateAppearance(bannerAppearanceCreateFromParcel, textAppearanceCreateFromParcel, textAppearanceCreateFromParcel2, textAppearanceCreateFromParcel3, textAppearanceCreateFromParcel4, textAppearanceCreateFromParcel5, textAppearanceCreateFromParcel6, textAppearanceCreateFromParcel7, creator2.createFromParcel(parcel), creator2.createFromParcel(parcel), ButtonAppearance.CREATOR.createFromParcel(parcel), RatingAppearance.CREATOR.createFromParcel(parcel), null);
        }

        @Override // android.os.Parcelable.Creator
        public final NativeTemplateAppearance[] newArray(int i3) {
            return new NativeTemplateAppearance[i3];
        }
    }

    private NativeTemplateAppearance(BannerAppearance bannerAppearance, TextAppearance textAppearance, TextAppearance textAppearance2, TextAppearance textAppearance3, TextAppearance textAppearance4, TextAppearance textAppearance5, TextAppearance textAppearance6, TextAppearance textAppearance7, ImageAppearance imageAppearance, ImageAppearance imageAppearance2, ButtonAppearance buttonAppearance, RatingAppearance ratingAppearance) {
        this.bannerAppearance = bannerAppearance;
        this.ageAppearance = textAppearance;
        this.bodyAppearance = textAppearance2;
        this.domainAppearance = textAppearance3;
        this.reviewCountAppearance = textAppearance4;
        this.sponsoredAppearance = textAppearance5;
        this.titleAppearance = textAppearance6;
        this.warningAppearance = textAppearance7;
        this.faviconAppearance = imageAppearance;
        this.imageAppearance = imageAppearance2;
        this.callToActionAppearance = buttonAppearance;
        this.ratingAppearance = ratingAppearance;
    }

    public /* synthetic */ NativeTemplateAppearance(BannerAppearance bannerAppearance, TextAppearance textAppearance, TextAppearance textAppearance2, TextAppearance textAppearance3, TextAppearance textAppearance4, TextAppearance textAppearance5, TextAppearance textAppearance6, TextAppearance textAppearance7, ImageAppearance imageAppearance, ImageAppearance imageAppearance2, ButtonAppearance buttonAppearance, RatingAppearance ratingAppearance, DefaultConstructorMarker defaultConstructorMarker) {
        this(bannerAppearance, textAppearance, textAppearance2, textAppearance3, textAppearance4, textAppearance5, textAppearance6, textAppearance7, imageAppearance, imageAppearance2, buttonAppearance, ratingAppearance);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.m151739e(NativeTemplateAppearance.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.m151742h(other, "null cannot be cast to non-null type com.yandex.mobile.ads.nativeads.template.appearance.NativeTemplateAppearance");
        NativeTemplateAppearance nativeTemplateAppearance = (NativeTemplateAppearance) other;
        if (Intrinsics.m151739e(getBannerAppearance(), nativeTemplateAppearance.getBannerAppearance()) && Intrinsics.m151739e(getAgeAppearance(), nativeTemplateAppearance.getAgeAppearance()) && Intrinsics.m151739e(getBodyAppearance(), nativeTemplateAppearance.getBodyAppearance()) && Intrinsics.m151739e(getDomainAppearance(), nativeTemplateAppearance.getDomainAppearance()) && Intrinsics.m151739e(getReviewCountAppearance(), nativeTemplateAppearance.getReviewCountAppearance()) && Intrinsics.m151739e(getSponsoredAppearance(), nativeTemplateAppearance.getSponsoredAppearance()) && Intrinsics.m151739e(getTitleAppearance(), nativeTemplateAppearance.getTitleAppearance()) && Intrinsics.m151739e(getWarningAppearance(), nativeTemplateAppearance.getWarningAppearance()) && Intrinsics.m151739e(getFaviconAppearance(), nativeTemplateAppearance.getFaviconAppearance()) && Intrinsics.m151739e(getImageAppearance(), nativeTemplateAppearance.getImageAppearance()) && Intrinsics.m151739e(getCallToActionAppearance(), nativeTemplateAppearance.getCallToActionAppearance())) {
            return Intrinsics.m151739e(getRatingAppearance(), nativeTemplateAppearance.getRatingAppearance());
        }
        return false;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22459sr
    @NotNull
    public TextAppearance getAgeAppearance() {
        return this.ageAppearance;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22459sr
    @NotNull
    public BannerAppearance getBannerAppearance() {
        return this.bannerAppearance;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22459sr
    @NotNull
    public TextAppearance getBodyAppearance() {
        return this.bodyAppearance;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22459sr
    @NotNull
    public ButtonAppearance getCallToActionAppearance() {
        return this.callToActionAppearance;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22459sr
    @NotNull
    public TextAppearance getDomainAppearance() {
        return this.domainAppearance;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22459sr
    @NotNull
    public ImageAppearance getFaviconAppearance() {
        return this.faviconAppearance;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22459sr
    @NotNull
    public ImageAppearance getImageAppearance() {
        return this.imageAppearance;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22459sr
    @NotNull
    public RatingAppearance getRatingAppearance() {
        return this.ratingAppearance;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22459sr
    @NotNull
    public TextAppearance getReviewCountAppearance() {
        return this.reviewCountAppearance;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22459sr
    @NotNull
    public TextAppearance getSponsoredAppearance() {
        return this.sponsoredAppearance;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22459sr
    @NotNull
    public TextAppearance getTitleAppearance() {
        return this.titleAppearance;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22459sr
    @NotNull
    public TextAppearance getWarningAppearance() {
        return this.warningAppearance;
    }

    public int hashCode() {
        return getRatingAppearance().hashCode() + ((getCallToActionAppearance().hashCode() + ((getImageAppearance().hashCode() + ((getFaviconAppearance().hashCode() + ((getWarningAppearance().hashCode() + ((getTitleAppearance().hashCode() + ((getSponsoredAppearance().hashCode() + ((getReviewCountAppearance().hashCode() + ((getDomainAppearance().hashCode() + ((getBodyAppearance().hashCode() + ((getAgeAppearance().hashCode() + (getBannerAppearance().hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        this.bannerAppearance.writeToParcel(parcel, flags);
        this.ageAppearance.writeToParcel(parcel, flags);
        this.bodyAppearance.writeToParcel(parcel, flags);
        this.domainAppearance.writeToParcel(parcel, flags);
        this.reviewCountAppearance.writeToParcel(parcel, flags);
        this.sponsoredAppearance.writeToParcel(parcel, flags);
        this.titleAppearance.writeToParcel(parcel, flags);
        this.warningAppearance.writeToParcel(parcel, flags);
        this.faviconAppearance.writeToParcel(parcel, flags);
        this.imageAppearance.writeToParcel(parcel, flags);
        this.callToActionAppearance.writeToParcel(parcel, flags);
        this.ratingAppearance.writeToParcel(parcel, flags);
    }
}
