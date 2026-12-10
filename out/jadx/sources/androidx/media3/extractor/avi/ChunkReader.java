package androidx.media3.extractor.avi;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;
import androidx.media3.extractor.TrackOutput;
import java.util.Arrays;

/* JADX INFO: loaded from: classes11.dex */
final class ChunkReader {

    /* JADX INFO: renamed from: a */
    protected final TrackOutput f44183a;

    /* JADX INFO: renamed from: b */
    private final int f44184b;

    /* JADX INFO: renamed from: c */
    private final int f44185c;

    /* JADX INFO: renamed from: d */
    private final long f44186d;

    /* JADX INFO: renamed from: e */
    private final int f44187e;

    /* JADX INFO: renamed from: f */
    private int f44188f;

    /* JADX INFO: renamed from: g */
    private int f44189g;

    /* JADX INFO: renamed from: h */
    private int f44190h;

    /* JADX INFO: renamed from: i */
    private int f44191i;

    /* JADX INFO: renamed from: j */
    private int f44192j;

    /* JADX INFO: renamed from: k */
    private long[] f44193k;

    /* JADX INFO: renamed from: l */
    private int[] f44194l;

    public ChunkReader(int i3, int i4, long j3, int i5, TrackOutput trackOutput) {
        boolean z2 = true;
        if (i4 != 1 && i4 != 2) {
            z2 = false;
        }
        Assertions.m32640a(z2);
        this.f44186d = j3;
        this.f44187e = i5;
        this.f44183a = trackOutput;
        this.f44184b = m37382d(i3, i4 == 2 ? 1667497984 : 1651965952);
        this.f44185c = i4 == 2 ? m37382d(i3, 1650720768) : -1;
        this.f44193k = new long[512];
        this.f44194l = new int[512];
    }

    /* JADX INFO: renamed from: d */
    private static int m37382d(int i3, int i4) {
        return (((i3 % 10) + 48) << 8) | ((i3 / 10) + 48) | i4;
    }

    /* JADX INFO: renamed from: e */
    private long m37383e(int i3) {
        return (this.f44186d * ((long) i3)) / ((long) this.f44187e);
    }

    /* JADX INFO: renamed from: h */
    private SeekPoint m37384h(int i3) {
        return new SeekPoint(((long) this.f44194l[i3]) * m37389g(), this.f44193k[i3]);
    }

    /* JADX INFO: renamed from: a */
    public void m37385a() {
        this.f44190h++;
    }

    /* JADX INFO: renamed from: b */
    public void m37386b(long j3) {
        if (this.f44192j == this.f44194l.length) {
            long[] jArr = this.f44193k;
            this.f44193k = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
            int[] iArr = this.f44194l;
            this.f44194l = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
        }
        long[] jArr2 = this.f44193k;
        int i3 = this.f44192j;
        jArr2[i3] = j3;
        this.f44194l[i3] = this.f44191i;
        this.f44192j = i3 + 1;
    }

    /* JADX INFO: renamed from: c */
    public void m37387c() {
        this.f44193k = Arrays.copyOf(this.f44193k, this.f44192j);
        this.f44194l = Arrays.copyOf(this.f44194l, this.f44192j);
    }

    /* JADX INFO: renamed from: f */
    public long m37388f() {
        return m37383e(this.f44190h);
    }

    /* JADX INFO: renamed from: g */
    public long m37389g() {
        return m37383e(1);
    }

    /* JADX INFO: renamed from: i */
    public SeekMap.SeekPoints m37390i(long j3) {
        int iM37389g = (int) (j3 / m37389g());
        int iM32993g = Util.m32993g(this.f44194l, iM37389g, true, true);
        if (this.f44194l[iM32993g] == iM37389g) {
            return new SeekMap.SeekPoints(m37384h(iM32993g));
        }
        SeekPoint seekPointM37384h = m37384h(iM32993g);
        int i3 = iM32993g + 1;
        return i3 < this.f44193k.length ? new SeekMap.SeekPoints(seekPointM37384h, m37384h(i3)) : new SeekMap.SeekPoints(seekPointM37384h);
    }

    /* JADX INFO: renamed from: j */
    public boolean m37391j(int i3) {
        return this.f44184b == i3 || this.f44185c == i3;
    }

    /* JADX INFO: renamed from: k */
    public void m37392k() {
        this.f44191i++;
    }

    /* JADX INFO: renamed from: l */
    public boolean m37393l() {
        return Arrays.binarySearch(this.f44194l, this.f44190h) >= 0;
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
    public boolean m37394m(ExtractorInput extractorInput) {
        int i3 = this.f44189g;
        int iMo35224e = i3 - this.f44183a.mo35224e(extractorInput, i3, false);
        this.f44189g = iMo35224e;
        boolean z2 = iMo35224e == 0;
        if (z2) {
            if (this.f44188f > 0) {
                this.f44183a.mo35225f(m37388f(), m37393l() ? 1 : 0, this.f44188f, 0, null);
            }
            m37385a();
        }
        return z2;
    }

    /* JADX INFO: renamed from: n */
    public void m37395n(int i3) {
        this.f44188f = i3;
        this.f44189g = i3;
    }

    /* JADX INFO: renamed from: o */
    public void m37396o(long j3) {
        if (this.f44192j == 0) {
            this.f44190h = 0;
        } else {
            this.f44190h = this.f44194l[Util.m32996h(this.f44193k, j3, true, true)];
        }
    }
}
