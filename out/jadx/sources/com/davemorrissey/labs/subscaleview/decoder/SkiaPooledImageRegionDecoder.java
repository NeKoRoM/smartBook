package com.davemorrissey.labs.subscaleview.decoder;

import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Keep;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes9.dex */
public class SkiaPooledImageRegionDecoder implements ImageRegionDecoder {

    /* JADX INFO: renamed from: i */
    private static final String f68331i = "SkiaPooledImageRegionDecoder";

    /* JADX INFO: renamed from: j */
    private static boolean f68332j;

    /* JADX INFO: renamed from: a */
    private DecoderPool f68333a;

    /* JADX INFO: renamed from: b */
    private final ReadWriteLock f68334b;

    /* JADX INFO: renamed from: c */
    private final Bitmap.Config f68335c;

    /* JADX INFO: renamed from: d */
    private Context f68336d;

    /* JADX INFO: renamed from: e */
    private Uri f68337e;

    /* JADX INFO: renamed from: f */
    private long f68338f;

    /* JADX INFO: renamed from: g */
    private final Point f68339g;

    /* JADX INFO: renamed from: h */
    private final AtomicBoolean f68340h;

    /* JADX INFO: renamed from: com.davemorrissey.labs.subscaleview.decoder.SkiaPooledImageRegionDecoder$1CpuFilter, reason: invalid class name */
    class C1CpuFilter implements FileFilter {
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return Pattern.matches("cpu[0-9]+", file.getName());
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static class DecoderPool {

        /* JADX INFO: renamed from: a */
        private final Semaphore f68342a;

        /* JADX INFO: renamed from: b */
        private final Map f68343b;

        private DecoderPool() {
            this.f68342a = new Semaphore(0, true);
            this.f68343b = new ConcurrentHashMap();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public BitmapRegionDecoder m60842g() {
            this.f68342a.acquireUninterruptibly();
            return m60844i();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public synchronized void m60843h(BitmapRegionDecoder bitmapRegionDecoder) {
            this.f68343b.put(bitmapRegionDecoder, Boolean.FALSE);
            this.f68342a.release();
        }

        /* JADX INFO: renamed from: i */
        private synchronized BitmapRegionDecoder m60844i() {
            for (Map.Entry entry : this.f68343b.entrySet()) {
                if (!((Boolean) entry.getValue()).booleanValue()) {
                    entry.setValue(Boolean.TRUE);
                    return (BitmapRegionDecoder) entry.getKey();
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public synchronized boolean m60845j() {
            return this.f68343b.isEmpty();
        }

        /* JADX INFO: renamed from: k */
        private synchronized boolean m60846k(BitmapRegionDecoder bitmapRegionDecoder) {
            for (Map.Entry entry : this.f68343b.entrySet()) {
                if (bitmapRegionDecoder == entry.getKey()) {
                    if (!((Boolean) entry.getValue()).booleanValue()) {
                        return false;
                    }
                    entry.setValue(Boolean.FALSE);
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l */
        public synchronized void m60847l() {
            while (!this.f68343b.isEmpty()) {
                BitmapRegionDecoder bitmapRegionDecoderM60842g = m60842g();
                bitmapRegionDecoderM60842g.recycle();
                this.f68343b.remove(bitmapRegionDecoderM60842g);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public void m60848m(BitmapRegionDecoder bitmapRegionDecoder) {
            if (m60846k(bitmapRegionDecoder)) {
                this.f68342a.release();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public synchronized int m60849n() {
            return this.f68343b.size();
        }
    }

    @Keep
    public SkiaPooledImageRegionDecoder() {
        this(null);
    }

    public SkiaPooledImageRegionDecoder(Bitmap.Config config) {
        this.f68333a = new DecoderPool();
        this.f68334b = new ReentrantReadWriteLock(true);
        this.f68338f = Long.MAX_VALUE;
        this.f68339g = new Point(0, 0);
        this.f68340h = new AtomicBoolean(false);
        Bitmap.Config preferredBitmapConfig = SubsamplingScaleImageView.getPreferredBitmapConfig();
        if (config != null) {
            this.f68335c = config;
        } else if (preferredBitmapConfig != null) {
            this.f68335c = preferredBitmapConfig;
        } else {
            this.f68335c = Bitmap.Config.RGB_565;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m60830i(String str) {
        if (f68332j) {
            Log.d(f68331i, str);
        }
    }

    /* JADX INFO: renamed from: j */
    private int m60831j() {
        return Runtime.getRuntime().availableProcessors();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m60832k() throws IOException {
        BitmapRegionDecoder bitmapRegionDecoderNewInstance;
        int identifier;
        String string = this.f68337e.toString();
        long length = Long.MAX_VALUE;
        if (string.startsWith("android.resource://")) {
            String authority = this.f68337e.getAuthority();
            Resources resources = this.f68336d.getPackageName().equals(authority) ? this.f68336d.getResources() : this.f68336d.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = this.f68337e.getPathSegments();
            int size = pathSegments.size();
            if (size == 2 && pathSegments.get(0).equals("drawable")) {
                identifier = resources.getIdentifier(pathSegments.get(1), "drawable", authority);
            } else if (size == 1 && TextUtils.isDigitsOnly(pathSegments.get(0))) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    identifier = 0;
                }
            } else {
                identifier = 0;
            }
            try {
                length = this.f68336d.getResources().openRawResourceFd(identifier).getLength();
            } catch (Exception unused2) {
            }
            bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(this.f68336d.getResources().openRawResource(identifier), false);
        } else if (string.startsWith("file:///android_asset/")) {
            String strSubstring = string.substring(22);
            try {
                length = this.f68336d.getAssets().openFd(strSubstring).getLength();
            } catch (Exception unused3) {
            }
            bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(this.f68336d.getAssets().open(strSubstring, 1), false);
        } else if (string.startsWith("file://")) {
            BitmapRegionDecoder bitmapRegionDecoderNewInstance2 = BitmapRegionDecoder.newInstance(string.substring(7), false);
            try {
                File file = new File(string);
                if (file.exists()) {
                    length = file.length();
                }
            } catch (Exception unused4) {
            }
            bitmapRegionDecoderNewInstance = bitmapRegionDecoderNewInstance2;
        } else {
            InputStream inputStreamOpenInputStream = null;
            try {
                ContentResolver contentResolver = this.f68336d.getContentResolver();
                inputStreamOpenInputStream = contentResolver.openInputStream(this.f68337e);
                BitmapRegionDecoder bitmapRegionDecoderNewInstance3 = BitmapRegionDecoder.newInstance(inputStreamOpenInputStream, false);
                try {
                    AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(this.f68337e, "r");
                    if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                        length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
                    }
                } catch (Exception unused5) {
                }
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (Exception unused6) {
                    }
                }
                bitmapRegionDecoderNewInstance = bitmapRegionDecoderNewInstance3;
            } catch (Throwable th) {
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (Exception unused7) {
                    }
                }
                throw th;
            }
        }
        this.f68338f = length;
        this.f68339g.set(bitmapRegionDecoderNewInstance.getWidth(), bitmapRegionDecoderNewInstance.getHeight());
        this.f68334b.writeLock().lock();
        try {
            DecoderPool decoderPool = this.f68333a;
            if (decoderPool != null) {
                decoderPool.m60843h(bitmapRegionDecoderNewInstance);
            }
        } finally {
            this.f68334b.writeLock().unlock();
        }
    }

    /* JADX INFO: renamed from: l */
    private boolean m60833l() {
        ActivityManager activityManager = (ActivityManager) this.f68336d.getSystemService("activity");
        if (activityManager == null) {
            return true;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.lowMemory;
    }

    /* JADX INFO: renamed from: m */
    private void m60834m() {
        if (!this.f68340h.compareAndSet(false, true) || this.f68338f >= Long.MAX_VALUE) {
            return;
        }
        m60830i("Starting lazy init of additional decoders");
        new Thread() { // from class: com.davemorrissey.labs.subscaleview.decoder.SkiaPooledImageRegionDecoder.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                while (SkiaPooledImageRegionDecoder.this.f68333a != null) {
                    SkiaPooledImageRegionDecoder skiaPooledImageRegionDecoder = SkiaPooledImageRegionDecoder.this;
                    if (!skiaPooledImageRegionDecoder.m60835h(skiaPooledImageRegionDecoder.f68333a.m60849n(), SkiaPooledImageRegionDecoder.this.f68338f)) {
                        return;
                    }
                    try {
                        if (SkiaPooledImageRegionDecoder.this.f68333a != null) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            SkiaPooledImageRegionDecoder.this.m60830i("Starting decoder");
                            SkiaPooledImageRegionDecoder.this.m60832k();
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            SkiaPooledImageRegionDecoder.this.m60830i("Started decoder, took " + (jCurrentTimeMillis2 - jCurrentTimeMillis) + "ms");
                        }
                    } catch (Exception e3) {
                        SkiaPooledImageRegionDecoder.this.m60830i("Failed to start decoder: " + e3.getMessage());
                    }
                }
            }
        }.start();
    }

    @Keep
    public static void setDebug(boolean z2) {
        f68332j = z2;
    }

    @Override // com.davemorrissey.labs.subscaleview.decoder.ImageRegionDecoder
    /* JADX INFO: renamed from: a */
    public synchronized void mo60822a() {
        this.f68334b.writeLock().lock();
        try {
            DecoderPool decoderPool = this.f68333a;
            if (decoderPool != null) {
                decoderPool.m60847l();
                this.f68333a = null;
                this.f68336d = null;
                this.f68337e = null;
            }
            this.f68334b.writeLock().unlock();
        } catch (Throwable th) {
            this.f68334b.writeLock().unlock();
            throw th;
        }
    }

    @Override // com.davemorrissey.labs.subscaleview.decoder.ImageRegionDecoder
    /* JADX INFO: renamed from: b */
    public Point mo60823b(Context context, Uri uri) throws IOException {
        this.f68336d = context;
        this.f68337e = uri;
        m60832k();
        return this.f68339g;
    }

    @Override // com.davemorrissey.labs.subscaleview.decoder.ImageRegionDecoder
    /* JADX INFO: renamed from: c */
    public Bitmap mo60824c(Rect rect, int i3) {
        m60830i("Decode region " + rect + " on thread " + Thread.currentThread().getName());
        if (rect.width() < this.f68339g.x || rect.height() < this.f68339g.y) {
            m60834m();
        }
        this.f68334b.readLock().lock();
        try {
            DecoderPool decoderPool = this.f68333a;
            if (decoderPool != null) {
                BitmapRegionDecoder bitmapRegionDecoderM60842g = decoderPool.m60842g();
                if (bitmapRegionDecoderM60842g != null) {
                    try {
                        if (!bitmapRegionDecoderM60842g.isRecycled()) {
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inSampleSize = i3;
                            options.inPreferredConfig = this.f68335c;
                            Bitmap bitmapDecodeRegion = bitmapRegionDecoderM60842g.decodeRegion(rect, options);
                            if (bitmapDecodeRegion == null) {
                                throw new RuntimeException("Skia image decoder returned null bitmap - image format may not be supported");
                            }
                            this.f68333a.m60848m(bitmapRegionDecoderM60842g);
                            this.f68334b.readLock().unlock();
                            return bitmapDecodeRegion;
                        }
                    } catch (Throwable th) {
                        this.f68333a.m60848m(bitmapRegionDecoderM60842g);
                        throw th;
                    }
                }
                if (bitmapRegionDecoderM60842g != null) {
                    this.f68333a.m60848m(bitmapRegionDecoderM60842g);
                }
            }
            throw new IllegalStateException("Cannot decode region after decoder has been recycled");
        } catch (Throwable th2) {
            this.f68334b.readLock().unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: h */
    protected boolean m60835h(int i3, long j3) {
        if (i3 >= 4) {
            m60830i("No additional decoders allowed, reached hard limit (4)");
            return false;
        }
        long j4 = ((long) i3) * j3;
        if (j4 > 20971520) {
            m60830i("No additional encoders allowed, reached hard memory limit (20Mb)");
            return false;
        }
        if (i3 >= m60831j()) {
            m60830i("No additional encoders allowed, limited by CPU cores (" + m60831j() + ")");
            return false;
        }
        if (m60833l()) {
            m60830i("No additional encoders allowed, memory is low");
            return false;
        }
        m60830i("Additional decoder allowed, current count is " + i3 + ", estimated native memory " + (j4 / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) + "Mb");
        return true;
    }

    @Override // com.davemorrissey.labs.subscaleview.decoder.ImageRegionDecoder
    public synchronized boolean isReady() {
        DecoderPool decoderPool;
        decoderPool = this.f68333a;
        return (decoderPool == null || decoderPool.m60845j()) ? false : true;
    }
}
