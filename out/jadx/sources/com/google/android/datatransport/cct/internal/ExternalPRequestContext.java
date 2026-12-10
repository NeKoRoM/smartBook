package com.google.android.datatransport.cct.internal;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes12.dex */
@AutoValue
public abstract class ExternalPRequestContext {

    /* JADX INFO: loaded from: classes11.dex */
    @AutoValue.Builder
    public static abstract class Builder {
        /* JADX INFO: renamed from: a */
        public abstract ExternalPRequestContext mo66672a();

        /* JADX INFO: renamed from: b */
        public abstract Builder mo66673b(Integer num);
    }

    /* JADX INFO: renamed from: a */
    public static Builder m66722a() {
        return new AutoValue_ExternalPRequestContext.Builder();
    }

    /* JADX INFO: renamed from: b */
    public abstract Integer mo66671b();
}
