package com.dynatrace.android.agent.conf;

import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.util.Utility;

/* JADX INFO: loaded from: classes14.dex */
public final class UserPrivacyOptions {

    /* JADX INFO: renamed from: d */
    private static final String f68714d = Global.f68522a + "UserPrivacyOptions";

    /* JADX INFO: renamed from: a */
    private final DataCollectionLevel f68715a;

    /* JADX INFO: renamed from: b */
    private final boolean f68716b;

    /* JADX INFO: renamed from: c */
    private final boolean f68717c;

    /* JADX INFO: loaded from: classes.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private DataCollectionLevel f68718a;

        /* JADX INFO: renamed from: b */
        private boolean f68719b;

        /* JADX INFO: renamed from: c */
        private boolean f68720c;

        public Builder() {
            this.f68718a = DataCollectionLevel.OFF;
            this.f68719b = false;
            this.f68720c = false;
        }

        private Builder(UserPrivacyOptions userPrivacyOptions) {
            this.f68718a = userPrivacyOptions.f68715a;
            this.f68719b = userPrivacyOptions.f68716b;
            this.f68720c = userPrivacyOptions.f68717c;
        }

        /* JADX INFO: renamed from: d */
        public UserPrivacyOptions m61280d() {
            return new UserPrivacyOptions(this);
        }

        /* JADX INFO: renamed from: e */
        public Builder m61281e(boolean z2) {
            this.f68720c = z2;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public Builder m61282f(boolean z2) {
            this.f68719b = z2;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public Builder m61283g(DataCollectionLevel dataCollectionLevel) {
            if (dataCollectionLevel != null) {
                this.f68718a = dataCollectionLevel;
                return this;
            }
            if (Global.f68523b) {
                Utility.m61511t(UserPrivacyOptions.f68714d, "dataCollectionLevel == null is not allowed");
            }
            return this;
        }
    }

    private UserPrivacyOptions(Builder builder) {
        this.f68715a = builder.f68718a;
        this.f68716b = builder.f68719b;
        this.f68717c = builder.f68720c;
    }

    /* JADX INFO: renamed from: e */
    public static Builder m61272e() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || UserPrivacyOptions.class != obj.getClass()) {
            return false;
        }
        UserPrivacyOptions userPrivacyOptions = (UserPrivacyOptions) obj;
        return this.f68715a == userPrivacyOptions.f68715a && this.f68716b == userPrivacyOptions.f68716b && this.f68717c == userPrivacyOptions.f68717c;
    }

    /* JADX INFO: renamed from: f */
    public DataCollectionLevel m61273f() {
        return this.f68715a;
    }

    /* JADX INFO: renamed from: g */
    public boolean m61274g() {
        return this.f68717c;
    }

    /* JADX INFO: renamed from: h */
    public boolean m61275h() {
        return this.f68716b;
    }

    public int hashCode() {
        return (((this.f68715a.hashCode() * 31) + (this.f68716b ? 1 : 0)) * 31) + (this.f68717c ? 1 : 0);
    }

    /* JADX INFO: renamed from: i */
    public Builder m61276i() {
        return new Builder();
    }

    public String toString() {
        return "UserPrivacyOptions{dataCollectionLevel=" + this.f68715a + ", crashReportingOptedIn=" + this.f68716b + ", crashReplayOptedIn=" + this.f68717c + '}';
    }
}
