package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.an */
/* JADX INFO: loaded from: classes.dex */
public class C20516an {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final ReentrantLock f147030a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20544bn f147031b;

    public C20516an(@NonNull Context context, @NonNull String str) {
        this(new ReentrantLock(), new C20544bn(context, str));
    }

    @VisibleForTesting
    C20516an(@NonNull ReentrantLock reentrantLock, @NonNull C20544bn c20544bn) {
        this.f147030a = reentrantLock;
        this.f147031b = c20544bn;
    }

    /* JADX INFO: renamed from: a */
    public void m131796a() throws Throwable {
        this.f147030a.lock();
        this.f147031b.m131871a();
    }

    /* JADX INFO: renamed from: b */
    public void m131797b() {
        this.f147031b.m131872b();
        this.f147030a.unlock();
    }

    /* JADX INFO: renamed from: c */
    public void m131798c() {
        this.f147031b.m131873c();
        this.f147030a.unlock();
    }
}
