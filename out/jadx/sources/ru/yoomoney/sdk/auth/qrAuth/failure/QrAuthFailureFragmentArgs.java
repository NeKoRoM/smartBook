package ru.yoomoney.sdk.auth.qrAuth.failure;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.p504lifecycle.SavedStateHandle;
import androidx.p507navigation.NavArgs;
import java.io.Serializable;
import java.util.HashMap;
import ru.yoomoney.sdk.auth.YooMoneyAuth;
import ru.yoomoney.sdk.auth.api.account.select.C26181d;
import ru.yoomoney.sdk.auth.api.account.select.C26183e;
import ru.yoomoney.sdk.auth.api.account.select.C26184f;
import ru.yoomoney.sdk.auth.api.model.Failure;

/* JADX INFO: loaded from: classes8.dex */
public class QrAuthFailureFragmentArgs implements NavArgs {
    private final HashMap arguments;

    /* JADX INFO: loaded from: classes14.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder() {
            this.arguments = new HashMap();
        }

        public Builder(@NonNull QrAuthFailureFragmentArgs qrAuthFailureFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(qrAuthFailureFragmentArgs.arguments);
        }

        @NonNull
        public QrAuthFailureFragmentArgs build() {
            return new QrAuthFailureFragmentArgs(this.arguments);
        }

        @Nullable
        public Failure getFailure() {
            return (Failure) this.arguments.get(YooMoneyAuth.KEY_FAILURE);
        }

        @NonNull
        public Builder setFailure(@Nullable Failure failure) {
            this.arguments.put(YooMoneyAuth.KEY_FAILURE, failure);
            return this;
        }
    }

    private QrAuthFailureFragmentArgs() {
        this.arguments = new HashMap();
    }

    private QrAuthFailureFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }

    @NonNull
    public static QrAuthFailureFragmentArgs fromBundle(@NonNull Bundle bundle) {
        QrAuthFailureFragmentArgs qrAuthFailureFragmentArgs = new QrAuthFailureFragmentArgs();
        if (!C26184f.m166016a(QrAuthFailureFragmentArgs.class, bundle, YooMoneyAuth.KEY_FAILURE)) {
            qrAuthFailureFragmentArgs.arguments.put(YooMoneyAuth.KEY_FAILURE, null);
        } else {
            if (!Parcelable.class.isAssignableFrom(Failure.class) && !Serializable.class.isAssignableFrom(Failure.class)) {
                throw new UnsupportedOperationException(C26183e.m166015a(Failure.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
            }
            qrAuthFailureFragmentArgs.arguments.put(YooMoneyAuth.KEY_FAILURE, (Failure) bundle.get(YooMoneyAuth.KEY_FAILURE));
        }
        return qrAuthFailureFragmentArgs;
    }

    @NonNull
    public static QrAuthFailureFragmentArgs fromSavedStateHandle(@NonNull SavedStateHandle savedStateHandle) {
        QrAuthFailureFragmentArgs qrAuthFailureFragmentArgs = new QrAuthFailureFragmentArgs();
        if (savedStateHandle.m31432e(YooMoneyAuth.KEY_FAILURE)) {
            qrAuthFailureFragmentArgs.arguments.put(YooMoneyAuth.KEY_FAILURE, (Failure) savedStateHandle.m31433f(YooMoneyAuth.KEY_FAILURE));
        } else {
            qrAuthFailureFragmentArgs.arguments.put(YooMoneyAuth.KEY_FAILURE, null);
        }
        return qrAuthFailureFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        QrAuthFailureFragmentArgs qrAuthFailureFragmentArgs = (QrAuthFailureFragmentArgs) obj;
        if (this.arguments.containsKey(YooMoneyAuth.KEY_FAILURE) != qrAuthFailureFragmentArgs.arguments.containsKey(YooMoneyAuth.KEY_FAILURE)) {
            return false;
        }
        return getFailure() == null ? qrAuthFailureFragmentArgs.getFailure() == null : getFailure().equals(qrAuthFailureFragmentArgs.getFailure());
    }

    @Nullable
    public Failure getFailure() {
        return (Failure) this.arguments.get(YooMoneyAuth.KEY_FAILURE);
    }

    public int hashCode() {
        return (getFailure() != null ? getFailure().hashCode() : 0) + 31;
    }

    @NonNull
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey(YooMoneyAuth.KEY_FAILURE)) {
            Failure failure = (Failure) this.arguments.get(YooMoneyAuth.KEY_FAILURE);
            if (Parcelable.class.isAssignableFrom(Failure.class) || failure == null) {
                bundle.putParcelable(YooMoneyAuth.KEY_FAILURE, (Parcelable) Parcelable.class.cast(failure));
            } else {
                if (!Serializable.class.isAssignableFrom(Failure.class)) {
                    throw new UnsupportedOperationException(C26183e.m166015a(Failure.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
                }
                bundle.putSerializable(YooMoneyAuth.KEY_FAILURE, (Serializable) Serializable.class.cast(failure));
            }
        } else {
            bundle.putSerializable(YooMoneyAuth.KEY_FAILURE, null);
        }
        return bundle;
    }

    @NonNull
    public SavedStateHandle toSavedStateHandle() {
        Parcelable parcelable;
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (this.arguments.containsKey(YooMoneyAuth.KEY_FAILURE)) {
            Failure failure = (Failure) this.arguments.get(YooMoneyAuth.KEY_FAILURE);
            if (Parcelable.class.isAssignableFrom(Failure.class) || failure == null) {
                parcelable = (Parcelable) Parcelable.class.cast(failure);
            } else {
                if (!Serializable.class.isAssignableFrom(Failure.class)) {
                    throw new UnsupportedOperationException(C26183e.m166015a(Failure.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
                }
                savedStateHandle.m31436j(YooMoneyAuth.KEY_FAILURE, (Serializable) Serializable.class.cast(failure));
            }
            return savedStateHandle;
        }
        parcelable = null;
        savedStateHandle.m31436j(YooMoneyAuth.KEY_FAILURE, parcelable);
        return savedStateHandle;
    }

    public String toString() {
        StringBuilder sbM166014a = C26181d.m166014a("QrAuthFailureFragmentArgs{failure=");
        sbM166014a.append(getFailure());
        sbM166014a.append("}");
        return sbM166014a.toString();
    }
}
