package com.google.mlkit.common.model;

import com.google.android.gms.common.internal.Objects;

/* JADX INFO: loaded from: classes12.dex */
public class DownloadConditions {

    /* JADX INFO: renamed from: a */
    private final boolean f93289a;

    /* JADX INFO: renamed from: b */
    private final boolean f93290b;

    /* JADX INFO: loaded from: classes6.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private boolean f93291a = false;

        /* JADX INFO: renamed from: b */
        private boolean f93292b = false;

        /* JADX INFO: renamed from: a */
        public DownloadConditions m87723a() {
            return new DownloadConditions(this.f93291a, this.f93292b, null);
        }
    }

    /* synthetic */ DownloadConditions(boolean z2, boolean z3, zzb zzbVar) {
        this.f93289a = z2;
        this.f93290b = z3;
    }

    /* JADX INFO: renamed from: a */
    public boolean m87721a() {
        return this.f93289a;
    }

    /* JADX INFO: renamed from: b */
    public boolean m87722b() {
        return this.f93290b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DownloadConditions)) {
            return false;
        }
        DownloadConditions downloadConditions = (DownloadConditions) obj;
        return this.f93289a == downloadConditions.f93289a && this.f93290b == downloadConditions.f93290b;
    }

    public int hashCode() {
        return Objects.hashCode(Boolean.valueOf(this.f93289a), Boolean.valueOf(this.f93290b));
    }
}
