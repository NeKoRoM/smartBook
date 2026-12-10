package kotlin.reflect.jvm.internal.impl.name;

import com.json.C14128u3;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class ClassId {

    /* JADX INFO: renamed from: a */
    private final FqName f178752a;

    /* JADX INFO: renamed from: b */
    private final FqName f178753b;

    /* JADX INFO: renamed from: c */
    private final boolean f178754c;

    public ClassId(FqName fqName, FqName fqName2, boolean z2) {
        if (fqName == null) {
            m155616a(1);
        }
        if (fqName2 == null) {
            m155616a(2);
        }
        this.f178752a = fqName;
        this.f178753b = fqName2;
        this.f178754c = z2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ClassId(FqName fqName, Name name) {
        this(fqName, FqName.m155630k(name), false);
        if (fqName == null) {
            m155616a(3);
        }
        if (name == null) {
            m155616a(4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0023  */
    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m155616a(int i3) {
        String str;
        int i4;
        if (i3 != 5 && i3 != 6 && i3 != 7 && i3 != 9) {
            switch (i3) {
                case 13:
                case 14:
                case 15:
                case 16:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i3 != 5 && i3 != 6 && i3 != 7 && i3 != 9) {
            switch (i3) {
                case 13:
                case 14:
                case 15:
                case 16:
                    i4 = 2;
                    break;
                default:
                    i4 = 3;
                    break;
            }
        } else {
            i4 = 2;
        }
        Object[] objArr = new Object[i4];
        switch (i3) {
            case 1:
            case 3:
                objArr[0] = "packageFqName";
                break;
            case 2:
                objArr[0] = "relativeClassName";
                break;
            case 4:
                objArr[0] = "topLevelName";
                break;
            case 5:
            case 6:
            case 7:
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/name/ClassId";
                break;
            case 8:
                objArr[0] = "name";
                break;
            case 10:
                objArr[0] = C14128u3.f103866i;
                break;
            case 11:
            case 12:
                objArr[0] = "string";
                break;
            default:
                objArr[0] = "topLevelFqName";
                break;
        }
        if (i3 == 5) {
            objArr[1] = "getPackageFqName";
        } else if (i3 == 6) {
            objArr[1] = "getRelativeClassName";
        } else if (i3 == 7) {
            objArr[1] = "getShortClassName";
        } else if (i3 != 9) {
            switch (i3) {
                case 13:
                case 14:
                    objArr[1] = "asString";
                    break;
                case 15:
                case 16:
                    objArr[1] = "asFqNameString";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/name/ClassId";
                    break;
            }
        } else {
            objArr[1] = "asSingleFqName";
        }
        switch (i3) {
            case 1:
            case 2:
            case 3:
            case 4:
                objArr[2] = "<init>";
                break;
            case 5:
            case 6:
            case 7:
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
                break;
            case 8:
                objArr[2] = "createNestedClassId";
                break;
            case 10:
                objArr[2] = "startsWith";
                break;
            case 11:
            case 12:
                objArr[2] = "fromString";
                break;
            default:
                objArr[2] = "topLevel";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 5 && i3 != 6 && i3 != 7 && i3 != 9) {
            switch (i3) {
                case 13:
                case 14:
                case 15:
                case 16:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: e */
    public static ClassId m155617e(String str) {
        if (str == null) {
            m155616a(11);
        }
        return m155618f(str, false);
    }

    /* JADX INFO: renamed from: f */
    public static ClassId m155618f(String str, boolean z2) {
        String str2;
        if (str == null) {
            m155616a(12);
        }
        int iLastIndexOf = str.lastIndexOf(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
        if (iLastIndexOf == -1) {
            str2 = "";
        } else {
            String strReplace = str.substring(0, iLastIndexOf).replace('/', '.');
            str = str.substring(iLastIndexOf + 1);
            str2 = strReplace;
        }
        return new ClassId(new FqName(str2), new FqName(str), z2);
    }

    /* JADX INFO: renamed from: m */
    public static ClassId m155619m(FqName fqName) {
        if (fqName == null) {
            m155616a(0);
        }
        return new ClassId(fqName.m155634e(), fqName.m155636g());
    }

    /* JADX INFO: renamed from: b */
    public FqName m155620b() {
        if (this.f178752a.m155633d()) {
            FqName fqName = this.f178753b;
            if (fqName == null) {
                m155616a(9);
            }
            return fqName;
        }
        return new FqName(this.f178752a.m155631b() + "." + this.f178753b.m155631b());
    }

    /* JADX INFO: renamed from: c */
    public String m155621c() {
        if (this.f178752a.m155633d()) {
            String strM155631b = this.f178753b.m155631b();
            if (strM155631b == null) {
                m155616a(13);
            }
            return strM155631b;
        }
        String str = this.f178752a.m155631b().replace('.', '/') + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + this.f178753b.m155631b();
        if (str == null) {
            m155616a(14);
        }
        return str;
    }

    /* JADX INFO: renamed from: d */
    public ClassId m155622d(Name name) {
        if (name == null) {
            m155616a(8);
        }
        return new ClassId(m155624h(), this.f178753b.m155632c(name), this.f178754c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ClassId.class != obj.getClass()) {
            return false;
        }
        ClassId classId = (ClassId) obj;
        return this.f178752a.equals(classId.f178752a) && this.f178753b.equals(classId.f178753b) && this.f178754c == classId.f178754c;
    }

    /* JADX INFO: renamed from: g */
    public ClassId m155623g() {
        FqName fqNameM155634e = this.f178753b.m155634e();
        if (fqNameM155634e.m155633d()) {
            return null;
        }
        return new ClassId(m155624h(), fqNameM155634e, this.f178754c);
    }

    /* JADX INFO: renamed from: h */
    public FqName m155624h() {
        FqName fqName = this.f178752a;
        if (fqName == null) {
            m155616a(5);
        }
        return fqName;
    }

    public int hashCode() {
        return (((this.f178752a.hashCode() * 31) + this.f178753b.hashCode()) * 31) + Boolean.valueOf(this.f178754c).hashCode();
    }

    /* JADX INFO: renamed from: i */
    public FqName m155625i() {
        FqName fqName = this.f178753b;
        if (fqName == null) {
            m155616a(6);
        }
        return fqName;
    }

    /* JADX INFO: renamed from: j */
    public Name m155626j() {
        Name nameM155636g = this.f178753b.m155636g();
        if (nameM155636g == null) {
            m155616a(7);
        }
        return nameM155636g;
    }

    /* JADX INFO: renamed from: k */
    public boolean m155627k() {
        return this.f178754c;
    }

    /* JADX INFO: renamed from: l */
    public boolean m155628l() {
        return !this.f178753b.m155634e().m155633d();
    }

    public String toString() {
        if (!this.f178752a.m155633d()) {
            return m155621c();
        }
        return UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + m155621c();
    }
}
