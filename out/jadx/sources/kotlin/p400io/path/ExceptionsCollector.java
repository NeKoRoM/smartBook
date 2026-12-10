package kotlin.p400io.path;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u0019\u0010\u000f\u001a\u00020\b2\n\u0010\u000e\u001a\u00060\fj\u0002`\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R$\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0013\u0010\u0014R!\u0010\u001a\u001a\f\u0012\b\u0012\u00060\fj\u0002`\r0\u00168\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\n¨\u0006 "}, m150671d2 = {"Lkotlin/io/path/ExceptionsCollector;", "", "", "limit", "<init>", "(I)V", "Ljava/nio/file/Path;", "name", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/nio/file/Path;)V", "c", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "a", "(Ljava/lang/Exception;)V", "I", "<set-?>", "f", "()I", "totalExceptions", "", "Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/util/List;", "collectedExceptions", "Ljava/nio/file/Path;", "e", "()Ljava/nio/file/Path;", "g", "path", "kotlin-stdlib-jdk7"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class ExceptionsCollector {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int limit;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int totalExceptions;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List collectedExceptions;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Path path;

    public ExceptionsCollector(int i3) {
        this.limit = i3;
        this.collectedExceptions = new ArrayList();
    }

    public /* synthetic */ ExceptionsCollector(int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 64 : i3);
    }

    /* JADX INFO: renamed from: a */
    public final void m151566a(Exception exception) {
        Intrinsics.m151744j(exception, "exception");
        this.totalExceptions++;
        if (this.collectedExceptions.size() < this.limit) {
            if (this.path != null) {
                AbstractC24830h.m151650a();
                Throwable thInitCause = AbstractC24828g.m151648a(String.valueOf(this.path)).initCause(exception);
                Intrinsics.m151742h(thInitCause, "null cannot be cast to non-null type java.nio.file.FileSystemException");
                exception = AbstractC24840m.m151660a(thInitCause);
            }
            this.collectedExceptions.add(exception);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m151567b(Path name) {
        Intrinsics.m151744j(name, "name");
        Path path = this.path;
        this.path = path != null ? path.resolve(name) : null;
    }

    /* JADX INFO: renamed from: c */
    public final void m151568c(Path name) {
        Intrinsics.m151744j(name, "name");
        Path path = this.path;
        if (!Intrinsics.m151739e(name, path != null ? path.getFileName() : null)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Path path2 = this.path;
        this.path = path2 != null ? path2.getParent() : null;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final List getCollectedExceptions() {
        return this.collectedExceptions;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Path getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getTotalExceptions() {
        return this.totalExceptions;
    }

    /* JADX INFO: renamed from: g */
    public final void m151572g(Path path) {
        this.path = path;
    }
}
