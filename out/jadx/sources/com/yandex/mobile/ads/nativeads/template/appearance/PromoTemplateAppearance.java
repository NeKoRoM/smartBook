package com.yandex.mobile.ads.nativeads.template.appearance;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, m150671d2 = {"Lcom/yandex/mobile/ads/nativeads/template/appearance/PromoTemplateAppearance;", "Landroid/os/Parcelable;", "", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final class PromoTemplateAppearance implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PromoTemplateAppearance> CREATOR = new C22931a();

    /* JADX INFO: renamed from: b */
    @NotNull
    private final BannerAppearance f162221b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final TextAppearance f162222c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final TextAppearance f162223d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final TextAppearance f162224e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final ImageAppearance f162225f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final ImageAppearance f162226g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final ButtonAppearance f162227h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final ButtonAppearance f162228i;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.nativeads.template.appearance.PromoTemplateAppearance$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C22931a implements Parcelable.Creator<PromoTemplateAppearance> {
        @Override // android.os.Parcelable.Creator
        public final PromoTemplateAppearance createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            BannerAppearance bannerAppearanceCreateFromParcel = BannerAppearance.CREATOR.createFromParcel(parcel);
            Parcelable.Creator<TextAppearance> creator = TextAppearance.CREATOR;
            TextAppearance textAppearanceCreateFromParcel = creator.createFromParcel(parcel);
            TextAppearance textAppearanceCreateFromParcel2 = creator.createFromParcel(parcel);
            TextAppearance textAppearanceCreateFromParcel3 = creator.createFromParcel(parcel);
            Parcelable.Creator<ImageAppearance> creator2 = ImageAppearance.CREATOR;
            ImageAppearance imageAppearanceCreateFromParcel = creator2.createFromParcel(parcel);
            ImageAppearance imageAppearanceCreateFromParcel2 = creator2.createFromParcel(parcel);
            Parcelable.Creator<ButtonAppearance> creator3 = ButtonAppearance.CREATOR;
            return new PromoTemplateAppearance(bannerAppearanceCreateFromParcel, textAppearanceCreateFromParcel, textAppearanceCreateFromParcel2, textAppearanceCreateFromParcel3, imageAppearanceCreateFromParcel, imageAppearanceCreateFromParcel2, creator3.createFromParcel(parcel), creator3.createFromParcel(parcel), 0);
        }

        @Override // android.os.Parcelable.Creator
        public final PromoTemplateAppearance[] newArray(int i3) {
            return new PromoTemplateAppearance[i3];
        }
    }

    private PromoTemplateAppearance(BannerAppearance bannerAppearance, TextAppearance textAppearance, TextAppearance textAppearance2, TextAppearance textAppearance3, ImageAppearance imageAppearance, ImageAppearance imageAppearance2, ButtonAppearance buttonAppearance, ButtonAppearance buttonAppearance2) {
        this.f162221b = bannerAppearance;
        this.f162222c = textAppearance;
        this.f162223d = textAppearance2;
        this.f162224e = textAppearance3;
        this.f162225f = imageAppearance;
        this.f162226g = imageAppearance2;
        this.f162227h = buttonAppearance;
        this.f162228i = buttonAppearance2;
    }

    public /* synthetic */ PromoTemplateAppearance(BannerAppearance bannerAppearance, TextAppearance textAppearance, TextAppearance textAppearance2, TextAppearance textAppearance3, ImageAppearance imageAppearance, ImageAppearance imageAppearance2, ButtonAppearance buttonAppearance, ButtonAppearance buttonAppearance2, int i3) {
        this(bannerAppearance, textAppearance, textAppearance2, textAppearance3, imageAppearance, imageAppearance2, buttonAppearance, buttonAppearance2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.m151739e(PromoTemplateAppearance.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.yandex.mobile.ads.nativeads.template.appearance.PromoTemplateAppearance");
        PromoTemplateAppearance promoTemplateAppearance = (PromoTemplateAppearance) obj;
        if (Intrinsics.m151739e(this.f162221b, promoTemplateAppearance.f162221b) && Intrinsics.m151739e(this.f162222c, promoTemplateAppearance.f162222c) && Intrinsics.m151739e(this.f162223d, promoTemplateAppearance.f162223d) && Intrinsics.m151739e(this.f162224e, promoTemplateAppearance.f162224e) && Intrinsics.m151739e(this.f162225f, promoTemplateAppearance.f162225f) && Intrinsics.m151739e(this.f162226g, promoTemplateAppearance.f162226g) && Intrinsics.m151739e(this.f162227h, promoTemplateAppearance.f162227h)) {
            return Intrinsics.m151739e(this.f162228i, promoTemplateAppearance.f162228i);
        }
        return false;
    }

    public final int hashCode() {
        return this.f162228i.hashCode() + ((this.f162227h.hashCode() + ((this.f162226g.hashCode() + ((this.f162225f.hashCode() + ((this.f162224e.hashCode() + ((this.f162223d.hashCode() + ((this.f162222c.hashCode() + (this.f162221b.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel out, int i3) {
        Intrinsics.m151744j(out, "out");
        this.f162221b.writeToParcel(out, i3);
        this.f162222c.writeToParcel(out, i3);
        this.f162223d.writeToParcel(out, i3);
        this.f162224e.writeToParcel(out, i3);
        this.f162225f.writeToParcel(out, i3);
        this.f162226g.writeToParcel(out, i3);
        this.f162227h.writeToParcel(out, i3);
        this.f162228i.writeToParcel(out, i3);
    }
}
