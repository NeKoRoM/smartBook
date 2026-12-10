package ru.yoomoney.sdk.auth.passport;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.p504lifecycle.SavedStateHandle;
import androidx.p507navigation.NavArgs;
import java.io.Serializable;
import java.util.HashMap;
import ru.yoomoney.sdk.auth.api.account.model.UserAccount;
import ru.yoomoney.sdk.auth.api.account.select.C26181d;
import ru.yoomoney.sdk.auth.api.account.select.C26183e;
import ru.yoomoney.sdk.auth.api.account.select.C26184f;
import ru.yoomoney.sdk.auth.api.model.ProcessError;

/* JADX INFO: loaded from: classes8.dex */
public class PassportProfileFragmentArgs implements NavArgs {
    private final HashMap arguments;

    /* JADX INFO: loaded from: classes12.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder() {
            this.arguments = new HashMap();
        }

        public Builder(@NonNull PassportProfileFragmentArgs passportProfileFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(passportProfileFragmentArgs.arguments);
        }

        @NonNull
        public PassportProfileFragmentArgs build() {
            return new PassportProfileFragmentArgs(this.arguments);
        }

        @Nullable
        public UserAccount getAccount() {
            return (UserAccount) this.arguments.get("account");
        }

        @Nullable
        public ProcessError getProcessError() {
            return (ProcessError) this.arguments.get("processError");
        }

        public int getProcessTypeCode() {
            return ((Integer) this.arguments.get("processTypeCode")).intValue();
        }

        @Nullable
        public String getSuccessMessage() {
            return (String) this.arguments.get("successMessage");
        }

        @NonNull
        public Builder setAccount(@Nullable UserAccount userAccount) {
            this.arguments.put("account", userAccount);
            return this;
        }

        @NonNull
        public Builder setProcessError(@Nullable ProcessError processError) {
            this.arguments.put("processError", processError);
            return this;
        }

        @NonNull
        public Builder setProcessTypeCode(int i3) {
            this.arguments.put("processTypeCode", Integer.valueOf(i3));
            return this;
        }

        @NonNull
        public Builder setSuccessMessage(@Nullable String str) {
            this.arguments.put("successMessage", str);
            return this;
        }
    }

    private PassportProfileFragmentArgs() {
        this.arguments = new HashMap();
    }

    private PassportProfileFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }

    @NonNull
    public static PassportProfileFragmentArgs fromBundle(@NonNull Bundle bundle) {
        PassportProfileFragmentArgs passportProfileFragmentArgs = new PassportProfileFragmentArgs();
        if (!C26184f.m166016a(PassportProfileFragmentArgs.class, bundle, "account")) {
            passportProfileFragmentArgs.arguments.put("account", null);
        } else {
            if (!Parcelable.class.isAssignableFrom(UserAccount.class) && !Serializable.class.isAssignableFrom(UserAccount.class)) {
                throw new UnsupportedOperationException(C26183e.m166015a(UserAccount.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
            }
            passportProfileFragmentArgs.arguments.put("account", (UserAccount) bundle.get("account"));
        }
        if (!bundle.containsKey("processError")) {
            passportProfileFragmentArgs.arguments.put("processError", null);
        } else {
            if (!Parcelable.class.isAssignableFrom(ProcessError.class) && !Serializable.class.isAssignableFrom(ProcessError.class)) {
                throw new UnsupportedOperationException(C26183e.m166015a(ProcessError.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
            }
            passportProfileFragmentArgs.arguments.put("processError", (ProcessError) bundle.get("processError"));
        }
        if (bundle.containsKey("processTypeCode")) {
            passportProfileFragmentArgs.arguments.put("processTypeCode", Integer.valueOf(bundle.getInt("processTypeCode")));
        } else {
            passportProfileFragmentArgs.arguments.put("processTypeCode", -1);
        }
        if (bundle.containsKey("successMessage")) {
            passportProfileFragmentArgs.arguments.put("successMessage", bundle.getString("successMessage"));
        } else {
            passportProfileFragmentArgs.arguments.put("successMessage", null);
        }
        return passportProfileFragmentArgs;
    }

    @NonNull
    public static PassportProfileFragmentArgs fromSavedStateHandle(@NonNull SavedStateHandle savedStateHandle) {
        PassportProfileFragmentArgs passportProfileFragmentArgs = new PassportProfileFragmentArgs();
        if (savedStateHandle.m31432e("account")) {
            passportProfileFragmentArgs.arguments.put("account", (UserAccount) savedStateHandle.m31433f("account"));
        } else {
            passportProfileFragmentArgs.arguments.put("account", null);
        }
        if (savedStateHandle.m31432e("processError")) {
            passportProfileFragmentArgs.arguments.put("processError", (ProcessError) savedStateHandle.m31433f("processError"));
        } else {
            passportProfileFragmentArgs.arguments.put("processError", null);
        }
        if (savedStateHandle.m31432e("processTypeCode")) {
            Integer num = (Integer) savedStateHandle.m31433f("processTypeCode");
            num.intValue();
            passportProfileFragmentArgs.arguments.put("processTypeCode", num);
        } else {
            passportProfileFragmentArgs.arguments.put("processTypeCode", -1);
        }
        if (savedStateHandle.m31432e("successMessage")) {
            passportProfileFragmentArgs.arguments.put("successMessage", (String) savedStateHandle.m31433f("successMessage"));
        } else {
            passportProfileFragmentArgs.arguments.put("successMessage", null);
        }
        return passportProfileFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PassportProfileFragmentArgs passportProfileFragmentArgs = (PassportProfileFragmentArgs) obj;
        if (this.arguments.containsKey("account") != passportProfileFragmentArgs.arguments.containsKey("account")) {
            return false;
        }
        if (getAccount() == null ? passportProfileFragmentArgs.getAccount() != null : !getAccount().equals(passportProfileFragmentArgs.getAccount())) {
            return false;
        }
        if (this.arguments.containsKey("processError") != passportProfileFragmentArgs.arguments.containsKey("processError")) {
            return false;
        }
        if (getProcessError() == null ? passportProfileFragmentArgs.getProcessError() != null : !getProcessError().equals(passportProfileFragmentArgs.getProcessError())) {
            return false;
        }
        if (this.arguments.containsKey("processTypeCode") == passportProfileFragmentArgs.arguments.containsKey("processTypeCode") && getProcessTypeCode() == passportProfileFragmentArgs.getProcessTypeCode() && this.arguments.containsKey("successMessage") == passportProfileFragmentArgs.arguments.containsKey("successMessage")) {
            return getSuccessMessage() == null ? passportProfileFragmentArgs.getSuccessMessage() == null : getSuccessMessage().equals(passportProfileFragmentArgs.getSuccessMessage());
        }
        return false;
    }

    @Nullable
    public UserAccount getAccount() {
        return (UserAccount) this.arguments.get("account");
    }

    @Nullable
    public ProcessError getProcessError() {
        return (ProcessError) this.arguments.get("processError");
    }

    public int getProcessTypeCode() {
        return ((Integer) this.arguments.get("processTypeCode")).intValue();
    }

    @Nullable
    public String getSuccessMessage() {
        return (String) this.arguments.get("successMessage");
    }

    public int hashCode() {
        return ((getProcessTypeCode() + (((((getAccount() != null ? getAccount().hashCode() : 0) + 31) * 31) + (getProcessError() != null ? getProcessError().hashCode() : 0)) * 31)) * 31) + (getSuccessMessage() != null ? getSuccessMessage().hashCode() : 0);
    }

    @NonNull
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("account")) {
            UserAccount userAccount = (UserAccount) this.arguments.get("account");
            if (Parcelable.class.isAssignableFrom(UserAccount.class) || userAccount == null) {
                bundle.putParcelable("account", (Parcelable) Parcelable.class.cast(userAccount));
            } else {
                if (!Serializable.class.isAssignableFrom(UserAccount.class)) {
                    throw new UnsupportedOperationException(C26183e.m166015a(UserAccount.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
                }
                bundle.putSerializable("account", (Serializable) Serializable.class.cast(userAccount));
            }
        } else {
            bundle.putSerializable("account", null);
        }
        if (this.arguments.containsKey("processError")) {
            ProcessError processError = (ProcessError) this.arguments.get("processError");
            if (Parcelable.class.isAssignableFrom(ProcessError.class) || processError == null) {
                bundle.putParcelable("processError", (Parcelable) Parcelable.class.cast(processError));
            } else {
                if (!Serializable.class.isAssignableFrom(ProcessError.class)) {
                    throw new UnsupportedOperationException(C26183e.m166015a(ProcessError.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
                }
                bundle.putSerializable("processError", (Serializable) Serializable.class.cast(processError));
            }
        } else {
            bundle.putSerializable("processError", null);
        }
        bundle.putInt("processTypeCode", this.arguments.containsKey("processTypeCode") ? ((Integer) this.arguments.get("processTypeCode")).intValue() : -1);
        if (this.arguments.containsKey("successMessage")) {
            bundle.putString("successMessage", (String) this.arguments.get("successMessage"));
        } else {
            bundle.putString("successMessage", null);
        }
        return bundle;
    }

    @NonNull
    public SavedStateHandle toSavedStateHandle() {
        Integer num;
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (this.arguments.containsKey("account")) {
            UserAccount userAccount = (UserAccount) this.arguments.get("account");
            if (Parcelable.class.isAssignableFrom(UserAccount.class) || userAccount == null) {
                savedStateHandle.m31436j("account", (Parcelable) Parcelable.class.cast(userAccount));
            } else {
                if (!Serializable.class.isAssignableFrom(UserAccount.class)) {
                    throw new UnsupportedOperationException(C26183e.m166015a(UserAccount.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
                }
                savedStateHandle.m31436j("account", (Serializable) Serializable.class.cast(userAccount));
            }
        } else {
            savedStateHandle.m31436j("account", null);
        }
        if (this.arguments.containsKey("processError")) {
            ProcessError processError = (ProcessError) this.arguments.get("processError");
            if (Parcelable.class.isAssignableFrom(ProcessError.class) || processError == null) {
                savedStateHandle.m31436j("processError", (Parcelable) Parcelable.class.cast(processError));
            } else {
                if (!Serializable.class.isAssignableFrom(ProcessError.class)) {
                    throw new UnsupportedOperationException(C26183e.m166015a(ProcessError.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
                }
                savedStateHandle.m31436j("processError", (Serializable) Serializable.class.cast(processError));
            }
        } else {
            savedStateHandle.m31436j("processError", null);
        }
        if (this.arguments.containsKey("processTypeCode")) {
            num = (Integer) this.arguments.get("processTypeCode");
            num.intValue();
        } else {
            num = -1;
        }
        savedStateHandle.m31436j("processTypeCode", num);
        if (this.arguments.containsKey("successMessage")) {
            savedStateHandle.m31436j("successMessage", (String) this.arguments.get("successMessage"));
        } else {
            savedStateHandle.m31436j("successMessage", null);
        }
        return savedStateHandle;
    }

    public String toString() {
        StringBuilder sbM166014a = C26181d.m166014a("PassportProfileFragmentArgs{account=");
        sbM166014a.append(getAccount());
        sbM166014a.append(", processError=");
        sbM166014a.append(getProcessError());
        sbM166014a.append(", processTypeCode=");
        sbM166014a.append(getProcessTypeCode());
        sbM166014a.append(", successMessage=");
        sbM166014a.append(getSuccessMessage());
        sbM166014a.append("}");
        return sbM166014a.toString();
    }
}
