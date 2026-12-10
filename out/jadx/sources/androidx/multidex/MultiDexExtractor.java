package androidx.multidex;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.json.C14170v8;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes9.dex */
final class MultiDexExtractor implements Closeable {

    /* JADX INFO: renamed from: b */
    private final File f45626b;

    /* JADX INFO: renamed from: c */
    private final long f45627c;

    /* JADX INFO: renamed from: d */
    private final File f45628d;

    /* JADX INFO: renamed from: f */
    private final RandomAccessFile f45629f;

    /* JADX INFO: renamed from: g */
    private final FileChannel f45630g;

    /* JADX INFO: renamed from: h */
    private final FileLock f45631h;

    /* JADX INFO: loaded from: classes2.dex */
    private static class ExtractedDex extends File {

        /* JADX INFO: renamed from: b */
        public long f45633b;

        public ExtractedDex(File file, String str) {
            super(file, str);
            this.f45633b = -1L;
        }
    }

    MultiDexExtractor(File file, File file2) throws Throwable {
        Log.i("MultiDex", "MultiDexExtractor(" + file.getPath() + ", " + file2.getPath() + ")");
        this.f45626b = file;
        this.f45628d = file2;
        this.f45627c = m38490g(file);
        File file3 = new File(file2, "MultiDex.lock");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        this.f45629f = randomAccessFile;
        try {
            FileChannel channel = randomAccessFile.getChannel();
            this.f45630g = channel;
            try {
                Log.i("MultiDex", "Blocking on lock " + file3.getPath());
                this.f45631h = channel.lock();
                Log.i("MultiDex", file3.getPath() + " locked");
            } catch (IOException e3) {
                e = e3;
                m38486b(this.f45630g);
                throw e;
            } catch (Error e4) {
                e = e4;
                m38486b(this.f45630g);
                throw e;
            } catch (RuntimeException e5) {
                e = e5;
                m38486b(this.f45630g);
                throw e;
            }
        } catch (IOException e6) {
            e = e6;
            m38486b(this.f45629f);
            throw e;
        } catch (Error e7) {
            e = e7;
            m38486b(this.f45629f);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            m38486b(this.f45629f);
            throw e;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m38485a() {
        File[] fileArrListFiles = this.f45628d.listFiles(new FileFilter() { // from class: androidx.multidex.MultiDexExtractor.1
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                return !file.getName().equals("MultiDex.lock");
            }
        });
        if (fileArrListFiles == null) {
            Log.w("MultiDex", "Failed to list secondary dex dir content (" + this.f45628d.getPath() + ").");
            return;
        }
        for (File file : fileArrListFiles) {
            Log.i("MultiDex", "Trying to delete old file " + file.getPath() + " of size " + file.length());
            if (file.delete()) {
                Log.i("MultiDex", "Deleted old file " + file.getPath());
            } else {
                Log.w("MultiDex", "Failed to delete old file " + file.getPath());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m38486b(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e3) {
            Log.w("MultiDex", "Failed to close resource", e3);
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m38487c(ZipFile zipFile, ZipEntry zipEntry, File file, String str) throws IOException {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File fileCreateTempFile = File.createTempFile("tmp-" + str, ".zip", file.getParentFile());
        Log.i("MultiDex", "Extracting " + fileCreateTempFile.getPath());
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(fileCreateTempFile)));
            try {
                ZipEntry zipEntry2 = new ZipEntry("classes.dex");
                zipEntry2.setTime(zipEntry.getTime());
                zipOutputStream.putNextEntry(zipEntry2);
                byte[] bArr = new byte[Http2.INITIAL_MAX_FRAME_SIZE];
                for (int i3 = inputStream.read(bArr); i3 != -1; i3 = inputStream.read(bArr)) {
                    zipOutputStream.write(bArr, 0, i3);
                }
                zipOutputStream.closeEntry();
                zipOutputStream.close();
                if (!fileCreateTempFile.setReadOnly()) {
                    throw new IOException("Failed to mark readonly \"" + fileCreateTempFile.getAbsolutePath() + "\" (tmp of \"" + file.getAbsolutePath() + "\")");
                }
                Log.i("MultiDex", "Renaming to " + file.getPath());
                if (fileCreateTempFile.renameTo(file)) {
                    m38486b(inputStream);
                    fileCreateTempFile.delete();
                    return;
                }
                throw new IOException("Failed to rename \"" + fileCreateTempFile.getAbsolutePath() + "\" to \"" + file.getAbsolutePath() + "\"");
            } catch (Throwable th) {
                zipOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            m38486b(inputStream);
            fileCreateTempFile.delete();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    private static SharedPreferences m38488d(Context context) {
        return context.getSharedPreferences("multidex.version", 4);
    }

    /* JADX INFO: renamed from: e */
    private static long m38489e(File file) {
        long jLastModified = file.lastModified();
        return jLastModified == -1 ? jLastModified - 1 : jLastModified;
    }

    /* JADX INFO: renamed from: g */
    private static long m38490g(File file) throws IOException {
        long jM38498c = ZipUtil.m38498c(file);
        return jM38498c == -1 ? jM38498c - 1 : jM38498c;
    }

    /* JADX INFO: renamed from: h */
    private static boolean m38491h(Context context, File file, long j3, String str) {
        SharedPreferences sharedPreferencesM38488d = m38488d(context);
        if (sharedPreferencesM38488d.getLong(str + "timestamp", -1L) == m38489e(file)) {
            if (sharedPreferencesM38488d.getLong(str + "crc", -1L) == j3) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    private List m38492j(Context context, String str) throws IOException {
        Log.i("MultiDex", "loading existing secondary dex files");
        String str2 = this.f45626b.getName() + ".classes";
        SharedPreferences sharedPreferencesM38488d = m38488d(context);
        int i3 = sharedPreferencesM38488d.getInt(str + "dex.number", 1);
        ArrayList arrayList = new ArrayList(i3 + (-1));
        int i4 = 2;
        while (i4 <= i3) {
            ExtractedDex extractedDex = new ExtractedDex(this.f45628d, str2 + i4 + ".zip");
            if (!extractedDex.isFile()) {
                throw new IOException("Missing extracted secondary dex file '" + extractedDex.getPath() + "'");
            }
            extractedDex.f45633b = m38490g(extractedDex);
            long j3 = sharedPreferencesM38488d.getLong(str + "dex.crc." + i4, -1L);
            long j4 = sharedPreferencesM38488d.getLong(str + "dex.time." + i4, -1L);
            long jLastModified = extractedDex.lastModified();
            if (j4 == jLastModified) {
                String str3 = str2;
                SharedPreferences sharedPreferences = sharedPreferencesM38488d;
                if (j3 == extractedDex.f45633b) {
                    arrayList.add(extractedDex);
                    i4++;
                    sharedPreferencesM38488d = sharedPreferences;
                    str2 = str3;
                }
            }
            throw new IOException("Invalid extracted dex: " + extractedDex + " (key \"" + str + "\"), expected modification time: " + j4 + ", modification time: " + jLastModified + ", expected crc: " + j3 + ", file crc: " + extractedDex.f45633b);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    private List m38493k() {
        boolean z2;
        String str = this.f45626b.getName() + ".classes";
        m38485a();
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(this.f45626b);
        try {
            ZipEntry entry = zipFile.getEntry("classes2.dex");
            int i3 = 2;
            while (entry != null) {
                ExtractedDex extractedDex = new ExtractedDex(this.f45628d, str + i3 + ".zip");
                arrayList.add(extractedDex);
                Log.i("MultiDex", "Extraction is needed for file " + extractedDex);
                int i4 = 0;
                boolean z3 = false;
                while (i4 < 3 && !z3) {
                    int i5 = i4 + 1;
                    m38487c(zipFile, entry, extractedDex, str);
                    try {
                        extractedDex.f45633b = m38490g(extractedDex);
                        z2 = true;
                    } catch (IOException e3) {
                        Log.w("MultiDex", "Failed to read crc from " + extractedDex.getAbsolutePath(), e3);
                        z2 = false;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("Extraction ");
                    sb.append(z2 ? "succeeded" : C14170v8.h.f104200t);
                    sb.append(" '");
                    sb.append(extractedDex.getAbsolutePath());
                    sb.append("': length ");
                    sb.append(extractedDex.length());
                    sb.append(" - crc: ");
                    sb.append(extractedDex.f45633b);
                    Log.i("MultiDex", sb.toString());
                    if (!z2) {
                        extractedDex.delete();
                        if (extractedDex.exists()) {
                            Log.w("MultiDex", "Failed to delete corrupted secondary dex '" + extractedDex.getPath() + "'");
                        }
                    }
                    z3 = z2;
                    i4 = i5;
                }
                if (!z3) {
                    throw new IOException("Could not create zip file " + extractedDex.getAbsolutePath() + " for secondary dex (" + i3 + ")");
                }
                i3++;
                entry = zipFile.getEntry("classes" + i3 + ".dex");
            }
            try {
                zipFile.close();
            } catch (IOException e4) {
                Log.w("MultiDex", "Failed to close resource", e4);
            }
            return arrayList;
        } catch (Throwable th) {
            try {
                zipFile.close();
                throw th;
            } catch (IOException e5) {
                Log.w("MultiDex", "Failed to close resource", e5);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private static void m38494l(Context context, String str, long j3, long j4, List list) {
        SharedPreferences.Editor editorEdit = m38488d(context).edit();
        editorEdit.putLong(str + "timestamp", j3);
        editorEdit.putLong(str + "crc", j4);
        editorEdit.putInt(str + "dex.number", list.size() + 1);
        Iterator it = list.iterator();
        int i3 = 2;
        while (it.hasNext()) {
            ExtractedDex extractedDex = (ExtractedDex) it.next();
            editorEdit.putLong(str + "dex.crc." + i3, extractedDex.f45633b);
            editorEdit.putLong(str + "dex.time." + i3, extractedDex.lastModified());
            i3++;
        }
        editorEdit.commit();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f45631h.release();
        this.f45630g.close();
        this.f45629f.close();
    }

    /* JADX INFO: renamed from: i */
    List m38495i(Context context, String str, boolean z2) {
        List listM38493k;
        List listM38492j;
        Log.i("MultiDex", "MultiDexExtractor.load(" + this.f45626b.getPath() + ", " + z2 + ", " + str + ")");
        if (!this.f45631h.isValid()) {
            throw new IllegalStateException("MultiDexExtractor was closed");
        }
        if (!z2 && !m38491h(context, this.f45626b, this.f45627c, str)) {
            try {
                listM38492j = m38492j(context, str);
            } catch (IOException e3) {
                Log.w("MultiDex", "Failed to reload existing extracted secondary dex files, falling back to fresh extraction", e3);
                listM38493k = m38493k();
                m38494l(context, str, m38489e(this.f45626b), this.f45627c, listM38493k);
                listM38492j = listM38493k;
            }
            Log.i("MultiDex", "load found " + listM38492j.size() + " secondary dex files");
            return listM38492j;
        }
        if (z2) {
            Log.i("MultiDex", "Forced extraction must be performed.");
        } else {
            Log.i("MultiDex", "Detected that extraction must be performed.");
        }
        listM38493k = m38493k();
        m38494l(context, str, m38489e(this.f45626b), this.f45627c, listM38493k);
        listM38492j = listM38493k;
        Log.i("MultiDex", "load found " + listM38492j.size() + " secondary dex files");
        return listM38492j;
    }
}
