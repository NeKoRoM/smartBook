package com.google.firebase.appcheck.internal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.FirebaseException;
import com.google.firebase.appcheck.AppCheckToken;
import com.google.firebase.appcheck.AppCheckTokenResult;

/* JADX INFO: loaded from: classes2.dex */
public final class DefaultAppCheckTokenResult extends AppCheckTokenResult {

    /* JADX INFO: renamed from: a */
    private final String f88862a;

    /* JADX INFO: renamed from: b */
    private final FirebaseException f88863b;

    private DefaultAppCheckTokenResult(String str, FirebaseException firebaseException) {
        Preconditions.checkNotEmpty(str);
        this.f88862a = str;
        this.f88863b = firebaseException;
    }

    /* JADX INFO: renamed from: c */
    public static DefaultAppCheckTokenResult m82387c(AppCheckToken appCheckToken) {
        Preconditions.checkNotNull(appCheckToken);
        return new DefaultAppCheckTokenResult(appCheckToken.mo82375b(), null);
    }

    /* JADX INFO: renamed from: d */
    public static DefaultAppCheckTokenResult m82388d(FirebaseException firebaseException) {
        return new DefaultAppCheckTokenResult("eyJlcnJvciI6IlVOS05PV05fRVJST1IifQ==", (FirebaseException) Preconditions.checkNotNull(firebaseException));
    }

    @Override // com.google.firebase.appcheck.AppCheckTokenResult
    /* JADX INFO: renamed from: a */
    public Exception mo82376a() {
        return this.f88863b;
    }

    @Override // com.google.firebase.appcheck.AppCheckTokenResult
    /* JADX INFO: renamed from: b */
    public String mo82377b() {
        return this.f88862a;
    }
}
