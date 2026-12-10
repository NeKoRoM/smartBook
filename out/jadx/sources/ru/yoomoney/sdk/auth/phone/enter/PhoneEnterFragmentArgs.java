package ru.yoomoney.sdk.auth.phone.enter;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.p504lifecycle.SavedStateHandle;
import androidx.p507navigation.NavArgs;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import org.threeten.p424bp.OffsetDateTime;
import ru.yoomoney.sdk.auth.api.ProcessType;
import ru.yoomoney.sdk.auth.api.account.select.C26181d;
import ru.yoomoney.sdk.auth.api.account.select.C26183e;
import ru.yoomoney.sdk.auth.api.account.select.C26184f;
import ru.yoomoney.sdk.auth.api.model.CountryCallingCode;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;

/* JADX INFO: loaded from: classes8.dex */
public class PhoneEnterFragmentArgs implements NavArgs {
    private final HashMap arguments;

    /* JADX INFO: loaded from: classes7.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(@NonNull String str, @NonNull OffsetDateTime offsetDateTime, @NonNull CountryCallingCode[] countryCallingCodeArr, @NonNull ProcessType processType) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"processId\" is marked as non-null but was passed a null value.");
            }
            map.put(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, str);
            if (offsetDateTime == null) {
                throw new IllegalArgumentException("Argument \"expireAt\" is marked as non-null but was passed a null value.");
            }
            map.put("expireAt", offsetDateTime);
            if (countryCallingCodeArr == null) {
                throw new IllegalArgumentException("Argument \"countryCodes\" is marked as non-null but was passed a null value.");
            }
            map.put("countryCodes", countryCallingCodeArr);
            if (processType == null) {
                throw new IllegalArgumentException("Argument \"processType\" is marked as non-null but was passed a null value.");
            }
            map.put("processType", processType);
        }

        public Builder(@NonNull PhoneEnterFragmentArgs phoneEnterFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(phoneEnterFragmentArgs.arguments);
        }

        @NonNull
        public PhoneEnterFragmentArgs build() {
            return new PhoneEnterFragmentArgs(this.arguments);
        }

        @NonNull
        public CountryCallingCode[] getCountryCodes() {
            return (CountryCallingCode[]) this.arguments.get("countryCodes");
        }

        @NonNull
        public OffsetDateTime getExpireAt() {
            return (OffsetDateTime) this.arguments.get("expireAt");
        }

        @Nullable
        public String getPrefilledPhone() {
            return (String) this.arguments.get("prefilledPhone");
        }

        @NonNull
        public String getProcessId() {
            return (String) this.arguments.get(QrAuthDeclineWorkerKt.KEY_PROCESS_ID);
        }

        @NonNull
        public ProcessType getProcessType() {
            return (ProcessType) this.arguments.get("processType");
        }

        @NonNull
        public Builder setCountryCodes(@NonNull CountryCallingCode[] countryCallingCodeArr) {
            if (countryCallingCodeArr == null) {
                throw new IllegalArgumentException("Argument \"countryCodes\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("countryCodes", countryCallingCodeArr);
            return this;
        }

        @NonNull
        public Builder setExpireAt(@NonNull OffsetDateTime offsetDateTime) {
            if (offsetDateTime == null) {
                throw new IllegalArgumentException("Argument \"expireAt\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("expireAt", offsetDateTime);
            return this;
        }

        @NonNull
        public Builder setPrefilledPhone(@Nullable String str) {
            this.arguments.put("prefilledPhone", str);
            return this;
        }

        @NonNull
        public Builder setProcessId(@NonNull String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"processId\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, str);
            return this;
        }

        @NonNull
        public Builder setProcessType(@NonNull ProcessType processType) {
            if (processType == null) {
                throw new IllegalArgumentException("Argument \"processType\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("processType", processType);
            return this;
        }
    }

    private PhoneEnterFragmentArgs() {
        this.arguments = new HashMap();
    }

    private PhoneEnterFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }

    @NonNull
    public static PhoneEnterFragmentArgs fromBundle(@NonNull Bundle bundle) {
        CountryCallingCode[] countryCallingCodeArr;
        PhoneEnterFragmentArgs phoneEnterFragmentArgs = new PhoneEnterFragmentArgs();
        if (!C26184f.m166016a(PhoneEnterFragmentArgs.class, bundle, QrAuthDeclineWorkerKt.KEY_PROCESS_ID)) {
            throw new IllegalArgumentException("Required argument \"processId\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString(QrAuthDeclineWorkerKt.KEY_PROCESS_ID);
        if (string == null) {
            throw new IllegalArgumentException("Argument \"processId\" is marked as non-null but was passed a null value.");
        }
        phoneEnterFragmentArgs.arguments.put(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, string);
        if (!bundle.containsKey("expireAt")) {
            throw new IllegalArgumentException("Required argument \"expireAt\" is missing and does not have an android:defaultValue");
        }
        if (!Parcelable.class.isAssignableFrom(OffsetDateTime.class) && !Serializable.class.isAssignableFrom(OffsetDateTime.class)) {
            throw new UnsupportedOperationException(C26183e.m166015a(OffsetDateTime.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
        }
        OffsetDateTime offsetDateTime = (OffsetDateTime) bundle.get("expireAt");
        if (offsetDateTime == null) {
            throw new IllegalArgumentException("Argument \"expireAt\" is marked as non-null but was passed a null value.");
        }
        phoneEnterFragmentArgs.arguments.put("expireAt", offsetDateTime);
        if (!bundle.containsKey("countryCodes")) {
            throw new IllegalArgumentException("Required argument \"countryCodes\" is missing and does not have an android:defaultValue");
        }
        Parcelable[] parcelableArray = bundle.getParcelableArray("countryCodes");
        if (parcelableArray != null) {
            countryCallingCodeArr = new CountryCallingCode[parcelableArray.length];
            System.arraycopy(parcelableArray, 0, countryCallingCodeArr, 0, parcelableArray.length);
        } else {
            countryCallingCodeArr = null;
        }
        if (countryCallingCodeArr == null) {
            throw new IllegalArgumentException("Argument \"countryCodes\" is marked as non-null but was passed a null value.");
        }
        phoneEnterFragmentArgs.arguments.put("countryCodes", countryCallingCodeArr);
        if (!bundle.containsKey("processType")) {
            throw new IllegalArgumentException("Required argument \"processType\" is missing and does not have an android:defaultValue");
        }
        if (!Parcelable.class.isAssignableFrom(ProcessType.class) && !Serializable.class.isAssignableFrom(ProcessType.class)) {
            throw new UnsupportedOperationException(C26183e.m166015a(ProcessType.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
        }
        ProcessType processType = (ProcessType) bundle.get("processType");
        if (processType == null) {
            throw new IllegalArgumentException("Argument \"processType\" is marked as non-null but was passed a null value.");
        }
        phoneEnterFragmentArgs.arguments.put("processType", processType);
        if (bundle.containsKey("prefilledPhone")) {
            phoneEnterFragmentArgs.arguments.put("prefilledPhone", bundle.getString("prefilledPhone"));
        } else {
            phoneEnterFragmentArgs.arguments.put("prefilledPhone", null);
        }
        return phoneEnterFragmentArgs;
    }

    @NonNull
    public static PhoneEnterFragmentArgs fromSavedStateHandle(@NonNull SavedStateHandle savedStateHandle) {
        PhoneEnterFragmentArgs phoneEnterFragmentArgs = new PhoneEnterFragmentArgs();
        if (!savedStateHandle.m31432e(QrAuthDeclineWorkerKt.KEY_PROCESS_ID)) {
            throw new IllegalArgumentException("Required argument \"processId\" is missing and does not have an android:defaultValue");
        }
        String str = (String) savedStateHandle.m31433f(QrAuthDeclineWorkerKt.KEY_PROCESS_ID);
        if (str == null) {
            throw new IllegalArgumentException("Argument \"processId\" is marked as non-null but was passed a null value.");
        }
        phoneEnterFragmentArgs.arguments.put(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, str);
        if (!savedStateHandle.m31432e("expireAt")) {
            throw new IllegalArgumentException("Required argument \"expireAt\" is missing and does not have an android:defaultValue");
        }
        OffsetDateTime offsetDateTime = (OffsetDateTime) savedStateHandle.m31433f("expireAt");
        if (offsetDateTime == null) {
            throw new IllegalArgumentException("Argument \"expireAt\" is marked as non-null but was passed a null value.");
        }
        phoneEnterFragmentArgs.arguments.put("expireAt", offsetDateTime);
        if (!savedStateHandle.m31432e("countryCodes")) {
            throw new IllegalArgumentException("Required argument \"countryCodes\" is missing and does not have an android:defaultValue");
        }
        CountryCallingCode[] countryCallingCodeArr = (CountryCallingCode[]) savedStateHandle.m31433f("countryCodes");
        if (countryCallingCodeArr == null) {
            throw new IllegalArgumentException("Argument \"countryCodes\" is marked as non-null but was passed a null value.");
        }
        phoneEnterFragmentArgs.arguments.put("countryCodes", countryCallingCodeArr);
        if (!savedStateHandle.m31432e("processType")) {
            throw new IllegalArgumentException("Required argument \"processType\" is missing and does not have an android:defaultValue");
        }
        ProcessType processType = (ProcessType) savedStateHandle.m31433f("processType");
        if (processType == null) {
            throw new IllegalArgumentException("Argument \"processType\" is marked as non-null but was passed a null value.");
        }
        phoneEnterFragmentArgs.arguments.put("processType", processType);
        if (savedStateHandle.m31432e("prefilledPhone")) {
            phoneEnterFragmentArgs.arguments.put("prefilledPhone", (String) savedStateHandle.m31433f("prefilledPhone"));
        } else {
            phoneEnterFragmentArgs.arguments.put("prefilledPhone", null);
        }
        return phoneEnterFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PhoneEnterFragmentArgs phoneEnterFragmentArgs = (PhoneEnterFragmentArgs) obj;
        if (this.arguments.containsKey(QrAuthDeclineWorkerKt.KEY_PROCESS_ID) != phoneEnterFragmentArgs.arguments.containsKey(QrAuthDeclineWorkerKt.KEY_PROCESS_ID)) {
            return false;
        }
        if (getProcessId() == null ? phoneEnterFragmentArgs.getProcessId() != null : !getProcessId().equals(phoneEnterFragmentArgs.getProcessId())) {
            return false;
        }
        if (this.arguments.containsKey("expireAt") != phoneEnterFragmentArgs.arguments.containsKey("expireAt")) {
            return false;
        }
        if (getExpireAt() == null ? phoneEnterFragmentArgs.getExpireAt() != null : !getExpireAt().equals(phoneEnterFragmentArgs.getExpireAt())) {
            return false;
        }
        if (this.arguments.containsKey("countryCodes") != phoneEnterFragmentArgs.arguments.containsKey("countryCodes")) {
            return false;
        }
        if (getCountryCodes() == null ? phoneEnterFragmentArgs.getCountryCodes() != null : !getCountryCodes().equals(phoneEnterFragmentArgs.getCountryCodes())) {
            return false;
        }
        if (this.arguments.containsKey("processType") != phoneEnterFragmentArgs.arguments.containsKey("processType")) {
            return false;
        }
        if (getProcessType() == null ? phoneEnterFragmentArgs.getProcessType() != null : !getProcessType().equals(phoneEnterFragmentArgs.getProcessType())) {
            return false;
        }
        if (this.arguments.containsKey("prefilledPhone") != phoneEnterFragmentArgs.arguments.containsKey("prefilledPhone")) {
            return false;
        }
        return getPrefilledPhone() == null ? phoneEnterFragmentArgs.getPrefilledPhone() == null : getPrefilledPhone().equals(phoneEnterFragmentArgs.getPrefilledPhone());
    }

    @NonNull
    public CountryCallingCode[] getCountryCodes() {
        return (CountryCallingCode[]) this.arguments.get("countryCodes");
    }

    @NonNull
    public OffsetDateTime getExpireAt() {
        return (OffsetDateTime) this.arguments.get("expireAt");
    }

    @Nullable
    public String getPrefilledPhone() {
        return (String) this.arguments.get("prefilledPhone");
    }

    @NonNull
    public String getProcessId() {
        return (String) this.arguments.get(QrAuthDeclineWorkerKt.KEY_PROCESS_ID);
    }

    @NonNull
    public ProcessType getProcessType() {
        return (ProcessType) this.arguments.get("processType");
    }

    public int hashCode() {
        return ((((Arrays.hashCode(getCountryCodes()) + (((((getProcessId() != null ? getProcessId().hashCode() : 0) + 31) * 31) + (getExpireAt() != null ? getExpireAt().hashCode() : 0)) * 31)) * 31) + (getProcessType() != null ? getProcessType().hashCode() : 0)) * 31) + (getPrefilledPhone() != null ? getPrefilledPhone().hashCode() : 0);
    }

    @NonNull
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey(QrAuthDeclineWorkerKt.KEY_PROCESS_ID)) {
            bundle.putString(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, (String) this.arguments.get(QrAuthDeclineWorkerKt.KEY_PROCESS_ID));
        }
        if (this.arguments.containsKey("expireAt")) {
            OffsetDateTime offsetDateTime = (OffsetDateTime) this.arguments.get("expireAt");
            if (Parcelable.class.isAssignableFrom(OffsetDateTime.class) || offsetDateTime == null) {
                bundle.putParcelable("expireAt", (Parcelable) Parcelable.class.cast(offsetDateTime));
            } else {
                if (!Serializable.class.isAssignableFrom(OffsetDateTime.class)) {
                    throw new UnsupportedOperationException(C26183e.m166015a(OffsetDateTime.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
                }
                bundle.putSerializable("expireAt", (Serializable) Serializable.class.cast(offsetDateTime));
            }
        }
        if (this.arguments.containsKey("countryCodes")) {
            bundle.putParcelableArray("countryCodes", (CountryCallingCode[]) this.arguments.get("countryCodes"));
        }
        if (this.arguments.containsKey("processType")) {
            ProcessType processType = (ProcessType) this.arguments.get("processType");
            if (Parcelable.class.isAssignableFrom(ProcessType.class) || processType == null) {
                bundle.putParcelable("processType", (Parcelable) Parcelable.class.cast(processType));
            } else {
                if (!Serializable.class.isAssignableFrom(ProcessType.class)) {
                    throw new UnsupportedOperationException(C26183e.m166015a(ProcessType.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
                }
                bundle.putSerializable("processType", (Serializable) Serializable.class.cast(processType));
            }
        }
        bundle.putString("prefilledPhone", this.arguments.containsKey("prefilledPhone") ? (String) this.arguments.get("prefilledPhone") : null);
        return bundle;
    }

    @NonNull
    public SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (this.arguments.containsKey(QrAuthDeclineWorkerKt.KEY_PROCESS_ID)) {
            savedStateHandle.m31436j(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, (String) this.arguments.get(QrAuthDeclineWorkerKt.KEY_PROCESS_ID));
        }
        if (this.arguments.containsKey("expireAt")) {
            OffsetDateTime offsetDateTime = (OffsetDateTime) this.arguments.get("expireAt");
            if (Parcelable.class.isAssignableFrom(OffsetDateTime.class) || offsetDateTime == null) {
                savedStateHandle.m31436j("expireAt", (Parcelable) Parcelable.class.cast(offsetDateTime));
            } else {
                if (!Serializable.class.isAssignableFrom(OffsetDateTime.class)) {
                    throw new UnsupportedOperationException(C26183e.m166015a(OffsetDateTime.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
                }
                savedStateHandle.m31436j("expireAt", (Serializable) Serializable.class.cast(offsetDateTime));
            }
        }
        if (this.arguments.containsKey("countryCodes")) {
            savedStateHandle.m31436j("countryCodes", (CountryCallingCode[]) this.arguments.get("countryCodes"));
        }
        if (this.arguments.containsKey("processType")) {
            ProcessType processType = (ProcessType) this.arguments.get("processType");
            if (Parcelable.class.isAssignableFrom(ProcessType.class) || processType == null) {
                savedStateHandle.m31436j("processType", (Parcelable) Parcelable.class.cast(processType));
            } else {
                if (!Serializable.class.isAssignableFrom(ProcessType.class)) {
                    throw new UnsupportedOperationException(C26183e.m166015a(ProcessType.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
                }
                savedStateHandle.m31436j("processType", (Serializable) Serializable.class.cast(processType));
            }
        }
        savedStateHandle.m31436j("prefilledPhone", this.arguments.containsKey("prefilledPhone") ? (String) this.arguments.get("prefilledPhone") : null);
        return savedStateHandle;
    }

    public String toString() {
        StringBuilder sbM166014a = C26181d.m166014a("PhoneEnterFragmentArgs{processId=");
        sbM166014a.append(getProcessId());
        sbM166014a.append(", expireAt=");
        sbM166014a.append(getExpireAt());
        sbM166014a.append(", countryCodes=");
        sbM166014a.append(getCountryCodes());
        sbM166014a.append(", processType=");
        sbM166014a.append(getProcessType());
        sbM166014a.append(", prefilledPhone=");
        sbM166014a.append(getPrefilledPhone());
        sbM166014a.append("}");
        return sbM166014a.toString();
    }
}
