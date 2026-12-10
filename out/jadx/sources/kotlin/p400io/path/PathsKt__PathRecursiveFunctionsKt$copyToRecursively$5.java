package kotlin.p400io.path;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p431r.AbstractC26038b;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Lkotlin/io/path/FileVisitorBuilder;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/io/path/FileVisitorBuilder;)V"}, m150672k = 3, m150673mv = {1, 9, 0})
final class PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5 extends Lambda implements Function1<FileVisitorBuilder, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ ArrayList f175896g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Function3 f175897h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ Path f175898i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ Path f175899j;

    /* JADX INFO: renamed from: k */
    final /* synthetic */ Path f175900k;

    /* JADX INFO: renamed from: l */
    final /* synthetic */ Function3 f175901l;

    /* JADX INFO: renamed from: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5$2 */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    /* synthetic */ class C248132 extends FunctionReferenceImpl implements Function2<Path, BasicFileAttributes, FileVisitResult> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ArrayList f175908b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Function3 f175909c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Path f175910d;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ Path f175911f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ Path f175912g;

        /* JADX INFO: renamed from: h */
        final /* synthetic */ Function3 f175913h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C248132(ArrayList arrayList, Function3 function3, Path path, Path path2, Path path3, Function3 function4) {
            super(2, Intrinsics.Kotlin.class, "copy", "copyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt(Ljava/util/ArrayList;Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/attribute/BasicFileAttributes;)Ljava/nio/file/FileVisitResult;", 0);
            this.f175908b = arrayList;
            this.f175909c = function3;
            this.f175910d = path;
            this.f175911f = path2;
            this.f175912g = path3;
            this.f175913h = function4;
        }

        /* JADX INFO: renamed from: M */
        public final FileVisitResult m151629M(Path p2, BasicFileAttributes p3) {
            Intrinsics.m151744j(p2, "p0");
            Intrinsics.m151744j(p3, "p1");
            return PathsKt__PathRecursiveFunctionsKt.m151611e(this.f175908b, this.f175909c, this.f175910d, this.f175911f, this.f175912g, this.f175913h, p2, p3);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m151629M(AbstractC26038b.m165422a(obj), AbstractC24865y0.m151685a(obj2));
        }
    }

    /* JADX INFO: renamed from: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5$3 */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    /* synthetic */ class C248143 extends FunctionReferenceImpl implements Function2<Path, Exception, FileVisitResult> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Function3 f175914b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Path f175915c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Path f175916d;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ Path f175917f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C248143(Function3 function3, Path path, Path path2, Path path3) {
            super(2, Intrinsics.Kotlin.class, "error", "copyToRecursively$error$PathsKt__PathRecursiveFunctionsKt(Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/lang/Exception;)Ljava/nio/file/FileVisitResult;", 0);
            this.f175914b = function3;
            this.f175915c = path;
            this.f175916d = path2;
            this.f175917f = path3;
        }

        /* JADX INFO: renamed from: M */
        public final FileVisitResult m151630M(Path p2, Exception p3) {
            Intrinsics.m151744j(p2, "p0");
            Intrinsics.m151744j(p3, "p1");
            return PathsKt__PathRecursiveFunctionsKt.m151613g(this.f175914b, this.f175915c, this.f175916d, this.f175917f, p2, p3);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m151630M(AbstractC26038b.m165422a(obj), (Exception) obj2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m151627b(FileVisitorBuilder visitFileTree) {
        Intrinsics.m151744j(visitFileTree, "$this$visitFileTree");
        final ArrayList arrayList = this.f175896g;
        final Function3 function3 = this.f175897h;
        final Path path = this.f175898i;
        final Path path2 = this.f175899j;
        final Path path3 = this.f175900k;
        final Function3 function4 = this.f175901l;
        visitFileTree.mo151575c(new Function2<Path, BasicFileAttributes, FileVisitResult>() { // from class: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final FileVisitResult m151628b(Path directory, BasicFileAttributes attributes) {
                Intrinsics.m151744j(directory, "directory");
                Intrinsics.m151744j(attributes, "attributes");
                FileVisitResult fileVisitResultM151611e = PathsKt__PathRecursiveFunctionsKt.m151611e(arrayList, function3, path, path2, path3, function4, directory, attributes);
                ArrayList arrayList2 = arrayList;
                if (fileVisitResultM151611e == FileVisitResult.CONTINUE) {
                    arrayList2.add(directory);
                }
                return fileVisitResultM151611e;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m151628b(AbstractC26038b.m165422a(obj), AbstractC24865y0.m151685a(obj2));
            }
        });
        visitFileTree.mo151574b(new C248132(this.f175896g, this.f175897h, this.f175898i, this.f175899j, this.f175900k, this.f175901l));
        visitFileTree.mo151576d(new C248143(this.f175901l, this.f175898i, this.f175899j, this.f175900k));
        final ArrayList arrayList2 = this.f175896g;
        final Function3 function5 = this.f175901l;
        final Path path4 = this.f175898i;
        final Path path5 = this.f175899j;
        final Path path6 = this.f175900k;
        visitFileTree.mo151573a(new Function2<Path, IOException, FileVisitResult>() { // from class: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final FileVisitResult m151631b(Path directory, IOException iOException) {
                Intrinsics.m151744j(directory, "directory");
                CollectionsKt.m151071P(arrayList2);
                return iOException == null ? FileVisitResult.CONTINUE : PathsKt__PathRecursiveFunctionsKt.m151613g(function5, path4, path5, path6, directory, iOException);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m151631b(AbstractC26038b.m165422a(obj), (IOException) obj2);
            }
        });
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m151627b((FileVisitorBuilder) obj);
        return Unit.f175455a;
    }
}
