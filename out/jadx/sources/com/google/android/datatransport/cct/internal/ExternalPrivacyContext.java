package com.google.android.datatransport.cct.internal;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes.dex */
@AutoValue
public abstract class ExternalPrivacyContext {

    /* JADX INFO: loaded from: classes11.dex */
    @AutoValue.Builder
    public static abstract class Builder {
        /* JADX INFO: renamed from: a */
        public abstract ExternalPrivacyContext mo66675a();

        /* JADX INFO: renamed from: b */
        public abstract Builder mo66676b(ExternalPRequestContext externalPRequestContext);
    }

    /* JADX INFO: renamed from: a */
    public static Builder m66723a() {
        return new AutoValue_ExternalPrivacyContext.Builder();
    }

    /* JADX INFO: renamed from: b */
    public abstract ExternalPRequestContext mo66674b();
}
