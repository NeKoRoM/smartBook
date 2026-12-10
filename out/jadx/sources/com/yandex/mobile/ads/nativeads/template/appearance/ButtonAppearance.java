package com.yandex.mobile.ads.nativeads.template.appearance;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.mobile.ads.impl.u41;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001(J\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000b\u0010\nJ \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001b\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001a\u0010!\u001a\u00020\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010$\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010\u0019\u001a\u0004\b#\u0010\nR\u001a\u0010'\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010\u0019\u001a\u0004\b&\u0010\n¨\u0006)"}, m150671d2 = {"Lcom/yandex/mobile/ads/nativeads/template/appearance/ButtonAppearance;", "Landroid/os/Parcelable;", "Lcom/yandex/mobile/ads/impl/u41;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lcom/yandex/mobile/ads/nativeads/template/appearance/TextAppearance;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/mobile/ads/nativeads/template/appearance/TextAppearance;", "getTextAppearance", "()Lcom/yandex/mobile/ads/nativeads/template/appearance/TextAppearance;", "textAppearance", "c", "I", "getBorderColor", "borderColor", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "F", "getBorderWidth", "()F", "borderWidth", "e", "getNormalColor", "normalColor", "f", "getPressedColor", "pressedColor", "Builder", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final class ButtonAppearance implements Parcelable, u41 {

    @NotNull
    public static final Parcelable.Creator<ButtonAppearance> CREATOR = new C22928a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final TextAppearance textAppearance;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int borderColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final float borderWidth;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int normalColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int pressedColor;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\bJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\bJ\u0017\u0010\u0013\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m150671d2 = {"Lcom/yandex/mobile/ads/nativeads/template/appearance/ButtonAppearance$Builder;", "", "Lcom/yandex/mobile/ads/nativeads/template/appearance/ButtonAppearance;", "build", "()Lcom/yandex/mobile/ads/nativeads/template/appearance/ButtonAppearance;", "", "borderColor", "setBorderColor", "(I)Lcom/yandex/mobile/ads/nativeads/template/appearance/ButtonAppearance$Builder;", "", "borderWidth", "setBorderWidth", "(F)Lcom/yandex/mobile/ads/nativeads/template/appearance/ButtonAppearance$Builder;", "normalColor", "setNormalColor", "pressedColor", "setPressedColor", "Lcom/yandex/mobile/ads/nativeads/template/appearance/TextAppearance;", "textAppearance", "setTextAppearance", "(Lcom/yandex/mobile/ads/nativeads/template/appearance/TextAppearance;)Lcom/yandex/mobile/ads/nativeads/template/appearance/ButtonAppearance$Builder;", "<init>", "()V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
    @SourceDebugExtension
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private int f162186a;

        /* JADX INFO: renamed from: b */
        private float f162187b;

        /* JADX INFO: renamed from: c */
        private int f162188c;

        /* JADX INFO: renamed from: d */
        private int f162189d;

        /* JADX INFO: renamed from: e */
        @Nullable
        private TextAppearance f162190e;

        @NotNull
        public final ButtonAppearance build() {
            return new ButtonAppearance(this.f162190e, this.f162186a, this.f162187b, this.f162188c, this.f162189d, null);
        }

        @NotNull
        public final Builder setBorderColor(int borderColor) {
            this.f162186a = borderColor;
            return this;
        }

        @NotNull
        public final Builder setBorderWidth(float borderWidth) {
            this.f162187b = borderWidth;
            return this;
        }

        @NotNull
        public final Builder setNormalColor(int normalColor) {
            this.f162188c = normalColor;
            return this;
        }

        @NotNull
        public final Builder setPressedColor(int pressedColor) {
            this.f162189d = pressedColor;
            return this;
        }

        @NotNull
        public final Builder setTextAppearance(@Nullable TextAppearance textAppearance) {
            this.f162190e = textAppearance;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.nativeads.template.appearance.ButtonAppearance$a */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C22928a implements Parcelable.Creator<ButtonAppearance> {
        @Override // android.os.Parcelable.Creator
        public final ButtonAppearance createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new ButtonAppearance(parcel.readInt() == 0 ? null : TextAppearance.CREATOR.createFromParcel(parcel), parcel.readInt(), parcel.readFloat(), parcel.readInt(), parcel.readInt(), null);
        }

        @Override // android.os.Parcelable.Creator
        public final ButtonAppearance[] newArray(int i3) {
            return new ButtonAppearance[i3];
        }
    }

    private ButtonAppearance(TextAppearance textAppearance, int i3, float f3, int i4, int i5) {
        this.textAppearance = textAppearance;
        this.borderColor = i3;
        this.borderWidth = f3;
        this.normalColor = i4;
        this.pressedColor = i5;
    }

    public /* synthetic */ ButtonAppearance(TextAppearance textAppearance, int i3, float f3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(textAppearance, i3, f3, i4, i5);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.m151739e(ButtonAppearance.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.m151742h(other, "null cannot be cast to non-null type com.yandex.mobile.ads.nativeads.template.appearance.ButtonAppearance");
        ButtonAppearance buttonAppearance = (ButtonAppearance) other;
        return Intrinsics.m151739e(getTextAppearance(), buttonAppearance.getTextAppearance()) && getBorderColor() == buttonAppearance.getBorderColor() && getBorderWidth() == buttonAppearance.getBorderWidth() && getNormalColor() == buttonAppearance.getNormalColor() && getPressedColor() == buttonAppearance.getPressedColor();
    }

    @Override // com.yandex.mobile.ads.impl.u41
    public int getBorderColor() {
        return this.borderColor;
    }

    @Override // com.yandex.mobile.ads.impl.u41
    public float getBorderWidth() {
        return this.borderWidth;
    }

    @Override // com.yandex.mobile.ads.impl.u41
    public int getNormalColor() {
        return this.normalColor;
    }

    @Override // com.yandex.mobile.ads.impl.u41
    public int getPressedColor() {
        return this.pressedColor;
    }

    @Override // com.yandex.mobile.ads.impl.u41
    @Nullable
    public TextAppearance getTextAppearance() {
        return this.textAppearance;
    }

    public int hashCode() {
        TextAppearance textAppearance = getTextAppearance();
        return getPressedColor() + ((getNormalColor() + ((Float.floatToIntBits(getBorderWidth()) + ((getBorderColor() + ((textAppearance != null ? textAppearance.hashCode() : 0) * 31)) * 31)) * 31)) * 31);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        TextAppearance textAppearance = this.textAppearance;
        if (textAppearance == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            textAppearance.writeToParcel(parcel, flags);
        }
        parcel.writeInt(this.borderColor);
        parcel.writeFloat(this.borderWidth);
        parcel.writeInt(this.normalColor);
        parcel.writeInt(this.pressedColor);
    }
}
