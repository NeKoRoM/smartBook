package io.appmetrica.analytics.impl;

import android.os.FileObserver;
import android.text.TextUtils;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import java.io.File;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.i6 */
/* JADX INFO: loaded from: classes9.dex */
public final class FileObserverC24178i6 extends FileObserver {

    /* JADX INFO: renamed from: a */
    public final Consumer f165024a;

    /* JADX INFO: renamed from: b */
    public final File f165025b;

    /* JADX INFO: renamed from: c */
    public final C23894X9 f165026c;

    public FileObserverC24178i6(File file, C23331A1 c23331a1, C23894X9 c23894x9) {
        super(file.getAbsolutePath(), 4095);
        this.f165024a = c23331a1;
        this.f165025b = file;
        this.f165026c = c23894x9;
    }

    @Override // android.os.FileObserver
    public final void onEvent(int i3, String str) {
        if (i3 != 8 || TextUtils.isEmpty(str)) {
            return;
        }
        Consumer consumer = this.f165024a;
        C23894X9 c23894x9 = this.f165026c;
        File file = this.f165025b;
        c23894x9.getClass();
        consumer.consume(new File(file, str));
    }
}
