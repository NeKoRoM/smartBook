package ru.yoomoney.sdk.auth.confirmationHelp;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.p504lifecycle.SavedStateHandle;
import androidx.p507navigation.NavArgs;
import java.util.HashMap;
import ru.yoomoney.sdk.auth.api.account.select.C26181d;
import ru.yoomoney.sdk.auth.api.account.select.C26184f;

/* JADX INFO: loaded from: classes4.dex */
public class ConfirmationHelpFragmentArgs implements NavArgs {
    private final HashMap arguments;

    /* JADX INFO: loaded from: classes8.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(@NonNull String str, @NonNull String str2) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
            }
            map.put("title", str);
            if (str2 == null) {
                throw new IllegalArgumentException("Argument \"description\" is marked as non-null but was passed a null value.");
            }
            map.put("description", str2);
        }

        public Builder(@NonNull ConfirmationHelpFragmentArgs confirmationHelpFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(confirmationHelpFragmentArgs.arguments);
        }

        @NonNull
        public ConfirmationHelpFragmentArgs build() {
            return new ConfirmationHelpFragmentArgs(this.arguments);
        }

        @NonNull
        public String getDescription() {
            return (String) this.arguments.get("description");
        }

        @NonNull
        public String getTitle() {
            return (String) this.arguments.get("title");
        }

        @NonNull
        public Builder setDescription(@NonNull String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"description\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("description", str);
            return this;
        }

        @NonNull
        public Builder setTitle(@NonNull String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("title", str);
            return this;
        }
    }

    private ConfirmationHelpFragmentArgs() {
        this.arguments = new HashMap();
    }

    private ConfirmationHelpFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }

    @NonNull
    public static ConfirmationHelpFragmentArgs fromBundle(@NonNull Bundle bundle) {
        ConfirmationHelpFragmentArgs confirmationHelpFragmentArgs = new ConfirmationHelpFragmentArgs();
        if (!C26184f.m166016a(ConfirmationHelpFragmentArgs.class, bundle, "title")) {
            throw new IllegalArgumentException("Required argument \"title\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString("title");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
        }
        confirmationHelpFragmentArgs.arguments.put("title", string);
        if (!bundle.containsKey("description")) {
            throw new IllegalArgumentException("Required argument \"description\" is missing and does not have an android:defaultValue");
        }
        String string2 = bundle.getString("description");
        if (string2 == null) {
            throw new IllegalArgumentException("Argument \"description\" is marked as non-null but was passed a null value.");
        }
        confirmationHelpFragmentArgs.arguments.put("description", string2);
        return confirmationHelpFragmentArgs;
    }

    @NonNull
    public static ConfirmationHelpFragmentArgs fromSavedStateHandle(@NonNull SavedStateHandle savedStateHandle) {
        ConfirmationHelpFragmentArgs confirmationHelpFragmentArgs = new ConfirmationHelpFragmentArgs();
        if (!savedStateHandle.m31432e("title")) {
            throw new IllegalArgumentException("Required argument \"title\" is missing and does not have an android:defaultValue");
        }
        String str = (String) savedStateHandle.m31433f("title");
        if (str == null) {
            throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
        }
        confirmationHelpFragmentArgs.arguments.put("title", str);
        if (!savedStateHandle.m31432e("description")) {
            throw new IllegalArgumentException("Required argument \"description\" is missing and does not have an android:defaultValue");
        }
        String str2 = (String) savedStateHandle.m31433f("description");
        if (str2 == null) {
            throw new IllegalArgumentException("Argument \"description\" is marked as non-null but was passed a null value.");
        }
        confirmationHelpFragmentArgs.arguments.put("description", str2);
        return confirmationHelpFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ConfirmationHelpFragmentArgs confirmationHelpFragmentArgs = (ConfirmationHelpFragmentArgs) obj;
        if (this.arguments.containsKey("title") != confirmationHelpFragmentArgs.arguments.containsKey("title")) {
            return false;
        }
        if (getTitle() == null ? confirmationHelpFragmentArgs.getTitle() != null : !getTitle().equals(confirmationHelpFragmentArgs.getTitle())) {
            return false;
        }
        if (this.arguments.containsKey("description") != confirmationHelpFragmentArgs.arguments.containsKey("description")) {
            return false;
        }
        return getDescription() == null ? confirmationHelpFragmentArgs.getDescription() == null : getDescription().equals(confirmationHelpFragmentArgs.getDescription());
    }

    @NonNull
    public String getDescription() {
        return (String) this.arguments.get("description");
    }

    @NonNull
    public String getTitle() {
        return (String) this.arguments.get("title");
    }

    public int hashCode() {
        return (((getTitle() != null ? getTitle().hashCode() : 0) + 31) * 31) + (getDescription() != null ? getDescription().hashCode() : 0);
    }

    @NonNull
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("title")) {
            bundle.putString("title", (String) this.arguments.get("title"));
        }
        if (this.arguments.containsKey("description")) {
            bundle.putString("description", (String) this.arguments.get("description"));
        }
        return bundle;
    }

    @NonNull
    public SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (this.arguments.containsKey("title")) {
            savedStateHandle.m31436j("title", (String) this.arguments.get("title"));
        }
        if (this.arguments.containsKey("description")) {
            savedStateHandle.m31436j("description", (String) this.arguments.get("description"));
        }
        return savedStateHandle;
    }

    public String toString() {
        StringBuilder sbM166014a = C26181d.m166014a("ConfirmationHelpFragmentArgs{title=");
        sbM166014a.append(getTitle());
        sbM166014a.append(", description=");
        sbM166014a.append(getDescription());
        sbM166014a.append("}");
        return sbM166014a.toString();
    }
}
