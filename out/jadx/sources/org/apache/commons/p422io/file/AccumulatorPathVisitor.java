package org.apache.commons.p422io.file;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes14.dex */
public class AccumulatorPathVisitor extends CountingPathVisitor {

    /* JADX INFO: renamed from: h */
    private final List f184714h;

    /* JADX INFO: renamed from: i */
    private final List f184715i;

    /* JADX INFO: renamed from: m */
    private void m162344m(List list, Path path) {
        list.add(path.normalize());
    }

    @Override // org.apache.commons.p422io.file.CountingPathVisitor
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj) || !(obj instanceof AccumulatorPathVisitor)) {
            return false;
        }
        AccumulatorPathVisitor accumulatorPathVisitor = (AccumulatorPathVisitor) obj;
        return Objects.equals(this.f184714h, accumulatorPathVisitor.f184714h) && Objects.equals(this.f184715i, accumulatorPathVisitor.f184715i);
    }

    @Override // org.apache.commons.p422io.file.CountingPathVisitor
    public int hashCode() {
        return (super.hashCode() * 31) + Objects.hash(this.f184714h, this.f184715i);
    }

    @Override // org.apache.commons.p422io.file.CountingPathVisitor
    /* JADX INFO: renamed from: i */
    protected void mo162345i(Path path, IOException iOException) {
        super.mo162345i(path, iOException);
        m162344m(this.f184714h, path);
    }

    @Override // org.apache.commons.p422io.file.CountingPathVisitor
    /* JADX INFO: renamed from: j */
    protected void mo162346j(Path path, BasicFileAttributes basicFileAttributes) {
        super.mo162346j(path, basicFileAttributes);
        m162344m(this.f184715i, path);
    }
}
