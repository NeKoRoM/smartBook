package com.bytedance.sdk.component.YFl;

import io.appmetrica.analytics.BuildConfig;

/* JADX INFO: loaded from: classes8.dex */
public enum VOe {
    PUBLIC,
    PROTECTED,
    PRIVATE;

    @Override // java.lang.Enum
    public String toString() {
        if (this == PRIVATE) {
            return "private";
        }
        return this == PROTECTED ? "protected" : BuildConfig.SDK_BUILD_FLAVOR;
    }
}
