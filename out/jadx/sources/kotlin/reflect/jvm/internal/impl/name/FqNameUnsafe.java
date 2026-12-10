package kotlin.reflect.jvm.internal.impl.name;

import com.json.C14128u3;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final class FqNameUnsafe {

    /* JADX INFO: renamed from: e */
    private static final Name f178758e = Name.m155665j("<root>");

    /* JADX INFO: renamed from: f */
    private static final Pattern f178759f = Pattern.compile("\\.");

    /* JADX INFO: renamed from: g */
    private static final Function1 f178760g = new Function1<String, Name>() { // from class: kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe.1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Name invoke(String str) {
            return Name.m155662e(str);
        }
    };

    /* JADX INFO: renamed from: a */
    private final String f178761a;

    /* JADX INFO: renamed from: b */
    private transient FqName f178762b;

    /* JADX INFO: renamed from: c */
    private transient FqNameUnsafe f178763c;

    /* JADX INFO: renamed from: d */
    private transient Name f178764d;

    public FqNameUnsafe(String str) {
        if (str == null) {
            m155640a(2);
        }
        this.f178761a = str;
    }

    FqNameUnsafe(String str, FqName fqName) {
        if (str == null) {
            m155640a(0);
        }
        if (fqName == null) {
            m155640a(1);
        }
        this.f178761a = str;
        this.f178762b = fqName;
    }

    private FqNameUnsafe(String str, FqNameUnsafe fqNameUnsafe, Name name) {
        if (str == null) {
            m155640a(3);
        }
        this.f178761a = str;
        this.f178763c = fqNameUnsafe;
        this.f178764d = name;
    }

    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m155640a(int i3) {
        String str;
        int i4;
        switch (i3) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 9:
            case 15:
            case 16:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i3) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
                i4 = 2;
                break;
            case 9:
            case 15:
            case 16:
            default:
                i4 = 3;
                break;
        }
        Object[] objArr = new Object[i4];
        if (i3 != 1) {
            switch (i3) {
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 17:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
                    break;
                case 9:
                    objArr[0] = "name";
                    break;
                case 15:
                    objArr[0] = C14128u3.f103866i;
                    break;
                case 16:
                    objArr[0] = "shortName";
                    break;
                default:
                    objArr[0] = "fqName";
                    break;
            }
        } else {
            objArr[0] = "safe";
        }
        switch (i3) {
            case 4:
                objArr[1] = "asString";
                break;
            case 5:
            case 6:
                objArr[1] = "toSafe";
                break;
            case 7:
            case 8:
                objArr[1] = "parent";
                break;
            case 9:
            case 15:
            case 16:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
                break;
            case 10:
            case 11:
                objArr[1] = "shortName";
                break;
            case 12:
            case 13:
                objArr[1] = "shortNameOrSpecial";
                break;
            case 14:
                objArr[1] = "pathSegments";
                break;
            case 17:
                objArr[1] = "toString";
                break;
        }
        switch (i3) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
                break;
            case 9:
                objArr[2] = "child";
                break;
            case 15:
                objArr[2] = "startsWith";
                break;
            case 16:
                objArr[2] = "topLevel";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i3) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
                throw new IllegalStateException(str2);
            case 9:
            case 15:
            case 16:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m155641d() {
        int iLastIndexOf = this.f178761a.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            this.f178764d = Name.m155662e(this.f178761a.substring(iLastIndexOf + 1));
            this.f178763c = new FqNameUnsafe(this.f178761a.substring(0, iLastIndexOf));
        } else {
            this.f178764d = Name.m155662e(this.f178761a);
            this.f178763c = FqName.f178755c.m155639j();
        }
    }

    /* JADX INFO: renamed from: m */
    public static FqNameUnsafe m155642m(Name name) {
        if (name == null) {
            m155640a(16);
        }
        return new FqNameUnsafe(name.m155666b(), FqName.f178755c.m155639j(), name);
    }

    /* JADX INFO: renamed from: b */
    public String m155643b() {
        String str = this.f178761a;
        if (str == null) {
            m155640a(4);
        }
        return str;
    }

    /* JADX INFO: renamed from: c */
    public FqNameUnsafe m155644c(Name name) {
        String strM155666b;
        if (name == null) {
            m155640a(9);
        }
        if (m155645e()) {
            strM155666b = name.m155666b();
        } else {
            strM155666b = this.f178761a + "." + name.m155666b();
        }
        return new FqNameUnsafe(strM155666b, this, name);
    }

    /* JADX INFO: renamed from: e */
    public boolean m155645e() {
        return this.f178761a.isEmpty();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FqNameUnsafe) && this.f178761a.equals(((FqNameUnsafe) obj).f178761a);
    }

    /* JADX INFO: renamed from: f */
    public boolean m155646f() {
        return this.f178762b != null || m155643b().indexOf(60) < 0;
    }

    /* JADX INFO: renamed from: g */
    public FqNameUnsafe m155647g() {
        FqNameUnsafe fqNameUnsafe = this.f178763c;
        if (fqNameUnsafe != null) {
            if (fqNameUnsafe == null) {
                m155640a(7);
            }
            return fqNameUnsafe;
        }
        if (m155645e()) {
            throw new IllegalStateException("root");
        }
        m155641d();
        FqNameUnsafe fqNameUnsafe2 = this.f178763c;
        if (fqNameUnsafe2 == null) {
            m155640a(8);
        }
        return fqNameUnsafe2;
    }

    /* JADX INFO: renamed from: h */
    public List m155648h() {
        List listEmptyList = m155645e() ? Collections.emptyList() : ArraysKt.m150959X0(f178759f.split(this.f178761a), f178760g);
        if (listEmptyList == null) {
            m155640a(14);
        }
        return listEmptyList;
    }

    public int hashCode() {
        return this.f178761a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public Name m155649i() {
        Name name = this.f178764d;
        if (name != null) {
            if (name == null) {
                m155640a(10);
            }
            return name;
        }
        if (m155645e()) {
            throw new IllegalStateException("root");
        }
        m155641d();
        Name name2 = this.f178764d;
        if (name2 == null) {
            m155640a(11);
        }
        return name2;
    }

    /* JADX INFO: renamed from: j */
    public Name m155650j() {
        if (m155645e()) {
            Name name = f178758e;
            if (name == null) {
                m155640a(12);
            }
            return name;
        }
        Name nameM155649i = m155649i();
        if (nameM155649i == null) {
            m155640a(13);
        }
        return nameM155649i;
    }

    /* JADX INFO: renamed from: k */
    public boolean m155651k(Name name) {
        if (name == null) {
            m155640a(15);
        }
        if (m155645e()) {
            return false;
        }
        int iIndexOf = this.f178761a.indexOf(46);
        String strM155666b = name.m155666b();
        String str = this.f178761a;
        if (iIndexOf == -1) {
            iIndexOf = Math.max(str.length(), strM155666b.length());
        }
        return str.regionMatches(0, strM155666b, 0, iIndexOf);
    }

    /* JADX INFO: renamed from: l */
    public FqName m155652l() {
        FqName fqName = this.f178762b;
        if (fqName != null) {
            if (fqName == null) {
                m155640a(5);
            }
            return fqName;
        }
        FqName fqName2 = new FqName(this);
        this.f178762b = fqName2;
        return fqName2;
    }

    public String toString() {
        String strM155666b = m155645e() ? f178758e.m155666b() : this.f178761a;
        if (strM155666b == null) {
            m155640a(17);
        }
        return strM155666b;
    }
}
