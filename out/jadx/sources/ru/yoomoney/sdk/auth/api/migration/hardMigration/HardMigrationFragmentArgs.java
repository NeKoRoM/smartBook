package ru.yoomoney.sdk.auth.api.migration.hardMigration;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.p504lifecycle.SavedStateHandle;
import androidx.p507navigation.NavArgs;
import java.io.Serializable;
import java.util.HashMap;
import org.threeten.p424bp.OffsetDateTime;
import ru.yoomoney.sdk.auth.api.ProcessType;
import ru.yoomoney.sdk.auth.api.account.select.C26181d;
import ru.yoomoney.sdk.auth.api.account.select.C26183e;
import ru.yoomoney.sdk.auth.api.account.select.C26184f;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;

/* JADX INFO: loaded from: classes8.dex */
public class HardMigrationFragmentArgs implements NavArgs {
    private final HashMap arguments;

    /* JADX INFO: loaded from: classes9.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(@NonNull ProcessType processType, @NonNull String str, @NonNull OffsetDateTime offsetDateTime, @NonNull String str2) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (processType == null) {
                throw new IllegalArgumentException("Argument \"processType\" is marked as non-null but was passed a null value.");
            }
            map.put("processType", processType);
            if (str == null) {
                throw new IllegalArgumentException("Argument \"processId\" is marked as non-null but was passed a null value.");
            }
            map.put(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, str);
            if (offsetDateTime == null) {
                throw new IllegalArgumentException("Argument \"expireAt\" is marked as non-null but was passed a null value.");
            }
            map.put("expireAt", offsetDateTime);
            if (str2 == null) {
                throw new IllegalArgumentException("Argument \"uid\" is marked as non-null but was passed a null value.");
            }
            map.put("uid", str2);
        }

        public Builder(@NonNull HardMigrationFragmentArgs hardMigrationFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(hardMigrationFragmentArgs.arguments);
        }

        @NonNull
        public HardMigrationFragmentArgs build() {
            return new HardMigrationFragmentArgs(this.arguments);
        }

        @NonNull
        public OffsetDateTime getExpireAt() {
            return (OffsetDateTime) this.arguments.get("expireAt");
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
        public String getUid() {
            return (String) this.arguments.get("uid");
        }

        @NonNull
        public Builder setExpireAt(@NonNull OffsetDateTime offsetDateTime) {
            if (offsetDateTime == null) {
                throw new IllegalArgumentException("Argument \"expireAt\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("expireAt", offsetDateTime);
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

        @NonNull
        public Builder setUid(@NonNull String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"uid\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("uid", str);
            return this;
        }
    }

    private HardMigrationFragmentArgs() {
        this.arguments = new HashMap();
    }

    private HardMigrationFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }

    @NonNull
    public static HardMigrationFragmentArgs fromBundle(@NonNull Bundle bundle) {
        HardMigrationFragmentArgs hardMigrationFragmentArgs = new HardMigrationFragmentArgs();
        if (!C26184f.m166016a(HardMigrationFragmentArgs.class, bundle, "processType")) {
            throw new IllegalArgumentException("Required argument \"processType\" is missing and does not have an android:defaultValue");
        }
        if (!Parcelable.class.isAssignableFrom(ProcessType.class) && !Serializable.class.isAssignableFrom(ProcessType.class)) {
            throw new UnsupportedOperationException(C26183e.m166015a(ProcessType.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
        }
        ProcessType processType = (ProcessType) bundle.get("processType");
        if (processType == null) {
            throw new IllegalArgumentException("Argument \"processType\" is marked as non-null but was passed a null value.");
        }
        hardMigrationFragmentArgs.arguments.put("processType", processType);
        if (!bundle.containsKey(QrAuthDeclineWorkerKt.KEY_PROCESS_ID)) {
            throw new IllegalArgumentException("Required argument \"processId\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString(QrAuthDeclineWorkerKt.KEY_PROCESS_ID);
        if (string == null) {
            throw new IllegalArgumentException("Argument \"processId\" is marked as non-null but was passed a null value.");
        }
        hardMigrationFragmentArgs.arguments.put(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, string);
        if (!bundle.containsKey("expireAt")) {
            throw new IllegalArgumentException("Required argument \"expireAt\" is missing and does not have an android:defaultValue");
        }
        if (!Parcelable.class.isAssignableFrom(OffsetDateTime.class) && !Serializable.class.isAssignableFrom(OffsetDateTime.class)) {
            throw new UnsupportedOperationException(C26183e.m166015a(OffsetDateTime.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
        }
        OffsetDateTime offsetDateTime = (OffsetDateTime) bundle.get("expireAt");
        if (offsetDateTime == null) {
            throw new IllegalArgumentException("Argument \"expireAt\" is marked as non-null but was passed a null value.");
        }
        hardMigrationFragmentArgs.arguments.put("expireAt", offsetDateTime);
        if (!bundle.containsKey("uid")) {
            throw new IllegalArgumentException("Required argument \"uid\" is missing and does not have an android:defaultValue");
        }
        String string2 = bundle.getString("uid");
        if (string2 == null) {
            throw new IllegalArgumentException("Argument \"uid\" is marked as non-null but was passed a null value.");
        }
        hardMigrationFragmentArgs.arguments.put("uid", string2);
        return hardMigrationFragmentArgs;
    }

    @NonNull
    public static HardMigrationFragmentArgs fromSavedStateHandle(@NonNull SavedStateHandle savedStateHandle) {
        HardMigrationFragmentArgs hardMigrationFragmentArgs = new HardMigrationFragmentArgs();
        if (!savedStateHandle.m31432e("processType")) {
            throw new IllegalArgumentException("Required argument \"processType\" is missing and does not have an android:defaultValue");
        }
        ProcessType processType = (ProcessType) savedStateHandle.m31433f("processType");
        if (processType == null) {
            throw new IllegalArgumentException("Argument \"processType\" is marked as non-null but was passed a null value.");
        }
        hardMigrationFragmentArgs.arguments.put("processType", processType);
        if (!savedStateHandle.m31432e(QrAuthDeclineWorkerKt.KEY_PROCESS_ID)) {
            throw new IllegalArgumentException("Required argument \"processId\" is missing and does not have an android:defaultValue");
        }
        String str = (String) savedStateHandle.m31433f(QrAuthDeclineWorkerKt.KEY_PROCESS_ID);
        if (str == null) {
            throw new IllegalArgumentException("Argument \"processId\" is marked as non-null but was passed a null value.");
        }
        hardMigrationFragmentArgs.arguments.put(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, str);
        if (!savedStateHandle.m31432e("expireAt")) {
            throw new IllegalArgumentException("Required argument \"expireAt\" is missing and does not have an android:defaultValue");
        }
        OffsetDateTime offsetDateTime = (OffsetDateTime) savedStateHandle.m31433f("expireAt");
        if (offsetDateTime == null) {
            throw new IllegalArgumentException("Argument \"expireAt\" is marked as non-null but was passed a null value.");
        }
        hardMigrationFragmentArgs.arguments.put("expireAt", offsetDateTime);
        if (!savedStateHandle.m31432e("uid")) {
            throw new IllegalArgumentException("Required argument \"uid\" is missing and does not have an android:defaultValue");
        }
        String str2 = (String) savedStateHandle.m31433f("uid");
        if (str2 == null) {
            throw new IllegalArgumentException("Argument \"uid\" is marked as non-null but was passed a null value.");
        }
        hardMigrationFragmentArgs.arguments.put("uid", str2);
        return hardMigrationFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        HardMigrationFragmentArgs hardMigrationFragmentArgs = (HardMigrationFragmentArgs) obj;
        if (this.arguments.containsKey("processType") != hardMigrationFragmentArgs.arguments.containsKey("processType")) {
            return false;
        }
        if (getProcessType() == null ? hardMigrationFragmentArgs.getProcessType() != null : !getProcessType().equals(hardMigrationFragmentArgs.getProcessType())) {
            return false;
        }
        if (this.arguments.containsKey(QrAuthDeclineWorkerKt.KEY_PROCESS_ID) != hardMigrationFragmentArgs.arguments.containsKey(QrAuthDeclineWorkerKt.KEY_PROCESS_ID)) {
            return false;
        }
        if (getProcessId() == null ? hardMigrationFragmentArgs.getProcessId() != null : !getProcessId().equals(hardMigrationFragmentArgs.getProcessId())) {
            return false;
        }
        if (this.arguments.containsKey("expireAt") != hardMigrationFragmentArgs.arguments.containsKey("expireAt")) {
            return false;
        }
        if (getExpireAt() == null ? hardMigrationFragmentArgs.getExpireAt() != null : !getExpireAt().equals(hardMigrationFragmentArgs.getExpireAt())) {
            return false;
        }
        if (this.arguments.containsKey("uid") != hardMigrationFragmentArgs.arguments.containsKey("uid")) {
            return false;
        }
        return getUid() == null ? hardMigrationFragmentArgs.getUid() == null : getUid().equals(hardMigrationFragmentArgs.getUid());
    }

    @NonNull
    public OffsetDateTime getExpireAt() {
        return (OffsetDateTime) this.arguments.get("expireAt");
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
    public String getUid() {
        return (String) this.arguments.get("uid");
    }

    public int hashCode() {
        return (((((((getProcessType() != null ? getProcessType().hashCode() : 0) + 31) * 31) + (getProcessId() != null ? getProcessId().hashCode() : 0)) * 31) + (getExpireAt() != null ? getExpireAt().hashCode() : 0)) * 31) + (getUid() != null ? getUid().hashCode() : 0);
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
        if (this.arguments.containsKey(QrAuthDeclineWorkerKt.KEY_PROCESS_ID)) {
            bundle.putString(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, (String) this.arguments.get(QrAuthDeclineWorkerKt.KEY_PROCESS_ID));
        }
        if (this.arguments.containsKey("expireAt")) {
            OffsetDateTime offsetDateTime = (OffsetDateTime) this.arguments.get("expireAt");
            if (Parcelable.class.isAssignableFrom(OffsetDateTime.class) || offsetDateTime == null) {
                bundle.putParcelable("expireAt", (Parcelable) Parcelable.class.cast(offsetDateTime));
            } else {
                if (!Serializable.class.isAssignableFrom(OffsetDateTime.class)) {
                    throw new UnsupportedOperationException(C26183e.m166015a(OffsetDateTime.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
                }
                bundle.putSerializable("expireAt", (Serializable) Serializable.class.cast(offsetDateTime));
            }
        }
        if (this.arguments.containsKey("uid")) {
            bundle.putString("uid", (String) this.arguments.get("uid"));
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
        if (this.arguments.containsKey(QrAuthDeclineWorkerKt.KEY_PROCESS_ID)) {
            savedStateHandle.m31436j(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, (String) this.arguments.get(QrAuthDeclineWorkerKt.KEY_PROCESS_ID));
        }
        if (this.arguments.containsKey("expireAt")) {
            OffsetDateTime offsetDateTime = (OffsetDateTime) this.arguments.get("expireAt");
            if (Parcelable.class.isAssignableFrom(OffsetDateTime.class) || offsetDateTime == null) {
                savedStateHandle.m31436j("expireAt", (Parcelable) Parcelable.class.cast(offsetDateTime));
            } else {
                if (!Serializable.class.isAssignableFrom(OffsetDateTime.class)) {
                    throw new UnsupportedOperationException(C26183e.m166015a(OffsetDateTime.class, new StringBuilder(), " must implement Parcelable or Serializable or must be an Enum."));
                }
                savedStateHandle.m31436j("expireAt", (Serializable) Serializable.class.cast(offsetDateTime));
            }
        }
        if (this.arguments.containsKey("uid")) {
            savedStateHandle.m31436j("uid", (String) this.arguments.get("uid"));
        }
        return savedStateHandle;
    }

    public String toString() {
        StringBuilder sbM166014a = C26181d.m166014a("HardMigrationFragmentArgs{processType=");
        sbM166014a.append(getProcessType());
        sbM166014a.append(", processId=");
        sbM166014a.append(getProcessId());
        sbM166014a.append(", expireAt=");
        sbM166014a.append(getExpireAt());
        sbM166014a.append(", uid=");
        sbM166014a.append(getUid());
        sbM166014a.append("}");
        return sbM166014a.toString();
    }
}
