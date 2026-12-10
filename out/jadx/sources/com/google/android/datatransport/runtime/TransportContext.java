package com.google.android.datatransport.runtime;

import android.util.Base64;
import com.google.android.datatransport.Priority;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes14.dex */
@AutoValue
public abstract class TransportContext {

    @AutoValue.Builder
    public static abstract class Builder {
        /* JADX INFO: renamed from: a */
        public abstract TransportContext mo66780a();

        /* JADX INFO: renamed from: b */
        public abstract Builder mo66781b(String str);

        /* JADX INFO: renamed from: c */
        public abstract Builder mo66782c(byte[] bArr);

        /* JADX INFO: renamed from: d */
        public abstract Builder mo66783d(Priority priority);
    }

    /* JADX INFO: renamed from: a */
    public static Builder m66811a() {
        return new AutoValue_TransportContext.Builder().mo66783d(Priority.DEFAULT);
    }

    /* JADX INFO: renamed from: b */
    public abstract String mo66777b();

    /* JADX INFO: renamed from: c */
    public abstract byte[] mo66778c();

    /* JADX INFO: renamed from: d */
    public abstract Priority mo66779d();

    /* JADX INFO: renamed from: e */
    public boolean m66812e() {
        return mo66778c() != null;
    }

    /* JADX INFO: renamed from: f */
    public TransportContext m66813f(Priority priority) {
        return m66811a().mo66781b(mo66777b()).mo66783d(priority).mo66782c(mo66778c()).mo66780a();
    }

    public final String toString() {
        return String.format("TransportContext(%s, %s, %s)", mo66777b(), mo66779d(), mo66778c() == null ? "" : Base64.encodeToString(mo66778c(), 2));
    }
}
