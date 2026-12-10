package org.apache.commons.p422io.file;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import kotlin.p400io.path.AbstractC24842n;
import org.apache.commons.p422io.function.IOBiFunction;
import p431r.AbstractC26038b;

/* JADX INFO: loaded from: classes10.dex */
public abstract class SimplePathVisitor extends SimpleFileVisitor<Path> implements PathVisitor {

    /* JADX INFO: renamed from: b */
    private final IOBiFunction f184748b = new IOBiFunction() { // from class: org.apache.commons.io.file.z
        @Override // org.apache.commons.p422io.function.IOBiFunction
        public final Object apply(Object obj, Object obj2) {
            return this.f184756a.m162405b((Path) obj, (IOException) obj2);
        }
    };

    protected SimplePathVisitor() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ FileVisitResult m162405b(Object obj, IOException iOException) {
        return super.visitFileFailed(obj, iOException);
    }

    /* JADX INFO: renamed from: c */
    public FileVisitResult m162406c(Path path, IOException iOException) {
        return AbstractC24842n.m151662a(this.f184748b.apply(path, iOException));
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult visitFileFailed(Path path, IOException iOException) {
        return m162406c(AbstractC26038b.m165422a(path), iOException);
    }
}
