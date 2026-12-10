package ru.yoomoney.sdk.auth.password.finish;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.p504lifecycle.SavedStateHandle;
import androidx.p507navigation.NavArgs;
import java.io.Serializable;
import java.util.HashMap;
import ru.yoomoney.sdk.auth.api.ProcessType;
import ru.yoomoney.sdk.auth.api.account.select.C26181d;
import ru.yoomoney.sdk.auth.api.account.select.C26183e;
import ru.yoomoney.sdk.auth.api.account.select.C26184f;

/* JADX INFO: loaded from: classes8.dex */
public class PasswordFinishFragmentArgs implements NavArgs {
    private final HashMap arguments;

    /* JADX INFO: loaded from: classes14.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(@NonNull ProcessType processType) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (processType == null) {
                throw new IllegalArgumentException("Argument \"processType\" is marked as non-null but was passed a null value.");
            }
            map.put("processType", processType);
        }

        public Builder(@NonNull PasswordFinishFragmentArgs passwordFinishFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(passwordFinishFragmentArgs.arguments);
        }

        @NonNull
        public PasswordFinishFragmentArgs build() {
            return new PasswordFinishFragmentArgs(this.arguments);
        }

        @NonNull
        public ProcessType getProcessType() {
            return (ProcessType) this.arguments.get("processType");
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

    private PasswordFinishFragmentArgs() {
        this.arguments = new HashMap();
    }

    private PasswordFinishFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }

    @NonNull
    public static PasswordFinishFragmentArgs fromBundle(@NonNull Bundle bundle) {
        PasswordFinishFragmentArgs passwordFinishFragmentArgs = new PasswordFinishFragmentArgs();
        if (!C26184f.m166016a(PasswordFinishFragmentArgs.class, bundle, "processType")) {
            throw new IllegalArgumentException("Required argument \"processType\" is missing and does not have an android:defaultValue");
        }
        if (!Parcelable.class.isAssignableFrom(ProcessType.class) && !Serializable.class.isAssignableFrom(ProcessType.class)) {
            throw new UnsupportedOperationException(C26183e.m166015a(ProcessType.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
        }
        ProcessType processType = (ProcessType) bundle.get("processType");
        if (processType == null) {
            throw new IllegalArgumentException("Argument \"processType\" is marked as non-null but was passed a null value.");
        }
        passwordFinishFragmentArgs.arguments.put("processType", processType);
        return passwordFinishFragmentArgs;
    }

    @NonNull
    public static PasswordFinishFragmentArgs fromSavedStateHandle(@NonNull SavedStateHandle savedStateHandle) {
        PasswordFinishFragmentArgs passwordFinishFragmentArgs = new PasswordFinishFragmentArgs();
        if (!savedStateHandle.m31432e("processType")) {
            throw new IllegalArgumentException("Required argument \"processType\" is missing and does not have an android:defaultValue");
        }
        ProcessType processType = (ProcessType) savedStateHandle.m31433f("processType");
        if (processType == null) {
            throw new IllegalArgumentException("Argument \"processType\" is marked as non-null but was passed a null value.");
        }
        passwordFinishFragmentArgs.arguments.put("processType", processType);
        return passwordFinishFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PasswordFinishFragmentArgs passwordFinishFragmentArgs = (PasswordFinishFragmentArgs) obj;
        if (this.arguments.containsKey("processType") != passwordFinishFragmentArgs.arguments.containsKey("processType")) {
            return false;
        }
        return getProcessType() == null ? passwordFinishFragmentArgs.getProcessType() == null : getProcessType().equals(passwordFinishFragmentArgs.getProcessType());
    }

    @NonNull
    public ProcessType getProcessType() {
        return (ProcessType) this.arguments.get("processType");
    }

    public int hashCode() {
        return (getProcessType() != null ? getProcessType().hashCode() : 0) + 31;
    }

    @NonNull
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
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
        return bundle;
    }

    @NonNull
    public SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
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
        return savedStateHandle;
    }

    public String toString() {
        StringBuilder sbM166014a = C26181d.m166014a("PasswordFinishFragmentArgs{processType=");
        sbM166014a.append(getProcessType());
        sbM166014a.append("}");
        return sbM166014a.toString();
    }
}
