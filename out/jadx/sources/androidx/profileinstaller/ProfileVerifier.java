package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.concurrent.futures.ResolvableFuture;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class ProfileVerifier {

    /* JADX INFO: renamed from: a */
    private static final ResolvableFuture f46374a = ResolvableFuture.m23945u();

    /* JADX INFO: renamed from: b */
    private static final Object f46375b = new Object();

    /* JADX INFO: renamed from: c */
    private static CompilationStatus f46376c = null;

    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    private static class Api33Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static PackageInfo m39540a(PackageManager packageManager, Context context) throws PackageManager.NameNotFoundException {
            return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @RestrictTo
    static class Cache {

        /* JADX INFO: renamed from: a */
        final int f46377a;

        /* JADX INFO: renamed from: b */
        final int f46378b;

        /* JADX INFO: renamed from: c */
        final long f46379c;

        /* JADX INFO: renamed from: d */
        final long f46380d;

        Cache(int i3, int i4, long j3, long j4) {
            this.f46377a = i3;
            this.f46378b = i4;
            this.f46379c = j3;
            this.f46380d = j4;
        }

        /* JADX INFO: renamed from: a */
        static Cache m39541a(File file) throws IOException {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
            try {
                Cache cache = new Cache(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
                dataInputStream.close();
                return cache;
            } catch (Throwable th) {
                try {
                    dataInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: b */
        void m39542b(File file) throws IOException {
            file.delete();
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
            try {
                dataOutputStream.writeInt(this.f46377a);
                dataOutputStream.writeInt(this.f46378b);
                dataOutputStream.writeLong(this.f46379c);
                dataOutputStream.writeLong(this.f46380d);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof Cache)) {
                return false;
            }
            Cache cache = (Cache) obj;
            return this.f46378b == cache.f46378b && this.f46379c == cache.f46379c && this.f46377a == cache.f46377a && this.f46380d == cache.f46380d;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f46378b), Long.valueOf(this.f46379c), Integer.valueOf(this.f46377a), Long.valueOf(this.f46380d));
        }
    }

    public static class CompilationStatus {

        /* JADX INFO: renamed from: a */
        final int f46381a;

        /* JADX INFO: renamed from: b */
        private final boolean f46382b;

        /* JADX INFO: renamed from: c */
        private final boolean f46383c;

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface ResultCode {
        }

        CompilationStatus(int i3, boolean z2, boolean z3) {
            this.f46381a = i3;
            this.f46383c = z3;
            this.f46382b = z2;
        }
    }

    /* JADX INFO: renamed from: a */
    private static long m39537a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? Api33Impl.m39540a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    /* JADX INFO: renamed from: b */
    private static CompilationStatus m39538b(int i3, boolean z2, boolean z3) {
        CompilationStatus compilationStatus = new CompilationStatus(i3, z2, z3);
        f46376c = compilationStatus;
        f46374a.mo23925q(compilationStatus);
        return f46376c;
    }

    /* JADX INFO: renamed from: c */
    static CompilationStatus m39539c(Context context, boolean z2) {
        Cache cacheM39541a;
        int i3;
        CompilationStatus compilationStatus;
        if (!z2 && (compilationStatus = f46376c) != null) {
            return compilationStatus;
        }
        synchronized (f46375b) {
            if (!z2) {
                try {
                    CompilationStatus compilationStatus2 = f46376c;
                    if (compilationStatus2 != null) {
                        return compilationStatus2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int i4 = Build.VERSION.SDK_INT;
            int i5 = 0;
            if (i4 >= 28 && i4 != 30) {
                File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                long length = file.length();
                boolean z3 = file.exists() && length > 0;
                File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                long length2 = file2.length();
                boolean z4 = file2.exists() && length2 > 0;
                try {
                    long jM39537a = m39537a(context);
                    File file3 = new File(context.getFilesDir(), "profileInstalled");
                    if (file3.exists()) {
                        try {
                            cacheM39541a = Cache.m39541a(file3);
                        } catch (IOException unused) {
                            return m39538b(131072, z3, z4);
                        }
                    } else {
                        cacheM39541a = null;
                    }
                    if (cacheM39541a != null && cacheM39541a.f46379c == jM39537a && (i3 = cacheM39541a.f46378b) != 2) {
                        i5 = i3;
                    } else if (z3) {
                        i5 = 1;
                    } else if (z4) {
                        i5 = 2;
                    }
                    if (z2 && z4 && i5 != 1) {
                        i5 = 2;
                    }
                    if (cacheM39541a != null && cacheM39541a.f46378b == 2 && i5 == 1 && length < cacheM39541a.f46380d) {
                        i5 = 3;
                    }
                    Cache cache = new Cache(1, i5, jM39537a, length2);
                    if (cacheM39541a == null || !cacheM39541a.equals(cache)) {
                        try {
                            cache.m39542b(file3);
                        } catch (IOException unused2) {
                            i5 = 196608;
                        }
                    }
                    return m39538b(i5, z3, z4);
                } catch (PackageManager.NameNotFoundException unused3) {
                    return m39538b(65536, z3, z4);
                }
            }
            return m39538b(262144, false, false);
        }
    }
}
