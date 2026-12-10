package androidx.constraintlayout.core.parser;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes8.dex */
public class CLElement implements Cloneable {

    /* JADX INFO: renamed from: b */
    private final char[] f32581b;

    /* JADX INFO: renamed from: c */
    protected long f32582c = -1;

    /* JADX INFO: renamed from: d */
    protected long f32583d = Long.MAX_VALUE;

    /* JADX INFO: renamed from: f */
    protected CLContainer f32584f;

    /* JADX INFO: renamed from: g */
    private int f32585g;

    public CLElement(char[] cArr) {
        this.f32581b = cArr;
    }

    @Override // 
    /* JADX INFO: renamed from: b */
    public CLElement clone() {
        try {
            return (CLElement) super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: d */
    public String m24775d() {
        String str = new String(this.f32581b);
        if (str.length() < 1) {
            return "";
        }
        long j3 = this.f32583d;
        if (j3 != Long.MAX_VALUE) {
            long j4 = this.f32582c;
            if (j3 >= j4) {
                return str.substring((int) j4, ((int) j3) + 1);
            }
        }
        long j5 = this.f32582c;
        return str.substring((int) j5, ((int) j5) + 1);
    }

    /* JADX INFO: renamed from: e */
    public CLElement m24776e() {
        return this.f32584f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CLElement)) {
            return false;
        }
        CLElement cLElement = (CLElement) obj;
        if (this.f32582c == cLElement.f32582c && this.f32583d == cLElement.f32583d && this.f32585g == cLElement.f32585g && Arrays.equals(this.f32581b, cLElement.f32581b)) {
            return Objects.equals(this.f32584f, cLElement.f32584f);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    protected String m24777f() {
        if (!CLParser.f32590d) {
            return "";
        }
        return m24781n() + " -> ";
    }

    /* JADX INFO: renamed from: h */
    public float mo24778h() {
        if (this instanceof CLNumber) {
            return ((CLNumber) this).mo24778h();
        }
        return Float.NaN;
    }

    public int hashCode() {
        int iHashCode = Arrays.hashCode(this.f32581b) * 31;
        long j3 = this.f32582c;
        int i3 = (iHashCode + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.f32583d;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        CLContainer cLContainer = this.f32584f;
        return ((i4 + (cLContainer != null ? cLContainer.hashCode() : 0)) * 31) + this.f32585g;
    }

    /* JADX INFO: renamed from: l */
    public int mo24779l() {
        if (this instanceof CLNumber) {
            return ((CLNumber) this).mo24779l();
        }
        return 0;
    }

    /* JADX INFO: renamed from: m */
    public int m24780m() {
        return this.f32585g;
    }

    /* JADX INFO: renamed from: n */
    protected String m24781n() {
        String string = getClass().toString();
        return string.substring(string.lastIndexOf(46) + 1);
    }

    /* JADX INFO: renamed from: o */
    public boolean m24782o() {
        char[] cArr = this.f32581b;
        return cArr != null && cArr.length >= 1;
    }

    /* JADX INFO: renamed from: p */
    public boolean m24783p() {
        return this.f32583d != Long.MAX_VALUE;
    }

    /* JADX INFO: renamed from: s */
    public void m24784s(CLContainer cLContainer) {
        this.f32584f = cLContainer;
    }

    public String toString() {
        long j3 = this.f32582c;
        long j4 = this.f32583d;
        if (j3 > j4 || j4 == Long.MAX_VALUE) {
            return getClass() + " (INVALID, " + this.f32582c + "-" + this.f32583d + ")";
        }
        return m24781n() + " (" + this.f32582c + " : " + this.f32583d + ") <<" + new String(this.f32581b).substring((int) this.f32582c, ((int) this.f32583d) + 1) + ">>";
    }

    /* JADX INFO: renamed from: u */
    public void m24785u(long j3) {
        if (this.f32583d != Long.MAX_VALUE) {
            return;
        }
        this.f32583d = j3;
        if (CLParser.f32590d) {
            System.out.println("closing " + hashCode() + " -> " + this);
        }
        CLContainer cLContainer = this.f32584f;
        if (cLContainer != null) {
            cLContainer.m24773y(this);
        }
    }

    /* JADX INFO: renamed from: v */
    public void m24786v(int i3) {
        this.f32585g = i3;
    }

    /* JADX INFO: renamed from: w */
    public void m24787w(long j3) {
        this.f32582c = j3;
    }

    /* JADX INFO: renamed from: x */
    protected String mo24750x() {
        return "";
    }
}
