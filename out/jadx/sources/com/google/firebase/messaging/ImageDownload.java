package com.google.firebase.messaging;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes8.dex */
public class ImageDownload implements Closeable {

    /* JADX INFO: renamed from: b */
    private final URL f91197b;

    /* JADX INFO: renamed from: c */
    private volatile Future f91198c;

    /* JADX INFO: renamed from: d */
    private Task f91199d;

    private ImageDownload(URL url) {
        this.f91197b = url;
    }

    /* JADX INFO: renamed from: c */
    private byte[] m85364c() throws IOException {
        URLConnection uRLConnectionOpenConnection = this.f91197b.openConnection();
        if (uRLConnectionOpenConnection.getContentLength() > 1048576) {
            throw new IOException("Content-Length exceeds max size of 1048576");
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        try {
            byte[] bArrM85236d = ByteStreams.m85236d(ByteStreams.m85234b(inputStream, 1048577L));
            if (inputStream != null) {
                inputStream.close();
            }
            if (Log.isLoggable("FirebaseMessaging", 2)) {
                Log.v("FirebaseMessaging", "Downloaded " + bArrM85236d.length + " bytes from " + this.f91197b);
            }
            if (bArrM85236d.length <= 1048576) {
                return bArrM85236d;
            }
            throw new IOException("Image exceeds max size of 1048576");
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public static ImageDownload m85365d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new ImageDownload(new URL(str));
        } catch (MalformedURLException unused) {
            Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + str);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public /* synthetic */ void m85366g(TaskCompletionSource taskCompletionSource) {
        try {
            taskCompletionSource.setResult(m85367b());
        } catch (Exception e3) {
            taskCompletionSource.setException(e3);
        }
    }

    /* JADX INFO: renamed from: b */
    public Bitmap m85367b() throws IOException {
        if (Log.isLoggable("FirebaseMessaging", 4)) {
            Log.i("FirebaseMessaging", "Starting download of: " + this.f91197b);
        }
        byte[] bArrM85364c = m85364c();
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrM85364c, 0, bArrM85364c.length);
        if (bitmapDecodeByteArray == null) {
            throw new IOException("Failed to decode image: " + this.f91197b);
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Successfully downloaded image: " + this.f91197b);
        }
        return bitmapDecodeByteArray;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f91198c.cancel(true);
    }

    /* JADX INFO: renamed from: e */
    public Task m85368e() {
        return (Task) Preconditions.checkNotNull(this.f91199d);
    }

    /* JADX INFO: renamed from: h */
    public void m85369h(ExecutorService executorService) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f91198c = executorService.submit(new Runnable() { // from class: com.google.firebase.messaging.v
            @Override // java.lang.Runnable
            public final void run() {
                this.f91369b.m85366g(taskCompletionSource);
            }
        });
        this.f91199d = taskCompletionSource.getTask();
    }
}
