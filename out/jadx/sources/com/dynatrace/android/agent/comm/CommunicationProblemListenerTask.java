package com.dynatrace.android.agent.comm;

/* JADX INFO: loaded from: classes9.dex */
public class CommunicationProblemListenerTask implements Runnable {

    /* JADX INFO: renamed from: b */
    private CommunicationProblemListener f68550b;

    /* JADX INFO: renamed from: c */
    private Throwable f68551c;

    public CommunicationProblemListenerTask(CommunicationProblemListener communicationProblemListener, Throwable th) {
        this.f68550b = communicationProblemListener;
        this.f68551c = th;
    }

    @Override // java.lang.Runnable
    public void run() {
        Throwable th = this.f68551c;
        if (!(th instanceof InvalidResponseException)) {
            this.f68550b.onError(th);
        } else {
            HttpResponse httpResponseM61073a = ((InvalidResponseException) th).m61073a();
            this.f68550b.m61071a(httpResponseM61073a.f68557a, httpResponseM61073a.f68558b, httpResponseM61073a.f68559c);
        }
    }
}
