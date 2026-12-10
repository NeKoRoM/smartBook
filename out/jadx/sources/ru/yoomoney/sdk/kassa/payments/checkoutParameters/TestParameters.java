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
import p000a.C0245y;

/* JADX INFO: loaded from: classes13.dex */
@Parcelize
@Keep
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\nHÆ\u0003J=\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\u0013\u0010\u001d\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\u001cHÖ\u0001J\t\u0010!\u001a\u00020\nHÖ\u0001J\u0019\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001cHÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006'"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/checkoutParameters/TestParameters;", "Landroid/os/Parcelable;", "showLogs", "", "googlePayTestEnvironment", "mockConfiguration", "Lru/yoomoney/sdk/kassa/payments/checkoutParameters/MockConfiguration;", "hostParameters", "Lru/yoomoney/sdk/kassa/payments/checkoutParameters/HostParameters;", "yandexClientId", "", "(ZZLru/yoomoney/sdk/kassa/payments/checkoutParameters/MockConfiguration;Lru/yoomoney/sdk/kassa/payments/checkoutParameters/HostParameters;Ljava/lang/String;)V", "getGooglePayTestEnvironment", "()Z", "getHostParameters", "()Lru/yoomoney/sdk/kassa/payments/checkoutParameters/HostParameters;", "getMockConfiguration", "()Lru/yoomoney/sdk/kassa/payments/checkoutParameters/MockConfiguration;", "getShowLogs", "getYandexClientId", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SuppressLint({"ParcelCreator"})
public final /* data */ class TestParameters implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<TestParameters> CREATOR = new C27020a();

    @Keep
    private final boolean googlePayTestEnvironment;

    @Keep
    @NotNull
    private final HostParameters hostParameters;

    @Keep
    @Nullable
    private final MockConfiguration mockConfiguration;

    @Keep
    private final boolean showLogs;

    @Keep
    @NotNull
    private final String yandexClientId;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.checkoutParameters.TestParameters$a */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C27020a implements Parcelable.Creator<TestParameters> {
        @Override // android.os.Parcelable.Creator
        public final TestParameters createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new TestParameters(parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() == 0 ? null : MockConfiguration.CREATOR.createFromParcel(parcel), HostParameters.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final TestParameters[] newArray(int i3) {
            return new TestParameters[i3];
        }
    }

    @JvmOverloads
    @Keep
    public TestParameters() {
        this(false, false, null, null, null, 31, null);
    }

    @JvmOverloads
    @Keep
    public TestParameters(boolean z2) {
        this(z2, false, null, null, null, 30, null);
    }

    @JvmOverloads
    @Keep
    public TestParameters(boolean z2, boolean z3) {
        this(z2, z3, null, null, null, 28, null);
    }

    @JvmOverloads
    @Keep
    public TestParameters(boolean z2, boolean z3, @Nullable MockConfiguration mockConfiguration) {
        this(z2, z3, mockConfiguration, null, null, 24, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    @Keep
    public TestParameters(boolean z2, boolean z3, @Nullable MockConfiguration mockConfiguration, @NotNull HostParameters hostParameters) {
        this(z2, z3, mockConfiguration, hostParameters, null, 16, null);
        Intrinsics.m151744j(hostParameters, "hostParameters");
    }

    @JvmOverloads
    @Keep
    public TestParameters(boolean z2, boolean z3, @Nullable MockConfiguration mockConfiguration, @NotNull HostParameters hostParameters, @NotNull String yandexClientId) {
        Intrinsics.m151744j(hostParameters, "hostParameters");
        Intrinsics.m151744j(yandexClientId, "yandexClientId");
        this.showLogs = z2;
        this.googlePayTestEnvironment = z3;
        this.mockConfiguration = mockConfiguration;
        this.hostParameters = hostParameters;
        this.yandexClientId = yandexClientId;
    }

    public /* synthetic */ TestParameters(boolean z2, boolean z3, MockConfiguration mockConfiguration, HostParameters hostParameters, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z2, (i3 & 2) == 0 ? z3 : false, (i3 & 4) != 0 ? null : mockConfiguration, (i3 & 8) != 0 ? new HostParameters(null, null, null, null, 15, null) : hostParameters, (i3 & 16) != 0 ? "80642c11721c49d69d9936de0c265886" : str);
    }

    public static /* synthetic */ TestParameters copy$default(TestParameters testParameters, boolean z2, boolean z3, MockConfiguration mockConfiguration, HostParameters hostParameters, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = testParameters.showLogs;
        }
        if ((i3 & 2) != 0) {
            z3 = testParameters.googlePayTestEnvironment;
        }
        boolean z4 = z3;
        if ((i3 & 4) != 0) {
            mockConfiguration = testParameters.mockConfiguration;
        }
        MockConfiguration mockConfiguration2 = mockConfiguration;
        if ((i3 & 8) != 0) {
            hostParameters = testParameters.hostParameters;
        }
        HostParameters hostParameters2 = hostParameters;
        if ((i3 & 16) != 0) {
            str = testParameters.yandexClientId;
        }
        return testParameters.copy(z2, z4, mockConfiguration2, hostParameters2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShowLogs() {
        return this.showLogs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getGooglePayTestEnvironment() {
        return this.googlePayTestEnvironment;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MockConfiguration getMockConfiguration() {
        return this.mockConfiguration;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final HostParameters getHostParameters() {
        return this.hostParameters;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getYandexClientId() {
        return this.yandexClientId;
    }

    @NotNull
    public final TestParameters copy(boolean showLogs, boolean googlePayTestEnvironment, @Nullable MockConfiguration mockConfiguration, @NotNull HostParameters hostParameters, @NotNull String yandexClientId) {
        Intrinsics.m151744j(hostParameters, "hostParameters");
        Intrinsics.m151744j(yandexClientId, "yandexClientId");
        return new TestParameters(showLogs, googlePayTestEnvironment, mockConfiguration, hostParameters, yandexClientId);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TestParameters)) {
            return false;
        }
        TestParameters testParameters = (TestParameters) other;
        return this.showLogs == testParameters.showLogs && this.googlePayTestEnvironment == testParameters.googlePayTestEnvironment && Intrinsics.m151739e(this.mockConfiguration, testParameters.mockConfiguration) && Intrinsics.m151739e(this.hostParameters, testParameters.hostParameters) && Intrinsics.m151739e(this.yandexClientId, testParameters.yandexClientId);
    }

    public final boolean getGooglePayTestEnvironment() {
        return this.googlePayTestEnvironment;
    }

    @NotNull
    public final HostParameters getHostParameters() {
        return this.hostParameters;
    }

    @Nullable
    public final MockConfiguration getMockConfiguration() {
        return this.mockConfiguration;
    }

    public final boolean getShowLogs() {
        return this.showLogs;
    }

    @NotNull
    public final String getYandexClientId() {
        return this.yandexClientId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    public int hashCode() {
        boolean z2 = this.showLogs;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i3 = r2 * 31;
        boolean z3 = this.googlePayTestEnvironment;
        int i4 = (i3 + (z3 ? 1 : z3)) * 31;
        MockConfiguration mockConfiguration = this.mockConfiguration;
        return this.yandexClientId.hashCode() + ((this.hostParameters.hashCode() + ((i4 + (mockConfiguration == null ? 0 : mockConfiguration.hashCode())) * 31)) * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("TestParameters(showLogs=");
        sb.append(this.showLogs);
        sb.append(", googlePayTestEnvironment=");
        sb.append(this.googlePayTestEnvironment);
        sb.append(", mockConfiguration=");
        sb.append(this.mockConfiguration);
        sb.append(", hostParameters=");
        sb.append(this.hostParameters);
        sb.append(", yandexClientId=");
        return C0245y.m153a(sb, this.yandexClientId, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        parcel.writeInt(this.showLogs ? 1 : 0);
        parcel.writeInt(this.googlePayTestEnvironment ? 1 : 0);
        MockConfiguration mockConfiguration = this.mockConfiguration;
        if (mockConfiguration == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mockConfiguration.writeToParcel(parcel, flags);
        }
        this.hostParameters.writeToParcel(parcel, flags);
        parcel.writeString(this.yandexClientId);
    }
}
