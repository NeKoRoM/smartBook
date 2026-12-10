package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.p389io.FileUtils;
import java.io.File;
import kotlin.Unit;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Z9 */
/* JADX INFO: loaded from: classes6.dex */
public final class C23942Z9 {

    /* JADX INFO: renamed from: a */
    public volatile Boolean f164292a;

    /* JADX INFO: renamed from: a */
    public final void m144832a(Context context) {
        if (this.f164292a == null) {
            synchronized (this) {
                try {
                    if (this.f164292a == null) {
                        boolean z2 = false;
                        try {
                            File fileFromAppStorage = FileUtils.getFileFromAppStorage(context, "uuid.dat");
                            boolean zExists = fileFromAppStorage != null ? fileFromAppStorage.exists() : false;
                            File fileFromSdkStorage = FileUtils.getFileFromSdkStorage(context, "uuid.dat");
                            boolean zExists2 = fileFromSdkStorage != null ? fileFromSdkStorage.exists() : false;
                            if (zExists || zExists2) {
                                z2 = true;
                            }
                        } catch (Throwable unused) {
                        }
                        this.f164292a = Boolean.valueOf(z2);
                    }
                    Unit unit = Unit.f175455a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
