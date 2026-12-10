package com.google.android.ump;

import android.content.Context;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.consent_sdk.zzci;
import com.google.android.gms.internal.consent_sdk.zzcq;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public class ConsentDebugSettings {

    /* JADX INFO: renamed from: a */
    private final boolean f85724a;

    /* JADX INFO: renamed from: b */
    private final int f85725b;

    /* JADX INFO: loaded from: classes7.dex */
    public static class Builder {

        /* JADX INFO: renamed from: b */
        private final Context f85727b;

        /* JADX INFO: renamed from: d */
        private boolean f85729d;

        /* JADX INFO: renamed from: a */
        private final List f85726a = new ArrayList();

        /* JADX INFO: renamed from: c */
        private int f85728c = 0;

        public Builder(@RecentlyNonNull Context context) {
            this.f85727b = context.getApplicationContext();
        }

        @RecentlyNonNull
        public Builder addTestDeviceHashedId(@RecentlyNonNull String str) {
            this.f85726a.add(str);
            return this;
        }

        @RecentlyNonNull
        public ConsentDebugSettings build() {
            boolean z2 = true;
            if (!zzcq.zza(true) && !this.f85726a.contains(zzci.zza(this.f85727b)) && !this.f85729d) {
                z2 = false;
            }
            return new ConsentDebugSettings(z2, this, null);
        }

        @RecentlyNonNull
        public Builder setDebugGeography(int i3) {
            this.f85728c = i3;
            return this;
        }

        @RecentlyNonNull
        @KeepForSdk
        public Builder setForceTesting(boolean z2) {
            this.f85729d = z2;
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface DebugGeography {
        public static final int DEBUG_GEOGRAPHY_DISABLED = 0;
        public static final int DEBUG_GEOGRAPHY_EEA = 1;

        @Deprecated
        public static final int DEBUG_GEOGRAPHY_NOT_EEA = 2;
        public static final int DEBUG_GEOGRAPHY_OTHER = 4;
        public static final int DEBUG_GEOGRAPHY_REGULATED_US_STATE = 3;
    }

    /* synthetic */ ConsentDebugSettings(boolean z2, Builder builder, zza zzaVar) {
        this.f85724a = z2;
        this.f85725b = builder.f85728c;
    }

    public int getDebugGeography() {
        return this.f85725b;
    }

    public boolean isTestDevice() {
        return this.f85724a;
    }
}
