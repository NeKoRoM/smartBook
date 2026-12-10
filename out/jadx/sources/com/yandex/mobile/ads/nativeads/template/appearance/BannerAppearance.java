package com.yandex.mobile.ads.nativeads.template.appearance;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.mobile.ads.impl.t41;
import com.yandex.mobile.ads.nativeads.template.HorizontalOffset;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001(J\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000b\u0010\nJ \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u001a\u0010\u001e\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\nR\u001a\u0010!\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\nR\u001a\u0010'\u001a\u00020\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006)"}, m150671d2 = {"Lcom/yandex/mobile/ads/nativeads/template/appearance/BannerAppearance;", "Landroid/os/Parcelable;", "Lcom/yandex/mobile/ads/impl/t41;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lcom/yandex/mobile/ads/nativeads/template/HorizontalOffset;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/mobile/ads/nativeads/template/HorizontalOffset;", "getContentPadding", "()Lcom/yandex/mobile/ads/nativeads/template/HorizontalOffset;", "contentPadding", "c", "getImageMargins", "imageMargins", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "I", "getBackgroundColor", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "e", "getBorderColor", "borderColor", "", "f", "F", "getBorderWidth", "()F", "borderWidth", "Builder", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final class BannerAppearance implements Parcelable, t41 {

    @NotNull
    public static final Parcelable.Creator<BannerAppearance> CREATOR = new C22927a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final HorizontalOffset contentPadding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final HorizontalOffset imageMargins;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int backgroundColor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int borderColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final float borderWidth;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0014\u0010\u0012¨\u0006\u0017"}, m150671d2 = {"Lcom/yandex/mobile/ads/nativeads/template/appearance/BannerAppearance$Builder;", "", "Lcom/yandex/mobile/ads/nativeads/template/appearance/BannerAppearance;", "build", "()Lcom/yandex/mobile/ads/nativeads/template/appearance/BannerAppearance;", "", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "setBackgroundColor", "(I)Lcom/yandex/mobile/ads/nativeads/template/appearance/BannerAppearance$Builder;", "borderColor", "setBorderColor", "", "borderWidth", "setBorderWidth", "(F)Lcom/yandex/mobile/ads/nativeads/template/appearance/BannerAppearance$Builder;", "Lcom/yandex/mobile/ads/nativeads/template/HorizontalOffset;", "contentPadding", "setContentPadding", "(Lcom/yandex/mobile/ads/nativeads/template/HorizontalOffset;)Lcom/yandex/mobile/ads/nativeads/template/appearance/BannerAppearance$Builder;", "imageMargins", "setImageMargins", "<init>", "()V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
    @SourceDebugExtension
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private int f162176a;

        /* JADX INFO: renamed from: b */
        private int f162177b;

        /* JADX INFO: renamed from: c */
        private float f162178c;

        /* JADX INFO: renamed from: d */
        @Nullable
        private HorizontalOffset f162179d;

        /* JADX INFO: renamed from: e */
        @Nullable
        private HorizontalOffset f162180e;

        @NotNull
        public final BannerAppearance build() {
            return new BannerAppearance(this.f162179d, this.f162180e, this.f162176a, this.f162177b, this.f162178c, null);
        }

        @NotNull
        public final Builder setBackgroundColor(int backgroundColor) {
            this.f162176a = backgroundColor;
            return this;
        }

        @NotNull
        public final Builder setBorderColor(int borderColor) {
            this.f162177b = borderColor;
            return this;
        }

        @NotNull
        public final Builder setBorderWidth(float borderWidth) {
            this.f162178c = borderWidth;
            return this;
        }

        @NotNull
        public final Builder setContentPadding(@Nullable HorizontalOffset contentPadding) {
            this.f162179d = contentPadding;
            return this;
        }

        @NotNull
        public final Builder setImageMargins(@Nullable HorizontalOffset imageMargins) {
            this.f162180e = imageMargins;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.nativeads.template.appearance.BannerAppearance$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C22927a implements Parcelable.Creator<BannerAppearance> {
        @Override // android.os.Parcelable.Creator
        public final BannerAppearance createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new BannerAppearance(parcel.readInt() == 0 ? null : HorizontalOffset.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? HorizontalOffset.CREATOR.createFromParcel(parcel) : null, parcel.readInt(), parcel.readInt(), parcel.readFloat(), null);
        }

        @Override // android.os.Parcelable.Creator
        public final BannerAppearance[] newArray(int i3) {
            return new BannerAppearance[i3];
        }
    }

    private BannerAppearance(HorizontalOffset horizontalOffset, HorizontalOffset horizontalOffset2, int i3, int i4, float f3) {
        this.contentPadding = horizontalOffset;
        this.imageMargins = horizontalOffset2;
        this.backgroundColor = i3;
        this.borderColor = i4;
        this.borderWidth = f3;
    }

    public /* synthetic */ BannerAppearance(HorizontalOffset horizontalOffset, HorizontalOffset horizontalOffset2, int i3, int i4, float f3, DefaultConstructorMarker defaultConstructorMarker) {
        this(horizontalOffset, horizontalOffset2, i3, i4, f3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.m151739e(BannerAppearance.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.m151742h(other, "null cannot be cast to non-null type com.yandex.mobile.ads.nativeads.template.appearance.BannerAppearance");
        BannerAppearance bannerAppearance = (BannerAppearance) other;
        return Intrinsics.m151739e(getContentPadding(), bannerAppearance.getContentPadding()) && Intrinsics.m151739e(getImageMargins(), bannerAppearance.getImageMargins()) && getBackgroundColor() == bannerAppearance.getBackgroundColor() && getBorderColor() == bannerAppearance.getBorderColor() && getBorderWidth() == bannerAppearance.getBorderWidth();
    }

    @Override // com.yandex.mobile.ads.impl.t41
    public int getBackgroundColor() {
        return this.backgroundColor;
    }

    @Override // com.yandex.mobile.ads.impl.t41
    public int getBorderColor() {
        return this.borderColor;
    }

    @Override // com.yandex.mobile.ads.impl.t41
    public float getBorderWidth() {
        return this.borderWidth;
    }

    @Override // com.yandex.mobile.ads.impl.t41
    @Nullable
    public HorizontalOffset getContentPadding() {
        return this.contentPadding;
    }

    @Override // com.yandex.mobile.ads.impl.t41
    @Nullable
    public HorizontalOffset getImageMargins() {
        return this.imageMargins;
    }

    public int hashCode() {
        HorizontalOffset contentPadding = getContentPadding();
        int iHashCode = (contentPadding != null ? contentPadding.hashCode() : 0) * 31;
        HorizontalOffset imageMargins = getImageMargins();
        return Float.floatToIntBits(getBorderWidth()) + ((getBorderColor() + ((getBackgroundColor() + ((iHashCode + (imageMargins != null ? imageMargins.hashCode() : 0)) * 31)) * 31)) * 31);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        HorizontalOffset horizontalOffset = this.contentPadding;
        if (horizontalOffset == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            horizontalOffset.writeToParcel(parcel, flags);
        }
        HorizontalOffset horizontalOffset2 = this.imageMargins;
        if (horizontalOffset2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            horizontalOffset2.writeToParcel(parcel, flags);
        }
        parcel.writeInt(this.backgroundColor);
        parcel.writeInt(this.borderColor);
        parcel.writeFloat(this.borderWidth);
    }
}
