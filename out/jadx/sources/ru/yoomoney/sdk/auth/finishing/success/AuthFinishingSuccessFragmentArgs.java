package ru.yoomoney.sdk.auth.finishing.success;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.p504lifecycle.SavedStateHandle;
import androidx.p507navigation.NavArgs;
import java.io.Serializable;
import java.util.HashMap;
import ru.yoomoney.sdk.auth.YooMoneyAuth;
import ru.yoomoney.sdk.auth.api.ProcessType;
import ru.yoomoney.sdk.auth.api.account.select.C26181d;
import ru.yoomoney.sdk.auth.api.account.select.C26183e;
import ru.yoomoney.sdk.auth.api.account.select.C26184f;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.BindSocialAccountResult;
import ru.yoomoney.sdk.auth.api.model.ApplicationInfo;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;

/* JADX INFO: loaded from: classes9.dex */
public class AuthFinishingSuccessFragmentArgs implements NavArgs {
    private final HashMap arguments;

    /* JADX INFO: loaded from: classes8.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(@NonNull String str, @NonNull ProcessType processType) {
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
        }

        public Builder(@NonNull AuthFinishingSuccessFragmentArgs authFinishingSuccessFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(authFinishingSuccessFragmentArgs.arguments);
        }

        @NonNull
        public AuthFinishingSuccessFragmentArgs build() {
            return new AuthFinishingSuccessFragmentArgs(this.arguments);
        }

        @NonNull
        public String getAccessToken() {
            return (String) this.arguments.get(YooMoneyAuth.KEY_ACCESS_TOKEN);
        }

        @Nullable
        public ApplicationInfo getApplicationInfo() {
            return (ApplicationInfo) this.arguments.get("applicationInfo");
        }

        @Nullable
        public BindSocialAccountResult getBindSocialAccountResult() {
            return (BindSocialAccountResult) this.arguments.get("bindSocialAccountResult");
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
        public Builder setAccessToken(@NonNull String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"accessToken\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(YooMoneyAuth.KEY_ACCESS_TOKEN, str);
            return this;
        }

        @NonNull
        public Builder setApplicationInfo(@Nullable ApplicationInfo applicationInfo) {
            this.arguments.put("applicationInfo", applicationInfo);
            return this;
        }

        @NonNull
        public Builder setBindSocialAccountResult(@Nullable BindSocialAccountResult bindSocialAccountResult) {
            this.arguments.put("bindSocialAccountResult", bindSocialAccountResult);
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

    private AuthFinishingSuccessFragmentArgs() {
        this.arguments = new HashMap();
    }

    private AuthFinishingSuccessFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }

    @NonNull
    public static AuthFinishingSuccessFragmentArgs fromBundle(@NonNull Bundle bundle) {
        AuthFinishingSuccessFragmentArgs authFinishingSuccessFragmentArgs = new AuthFinishingSuccessFragmentArgs();
        if (C26184f.m166016a(AuthFinishingSuccessFragmentArgs.class, bundle, YooMoneyAuth.KEY_ACCESS_TOKEN)) {
            String string = bundle.getString(YooMoneyAuth.KEY_ACCESS_TOKEN);
            if (string == null) {
                throw new IllegalArgumentException("Argument \"accessToken\" is marked as non-null but was passed a null value.");
            }
            authFinishingSuccessFragmentArgs.arguments.put(YooMoneyAuth.KEY_ACCESS_TOKEN, string);
        } else {
            authFinishingSuccessFragmentArgs.arguments.put(YooMoneyAuth.KEY_ACCESS_TOKEN, "");
        }
        if (!bundle.containsKey(QrAuthDeclineWorkerKt.KEY_PROCESS_ID)) {
            throw new IllegalArgumentException("Required argument \"processId\" is missing and does not have an android:defaultValue");
        }
        String string2 = bundle.getString(QrAuthDeclineWorkerKt.KEY_PROCESS_ID);
        if (string2 == null) {
            throw new IllegalArgumentException("Argument \"processId\" is marked as non-null but was passed a null value.");
        }
        authFinishingSuccessFragmentArgs.arguments.put(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, string2);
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
        authFinishingSuccessFragmentArgs.arguments.put("processType", processType);
        if (!bundle.containsKey("bindSocialAccountResult")) {
            authFinishingSuccessFragmentArgs.arguments.put("bindSocialAccountResult", null);
        } else {
            if (!Parcelable.class.isAssignableFrom(BindSocialAccountResult.class) && !Serializable.class.isAssignableFrom(BindSocialAccountResult.class)) {
                throw new UnsupportedOperationException(C26183e.m166015a(BindSocialAccountResult.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
            }
            authFinishingSuccessFragmentArgs.arguments.put("bindSocialAccountResult", (BindSocialAccountResult) bundle.get("bindSocialAccountResult"));
        }
        if (!bundle.containsKey("applicationInfo")) {
            authFinishingSuccessFragmentArgs.arguments.put("applicationInfo", null);
        } else {
            if (!Parcelable.class.isAssignableFrom(ApplicationInfo.class) && !Serializable.class.isAssignableFrom(ApplicationInfo.class)) {
                throw new UnsupportedOperationException(C26183e.m166015a(ApplicationInfo.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
            }
            authFinishingSuccessFragmentArgs.arguments.put("applicationInfo", (ApplicationInfo) bundle.get("applicationInfo"));
        }
        return authFinishingSuccessFragmentArgs;
    }

    @NonNull
    public static AuthFinishingSuccessFragmentArgs fromSavedStateHandle(@NonNull SavedStateHandle savedStateHandle) {
        AuthFinishingSuccessFragmentArgs authFinishingSuccessFragmentArgs = new AuthFinishingSuccessFragmentArgs();
        if (savedStateHandle.m31432e(YooMoneyAuth.KEY_ACCESS_TOKEN)) {
            String str = (String) savedStateHandle.m31433f(YooMoneyAuth.KEY_ACCESS_TOKEN);
            if (str == null) {
                throw new IllegalArgumentException("Argument \"accessToken\" is marked as non-null but was passed a null value.");
            }
            authFinishingSuccessFragmentArgs.arguments.put(YooMoneyAuth.KEY_ACCESS_TOKEN, str);
        } else {
            authFinishingSuccessFragmentArgs.arguments.put(YooMoneyAuth.KEY_ACCESS_TOKEN, "");
        }
        if (!savedStateHandle.m31432e(QrAuthDeclineWorkerKt.KEY_PROCESS_ID)) {
            throw new IllegalArgumentException("Required argument \"processId\" is missing and does not have an android:defaultValue");
        }
        String str2 = (String) savedStateHandle.m31433f(QrAuthDeclineWorkerKt.KEY_PROCESS_ID);
        if (str2 == null) {
            throw new IllegalArgumentException("Argument \"processId\" is marked as non-null but was passed a null value.");
        }
        authFinishingSuccessFragmentArgs.arguments.put(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, str2);
        if (!savedStateHandle.m31432e("processType")) {
            throw new IllegalArgumentException("Required argument \"processType\" is missing and does not have an android:defaultValue");
        }
        ProcessType processType = (ProcessType) savedStateHandle.m31433f("processType");
        if (processType == null) {
            throw new IllegalArgumentException("Argument \"processType\" is marked as non-null but was passed a null value.");
        }
        authFinishingSuccessFragmentArgs.arguments.put("processType", processType);
        if (savedStateHandle.m31432e("bindSocialAccountResult")) {
            authFinishingSuccessFragmentArgs.arguments.put("bindSocialAccountResult", (BindSocialAccountResult) savedStateHandle.m31433f("bindSocialAccountResult"));
        } else {
            authFinishingSuccessFragmentArgs.arguments.put("bindSocialAccountResult", null);
        }
        if (savedStateHandle.m31432e("applicationInfo")) {
            authFinishingSuccessFragmentArgs.arguments.put("applicationInfo", (ApplicationInfo) savedStateHandle.m31433f("applicationInfo"));
        } else {
            authFinishingSuccessFragmentArgs.arguments.put("applicationInfo", null);
        }
        return authFinishingSuccessFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AuthFinishingSuccessFragmentArgs authFinishingSuccessFragmentArgs = (AuthFinishingSuccessFragmentArgs) obj;
        if (this.arguments.containsKey(YooMoneyAuth.KEY_ACCESS_TOKEN) != authFinishingSuccessFragmentArgs.arguments.containsKey(YooMoneyAuth.KEY_ACCESS_TOKEN)) {
            return false;
        }
        if (getAccessToken() == null ? authFinishingSuccessFragmentArgs.getAccessToken() != null : !getAccessToken().equals(authFinishingSuccessFragmentArgs.getAccessToken())) {
            return false;
        }
        if (this.arguments.containsKey(QrAuthDeclineWorkerKt.KEY_PROCESS_ID) != authFinishingSuccessFragmentArgs.arguments.containsKey(QrAuthDeclineWorkerKt.KEY_PROCESS_ID)) {
            return false;
        }
        if (getProcessId() == null ? authFinishingSuccessFragmentArgs.getProcessId() != null : !getProcessId().equals(authFinishingSuccessFragmentArgs.getProcessId())) {
            return false;
        }
        if (this.arguments.containsKey("processType") != authFinishingSuccessFragmentArgs.arguments.containsKey("processType")) {
            return false;
        }
        if (getProcessType() == null ? authFinishingSuccessFragmentArgs.getProcessType() != null : !getProcessType().equals(authFinishingSuccessFragmentArgs.getProcessType())) {
            return false;
        }
        if (this.arguments.containsKey("bindSocialAccountResult") != authFinishingSuccessFragmentArgs.arguments.containsKey("bindSocialAccountResult")) {
            return false;
        }
        if (getBindSocialAccountResult() == null ? authFinishingSuccessFragmentArgs.getBindSocialAccountResult() != null : !getBindSocialAccountResult().equals(authFinishingSuccessFragmentArgs.getBindSocialAccountResult())) {
            return false;
        }
        if (this.arguments.containsKey("applicationInfo") != authFinishingSuccessFragmentArgs.arguments.containsKey("applicationInfo")) {
            return false;
        }
        return getApplicationInfo() == null ? authFinishingSuccessFragmentArgs.getApplicationInfo() == null : getApplicationInfo().equals(authFinishingSuccessFragmentArgs.getApplicationInfo());
    }

    @NonNull
    public String getAccessToken() {
        return (String) this.arguments.get(YooMoneyAuth.KEY_ACCESS_TOKEN);
    }

    @Nullable
    public ApplicationInfo getApplicationInfo() {
        return (ApplicationInfo) this.arguments.get("applicationInfo");
    }

    @Nullable
    public BindSocialAccountResult getBindSocialAccountResult() {
        return (BindSocialAccountResult) this.arguments.get("bindSocialAccountResult");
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
        return (((((((((getAccessToken() != null ? getAccessToken().hashCode() : 0) + 31) * 31) + (getProcessId() != null ? getProcessId().hashCode() : 0)) * 31) + (getProcessType() != null ? getProcessType().hashCode() : 0)) * 31) + (getBindSocialAccountResult() != null ? getBindSocialAccountResult().hashCode() : 0)) * 31) + (getApplicationInfo() != null ? getApplicationInfo().hashCode() : 0);
    }

    @NonNull
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString(YooMoneyAuth.KEY_ACCESS_TOKEN, this.arguments.containsKey(YooMoneyAuth.KEY_ACCESS_TOKEN) ? (String) this.arguments.get(YooMoneyAuth.KEY_ACCESS_TOKEN) : "");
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
        if (this.arguments.containsKey("bindSocialAccountResult")) {
            BindSocialAccountResult bindSocialAccountResult = (BindSocialAccountResult) this.arguments.get("bindSocialAccountResult");
            if (Parcelable.class.isAssignableFrom(BindSocialAccountResult.class) || bindSocialAccountResult == null) {
                bundle.putParcelable("bindSocialAccountResult", (Parcelable) Parcelable.class.cast(bindSocialAccountResult));
            } else {
                if (!Serializable.class.isAssignableFrom(BindSocialAccountResult.class)) {
                    throw new UnsupportedOperationException(C26183e.m166015a(BindSocialAccountResult.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
                }
                bundle.putSerializable("bindSocialAccountResult", (Serializable) Serializable.class.cast(bindSocialAccountResult));
            }
        } else {
            bundle.putSerializable("bindSocialAccountResult", null);
        }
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
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        savedStateHandle.m31436j(YooMoneyAuth.KEY_ACCESS_TOKEN, this.arguments.containsKey(YooMoneyAuth.KEY_ACCESS_TOKEN) ? (String) this.arguments.get(YooMoneyAuth.KEY_ACCESS_TOKEN) : "");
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
        if (this.arguments.containsKey("bindSocialAccountResult")) {
            BindSocialAccountResult bindSocialAccountResult = (BindSocialAccountResult) this.arguments.get("bindSocialAccountResult");
            if (Parcelable.class.isAssignableFrom(BindSocialAccountResult.class) || bindSocialAccountResult == null) {
                savedStateHandle.m31436j("bindSocialAccountResult", (Parcelable) Parcelable.class.cast(bindSocialAccountResult));
            } else {
                if (!Serializable.class.isAssignableFrom(BindSocialAccountResult.class)) {
                    throw new UnsupportedOperationException(C26183e.m166015a(BindSocialAccountResult.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
                }
                savedStateHandle.m31436j("bindSocialAccountResult", (Serializable) Serializable.class.cast(bindSocialAccountResult));
            }
        } else {
            savedStateHandle.m31436j("bindSocialAccountResult", null);
        }
        if (this.arguments.containsKey("applicationInfo")) {
            ApplicationInfo applicationInfo = (ApplicationInfo) this.arguments.get("applicationInfo");
            if (Parcelable.class.isAssignableFrom(ApplicationInfo.class) || applicationInfo == null) {
                savedStateHandle.m31436j("applicationInfo", (Parcelable) Parcelable.class.cast(applicationInfo));
            } else {
                if (!Serializable.class.isAssignableFrom(ApplicationInfo.class)) {
                    throw new UnsupportedOperationException(C26183e.m166015a(ApplicationInfo.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
                }
                savedStateHandle.m31436j("applicationInfo", (Serializable) Serializable.class.cast(applicationInfo));
            }
        } else {
            savedStateHandle.m31436j("applicationInfo", null);
        }
        return savedStateHandle;
    }

    public String toString() {
        StringBuilder sbM166014a = C26181d.m166014a("AuthFinishingSuccessFragmentArgs{accessToken=");
        sbM166014a.append(getAccessToken());
        sbM166014a.append(", processId=");
        sbM166014a.append(getProcessId());
        sbM166014a.append(", processType=");
        sbM166014a.append(getProcessType());
        sbM166014a.append(", bindSocialAccountResult=");
        sbM166014a.append(getBindSocialAccountResult());
        sbM166014a.append(", applicationInfo=");
        sbM166014a.append(getApplicationInfo());
        sbM166014a.append("}");
        return sbM166014a.toString();
    }
}
