package com.google.firebase.database.connection;

/* JADX INFO: loaded from: classes2.dex */
public interface ConnectionTokenProvider {

    /* JADX INFO: loaded from: classes10.dex */
    public interface GetTokenCallback {
        void onError(String str);

        void onSuccess(String str);
    }

    /* JADX INFO: renamed from: a */
    void mo83926a(boolean z2, GetTokenCallback getTokenCallback);
}
