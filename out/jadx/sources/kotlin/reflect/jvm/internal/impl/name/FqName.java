package kotlin.reflect.jvm.internal.impl.name;

import com.json.C14128u3;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public final class FqName {

    /* JADX INFO: renamed from: c */
    public static final FqName f178755c = new FqName("");

    /* JADX INFO: renamed from: a */
    private final FqNameUnsafe f178756a;

    /* JADX INFO: renamed from: b */
    private transient FqName f178757b;

    public FqName(String str) {
        if (str == null) {
            m155629a(1);
        }
        this.f178756a = new FqNameUnsafe(str, this);
    }

    public FqName(FqNameUnsafe fqNameUnsafe) {
        if (fqNameUnsafe == null) {
            m155629a(2);
        }
        this.f178756a = fqNameUnsafe;
    }

    private FqName(FqNameUnsafe fqNameUnsafe, FqName fqName) {
        if (fqNameUnsafe == null) {
            m155629a(3);
        }
        this.f178756a = fqNameUnsafe;
        this.f178757b = fqName;
    }

    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m155629a(int i3) {
        String str;
        int i4;
        switch (i3) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 8:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i3) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                i4 = 2;
                break;
            case 8:
            default:
                i4 = 3;
                break;
        }
        Object[] objArr = new Object[i4];
        switch (i3) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "fqName";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/name/FqName";
                break;
            case 8:
                objArr[0] = "name";
                break;
            case 12:
                objArr[0] = C14128u3.f103866i;
                break;
            case 13:
                objArr[0] = "shortName";
                break;
            default:
                objArr[0] = "names";
                break;
        }
        switch (i3) {
            case 4:
                objArr[1] = "asString";
                break;
            case 5:
                objArr[1] = "toUnsafe";
                break;
            case 6:
            case 7:
                objArr[1] = "parent";
                break;
            case 8:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/name/FqName";
                break;
            case 9:
                objArr[1] = "shortName";
                break;
            case 10:
                objArr[1] = "shortNameOrSpecial";
                break;
            case 11:
                objArr[1] = "pathSegments";
                break;
        }
        switch (i3) {
            case 1:
            case 2:
            case 3:
                objArr[2] = "<init>";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                break;
            case 8:
                objArr[2] = "child";
                break;
            case 12:
                objArr[2] = "startsWith";
                break;
            case 13:
                objArr[2] = "topLevel";
                break;
            default:
                objArr[2] = "fromSegments";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i3) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                throw new IllegalStateException(str2);
            case 8:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    /* JADX INFO: renamed from: k */
    public static FqName m155630k(Name name) {
        if (name == null) {
            m155629a(13);
        }
        return new FqName(FqNameUnsafe.m155642m(name));
    }

    /* JADX INFO: renamed from: b */
    public String m155631b() {
        String strM155643b = this.f178756a.m155643b();
        if (strM155643b == null) {
            m155629a(4);
        }
        return strM155643b;
    }

    /* JADX INFO: renamed from: c */
    public FqName m155632c(Name name) {
        if (name == null) {
            m155629a(8);
        }
        return new FqName(this.f178756a.m155644c(name), this);
    }

    /* JADX INFO: renamed from: d */
    public boolean m155633d() {
        return this.f178756a.m155645e();
    }

    /* JADX INFO: renamed from: e */
    public FqName m155634e() {
        FqName fqName = this.f178757b;
        if (fqName != null) {
            if (fqName == null) {
                m155629a(6);
            }
            return fqName;
        }
        if (m155633d()) {
            throw new IllegalStateException("root");
        }
        FqName fqName2 = new FqName(this.f178756a.m155647g());
        this.f178757b = fqName2;
        return fqName2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FqName) && this.f178756a.equals(((FqName) obj).f178756a);
    }

    /* JADX INFO: renamed from: f */
    public List m155635f() {
        List listM155648h = this.f178756a.m155648h();
        if (listM155648h == null) {
            m155629a(11);
        }
        return listM155648h;
    }

    /* JADX INFO: renamed from: g */
    public Name m155636g() {
        Name nameM155649i = this.f178756a.m155649i();
        if (nameM155649i == null) {
            m155629a(9);
        }
        return nameM155649i;
    }

    /* JADX INFO: renamed from: h */
    public Name m155637h() {
        Name nameM155650j = this.f178756a.m155650j();
        if (nameM155650j == null) {
            m155629a(10);
        }
        return nameM155650j;
    }

    public int hashCode() {
        return this.f178756a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public boolean m155638i(Name name) {
        if (name == null) {
            m155629a(12);
        }
        return this.f178756a.m155651k(name);
    }

    /* JADX INFO: renamed from: j */
    public FqNameUnsafe m155639j() {
        FqNameUnsafe fqNameUnsafe = this.f178756a;
        if (fqNameUnsafe == null) {
            m155629a(5);
        }
        return fqNameUnsafe;
    }

    public String toString() {
        return this.f178756a.toString();
    }
}
