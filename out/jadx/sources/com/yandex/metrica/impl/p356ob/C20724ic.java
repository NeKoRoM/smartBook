package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.MainThread;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.yandex.metrica.appsetid.EnumC19779c;
import com.yandex.metrica.appsetid.InterfaceC19777a;
import com.yandex.metrica.appsetid.InterfaceC19780d;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ic */
/* JADX INFO: loaded from: classes3.dex */
public final class C20724ic {

    /* JADX INFO: renamed from: a */
    private volatile C20697hc f147596a;

    /* JADX INFO: renamed from: b */
    private CountDownLatch f147597b = new CountDownLatch(1);

    /* JADX INFO: renamed from: c */
    private final long f147598c = 20;

    /* JADX INFO: renamed from: d */
    private final InterfaceC19777a f147599d = new a();

    /* JADX INFO: renamed from: e */
    private final Context f147600e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC19780d f147601f;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ic$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class a implements InterfaceC19777a {
        a() {
        }

        @Override // com.yandex.metrica.appsetid.InterfaceC19777a
        @MainThread
        /* JADX INFO: renamed from: a */
        public void mo129907a(@Nullable String str, @NotNull EnumC19779c enumC19779c) {
            C20724ic.this.f147596a = new C20697hc(str, enumC19779c);
            C20724ic.this.f147597b.countDown();
        }

        @Override // com.yandex.metrica.appsetid.InterfaceC19777a
        @MainThread
        /* JADX INFO: renamed from: a */
        public void mo129908a(@Nullable Throwable th) {
            C20724ic.this.f147597b.countDown();
        }
    }

    @VisibleForTesting
    public C20724ic(@NotNull Context context, @NotNull InterfaceC19780d interfaceC19780d) {
        this.f147600e = context;
        this.f147601f = interfaceC19780d;
    }

    @WorkerThread
    @NotNull
    /* JADX INFO: renamed from: a */
    public final synchronized C20697hc m132272a() {
        C20697hc c20697hc;
        if (this.f147596a == null) {
            try {
                this.f147597b = new CountDownLatch(1);
                this.f147601f.mo129911a(this.f147600e, this.f147599d);
                this.f147597b.await(this.f147598c, TimeUnit.SECONDS);
            } catch (Throwable unused) {
            }
        }
        c20697hc = this.f147596a;
        if (c20697hc == null) {
            c20697hc = new C20697hc(null, EnumC19779c.UNKNOWN);
            this.f147596a = c20697hc;
        }
        return c20697hc;
    }
}
