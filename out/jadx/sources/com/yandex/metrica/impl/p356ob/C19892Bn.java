package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.Closeable;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.HashMap;
import java.util.concurrent.Semaphore;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Bn */
/* JADX INFO: loaded from: classes8.dex */
public final class C19892Bn {

    /* JADX INFO: renamed from: g */
    private static final HashMap<String, C19892Bn> f144904g = new HashMap<>();

    /* JADX INFO: renamed from: a */
    @NonNull
    private final String f144905a;

    /* JADX INFO: renamed from: b */
    private FileLock f144906b;

    /* JADX INFO: renamed from: c */
    private FileChannel f144907c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final File f144908d;

    /* JADX INFO: renamed from: e */
    private RandomAccessFile f144909e;

    /* JADX INFO: renamed from: f */
    private Semaphore f144910f = new Semaphore(1, true);

    private C19892Bn(@NonNull Context context, @NonNull String str) {
        String str2 = str + ".lock";
        this.f144905a = str2;
        File cacheDir = context.getCacheDir();
        File file = cacheDir == null ? null : new File(cacheDir, "appmetrica_locks");
        if (file != null) {
            file.mkdirs();
        }
        this.f144908d = file != null ? new File(file, str2) : null;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C19892Bn m130114a(@NonNull Context context, @NonNull String str) {
        C19892Bn c19892Bn;
        HashMap<String, C19892Bn> map = f144904g;
        c19892Bn = map.get(str);
        if (c19892Bn == null) {
            c19892Bn = new C19892Bn(context, str);
            map.put(str, c19892Bn);
        }
        return c19892Bn;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m130115a() throws Throwable {
        try {
            this.f144910f.acquire();
            if (this.f144908d == null) {
                throw new IllegalStateException("Lock file is null");
            }
            if (this.f144907c == null) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(this.f144908d, "rw");
                this.f144909e = randomAccessFile;
                this.f144907c = randomAccessFile.getChannel();
            }
            this.f144906b = this.f144907c.lock();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m130116b() {
        this.f144910f.release();
        if (this.f144910f.availablePermits() > 0) {
            C20368V0.m131470a(this.f144906b);
            C20345U2.m131415a((Closeable) this.f144907c);
            C20345U2.m131415a((Closeable) this.f144909e);
            this.f144907c = null;
            this.f144909e = null;
        }
    }
}
