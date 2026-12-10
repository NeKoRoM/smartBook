package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'd' uses external variables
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
/* JADX INFO: loaded from: classes11.dex */
public final class UnsignedArrayType {

    /* JADX INFO: renamed from: d */
    public static final UnsignedArrayType f176588d;

    /* JADX INFO: renamed from: f */
    public static final UnsignedArrayType f176589f;

    /* JADX INFO: renamed from: g */
    public static final UnsignedArrayType f176590g;

    /* JADX INFO: renamed from: h */
    public static final UnsignedArrayType f176591h;

    /* JADX INFO: renamed from: i */
    private static final /* synthetic */ UnsignedArrayType[] f176592i;

    /* JADX INFO: renamed from: b */
    private final ClassId f176593b;

    /* JADX INFO: renamed from: c */
    private final Name f176594c;

    static {
        ClassId classIdM155617e = ClassId.m155617e("kotlin/UByteArray");
        Intrinsics.m151743i(classIdM155617e, "fromString(\"kotlin/UByteArray\")");
        f176588d = new UnsignedArrayType("UBYTEARRAY", 0, classIdM155617e);
        ClassId classIdM155617e2 = ClassId.m155617e("kotlin/UShortArray");
        Intrinsics.m151743i(classIdM155617e2, "fromString(\"kotlin/UShortArray\")");
        f176589f = new UnsignedArrayType("USHORTARRAY", 1, classIdM155617e2);
        ClassId classIdM155617e3 = ClassId.m155617e("kotlin/UIntArray");
        Intrinsics.m151743i(classIdM155617e3, "fromString(\"kotlin/UIntArray\")");
        f176590g = new UnsignedArrayType("UINTARRAY", 2, classIdM155617e3);
        ClassId classIdM155617e4 = ClassId.m155617e("kotlin/ULongArray");
        Intrinsics.m151743i(classIdM155617e4, "fromString(\"kotlin/ULongArray\")");
        f176591h = new UnsignedArrayType("ULONGARRAY", 3, classIdM155617e4);
        f176592i = m152491a();
    }

    private UnsignedArrayType(String str, int i3, ClassId classId) {
        super(str, i3);
        this.f176593b = classId;
        Name nameM155626j = classId.m155626j();
        Intrinsics.m151743i(nameM155626j, "classId.shortClassName");
        this.f176594c = nameM155626j;
    }

    /* JADX INFO: renamed from: a */
    private static final /* synthetic */ UnsignedArrayType[] m152491a() {
        return new UnsignedArrayType[]{f176588d, f176589f, f176590g, f176591h};
    }

    public static UnsignedArrayType valueOf(String str) {
        return (UnsignedArrayType) Enum.valueOf(UnsignedArrayType.class, str);
    }

    public static UnsignedArrayType[] values() {
        return (UnsignedArrayType[]) f176592i.clone();
    }

    /* JADX INFO: renamed from: b */
    public final Name m152492b() {
        return this.f176594c;
    }
}
