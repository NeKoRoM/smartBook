package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.io.File;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.c7 */
/* JADX INFO: loaded from: classes.dex */
public class RunnableC20556c7 implements Runnable {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final File f147133a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final InterfaceC20365Um<File> f147134b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20572cn f147135c;

    public RunnableC20556c7(@NonNull Context context, @NonNull File file, @NonNull InterfaceC20365Um<File> interfaceC20365Um) {
        this(file, interfaceC20365Um, C20572cn.m131896a(context));
    }

    @VisibleForTesting
    RunnableC20556c7(@NonNull File file, @NonNull InterfaceC20365Um<File> interfaceC20365Um, @NonNull C20572cn c20572cn) {
        this.f147133a = file;
        this.f147134b = interfaceC20365Um;
        this.f147135c = c20572cn;
    }

    @Override // java.lang.Runnable
    public void run() {
        File[] fileArrListFiles;
        if (this.f147133a.exists() && this.f147133a.isDirectory() && (fileArrListFiles = this.f147133a.listFiles()) != null) {
            for (File file : fileArrListFiles) {
                C20516an c20516anM131897a = this.f147135c.m131897a(file.getName());
                try {
                    c20516anM131897a.m131796a();
                    this.f147134b.mo130081b(file);
                } catch (Throwable unused) {
                }
                c20516anM131897a.m131798c();
            }
        }
    }
}
