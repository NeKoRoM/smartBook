package com.squareup.picasso;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.StatFs;
import android.provider.Settings;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.unity3d.services.core.p349di.ServiceProvider;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.concurrent.ThreadFactory;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: loaded from: classes8.dex */
final class Utils {

    /* JADX INFO: renamed from: a */
    static final StringBuilder f131167a = new StringBuilder();

    /* JADX INFO: renamed from: b */
    private static final ByteString f131168b = ByteString.encodeUtf8("RIFF");

    /* JADX INFO: renamed from: c */
    private static final ByteString f131169c = ByteString.encodeUtf8("WEBP");

    /* JADX INFO: loaded from: classes14.dex */
    private static class PicassoThread extends Thread {
        PicassoThread(Runnable runnable) {
            super(runnable);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            super.run();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static class PicassoThreadFactory implements ThreadFactory {
        PicassoThreadFactory() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new PicassoThread(runnable);
        }
    }

    /* JADX INFO: renamed from: a */
    static long m119664a(File file) {
        long blockCountLong;
        try {
            StatFs statFs = new StatFs(file.getAbsolutePath());
            blockCountLong = (statFs.getBlockCountLong() * statFs.getBlockSizeLong()) / 50;
        } catch (IllegalArgumentException unused) {
            blockCountLong = 5242880;
        }
        return Math.max(Math.min(blockCountLong, 52428800L), ServiceProvider.HTTP_CACHE_DISK_SIZE);
    }

    /* JADX INFO: renamed from: b */
    static int m119665b(Context context) {
        ActivityManager activityManager = (ActivityManager) m119677n(context, "activity");
        return (int) ((((long) ((context.getApplicationInfo().flags & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass())) * PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) / 7);
    }

    /* JADX INFO: renamed from: c */
    static void m119666c() {
        if (!m119680q()) {
            throw new IllegalStateException("Method call should happen from the main thread.");
        }
    }

    /* JADX INFO: renamed from: d */
    static Object m119667d(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    /* JADX INFO: renamed from: e */
    static File m119668e(Context context) {
        File file = new File(context.getApplicationContext().getCacheDir(), "picasso-cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX INFO: renamed from: f */
    static String m119669f(Request request) {
        StringBuilder sb = f131167a;
        String strM119670g = m119670g(request, sb);
        sb.setLength(0);
        return strM119670g;
    }

    /* JADX INFO: renamed from: g */
    static String m119670g(Request request, StringBuilder sb) {
        String str = request.f131086f;
        if (str != null) {
            sb.ensureCapacity(str.length() + 50);
            sb.append(request.f131086f);
        } else {
            Uri uri = request.f131084d;
            if (uri != null) {
                String string = uri.toString();
                sb.ensureCapacity(string.length() + 50);
                sb.append(string);
            } else {
                sb.ensureCapacity(50);
                sb.append(request.f131085e);
            }
        }
        sb.append('\n');
        if (request.f131094n != 0.0f) {
            sb.append("rotation:");
            sb.append(request.f131094n);
            if (request.f131097q) {
                sb.append('@');
                sb.append(request.f131095o);
                sb.append('x');
                sb.append(request.f131096p);
            }
            sb.append('\n');
        }
        if (request.m119620c()) {
            sb.append("resize:");
            sb.append(request.f131088h);
            sb.append('x');
            sb.append(request.f131089i);
            sb.append('\n');
        }
        if (request.f131090j) {
            sb.append("centerCrop:");
            sb.append(request.f131091k);
            sb.append('\n');
        } else if (request.f131092l) {
            sb.append("centerInside");
            sb.append('\n');
        }
        List list = request.f131087g;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                sb.append(((Transformation) request.f131087g.get(i3)).key());
                sb.append('\n');
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: h */
    static void m119671h(Looper looper) {
        Handler handler = new Handler(looper) { // from class: com.squareup.picasso.Utils.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                sendMessageDelayed(obtainMessage(), 1000L);
            }
        };
        handler.sendMessageDelayed(handler.obtainMessage(), 1000L);
    }

    /* JADX INFO: renamed from: i */
    static int m119672i(Bitmap bitmap) {
        int allocationByteCount = bitmap.getAllocationByteCount();
        if (allocationByteCount >= 0) {
            return allocationByteCount;
        }
        throw new IllegalStateException("Negative size: " + bitmap);
    }

    /* JADX INFO: renamed from: j */
    static String m119673j(BitmapHunter bitmapHunter) {
        return m119674k(bitmapHunter, "");
    }

    /* JADX INFO: renamed from: k */
    static String m119674k(BitmapHunter bitmapHunter, String str) {
        StringBuilder sb = new StringBuilder(str);
        Action actionM119526h = bitmapHunter.m119526h();
        if (actionM119526h != null) {
            sb.append(actionM119526h.f130910b.m119621d());
        }
        List listM119527i = bitmapHunter.m119527i();
        if (listM119527i != null) {
            int size = listM119527i.size();
            for (int i3 = 0; i3 < size; i3++) {
                if (i3 > 0 || actionM119526h != null) {
                    sb.append(", ");
                }
                sb.append(((Action) listM119527i.get(i3)).f130910b.m119621d());
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: l */
    static int m119675l(Resources resources, Request request) throws FileNotFoundException {
        Uri uri;
        int i3 = request.f131085e;
        if (i3 != 0 || (uri = request.f131084d) == null) {
            return i3;
        }
        String authority = uri.getAuthority();
        if (authority == null) {
            throw new FileNotFoundException("No package provided: " + request.f131084d);
        }
        List<String> pathSegments = request.f131084d.getPathSegments();
        if (pathSegments == null || pathSegments.isEmpty()) {
            throw new FileNotFoundException("No path segments: " + request.f131084d);
        }
        if (pathSegments.size() == 1) {
            try {
                return Integer.parseInt(pathSegments.get(0));
            } catch (NumberFormatException unused) {
                throw new FileNotFoundException("Last path segment is not a resource ID: " + request.f131084d);
            }
        }
        if (pathSegments.size() == 2) {
            return resources.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
        }
        throw new FileNotFoundException("More than two path segments: " + request.f131084d);
    }

    /* JADX INFO: renamed from: m */
    static Resources m119676m(Context context, Request request) throws FileNotFoundException {
        Uri uri;
        if (request.f131085e != 0 || (uri = request.f131084d) == null) {
            return context.getResources();
        }
        String authority = uri.getAuthority();
        if (authority == null) {
            throw new FileNotFoundException("No package provided: " + request.f131084d);
        }
        try {
            return context.getPackageManager().getResourcesForApplication(authority);
        } catch (PackageManager.NameNotFoundException unused) {
            throw new FileNotFoundException("Unable to obtain resources for package: " + request.f131084d);
        }
    }

    /* JADX INFO: renamed from: n */
    static Object m119677n(Context context, String str) {
        return context.getSystemService(str);
    }

    /* JADX INFO: renamed from: o */
    static boolean m119678o(Context context, String str) {
        return context.checkCallingOrSelfPermission(str) == 0;
    }

    /* JADX INFO: renamed from: p */
    static boolean m119679p(Context context) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0;
        } catch (NullPointerException | SecurityException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: q */
    static boolean m119680q() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    /* JADX INFO: renamed from: r */
    static boolean m119681r(BufferedSource bufferedSource) {
        return bufferedSource.rangeEquals(0L, f131168b) && bufferedSource.rangeEquals(8L, f131169c);
    }

    /* JADX INFO: renamed from: s */
    static void m119682s(String str, String str2, String str3) {
        m119683t(str, str2, str3, "");
    }

    /* JADX INFO: renamed from: t */
    static void m119683t(String str, String str2, String str3, String str4) {
        Log.d("Picasso", String.format("%1$-11s %2$-12s %3$s %4$s", str, str2, str3, str4));
    }
}
