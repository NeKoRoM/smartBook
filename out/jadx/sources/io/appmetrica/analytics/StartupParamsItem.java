package io.appmetrica.analytics;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: loaded from: classes14.dex */
public final class StartupParamsItem {

    /* JADX INFO: renamed from: a */
    private final String f162639a;

    /* JADX INFO: renamed from: b */
    private final StartupParamsItemStatus f162640b;

    /* JADX INFO: renamed from: c */
    private final String f162641c;

    public StartupParamsItem(@Nullable String str, @NonNull StartupParamsItemStatus startupParamsItemStatus, @Nullable String str2) {
        this.f162639a = str;
        this.f162640b = startupParamsItemStatus;
        this.f162641c = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || StartupParamsItem.class != obj.getClass()) {
            return false;
        }
        StartupParamsItem startupParamsItem = (StartupParamsItem) obj;
        return Objects.equals(this.f162639a, startupParamsItem.f162639a) && this.f162640b == startupParamsItem.f162640b && Objects.equals(this.f162641c, startupParamsItem.f162641c);
    }

    @Nullable
    public String getErrorDetails() {
        return this.f162641c;
    }

    @Nullable
    public String getId() {
        return this.f162639a;
    }

    @NonNull
    public StartupParamsItemStatus getStatus() {
        return this.f162640b;
    }

    public int hashCode() {
        return Objects.hash(this.f162639a, this.f162640b, this.f162641c);
    }

    @NonNull
    public String toString() {
        return "StartupParamsItem{id='" + this.f162639a + "', status=" + this.f162640b + ", errorDetails='" + this.f162641c + "'}";
    }
}
