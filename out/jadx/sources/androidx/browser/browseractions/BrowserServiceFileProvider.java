package androidx.browser.browseractions;

import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.concurrent.futures.ResolvableFuture;
import androidx.core.content.FileProvider;
import androidx.core.util.AtomicFile;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes12.dex */
@RestrictTo
@Deprecated
public final class BrowserServiceFileProvider extends FileProvider {

    /* JADX INFO: renamed from: b */
    static Object f3675b = new Object();

    /* JADX INFO: loaded from: classes13.dex */
    private static class FileCleanupTask extends AsyncTask<Void, Void, Void> {

        /* JADX INFO: renamed from: b */
        private static final long f3679b;

        /* JADX INFO: renamed from: c */
        private static final long f3680c;

        /* JADX INFO: renamed from: d */
        private static final long f3681d;

        /* JADX INFO: renamed from: a */
        private final Context f3682a;

        static {
            TimeUnit timeUnit = TimeUnit.DAYS;
            f3679b = timeUnit.toMillis(7L);
            f3680c = timeUnit.toMillis(7L);
            f3681d = timeUnit.toMillis(1L);
        }

        FileCleanupTask(Context context) {
            this.f3682a = context.getApplicationContext();
        }

        /* JADX INFO: renamed from: b */
        private static boolean m1985b(File file) {
            return file.getName().endsWith("..png");
        }

        /* JADX INFO: renamed from: c */
        private static boolean m1986c(SharedPreferences sharedPreferences) {
            return System.currentTimeMillis() > sharedPreferences.getLong("last_cleanup_time", System.currentTimeMillis()) + f3680c;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            SharedPreferences sharedPreferences = this.f3682a.getSharedPreferences(this.f3682a.getPackageName() + ".image_provider", 0);
            if (!m1986c(sharedPreferences)) {
                return null;
            }
            synchronized (BrowserServiceFileProvider.f3675b) {
                try {
                    File file = new File(this.f3682a.getFilesDir(), "image_provider");
                    if (!file.exists()) {
                        return null;
                    }
                    File[] fileArrListFiles = file.listFiles();
                    long jCurrentTimeMillis = System.currentTimeMillis() - f3679b;
                    boolean z2 = true;
                    for (File file2 : fileArrListFiles) {
                        if (m1985b(file2) && file2.lastModified() < jCurrentTimeMillis && !file2.delete()) {
                            Log.e("BrowserServiceFP", "Fail to delete image: " + file2.getAbsoluteFile());
                            z2 = false;
                        }
                    }
                    long jCurrentTimeMillis2 = z2 ? System.currentTimeMillis() : (System.currentTimeMillis() - f3680c) + f3681d;
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putLong("last_cleanup_time", jCurrentTimeMillis2);
                    editorEdit.apply();
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static class FileSaveTask extends AsyncTask<String, Void, Void> {

        /* JADX INFO: renamed from: a */
        private final Context f3683a;

        /* JADX INFO: renamed from: b */
        private final String f3684b;

        /* JADX INFO: renamed from: c */
        private final Bitmap f3685c;

        /* JADX INFO: renamed from: d */
        private final Uri f3686d;

        /* JADX INFO: renamed from: e */
        private final ResolvableFuture f3687e;

        /* JADX INFO: renamed from: c */
        private void m1988c(File file) {
            FileOutputStream fileOutputStreamM27649f;
            if (Build.VERSION.SDK_INT < 22) {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    this.f3685c.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    fileOutputStream.close();
                    this.f3687e.mo23925q(this.f3686d);
                    return;
                } catch (IOException e3) {
                    this.f3687e.mo23926r(e3);
                    return;
                }
            }
            AtomicFile atomicFile = new AtomicFile(file);
            try {
                fileOutputStreamM27649f = atomicFile.m27649f();
                try {
                    this.f3685c.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStreamM27649f);
                    fileOutputStreamM27649f.close();
                    atomicFile.m27646b(fileOutputStreamM27649f);
                    this.f3687e.mo23925q(this.f3686d);
                } catch (IOException e4) {
                    e = e4;
                    atomicFile.m27645a(fileOutputStreamM27649f);
                    this.f3687e.mo23926r(e);
                }
            } catch (IOException e5) {
                e = e5;
                fileOutputStreamM27649f = null;
            }
        }

        /* JADX INFO: renamed from: d */
        private void m1989d() {
            File file = new File(this.f3683a.getFilesDir(), "image_provider");
            synchronized (BrowserServiceFileProvider.f3675b) {
                try {
                    if (!file.exists() && !file.mkdir()) {
                        this.f3687e.mo23926r(new IOException("Could not create file directory."));
                        return;
                    }
                    File file2 = new File(file, this.f3684b + ".png");
                    if (file2.exists()) {
                        this.f3687e.mo23925q(this.f3686d);
                    } else {
                        m1988c(file2);
                    }
                    file2.setLastModified(System.currentTimeMillis());
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(String... strArr) {
            m1989d();
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Void r3) {
            new FileCleanupTask(this.f3683a).executeOnExecutor(AsyncTask.SERIAL_EXECUTOR, new Void[0]);
        }
    }

    /* JADX INFO: renamed from: a */
    public static ListenableFuture m1984a(final ContentResolver contentResolver, final Uri uri) {
        final ResolvableFuture resolvableFutureM23945u = ResolvableFuture.m23945u();
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: androidx.browser.browseractions.BrowserServiceFileProvider.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                        resolvableFutureM23945u.mo23926r(new FileNotFoundException());
                        return;
                    }
                    Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    parcelFileDescriptorOpenFileDescriptor.close();
                    if (bitmapDecodeFileDescriptor == null) {
                        resolvableFutureM23945u.mo23926r(new IOException("File could not be decoded."));
                    } else {
                        resolvableFutureM23945u.mo23925q(bitmapDecodeFileDescriptor);
                    }
                } catch (IOException e3) {
                    resolvableFutureM23945u.mo23926r(e3);
                }
            }
        });
        return resolvableFutureM23945u;
    }
}
