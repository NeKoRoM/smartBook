package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.io.File;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.b7 */
/* JADX INFO: loaded from: classes10.dex */
public class RunnableC20528b7<Output> implements Runnable {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final File f147070a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final InterfaceC20390Vm<File, Output> f147071b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final InterfaceC20365Um<File> f147072c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final InterfaceC20365Um<Output> f147073d;

    public RunnableC20528b7(@NonNull File file, @NonNull InterfaceC20390Vm<File, Output> interfaceC20390Vm, @NonNull InterfaceC20365Um<File> interfaceC20365Um, @NonNull InterfaceC20365Um<Output> interfaceC20365Um2) {
        this.f147070a = file;
        this.f147071b = interfaceC20390Vm;
        this.f147072c = interfaceC20365Um;
        this.f147073d = interfaceC20365Um2;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f147070a.exists()) {
            try {
                Output outputMo130123a = this.f147071b.mo130123a(this.f147070a);
                if (outputMo130123a != null) {
                    this.f147073d.mo130081b(outputMo130123a);
                }
            } catch (Throwable unused) {
            }
            this.f147072c.mo130081b(this.f147070a);
        }
    }
}
