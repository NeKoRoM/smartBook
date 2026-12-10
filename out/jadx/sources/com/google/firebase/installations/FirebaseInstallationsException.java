package com.google.firebase.installations;

import com.google.firebase.FirebaseException;

/* JADX INFO: loaded from: classes3.dex */
public class FirebaseInstallationsException extends FirebaseException {

    /* JADX INFO: renamed from: b */
    private final Status f91018b;

    /* JADX INFO: loaded from: classes4.dex */
    public enum Status {
        BAD_CONFIG,
        UNAVAILABLE,
        TOO_MANY_REQUESTS
    }

    public FirebaseInstallationsException(Status status) {
        this.f91018b = status;
    }

    public FirebaseInstallationsException(String str, Status status) {
        super(str);
        this.f91018b = status;
    }
}
