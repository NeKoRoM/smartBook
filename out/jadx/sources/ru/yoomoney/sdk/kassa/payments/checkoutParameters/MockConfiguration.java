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

/* JADX INFO: loaded from: classes.dex */
@Parcelize
@Keep
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\u0019\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0005\u001a\u00020\u00068\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\""}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/checkoutParameters/MockConfiguration;", "Landroid/os/Parcelable;", "completeWithError", "", "paymentAuthPassed", "linkedCardsCount", "", "serviceFee", "Lru/yoomoney/sdk/kassa/payments/checkoutParameters/Amount;", "(ZZILru/yoomoney/sdk/kassa/payments/checkoutParameters/Amount;)V", "getCompleteWithError", "()Z", "getLinkedCardsCount", "()I", "getPaymentAuthPassed", "getServiceFee", "()Lru/yoomoney/sdk/kassa/payments/checkoutParameters/Amount;", "component1", "component2", "component3", "component4", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SuppressLint({"ParcelCreator"})
public final /* data */ class MockConfiguration implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<MockConfiguration> CREATOR = new C27017a();
    private final boolean completeWithError;
    private final int linkedCardsCount;
    private final boolean paymentAuthPassed;

    @Nullable
    private final Amount serviceFee;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.checkoutParameters.MockConfiguration$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class C27017a implements Parcelable.Creator<MockConfiguration> {
        @Override // android.os.Parcelable.Creator
        public final MockConfiguration createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new MockConfiguration(parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt(), parcel.readInt() == 0 ? null : Amount.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final MockConfiguration[] newArray(int i3) {
            return new MockConfiguration[i3];
        }
    }

    @JvmOverloads
    @Keep
    public MockConfiguration() {
        this(false, false, 0, null, 15, null);
    }

    @JvmOverloads
    @Keep
    public MockConfiguration(boolean z2) {
        this(z2, false, 0, null, 14, null);
    }

    @JvmOverloads
    @Keep
    public MockConfiguration(boolean z2, boolean z3) {
        this(z2, z3, 0, null, 12, null);
    }

    @JvmOverloads
    @Keep
    public MockConfiguration(boolean z2, boolean z3, int i3) {
        this(z2, z3, i3, null, 8, null);
    }

    @JvmOverloads
    @Keep
    public MockConfiguration(boolean z2, boolean z3, int i3, @Nullable Amount amount) {
        this.completeWithError = z2;
        this.paymentAuthPassed = z3;
        this.linkedCardsCount = i3;
        this.serviceFee = amount;
    }

    public /* synthetic */ MockConfiguration(boolean z2, boolean z3, int i3, Amount amount, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? false : z2, (i4 & 2) != 0 ? false : z3, (i4 & 4) != 0 ? 1 : i3, (i4 & 8) != 0 ? null : amount);
    }

    public static /* synthetic */ MockConfiguration copy$default(MockConfiguration mockConfiguration, boolean z2, boolean z3, int i3, Amount amount, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            z2 = mockConfiguration.completeWithError;
        }
        if ((i4 & 2) != 0) {
            z3 = mockConfiguration.paymentAuthPassed;
        }
        if ((i4 & 4) != 0) {
            i3 = mockConfiguration.linkedCardsCount;
        }
        if ((i4 & 8) != 0) {
            amount = mockConfiguration.serviceFee;
        }
        return mockConfiguration.copy(z2, z3, i3, amount);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getCompleteWithError() {
        return this.completeWithError;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getPaymentAuthPassed() {
        return this.paymentAuthPassed;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getLinkedCardsCount() {
        return this.linkedCardsCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Amount getServiceFee() {
        return this.serviceFee;
    }

    @NotNull
    public final MockConfiguration copy(boolean completeWithError, boolean paymentAuthPassed, int linkedCardsCount, @Nullable Amount serviceFee) {
        return new MockConfiguration(completeWithError, paymentAuthPassed, linkedCardsCount, serviceFee);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MockConfiguration)) {
            return false;
        }
        MockConfiguration mockConfiguration = (MockConfiguration) other;
        return this.completeWithError == mockConfiguration.completeWithError && this.paymentAuthPassed == mockConfiguration.paymentAuthPassed && this.linkedCardsCount == mockConfiguration.linkedCardsCount && Intrinsics.m151739e(this.serviceFee, mockConfiguration.serviceFee);
    }

    @Keep
    public final boolean getCompleteWithError() {
        return this.completeWithError;
    }

    @Keep
    public final int getLinkedCardsCount() {
        return this.linkedCardsCount;
    }

    @Keep
    public final boolean getPaymentAuthPassed() {
        return this.paymentAuthPassed;
    }

    @Keep
    @Nullable
    public final Amount getServiceFee() {
        return this.serviceFee;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public int hashCode() {
        boolean z2 = this.completeWithError;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i3 = r2 * 31;
        boolean z3 = this.paymentAuthPassed;
        int i4 = (this.linkedCardsCount + ((i3 + (z3 ? 1 : z3)) * 31)) * 31;
        Amount amount = this.serviceFee;
        return i4 + (amount == null ? 0 : amount.hashCode());
    }

    @NotNull
    public String toString() {
        return "MockConfiguration(completeWithError=" + this.completeWithError + ", paymentAuthPassed=" + this.paymentAuthPassed + ", linkedCardsCount=" + this.linkedCardsCount + ", serviceFee=" + this.serviceFee + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        parcel.writeInt(this.completeWithError ? 1 : 0);
        parcel.writeInt(this.paymentAuthPassed ? 1 : 0);
        parcel.writeInt(this.linkedCardsCount);
        Amount amount = this.serviceFee;
        if (amount == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            amount.writeToParcel(parcel, flags);
        }
    }
}
