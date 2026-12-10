package androidx.constraintlayout.core.parser;

import com.json.mediationsdk.metadata.C13781a;

/* JADX INFO: loaded from: classes2.dex */
public class CLToken extends CLElement {

    /* JADX INFO: renamed from: h */
    int f32605h;

    /* JADX INFO: renamed from: i */
    Type f32606i;

    /* JADX INFO: renamed from: j */
    char[] f32607j;

    /* JADX INFO: renamed from: k */
    char[] f32608k;

    /* JADX INFO: renamed from: l */
    char[] f32609l;

    /* JADX INFO: loaded from: classes14.dex */
    enum Type {
        UNKNOWN,
        TRUE,
        FALSE,
        NULL
    }

    public CLToken(char[] cArr) {
        super(cArr);
        this.f32605h = 0;
        this.f32606i = Type.UNKNOWN;
        this.f32607j = C13781a.f101796g.toCharArray();
        this.f32608k = "false".toCharArray();
        this.f32609l = "null".toCharArray();
    }

    /* JADX INFO: renamed from: y */
    public static CLElement m24805y(char[] cArr) {
        return new CLToken(cArr);
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    /* JADX INFO: renamed from: x */
    protected String mo24750x() {
        if (!CLParser.f32590d) {
            return m24775d();
        }
        return "<" + m24775d() + ">";
    }

    /* JADX INFO: renamed from: z */
    public boolean m24806z(char c3, long j3) {
        int iOrdinal = this.f32606i.ordinal();
        boolean z2 = false;
        if (iOrdinal == 0) {
            char[] cArr = this.f32607j;
            int i3 = this.f32605h;
            if (cArr[i3] == c3) {
                this.f32606i = Type.TRUE;
            } else if (this.f32608k[i3] == c3) {
                this.f32606i = Type.FALSE;
            } else if (this.f32609l[i3] == c3) {
                this.f32606i = Type.NULL;
            }
            z2 = true;
        } else if (iOrdinal == 1) {
            char[] cArr2 = this.f32607j;
            int i4 = this.f32605h;
            z2 = cArr2[i4] == c3;
            if (z2 && i4 + 1 == cArr2.length) {
                m24785u(j3);
            }
        } else if (iOrdinal == 2) {
            char[] cArr3 = this.f32608k;
            int i5 = this.f32605h;
            z2 = cArr3[i5] == c3;
            if (z2 && i5 + 1 == cArr3.length) {
                m24785u(j3);
            }
        } else if (iOrdinal == 3) {
            char[] cArr4 = this.f32609l;
            int i6 = this.f32605h;
            z2 = cArr4[i6] == c3;
            if (z2 && i6 + 1 == cArr4.length) {
                m24785u(j3);
            }
        }
        this.f32605h++;
        return z2;
    }
}
