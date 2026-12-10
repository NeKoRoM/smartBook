package kotlinx.p402io.files;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u001b\u0010\u0005\u001a\u00020\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u0014\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b\"\u0014\u0010\r\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f\"\u001a\u0010\u0011\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012*\n\u0010\u0014\"\u00020\u00132\u00020\u0013¨\u0006\u0015"}, m150671d2 = {"Lkotlinx/io/files/Mover;", "a", "Lkotlin/Lazy;", "getMover", "()Lkotlinx/io/files/Mover;", "mover", "Lkotlinx/io/files/FileSystem;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/io/files/FileSystem;", "SystemFileSystem", "Lkotlinx/io/files/Path;", "c", "Lkotlinx/io/files/Path;", "SystemTemporaryDirectory", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "isWindows", "()Z", "Ljava/io/FileNotFoundException;", "FileNotFoundException", "kotlinx-io-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class FileSystemJvmKt {

    /* JADX INFO: renamed from: a */
    private static final Lazy f182534a = LazyKt.m150666b(new Function0() { // from class: kotlinx.io.files.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FileSystemJvmKt.m159817b();
        }
    });

    /* JADX INFO: renamed from: b */
    public static final FileSystem f182535b = new SystemFileSystemImpl() { // from class: kotlinx.io.files.FileSystemJvmKt$SystemFileSystem$1
    };

    /* JADX INFO: renamed from: c */
    public static final Path f182536c;

    /* JADX INFO: renamed from: d */
    private static final boolean f182537d;

    static {
        String property = System.getProperty("java.io.tmpdir");
        Intrinsics.m151743i(property, "getProperty(...)");
        f182536c = PathsJvmKt.m159818a(property);
        String property2 = System.getProperty("os.name");
        f182537d = property2 != null ? StringsKt.m157971R(property2, "Windows", false, 2, null) : false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final Mover m159817b() {
        try {
            Class.forName("java.nio.file.Files");
            return new NioMover();
        } catch (ClassNotFoundException unused) {
            return new Mover() { // from class: kotlinx.io.files.FileSystemJvmKt$mover$2$1
            };
        }
    }
}
