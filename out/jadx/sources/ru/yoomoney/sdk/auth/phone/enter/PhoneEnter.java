package ru.yoomoney.sdk.auth.phone.enter;

import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.threeten.p424bp.OffsetDateTime;
import ru.yoomoney.sdk.auth.C26109a;
import ru.yoomoney.sdk.auth.YooMoneyAuth;
import ru.yoomoney.sdk.auth.api.Process;
import ru.yoomoney.sdk.auth.api.ProcessType;
import ru.yoomoney.sdk.auth.api.account.model.C26145b;
import ru.yoomoney.sdk.auth.api.model.CountryCallingCode;
import ru.yoomoney.sdk.auth.api.model.Failure;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001:\u0006\u0003\u0004\u0005\u0006\u0007\bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\t"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter;", "", "()V", "Action", "AnalyticsLogger", "BusinessLogic", "CommandProcessor", "Effect", "State", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PhoneEnter {

    @NotNull
    public static final PhoneEnter INSTANCE = new PhoneEnter();

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u000b\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\rB\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u000b\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action;", "", "()V", "CloseDialog", "ConfirmPhone", "LoadData", "OpenAbout", "OpenIdentificationInfo", "PhoneSetSuccess", "PhoneValidated", "RestartProcess", "SelectCountry", "ShowCountries", "ShowFailure", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action$CloseDialog;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action$ConfirmPhone;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action$LoadData;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action$OpenAbout;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action$OpenIdentificationInfo;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action$PhoneSetSuccess;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action$PhoneValidated;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action$RestartProcess;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action$SelectCountry;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action$ShowCountries;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action$ShowFailure;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class Action {

        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action$CloseDialog;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action;", "()V", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class CloseDialog extends Action {

            @NotNull
            public static final CloseDialog INSTANCE = new CloseDialog();

            private CloseDialog() {
                super(null);
            }

            @NotNull
            public String toString() {
                return "CloseDialog";
            }
        }

        /* JADX INFO: loaded from: classes13.dex */
        @Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action$ConfirmPhone;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action;", "processType", "Lru/yoomoney/sdk/auth/api/ProcessType;", QrAuthDeclineWorkerKt.KEY_PROCESS_ID, "", "expireAt", "Lorg/threeten/bp/OffsetDateTime;", "phone", "(Lru/yoomoney/sdk/auth/api/ProcessType;Ljava/lang/String;Lorg/threeten/bp/OffsetDateTime;Ljava/lang/String;)V", "getExpireAt", "()Lorg/threeten/bp/OffsetDateTime;", "getPhone", "()Ljava/lang/String;", "getProcessId", "getProcessType", "()Lru/yoomoney/sdk/auth/api/ProcessType;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ConfirmPhone extends Action {

            @NotNull
            private final OffsetDateTime expireAt;

            @NotNull
            private final String phone;

            @NotNull
            private final String processId;

            @NotNull
            private final ProcessType processType;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ConfirmPhone(@NotNull ProcessType processType, @NotNull String processId, @NotNull OffsetDateTime expireAt, @NotNull String phone) {
                super(null);
                Intrinsics.m151744j(processType, "processType");
                Intrinsics.m151744j(processId, "processId");
                Intrinsics.m151744j(expireAt, "expireAt");
                Intrinsics.m151744j(phone, "phone");
                this.processType = processType;
                this.processId = processId;
                this.expireAt = expireAt;
                this.phone = phone;
            }

            public static /* synthetic */ ConfirmPhone copy$default(ConfirmPhone confirmPhone, ProcessType processType, String str, OffsetDateTime offsetDateTime, String str2, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    processType = confirmPhone.processType;
                }
                if ((i3 & 2) != 0) {
                    str = confirmPhone.processId;
                }
                if ((i3 & 4) != 0) {
                    offsetDateTime = confirmPhone.expireAt;
                }
                if ((i3 & 8) != 0) {
                    str2 = confirmPhone.phone;
                }
                return confirmPhone.copy(processType, str, offsetDateTime, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final ProcessType getProcessType() {
                return this.processType;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getProcessId() {
                return this.processId;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final OffsetDateTime getExpireAt() {
                return this.expireAt;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getPhone() {
                return this.phone;
            }

            @NotNull
            public final ConfirmPhone copy(@NotNull ProcessType processType, @NotNull String processId, @NotNull OffsetDateTime expireAt, @NotNull String phone) {
                Intrinsics.m151744j(processType, "processType");
                Intrinsics.m151744j(processId, "processId");
                Intrinsics.m151744j(expireAt, "expireAt");
                Intrinsics.m151744j(phone, "phone");
                return new ConfirmPhone(processType, processId, expireAt, phone);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ConfirmPhone)) {
                    return false;
                }
                ConfirmPhone confirmPhone = (ConfirmPhone) other;
                return this.processType == confirmPhone.processType && Intrinsics.m151739e(this.processId, confirmPhone.processId) && Intrinsics.m151739e(this.expireAt, confirmPhone.expireAt) && Intrinsics.m151739e(this.phone, confirmPhone.phone);
            }

            @NotNull
            public final OffsetDateTime getExpireAt() {
                return this.expireAt;
            }

            @NotNull
            public final String getPhone() {
                return this.phone;
            }

            @NotNull
            public final String getProcessId() {
                return this.processId;
            }

            @NotNull
            public final ProcessType getProcessType() {
                return this.processType;
            }

            public int hashCode() {
                return this.phone.hashCode() + C26145b.m166008a(this.expireAt, C26109a.m166000a(this.processId, this.processType.hashCode() * 31, 31), 31);
            }

            @NotNull
            public String toString() {
                return "ConfirmPhone(processType=" + this.processType + ", processId=" + this.processId + ", expireAt=" + this.expireAt + ", phone=" + this.phone + ")";
            }
        }

        /* JADX INFO: loaded from: classes4.dex */
        @Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J5\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action$LoadData;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action;", "selectedCountry", "Lru/yoomoney/sdk/auth/api/model/CountryCallingCode;", "processType", "Lru/yoomoney/sdk/auth/api/ProcessType;", "predefinedPhone", "", "resultDataPhone", "(Lru/yoomoney/sdk/auth/api/model/CountryCallingCode;Lru/yoomoney/sdk/auth/api/ProcessType;Ljava/lang/String;Ljava/lang/String;)V", "getPredefinedPhone", "()Ljava/lang/String;", "getProcessType", "()Lru/yoomoney/sdk/auth/api/ProcessType;", "getResultDataPhone", "getSelectedCountry", "()Lru/yoomoney/sdk/auth/api/model/CountryCallingCode;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class LoadData extends Action {

            @Nullable
            private final String predefinedPhone;

            @NotNull
            private final ProcessType processType;

            @Nullable
            private final String resultDataPhone;

            @NotNull
            private final CountryCallingCode selectedCountry;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LoadData(@NotNull CountryCallingCode selectedCountry, @NotNull ProcessType processType, @Nullable String str, @Nullable String str2) {
                super(null);
                Intrinsics.m151744j(selectedCountry, "selectedCountry");
                Intrinsics.m151744j(processType, "processType");
                this.selectedCountry = selectedCountry;
                this.processType = processType;
                this.predefinedPhone = str;
                this.resultDataPhone = str2;
            }

            public /* synthetic */ LoadData(CountryCallingCode countryCallingCode, ProcessType processType, String str, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
                this(countryCallingCode, processType, (i3 & 4) != 0 ? null : str, (i3 & 8) != 0 ? null : str2);
            }

            public static /* synthetic */ LoadData copy$default(LoadData loadData, CountryCallingCode countryCallingCode, ProcessType processType, String str, String str2, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    countryCallingCode = loadData.selectedCountry;
                }
                if ((i3 & 2) != 0) {
                    processType = loadData.processType;
                }
                if ((i3 & 4) != 0) {
                    str = loadData.predefinedPhone;
                }
                if ((i3 & 8) != 0) {
                    str2 = loadData.resultDataPhone;
                }
                return loadData.copy(countryCallingCode, processType, str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final CountryCallingCode getSelectedCountry() {
                return this.selectedCountry;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final ProcessType getProcessType() {
                return this.processType;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getPredefinedPhone() {
                return this.predefinedPhone;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getResultDataPhone() {
                return this.resultDataPhone;
            }

            @NotNull
            public final LoadData copy(@NotNull CountryCallingCode selectedCountry, @NotNull ProcessType processType, @Nullable String predefinedPhone, @Nullable String resultDataPhone) {
                Intrinsics.m151744j(selectedCountry, "selectedCountry");
                Intrinsics.m151744j(processType, "processType");
                return new LoadData(selectedCountry, processType, predefinedPhone, resultDataPhone);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LoadData)) {
                    return false;
                }
                LoadData loadData = (LoadData) other;
                return Intrinsics.m151739e(this.selectedCountry, loadData.selectedCountry) && this.processType == loadData.processType && Intrinsics.m151739e(this.predefinedPhone, loadData.predefinedPhone) && Intrinsics.m151739e(this.resultDataPhone, loadData.resultDataPhone);
            }

            @Nullable
            public final String getPredefinedPhone() {
                return this.predefinedPhone;
            }

            @NotNull
            public final ProcessType getProcessType() {
                return this.processType;
            }

            @Nullable
            public final String getResultDataPhone() {
                return this.resultDataPhone;
            }

            @NotNull
            public final CountryCallingCode getSelectedCountry() {
                return this.selectedCountry;
            }

            public int hashCode() {
                int iHashCode = (this.processType.hashCode() + (this.selectedCountry.hashCode() * 31)) * 31;
                String str = this.predefinedPhone;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.resultDataPhone;
                return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "LoadData(selectedCountry=" + this.selectedCountry + ", processType=" + this.processType + ", predefinedPhone=" + this.predefinedPhone + ", resultDataPhone=" + this.resultDataPhone + ")";
            }
        }

        @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action$OpenAbout;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action;", "()V", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class OpenAbout extends Action {

            @NotNull
            public static final OpenAbout INSTANCE = new OpenAbout();

            private OpenAbout() {
                super(null);
            }

            @NotNull
            public String toString() {
                String simpleName = OpenAbout.class.getSimpleName();
                Intrinsics.m151743i(simpleName, "javaClass.simpleName");
                return simpleName;
            }
        }

        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\u0016¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action$OpenIdentificationInfo;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action;", "()V", "toString", "", "kotlin.jvm.PlatformType", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class OpenIdentificationInfo extends Action {

            @NotNull
            public static final OpenIdentificationInfo INSTANCE = new OpenIdentificationInfo();

            private OpenIdentificationInfo() {
                super(null);
            }

            public String toString() {
                return OpenIdentificationInfo.class.getSimpleName();
            }
        }

        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action$PhoneSetSuccess;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action;", "process", "Lru/yoomoney/sdk/auth/api/Process;", "(Lru/yoomoney/sdk/auth/api/Process;)V", "getProcess", "()Lru/yoomoney/sdk/auth/api/Process;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class PhoneSetSuccess extends Action {

            @NotNull
            private final Process process;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PhoneSetSuccess(@NotNull Process process) {
                super(null);
                Intrinsics.m151744j(process, "process");
                this.process = process;
            }

            public static /* synthetic */ PhoneSetSuccess copy$default(PhoneSetSuccess phoneSetSuccess, Process process, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    process = phoneSetSuccess.process;
                }
                return phoneSetSuccess.copy(process);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Process getProcess() {
                return this.process;
            }

            @NotNull
            public final PhoneSetSuccess copy(@NotNull Process process) {
                Intrinsics.m151744j(process, "process");
                return new PhoneSetSuccess(process);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PhoneSetSuccess) && Intrinsics.m151739e(this.process, ((PhoneSetSuccess) other).process);
            }

            @NotNull
            public final Process getProcess() {
                return this.process;
            }

            public int hashCode() {
                return this.process.hashCode();
            }

            @NotNull
            public String toString() {
                return "PhoneSetSuccess(process=" + this.process + ")";
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0006\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nHÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0005¨\u0006\u000f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action$PhoneValidated;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action;", "isValid", "", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class PhoneValidated extends Action {
            private final boolean isValid;

            public PhoneValidated(boolean z2) {
                super(null);
                this.isValid = z2;
            }

            public static /* synthetic */ PhoneValidated copy$default(PhoneValidated phoneValidated, boolean z2, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    z2 = phoneValidated.isValid;
                }
                return phoneValidated.copy(z2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getIsValid() {
                return this.isValid;
            }

            @NotNull
            public final PhoneValidated copy(boolean isValid) {
                return new PhoneValidated(isValid);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PhoneValidated) && this.isValid == ((PhoneValidated) other).isValid;
            }

            public int hashCode() {
                boolean z2 = this.isValid;
                if (z2) {
                    return 1;
                }
                return z2 ? 1 : 0;
            }

            public final boolean isValid() {
                return this.isValid;
            }

            @NotNull
            public String toString() {
                return "PhoneValidated(isValid=" + this.isValid + ")";
            }
        }

        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action$RestartProcess;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action;", "()V", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class RestartProcess extends Action {

            @NotNull
            public static final RestartProcess INSTANCE = new RestartProcess();

            private RestartProcess() {
                super(null);
            }

            @NotNull
            public String toString() {
                return "RestartProcess";
            }
        }

        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action$SelectCountry;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action;", "selectedCountry", "Lru/yoomoney/sdk/auth/api/model/CountryCallingCode;", "(Lru/yoomoney/sdk/auth/api/model/CountryCallingCode;)V", "getSelectedCountry", "()Lru/yoomoney/sdk/auth/api/model/CountryCallingCode;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class SelectCountry extends Action {

            @NotNull
            private final CountryCallingCode selectedCountry;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SelectCountry(@NotNull CountryCallingCode selectedCountry) {
                super(null);
                Intrinsics.m151744j(selectedCountry, "selectedCountry");
                this.selectedCountry = selectedCountry;
            }

            public static /* synthetic */ SelectCountry copy$default(SelectCountry selectCountry, CountryCallingCode countryCallingCode, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    countryCallingCode = selectCountry.selectedCountry;
                }
                return selectCountry.copy(countryCallingCode);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final CountryCallingCode getSelectedCountry() {
                return this.selectedCountry;
            }

            @NotNull
            public final SelectCountry copy(@NotNull CountryCallingCode selectedCountry) {
                Intrinsics.m151744j(selectedCountry, "selectedCountry");
                return new SelectCountry(selectedCountry);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SelectCountry) && Intrinsics.m151739e(this.selectedCountry, ((SelectCountry) other).selectedCountry);
            }

            @NotNull
            public final CountryCallingCode getSelectedCountry() {
                return this.selectedCountry;
            }

            public int hashCode() {
                return this.selectedCountry.hashCode();
            }

            @NotNull
            public String toString() {
                return "SelectCountry(selectedCountry=" + this.selectedCountry + ")";
            }
        }

        @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action$ShowCountries;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action;", "()V", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class ShowCountries extends Action {

            @NotNull
            public static final ShowCountries INSTANCE = new ShowCountries();

            private ShowCountries() {
                super(null);
            }

            @NotNull
            public String toString() {
                return "ShowCountries";
            }
        }

        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action$ShowFailure;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action;", YooMoneyAuth.KEY_FAILURE, "Lru/yoomoney/sdk/auth/api/model/Failure;", "(Lru/yoomoney/sdk/auth/api/model/Failure;)V", "getFailure", "()Lru/yoomoney/sdk/auth/api/model/Failure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ShowFailure extends Action {

            @NotNull
            private final Failure failure;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowFailure(@NotNull Failure failure) {
                super(null);
                Intrinsics.m151744j(failure, "failure");
                this.failure = failure;
            }

            public static /* synthetic */ ShowFailure copy$default(ShowFailure showFailure, Failure failure, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    failure = showFailure.failure;
                }
                return showFailure.copy(failure);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Failure getFailure() {
                return this.failure;
            }

            @NotNull
            public final ShowFailure copy(@NotNull Failure failure) {
                Intrinsics.m151744j(failure, "failure");
                return new ShowFailure(failure);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ShowFailure) && Intrinsics.m151739e(this.failure, ((ShowFailure) other).failure);
            }

            @NotNull
            public final Failure getFailure() {
                return this.failure;
            }

            public int hashCode() {
                return this.failure.hashCode();
            }

            @NotNull
            public String toString() {
                return "ShowFailure(failure=" + this.failure + ")";
            }
        }

        private Action() {
        }

        public /* synthetic */ Action(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$AnalyticsLogger;", "", "invoke", "", "state", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$State;", "action", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface AnalyticsLogger {
        void invoke(@NotNull State state, @NotNull Action action);
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u000024\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00040\u0001J9\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00042\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H¦\u0002¨\u0006\n"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$BusinessLogic;", "Lkotlin/Function2;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$State;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action;", "Lkotlin/Triple;", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Effect;", "invoke", "state", "action", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface BusinessLogic extends Function2<State, Action, Triple<? extends State, ? extends Command<?, ? extends Action>, ? extends Effect>> {
        @Override // kotlin.jvm.functions.Function2
        /* synthetic */ Object invoke(Object obj, Object obj2);

        @NotNull
        Triple<State, Command<?, Action>, Effect> invoke(@NotNull State state, @NotNull Action action);
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J#\u0010\u0002\u001a\u00020\u00032\u0010\u0010\u0004\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00030\u0005H¦Bø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$CommandProcessor;", "", "invoke", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action;", InterfaceC14040f.b.COMMAND, "Lru/yoomoney/sdk/march/Command;", "(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface CommandProcessor {
        @Nullable
        Object invoke(@NotNull Command<?, ? extends Action> command, @NotNull Continuation<? super Action> continuation);
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0003\u0004\u0005\u0006\u0007\b\t\nB\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\b\u000b\f\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Effect;", "", "()V", "FillEditText", "ResetProcess", "ShowAbout", "ShowCountries", "ShowError", "ShowExpireDialog", "ShowIdentificationInfo", "ShowNextStep", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Effect$FillEditText;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Effect$ResetProcess;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Effect$ShowAbout;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Effect$ShowCountries;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Effect$ShowError;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Effect$ShowExpireDialog;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Effect$ShowIdentificationInfo;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Effect$ShowNextStep;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class Effect {

        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Effect$FillEditText;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Effect;", "data", "", "(Ljava/lang/String;)V", "getData", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class FillEditText extends Effect {

            @Nullable
            private final String data;

            public FillEditText(@Nullable String str) {
                super(null);
                this.data = str;
            }

            public static /* synthetic */ FillEditText copy$default(FillEditText fillEditText, String str, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = fillEditText.data;
                }
                return fillEditText.copy(str);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getData() {
                return this.data;
            }

            @NotNull
            public final FillEditText copy(@Nullable String data) {
                return new FillEditText(data);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof FillEditText) && Intrinsics.m151739e(this.data, ((FillEditText) other).data);
            }

            @Nullable
            public final String getData() {
                return this.data;
            }

            public int hashCode() {
                String str = this.data;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            @NotNull
            public String toString() {
                return "FillEditText(data=" + this.data + ")";
            }
        }

        @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Effect$ResetProcess;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Effect;", "()V", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class ResetProcess extends Effect {

            @NotNull
            public static final ResetProcess INSTANCE = new ResetProcess();

            private ResetProcess() {
                super(null);
            }

            @NotNull
            public String toString() {
                return "ResetProcess";
            }
        }

        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Effect$ShowAbout;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Effect;", "()V", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class ShowAbout extends Effect {

            @NotNull
            public static final ShowAbout INSTANCE = new ShowAbout();

            private ShowAbout() {
                super(null);
            }

            @NotNull
            public String toString() {
                String simpleName = ShowAbout.class.getSimpleName();
                Intrinsics.m151743i(simpleName, "javaClass.simpleName");
                return simpleName;
            }
        }

        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Effect$ShowCountries;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Effect;", "selectedCountry", "Lru/yoomoney/sdk/auth/api/model/CountryCallingCode;", "(Lru/yoomoney/sdk/auth/api/model/CountryCallingCode;)V", "getSelectedCountry", "()Lru/yoomoney/sdk/auth/api/model/CountryCallingCode;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ShowCountries extends Effect {

            @NotNull
            private final CountryCallingCode selectedCountry;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowCountries(@NotNull CountryCallingCode selectedCountry) {
                super(null);
                Intrinsics.m151744j(selectedCountry, "selectedCountry");
                this.selectedCountry = selectedCountry;
            }

            public static /* synthetic */ ShowCountries copy$default(ShowCountries showCountries, CountryCallingCode countryCallingCode, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    countryCallingCode = showCountries.selectedCountry;
                }
                return showCountries.copy(countryCallingCode);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final CountryCallingCode getSelectedCountry() {
                return this.selectedCountry;
            }

            @NotNull
            public final ShowCountries copy(@NotNull CountryCallingCode selectedCountry) {
                Intrinsics.m151744j(selectedCountry, "selectedCountry");
                return new ShowCountries(selectedCountry);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ShowCountries) && Intrinsics.m151739e(this.selectedCountry, ((ShowCountries) other).selectedCountry);
            }

            @NotNull
            public final CountryCallingCode getSelectedCountry() {
                return this.selectedCountry;
            }

            public int hashCode() {
                return this.selectedCountry.hashCode();
            }

            @NotNull
            public String toString() {
                return "ShowCountries(selectedCountry=" + this.selectedCountry + ")";
            }
        }

        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Effect$ShowError;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Effect;", YooMoneyAuth.KEY_FAILURE, "Lru/yoomoney/sdk/auth/api/model/Failure;", "(Lru/yoomoney/sdk/auth/api/model/Failure;)V", "getFailure", "()Lru/yoomoney/sdk/auth/api/model/Failure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ShowError extends Effect {

            @NotNull
            private final Failure failure;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowError(@NotNull Failure failure) {
                super(null);
                Intrinsics.m151744j(failure, "failure");
                this.failure = failure;
            }

            public static /* synthetic */ ShowError copy$default(ShowError showError, Failure failure, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    failure = showError.failure;
                }
                return showError.copy(failure);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Failure getFailure() {
                return this.failure;
            }

            @NotNull
            public final ShowError copy(@NotNull Failure failure) {
                Intrinsics.m151744j(failure, "failure");
                return new ShowError(failure);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ShowError) && Intrinsics.m151739e(this.failure, ((ShowError) other).failure);
            }

            @NotNull
            public final Failure getFailure() {
                return this.failure;
            }

            public int hashCode() {
                return this.failure.hashCode();
            }

            @NotNull
            public String toString() {
                return "ShowError(failure=" + this.failure + ")";
            }
        }

        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Effect$ShowExpireDialog;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Effect;", "()V", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class ShowExpireDialog extends Effect {

            @NotNull
            public static final ShowExpireDialog INSTANCE = new ShowExpireDialog();

            private ShowExpireDialog() {
                super(null);
            }

            @NotNull
            public String toString() {
                return "ShowExpireDialog";
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Effect$ShowIdentificationInfo;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Effect;", "()V", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class ShowIdentificationInfo extends Effect {

            @NotNull
            public static final ShowIdentificationInfo INSTANCE = new ShowIdentificationInfo();

            private ShowIdentificationInfo() {
                super(null);
            }

            @NotNull
            public String toString() {
                String simpleName = ShowIdentificationInfo.class.getSimpleName();
                Intrinsics.m151743i(simpleName, "javaClass.simpleName");
                return simpleName;
            }
        }

        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Effect$ShowNextStep;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Effect;", "process", "Lru/yoomoney/sdk/auth/api/Process;", "(Lru/yoomoney/sdk/auth/api/Process;)V", "getProcess", "()Lru/yoomoney/sdk/auth/api/Process;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ShowNextStep extends Effect {

            @NotNull
            private final Process process;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowNextStep(@NotNull Process process) {
                super(null);
                Intrinsics.m151744j(process, "process");
                this.process = process;
            }

            public static /* synthetic */ ShowNextStep copy$default(ShowNextStep showNextStep, Process process, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    process = showNextStep.process;
                }
                return showNextStep.copy(process);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Process getProcess() {
                return this.process;
            }

            @NotNull
            public final ShowNextStep copy(@NotNull Process process) {
                Intrinsics.m151744j(process, "process");
                return new ShowNextStep(process);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ShowNextStep) && Intrinsics.m151739e(this.process, ((ShowNextStep) other).process);
            }

            @NotNull
            public final Process getProcess() {
                return this.process;
            }

            public int hashCode() {
                return this.process.hashCode();
            }

            @NotNull
            public String toString() {
                return "ShowNextStep(process=" + this.process + ")";
            }
        }

        private Effect() {
        }

        public /* synthetic */ Effect(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$State;", "", "()V", "ConfirmPhone", "Content", "Dialog", "PreLoad", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$State$ConfirmPhone;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$State$Content;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$State$Dialog;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$State$PreLoad;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class State {

        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$State$ConfirmPhone;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$State;", "phone", "", "selectedCountry", "Lru/yoomoney/sdk/auth/api/model/CountryCallingCode;", "offersIsChecked", "", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/model/CountryCallingCode;Z)V", "getOffersIsChecked", "()Z", "getPhone", "()Ljava/lang/String;", "getSelectedCountry", "()Lru/yoomoney/sdk/auth/api/model/CountryCallingCode;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ConfirmPhone extends State {
            private final boolean offersIsChecked;

            @NotNull
            private final String phone;

            @NotNull
            private final CountryCallingCode selectedCountry;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ConfirmPhone(@NotNull String phone, @NotNull CountryCallingCode selectedCountry, boolean z2) {
                super(null);
                Intrinsics.m151744j(phone, "phone");
                Intrinsics.m151744j(selectedCountry, "selectedCountry");
                this.phone = phone;
                this.selectedCountry = selectedCountry;
                this.offersIsChecked = z2;
            }

            public /* synthetic */ ConfirmPhone(String str, CountryCallingCode countryCallingCode, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, countryCallingCode, (i3 & 4) != 0 ? false : z2);
            }

            public static /* synthetic */ ConfirmPhone copy$default(ConfirmPhone confirmPhone, String str, CountryCallingCode countryCallingCode, boolean z2, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = confirmPhone.phone;
                }
                if ((i3 & 2) != 0) {
                    countryCallingCode = confirmPhone.selectedCountry;
                }
                if ((i3 & 4) != 0) {
                    z2 = confirmPhone.offersIsChecked;
                }
                return confirmPhone.copy(str, countryCallingCode, z2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getPhone() {
                return this.phone;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final CountryCallingCode getSelectedCountry() {
                return this.selectedCountry;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final boolean getOffersIsChecked() {
                return this.offersIsChecked;
            }

            @NotNull
            public final ConfirmPhone copy(@NotNull String phone, @NotNull CountryCallingCode selectedCountry, boolean offersIsChecked) {
                Intrinsics.m151744j(phone, "phone");
                Intrinsics.m151744j(selectedCountry, "selectedCountry");
                return new ConfirmPhone(phone, selectedCountry, offersIsChecked);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ConfirmPhone)) {
                    return false;
                }
                ConfirmPhone confirmPhone = (ConfirmPhone) other;
                return Intrinsics.m151739e(this.phone, confirmPhone.phone) && Intrinsics.m151739e(this.selectedCountry, confirmPhone.selectedCountry) && this.offersIsChecked == confirmPhone.offersIsChecked;
            }

            public final boolean getOffersIsChecked() {
                return this.offersIsChecked;
            }

            @NotNull
            public final String getPhone() {
                return this.phone;
            }

            @NotNull
            public final CountryCallingCode getSelectedCountry() {
                return this.selectedCountry;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4, types: [int] */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v6 */
            /* JADX WARN: Type inference failed for: r1v4, types: [int] */
            public int hashCode() {
                int iHashCode = (this.selectedCountry.hashCode() + (this.phone.hashCode() * 31)) * 31;
                boolean z2 = this.offersIsChecked;
                ?? r2 = z2;
                if (z2) {
                    r2 = 1;
                }
                return iHashCode + r2;
            }

            @NotNull
            public String toString() {
                return "ConfirmPhone(phone=" + this.phone + ", selectedCountry=" + this.selectedCountry + ", offersIsChecked=" + this.offersIsChecked + ")";
            }
        }

        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$State$Content;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$State;", "selectedCountry", "Lru/yoomoney/sdk/auth/api/model/CountryCallingCode;", "phoneIsValid", "", "offersIsChecked", "(Lru/yoomoney/sdk/auth/api/model/CountryCallingCode;ZZ)V", "getOffersIsChecked", "()Z", "getPhoneIsValid", "getSelectedCountry", "()Lru/yoomoney/sdk/auth/api/model/CountryCallingCode;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class Content extends State {
            private final boolean offersIsChecked;
            private final boolean phoneIsValid;

            @NotNull
            private final CountryCallingCode selectedCountry;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Content(@NotNull CountryCallingCode selectedCountry, boolean z2, boolean z3) {
                super(null);
                Intrinsics.m151744j(selectedCountry, "selectedCountry");
                this.selectedCountry = selectedCountry;
                this.phoneIsValid = z2;
                this.offersIsChecked = z3;
            }

            public /* synthetic */ Content(CountryCallingCode countryCallingCode, boolean z2, boolean z3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
                this(countryCallingCode, (i3 & 2) != 0 ? false : z2, (i3 & 4) != 0 ? false : z3);
            }

            public static /* synthetic */ Content copy$default(Content content, CountryCallingCode countryCallingCode, boolean z2, boolean z3, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    countryCallingCode = content.selectedCountry;
                }
                if ((i3 & 2) != 0) {
                    z2 = content.phoneIsValid;
                }
                if ((i3 & 4) != 0) {
                    z3 = content.offersIsChecked;
                }
                return content.copy(countryCallingCode, z2, z3);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final CountryCallingCode getSelectedCountry() {
                return this.selectedCountry;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getPhoneIsValid() {
                return this.phoneIsValid;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final boolean getOffersIsChecked() {
                return this.offersIsChecked;
            }

            @NotNull
            public final Content copy(@NotNull CountryCallingCode selectedCountry, boolean phoneIsValid, boolean offersIsChecked) {
                Intrinsics.m151744j(selectedCountry, "selectedCountry");
                return new Content(selectedCountry, phoneIsValid, offersIsChecked);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Content)) {
                    return false;
                }
                Content content = (Content) other;
                return Intrinsics.m151739e(this.selectedCountry, content.selectedCountry) && this.phoneIsValid == content.phoneIsValid && this.offersIsChecked == content.offersIsChecked;
            }

            public final boolean getOffersIsChecked() {
                return this.offersIsChecked;
            }

            public final boolean getPhoneIsValid() {
                return this.phoneIsValid;
            }

            @NotNull
            public final CountryCallingCode getSelectedCountry() {
                return this.selectedCountry;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v3, types: [int] */
            /* JADX WARN: Type inference failed for: r0v5, types: [int] */
            /* JADX WARN: Type inference failed for: r1v1, types: [int] */
            /* JADX WARN: Type inference failed for: r1v3 */
            /* JADX WARN: Type inference failed for: r1v4 */
            /* JADX WARN: Type inference failed for: r2v0 */
            /* JADX WARN: Type inference failed for: r2v1, types: [int] */
            /* JADX WARN: Type inference failed for: r2v2 */
            public int hashCode() {
                int iHashCode = this.selectedCountry.hashCode() * 31;
                boolean z2 = this.phoneIsValid;
                ?? r2 = z2;
                if (z2) {
                    r2 = 1;
                }
                int i3 = (iHashCode + r2) * 31;
                boolean z3 = this.offersIsChecked;
                return i3 + (z3 ? 1 : z3);
            }

            @NotNull
            public String toString() {
                return "Content(selectedCountry=" + this.selectedCountry + ", phoneIsValid=" + this.phoneIsValid + ", offersIsChecked=" + this.offersIsChecked + ")";
            }
        }

        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$State$Dialog;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$State;", "content", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$State$Content;", "(Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$State$Content;)V", "getContent", "()Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$State$Content;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class Dialog extends State {

            @NotNull
            private final Content content;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Dialog(@NotNull Content content) {
                super(null);
                Intrinsics.m151744j(content, "content");
                this.content = content;
            }

            public static /* synthetic */ Dialog copy$default(Dialog dialog, Content content, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    content = dialog.content;
                }
                return dialog.copy(content);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Content getContent() {
                return this.content;
            }

            @NotNull
            public final Dialog copy(@NotNull Content content) {
                Intrinsics.m151744j(content, "content");
                return new Dialog(content);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Dialog) && Intrinsics.m151739e(this.content, ((Dialog) other).content);
            }

            @NotNull
            public final Content getContent() {
                return this.content;
            }

            public int hashCode() {
                return this.content.hashCode();
            }

            @NotNull
            public String toString() {
                return "Dialog(content=" + this.content + ")";
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$State$PreLoad;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$State;", "()V", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class PreLoad extends State {

            @NotNull
            public static final PreLoad INSTANCE = new PreLoad();

            private PreLoad() {
                super(null);
            }

            @NotNull
            public String toString() {
                return "PreLoad";
            }
        }

        private State() {
        }

        public /* synthetic */ State(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private PhoneEnter() {
    }
}
