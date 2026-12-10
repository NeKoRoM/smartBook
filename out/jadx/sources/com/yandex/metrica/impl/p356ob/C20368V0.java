package com.yandex.metrica.impl.p356ob;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import okio.Segment;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.V0 */
/* JADX INFO: loaded from: classes8.dex */
public final class C20368V0 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private static final C20119L0 f146463a = new C20119L0();

    @Nullable
    /* JADX INFO: renamed from: a */
    public static String m131466a(@Nullable File file) {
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
                        m131470a(fileLockLock);
                        C20345U2.m131415a((Closeable) randomAccessFile);
                    } catch (IOException | SecurityException unused) {
                        file.getAbsolutePath();
                        m131470a(fileLockLock);
                        C20345U2.m131415a((Closeable) randomAccessFile);
                        bArrArray = null;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            ((C20186Nh) C20211Oh.m130885a()).reportError("error_during_file_reading", th);
                            file.getAbsolutePath();
                            m131470a(fileLockLock);
                            C20345U2.m131415a((Closeable) randomAccessFile);
                            bArrArray = null;
                        } catch (Throwable th3) {
                            file.getAbsolutePath();
                            m131470a(fileLockLock);
                            C20345U2.m131415a((Closeable) randomAccessFile);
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
            ((C20186Nh) C20211Oh.m130885a()).reportError("read_share_file_with_unsupported_encoding", e3);
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m131467a(byte[] bArr) {
        try {
            return Base64.encodeToString(m131473b(bArr), 0);
        } catch (Throwable unused) {
            return null;
        }
    }

    @SuppressLint({"WorldReadableFiles"})
    /* JADX INFO: renamed from: a */
    public static void m131468a(@NonNull Context context, @NonNull String str) {
        if (C20345U2.m131417a(24)) {
            try {
                File noBackupFilesDir = context.getNoBackupFilesDir();
                File file = noBackupFilesDir == null ? null : new File(noBackupFilesDir, str);
                if (file != null && file.exists() && file.canWrite()) {
                    file.delete();
                }
            } catch (Throwable unused) {
            }
        }
        try {
            File fileStreamPath = context.getFileStreamPath(str);
            if (fileStreamPath != null) {
                File file2 = new File(fileStreamPath.getAbsolutePath());
                if (file2.exists() && file2.canWrite()) {
                    file2.delete();
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m131469a(String str, String str2, FileOutputStream fileOutputStream) {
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
            m131470a(fileLockLock);
            C20345U2.m131415a((Closeable) fileOutputStream);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m131470a(FileLock fileLock) {
        if (fileLock == null || !fileLock.isValid()) {
            return;
        }
        try {
            fileLock.release();
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m131471a(@Nullable InputStream inputStream, int i3) throws IOException {
        if (inputStream == null) {
            return null;
        }
        byte[] bArr = new byte[Segment.SIZE];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i4 = 0;
        while (true) {
            try {
                int i5 = inputStream.read(bArr);
                if (-1 == i5 || i4 > i3) {
                    break;
                    break;
                }
                if (i5 > 0) {
                    byteArrayOutputStream.write(bArr, 0, i5);
                    i4 += i5;
                }
            } catch (Throwable th) {
                C20345U2.m131415a((Closeable) byteArrayOutputStream);
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        C20345U2.m131415a((Closeable) byteArrayOutputStream);
        return byteArray;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static byte[] m131472a(String str) {
        GZIPInputStream gZIPInputStream;
        ByteArrayInputStream byteArrayInputStream = null;
        try {
            ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(Base64.decode(str, 0));
            try {
                gZIPInputStream = new GZIPInputStream(byteArrayInputStream2);
                try {
                    byte[] bArrM131471a = m131471a(gZIPInputStream, Integer.MAX_VALUE);
                    C20345U2.m131415a((Closeable) gZIPInputStream);
                    C20345U2.m131415a((Closeable) byteArrayInputStream2);
                    return bArrM131471a;
                } catch (Throwable unused) {
                    byteArrayInputStream = byteArrayInputStream2;
                    try {
                        return new byte[0];
                    } finally {
                        C20345U2.m131415a((Closeable) gZIPInputStream);
                        C20345U2.m131415a((Closeable) byteArrayInputStream);
                    }
                }
            } catch (Throwable unused2) {
                gZIPInputStream = null;
            }
        } catch (Throwable unused3) {
            gZIPInputStream = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m131473b(byte[] bArr) throws Throwable {
        GZIPOutputStream gZIPOutputStream;
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream2);
                try {
                    gZIPOutputStream.write(bArr);
                    gZIPOutputStream.finish();
                    byte[] byteArray = byteArrayOutputStream2.toByteArray();
                    C20345U2.m131415a((Closeable) gZIPOutputStream);
                    C20345U2.m131415a((Closeable) byteArrayOutputStream2);
                    return byteArray;
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    C20345U2.m131415a((Closeable) gZIPOutputStream);
                    C20345U2.m131415a((Closeable) byteArrayOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                gZIPOutputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            gZIPOutputStream = null;
        }
    }
}
