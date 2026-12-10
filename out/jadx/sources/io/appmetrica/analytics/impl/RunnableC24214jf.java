package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import java.io.File;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.jf */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC24214jf implements Runnable {

    /* JADX INFO: renamed from: a */
    public final File f165102a;

    /* JADX INFO: renamed from: b */
    public final Consumer f165103b;

    /* JADX INFO: renamed from: c */
    public final C23870W9 f165104c;

    public RunnableC24214jf(File file, C23331A1 c23331a1, C23870W9 c23870w9) {
        this.f165102a = file;
        this.f165103b = c23331a1;
        this.f165104c = c23870w9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File[] fileArrListFiles;
        if (this.f165102a.exists() && this.f165102a.isDirectory() && (fileArrListFiles = this.f165102a.listFiles()) != null) {
            for (File file : fileArrListFiles) {
                C24468t9 c24468t9M144696a = this.f165104c.m144696a(file.getName());
                try {
                    c24468t9M144696a.f165763a.lock();
                    c24468t9M144696a.f165764b.m144666a();
                    this.f165103b.consume(file);
                    c24468t9M144696a.m145832c();
                } catch (Throwable unused) {
                    c24468t9M144696a.m145832c();
                }
            }
        }
    }
}
