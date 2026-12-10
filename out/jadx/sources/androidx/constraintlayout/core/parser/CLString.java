package androidx.constraintlayout.core.parser;

/* JADX INFO: loaded from: classes11.dex */
public class CLString extends CLElement {
    public CLString(char[] cArr) {
        super(cArr);
    }

    /* JADX INFO: renamed from: y */
    public static CLElement m24803y(char[] cArr) {
        return new CLString(cArr);
    }

    /* JADX INFO: renamed from: z */
    public static CLString m24804z(String str) {
        CLString cLString = new CLString(str.toCharArray());
        cLString.m24787w(0L);
        cLString.m24785u(str.length() - 1);
        return cLString;
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof CLString) && m24775d().equals(((CLString) obj).m24775d())) {
            return true;
        }
        return super.equals(obj);
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public int hashCode() {
        return super.hashCode();
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    /* JADX INFO: renamed from: x */
    protected String mo24750x() {
        return "'" + m24775d() + "'";
    }
}
