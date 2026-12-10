package ru.yoomoney.sdk.auth.oauth.notFound;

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
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;

/* JADX INFO: loaded from: classes8.dex */
public class OauthNotFoundFragmentArgs implements NavArgs {
    private final HashMap arguments;

    /* JADX INFO: loaded from: classes14.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(@NonNull String str, @NonNull ProcessError processError) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"processId\" is marked as non-null but was passed a null value.");
            }
            map.put(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, str);
            if (processError == null) {
                throw new IllegalArgumentException("Argument \"processError\" is marked as non-null but was passed a null value.");
            }
            map.put("processError", processError);
        }

        public Builder(@NonNull OauthNotFoundFragmentArgs oauthNotFoundFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(oauthNotFoundFragmentArgs.arguments);
        }

        @NonNull
        public OauthNotFoundFragmentArgs build() {
            return new OauthNotFoundFragmentArgs(this.arguments);
        }

        @NonNull
        public ProcessError getProcessError() {
            return (ProcessError) this.arguments.get("processError");
        }

        @NonNull
        public String getProcessId() {
            return (String) this.arguments.get(QrAuthDeclineWorkerKt.KEY_PROCESS_ID);
        }

        @NonNull
        public Builder setProcessError(@NonNull ProcessError processError) {
            if (processError == null) {
                throw new IllegalArgumentException("Argument \"processError\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("processError", processError);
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
    }

    private OauthNotFoundFragmentArgs() {
        this.arguments = new HashMap();
    }

    private OauthNotFoundFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }

    @NonNull
    public static OauthNotFoundFragmentArgs fromBundle(@NonNull Bundle bundle) {
        OauthNotFoundFragmentArgs oauthNotFoundFragmentArgs = new OauthNotFoundFragmentArgs();
        if (!C26184f.m166016a(OauthNotFoundFragmentArgs.class, bundle, QrAuthDeclineWorkerKt.KEY_PROCESS_ID)) {
            throw new IllegalArgumentException("Required argument \"processId\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString(QrAuthDeclineWorkerKt.KEY_PROCESS_ID);
        if (string == null) {
            throw new IllegalArgumentException("Argument \"processId\" is marked as non-null but was passed a null value.");
        }
        oauthNotFoundFragmentArgs.arguments.put(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, string);
        if (!bundle.containsKey("processError")) {
            throw new IllegalArgumentException("Required argument \"processError\" is missing and does not have an android:defaultValue");
        }
        if (!Parcelable.class.isAssignableFrom(ProcessError.class) && !Serializable.class.isAssignableFrom(ProcessError.class)) {
            throw new UnsupportedOperationException(C26183e.m166015a(ProcessError.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
        }
        ProcessError processError = (ProcessError) bundle.get("processError");
        if (processError == null) {
            throw new IllegalArgumentException("Argument \"processError\" is marked as non-null but was passed a null value.");
        }
        oauthNotFoundFragmentArgs.arguments.put("processError", processError);
        return oauthNotFoundFragmentArgs;
    }

    @NonNull
    public static OauthNotFoundFragmentArgs fromSavedStateHandle(@NonNull SavedStateHandle savedStateHandle) {
        OauthNotFoundFragmentArgs oauthNotFoundFragmentArgs = new OauthNotFoundFragmentArgs();
        if (!savedStateHandle.m31432e(QrAuthDeclineWorkerKt.KEY_PROCESS_ID)) {
            throw new IllegalArgumentException("Required argument \"processId\" is missing and does not have an android:defaultValue");
        }
        String str = (String) savedStateHandle.m31433f(QrAuthDeclineWorkerKt.KEY_PROCESS_ID);
        if (str == null) {
            throw new IllegalArgumentException("Argument \"processId\" is marked as non-null but was passed a null value.");
        }
        oauthNotFoundFragmentArgs.arguments.put(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, str);
        if (!savedStateHandle.m31432e("processError")) {
            throw new IllegalArgumentException("Required argument \"processError\" is missing and does not have an android:defaultValue");
        }
        ProcessError processError = (ProcessError) savedStateHandle.m31433f("processError");
        if (processError == null) {
            throw new IllegalArgumentException("Argument \"processError\" is marked as non-null but was passed a null value.");
        }
        oauthNotFoundFragmentArgs.arguments.put("processError", processError);
        return oauthNotFoundFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        OauthNotFoundFragmentArgs oauthNotFoundFragmentArgs = (OauthNotFoundFragmentArgs) obj;
        if (this.arguments.containsKey(QrAuthDeclineWorkerKt.KEY_PROCESS_ID) != oauthNotFoundFragmentArgs.arguments.containsKey(QrAuthDeclineWorkerKt.KEY_PROCESS_ID)) {
            return false;
        }
        if (getProcessId() == null ? oauthNotFoundFragmentArgs.getProcessId() != null : !getProcessId().equals(oauthNotFoundFragmentArgs.getProcessId())) {
            return false;
        }
        if (this.arguments.containsKey("processError") != oauthNotFoundFragmentArgs.arguments.containsKey("processError")) {
            return false;
        }
        return getProcessError() == null ? oauthNotFoundFragmentArgs.getProcessError() == null : getProcessError().equals(oauthNotFoundFragmentArgs.getProcessError());
    }

    @NonNull
    public ProcessError getProcessError() {
        return (ProcessError) this.arguments.get("processError");
    }

    @NonNull
    public String getProcessId() {
        return (String) this.arguments.get(QrAuthDeclineWorkerKt.KEY_PROCESS_ID);
    }

    public int hashCode() {
        return (((getProcessId() != null ? getProcessId().hashCode() : 0) + 31) * 31) + (getProcessError() != null ? getProcessError().hashCode() : 0);
    }

    @NonNull
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey(QrAuthDeclineWorkerKt.KEY_PROCESS_ID)) {
            bundle.putString(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, (String) this.arguments.get(QrAuthDeclineWorkerKt.KEY_PROCESS_ID));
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
        }
        return bundle;
    }

    @NonNull
    public SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (this.arguments.containsKey(QrAuthDeclineWorkerKt.KEY_PROCESS_ID)) {
            savedStateHandle.m31436j(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, (String) this.arguments.get(QrAuthDeclineWorkerKt.KEY_PROCESS_ID));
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
        }
        return savedStateHandle;
    }

    public String toString() {
        StringBuilder sbM166014a = C26181d.m166014a("OauthNotFoundFragmentArgs{processId=");
        sbM166014a.append(getProcessId());
        sbM166014a.append(", processError=");
        sbM166014a.append(getProcessError());
        sbM166014a.append("}");
        return sbM166014a.toString();
    }
}
