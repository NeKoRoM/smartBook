package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType, still in use, count: 1, list:
  (r0v1 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType) from 0x006e: FILLED_NEW_ARRAY 
  (r0v1 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType)
  (r3v2 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType)
  (r5v1 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType)
  (r7v1 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType)
  (r9v1 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType)
  (r11v1 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType)
  (r13v1 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType)
 A[WRAPPED] elemType: kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes6.dex */
public final class PrimitiveType {
    BOOLEAN("Boolean"),
    CHAR("Char"),
    BYTE("Byte"),
    SHORT("Short"),
    INT("Int"),
    FLOAT("Float"),
    LONG("Long"),
    DOUBLE("Double");


    /* JADX INFO: renamed from: h */
    public static final Set f176439h = SetsKt.m151246i(new PrimitiveType("Char"), new PrimitiveType("Byte"), new PrimitiveType("Short"), new PrimitiveType("Int"), new PrimitiveType("Float"), new PrimitiveType("Long"), new PrimitiveType("Double"));

    /* JADX INFO: renamed from: b */
    private final Name f176449b;

    /* JADX INFO: renamed from: c */
    private final Name f176450c;

    /* JADX INFO: renamed from: d */
    private final Lazy f176451d;

    /* JADX INFO: renamed from: f */
    private final Lazy f176452f;

    /* JADX INFO: renamed from: g */
    public static final Companion f176438g = new Companion(null);

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
    }

    private PrimitiveType(String str) {
        super(str, i);
        Name nameM155663g = Name.m155663g(str);
        Intrinsics.m151743i(nameM155663g, "identifier(typeName)");
        this.f176449b = nameM155663g;
        Name nameM155663g2 = Name.m155663g(str + "Array");
        Intrinsics.m151743i(nameM155663g2, "identifier(\"${typeName}Array\")");
        this.f176450c = nameM155663g2;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f176451d = LazyKt.m150665a(lazyThreadSafetyMode, new Function0<FqName>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType$typeFqName$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final FqName invoke() {
                FqName fqNameM155632c = StandardNames.f176493v.m155632c(this.f176454g.m152468e());
                Intrinsics.m151743i(fqNameM155632c, "BUILT_INS_PACKAGE_FQ_NAME.child(this.typeName)");
                return fqNameM155632c;
            }
        });
        this.f176452f = LazyKt.m150665a(lazyThreadSafetyMode, new Function0<FqName>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType$arrayTypeFqName$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final FqName invoke() {
                FqName fqNameM155632c = StandardNames.f176493v.m155632c(this.f176453g.m152466c());
                Intrinsics.m151743i(fqNameM155632c, "BUILT_INS_PACKAGE_FQ_NAME.child(arrayTypeName)");
                return fqNameM155632c;
            }
        });
    }

    public static PrimitiveType valueOf(String str) {
        return (PrimitiveType) Enum.valueOf(PrimitiveType.class, str);
    }

    public static PrimitiveType[] values() {
        return (PrimitiveType[]) f176448q.clone();
    }

    /* JADX INFO: renamed from: b */
    public final FqName m152465b() {
        return (FqName) this.f176452f.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final Name m152466c() {
        return this.f176450c;
    }

    /* JADX INFO: renamed from: d */
    public final FqName m152467d() {
        return (FqName) this.f176451d.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final Name m152468e() {
        return this.f176449b;
    }
}
