package com.dynatrace.android.callback;

/* JADX INFO: loaded from: classes3.dex */
final class CbConstants {

    /* JADX INFO: loaded from: classes14.dex */
    enum WrMethod {
        getInputStream,
        getOutputStream,
        getResponseCode,
        execute,
        enqueue
    }

    /* JADX INFO: loaded from: classes2.dex */
    enum WrStates {
        PRE_EXEC,
        POST_EXEC_OK,
        POST_EXEC_ERR,
        POST_EXEC_FINALIZE
    }
}
