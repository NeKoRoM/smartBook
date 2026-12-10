package kotlin.reflect.jvm.internal.impl.resolve.jvm;

import com.unity3d.services.UnityAdsConstants;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes10.dex */
public class JvmClassName {

    /* JADX INFO: renamed from: a */
    private final String f179279a;

    /* JADX INFO: renamed from: b */
    private FqName f179280b;

    private JvmClassName(String str) {
        if (str == null) {
            m156655a(5);
        }
        this.f179279a = str;
    }

    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m156655a(int i3) {
        String str = (i3 == 3 || i3 == 6 || i3 == 7 || i3 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 3 || i3 == 6 || i3 == 7 || i3 == 8) ? 2 : 3];
        switch (i3) {
            case 1:
                objArr[0] = "classId";
                break;
            case 2:
            case 4:
                objArr[0] = "fqName";
                break;
            case 3:
            case 6:
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
                break;
            case 5:
            default:
                objArr[0] = "internalName";
                break;
        }
        if (i3 == 3) {
            objArr[1] = "byFqNameWithoutInnerClasses";
        } else if (i3 == 6) {
            objArr[1] = "getFqNameForClassNameWithoutDollars";
        } else if (i3 == 7) {
            objArr[1] = "getPackageFqName";
        } else if (i3 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
        } else {
            objArr[1] = "getInternalName";
        }
        switch (i3) {
            case 1:
                objArr[2] = "byClassId";
                break;
            case 2:
            case 4:
                objArr[2] = "byFqNameWithoutInnerClasses";
                break;
            case 3:
            case 6:
            case 7:
            case 8:
                break;
            case 5:
                objArr[2] = "<init>";
                break;
            default:
                objArr[2] = "byInternalName";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 3 && i3 != 6 && i3 != 7 && i3 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static JvmClassName m156656b(ClassId classId) {
        if (classId == null) {
            m156655a(1);
        }
        FqName fqNameM155624h = classId.m155624h();
        String strReplace = classId.m155625i().m155631b().replace('.', '$');
        if (fqNameM155624h.m155633d()) {
            return new JvmClassName(strReplace);
        }
        return new JvmClassName(fqNameM155624h.m155631b().replace('.', '/') + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + strReplace);
    }

    /* JADX INFO: renamed from: c */
    public static JvmClassName m156657c(FqName fqName) {
        if (fqName == null) {
            m156655a(2);
        }
        JvmClassName jvmClassName = new JvmClassName(fqName.m155631b().replace('.', '/'));
        jvmClassName.f179280b = fqName;
        return jvmClassName;
    }

    /* JADX INFO: renamed from: d */
    public static JvmClassName m156658d(String str) {
        if (str == null) {
            m156655a(0);
        }
        return new JvmClassName(str);
    }

    /* JADX INFO: renamed from: e */
    public FqName m156659e() {
        return new FqName(this.f179279a.replace('/', '.'));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f179279a.equals(((JvmClassName) obj).f179279a);
    }

    /* JADX INFO: renamed from: f */
    public String m156660f() {
        String str = this.f179279a;
        if (str == null) {
            m156655a(8);
        }
        return str;
    }

    /* JADX INFO: renamed from: g */
    public FqName m156661g() {
        int iLastIndexOf = this.f179279a.lastIndexOf(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
        if (iLastIndexOf != -1) {
            return new FqName(this.f179279a.substring(0, iLastIndexOf).replace('/', '.'));
        }
        FqName fqName = FqName.f178755c;
        if (fqName == null) {
            m156655a(7);
        }
        return fqName;
    }

    public int hashCode() {
        return this.f179279a.hashCode();
    }

    public String toString() {
        return this.f179279a;
    }
}
