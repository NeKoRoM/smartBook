package io.appmetrica.analytics.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ga */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC23488Ga {
    /* JADX INFO: renamed from: a */
    public static String m144187a(File file) {
        byte[] bArrArray;
        Throwable th;
        RandomAccessFile randomAccessFile;
        FileLock fileLockLock;
        if (file == null || !file.exists()) {
            bArrArray = null;
        } else {
            try {
                randomAccessFile = new RandomAccessFile(file, "r");
                try {
                    FileChannel channel = randomAccessFile.getChannel();
                    fileLockLock = channel.lock(0L, Long.MAX_VALUE, true);
                    try {
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) file.length());
                        channel.read(byteBufferAllocate);
                        byteBufferAllocate.flip();
                        bArrArray = byteBufferAllocate.array();
                        file.getAbsolutePath();
                        m144189a(fileLockLock);
                        AbstractC24168hn.m145263a((Closeable) randomAccessFile);
                    } catch (IOException | SecurityException unused) {
                        file.getAbsolutePath();
                        m144189a(fileLockLock);
                        AbstractC24168hn.m145263a((Closeable) randomAccessFile);
                        bArrArray = null;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            C24110fj c24110fj = AbstractC23472Fi.f163245a;
                            c24110fj.getClass();
                            c24110fj.m145146a(new C24083ej("error_during_file_reading", th));
                            file.getAbsolutePath();
                            m144189a(fileLockLock);
                            AbstractC24168hn.m145263a((Closeable) randomAccessFile);
                            bArrArray = null;
                        } catch (Throwable th3) {
                            file.getAbsolutePath();
                            m144189a(fileLockLock);
                            AbstractC24168hn.m145263a((Closeable) randomAccessFile);
                            throw th3;
                        }
                    }
                } catch (IOException | SecurityException unused2) {
                    fileLockLock = null;
                } catch (Throwable th4) {
                    th = th4;
                    fileLockLock = null;
                }
            } catch (IOException | SecurityException unused3) {
                randomAccessFile = null;
                fileLockLock = null;
            } catch (Throwable th5) {
                th = th5;
                randomAccessFile = null;
                fileLockLock = null;
            }
        }
        if (bArrArray == null) {
            return null;
        }
        try {
            return new String(bArrArray, C16907C.UTF8_NAME);
        } catch (UnsupportedEncodingException e3) {
            String str = new String(bArrArray);
            C24110fj c24110fj2 = AbstractC23472Fi.f163245a;
            c24110fj2.getClass();
            c24110fj2.m145146a(new C24083ej("read_share_file_with_unsupported_encoding", e3));
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m144188a(String str, FileOutputStream fileOutputStream) {
        FileLock fileLockLock = null;
        try {
            FileChannel channel = fileOutputStream.getChannel();
            fileLockLock = channel.lock();
            byte[] bytes = str.getBytes(C16907C.UTF8_NAME);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bytes.length);
            byteBufferAllocate.put(bytes);
            byteBufferAllocate.flip();
            channel.write(byteBufferAllocate);
            channel.force(true);
        } catch (IOException unused) {
        } finally {
            m144189a(fileLockLock);
            AbstractC24168hn.m145263a((Closeable) fileOutputStream);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m144189a(FileLock fileLock) {
        if (fileLock == null || !fileLock.isValid()) {
            return;
        }
        try {
            fileLock.release();
        } catch (IOException unused) {
        }
    }
}
