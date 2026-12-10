package com.google.firebase.remoteconfig.internal;

import android.content.SharedPreferences;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigInfo;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings;
import java.util.Date;

/* JADX INFO: loaded from: classes9.dex */
public class ConfigMetadataClient {

    /* JADX INFO: renamed from: e */
    static final Date f91961e = new Date(-1);

    /* JADX INFO: renamed from: f */
    static final Date f91962f = new Date(-1);

    /* JADX INFO: renamed from: a */
    private final SharedPreferences f91963a;

    /* JADX INFO: renamed from: b */
    private final Object f91964b = new Object();

    /* JADX INFO: renamed from: c */
    private final Object f91965c = new Object();

    /* JADX INFO: renamed from: d */
    private final Object f91966d = new Object();

    /* JADX INFO: loaded from: classes4.dex */
    static class BackoffMetadata {

        /* JADX INFO: renamed from: a */
        private int f91967a;

        /* JADX INFO: renamed from: b */
        private Date f91968b;

        BackoffMetadata(int i3, Date date) {
            this.f91967a = i3;
            this.f91968b = date;
        }

        /* JADX INFO: renamed from: a */
        Date m86580a() {
            return this.f91968b;
        }

        /* JADX INFO: renamed from: b */
        int m86581b() {
            return this.f91967a;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @VisibleForTesting
    public static class RealtimeBackoffMetadata {

        /* JADX INFO: renamed from: a */
        private int f91969a;

        /* JADX INFO: renamed from: b */
        private Date f91970b;

        public RealtimeBackoffMetadata(int i3, Date date) {
            this.f91969a = i3;
            this.f91970b = date;
        }

        /* JADX INFO: renamed from: a */
        Date m86582a() {
            return this.f91970b;
        }

        /* JADX INFO: renamed from: b */
        int m86583b() {
            return this.f91969a;
        }
    }

    public ConfigMetadataClient(SharedPreferences sharedPreferences) {
        this.f91963a = sharedPreferences;
    }

    /* JADX INFO: renamed from: a */
    BackoffMetadata m86563a() {
        BackoffMetadata backoffMetadata;
        synchronized (this.f91965c) {
            backoffMetadata = new BackoffMetadata(this.f91963a.getInt("num_failed_fetches", 0), new Date(this.f91963a.getLong("backoff_end_time_in_millis", -1L)));
        }
        return backoffMetadata;
    }

    /* JADX INFO: renamed from: b */
    public long m86564b() {
        return this.f91963a.getLong("fetch_timeout_in_seconds", 60L);
    }

    /* JADX INFO: renamed from: c */
    public FirebaseRemoteConfigInfo m86565c() {
        FirebaseRemoteConfigInfoImpl firebaseRemoteConfigInfoImplM86625a;
        synchronized (this.f91964b) {
            long j3 = this.f91963a.getLong("last_fetch_time_in_millis", -1L);
            int i3 = this.f91963a.getInt("last_fetch_status", 0);
            firebaseRemoteConfigInfoImplM86625a = FirebaseRemoteConfigInfoImpl.m86624b().m86627c(i3).m86628d(j3).m86626b(new FirebaseRemoteConfigSettings.Builder().m86424d(this.f91963a.getLong("fetch_timeout_in_seconds", 60L)).m86425e(this.f91963a.getLong("minimum_fetch_interval_in_seconds", ConfigFetchHandler.f91927j)).m86423c()).m86625a();
        }
        return firebaseRemoteConfigInfoImplM86625a;
    }

    /* JADX INFO: renamed from: d */
    String m86566d() {
        return this.f91963a.getString("last_fetch_etag", null);
    }

    /* JADX INFO: renamed from: e */
    Date m86567e() {
        return new Date(this.f91963a.getLong("last_fetch_time_in_millis", -1L));
    }

    /* JADX INFO: renamed from: f */
    long m86568f() {
        return this.f91963a.getLong("last_template_version", 0L);
    }

    /* JADX INFO: renamed from: g */
    public long m86569g() {
        return this.f91963a.getLong("minimum_fetch_interval_in_seconds", ConfigFetchHandler.f91927j);
    }

    /* JADX INFO: renamed from: h */
    public RealtimeBackoffMetadata m86570h() {
        RealtimeBackoffMetadata realtimeBackoffMetadata;
        synchronized (this.f91966d) {
            realtimeBackoffMetadata = new RealtimeBackoffMetadata(this.f91963a.getInt("num_failed_realtime_streams", 0), new Date(this.f91963a.getLong("realtime_backoff_end_time_in_millis", -1L)));
        }
        return realtimeBackoffMetadata;
    }

    /* JADX INFO: renamed from: i */
    void m86571i() {
        m86573k(0, f91962f);
    }

    /* JADX INFO: renamed from: j */
    void m86572j() {
        m86576n(0, f91962f);
    }

    /* JADX INFO: renamed from: k */
    void m86573k(int i3, Date date) {
        synchronized (this.f91965c) {
            this.f91963a.edit().putInt("num_failed_fetches", i3).putLong("backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    /* JADX INFO: renamed from: l */
    void m86574l(String str) {
        synchronized (this.f91964b) {
            this.f91963a.edit().putString("last_fetch_etag", str).apply();
        }
    }

    /* JADX INFO: renamed from: m */
    void m86575m(long j3) {
        synchronized (this.f91964b) {
            this.f91963a.edit().putLong("last_template_version", j3).apply();
        }
    }

    /* JADX INFO: renamed from: n */
    void m86576n(int i3, Date date) {
        synchronized (this.f91966d) {
            this.f91963a.edit().putInt("num_failed_realtime_streams", i3).putLong("realtime_backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    /* JADX INFO: renamed from: o */
    void m86577o() {
        synchronized (this.f91964b) {
            this.f91963a.edit().putInt("last_fetch_status", 1).apply();
        }
    }

    /* JADX INFO: renamed from: p */
    void m86578p(Date date) {
        synchronized (this.f91964b) {
            this.f91963a.edit().putInt("last_fetch_status", -1).putLong("last_fetch_time_in_millis", date.getTime()).apply();
        }
    }

    /* JADX INFO: renamed from: q */
    void m86579q() {
        synchronized (this.f91964b) {
            this.f91963a.edit().putInt("last_fetch_status", 2).apply();
        }
    }
}
