package ru.yoomoney.sdk.auth.api.login;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.p504lifecycle.SavedStateHandle;
import androidx.p507navigation.NavArgs;
import java.io.Serializable;
import java.util.HashMap;
import org.threeten.p424bp.OffsetDateTime;
import ru.yoomoney.sdk.auth.api.ProcessType;
import ru.yoomoney.sdk.auth.api.account.select.C26181d;
import ru.yoomoney.sdk.auth.api.account.select.C26183e;
import ru.yoomoney.sdk.auth.api.account.select.C26184f;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;

/* JADX INFO: loaded from: classes8.dex */
public class LoginEnterFragmentArgs implements NavArgs {
    private final HashMap arguments;

    /* JADX INFO: loaded from: classes9.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(@NonNull String str, @NonNull ProcessType processType, @NonNull OffsetDateTime offsetDateTime) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"processId\" is marked as non-null but was passed a null value.");
            }
            map.put(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, str);
            if (processType == null) {
                throw new IllegalArgumentException("Argument \"processType\" is marked as non-null but was passed a null value.");
            }
            map.put("processType", processType);
            if (offsetDateTime == null) {
                throw new IllegalArgumentException("Argument \"expireAt\" is marked as non-null but was passed a null value.");
            }
            map.put("expireAt", offsetDateTime);
        }

        public Builder(@NonNull LoginEnterFragmentArgs loginEnterFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(loginEnterFragmentArgs.arguments);
        }

        @NonNull
        public LoginEnterFragmentArgs build() {
            return new LoginEnterFragmentArgs(this.arguments);
        }

        @NonNull
        public OffsetDateTime getExpireAt() {
            return (OffsetDateTime) this.arguments.get("expireAt");
        }

        public boolean getPasswordRecoverySuccess() {
            return ((Boolean) this.arguments.get("passwordRecoverySuccess")).booleanValue();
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
        public Builder setExpireAt(@NonNull OffsetDateTime offsetDateTime) {
            if (offsetDateTime == null) {
                throw new IllegalArgumentException("Argument \"expireAt\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("expireAt", offsetDateTime);
            return this;
        }

        @NonNull
        public Builder setPasswordRecoverySuccess(boolean z2) {
            this.arguments.put("passwordRecoverySuccess", Boolean.valueOf(z2));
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

    private LoginEnterFragmentArgs() {
        this.arguments = new HashMap();
    }

    private LoginEnterFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }

    @NonNull
    public static LoginEnterFragmentArgs fromBundle(@NonNull Bundle bundle) {
        LoginEnterFragmentArgs loginEnterFragmentArgs = new LoginEnterFragmentArgs();
        if (!C26184f.m166016a(LoginEnterFragmentArgs.class, bundle, QrAuthDeclineWorkerKt.KEY_PROCESS_ID)) {
            throw new IllegalArgumentException("Required argument \"processId\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString(QrAuthDeclineWorkerKt.KEY_PROCESS_ID);
        if (string == null) {
            throw new IllegalArgumentException("Argument \"processId\" is marked as non-null but was passed a null value.");
        }
        loginEnterFragmentArgs.arguments.put(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, string);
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
        loginEnterFragmentArgs.arguments.put("processType", processType);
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
        loginEnterFragmentArgs.arguments.put("expireAt", offsetDateTime);
        if (bundle.containsKey("passwordRecoverySuccess")) {
            loginEnterFragmentArgs.arguments.put("passwordRecoverySuccess", Boolean.valueOf(bundle.getBoolean("passwordRecoverySuccess")));
        } else {
            loginEnterFragmentArgs.arguments.put("passwordRecoverySuccess", Boolean.FALSE);
        }
        return loginEnterFragmentArgs;
    }

    @NonNull
    public static LoginEnterFragmentArgs fromSavedStateHandle(@NonNull SavedStateHandle savedStateHandle) {
        LoginEnterFragmentArgs loginEnterFragmentArgs = new LoginEnterFragmentArgs();
        if (!savedStateHandle.m31432e(QrAuthDeclineWorkerKt.KEY_PROCESS_ID)) {
            throw new IllegalArgumentException("Required argument \"processId\" is missing and does not have an android:defaultValue");
        }
        String str = (String) savedStateHandle.m31433f(QrAuthDeclineWorkerKt.KEY_PROCESS_ID);
        if (str == null) {
            throw new IllegalArgumentException("Argument \"processId\" is marked as non-null but was passed a null value.");
        }
        loginEnterFragmentArgs.arguments.put(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, str);
        if (!savedStateHandle.m31432e("processType")) {
            throw new IllegalArgumentException("Required argument \"processType\" is missing and does not have an android:defaultValue");
        }
        ProcessType processType = (ProcessType) savedStateHandle.m31433f("processType");
        if (processType == null) {
            throw new IllegalArgumentException("Argument \"processType\" is marked as non-null but was passed a null value.");
        }
        loginEnterFragmentArgs.arguments.put("processType", processType);
        if (!savedStateHandle.m31432e("expireAt")) {
            throw new IllegalArgumentException("Required argument \"expireAt\" is missing and does not have an android:defaultValue");
        }
        OffsetDateTime offsetDateTime = (OffsetDateTime) savedStateHandle.m31433f("expireAt");
        if (offsetDateTime == null) {
            throw new IllegalArgumentException("Argument \"expireAt\" is marked as non-null but was passed a null value.");
        }
        loginEnterFragmentArgs.arguments.put("expireAt", offsetDateTime);
        if (savedStateHandle.m31432e("passwordRecoverySuccess")) {
            Boolean bool = (Boolean) savedStateHandle.m31433f("passwordRecoverySuccess");
            bool.booleanValue();
            loginEnterFragmentArgs.arguments.put("passwordRecoverySuccess", bool);
        } else {
            loginEnterFragmentArgs.arguments.put("passwordRecoverySuccess", Boolean.FALSE);
        }
        return loginEnterFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        LoginEnterFragmentArgs loginEnterFragmentArgs = (LoginEnterFragmentArgs) obj;
        if (this.arguments.containsKey(QrAuthDeclineWorkerKt.KEY_PROCESS_ID) != loginEnterFragmentArgs.arguments.containsKey(QrAuthDeclineWorkerKt.KEY_PROCESS_ID)) {
            return false;
        }
        if (getProcessId() == null ? loginEnterFragmentArgs.getProcessId() != null : !getProcessId().equals(loginEnterFragmentArgs.getProcessId())) {
            return false;
        }
        if (this.arguments.containsKey("processType") != loginEnterFragmentArgs.arguments.containsKey("processType")) {
            return false;
        }
        if (getProcessType() == null ? loginEnterFragmentArgs.getProcessType() != null : !getProcessType().equals(loginEnterFragmentArgs.getProcessType())) {
            return false;
        }
        if (this.arguments.containsKey("expireAt") != loginEnterFragmentArgs.arguments.containsKey("expireAt")) {
            return false;
        }
        if (getExpireAt() == null ? loginEnterFragmentArgs.getExpireAt() == null : getExpireAt().equals(loginEnterFragmentArgs.getExpireAt())) {
            return this.arguments.containsKey("passwordRecoverySuccess") == loginEnterFragmentArgs.arguments.containsKey("passwordRecoverySuccess") && getPasswordRecoverySuccess() == loginEnterFragmentArgs.getPasswordRecoverySuccess();
        }
        return false;
    }

    @NonNull
    public OffsetDateTime getExpireAt() {
        return (OffsetDateTime) this.arguments.get("expireAt");
    }

    public boolean getPasswordRecoverySuccess() {
        return ((Boolean) this.arguments.get("passwordRecoverySuccess")).booleanValue();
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
        return (getPasswordRecoverySuccess() ? 1 : 0) + (((((((getProcessId() != null ? getProcessId().hashCode() : 0) + 31) * 31) + (getProcessType() != null ? getProcessType().hashCode() : 0)) * 31) + (getExpireAt() != null ? getExpireAt().hashCode() : 0)) * 31);
    }

    @NonNull
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey(QrAuthDeclineWorkerKt.KEY_PROCESS_ID)) {
            bundle.putString(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, (String) this.arguments.get(QrAuthDeclineWorkerKt.KEY_PROCESS_ID));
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
        bundle.putBoolean("passwordRecoverySuccess", this.arguments.containsKey("passwordRecoverySuccess") ? ((Boolean) this.arguments.get("passwordRecoverySuccess")).booleanValue() : false);
        return bundle;
    }

    @NonNull
    public SavedStateHandle toSavedStateHandle() {
        Boolean bool;
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (this.arguments.containsKey(QrAuthDeclineWorkerKt.KEY_PROCESS_ID)) {
            savedStateHandle.m31436j(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, (String) this.arguments.get(QrAuthDeclineWorkerKt.KEY_PROCESS_ID));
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
        if (this.arguments.containsKey("passwordRecoverySuccess")) {
            bool = (Boolean) this.arguments.get("passwordRecoverySuccess");
            bool.booleanValue();
        } else {
            bool = Boolean.FALSE;
        }
        savedStateHandle.m31436j("passwordRecoverySuccess", bool);
        return savedStateHandle;
    }

    public String toString() {
        StringBuilder sbM166014a = C26181d.m166014a("LoginEnterFragmentArgs{processId=");
        sbM166014a.append(getProcessId());
        sbM166014a.append(", processType=");
        sbM166014a.append(getProcessType());
        sbM166014a.append(", expireAt=");
        sbM166014a.append(getExpireAt());
        sbM166014a.append(", passwordRecoverySuccess=");
        sbM166014a.append(getPasswordRecoverySuccess());
        sbM166014a.append("}");
        return sbM166014a.toString();
    }
}
