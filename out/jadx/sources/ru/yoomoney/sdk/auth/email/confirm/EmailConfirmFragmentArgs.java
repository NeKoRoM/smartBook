package ru.yoomoney.sdk.auth.email.confirm;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.p504lifecycle.SavedStateHandle;
import androidx.p507navigation.NavArgs;
import java.io.Serializable;
import java.util.HashMap;
import org.threeten.p424bp.OffsetDateTime;
import ru.yoomoney.sdk.auth.api.ProcessType;
import ru.yoomoney.sdk.auth.api.account.select.C26181d;
import ru.yoomoney.sdk.auth.api.account.select.C26183e;
import ru.yoomoney.sdk.auth.api.account.select.C26184f;
import ru.yoomoney.sdk.auth.api.model.ApplicationInfo;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;

/* JADX INFO: loaded from: classes8.dex */
public class EmailConfirmFragmentArgs implements NavArgs {
    private final HashMap arguments;

    /* JADX INFO: loaded from: classes12.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(@NonNull String str, @NonNull OffsetDateTime offsetDateTime, @NonNull String str2, @NonNull OffsetDateTime offsetDateTime2, @NonNull ProcessType processType) {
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
            if (str2 == null) {
                throw new IllegalArgumentException("Argument \"email\" is marked as non-null but was passed a null value.");
            }
            map.put("email", str2);
            if (offsetDateTime2 == null) {
                throw new IllegalArgumentException("Argument \"nextResendFrom\" is marked as non-null but was passed a null value.");
            }
            map.put("nextResendFrom", offsetDateTime2);
            if (processType == null) {
                throw new IllegalArgumentException("Argument \"processType\" is marked as non-null but was passed a null value.");
            }
            map.put("processType", processType);
        }

        public Builder(@NonNull EmailConfirmFragmentArgs emailConfirmFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(emailConfirmFragmentArgs.arguments);
        }

        @NonNull
        public EmailConfirmFragmentArgs build() {
            return new EmailConfirmFragmentArgs(this.arguments);
        }

        @Nullable
        public ApplicationInfo getApplicationInfo() {
            return (ApplicationInfo) this.arguments.get("applicationInfo");
        }

        @NonNull
        public String getEmail() {
            return (String) this.arguments.get("email");
        }

        @NonNull
        public OffsetDateTime getExpireAt() {
            return (OffsetDateTime) this.arguments.get("expireAt");
        }

        public boolean getIsCurrentUserAccountEmail() {
            return ((Boolean) this.arguments.get("isCurrentUserAccountEmail")).booleanValue();
        }

        @NonNull
        public OffsetDateTime getNextResendFrom() {
            return (OffsetDateTime) this.arguments.get("nextResendFrom");
        }

        @NonNull
        public String getProcessId() {
            return (String) this.arguments.get(QrAuthDeclineWorkerKt.KEY_PROCESS_ID);
        }

        @NonNull
        public ProcessType getProcessType() {
            return (ProcessType) this.arguments.get("processType");
        }

        public int getSecretLength() {
            return ((Integer) this.arguments.get("secretLength")).intValue();
        }

        @NonNull
        public Builder setApplicationInfo(@Nullable ApplicationInfo applicationInfo) {
            this.arguments.put("applicationInfo", applicationInfo);
            return this;
        }

        @NonNull
        public Builder setEmail(@NonNull String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"email\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("email", str);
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
        public Builder setIsCurrentUserAccountEmail(boolean z2) {
            this.arguments.put("isCurrentUserAccountEmail", Boolean.valueOf(z2));
            return this;
        }

        @NonNull
        public Builder setNextResendFrom(@NonNull OffsetDateTime offsetDateTime) {
            if (offsetDateTime == null) {
                throw new IllegalArgumentException("Argument \"nextResendFrom\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("nextResendFrom", offsetDateTime);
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

        @NonNull
        public Builder setSecretLength(int i3) {
            this.arguments.put("secretLength", Integer.valueOf(i3));
            return this;
        }
    }

    private EmailConfirmFragmentArgs() {
        this.arguments = new HashMap();
    }

    private EmailConfirmFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }

    @NonNull
    public static EmailConfirmFragmentArgs fromBundle(@NonNull Bundle bundle) {
        EmailConfirmFragmentArgs emailConfirmFragmentArgs = new EmailConfirmFragmentArgs();
        if (!C26184f.m166016a(EmailConfirmFragmentArgs.class, bundle, QrAuthDeclineWorkerKt.KEY_PROCESS_ID)) {
            throw new IllegalArgumentException("Required argument \"processId\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString(QrAuthDeclineWorkerKt.KEY_PROCESS_ID);
        if (string == null) {
            throw new IllegalArgumentException("Argument \"processId\" is marked as non-null but was passed a null value.");
        }
        emailConfirmFragmentArgs.arguments.put(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, string);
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
        emailConfirmFragmentArgs.arguments.put("expireAt", offsetDateTime);
        if (!bundle.containsKey("email")) {
            throw new IllegalArgumentException("Required argument \"email\" is missing and does not have an android:defaultValue");
        }
        String string2 = bundle.getString("email");
        if (string2 == null) {
            throw new IllegalArgumentException("Argument \"email\" is marked as non-null but was passed a null value.");
        }
        emailConfirmFragmentArgs.arguments.put("email", string2);
        if (bundle.containsKey("secretLength")) {
            emailConfirmFragmentArgs.arguments.put("secretLength", Integer.valueOf(bundle.getInt("secretLength")));
        } else {
            emailConfirmFragmentArgs.arguments.put("secretLength", 6);
        }
        if (!bundle.containsKey("nextResendFrom")) {
            throw new IllegalArgumentException("Required argument \"nextResendFrom\" is missing and does not have an android:defaultValue");
        }
        if (!Parcelable.class.isAssignableFrom(OffsetDateTime.class) && !Serializable.class.isAssignableFrom(OffsetDateTime.class)) {
            throw new UnsupportedOperationException(C26183e.m166015a(OffsetDateTime.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
        }
        OffsetDateTime offsetDateTime2 = (OffsetDateTime) bundle.get("nextResendFrom");
        if (offsetDateTime2 == null) {
            throw new IllegalArgumentException("Argument \"nextResendFrom\" is marked as non-null but was passed a null value.");
        }
        emailConfirmFragmentArgs.arguments.put("nextResendFrom", offsetDateTime2);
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
        emailConfirmFragmentArgs.arguments.put("processType", processType);
        if (bundle.containsKey("isCurrentUserAccountEmail")) {
            emailConfirmFragmentArgs.arguments.put("isCurrentUserAccountEmail", Boolean.valueOf(bundle.getBoolean("isCurrentUserAccountEmail")));
        } else {
            emailConfirmFragmentArgs.arguments.put("isCurrentUserAccountEmail", Boolean.FALSE);
        }
        if (!bundle.containsKey("applicationInfo")) {
            emailConfirmFragmentArgs.arguments.put("applicationInfo", null);
        } else {
            if (!Parcelable.class.isAssignableFrom(ApplicationInfo.class) && !Serializable.class.isAssignableFrom(ApplicationInfo.class)) {
                throw new UnsupportedOperationException(C26183e.m166015a(ApplicationInfo.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
            }
            emailConfirmFragmentArgs.arguments.put("applicationInfo", (ApplicationInfo) bundle.get("applicationInfo"));
        }
        return emailConfirmFragmentArgs;
    }

    @NonNull
    public static EmailConfirmFragmentArgs fromSavedStateHandle(@NonNull SavedStateHandle savedStateHandle) {
        EmailConfirmFragmentArgs emailConfirmFragmentArgs = new EmailConfirmFragmentArgs();
        if (!savedStateHandle.m31432e(QrAuthDeclineWorkerKt.KEY_PROCESS_ID)) {
            throw new IllegalArgumentException("Required argument \"processId\" is missing and does not have an android:defaultValue");
        }
        String str = (String) savedStateHandle.m31433f(QrAuthDeclineWorkerKt.KEY_PROCESS_ID);
        if (str == null) {
            throw new IllegalArgumentException("Argument \"processId\" is marked as non-null but was passed a null value.");
        }
        emailConfirmFragmentArgs.arguments.put(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, str);
        if (!savedStateHandle.m31432e("expireAt")) {
            throw new IllegalArgumentException("Required argument \"expireAt\" is missing and does not have an android:defaultValue");
        }
        OffsetDateTime offsetDateTime = (OffsetDateTime) savedStateHandle.m31433f("expireAt");
        if (offsetDateTime == null) {
            throw new IllegalArgumentException("Argument \"expireAt\" is marked as non-null but was passed a null value.");
        }
        emailConfirmFragmentArgs.arguments.put("expireAt", offsetDateTime);
        if (!savedStateHandle.m31432e("email")) {
            throw new IllegalArgumentException("Required argument \"email\" is missing and does not have an android:defaultValue");
        }
        String str2 = (String) savedStateHandle.m31433f("email");
        if (str2 == null) {
            throw new IllegalArgumentException("Argument \"email\" is marked as non-null but was passed a null value.");
        }
        emailConfirmFragmentArgs.arguments.put("email", str2);
        if (savedStateHandle.m31432e("secretLength")) {
            Integer num = (Integer) savedStateHandle.m31433f("secretLength");
            num.intValue();
            emailConfirmFragmentArgs.arguments.put("secretLength", num);
        } else {
            emailConfirmFragmentArgs.arguments.put("secretLength", 6);
        }
        if (!savedStateHandle.m31432e("nextResendFrom")) {
            throw new IllegalArgumentException("Required argument \"nextResendFrom\" is missing and does not have an android:defaultValue");
        }
        OffsetDateTime offsetDateTime2 = (OffsetDateTime) savedStateHandle.m31433f("nextResendFrom");
        if (offsetDateTime2 == null) {
            throw new IllegalArgumentException("Argument \"nextResendFrom\" is marked as non-null but was passed a null value.");
        }
        emailConfirmFragmentArgs.arguments.put("nextResendFrom", offsetDateTime2);
        if (!savedStateHandle.m31432e("processType")) {
            throw new IllegalArgumentException("Required argument \"processType\" is missing and does not have an android:defaultValue");
        }
        ProcessType processType = (ProcessType) savedStateHandle.m31433f("processType");
        if (processType == null) {
            throw new IllegalArgumentException("Argument \"processType\" is marked as non-null but was passed a null value.");
        }
        emailConfirmFragmentArgs.arguments.put("processType", processType);
        if (savedStateHandle.m31432e("isCurrentUserAccountEmail")) {
            Boolean bool = (Boolean) savedStateHandle.m31433f("isCurrentUserAccountEmail");
            bool.booleanValue();
            emailConfirmFragmentArgs.arguments.put("isCurrentUserAccountEmail", bool);
        } else {
            emailConfirmFragmentArgs.arguments.put("isCurrentUserAccountEmail", Boolean.FALSE);
        }
        if (savedStateHandle.m31432e("applicationInfo")) {
            emailConfirmFragmentArgs.arguments.put("applicationInfo", (ApplicationInfo) savedStateHandle.m31433f("applicationInfo"));
        } else {
            emailConfirmFragmentArgs.arguments.put("applicationInfo", null);
        }
        return emailConfirmFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        EmailConfirmFragmentArgs emailConfirmFragmentArgs = (EmailConfirmFragmentArgs) obj;
        if (this.arguments.containsKey(QrAuthDeclineWorkerKt.KEY_PROCESS_ID) != emailConfirmFragmentArgs.arguments.containsKey(QrAuthDeclineWorkerKt.KEY_PROCESS_ID)) {
            return false;
        }
        if (getProcessId() == null ? emailConfirmFragmentArgs.getProcessId() != null : !getProcessId().equals(emailConfirmFragmentArgs.getProcessId())) {
            return false;
        }
        if (this.arguments.containsKey("expireAt") != emailConfirmFragmentArgs.arguments.containsKey("expireAt")) {
            return false;
        }
        if (getExpireAt() == null ? emailConfirmFragmentArgs.getExpireAt() != null : !getExpireAt().equals(emailConfirmFragmentArgs.getExpireAt())) {
            return false;
        }
        if (this.arguments.containsKey("email") != emailConfirmFragmentArgs.arguments.containsKey("email")) {
            return false;
        }
        if (getEmail() == null ? emailConfirmFragmentArgs.getEmail() != null : !getEmail().equals(emailConfirmFragmentArgs.getEmail())) {
            return false;
        }
        if (this.arguments.containsKey("secretLength") != emailConfirmFragmentArgs.arguments.containsKey("secretLength") || getSecretLength() != emailConfirmFragmentArgs.getSecretLength() || this.arguments.containsKey("nextResendFrom") != emailConfirmFragmentArgs.arguments.containsKey("nextResendFrom")) {
            return false;
        }
        if (getNextResendFrom() == null ? emailConfirmFragmentArgs.getNextResendFrom() != null : !getNextResendFrom().equals(emailConfirmFragmentArgs.getNextResendFrom())) {
            return false;
        }
        if (this.arguments.containsKey("processType") != emailConfirmFragmentArgs.arguments.containsKey("processType")) {
            return false;
        }
        if (getProcessType() == null ? emailConfirmFragmentArgs.getProcessType() != null : !getProcessType().equals(emailConfirmFragmentArgs.getProcessType())) {
            return false;
        }
        if (this.arguments.containsKey("isCurrentUserAccountEmail") == emailConfirmFragmentArgs.arguments.containsKey("isCurrentUserAccountEmail") && getIsCurrentUserAccountEmail() == emailConfirmFragmentArgs.getIsCurrentUserAccountEmail() && this.arguments.containsKey("applicationInfo") == emailConfirmFragmentArgs.arguments.containsKey("applicationInfo")) {
            return getApplicationInfo() == null ? emailConfirmFragmentArgs.getApplicationInfo() == null : getApplicationInfo().equals(emailConfirmFragmentArgs.getApplicationInfo());
        }
        return false;
    }

    @Nullable
    public ApplicationInfo getApplicationInfo() {
        return (ApplicationInfo) this.arguments.get("applicationInfo");
    }

    @NonNull
    public String getEmail() {
        return (String) this.arguments.get("email");
    }

    @NonNull
    public OffsetDateTime getExpireAt() {
        return (OffsetDateTime) this.arguments.get("expireAt");
    }

    public boolean getIsCurrentUserAccountEmail() {
        return ((Boolean) this.arguments.get("isCurrentUserAccountEmail")).booleanValue();
    }

    @NonNull
    public OffsetDateTime getNextResendFrom() {
        return (OffsetDateTime) this.arguments.get("nextResendFrom");
    }

    @NonNull
    public String getProcessId() {
        return (String) this.arguments.get(QrAuthDeclineWorkerKt.KEY_PROCESS_ID);
    }

    @NonNull
    public ProcessType getProcessType() {
        return (ProcessType) this.arguments.get("processType");
    }

    public int getSecretLength() {
        return ((Integer) this.arguments.get("secretLength")).intValue();
    }

    public int hashCode() {
        return (((getIsCurrentUserAccountEmail() ? 1 : 0) + ((((((getSecretLength() + (((((((getProcessId() != null ? getProcessId().hashCode() : 0) + 31) * 31) + (getExpireAt() != null ? getExpireAt().hashCode() : 0)) * 31) + (getEmail() != null ? getEmail().hashCode() : 0)) * 31)) * 31) + (getNextResendFrom() != null ? getNextResendFrom().hashCode() : 0)) * 31) + (getProcessType() != null ? getProcessType().hashCode() : 0)) * 31)) * 31) + (getApplicationInfo() != null ? getApplicationInfo().hashCode() : 0);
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
        if (this.arguments.containsKey("email")) {
            bundle.putString("email", (String) this.arguments.get("email"));
        }
        bundle.putInt("secretLength", this.arguments.containsKey("secretLength") ? ((Integer) this.arguments.get("secretLength")).intValue() : 6);
        if (this.arguments.containsKey("nextResendFrom")) {
            OffsetDateTime offsetDateTime2 = (OffsetDateTime) this.arguments.get("nextResendFrom");
            if (Parcelable.class.isAssignableFrom(OffsetDateTime.class) || offsetDateTime2 == null) {
                bundle.putParcelable("nextResendFrom", (Parcelable) Parcelable.class.cast(offsetDateTime2));
            } else {
                if (!Serializable.class.isAssignableFrom(OffsetDateTime.class)) {
                    throw new UnsupportedOperationException(C26183e.m166015a(OffsetDateTime.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
                }
                bundle.putSerializable("nextResendFrom", (Serializable) Serializable.class.cast(offsetDateTime2));
            }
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
        bundle.putBoolean("isCurrentUserAccountEmail", this.arguments.containsKey("isCurrentUserAccountEmail") ? ((Boolean) this.arguments.get("isCurrentUserAccountEmail")).booleanValue() : false);
        if (this.arguments.containsKey("applicationInfo")) {
            ApplicationInfo applicationInfo = (ApplicationInfo) this.arguments.get("applicationInfo");
            if (Parcelable.class.isAssignableFrom(ApplicationInfo.class) || applicationInfo == null) {
                bundle.putParcelable("applicationInfo", (Parcelable) Parcelable.class.cast(applicationInfo));
            } else {
                if (!Serializable.class.isAssignableFrom(ApplicationInfo.class)) {
                    throw new UnsupportedOperationException(C26183e.m166015a(ApplicationInfo.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
                }
                bundle.putSerializable("applicationInfo", (Serializable) Serializable.class.cast(applicationInfo));
            }
        } else {
            bundle.putSerializable("applicationInfo", null);
        }
        return bundle;
    }

    @NonNull
    public SavedStateHandle toSavedStateHandle() {
        Integer num;
        Boolean bool;
        Parcelable parcelable;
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
        if (this.arguments.containsKey("email")) {
            savedStateHandle.m31436j("email", (String) this.arguments.get("email"));
        }
        if (this.arguments.containsKey("secretLength")) {
            num = (Integer) this.arguments.get("secretLength");
            num.intValue();
        } else {
            num = 6;
        }
        savedStateHandle.m31436j("secretLength", num);
        if (this.arguments.containsKey("nextResendFrom")) {
            OffsetDateTime offsetDateTime2 = (OffsetDateTime) this.arguments.get("nextResendFrom");
            if (Parcelable.class.isAssignableFrom(OffsetDateTime.class) || offsetDateTime2 == null) {
                savedStateHandle.m31436j("nextResendFrom", (Parcelable) Parcelable.class.cast(offsetDateTime2));
            } else {
                if (!Serializable.class.isAssignableFrom(OffsetDateTime.class)) {
                    throw new UnsupportedOperationException(C26183e.m166015a(OffsetDateTime.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
                }
                savedStateHandle.m31436j("nextResendFrom", (Serializable) Serializable.class.cast(offsetDateTime2));
            }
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
        if (this.arguments.containsKey("isCurrentUserAccountEmail")) {
            bool = (Boolean) this.arguments.get("isCurrentUserAccountEmail");
            bool.booleanValue();
        } else {
            bool = Boolean.FALSE;
        }
        savedStateHandle.m31436j("isCurrentUserAccountEmail", bool);
        if (this.arguments.containsKey("applicationInfo")) {
            ApplicationInfo applicationInfo = (ApplicationInfo) this.arguments.get("applicationInfo");
            if (Parcelable.class.isAssignableFrom(ApplicationInfo.class) || applicationInfo == null) {
                parcelable = (Parcelable) Parcelable.class.cast(applicationInfo);
            } else {
                if (!Serializable.class.isAssignableFrom(ApplicationInfo.class)) {
                    throw new UnsupportedOperationException(C26183e.m166015a(ApplicationInfo.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
                }
                savedStateHandle.m31436j("applicationInfo", (Serializable) Serializable.class.cast(applicationInfo));
            }
            return savedStateHandle;
        }
        parcelable = null;
        savedStateHandle.m31436j("applicationInfo", parcelable);
        return savedStateHandle;
    }

    public String toString() {
        StringBuilder sbM166014a = C26181d.m166014a("EmailConfirmFragmentArgs{processId=");
        sbM166014a.append(getProcessId());
        sbM166014a.append(", expireAt=");
        sbM166014a.append(getExpireAt());
        sbM166014a.append(", email=");
        sbM166014a.append(getEmail());
        sbM166014a.append(", secretLength=");
        sbM166014a.append(getSecretLength());
        sbM166014a.append(", nextResendFrom=");
        sbM166014a.append(getNextResendFrom());
        sbM166014a.append(", processType=");
        sbM166014a.append(getProcessType());
        sbM166014a.append(", isCurrentUserAccountEmail=");
        sbM166014a.append(getIsCurrentUserAccountEmail());
        sbM166014a.append(", applicationInfo=");
        sbM166014a.append(getApplicationInfo());
        sbM166014a.append("}");
        return sbM166014a.toString();
    }
}
