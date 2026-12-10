package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ig */
/* JADX INFO: loaded from: classes.dex */
public class C20060Ig {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f145391a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private Cursor f145392b;

    public C20060Ig(@NonNull Context context) {
        this.f145391a = context;
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public void m130523a(@NonNull InterfaceC20434Xg interfaceC20434Xg) {
        try {
            try {
                FutureTask futureTask = new FutureTask(new CallableC20035Hg(this));
                C20219P0.m130902i().m130922s().m133548a(futureTask).start();
                C19985Fg c19985Fg = (C19985Fg) futureTask.get(5L, TimeUnit.SECONDS);
                C20345U2.m131413a(this.f145392b);
                ((C20235Pg.a) interfaceC20434Xg).mo130963a(c19985Fg);
            } finally {
                C20345U2.m131413a(this.f145392b);
            }
        } catch (Throwable unused) {
            C20210Og c20210Og = C20210Og.this;
            C20210Og.m130879a(c20210Og, null, C20210Og.m130881c(c20210Og));
        }
    }
}
