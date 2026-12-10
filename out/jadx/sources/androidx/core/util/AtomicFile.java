package androidx.core.util;

import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public class AtomicFile {

    /* JADX INFO: renamed from: a */
    private final File f35852a;

    /* JADX INFO: renamed from: b */
    private final File f35853b;

    /* JADX INFO: renamed from: c */
    private final File f35854c;

    public AtomicFile(File file) {
        this.f35852a = file;
        this.f35853b = new File(file.getPath() + ".new");
        this.f35854c = new File(file.getPath() + ".bak");
    }

    /* JADX INFO: renamed from: e */
    private static void m27643e(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            Log.e("AtomicFile", "Failed to delete file which is a directory " + file2);
        }
        if (file.renameTo(file2)) {
            return;
        }
        Log.e("AtomicFile", "Failed to rename " + file + " to " + file2);
    }

    /* JADX INFO: renamed from: g */
    private static boolean m27644g(FileOutputStream fileOutputStream) {
        try {
            fileOutputStream.getFD().sync();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m27645a(FileOutputStream fileOutputStream) {
        if (fileOutputStream == null) {
            return;
        }
        if (!m27644g(fileOutputStream)) {
            Log.e("AtomicFile", "Failed to sync file output stream");
        }
        try {
            fileOutputStream.close();
        } catch (IOException e3) {
            Log.e("AtomicFile", "Failed to close file output stream", e3);
        }
        if (this.f35853b.delete()) {
            return;
        }
        Log.e("AtomicFile", "Failed to delete new file " + this.f35853b);
    }

    /* JADX INFO: renamed from: b */
    public void m27646b(FileOutputStream fileOutputStream) {
        if (fileOutputStream == null) {
            return;
        }
        if (!m27644g(fileOutputStream)) {
            Log.e("AtomicFile", "Failed to sync file output stream");
        }
        try {
            fileOutputStream.close();
        } catch (IOException e3) {
            Log.e("AtomicFile", "Failed to close file output stream", e3);
        }
        m27643e(this.f35853b, this.f35852a);
    }

    /* JADX INFO: renamed from: c */
    public FileInputStream m27647c() {
        if (this.f35854c.exists()) {
            m27643e(this.f35854c, this.f35852a);
        }
        if (this.f35853b.exists() && this.f35852a.exists() && !this.f35853b.delete()) {
            Log.e("AtomicFile", "Failed to delete outdated new file " + this.f35853b);
        }
        return new FileInputStream(this.f35852a);
    }

    /* JADX INFO: renamed from: d */
    public byte[] m27648d() throws IOException {
        FileInputStream fileInputStreamM27647c = m27647c();
        try {
            byte[] bArr = new byte[fileInputStreamM27647c.available()];
            int i3 = 0;
            while (true) {
                int i4 = fileInputStreamM27647c.read(bArr, i3, bArr.length - i3);
                if (i4 <= 0) {
                    fileInputStreamM27647c.close();
                    return bArr;
                }
                i3 += i4;
                int iAvailable = fileInputStreamM27647c.available();
                if (iAvailable > bArr.length - i3) {
                    byte[] bArr2 = new byte[iAvailable + i3];
                    System.arraycopy(bArr, 0, bArr2, 0, i3);
                    bArr = bArr2;
                }
            }
        } catch (Throwable th) {
            fileInputStreamM27647c.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    public FileOutputStream m27649f() throws IOException {
        if (this.f35854c.exists()) {
            m27643e(this.f35854c, this.f35852a);
        }
        try {
            return new FileOutputStream(this.f35853b);
        } catch (FileNotFoundException unused) {
            if (!this.f35853b.getParentFile().mkdirs()) {
                throw new IOException("Failed to create directory for " + this.f35853b);
            }
            try {
                return new FileOutputStream(this.f35853b);
            } catch (FileNotFoundException e3) {
                throw new IOException("Failed to create new file " + this.f35853b, e3);
            }
        }
    }
}
