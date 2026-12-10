package com.yandex.metrica.impl.p356ob;

import android.os.FileObserver;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.io.File;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G7 */
/* JADX INFO: loaded from: classes8.dex */
public class C20001G7 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final FileObserver f145243a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final File f145244b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20349U6 f145245c;

    @VisibleForTesting
    C20001G7(@NonNull FileObserver fileObserver, @NonNull File file, @NonNull C20349U6 c20349u6) {
        this.f145243a = fileObserver;
        this.f145244b = file;
        this.f145245c = c20349u6;
    }

    public C20001G7(@NonNull File file, @NonNull InterfaceC20365Um<File> interfaceC20365Um) {
        this(new FileObserverC20324T6(file, interfaceC20365Um), file, new C20349U6());
    }

    /* JADX INFO: renamed from: a */
    public void m130336a() {
        this.f145245c.m131443a(this.f145244b);
        this.f145243a.startWatching();
    }
}
