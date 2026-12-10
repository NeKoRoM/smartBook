package androidx.constraintlayout.core.parser;

import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public class CLObject extends CLContainer implements Iterable<CLKey> {

    /* JADX INFO: loaded from: classes14.dex */
    private static class CLObjectIterator implements Iterator<CLKey> {

        /* JADX INFO: renamed from: b */
        CLObject f32588b;

        /* JADX INFO: renamed from: c */
        int f32589c = 0;

        CLObjectIterator(CLObject cLObject) {
            this.f32588b = cLObject;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CLKey next() {
            CLKey cLKey = (CLKey) this.f32588b.f32580h.get(this.f32589c);
            this.f32589c++;
            return cLKey;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f32589c < this.f32588b.size();
        }
    }

    public CLObject(char[] cArr) {
        super(cArr);
    }

    /* JADX INFO: renamed from: a0 */
    public static CLObject m24794a0(char[] cArr) {
        return new CLObject(cArr);
    }

    @Override // androidx.constraintlayout.core.parser.CLContainer
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public CLObject mo24772b() {
        return (CLObject) super.mo24772b();
    }

    @Override // java.lang.Iterable
    public Iterator<CLKey> iterator() {
        return new CLObjectIterator(this);
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    /* JADX INFO: renamed from: x */
    public String mo24750x() {
        StringBuilder sb = new StringBuilder(m24777f() + "{ ");
        boolean z2 = true;
        for (CLElement cLElement : this.f32580h) {
            if (z2) {
                z2 = false;
            } else {
                sb.append(", ");
            }
            sb.append(cLElement.mo24750x());
        }
        sb.append(" }");
        return sb.toString();
    }
}
