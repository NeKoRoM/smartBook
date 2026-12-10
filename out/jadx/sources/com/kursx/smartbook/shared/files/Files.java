package com.kursx.smartbook.shared.files;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.json.C13474fc;
import com.json.C14170v8;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.CloseableKt;
import kotlin.p400io.FilesKt;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0010J\u001d\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001f\u0010 J%\u0010#\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u001a¢\u0006\u0004\b#\u0010$J\u001d\u0010'\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006¢\u0006\u0004\b'\u0010\u000e¨\u0006("}, m150671d2 = {"Lcom/kursx/smartbook/shared/files/Files;", "", "<init>", "()V", "", "data", "Ljava/io/File;", C14170v8.h.f104164b, "", "a", "([BLjava/io/File;)V", "from", "to", "c", "(Ljava/io/File;Ljava/io/File;)V", "e", "(Ljava/io/File;)V", "directory", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/graphics/Bitmap;", "bitmap", "h", "(Landroid/graphics/Bitmap;Ljava/io/File;)V", "Ljava/lang/StringBuilder;", "builder", "", C13474fc.c.f100190b, "Landroid/content/Context;", "context", "encoding", "i", "(Ljava/lang/StringBuilder;Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;", "nameId", "name", "f", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;", "source", "target", "g", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Files {

    /* JADX INFO: renamed from: a */
    public static final Files f118226a = new Files();

    private Files() {
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ File m108807j(Files files, StringBuilder sb, String str, Context context, String str2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            str2 = null;
        }
        return files.m108816i(sb, str, context, str2);
    }

    /* JADX INFO: renamed from: a */
    public final void m108808a(byte[] data, File file) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(file, "file");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(data, 0, data.length);
            if (bitmapDecodeByteArray != null) {
                bitmapDecodeByteArray.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            }
        } catch (OutOfMemoryError e3) {
            e3.printStackTrace();
        }
        try {
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(byteArrayOutputStream.toByteArray());
            fileOutputStream.close();
        } catch (IOException e4) {
            LoggerKt.m108356c(e4, null, 2, null);
        } catch (OutOfMemoryError e5) {
            LoggerKt.m108356c(e5, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m108809b(File directory) throws IOException {
        Intrinsics.m151744j(directory, "directory");
        if (directory.exists()) {
            if (!directory.isDirectory()) {
                throw new IllegalArgumentException(directory + " is not a directory");
            }
            File[] fileArrListFiles = directory.listFiles();
            if (fileArrListFiles == null) {
                throw new IOException("Failed to list contents of " + directory);
            }
            IOException e3 = null;
            for (File file : fileArrListFiles) {
                try {
                    Intrinsics.m151741g(file);
                    m108812e(file);
                } catch (IOException e4) {
                    e3 = e4;
                }
            }
            if (e3 != null) {
                throw e3;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m108810c(File from, File to) {
        Intrinsics.m151744j(from, "from");
        Intrinsics.m151744j(to, "to");
        if (Intrinsics.m151739e(from.getAbsolutePath(), to.getAbsolutePath())) {
            return;
        }
        FilesKt.m151509o(from, to, true, 0, 4, null);
    }

    /* JADX INFO: renamed from: d */
    public final void m108811d(File directory) {
        Intrinsics.m151744j(directory, "directory");
        if (directory.exists()) {
            try {
                m108809b(directory);
            } catch (IOException e3) {
                e3.printStackTrace();
            }
            directory.delete();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m108812e(File file) throws IOException {
        Intrinsics.m151744j(file, "file");
        if (file.exists()) {
            if (file.isDirectory()) {
                m108809b(file);
                if (file.delete()) {
                    return;
                }
                throw new IOException("Unable to setDeleted directory: " + file);
            }
            if (!file.exists() || file.delete()) {
                return;
            }
            throw new IOException("Unable to deleted file: " + file);
        }
    }

    /* JADX INFO: renamed from: f */
    public final File m108813f(Context context, String nameId, String name) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(nameId, "nameId");
        Intrinsics.m151744j(name, "name");
        File externalFilesDir = context.getExternalFilesDir("/imgs/");
        if (externalFilesDir == null) {
            externalFilesDir = new File(context.getFilesDir(), "imgs");
        }
        File file = new File(externalFilesDir, nameId);
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, name);
    }

    /* JADX INFO: renamed from: g */
    public final void m108814g(File source, File target) throws IOException {
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(target, "target");
        if (source.exists()) {
            if (!source.isDirectory()) {
                if (source.renameTo(target)) {
                    return;
                }
                throw new IOException("Could not rename " + source + " to " + target);
            }
            if (!target.exists()) {
                target.mkdir();
            }
            File[] fileArrListFiles = source.listFiles();
            if (fileArrListFiles == null) {
                throw new IOException("Could not list files in " + source);
            }
            Iterator itM151696a = ArrayIteratorKt.m151696a(fileArrListFiles);
            while (itM151696a.hasNext()) {
                File file = (File) itM151696a.next();
                m108814g(new File(source, file.getName()), new File(target, file.getName()));
            }
            if (source.delete()) {
                return;
            }
            throw new IOException("Could not delete " + source);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m108815h(Bitmap bitmap, File file) {
        Intrinsics.m151744j(bitmap, "bitmap");
        Intrinsics.m151744j(file, "file");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            String name = file.getName();
            Intrinsics.m151743i(name, "getName(...)");
            String lowerCase = name.toLowerCase(Locale.ROOT);
            Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
            bitmap.compress(StringExtensionsKt.m108764c(lowerCase, ".png") ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            Unit unit = Unit.f175455a;
            CloseableKt.m151481a(fileOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(fileOutputStream, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final File m108816i(StringBuilder builder, String fileName, Context context, String encoding) {
        Intrinsics.m151744j(builder, "builder");
        Intrinsics.m151744j(fileName, "fileName");
        Intrinsics.m151744j(context, "context");
        File cacheDir = context.getCacheDir();
        cacheDir.mkdirs();
        File file = new File(cacheDir, fileName);
        String string = builder.toString();
        Intrinsics.m151743i(string, "toString(...)");
        if (encoding == null) {
            encoding = Charsets.UTF_8.name();
        }
        Charset charsetForName = Charset.forName(encoding);
        Intrinsics.m151743i(charsetForName, "forName(...)");
        FilesKt.m151505k(file, string, charsetForName);
        return file;
    }
}
