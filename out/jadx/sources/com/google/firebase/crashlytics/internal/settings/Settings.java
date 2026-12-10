package com.google.firebase.crashlytics.internal.settings;

/* JADX INFO: loaded from: classes6.dex */
public class Settings {

    /* JADX INFO: renamed from: a */
    public final SessionData f89878a;

    /* JADX INFO: renamed from: b */
    public final FeatureFlagData f89879b;

    /* JADX INFO: renamed from: c */
    public final long f89880c;

    /* JADX INFO: renamed from: d */
    public final int f89881d;

    /* JADX INFO: renamed from: e */
    public final int f89882e;

    /* JADX INFO: renamed from: f */
    public final double f89883f;

    /* JADX INFO: renamed from: g */
    public final double f89884g;

    /* JADX INFO: renamed from: h */
    public final int f89885h;

    /* JADX INFO: loaded from: classes14.dex */
    public static class FeatureFlagData {

        /* JADX INFO: renamed from: a */
        public final boolean f89886a;

        /* JADX INFO: renamed from: b */
        public final boolean f89887b;

        /* JADX INFO: renamed from: c */
        public final boolean f89888c;

        public FeatureFlagData(boolean z2, boolean z3, boolean z4) {
            this.f89886a = z2;
            this.f89887b = z3;
            this.f89888c = z4;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static class SessionData {

        /* JADX INFO: renamed from: a */
        public final int f89889a;

        /* JADX INFO: renamed from: b */
        public final int f89890b;

        public SessionData(int i3, int i4) {
            this.f89889a = i3;
            this.f89890b = i4;
        }
    }

    public Settings(long j3, SessionData sessionData, FeatureFlagData featureFlagData, int i3, int i4, double d3, double d4, int i5) {
        this.f89880c = j3;
        this.f89878a = sessionData;
        this.f89879b = featureFlagData;
        this.f89881d = i3;
        this.f89882e = i4;
        this.f89883f = d3;
        this.f89884g = d4;
        this.f89885h = i5;
    }

    /* JADX INFO: renamed from: a */
    public boolean m83639a(long j3) {
        return this.f89880c < j3;
    }
}
