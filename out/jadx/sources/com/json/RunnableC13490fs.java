package com.json;

import android.os.Handler;
import android.os.Message;
import com.json.sdk.utils.IronSourceStorageUtils;

/* JADX INFO: renamed from: com.ironsource.fs */
/* JADX INFO: loaded from: classes5.dex */
class RunnableC13490fs implements Runnable {

    /* JADX INFO: renamed from: a */
    private final Handler f100253a;

    /* JADX INFO: renamed from: b */
    private final C13868oa f100254b;

    RunnableC13490fs(C13868oa c13868oa, Handler handler) {
        this.f100254b = c13868oa;
        this.f100253a = handler;
    }

    /* JADX INFO: renamed from: a */
    Message m94728a() {
        return new Message();
    }

    /* JADX INFO: renamed from: a */
    CallableC13621jc m94729a(C13868oa c13868oa, String str, long j3) {
        return new CallableC13621jc(c13868oa, str, j3);
    }

    /* JADX INFO: renamed from: a */
    String m94730a(String str) {
        return IronSourceStorageUtils.makeDir(str);
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        int iM97397b;
        C14325zf c14325zf = new C14325zf(this.f100254b.m97211b().getParent(), this.f100254b.m97211b().getName());
        Message messageM94728a = m94728a();
        messageM94728a.obj = c14325zf;
        String strM94730a = m94730a(c14325zf.getParent());
        if (strM94730a == null) {
            iM97397b = 1020;
        } else {
            C13905pa c13905paCall = m94729a(new C13868oa(c14325zf, this.f100254b.m97214e(), this.f100254b.m97210a(), this.f100254b.m97212c(), this.f100254b.m97215f(), this.f100254b.m97213d()), strM94730a, 3L).call();
            iM97397b = c13905paCall.m97397b() == 200 ? C14244x8.f104567l : c13905paCall.m97397b();
        }
        messageM94728a.what = iM97397b;
        this.f100253a.sendMessage(messageM94728a);
    }
}
