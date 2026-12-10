package ru.yoomoney.sdk.kassa.payments.checkoutParameters;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.kassa.payments.p472ui.color.ColorScheme;

/* JADX INFO: loaded from: classes6.dex */
@Parcelize
@Keep
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\u0019\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000fHÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001b"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/checkoutParameters/UiParameters;", "Landroid/os/Parcelable;", "showLogo", "", "colorScheme", "Lru/yoomoney/sdk/kassa/payments/ui/color/ColorScheme;", "(ZLru/yoomoney/sdk/kassa/payments/ui/color/ColorScheme;)V", "getColorScheme", "()Lru/yoomoney/sdk/kassa/payments/ui/color/ColorScheme;", "getShowLogo", "()Z", "component1", "component2", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SuppressLint({"ParcelCreator"})
public final /* data */ class UiParameters implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<UiParameters> CREATOR = new C27021a();

    @Keep
    @NotNull
    private final ColorScheme colorScheme;

    @Keep
    private final boolean showLogo;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.checkoutParameters.UiParameters$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C27021a implements Parcelable.Creator<UiParameters> {
        @Override // android.os.Parcelable.Creator
        public final UiParameters createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new UiParameters(parcel.readInt() != 0, (ColorScheme) parcel.readParcelable(UiParameters.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        public final UiParameters[] newArray(int i3) {
            return new UiParameters[i3];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    @Keep
    public UiParameters() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    @Keep
    public UiParameters(boolean z2) {
        this(z2, null, 2, 0 == true ? 1 : 0);
    }

    @JvmOverloads
    @Keep
    public UiParameters(boolean z2, @NotNull ColorScheme colorScheme) {
        Intrinsics.m151744j(colorScheme, "colorScheme");
        this.showLogo = z2;
        this.colorScheme = colorScheme;
    }

    public /* synthetic */ UiParameters(boolean z2, ColorScheme colorScheme, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? true : z2, (i3 & 2) != 0 ? ColorScheme.INSTANCE.getDefaultScheme() : colorScheme);
    }

    public static /* synthetic */ UiParameters copy$default(UiParameters uiParameters, boolean z2, ColorScheme colorScheme, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = uiParameters.showLogo;
        }
        if ((i3 & 2) != 0) {
            colorScheme = uiParameters.colorScheme;
        }
        return uiParameters.copy(z2, colorScheme);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShowLogo() {
        return this.showLogo;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ColorScheme getColorScheme() {
        return this.colorScheme;
    }

    @NotNull
    public final UiParameters copy(boolean showLogo, @NotNull ColorScheme colorScheme) {
        Intrinsics.m151744j(colorScheme, "colorScheme");
        return new UiParameters(showLogo, colorScheme);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UiParameters)) {
            return false;
        }
        UiParameters uiParameters = (UiParameters) other;
        return this.showLogo == uiParameters.showLogo && Intrinsics.m151739e(this.colorScheme, uiParameters.colorScheme);
    }

    @NotNull
    public final ColorScheme getColorScheme() {
        return this.colorScheme;
    }

    public final boolean getShowLogo() {
        return this.showLogo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    public int hashCode() {
        boolean z2 = this.showLogo;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        return this.colorScheme.hashCode() + (r2 * 31);
    }

    @NotNull
    public String toString() {
        return "UiParameters(showLogo=" + this.showLogo + ", colorScheme=" + this.colorScheme + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        parcel.writeInt(this.showLogo ? 1 : 0);
        parcel.writeParcelable(this.colorScheme, flags);
    }
}
