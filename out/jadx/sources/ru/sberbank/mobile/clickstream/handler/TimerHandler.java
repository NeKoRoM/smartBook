package ru.sberbank.mobile.clickstream.handler;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes4.dex */
public class TimerHandler extends Handler implements ITimerHandler {

    /* JADX INFO: renamed from: b */
    private final Runnable f187920b;

    /* JADX INFO: renamed from: c */
    private final long f187921c;

    public TimerHandler(Looper looper, Runnable runnable, long j3) {
        super(looper);
        this.f187920b = runnable;
        this.f187921c = j3;
    }

    @Override // ru.sberbank.mobile.clickstream.handler.ITimerHandler
    /* JADX INFO: renamed from: b */
    public void mo165767b() {
        removeMessages(0);
        sendEmptyMessageDelayed(0, this.f187921c);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what == 0) {
            this.f187920b.run();
        } else {
            super.handleMessage(message);
        }
    }
}
