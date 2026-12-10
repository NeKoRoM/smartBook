package com.yandex.metrica.impl.p356ob;

import android.os.FileObserver;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.io.File;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.T6 */
/* JADX INFO: loaded from: classes9.dex */
public class FileObserverC20324T6 extends FileObserver {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20365Um<File> f146330a;

    /* JADX INFO: renamed from: b */
    private final File f146331b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20119L0 f146332c;

    public FileObserverC20324T6(@NonNull File file, @NonNull InterfaceC20365Um<File> interfaceC20365Um) {
        this(file, interfaceC20365Um, new C20119L0());
    }

    @VisibleForTesting
    FileObserverC20324T6(@NonNull File file, @NonNull InterfaceC20365Um<File> interfaceC20365Um, @NonNull C20119L0 c20119l0) {
        super(file.getAbsolutePath(), 8);
        this.f146330a = interfaceC20365Um;
        this.f146331b = file;
        this.f146332c = c20119l0;
    }

    @Override // android.os.FileObserver
    public void onEvent(int i3, @Nullable String str) {
        if (i3 != 8 || TextUtils.isEmpty(str)) {
            return;
        }
        InterfaceC20365Um<File> interfaceC20365Um = this.f146330a;
        C20119L0 c20119l0 = this.f146332c;
        File file = this.f146331b;
        c20119l0.getClass();
        interfaceC20365Um.mo130081b(new File(file, str));
    }
}
