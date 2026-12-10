package com.dynatrace.android.agent.conf;

import com.dynatrace.android.agent.EventType;

/* JADX INFO: loaded from: classes5.dex */
public class PrivacyRules {

    /* JADX INFO: renamed from: b */
    public static final PrivacyRules f68653b = new PrivacyRules(new UserPrivacyOptions.Builder().m61283g(DataCollectionLevel.USER_BEHAVIOR).m61282f(true).m61281e(false).m61280d());

    /* JADX INFO: renamed from: c */
    public static final UserPrivacyOptions f68654c = new UserPrivacyOptions.Builder().m61283g(DataCollectionLevel.OFF).m61282f(false).m61281e(false).m61280d();

    /* JADX INFO: renamed from: a */
    private final UserPrivacyOptions f68655a;

    public PrivacyRules(UserPrivacyOptions userPrivacyOptions) {
        this.f68655a = userPrivacyOptions;
    }

    /* JADX INFO: renamed from: a */
    public boolean m61141a() {
        return this.f68655a.m61273f() == DataCollectionLevel.USER_BEHAVIOR;
    }

    /* JADX INFO: renamed from: b */
    public boolean m61142b() {
        return this.f68655a.m61273f().ordinal() >= DataCollectionLevel.PERFORMANCE.ordinal();
    }

    /* JADX INFO: renamed from: c */
    public UserPrivacyOptions m61143c() {
        return this.f68655a;
    }

    /* JADX INFO: renamed from: d */
    public boolean m61144d() {
        return this.f68655a.m61273f() == DataCollectionLevel.USER_BEHAVIOR;
    }

    /* JADX INFO: renamed from: e */
    public boolean m61145e(EventType eventType) {
        if (eventType == EventType.f68511s) {
            return this.f68655a.m61275h();
        }
        if (eventType == EventType.f68499g) {
            return this.f68655a.m61273f() == DataCollectionLevel.OFF;
        }
        return eventType.m61048a().ordinal() <= this.f68655a.m61273f().ordinal();
    }
}
