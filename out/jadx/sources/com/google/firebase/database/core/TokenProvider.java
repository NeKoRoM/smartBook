package com.google.firebase.database.core;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes11.dex */
public interface TokenProvider {

    /* JADX INFO: loaded from: classes5.dex */
    public interface GetTokenCompletionListener {
        void onError(String str);

        void onSuccess(String str);
    }

    /* JADX INFO: loaded from: classes8.dex */
    public interface TokenChangeListener {
        /* JADX INFO: renamed from: a */
        void mo84264a(String str);
    }

    /* JADX INFO: renamed from: a */
    void mo83759a(ExecutorService executorService, TokenChangeListener tokenChangeListener);

    /* JADX INFO: renamed from: b */
    void mo83760b(boolean z2, GetTokenCompletionListener getTokenCompletionListener);
}
