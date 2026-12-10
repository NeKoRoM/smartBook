package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.p389io.FileUtils;
import java.io.Closeable;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.V9 */
/* JADX INFO: loaded from: classes2.dex */
public final class C23846V9 {

    /* JADX INFO: renamed from: a */
    public final File f163948a;

    /* JADX INFO: renamed from: b */
    public FileLock f163949b;

    /* JADX INFO: renamed from: c */
    public RandomAccessFile f163950c;

    /* JADX INFO: renamed from: d */
    public FileChannel f163951d;

    /* JADX INFO: renamed from: e */
    public int f163952e;

    public C23846V9(Context context, String str) {
        this(m144665a(context, str));
    }

    public C23846V9(File file) {
        this.f163952e = 0;
        this.f163948a = file;
    }

    public C23846V9(String str) {
        this(FileUtils.getFileFromPath(str + ".lock"));
    }

    /* JADX INFO: renamed from: a */
    public static File m144665a(Context context, String str) {
        File fileFromSdkStorage = FileUtils.getFileFromSdkStorage(context, str + ".lock");
        if (fileFromSdkStorage != null) {
            return fileFromSdkStorage;
        }
        throw new IllegalStateException("Cannot create lock file");
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m144666a() {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.f163948a, "rw");
            this.f163950c = randomAccessFile;
            FileChannel channel = randomAccessFile.getChannel();
            this.f163951d = channel;
            if (this.f163952e == 0) {
                this.f163949b = channel.lock();
            }
            this.f163952e++;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m144667b() {
        try {
            this.f163948a.getAbsolutePath();
            int i3 = this.f163952e - 1;
            this.f163952e = i3;
            if (i3 == 0) {
                AbstractC23488Ga.m144189a(this.f163949b);
            }
            AbstractC24168hn.m145263a((Closeable) this.f163950c);
            AbstractC24168hn.m145263a((Closeable) this.f163951d);
            this.f163950c = null;
            this.f163949b = null;
            this.f163951d = null;
        } catch (Throwable th) {
            throw th;
        }
    }
}
