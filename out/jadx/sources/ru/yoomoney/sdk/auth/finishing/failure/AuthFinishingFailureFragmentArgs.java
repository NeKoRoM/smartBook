package ru.yoomoney.sdk.auth.finishing.failure;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.p504lifecycle.SavedStateHandle;
import androidx.p507navigation.NavArgs;
import java.io.Serializable;
import java.util.HashMap;
import ru.yoomoney.sdk.auth.api.account.select.C26181d;
import ru.yoomoney.sdk.auth.api.account.select.C26183e;
import ru.yoomoney.sdk.auth.api.account.select.C26184f;
import ru.yoomoney.sdk.auth.api.model.ProcessError;

/* JADX INFO: loaded from: classes8.dex */
public class AuthFinishingFailureFragmentArgs implements NavArgs {
    private final HashMap arguments;

    /* JADX INFO: loaded from: classes12.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(@NonNull ProcessError processError) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (processError == null) {
                throw new IllegalArgumentException("Argument \"processError\" is marked as non-null but was passed a null value.");
            }
            map.put("processError", processError);
        }

        public Builder(@NonNull AuthFinishingFailureFragmentArgs authFinishingFailureFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(authFinishingFailureFragmentArgs.arguments);
        }

        @NonNull
        public AuthFinishingFailureFragmentArgs build() {
            return new AuthFinishingFailureFragmentArgs(this.arguments);
        }

        @NonNull
        public ProcessError getProcessError() {
            return (ProcessError) this.arguments.get("processError");
        }

        @NonNull
        public Builder setProcessError(@NonNull ProcessError processError) {
            if (processError == null) {
                throw new IllegalArgumentException("Argument \"processError\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("processError", processError);
            return this;
        }
    }

    private AuthFinishingFailureFragmentArgs() {
        this.arguments = new HashMap();
    }

    private AuthFinishingFailureFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }

    @NonNull
    public static AuthFinishingFailureFragmentArgs fromBundle(@NonNull Bundle bundle) {
        AuthFinishingFailureFragmentArgs authFinishingFailureFragmentArgs = new AuthFinishingFailureFragmentArgs();
        if (!C26184f.m166016a(AuthFinishingFailureFragmentArgs.class, bundle, "processError")) {
            throw new IllegalArgumentException("Required argument \"processError\" is missing and does not have an android:defaultValue");
        }
        if (!Parcelable.class.isAssignableFrom(ProcessError.class) && !Serializable.class.isAssignableFrom(ProcessError.class)) {
            throw new UnsupportedOperationException(C26183e.m166015a(ProcessError.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
        }
        ProcessError processError = (ProcessError) bundle.get("processError");
        if (processError == null) {
            throw new IllegalArgumentException("Argument \"processError\" is marked as non-null but was passed a null value.");
        }
        authFinishingFailureFragmentArgs.arguments.put("processError", processError);
        return authFinishingFailureFragmentArgs;
    }

    @NonNull
    public static AuthFinishingFailureFragmentArgs fromSavedStateHandle(@NonNull SavedStateHandle savedStateHandle) {
        AuthFinishingFailureFragmentArgs authFinishingFailureFragmentArgs = new AuthFinishingFailureFragmentArgs();
        if (!savedStateHandle.m31432e("processError")) {
            throw new IllegalArgumentException("Required argument \"processError\" is missing and does not have an android:defaultValue");
        }
        ProcessError processError = (ProcessError) savedStateHandle.m31433f("processError");
        if (processError == null) {
            throw new IllegalArgumentException("Argument \"processError\" is marked as non-null but was passed a null value.");
        }
        authFinishingFailureFragmentArgs.arguments.put("processError", processError);
        return authFinishingFailureFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AuthFinishingFailureFragmentArgs authFinishingFailureFragmentArgs = (AuthFinishingFailureFragmentArgs) obj;
        if (this.arguments.containsKey("processError") != authFinishingFailureFragmentArgs.arguments.containsKey("processError")) {
            return false;
        }
        return getProcessError() == null ? authFinishingFailureFragmentArgs.getProcessError() == null : getProcessError().equals(authFinishingFailureFragmentArgs.getProcessError());
    }

    @NonNull
    public ProcessError getProcessError() {
        return (ProcessError) this.arguments.get("processError");
    }

    public int hashCode() {
        return (getProcessError() != null ? getProcessError().hashCode() : 0) + 31;
    }

    @NonNull
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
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
        }
        return bundle;
    }

    @NonNull
    public SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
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
        }
        return savedStateHandle;
    }

    public String toString() {
        StringBuilder sbM166014a = C26181d.m166014a("AuthFinishingFailureFragmentArgs{processError=");
        sbM166014a.append(getProcessError());
        sbM166014a.append("}");
        return sbM166014a.toString();
    }
}
