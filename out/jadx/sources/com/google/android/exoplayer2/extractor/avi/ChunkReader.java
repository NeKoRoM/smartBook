package com.google.android.exoplayer2.extractor.avi;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
final class ChunkReader {

    /* JADX INFO: renamed from: a */
    protected final TrackOutput f75405a;

    /* JADX INFO: renamed from: b */
    private final int f75406b;

    /* JADX INFO: renamed from: c */
    private final int f75407c;

    /* JADX INFO: renamed from: d */
    private final long f75408d;

    /* JADX INFO: renamed from: e */
    private final int f75409e;

    /* JADX INFO: renamed from: f */
    private int f75410f;

    /* JADX INFO: renamed from: g */
    private int f75411g;

    /* JADX INFO: renamed from: h */
    private int f75412h;

    /* JADX INFO: renamed from: i */
    private int f75413i;

    /* JADX INFO: renamed from: j */
    private int f75414j;

    /* JADX INFO: renamed from: k */
    private long[] f75415k;

    /* JADX INFO: renamed from: l */
    private int[] f75416l;

    public ChunkReader(int i3, int i4, long j3, int i5, TrackOutput trackOutput) {
        boolean z2 = true;
        if (i4 != 1 && i4 != 2) {
            z2 = false;
        }
        Assertions.m73582a(z2);
        this.f75408d = j3;
        this.f75409e = i5;
        this.f75405a = trackOutput;
        this.f75406b = m69433d(i3, i4 == 2 ? 1667497984 : 1651965952);
        this.f75407c = i4 == 2 ? m69433d(i3, 1650720768) : -1;
        this.f75415k = new long[512];
        this.f75416l = new int[512];
    }

    /* JADX INFO: renamed from: d */
    private static int m69433d(int i3, int i4) {
        return (((i3 % 10) + 48) << 8) | ((i3 / 10) + 48) | i4;
    }

    /* JADX INFO: renamed from: e */
    private long m69434e(int i3) {
        return (this.f75408d * ((long) i3)) / ((long) this.f75409e);
    }

    /* JADX INFO: renamed from: h */
    private SeekPoint m69435h(int i3) {
        return new SeekPoint(((long) this.f75416l[i3]) * m69440g(), this.f75415k[i3]);
    }

    /* JADX INFO: renamed from: a */
    public void m69436a() {
        this.f75412h++;
    }

    /* JADX INFO: renamed from: b */
    public void m69437b(long j3) {
        if (this.f75414j == this.f75416l.length) {
            long[] jArr = this.f75415k;
            this.f75415k = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
            int[] iArr = this.f75416l;
            this.f75416l = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
        }
        long[] jArr2 = this.f75415k;
        int i3 = this.f75414j;
        jArr2[i3] = j3;
        this.f75416l[i3] = this.f75413i;
        this.f75414j = i3 + 1;
    }

    /* JADX INFO: renamed from: c */
    public void m69438c() {
        this.f75415k = Arrays.copyOf(this.f75415k, this.f75414j);
        this.f75416l = Arrays.copyOf(this.f75416l, this.f75414j);
    }

    /* JADX INFO: renamed from: f */
    public long m69439f() {
        return m69434e(this.f75412h);
    }

    /* JADX INFO: renamed from: g */
    public long m69440g() {
        return m69434e(1);
    }

    /* JADX INFO: renamed from: i */
    public SeekMap.SeekPoints m69441i(long j3) {
        int iM69440g = (int) (j3 / m69440g());
        int iM74030h = Util.m74030h(this.f75416l, iM69440g, true, true);
        if (this.f75416l[iM74030h] == iM69440g) {
            return new SeekMap.SeekPoints(m69435h(iM74030h));
        }
        SeekPoint seekPointM69435h = m69435h(iM74030h);
        int i3 = iM74030h + 1;
        return i3 < this.f75415k.length ? new SeekMap.SeekPoints(seekPointM69435h, m69435h(i3)) : new SeekMap.SeekPoints(seekPointM69435h);
    }

    /* JADX INFO: renamed from: j */
    public boolean m69442j(int i3) {
        return this.f75406b == i3 || this.f75407c == i3;
    }

    /* JADX INFO: renamed from: k */
    public void m69443k() {
        this.f75413i++;
    }

    /* JADX INFO: renamed from: l */
    public boolean m69444l() {
        return Arrays.binarySearch(this.f75416l, this.f75412h) >= 0;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: m */
    public boolean m69445m(ExtractorInput extractorInput) {
        int i3 = this.f75411g;
        int iMo69330b = i3 - this.f75405a.mo69330b(extractorInput, i3, false);
        this.f75411g = iMo69330b;
        boolean z2 = iMo69330b == 0;
        if (z2) {
            if (this.f75410f > 0) {
                this.f75405a.mo69333e(m69439f(), m69444l() ? 1 : 0, this.f75410f, 0, null);
            }
            m69436a();
        }
        return z2;
    }

    /* JADX INFO: renamed from: n */
    public void m69446n(int i3) {
        this.f75410f = i3;
        this.f75411g = i3;
    }

    /* JADX INFO: renamed from: o */
    public void m69447o(long j3) {
        if (this.f75414j == 0) {
            this.f75412h = 0;
        } else {
            this.f75412h = this.f75416l[Util.m74033i(this.f75415k, j3, true, true)];
        }
    }
}
