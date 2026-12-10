package ru.yoomoney.sdk.auth.api.enrollment.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.threeten.p424bp.OffsetDateTime;
import ru.yoomoney.sdk.auth.api.model.CountryCallingCode;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003JC\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00078\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00058\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006\""}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/enrollment/model/EnrollmentProcessSetPhone;", "Lru/yoomoney/sdk/auth/api/enrollment/model/EnrollmentProcess;", "id", "", "expireAt", "Lorg/threeten/bp/OffsetDateTime;", "addToBackStack", "", "countryCallingCodes", "", "Lru/yoomoney/sdk/auth/api/model/CountryCallingCode;", "prefilledPhone", "(Ljava/lang/String;Lorg/threeten/bp/OffsetDateTime;ZLjava/util/List;Ljava/lang/String;)V", "getAddToBackStack", "()Z", "getCountryCallingCodes", "()Ljava/util/List;", "getExpireAt", "()Lorg/threeten/bp/OffsetDateTime;", "getId", "()Ljava/lang/String;", "getPrefilledPhone", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class EnrollmentProcessSetPhone extends EnrollmentProcess {

    @SerializedName("addToBackStack")
    private final boolean addToBackStack;

    @SerializedName("countryCallingCodes")
    @NotNull
    private final List<CountryCallingCode> countryCallingCodes;

    @SerializedName("expireAt")
    @NotNull
    private final OffsetDateTime expireAt;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("prefilledPhone")
    @Nullable
    private final String prefilledPhone;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnrollmentProcessSetPhone(@NotNull String id, @NotNull OffsetDateTime expireAt, boolean z2, @NotNull List<CountryCallingCode> countryCallingCodes, @Nullable String str) {
        super(null);
        Intrinsics.m151744j(id, "id");
        Intrinsics.m151744j(expireAt, "expireAt");
        Intrinsics.m151744j(countryCallingCodes, "countryCallingCodes");
        this.id = id;
        this.expireAt = expireAt;
        this.addToBackStack = z2;
        this.countryCallingCodes = countryCallingCodes;
        this.prefilledPhone = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EnrollmentProcessSetPhone copy$default(EnrollmentProcessSetPhone enrollmentProcessSetPhone, String str, OffsetDateTime offsetDateTime, boolean z2, List list, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = enrollmentProcessSetPhone.getId();
        }
        if ((i3 & 2) != 0) {
            offsetDateTime = enrollmentProcessSetPhone.getExpireAt();
        }
        OffsetDateTime offsetDateTime2 = offsetDateTime;
        if ((i3 & 4) != 0) {
            z2 = enrollmentProcessSetPhone.getAddToBackStack();
        }
        boolean z3 = z2;
        if ((i3 & 8) != 0) {
            list = enrollmentProcessSetPhone.countryCallingCodes;
        }
        List list2 = list;
        if ((i3 & 16) != 0) {
            str2 = enrollmentProcessSetPhone.prefilledPhone;
        }
        return enrollmentProcessSetPhone.copy(str, offsetDateTime2, z3, list2, str2);
    }

    @NotNull
    public final String component1() {
        return getId();
    }

    @NotNull
    public final OffsetDateTime component2() {
        return getExpireAt();
    }

    public final boolean component3() {
        return getAddToBackStack();
    }

    @NotNull
    public final List<CountryCallingCode> component4() {
        return this.countryCallingCodes;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPrefilledPhone() {
        return this.prefilledPhone;
    }

    @NotNull
    public final EnrollmentProcessSetPhone copy(@NotNull String id, @NotNull OffsetDateTime expireAt, boolean addToBackStack, @NotNull List<CountryCallingCode> countryCallingCodes, @Nullable String prefilledPhone) {
        Intrinsics.m151744j(id, "id");
        Intrinsics.m151744j(expireAt, "expireAt");
        Intrinsics.m151744j(countryCallingCodes, "countryCallingCodes");
        return new EnrollmentProcessSetPhone(id, expireAt, addToBackStack, countryCallingCodes, prefilledPhone);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnrollmentProcessSetPhone)) {
            return false;
        }
        EnrollmentProcessSetPhone enrollmentProcessSetPhone = (EnrollmentProcessSetPhone) other;
        return Intrinsics.m151739e(getId(), enrollmentProcessSetPhone.getId()) && Intrinsics.m151739e(getExpireAt(), enrollmentProcessSetPhone.getExpireAt()) && getAddToBackStack() == enrollmentProcessSetPhone.getAddToBackStack() && Intrinsics.m151739e(this.countryCallingCodes, enrollmentProcessSetPhone.countryCallingCodes) && Intrinsics.m151739e(this.prefilledPhone, enrollmentProcessSetPhone.prefilledPhone);
    }

    @Override // ru.yoomoney.sdk.auth.api.Process
    public boolean getAddToBackStack() {
        return this.addToBackStack;
    }

    @NotNull
    public final List<CountryCallingCode> getCountryCallingCodes() {
        return this.countryCallingCodes;
    }

    @Override // ru.yoomoney.sdk.auth.api.Process
    @NotNull
    public OffsetDateTime getExpireAt() {
        return this.expireAt;
    }

    @Override // ru.yoomoney.sdk.auth.api.Process
    @NotNull
    public String getId() {
        return this.id;
    }

    @Nullable
    public final String getPrefilledPhone() {
        return this.prefilledPhone;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    public int hashCode() {
        int iHashCode = (getExpireAt().hashCode() + (getId().hashCode() * 31)) * 31;
        boolean addToBackStack = getAddToBackStack();
        ?? r2 = addToBackStack;
        if (addToBackStack) {
            r2 = 1;
        }
        int iHashCode2 = (this.countryCallingCodes.hashCode() + ((iHashCode + r2) * 31)) * 31;
        String str = this.prefilledPhone;
        return iHashCode2 + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "EnrollmentProcessSetPhone(id=" + getId() + ", expireAt=" + getExpireAt() + ", addToBackStack=" + getAddToBackStack() + ", countryCallingCodes=" + this.countryCallingCodes + ", prefilledPhone=" + this.prefilledPhone + ")";
    }
}
