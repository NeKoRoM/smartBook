package com.json;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.json.mediationsdk.logger.IronLog;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.ironsource.gc */
/* JADX INFO: loaded from: classes11.dex */
public class HandlerC13511gc extends Handler {

    /* JADX INFO: renamed from: a */
    private final ConcurrentHashMap<String, InterfaceC13559hn> f100313a;

    public HandlerC13511gc(Looper looper) {
        super(looper);
        this.f100313a = new ConcurrentHashMap<>();
    }

    /* JADX INFO: renamed from: a */
    private boolean m94813a(int i3) {
        return i3 == 1016 || i3 == 1015;
    }

    /* JADX INFO: renamed from: a */
    void m94814a(String str, InterfaceC13559hn interfaceC13559hn) {
        if (str == null || interfaceC13559hn == null) {
            return;
        }
        this.f100313a.put(str, interfaceC13559hn);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            C14325zf c14325zf = (C14325zf) message.obj;
            String path = c14325zf.getPath();
            InterfaceC13559hn interfaceC13559hn = this.f100313a.get(path);
            if (interfaceC13559hn == null) {
                return;
            }
            if (m94813a(message.what)) {
                interfaceC13559hn.mo93775a(c14325zf);
            } else {
                int i3 = message.what;
                interfaceC13559hn.mo93776a(c14325zf, new C13984rf(i3, C14302yt.m99090a(i3)));
            }
            this.f100313a.remove(path);
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            IronLog.INTERNAL.error(th.toString());
        }
    }
}
