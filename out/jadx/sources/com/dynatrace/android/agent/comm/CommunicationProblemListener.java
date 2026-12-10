package com.dynatrace.android.agent.comm;

/* JADX INFO: loaded from: classes9.dex */
public interface CommunicationProblemListener {
    /* JADX INFO: renamed from: a */
    void m61071a(int i3, String str, String str2);

    void onError(Throwable th);
}
