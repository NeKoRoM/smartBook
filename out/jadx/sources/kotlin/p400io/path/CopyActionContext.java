package kotlin.p400io.path;

import java.nio.file.Path;
import kotlin.Metadata;
import kotlin.SinceKotlin;

/* JADX INFO: loaded from: classes3.dex */
@SinceKotlin
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lkotlin/io/path/CopyActionContext;", "", "Ljava/nio/file/Path;", "target", "", "followLinks", "Lkotlin/io/path/CopyActionResult;", "a", "(Ljava/nio/file/Path;Ljava/nio/file/Path;Z)Lkotlin/io/path/CopyActionResult;", "kotlin-stdlib-jdk7"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@ExperimentalPathApi
public interface CopyActionContext {
    /* JADX INFO: renamed from: a */
    CopyActionResult mo151561a(Path path, Path path2, boolean z2);
}
