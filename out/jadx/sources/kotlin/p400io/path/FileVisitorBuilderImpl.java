package kotlin.p400io.path;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJG\u0010\u0012\u001a\u00020\u000226\u0010\u0006\u001a2\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\b\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\r\u0012\b\b\b\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013JG\u0010\u0015\u001a\u00020\u000226\u0010\u0006\u001a2\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\b\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\r\u0012\b\b\b\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0013JG\u0010\u0018\u001a\u00020\u000226\u0010\u0006\u001a2\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\b\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\r\u0012\b\b\b\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00110\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0013JI\u0010\u0019\u001a\u00020\u000228\u0010\u0006\u001a4\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\b\u0012\u0004\b\b(\u000e\u0012\u0015\u0012\u0013\u0018\u00010\u0016¢\u0006\f\b\r\u0012\b\b\b\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00110\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u0013R*\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR*\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001aR*\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR,\u0010\u001e\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001aR\u0016\u0010!\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010 ¨\u0006\""}, m150671d2 = {"Lkotlin/io/path/FileVisitorBuilderImpl;", "Lkotlin/io/path/FileVisitorBuilder;", "", "e", "()V", "", "function", "", "name", "f", "(Ljava/lang/Object;Ljava/lang/String;)V", "Lkotlin/Function2;", "Ljava/nio/file/Path;", "Lkotlin/ParameterName;", "directory", "Ljava/nio/file/attribute/BasicFileAttributes;", "attributes", "Ljava/nio/file/FileVisitResult;", "c", "(Lkotlin/jvm/functions/Function2;)V", C14170v8.h.f104164b, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/io/IOException;", "exception", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "Lkotlin/jvm/functions/Function2;", "onPreVisitDirectory", "onVisitFile", "onVisitFileFailed", "onPostVisitDirectory", "", "Z", "isBuilt", "kotlin-stdlib-jdk7"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@ExperimentalPathApi
public final class FileVisitorBuilderImpl implements FileVisitorBuilder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Function2 onPreVisitDirectory;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Function2 onVisitFile;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Function2 onVisitFileFailed;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Function2 onPostVisitDirectory;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean isBuilt;

    /* JADX INFO: renamed from: e */
    private final void m151577e() {
        if (this.isBuilt) {
            throw new IllegalStateException("This builder was already built");
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m151578f(Object function, String name) {
        if (function == null) {
            return;
        }
        throw new IllegalStateException(name + " was already defined");
    }

    @Override // kotlin.p400io.path.FileVisitorBuilder
    /* JADX INFO: renamed from: a */
    public void mo151573a(Function2 function) {
        Intrinsics.m151744j(function, "function");
        m151577e();
        m151578f(this.onPostVisitDirectory, "onPostVisitDirectory");
        this.onPostVisitDirectory = function;
    }

    @Override // kotlin.p400io.path.FileVisitorBuilder
    /* JADX INFO: renamed from: b */
    public void mo151574b(Function2 function) {
        Intrinsics.m151744j(function, "function");
        m151577e();
        m151578f(this.onVisitFile, "onVisitFile");
        this.onVisitFile = function;
    }

    @Override // kotlin.p400io.path.FileVisitorBuilder
    /* JADX INFO: renamed from: c */
    public void mo151575c(Function2 function) {
        Intrinsics.m151744j(function, "function");
        m151577e();
        m151578f(this.onPreVisitDirectory, "onPreVisitDirectory");
        this.onPreVisitDirectory = function;
    }

    @Override // kotlin.p400io.path.FileVisitorBuilder
    /* JADX INFO: renamed from: d */
    public void mo151576d(Function2 function) {
        Intrinsics.m151744j(function, "function");
        m151577e();
        m151578f(this.onVisitFileFailed, "onVisitFileFailed");
        this.onVisitFileFailed = function;
    }
}
