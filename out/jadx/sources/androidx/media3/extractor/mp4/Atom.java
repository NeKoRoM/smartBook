package androidx.media3.extractor.mp4;

import androidx.media3.common.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
abstract class Atom {

    /* JADX INFO: renamed from: a */
    public final int f44574a;

    /* JADX INFO: loaded from: classes14.dex */
    static final class ContainerAtom extends Atom {

        /* JADX INFO: renamed from: b */
        public final long f44575b;

        /* JADX INFO: renamed from: c */
        public final List f44576c;

        /* JADX INFO: renamed from: d */
        public final List f44577d;

        public ContainerAtom(int i3, long j3) {
            super(i3);
            this.f44575b = j3;
            this.f44576c = new ArrayList();
            this.f44577d = new ArrayList();
        }

        /* JADX INFO: renamed from: d */
        public void m37675d(ContainerAtom containerAtom) {
            this.f44577d.add(containerAtom);
        }

        /* JADX INFO: renamed from: e */
        public void m37676e(LeafAtom leafAtom) {
            this.f44576c.add(leafAtom);
        }

        /* JADX INFO: renamed from: f */
        public ContainerAtom m37677f(int i3) {
            int size = this.f44577d.size();
            for (int i4 = 0; i4 < size; i4++) {
                ContainerAtom containerAtom = (ContainerAtom) this.f44577d.get(i4);
                if (containerAtom.f44574a == i3) {
                    return containerAtom;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: g */
        public LeafAtom m37678g(int i3) {
            int size = this.f44576c.size();
            for (int i4 = 0; i4 < size; i4++) {
                LeafAtom leafAtom = (LeafAtom) this.f44576c.get(i4);
                if (leafAtom.f44574a == i3) {
                    return leafAtom;
                }
            }
            return null;
        }

        @Override // androidx.media3.extractor.mp4.Atom
        public String toString() {
            return Atom.m37672a(this.f44574a) + " leaves: " + Arrays.toString(this.f44576c.toArray()) + " containers: " + Arrays.toString(this.f44577d.toArray());
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class LeafAtom extends Atom {

        /* JADX INFO: renamed from: b */
        public final ParsableByteArray f44578b;

        public LeafAtom(int i3, ParsableByteArray parsableByteArray) {
            super(i3);
            this.f44578b = parsableByteArray;
        }
    }

    public Atom(int i3) {
        this.f44574a = i3;
    }

    /* JADX INFO: renamed from: a */
    public static String m37672a(int i3) {
        return "" + ((char) ((i3 >> 24) & 255)) + ((char) ((i3 >> 16) & 255)) + ((char) ((i3 >> 8) & 255)) + ((char) (i3 & 255));
    }

    /* JADX INFO: renamed from: b */
    public static int m37673b(int i3) {
        return i3 & 16777215;
    }

    /* JADX INFO: renamed from: c */
    public static int m37674c(int i3) {
        return (i3 >> 24) & 255;
    }

    public String toString() {
        return m37672a(this.f44574a);
    }
}
