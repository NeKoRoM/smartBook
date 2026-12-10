package ru.yoomoney.sdk.kassa.payments.checkoutParameters;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Parcelize
@Keep
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0019\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bHÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/checkoutParameters/GooglePayParameters;", "Landroid/os/Parcelable;", "allowedCardNetworks", "", "Lru/yoomoney/sdk/kassa/payments/checkoutParameters/GooglePayCardNetwork;", "(Ljava/util/Set;)V", "getAllowedCardNetworks", "()Ljava/util/Set;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SuppressLint({"ParcelCreator"})
@Deprecated
public final /* data */ class GooglePayParameters implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<GooglePayParameters> CREATOR = new C27015a();

    @Keep
    @NotNull
    private final Set<GooglePayCardNetwork> allowedCardNetworks;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.checkoutParameters.GooglePayParameters$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class C27015a implements Parcelable.Creator<GooglePayParameters> {
        @Override // android.os.Parcelable.Creator
        public final GooglePayParameters createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            int i3 = parcel.readInt();
            LinkedHashSet linkedHashSet = new LinkedHashSet(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                linkedHashSet.add(GooglePayCardNetwork.valueOf(parcel.readString()));
            }
            return new GooglePayParameters(linkedHashSet);
        }

        @Override // android.os.Parcelable.Creator
        public final GooglePayParameters[] newArray(int i3) {
            return new GooglePayParameters[i3];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    @Keep
    public GooglePayParameters() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    @Keep
    public GooglePayParameters(@NotNull Set<? extends GooglePayCardNetwork> allowedCardNetworks) {
        Intrinsics.m151744j(allowedCardNetworks, "allowedCardNetworks");
        this.allowedCardNetworks = allowedCardNetworks;
    }

    public /* synthetic */ GooglePayParameters(Set set, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? SetsKt.m151246i(GooglePayCardNetwork.AMEX, GooglePayCardNetwork.DISCOVER, GooglePayCardNetwork.JCB, GooglePayCardNetwork.VISA, GooglePayCardNetwork.MASTERCARD) : set);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GooglePayParameters copy$default(GooglePayParameters googlePayParameters, Set set, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            set = googlePayParameters.allowedCardNetworks;
        }
        return googlePayParameters.copy(set);
    }

    @NotNull
    public final Set<GooglePayCardNetwork> component1() {
        return this.allowedCardNetworks;
    }

    @NotNull
    public final GooglePayParameters copy(@NotNull Set<? extends GooglePayCardNetwork> allowedCardNetworks) {
        Intrinsics.m151744j(allowedCardNetworks, "allowedCardNetworks");
        return new GooglePayParameters(allowedCardNetworks);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GooglePayParameters) && Intrinsics.m151739e(this.allowedCardNetworks, ((GooglePayParameters) other).allowedCardNetworks);
    }

    @NotNull
    public final Set<GooglePayCardNetwork> getAllowedCardNetworks() {
        return this.allowedCardNetworks;
    }

    public int hashCode() {
        return this.allowedCardNetworks.hashCode();
    }

    @NotNull
    public String toString() {
        return "GooglePayParameters(allowedCardNetworks=" + this.allowedCardNetworks + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        Set<GooglePayCardNetwork> set = this.allowedCardNetworks;
        parcel.writeInt(set.size());
        Iterator<GooglePayCardNetwork> it = set.iterator();
        while (it.hasNext()) {
            parcel.writeString(it.next().name());
        }
    }
}
