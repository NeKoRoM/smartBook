package ru.yoomoney.sdk.auth.auxToken;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.p504lifecycle.SavedStateHandle;
import androidx.p507navigation.NavArgs;
import java.util.Arrays;
import java.util.HashMap;
import ru.yoomoney.sdk.auth.api.account.select.C26181d;
import ru.yoomoney.sdk.auth.api.account.select.C26184f;

/* JADX INFO: loaded from: classes8.dex */
public class AuxTokenIssueFragmentArgs implements NavArgs {
    private final HashMap arguments;

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(@NonNull String str, @NonNull String[] strArr, @NonNull String str2) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"token\" is marked as non-null but was passed a null value.");
            }
            map.put("token", str);
            if (strArr == null) {
                throw new IllegalArgumentException("Argument \"scopes\" is marked as non-null but was passed a null value.");
            }
            map.put("scopes", strArr);
            if (str2 == null) {
                throw new IllegalArgumentException("Argument \"authCenterClientId\" is marked as non-null but was passed a null value.");
            }
            map.put("authCenterClientId", str2);
        }

        public Builder(@NonNull AuxTokenIssueFragmentArgs auxTokenIssueFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(auxTokenIssueFragmentArgs.arguments);
        }

        @NonNull
        public AuxTokenIssueFragmentArgs build() {
            return new AuxTokenIssueFragmentArgs(this.arguments);
        }

        @NonNull
        public String getAuthCenterClientId() {
            return (String) this.arguments.get("authCenterClientId");
        }

        @NonNull
        public String[] getScopes() {
            return (String[]) this.arguments.get("scopes");
        }

        @NonNull
        public String getToken() {
            return (String) this.arguments.get("token");
        }

        @NonNull
        public Builder setAuthCenterClientId(@NonNull String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"authCenterClientId\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("authCenterClientId", str);
            return this;
        }

        @NonNull
        public Builder setScopes(@NonNull String[] strArr) {
            if (strArr == null) {
                throw new IllegalArgumentException("Argument \"scopes\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("scopes", strArr);
            return this;
        }

        @NonNull
        public Builder setToken(@NonNull String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"token\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("token", str);
            return this;
        }
    }

    private AuxTokenIssueFragmentArgs() {
        this.arguments = new HashMap();
    }

    private AuxTokenIssueFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }

    @NonNull
    public static AuxTokenIssueFragmentArgs fromBundle(@NonNull Bundle bundle) {
        AuxTokenIssueFragmentArgs auxTokenIssueFragmentArgs = new AuxTokenIssueFragmentArgs();
        if (!C26184f.m166016a(AuxTokenIssueFragmentArgs.class, bundle, "token")) {
            throw new IllegalArgumentException("Required argument \"token\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString("token");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"token\" is marked as non-null but was passed a null value.");
        }
        auxTokenIssueFragmentArgs.arguments.put("token", string);
        if (!bundle.containsKey("scopes")) {
            throw new IllegalArgumentException("Required argument \"scopes\" is missing and does not have an android:defaultValue");
        }
        String[] stringArray = bundle.getStringArray("scopes");
        if (stringArray == null) {
            throw new IllegalArgumentException("Argument \"scopes\" is marked as non-null but was passed a null value.");
        }
        auxTokenIssueFragmentArgs.arguments.put("scopes", stringArray);
        if (!bundle.containsKey("authCenterClientId")) {
            throw new IllegalArgumentException("Required argument \"authCenterClientId\" is missing and does not have an android:defaultValue");
        }
        String string2 = bundle.getString("authCenterClientId");
        if (string2 == null) {
            throw new IllegalArgumentException("Argument \"authCenterClientId\" is marked as non-null but was passed a null value.");
        }
        auxTokenIssueFragmentArgs.arguments.put("authCenterClientId", string2);
        return auxTokenIssueFragmentArgs;
    }

    @NonNull
    public static AuxTokenIssueFragmentArgs fromSavedStateHandle(@NonNull SavedStateHandle savedStateHandle) {
        AuxTokenIssueFragmentArgs auxTokenIssueFragmentArgs = new AuxTokenIssueFragmentArgs();
        if (!savedStateHandle.m31432e("token")) {
            throw new IllegalArgumentException("Required argument \"token\" is missing and does not have an android:defaultValue");
        }
        String str = (String) savedStateHandle.m31433f("token");
        if (str == null) {
            throw new IllegalArgumentException("Argument \"token\" is marked as non-null but was passed a null value.");
        }
        auxTokenIssueFragmentArgs.arguments.put("token", str);
        if (!savedStateHandle.m31432e("scopes")) {
            throw new IllegalArgumentException("Required argument \"scopes\" is missing and does not have an android:defaultValue");
        }
        String[] strArr = (String[]) savedStateHandle.m31433f("scopes");
        if (strArr == null) {
            throw new IllegalArgumentException("Argument \"scopes\" is marked as non-null but was passed a null value.");
        }
        auxTokenIssueFragmentArgs.arguments.put("scopes", strArr);
        if (!savedStateHandle.m31432e("authCenterClientId")) {
            throw new IllegalArgumentException("Required argument \"authCenterClientId\" is missing and does not have an android:defaultValue");
        }
        String str2 = (String) savedStateHandle.m31433f("authCenterClientId");
        if (str2 == null) {
            throw new IllegalArgumentException("Argument \"authCenterClientId\" is marked as non-null but was passed a null value.");
        }
        auxTokenIssueFragmentArgs.arguments.put("authCenterClientId", str2);
        return auxTokenIssueFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AuxTokenIssueFragmentArgs auxTokenIssueFragmentArgs = (AuxTokenIssueFragmentArgs) obj;
        if (this.arguments.containsKey("token") != auxTokenIssueFragmentArgs.arguments.containsKey("token")) {
            return false;
        }
        if (getToken() == null ? auxTokenIssueFragmentArgs.getToken() != null : !getToken().equals(auxTokenIssueFragmentArgs.getToken())) {
            return false;
        }
        if (this.arguments.containsKey("scopes") != auxTokenIssueFragmentArgs.arguments.containsKey("scopes")) {
            return false;
        }
        if (getScopes() == null ? auxTokenIssueFragmentArgs.getScopes() != null : !getScopes().equals(auxTokenIssueFragmentArgs.getScopes())) {
            return false;
        }
        if (this.arguments.containsKey("authCenterClientId") != auxTokenIssueFragmentArgs.arguments.containsKey("authCenterClientId")) {
            return false;
        }
        return getAuthCenterClientId() == null ? auxTokenIssueFragmentArgs.getAuthCenterClientId() == null : getAuthCenterClientId().equals(auxTokenIssueFragmentArgs.getAuthCenterClientId());
    }

    @NonNull
    public String getAuthCenterClientId() {
        return (String) this.arguments.get("authCenterClientId");
    }

    @NonNull
    public String[] getScopes() {
        return (String[]) this.arguments.get("scopes");
    }

    @NonNull
    public String getToken() {
        return (String) this.arguments.get("token");
    }

    public int hashCode() {
        return ((Arrays.hashCode(getScopes()) + (((getToken() != null ? getToken().hashCode() : 0) + 31) * 31)) * 31) + (getAuthCenterClientId() != null ? getAuthCenterClientId().hashCode() : 0);
    }

    @NonNull
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("token")) {
            bundle.putString("token", (String) this.arguments.get("token"));
        }
        if (this.arguments.containsKey("scopes")) {
            bundle.putStringArray("scopes", (String[]) this.arguments.get("scopes"));
        }
        if (this.arguments.containsKey("authCenterClientId")) {
            bundle.putString("authCenterClientId", (String) this.arguments.get("authCenterClientId"));
        }
        return bundle;
    }

    @NonNull
    public SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (this.arguments.containsKey("token")) {
            savedStateHandle.m31436j("token", (String) this.arguments.get("token"));
        }
        if (this.arguments.containsKey("scopes")) {
            savedStateHandle.m31436j("scopes", (String[]) this.arguments.get("scopes"));
        }
        if (this.arguments.containsKey("authCenterClientId")) {
            savedStateHandle.m31436j("authCenterClientId", (String) this.arguments.get("authCenterClientId"));
        }
        return savedStateHandle;
    }

    public String toString() {
        StringBuilder sbM166014a = C26181d.m166014a("AuxTokenIssueFragmentArgs{token=");
        sbM166014a.append(getToken());
        sbM166014a.append(", scopes=");
        sbM166014a.append(getScopes());
        sbM166014a.append(", authCenterClientId=");
        sbM166014a.append(getAuthCenterClientId());
        sbM166014a.append("}");
        return sbM166014a.toString();
    }
}
