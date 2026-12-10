package com.google.mlkit.p202nl.languageid;

import com.google.android.gms.common.internal.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes10.dex */
public class LanguageIdentificationOptions {

    /* JADX INFO: renamed from: c */
    public static final LanguageIdentificationOptions f93467c = new Builder().m87855a();

    /* JADX INFO: renamed from: a */
    private final Float f93468a;

    /* JADX INFO: renamed from: b */
    private final Executor f93469b;

    public static class Builder {

        /* JADX INFO: renamed from: a */
        private Float f93470a;

        /* JADX INFO: renamed from: b */
        private Executor f93471b;

        /* JADX INFO: renamed from: a */
        public LanguageIdentificationOptions m87855a() {
            return new LanguageIdentificationOptions(this.f93470a, this.f93471b, null);
        }
    }

    /* synthetic */ LanguageIdentificationOptions(Float f3, Executor executor, zza zzaVar) {
        this.f93468a = f3;
        this.f93469b = executor;
    }

    /* JADX INFO: renamed from: a */
    public Float m87853a() {
        return this.f93468a;
    }

    /* JADX INFO: renamed from: b */
    public Executor m87854b() {
        return this.f93469b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LanguageIdentificationOptions)) {
            return false;
        }
        LanguageIdentificationOptions languageIdentificationOptions = (LanguageIdentificationOptions) obj;
        return Objects.equal(languageIdentificationOptions.f93468a, this.f93468a) && Objects.equal(languageIdentificationOptions.f93469b, this.f93469b);
    }

    public int hashCode() {
        return Objects.hashCode(this.f93468a, this.f93469b);
    }
}
