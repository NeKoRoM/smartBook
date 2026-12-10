package com.json;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.json.mediationsdk.logger.IronLog;
import com.json.sdk.utils.Logger;

/* JADX INFO: renamed from: com.ironsource.qa */
/* JADX INFO: loaded from: classes14.dex */
public class HandlerC13942qa extends Handler {

    /* JADX INFO: renamed from: b */
    private static final String f102639b = "DownloadHandler";

    /* JADX INFO: renamed from: a */
    InterfaceC13559hn f102640a;

    public HandlerC13942qa(Looper looper) {
        super(looper);
    }

    /* JADX INFO: renamed from: a */
    public void m97594a() {
        this.f102640a = null;
    }

    /* JADX INFO: renamed from: a */
    public void m97595a(InterfaceC13559hn interfaceC13559hn) {
        if (interfaceC13559hn == null) {
            throw new IllegalArgumentException();
        }
        this.f102640a = interfaceC13559hn;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        InterfaceC13559hn interfaceC13559hn = this.f102640a;
        if (interfaceC13559hn == null) {
            Logger.m98226i(f102639b, "OnPreCacheCompletion listener is null, msg: " + message.toString());
            return;
        }
        try {
            int i3 = message.what;
            if (i3 == 1016) {
                interfaceC13559hn.mo93775a((C14325zf) message.obj);
            } else {
                this.f102640a.mo93776a((C14325zf) message.obj, new C13984rf(i3, C14302yt.m99090a(i3)));
            }
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            Logger.m98226i(f102639b, "handleMessage | Got exception: " + th.getMessage());
            IronLog.INTERNAL.error(th.toString());
        }
    }
}
