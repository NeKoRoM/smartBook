package com.yandex.metrica.impl.p356ob;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.f8 */
/* JADX INFO: loaded from: classes.dex */
class C20639f8 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f147384a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final File f147385b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20119L0 f147386c;

    C20639f8(@NonNull Context context, @Nullable File file) {
        this(context, file, new C20119L0());
    }

    @VisibleForTesting
    C20639f8(@NonNull Context context, @Nullable File file, @NonNull C20119L0 c20119l0) {
        this.f147384a = context;
        this.f147385b = file;
        this.f147386c = c20119l0;
    }

    @Nullable
    @SuppressLint({"SetWorldReadable"})
    /* JADX INFO: renamed from: a */
    String m132109a(@NonNull String str, @NonNull String str2) {
        ZipFile zipFile;
        String str3 = this.f147384a.getApplicationInfo().sourceDir;
        File fileM130678b = this.f147386c.m130678b(this.f147385b, str2);
        if (fileM130678b == null) {
            return null;
        }
        if (fileM130678b.exists()) {
            return fileM130678b.getAbsolutePath();
        }
        C19892Bn c19892BnM130114a = C19892Bn.m130114a(this.f147384a, "crpad_ext");
        try {
            c19892BnM130114a.m130115a();
            if (fileM130678b.exists()) {
                String absolutePath = fileM130678b.getAbsolutePath();
                c19892BnM130114a.m130116b();
                return absolutePath;
            }
            zipFile = new ZipFile(str3);
            try {
                ZipEntry entry = zipFile.getEntry(str);
                if (entry == null) {
                    throw new RuntimeException("Cannot find ZipEntry" + str);
                }
                InputStream inputStream = zipFile.getInputStream(entry);
                FileOutputStream fileOutputStream = new FileOutputStream(fileM130678b);
                byte[] bArr = new byte[4096];
                while (true) {
                    int i3 = inputStream.read(bArr, 0, 4096);
                    if (-1 == i3) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, i3);
                }
                if (!fileM130678b.setReadable(true, false)) {
                    c19892BnM130114a.m130116b();
                    try {
                        zipFile.close();
                    } catch (IOException unused) {
                    }
                    return null;
                }
                if (!fileM130678b.setExecutable(true, false)) {
                    c19892BnM130114a.m130116b();
                    try {
                        zipFile.close();
                    } catch (IOException unused2) {
                    }
                    return null;
                }
                String absolutePath2 = fileM130678b.getAbsolutePath();
                c19892BnM130114a.m130116b();
                try {
                    zipFile.close();
                } catch (IOException unused3) {
                }
                return absolutePath2;
            } catch (Throwable unused4) {
                c19892BnM130114a.m130116b();
                if (zipFile != null) {
                    try {
                        zipFile.close();
                    } catch (IOException unused5) {
                    }
                }
                return null;
            }
        } catch (Throwable unused6) {
            zipFile = null;
        }
    }
}
