package io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.impl.C23480G2;

/* JADX INFO: loaded from: classes9.dex */
public enum ApplicationState {
    UNKNOWN("unknown"),
    BACKGROUND(C23480G2.f163257g),
    VISIBLE("visible");


    /* JADX INFO: renamed from: a */
    private final String f162764a;

    ApplicationState(String str) {
        this.f162764a = str;
    }

    @NonNull
    public static ApplicationState fromString(@Nullable String str) {
        ApplicationState applicationState = UNKNOWN;
        for (ApplicationState applicationState2 : values()) {
            if (applicationState2.f162764a.equals(str)) {
                return applicationState2;
            }
        }
        return applicationState;
    }

    @NonNull
    public String getStringValue() {
        return this.f162764a;
    }
}
