package com.kursx.smartbook.common.files;

import android.content.Context;
import com.json.C14170v8;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.common.Expects_androidKt;
import com.kursx.smartbook.common.FileExtension;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.FilesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.lingala.zip4j.core.ZipFile;
import net.lingala.zip4j.model.ZipParameters;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\n\u0018\u0000 ,2\u00020\u0001:\u0001-B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\rJ!\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u000b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u0019j\b\u0012\u0004\u0012\u00020\u000b`\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\"\u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000b¢\u0006\u0004\b\"\u0010#J+\u0010&\u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0$2\u0006\u0010 \u001a\u00020\u000b¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006."}, m150671d2 = {"Lcom/kursx/smartbook/common/files/FilesManager;", "", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "directoriesManager", "<init>", "(Lcom/kursx/smartbook/common/files/DirectoriesManager;)V", "", "name", "", "l", "(Ljava/lang/String;)Z", "Ljava/io/File;", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/String;)Ljava/io/File;", "h", "Landroid/content/Context;", "context", "e", "(Landroid/content/Context;)Ljava/io/File;", "f", C14170v8.h.f104164b, "encoding", "i", "(Ljava/io/File;Ljava/lang/String;)Ljava/lang/String;", "dbZip", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "files", "m", "(Ljava/io/File;Ljava/util/ArrayList;)Ljava/io/File;", "Lnet/lingala/zip4j/core/ZipFile;", "zip", "root", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lnet/lingala/zip4j/core/ZipFile;Ljava/io/File;Ljava/io/File;)V", "", "directories", "c", "(Lnet/lingala/zip4j/core/ZipFile;Ljava/util/List;Ljava/io/File;)V", "a", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "g", "()Lcom/kursx/smartbook/common/files/DirectoriesManager;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "common_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FilesManager {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final String f107116c;

    /* JADX INFO: renamed from: d */
    private static final String f107117d;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DirectoriesManager directoriesManager;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/common/files/FilesManager$Companion;", "", "<init>", "()V", "", "TRANSLATION_TXT", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "SOURCE_TXT", "a", "common_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m101118a() {
            return FilesManager.f107117d;
        }

        /* JADX INFO: renamed from: b */
        public final String m101119b() {
            return FilesManager.f107116c;
        }
    }

    static {
        FileExtension fileExtension = FileExtension.TXT;
        f107116c = "translation" + fileExtension.getValue();
        f107117d = "source" + fileExtension.getValue();
    }

    public FilesManager(DirectoriesManager directoriesManager) {
        Intrinsics.m151744j(directoriesManager, "directoriesManager");
        this.directoriesManager = directoriesManager;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ String m101107j(FilesManager filesManager, File file, String str, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            str = null;
        }
        return filesManager.m101114i(file, str);
    }

    /* JADX INFO: renamed from: c */
    public final void m101108c(ZipFile zip, List directories, File root) {
        String strJ;
        String absolutePath;
        Intrinsics.m151744j(zip, "zip");
        Intrinsics.m151744j(directories, "directories");
        Intrinsics.m151744j(root, "root");
        Iterator it = directories.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            if (file.isDirectory()) {
                m101109d(zip, file, root);
            } else {
                try {
                    ZipParameters zipParameters = new ZipParameters();
                    File parentFile = file.getAbsoluteFile().getParentFile();
                    if (parentFile == null || (absolutePath = parentFile.getAbsolutePath()) == null) {
                        strJ = null;
                    } else {
                        String parent = root.getParent();
                        if (parent == null) {
                            parent = "";
                        }
                        strJ = StringsKt.m157963J(absolutePath, parent, "", false, 4, null);
                    }
                    zipParameters.m161482y(strJ);
                    zip.m161192a(file, zipParameters);
                } catch (Throwable th) {
                    String absolutePath2 = file.getAbsolutePath();
                    Intrinsics.m151743i(absolutePath2, "getAbsolutePath(...)");
                    Expects_androidKt.m101040b(th, absolutePath2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m101109d(ZipFile zip, File file, File root) {
        String strJ;
        String absolutePath;
        Intrinsics.m151744j(zip, "zip");
        Intrinsics.m151744j(file, "file");
        Intrinsics.m151744j(root, "root");
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                Intrinsics.m151741g(file2);
                m101109d(zip, file2, root);
            } else {
                try {
                    ZipParameters zipParameters = new ZipParameters();
                    File parentFile = file2.getAbsoluteFile().getParentFile();
                    if (parentFile == null || (absolutePath = parentFile.getAbsolutePath()) == null) {
                        strJ = null;
                    } else {
                        String parent = root.getParent();
                        if (parent == null) {
                            parent = "";
                        }
                        strJ = StringsKt.m157963J(absolutePath, parent, "", false, 4, null);
                    }
                    zipParameters.m161482y(strJ);
                    zip.m161192a(file2, zipParameters);
                } catch (Throwable th) {
                    String absolutePath2 = file2.getAbsolutePath();
                    Intrinsics.m151743i(absolutePath2, "getAbsolutePath(...)");
                    Expects_androidKt.m101040b(th, absolutePath2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final File m101110e(Context context) {
        Intrinsics.m151744j(context, "context");
        return m101113h(ContextExtensionsKt.m101029a(context) ? "night_bcg" : "bcg");
    }

    /* JADX INFO: renamed from: f */
    public final File m101111f(String name) {
        Intrinsics.m151744j(name, "name");
        File file = new File(this.directoriesManager.getBooksDirectory(), name);
        if (file.isDirectory() && !file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final DirectoriesManager getDirectoriesManager() {
        return this.directoriesManager;
    }

    /* JADX INFO: renamed from: h */
    public final File m101113h(String name) {
        return new File(this.directoriesManager.m101097o(), name + ".jpg");
    }

    /* JADX INFO: renamed from: i */
    public final String m101114i(File file, String encoding) {
        Charset charsetForName;
        Intrinsics.m151744j(file, "file");
        if (encoding == null || (charsetForName = Charset.forName(encoding)) == null) {
            charsetForName = Charsets.UTF_8;
        }
        return FilesKt.m151502h(file, charsetForName);
    }

    /* JADX INFO: renamed from: k */
    public final File m101115k(String name) {
        Intrinsics.m151744j(name, "name");
        return m101113h(name);
    }

    /* JADX INFO: renamed from: l */
    public final boolean m101116l(String name) {
        Intrinsics.m151744j(name, "name");
        return !Intrinsics.m151739e(name, "") && m101115k(name).exists();
    }

    /* JADX INFO: renamed from: m */
    public final File m101117m(File dbZip, ArrayList files) {
        Intrinsics.m151744j(dbZip, "dbZip");
        Intrinsics.m151744j(files, "files");
        dbZip.delete();
        ZipFile zipFile = new ZipFile(dbZip);
        Iterator it = files.iterator();
        Intrinsics.m151743i(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.m151743i(next, "next(...)");
            File file = (File) next;
            if (file.isDirectory()) {
                zipFile.m161194c(file, new ZipParameters());
            } else {
                zipFile.m161192a(file, new ZipParameters());
            }
        }
        return dbZip;
    }
}
