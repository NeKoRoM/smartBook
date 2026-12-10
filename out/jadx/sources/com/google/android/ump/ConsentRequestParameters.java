package com.google.android.ump;

import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes4.dex */
public class ConsentRequestParameters {

    /* JADX INFO: renamed from: a */
    private final boolean f85731a;

    /* JADX INFO: renamed from: b */
    private final String f85732b;

    /* JADX INFO: renamed from: c */
    private final ConsentDebugSettings f85733c;

    /* JADX INFO: loaded from: classes2.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private boolean f85734a;

        /* JADX INFO: renamed from: b */
        private String f85735b;

        /* JADX INFO: renamed from: c */
        private ConsentDebugSettings f85736c;

        @RecentlyNonNull
        public ConsentRequestParameters build() {
            return new ConsentRequestParameters(this, null);
        }

        @RecentlyNonNull
        @KeepForSdk
        public Builder setAdMobAppId(@Nullable String str) {
            this.f85735b = str;
            return this;
        }

        @RecentlyNonNull
        public Builder setConsentDebugSettings(@Nullable ConsentDebugSettings consentDebugSettings) {
            this.f85736c = consentDebugSettings;
            return this;
        }

        @RecentlyNonNull
        public Builder setTagForUnderAgeOfConsent(boolean z2) {
            this.f85734a = z2;
            return this;
        }
    }

    /* synthetic */ ConsentRequestParameters(Builder builder, zzb zzbVar) {
        this.f85731a = builder.f85734a;
        this.f85732b = builder.f85735b;
        this.f85733c = builder.f85736c;
    }

    @RecentlyNullable
    public ConsentDebugSettings getConsentDebugSettings() {
        return this.f85733c;
    }

    public boolean isTagForUnderAgeOfConsent() {
        return this.f85731a;
    }

    @RecentlyNullable
    public final String zza() {
        return this.f85732b;
    }
}
