package kotlinx.p402io.files;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0007\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006¨\u0006\b"}, m150671d2 = {"", "path", "Lkotlinx/io/files/Path;", "a", "(Ljava/lang/String;)Lkotlinx/io/files/Path;", "", "C", "SystemPathSeparator", "kotlinx-io-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class PathsJvmKt {

    /* JADX INFO: renamed from: a */
    public static final char f182539a = File.separatorChar;

    /* JADX INFO: renamed from: a */
    public static final Path m159818a(String path) {
        Intrinsics.m151744j(path, "path");
        return new Path(new File(path));
    }
}
