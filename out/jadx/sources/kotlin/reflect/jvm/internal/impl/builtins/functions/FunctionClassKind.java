package kotlin.reflect.jvm.internal.impl.builtins.functions;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.text.StringsKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'j' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes13.dex */
public final class FunctionClassKind {

    /* JADX INFO: renamed from: g */
    public static final Companion f176624g;

    /* JADX INFO: renamed from: h */
    public static final FunctionClassKind f176625h = new FunctionClassKind("Function", 0, StandardNames.f176493v, "Function", false, false);

    /* JADX INFO: renamed from: i */
    public static final FunctionClassKind f176626i = new FunctionClassKind("SuspendFunction", 1, StandardNames.f176485n, "SuspendFunction", true, false);

    /* JADX INFO: renamed from: j */
    public static final FunctionClassKind f176627j;

    /* JADX INFO: renamed from: k */
    public static final FunctionClassKind f176628k;

    /* JADX INFO: renamed from: l */
    private static final /* synthetic */ FunctionClassKind[] f176629l;

    /* JADX INFO: renamed from: b */
    private final FqName f176630b;

    /* JADX INFO: renamed from: c */
    private final String f176631c;

    /* JADX INFO: renamed from: d */
    private final boolean f176632d;

    /* JADX INFO: renamed from: f */
    private final boolean f176633f;

    /* JADX INFO: loaded from: classes11.dex */
    @SourceDebugExtension
    public static final class Companion {

        /* JADX INFO: loaded from: classes14.dex */
        public static final class KindWithArity {

            /* JADX INFO: renamed from: a */
            private final FunctionClassKind f176634a;

            /* JADX INFO: renamed from: b */
            private final int f176635b;

            public KindWithArity(FunctionClassKind kind, int i3) {
                Intrinsics.m151744j(kind, "kind");
                this.f176634a = kind;
                this.f176635b = i3;
            }

            /* JADX INFO: renamed from: a */
            public final FunctionClassKind m152552a() {
                return this.f176634a;
            }

            /* JADX INFO: renamed from: b */
            public final int m152553b() {
                return this.f176635b;
            }

            /* JADX INFO: renamed from: c */
            public final FunctionClassKind m152554c() {
                return this.f176634a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof KindWithArity)) {
                    return false;
                }
                KindWithArity kindWithArity = (KindWithArity) obj;
                return this.f176634a == kindWithArity.f176634a && this.f176635b == kindWithArity.f176635b;
            }

            public int hashCode() {
                return (this.f176634a.hashCode() * 31) + this.f176635b;
            }

            public String toString() {
                return "KindWithArity(kind=" + this.f176634a + ", arity=" + this.f176635b + ')';
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: d */
        private final Integer m152548d(String str) {
            if (str.length() == 0) {
                return null;
            }
            int length = str.length();
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                int iCharAt = str.charAt(i4) - '0';
                if (iCharAt < 0 || iCharAt >= 10) {
                    return null;
                }
                i3 = (i3 * 10) + iCharAt;
            }
            return Integer.valueOf(i3);
        }

        /* JADX INFO: renamed from: a */
        public final FunctionClassKind m152549a(FqName packageFqName, String className) {
            Intrinsics.m151744j(packageFqName, "packageFqName");
            Intrinsics.m151744j(className, "className");
            for (FunctionClassKind functionClassKind : FunctionClassKind.values()) {
                if (Intrinsics.m151739e(functionClassKind.m152546c(), packageFqName) && StringsKt.m157971R(className, functionClassKind.m152545b(), false, 2, null)) {
                    return functionClassKind;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public final FunctionClassKind m152550b(String className, FqName packageFqName) {
            Intrinsics.m151744j(className, "className");
            Intrinsics.m151744j(packageFqName, "packageFqName");
            KindWithArity kindWithArityM152551c = m152551c(className, packageFqName);
            if (kindWithArityM152551c != null) {
                return kindWithArityM152551c.m152554c();
            }
            return null;
        }

        /* JADX INFO: renamed from: c */
        public final KindWithArity m152551c(String className, FqName packageFqName) {
            Intrinsics.m151744j(className, "className");
            Intrinsics.m151744j(packageFqName, "packageFqName");
            FunctionClassKind functionClassKindM152549a = m152549a(packageFqName, className);
            if (functionClassKindM152549a == null) {
                return null;
            }
            String strSubstring = className.substring(functionClassKindM152549a.m152545b().length());
            Intrinsics.m151743i(strSubstring, "this as java.lang.String).substring(startIndex)");
            Integer numM152548d = m152548d(strSubstring);
            if (numM152548d != null) {
                return new KindWithArity(functionClassKindM152549a, numM152548d.intValue());
            }
            return null;
        }
    }

    static {
        FqName fqName = StandardNames.f176490s;
        f176627j = new FunctionClassKind("KFunction", 2, fqName, "KFunction", false, true);
        f176628k = new FunctionClassKind("KSuspendFunction", 3, fqName, "KSuspendFunction", true, true);
        f176629l = m152544a();
        f176624g = new Companion(null);
    }

    private FunctionClassKind(String str, int i3, FqName fqName, String str2, boolean z2, boolean z3) {
        super(str, i3);
        this.f176630b = fqName;
        this.f176631c = str2;
        this.f176632d = z2;
        this.f176633f = z3;
    }

    /* JADX INFO: renamed from: a */
    private static final /* synthetic */ FunctionClassKind[] m152544a() {
        return new FunctionClassKind[]{f176625h, f176626i, f176627j, f176628k};
    }

    public static FunctionClassKind valueOf(String str) {
        return (FunctionClassKind) Enum.valueOf(FunctionClassKind.class, str);
    }

    public static FunctionClassKind[] values() {
        return (FunctionClassKind[]) f176629l.clone();
    }

    /* JADX INFO: renamed from: b */
    public final String m152545b() {
        return this.f176631c;
    }

    /* JADX INFO: renamed from: c */
    public final FqName m152546c() {
        return this.f176630b;
    }

    /* JADX INFO: renamed from: d */
    public final Name m152547d(int i3) {
        Name nameM155663g = Name.m155663g(this.f176631c + i3);
        Intrinsics.m151743i(nameM155663g, "identifier(\"$classNamePrefix$arity\")");
        return nameM155663g;
    }
}
