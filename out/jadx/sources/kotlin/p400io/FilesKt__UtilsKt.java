package kotlin.p400io;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okio.Segment;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\u001a-\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\r\"\u0015\u0010\u0010\u001a\u00020\u000b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\"\u0015\u0010\u0012\u001a\u00020\u000b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0013"}, m150671d2 = {"Ljava/io/File;", "target", "", "overwrite", "", "bufferSize", C13832nb.f102296q, "(Ljava/io/File;Ljava/io/File;ZI)Ljava/io/File;", "relative", "r", "(Ljava/io/File;Ljava/io/File;)Ljava/io/File;", "", "s", "(Ljava/io/File;Ljava/lang/String;)Ljava/io/File;", TtmlNode.TAG_P, "(Ljava/io/File;)Ljava/lang/String;", "extension", CampaignEx.JSON_KEY_AD_Q, "nameWithoutExtension", "kotlin-stdlib"}, m150672k = 5, m150673mv = {1, 9, 0}, m150675xi = 49, m150676xs = "kotlin/io/FilesKt")
@SourceDebugExtension
public class FilesKt__UtilsKt extends FilesKt__FileTreeWalkKt {
    /* JADX INFO: renamed from: n */
    public static final File m151508n(File file, File target, boolean z2, int i3) throws FileSystemException {
        Intrinsics.m151744j(file, "<this>");
        Intrinsics.m151744j(target, "target");
        if (!file.exists()) {
            throw new NoSuchFileException(file, null, "The source file doesn't exist.", 2, null);
        }
        if (target.exists()) {
            if (!z2) {
                throw new FileAlreadyExistsException(file, target, "The destination file already exists.");
            }
            if (!target.delete()) {
                throw new FileAlreadyExistsException(file, target, "Tried to overwrite the destination, but failed to delete it.");
            }
        }
        if (!file.isDirectory()) {
            File parentFile = target.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(target);
                try {
                    ByteStreamsKt.m151477a(fileInputStream, fileOutputStream, i3);
                    CloseableKt.m151481a(fileOutputStream, null);
                    CloseableKt.m151481a(fileInputStream, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.m151481a(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.m151481a(fileInputStream, th3);
                    throw th4;
                }
            }
        } else if (!target.mkdirs()) {
            throw new FileSystemException(file, target, "Failed to create target directory.");
        }
        return target;
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ File m151509o(File file, File file2, boolean z2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            z2 = false;
        }
        if ((i4 & 4) != 0) {
            i3 = Segment.SIZE;
        }
        return m151508n(file, file2, z2, i3);
    }

    /* JADX INFO: renamed from: p */
    public static String m151510p(File file) {
        Intrinsics.m151744j(file, "<this>");
        String name = file.getName();
        Intrinsics.m151743i(name, "getName(...)");
        return StringsKt.m158018b1(name, '.', "");
    }

    /* JADX INFO: renamed from: q */
    public static String m151511q(File file) {
        Intrinsics.m151744j(file, "<this>");
        String name = file.getName();
        Intrinsics.m151743i(name, "getName(...)");
        return StringsKt.m158040m1(name, ".", null, 2, null);
    }

    /* JADX INFO: renamed from: r */
    public static final File m151512r(File file, File relative) {
        Intrinsics.m151744j(file, "<this>");
        Intrinsics.m151744j(relative, "relative");
        if (FilesKt__FilePathComponentsKt.m151496b(relative)) {
            return relative;
        }
        String string = file.toString();
        Intrinsics.m151743i(string, "toString(...)");
        if (string.length() != 0) {
            char c3 = File.separatorChar;
            if (!StringsKt.m158015a0(string, c3, false, 2, null)) {
                return new File(string + c3 + relative);
            }
        }
        return new File(string + relative);
    }

    /* JADX INFO: renamed from: s */
    public static File m151513s(File file, String relative) {
        Intrinsics.m151744j(file, "<this>");
        Intrinsics.m151744j(relative, "relative");
        return m151512r(file, new File(relative));
    }
}
