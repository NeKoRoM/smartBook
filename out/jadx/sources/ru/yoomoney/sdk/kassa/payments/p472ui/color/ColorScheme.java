package ru.yoomoney.sdk.kassa.payments.p472ui.color;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.ColorInt;
import androidx.annotation.Keep;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
@Parcelize
@Keep
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0011\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/ui/color/ColorScheme;", "Landroid/os/Parcelable;", "primaryColor", "", "(I)V", "getPrimaryColor", "()I", "describeContents", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SuppressLint({"ParcelCreator"})
public class ColorScheme implements Parcelable {

    @Keep
    private final int primaryColor;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<ColorScheme> CREATOR = new Creator();
    private static final int defaultPrimaryColor = Color.rgb(0, InterfaceC13347c3.d.b.f99519j, PsExtractor.VIDEO_STREAM_MASK);
    private static final int legacyPrimaryColor = Color.rgb(255, 219, 77);

    /* JADX INFO: loaded from: classes.dex */
    @Keep
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\b\u001a\u00020\tH\u0007J\b\u0010\n\u001a\u00020\tH\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/ui/color/ColorScheme$Companion;", "", "()V", "defaultPrimaryColor", "", "getDefaultPrimaryColor", "()I", "legacyPrimaryColor", "getDefaultScheme", "Lru/yoomoney/sdk/kassa/payments/ui/color/ColorScheme;", "getLegacyScheme", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getDefaultPrimaryColor() {
            return ColorScheme.defaultPrimaryColor;
        }

        @JvmStatic
        @Keep
        @NotNull
        public final ColorScheme getDefaultScheme() {
            return new ColorScheme(getDefaultPrimaryColor());
        }

        @JvmStatic
        @Keep
        @NotNull
        public final ColorScheme getLegacyScheme() {
            return new ColorScheme(ColorScheme.legacyPrimaryColor);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Creator implements Parcelable.Creator<ColorScheme> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ColorScheme createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new ColorScheme(parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ColorScheme[] newArray(int i3) {
            return new ColorScheme[i3];
        }
    }

    @Keep
    public ColorScheme(@ColorInt int i3) {
        this.primaryColor = i3;
    }

    @JvmStatic
    @Keep
    @NotNull
    public static final ColorScheme getDefaultScheme() {
        return INSTANCE.getDefaultScheme();
    }

    @JvmStatic
    @Keep
    @NotNull
    public static final ColorScheme getLegacyScheme() {
        return INSTANCE.getLegacyScheme();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final int getPrimaryColor() {
        return this.primaryColor;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        parcel.writeInt(this.primaryColor);
    }
}
