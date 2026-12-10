package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.p389io.FileUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Locale;
import java.util.UUID;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Sd */
/* JADX INFO: loaded from: classes11.dex */
public final class C23778Sd {

    /* JADX INFO: renamed from: a */
    public final Context f163831a;

    /* JADX INFO: renamed from: b */
    public final C24248kn f163832b;

    /* JADX INFO: renamed from: c */
    public final C24274ln f163833c;

    public C23778Sd(Context context) {
        this(context, new C24248kn(), new C24274ln());
    }

    public C23778Sd(Context context, C24248kn c24248kn, C24274ln c24274ln) {
        this.f163831a = context;
        this.f163832b = c24248kn;
        this.f163833c = c24274ln;
    }

    /* JADX INFO: renamed from: a */
    public final String m144560a(String str) {
        try {
            this.f163833c.getClass();
            if (!C24274ln.m145448a(str)) {
                this.f163832b.getClass();
                str = StringsKt.m157963J(UUID.randomUUID().toString(), "-", "", false, 4, null).toLowerCase(Locale.US);
            }
            File fileFromSdkStorage = FileUtils.getFileFromSdkStorage(this.f163831a, "uuid.dat");
            if (fileFromSdkStorage != null && str != null) {
                AbstractC23488Ga.m144188a(str, new FileOutputStream(fileFromSdkStorage));
            }
            return str;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m144561a() {
        File fileFromAppStorage;
        File fileFromSdkStorage = FileUtils.getFileFromSdkStorage(this.f163831a, "uuid.dat");
        if (fileFromSdkStorage == null || fileFromSdkStorage.exists() || (fileFromAppStorage = FileUtils.getFileFromAppStorage(this.f163831a, "uuid.dat")) == null || !fileFromAppStorage.exists()) {
            return;
        }
        FileUtils.copyToNullable(fileFromAppStorage, fileFromSdkStorage);
    }
}
