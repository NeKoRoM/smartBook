package ru.yoomoney.sdk.auth.loading;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.p504lifecycle.SavedStateHandle;
import androidx.p507navigation.NavArgs;
import java.util.HashMap;
import ru.yoomoney.sdk.auth.api.account.select.C26181d;
import ru.yoomoney.sdk.auth.api.account.select.C26184f;

/* JADX INFO: loaded from: classes4.dex */
public class AuthLoadingFragmentArgs implements NavArgs {
    private final HashMap arguments;

    /* JADX INFO: loaded from: classes10.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder() {
            this.arguments = new HashMap();
        }

        public Builder(@NonNull AuthLoadingFragmentArgs authLoadingFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(authLoadingFragmentArgs.arguments);
        }

        @NonNull
        public AuthLoadingFragmentArgs build() {
            return new AuthLoadingFragmentArgs(this.arguments);
        }

        public boolean getIsForcedEnrollment() {
            return ((Boolean) this.arguments.get("isForcedEnrollment")).booleanValue();
        }

        @NonNull
        public Builder setIsForcedEnrollment(boolean z2) {
            this.arguments.put("isForcedEnrollment", Boolean.valueOf(z2));
            return this;
        }
    }

    private AuthLoadingFragmentArgs() {
        this.arguments = new HashMap();
    }

    private AuthLoadingFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }

    @NonNull
    public static AuthLoadingFragmentArgs fromBundle(@NonNull Bundle bundle) {
        AuthLoadingFragmentArgs authLoadingFragmentArgs = new AuthLoadingFragmentArgs();
        if (C26184f.m166016a(AuthLoadingFragmentArgs.class, bundle, "isForcedEnrollment")) {
            authLoadingFragmentArgs.arguments.put("isForcedEnrollment", Boolean.valueOf(bundle.getBoolean("isForcedEnrollment")));
        } else {
            authLoadingFragmentArgs.arguments.put("isForcedEnrollment", Boolean.FALSE);
        }
        return authLoadingFragmentArgs;
    }

    @NonNull
    public static AuthLoadingFragmentArgs fromSavedStateHandle(@NonNull SavedStateHandle savedStateHandle) {
        AuthLoadingFragmentArgs authLoadingFragmentArgs = new AuthLoadingFragmentArgs();
        if (savedStateHandle.m31432e("isForcedEnrollment")) {
            Boolean bool = (Boolean) savedStateHandle.m31433f("isForcedEnrollment");
            bool.booleanValue();
            authLoadingFragmentArgs.arguments.put("isForcedEnrollment", bool);
        } else {
            authLoadingFragmentArgs.arguments.put("isForcedEnrollment", Boolean.FALSE);
        }
        return authLoadingFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AuthLoadingFragmentArgs authLoadingFragmentArgs = (AuthLoadingFragmentArgs) obj;
        return this.arguments.containsKey("isForcedEnrollment") == authLoadingFragmentArgs.arguments.containsKey("isForcedEnrollment") && getIsForcedEnrollment() == authLoadingFragmentArgs.getIsForcedEnrollment();
    }

    public boolean getIsForcedEnrollment() {
        return ((Boolean) this.arguments.get("isForcedEnrollment")).booleanValue();
    }

    public int hashCode() {
        return (getIsForcedEnrollment() ? 1 : 0) + 31;
    }

    @NonNull
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isForcedEnrollment", this.arguments.containsKey("isForcedEnrollment") ? ((Boolean) this.arguments.get("isForcedEnrollment")).booleanValue() : false);
        return bundle;
    }

    @NonNull
    public SavedStateHandle toSavedStateHandle() {
        Boolean bool;
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (this.arguments.containsKey("isForcedEnrollment")) {
            bool = (Boolean) this.arguments.get("isForcedEnrollment");
            bool.booleanValue();
        } else {
            bool = Boolean.FALSE;
        }
        savedStateHandle.m31436j("isForcedEnrollment", bool);
        return savedStateHandle;
    }

    public String toString() {
        StringBuilder sbM166014a = C26181d.m166014a("AuthLoadingFragmentArgs{isForcedEnrollment=");
        sbM166014a.append(getIsForcedEnrollment());
        sbM166014a.append("}");
        return sbM166014a.toString();
    }
}
