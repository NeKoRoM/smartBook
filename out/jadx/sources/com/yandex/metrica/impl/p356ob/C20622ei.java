package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.unity3d.services.core.network.model.HttpRequest;
import java.io.File;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ei */
/* JADX INFO: loaded from: classes8.dex */
public class C20622ei {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f147323a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20838mi f147324b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20360Uh f147325c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private RunnableC20757ji f147326d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private RunnableC20757ji f147327e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private C20262Qi f147328f;

    public C20622ei(@NonNull Context context) {
        this(context, new C20838mi(), new C20360Uh(context));
    }

    @VisibleForTesting
    C20622ei(@NonNull Context context, @NonNull C20838mi c20838mi, @NonNull C20360Uh c20360Uh) {
        this.f147323a = context;
        this.f147324b = c20838mi;
        this.f147325c = c20360Uh;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m132033a() {
        try {
            RunnableC20757ji runnableC20757ji = this.f147326d;
            if (runnableC20757ji != null) {
                runnableC20757ji.m132365a();
            }
            RunnableC20757ji runnableC20757ji2 = this.f147327e;
            if (runnableC20757ji2 != null) {
                runnableC20757ji2.m132365a();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m132034a(@NonNull C20262Qi c20262Qi) {
        try {
            this.f147328f = c20262Qi;
            RunnableC20757ji runnableC20757ji = this.f147326d;
            if (runnableC20757ji == null) {
                C20838mi c20838mi = this.f147324b;
                Context context = this.f147323a;
                c20838mi.getClass();
                this.f147326d = new RunnableC20757ji(context, c20262Qi, new C20285Rh(), new C20784ki(c20838mi), new C20410Wh("open", "http"), new C20410Wh("port_already_in_use", "http"), "Http");
            } else {
                runnableC20757ji.m132366a(c20262Qi);
            }
            this.f147325c.m131460a(c20262Qi, this);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m132035a(@NonNull File file) {
        try {
            RunnableC20757ji runnableC20757ji = this.f147327e;
            if (runnableC20757ji == null) {
                C20838mi c20838mi = this.f147324b;
                Context context = this.f147323a;
                C20262Qi c20262Qi = this.f147328f;
                c20838mi.getClass();
                this.f147327e = new RunnableC20757ji(context, c20262Qi, new C20385Vh(file), new C20811li(c20838mi), new C20410Wh("open", HttpRequest.DEFAULT_SCHEME), new C20410Wh("port_already_in_use", HttpRequest.DEFAULT_SCHEME), "Https");
            } else {
                runnableC20757ji.m132366a(this.f147328f);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m132036b() {
        try {
            RunnableC20757ji runnableC20757ji = this.f147326d;
            if (runnableC20757ji != null) {
                runnableC20757ji.m132372b();
            }
            RunnableC20757ji runnableC20757ji2 = this.f147327e;
            if (runnableC20757ji2 != null) {
                runnableC20757ji2.m132372b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m132037b(@NonNull C20262Qi c20262Qi) {
        try {
            this.f147328f = c20262Qi;
            this.f147325c.m131460a(c20262Qi, this);
            RunnableC20757ji runnableC20757ji = this.f147326d;
            if (runnableC20757ji != null) {
                runnableC20757ji.m132374b(c20262Qi);
            }
            RunnableC20757ji runnableC20757ji2 = this.f147327e;
            if (runnableC20757ji2 != null) {
                runnableC20757ji2.m132374b(c20262Qi);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
