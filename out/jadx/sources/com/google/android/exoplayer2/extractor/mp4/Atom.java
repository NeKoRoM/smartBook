package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
abstract class Atom {

    /* JADX INFO: renamed from: a */
    public final int f75662a;

    /* JADX INFO: loaded from: classes.dex */
    static final class ContainerAtom extends Atom {

        /* JADX INFO: renamed from: b */
        public final long f75663b;

        /* JADX INFO: renamed from: c */
        public final List f75664c;

        /* JADX INFO: renamed from: d */
        public final List f75665d;

        public ContainerAtom(int i3, long j3) {
            super(i3);
            this.f75663b = j3;
            this.f75664c = new ArrayList();
            this.f75665d = new ArrayList();
        }

        /* JADX INFO: renamed from: d */
        public void m69610d(ContainerAtom containerAtom) {
            this.f75665d.add(containerAtom);
        }

        /* JADX INFO: renamed from: e */
        public void m69611e(LeafAtom leafAtom) {
            this.f75664c.add(leafAtom);
        }

        /* JADX INFO: renamed from: f */
        public ContainerAtom m69612f(int i3) {
            int size = this.f75665d.size();
            for (int i4 = 0; i4 < size; i4++) {
                ContainerAtom containerAtom = (ContainerAtom) this.f75665d.get(i4);
                if (containerAtom.f75662a == i3) {
                    return containerAtom;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: g */
        public LeafAtom m69613g(int i3) {
            int size = this.f75664c.size();
            for (int i4 = 0; i4 < size; i4++) {
                LeafAtom leafAtom = (LeafAtom) this.f75664c.get(i4);
                if (leafAtom.f75662a == i3) {
                    return leafAtom;
                }
            }
            return null;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.Atom
        public String toString() {
            return Atom.m69607a(this.f75662a) + " leaves: " + Arrays.toString(this.f75664c.toArray()) + " containers: " + Arrays.toString(this.f75665d.toArray());
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class LeafAtom extends Atom {

        /* JADX INFO: renamed from: b */
        public final ParsableByteArray f75666b;

        public LeafAtom(int i3, ParsableByteArray parsableByteArray) {
            super(i3);
            this.f75666b = parsableByteArray;
        }
    }

    public Atom(int i3) {
        this.f75662a = i3;
    }

    /* JADX INFO: renamed from: a */
    public static String m69607a(int i3) {
        return "" + ((char) ((i3 >> 24) & 255)) + ((char) ((i3 >> 16) & 255)) + ((char) ((i3 >> 8) & 255)) + ((char) (i3 & 255));
    }

    /* JADX INFO: renamed from: b */
    public static int m69608b(int i3) {
        return i3 & 16777215;
    }

    /* JADX INFO: renamed from: c */
    public static int m69609c(int i3) {
        return (i3 >> 24) & 255;
    }

    public String toString() {
        return m69607a(this.f75662a);
    }
}
