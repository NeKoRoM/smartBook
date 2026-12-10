package com.yandex.mobile.ads.nativeads.template.appearance;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.mobile.ads.impl.z41;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001%J\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000b\u0010\nJ \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001a\u0010\u001b\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u001d\u0010\nR\u001c\u0010$\u001a\u0004\u0018\u00010\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006&"}, m150671d2 = {"Lcom/yandex/mobile/ads/nativeads/template/appearance/TextAppearance;", "Landroid/os/Parcelable;", "Lcom/yandex/mobile/ads/impl/z41;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getTextColor", "textColor", "", "c", "F", "getTextSize", "()F", "textSize", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getFontStyle", TtmlNode.ATTR_TTS_FONT_STYLE, "", "e", "Ljava/lang/String;", "getFontFamilyName", "()Ljava/lang/String;", "fontFamilyName", "Builder", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final class TextAppearance implements Parcelable, z41 {

    @NotNull
    public static final Parcelable.Creator<TextAppearance> CREATOR = new C22933a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int textColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final float textSize;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int fontStyle;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private final String fontFamilyName;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\b¨\u0006\u0015"}, m150671d2 = {"Lcom/yandex/mobile/ads/nativeads/template/appearance/TextAppearance$Builder;", "", "Lcom/yandex/mobile/ads/nativeads/template/appearance/TextAppearance;", "build", "()Lcom/yandex/mobile/ads/nativeads/template/appearance/TextAppearance;", "", "textColor", "setTextColor", "(I)Lcom/yandex/mobile/ads/nativeads/template/appearance/TextAppearance$Builder;", "", "textSize", "setTextSize", "(F)Lcom/yandex/mobile/ads/nativeads/template/appearance/TextAppearance$Builder;", "", "fontFamilyName", "setFontFamilyName", "(Ljava/lang/String;)Lcom/yandex/mobile/ads/nativeads/template/appearance/TextAppearance$Builder;", TtmlNode.ATTR_TTS_FONT_STYLE, "setFontStyle", "<init>", "()V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
    @SourceDebugExtension
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private int f162237a;

        /* JADX INFO: renamed from: b */
        private float f162238b;

        /* JADX INFO: renamed from: c */
        private int f162239c;

        /* JADX INFO: renamed from: d */
        @Nullable
        private String f162240d;

        @NotNull
        public final TextAppearance build() {
            return new TextAppearance(this.f162237a, this.f162238b, this.f162239c, this.f162240d, null);
        }

        @NotNull
        public final Builder setFontFamilyName(@Nullable String fontFamilyName) {
            this.f162240d = fontFamilyName;
            return this;
        }

        @NotNull
        public final Builder setFontStyle(int fontStyle) {
            this.f162239c = fontStyle;
            return this;
        }

        @NotNull
        public final Builder setTextColor(int textColor) {
            this.f162237a = textColor;
            return this;
        }

        @NotNull
        public final Builder setTextSize(float textSize) {
            this.f162238b = textSize;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.nativeads.template.appearance.TextAppearance$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C22933a implements Parcelable.Creator<TextAppearance> {
        @Override // android.os.Parcelable.Creator
        public final TextAppearance createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new TextAppearance(parcel.readInt(), parcel.readFloat(), parcel.readInt(), parcel.readString(), null);
        }

        @Override // android.os.Parcelable.Creator
        public final TextAppearance[] newArray(int i3) {
            return new TextAppearance[i3];
        }
    }

    private TextAppearance(int i3, float f3, int i4, String str) {
        this.textColor = i3;
        this.textSize = f3;
        this.fontStyle = i4;
        this.fontFamilyName = str;
    }

    public /* synthetic */ TextAppearance(int i3, float f3, int i4, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3, f3, i4, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.m151739e(TextAppearance.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.m151742h(other, "null cannot be cast to non-null type com.yandex.mobile.ads.nativeads.template.appearance.TextAppearance");
        TextAppearance textAppearance = (TextAppearance) other;
        if (getTextColor() == textAppearance.getTextColor() && getTextSize() == textAppearance.getTextSize() && getFontStyle() == textAppearance.getFontStyle()) {
            return Intrinsics.m151739e(getFontFamilyName(), textAppearance.getFontFamilyName());
        }
        return false;
    }

    @Override // com.yandex.mobile.ads.impl.z41
    @Nullable
    public String getFontFamilyName() {
        return this.fontFamilyName;
    }

    @Override // com.yandex.mobile.ads.impl.z41
    public int getFontStyle() {
        return this.fontStyle;
    }

    @Override // com.yandex.mobile.ads.impl.z41
    public int getTextColor() {
        return this.textColor;
    }

    @Override // com.yandex.mobile.ads.impl.z41
    public float getTextSize() {
        return this.textSize;
    }

    public int hashCode() {
        int fontStyle = (getFontStyle() + ((Float.floatToIntBits(getTextSize()) + (getTextColor() * 31)) * 31)) * 31;
        String fontFamilyName = getFontFamilyName();
        return fontStyle + (fontFamilyName != null ? fontFamilyName.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        parcel.writeInt(this.textColor);
        parcel.writeFloat(this.textSize);
        parcel.writeInt(this.fontStyle);
        parcel.writeString(this.fontFamilyName);
    }
}
