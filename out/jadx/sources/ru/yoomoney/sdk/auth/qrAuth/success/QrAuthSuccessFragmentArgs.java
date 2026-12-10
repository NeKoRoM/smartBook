package ru.yoomoney.sdk.auth.qrAuth.success;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.p504lifecycle.SavedStateHandle;
import androidx.p507navigation.NavArgs;
import java.io.Serializable;
import java.util.HashMap;
import ru.yoomoney.sdk.auth.Config;
import ru.yoomoney.sdk.auth.api.account.select.C26181d;
import ru.yoomoney.sdk.auth.api.account.select.C26183e;
import ru.yoomoney.sdk.auth.api.account.select.C26184f;

/* JADX INFO: loaded from: classes8.dex */
public class QrAuthSuccessFragmentArgs implements NavArgs {
    private final HashMap arguments;

    /* JADX INFO: loaded from: classes6.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(@NonNull Config config) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (config == null) {
                throw new IllegalArgumentException("Argument \"config\" is marked as non-null but was passed a null value.");
            }
            map.put("config", config);
        }

        public Builder(@NonNull QrAuthSuccessFragmentArgs qrAuthSuccessFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(qrAuthSuccessFragmentArgs.arguments);
        }

        @NonNull
        public QrAuthSuccessFragmentArgs build() {
            return new QrAuthSuccessFragmentArgs(this.arguments);
        }

        @NonNull
        public Config getConfig() {
            return (Config) this.arguments.get("config");
        }

        @NonNull
        public Builder setConfig(@NonNull Config config) {
            if (config == null) {
                throw new IllegalArgumentException("Argument \"config\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("config", config);
            return this;
        }
    }

    private QrAuthSuccessFragmentArgs() {
        this.arguments = new HashMap();
    }

    private QrAuthSuccessFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }

    @NonNull
    public static QrAuthSuccessFragmentArgs fromBundle(@NonNull Bundle bundle) {
        QrAuthSuccessFragmentArgs qrAuthSuccessFragmentArgs = new QrAuthSuccessFragmentArgs();
        if (!C26184f.m166016a(QrAuthSuccessFragmentArgs.class, bundle, "config")) {
            throw new IllegalArgumentException("Required argument \"config\" is missing and does not have an android:defaultValue");
        }
        if (!Parcelable.class.isAssignableFrom(Config.class) && !Serializable.class.isAssignableFrom(Config.class)) {
            throw new UnsupportedOperationException(C26183e.m166015a(Config.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
        }
        Config config = (Config) bundle.get("config");
        if (config == null) {
            throw new IllegalArgumentException("Argument \"config\" is marked as non-null but was passed a null value.");
        }
        qrAuthSuccessFragmentArgs.arguments.put("config", config);
        return qrAuthSuccessFragmentArgs;
    }

    @NonNull
    public static QrAuthSuccessFragmentArgs fromSavedStateHandle(@NonNull SavedStateHandle savedStateHandle) {
        QrAuthSuccessFragmentArgs qrAuthSuccessFragmentArgs = new QrAuthSuccessFragmentArgs();
        if (!savedStateHandle.m31432e("config")) {
            throw new IllegalArgumentException("Required argument \"config\" is missing and does not have an android:defaultValue");
        }
        Config config = (Config) savedStateHandle.m31433f("config");
        if (config == null) {
            throw new IllegalArgumentException("Argument \"config\" is marked as non-null but was passed a null value.");
        }
        qrAuthSuccessFragmentArgs.arguments.put("config", config);
        return qrAuthSuccessFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        QrAuthSuccessFragmentArgs qrAuthSuccessFragmentArgs = (QrAuthSuccessFragmentArgs) obj;
        if (this.arguments.containsKey("config") != qrAuthSuccessFragmentArgs.arguments.containsKey("config")) {
            return false;
        }
        return getConfig() == null ? qrAuthSuccessFragmentArgs.getConfig() == null : getConfig().equals(qrAuthSuccessFragmentArgs.getConfig());
    }

    @NonNull
    public Config getConfig() {
        return (Config) this.arguments.get("config");
    }

    public int hashCode() {
        return (getConfig() != null ? getConfig().hashCode() : 0) + 31;
    }

    @NonNull
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("config")) {
            Config config = (Config) this.arguments.get("config");
            if (Parcelable.class.isAssignableFrom(Config.class) || config == null) {
                bundle.putParcelable("config", (Parcelable) Parcelable.class.cast(config));
            } else {
                if (!Serializable.class.isAssignableFrom(Config.class)) {
                    throw new UnsupportedOperationException(C26183e.m166015a(Config.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
                }
                bundle.putSerializable("config", (Serializable) Serializable.class.cast(config));
            }
        }
        return bundle;
    }

    @NonNull
    public SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (this.arguments.containsKey("config")) {
            Config config = (Config) this.arguments.get("config");
            if (Parcelable.class.isAssignableFrom(Config.class) || config == null) {
                savedStateHandle.m31436j("config", (Parcelable) Parcelable.class.cast(config));
            } else {
                if (!Serializable.class.isAssignableFrom(Config.class)) {
                    throw new UnsupportedOperationException(C26183e.m166015a(Config.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
                }
                savedStateHandle.m31436j("config", (Serializable) Serializable.class.cast(config));
            }
        }
        return savedStateHandle;
    }

    public String toString() {
        StringBuilder sbM166014a = C26181d.m166014a("QrAuthSuccessFragmentArgs{config=");
        sbM166014a.append(getConfig());
        sbM166014a.append("}");
        return sbM166014a.toString();
    }
}
