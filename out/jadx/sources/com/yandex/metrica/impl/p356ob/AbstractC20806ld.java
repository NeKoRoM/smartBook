package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.location.LocationListener;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ld */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC20806ld<T> {

    /* JADX INFO: renamed from: e */
    static final long f148143e = TimeUnit.SECONDS.toMillis(1);

    /* JADX INFO: renamed from: a */
    @NonNull
    protected final Context f148144a;

    /* JADX INFO: renamed from: b */
    @NonNull
    protected final InterfaceC20672ge f148145b;

    /* JADX INFO: renamed from: c */
    @NonNull
    protected final LocationListener f148146c;

    /* JADX INFO: renamed from: d */
    @NonNull
    protected final Looper f148147d;

    public AbstractC20806ld(@NonNull Context context, @NonNull LocationListener locationListener, @NonNull InterfaceC20672ge interfaceC20672ge, @NonNull Looper looper) {
        this.f148144a = context;
        this.f148146c = locationListener;
        this.f148145b = interfaceC20672ge;
        this.f148147d = looper;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo130104a();

    /* JADX INFO: renamed from: a */
    public abstract boolean mo130105a(@NonNull T t2);

    /* JADX INFO: renamed from: b */
    public abstract void mo130106b();
}
