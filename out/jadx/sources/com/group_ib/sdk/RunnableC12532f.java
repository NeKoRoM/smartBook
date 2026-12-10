package com.group_ib.sdk;

/* JADX INFO: renamed from: com.group_ib.sdk.f */
/* JADX INFO: loaded from: classes13.dex */
public final class RunnableC12532f implements Runnable {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC12537g f94225b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f94226c;

    public RunnableC12532f(InterfaceC12537g interfaceC12537g, String str) {
        this.f94225b = interfaceC12537g;
        this.f94226c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f94225b.mo89019a(this.f94226c);
        } catch (Exception e3) {
            C12572n1.m89095i(MobileSdkService.f94126O, "Exception in SessionListener", e3);
        }
    }
}
