package com.google.firebase;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.StringResourceValueReader;
import com.google.android.gms.common.util.Strings;

/* JADX INFO: loaded from: classes12.dex */
public final class FirebaseOptions {

    /* JADX INFO: renamed from: a */
    private final String f88772a;

    /* JADX INFO: renamed from: b */
    private final String f88773b;

    /* JADX INFO: renamed from: c */
    private final String f88774c;

    /* JADX INFO: renamed from: d */
    private final String f88775d;

    /* JADX INFO: renamed from: e */
    private final String f88776e;

    /* JADX INFO: renamed from: f */
    private final String f88777f;

    /* JADX INFO: renamed from: g */
    private final String f88778g;

    public static final class Builder {
    }

    private FirebaseOptions(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Preconditions.checkState(!Strings.isEmptyOrWhitespace(str), "ApplicationId must be set.");
        this.f88773b = str;
        this.f88772a = str2;
        this.f88774c = str3;
        this.f88775d = str4;
        this.f88776e = str5;
        this.f88777f = str6;
        this.f88778g = str7;
    }

    /* JADX INFO: renamed from: a */
    public static FirebaseOptions m82305a(Context context) {
        StringResourceValueReader stringResourceValueReader = new StringResourceValueReader(context);
        String string = stringResourceValueReader.getString("google_app_id");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return new FirebaseOptions(string, stringResourceValueReader.getString("google_api_key"), stringResourceValueReader.getString("firebase_database_url"), stringResourceValueReader.getString("ga_trackingId"), stringResourceValueReader.getString("gcm_defaultSenderId"), stringResourceValueReader.getString("google_storage_bucket"), stringResourceValueReader.getString("project_id"));
    }

    /* JADX INFO: renamed from: b */
    public String m82306b() {
        return this.f88772a;
    }

    /* JADX INFO: renamed from: c */
    public String m82307c() {
        return this.f88773b;
    }

    /* JADX INFO: renamed from: d */
    public String m82308d() {
        return this.f88774c;
    }

    /* JADX INFO: renamed from: e */
    public String m82309e() {
        return this.f88776e;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FirebaseOptions)) {
            return false;
        }
        FirebaseOptions firebaseOptions = (FirebaseOptions) obj;
        return Objects.equal(this.f88773b, firebaseOptions.f88773b) && Objects.equal(this.f88772a, firebaseOptions.f88772a) && Objects.equal(this.f88774c, firebaseOptions.f88774c) && Objects.equal(this.f88775d, firebaseOptions.f88775d) && Objects.equal(this.f88776e, firebaseOptions.f88776e) && Objects.equal(this.f88777f, firebaseOptions.f88777f) && Objects.equal(this.f88778g, firebaseOptions.f88778g);
    }

    /* JADX INFO: renamed from: f */
    public String m82310f() {
        return this.f88778g;
    }

    public int hashCode() {
        return Objects.hashCode(this.f88773b, this.f88772a, this.f88774c, this.f88775d, this.f88776e, this.f88777f, this.f88778g);
    }

    public String toString() {
        return Objects.toStringHelper(this).add("applicationId", this.f88773b).add("apiKey", this.f88772a).add("databaseUrl", this.f88774c).add("gcmSenderId", this.f88776e).add("storageBucket", this.f88777f).add("projectId", this.f88778g).toString();
    }
}
