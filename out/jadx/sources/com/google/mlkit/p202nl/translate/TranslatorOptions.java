package com.google.mlkit.p202nl.translate;

import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_translate.zztc;
import com.google.android.gms.internal.mlkit_translate.zzte;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes9.dex */
public class TranslatorOptions {

    /* JADX INFO: renamed from: a */
    private final String f93520a;

    /* JADX INFO: renamed from: b */
    private final String f93521b;

    /* JADX INFO: renamed from: c */
    private final Executor f93522c;

    /* JADX INFO: loaded from: classes3.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private String f93523a;

        /* JADX INFO: renamed from: b */
        private String f93524b;

        /* JADX INFO: renamed from: c */
        private Executor f93525c;

        /* JADX INFO: renamed from: a */
        public TranslatorOptions m87888a() {
            return new TranslatorOptions((String) Preconditions.checkNotNull(this.f93523a), (String) Preconditions.checkNotNull(this.f93524b), this.f93525c, null);
        }

        /* JADX INFO: renamed from: b */
        public Builder m87889b(String str) {
            this.f93523a = str;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m87890c(String str) {
            this.f93524b = str;
            return this;
        }
    }

    /* synthetic */ TranslatorOptions(String str, String str2, Executor executor, zzl zzlVar) {
        this.f93520a = str;
        this.f93521b = str2;
        this.f93522c = executor;
    }

    /* JADX INFO: renamed from: a */
    public final zzte m87882a() {
        zztc zztcVar = new zztc();
        zztcVar.zza(this.f93520a);
        zztcVar.zzb(this.f93521b);
        return zztcVar.zzc();
    }

    /* JADX INFO: renamed from: b */
    public final String m87883b() {
        return TranslateLanguage.m87875a(this.f93520a);
    }

    /* JADX INFO: renamed from: c */
    public final String m87884c() {
        return TranslateLanguage.m87875a(this.f93521b);
    }

    /* JADX INFO: renamed from: d */
    public final String m87885d() {
        return this.f93520a;
    }

    /* JADX INFO: renamed from: e */
    public final String m87886e() {
        return this.f93521b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TranslatorOptions)) {
            return false;
        }
        TranslatorOptions translatorOptions = (TranslatorOptions) obj;
        return Objects.equal(translatorOptions.f93520a, this.f93520a) && Objects.equal(translatorOptions.f93521b, this.f93521b) && Objects.equal(translatorOptions.f93522c, this.f93522c);
    }

    /* JADX INFO: renamed from: f */
    public final Executor m87887f() {
        return this.f93522c;
    }

    public int hashCode() {
        return Objects.hashCode(this.f93520a, this.f93521b, this.f93522c);
    }
}
