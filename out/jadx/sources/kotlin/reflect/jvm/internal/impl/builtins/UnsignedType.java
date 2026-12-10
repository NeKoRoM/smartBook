package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'f' uses external variables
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
/* JADX INFO: loaded from: classes4.dex */
public final class UnsignedType {

    /* JADX INFO: renamed from: f */
    public static final UnsignedType f176595f;

    /* JADX INFO: renamed from: g */
    public static final UnsignedType f176596g;

    /* JADX INFO: renamed from: h */
    public static final UnsignedType f176597h;

    /* JADX INFO: renamed from: i */
    public static final UnsignedType f176598i;

    /* JADX INFO: renamed from: j */
    private static final /* synthetic */ UnsignedType[] f176599j;

    /* JADX INFO: renamed from: b */
    private final ClassId f176600b;

    /* JADX INFO: renamed from: c */
    private final Name f176601c;

    /* JADX INFO: renamed from: d */
    private final ClassId f176602d;

    static {
        ClassId classIdM155617e = ClassId.m155617e("kotlin/UByte");
        Intrinsics.m151743i(classIdM155617e, "fromString(\"kotlin/UByte\")");
        f176595f = new UnsignedType("UBYTE", 0, classIdM155617e);
        ClassId classIdM155617e2 = ClassId.m155617e("kotlin/UShort");
        Intrinsics.m151743i(classIdM155617e2, "fromString(\"kotlin/UShort\")");
        f176596g = new UnsignedType("USHORT", 1, classIdM155617e2);
        ClassId classIdM155617e3 = ClassId.m155617e("kotlin/UInt");
        Intrinsics.m151743i(classIdM155617e3, "fromString(\"kotlin/UInt\")");
        f176597h = new UnsignedType("UINT", 2, classIdM155617e3);
        ClassId classIdM155617e4 = ClassId.m155617e("kotlin/ULong");
        Intrinsics.m151743i(classIdM155617e4, "fromString(\"kotlin/ULong\")");
        f176598i = new UnsignedType("ULONG", 3, classIdM155617e4);
        f176599j = m152493a();
    }

    private UnsignedType(String str, int i3, ClassId classId) {
        super(str, i3);
        this.f176600b = classId;
        Name nameM155626j = classId.m155626j();
        Intrinsics.m151743i(nameM155626j, "classId.shortClassName");
        this.f176601c = nameM155626j;
        this.f176602d = new ClassId(classId.m155624h(), Name.m155663g(nameM155626j.m155666b() + "Array"));
    }

    /* JADX INFO: renamed from: a */
    private static final /* synthetic */ UnsignedType[] m152493a() {
        return new UnsignedType[]{f176595f, f176596g, f176597h, f176598i};
    }

    public static UnsignedType valueOf(String str) {
        return (UnsignedType) Enum.valueOf(UnsignedType.class, str);
    }

    public static UnsignedType[] values() {
        return (UnsignedType[]) f176599j.clone();
    }

    /* JADX INFO: renamed from: b */
    public final ClassId m152494b() {
        return this.f176602d;
    }

    /* JADX INFO: renamed from: c */
    public final ClassId m152495c() {
        return this.f176600b;
    }

    /* JADX INFO: renamed from: d */
    public final Name m152496d() {
        return this.f176601c;
    }
}
