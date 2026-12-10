package androidx.content.preferences.protobuf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'g' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes8.dex */
public final class JavaType {

    /* JADX INFO: renamed from: f */
    public static final JavaType f36923f;

    /* JADX INFO: renamed from: g */
    public static final JavaType f36924g;

    /* JADX INFO: renamed from: h */
    public static final JavaType f36925h;

    /* JADX INFO: renamed from: i */
    public static final JavaType f36926i;

    /* JADX INFO: renamed from: j */
    public static final JavaType f36927j;

    /* JADX INFO: renamed from: k */
    public static final JavaType f36928k;

    /* JADX INFO: renamed from: l */
    public static final JavaType f36929l;

    /* JADX INFO: renamed from: m */
    public static final JavaType f36930m;

    /* JADX INFO: renamed from: n */
    public static final JavaType f36931n;

    /* JADX INFO: renamed from: o */
    public static final JavaType f36932o;

    /* JADX INFO: renamed from: p */
    private static final /* synthetic */ JavaType[] f36933p;

    /* JADX INFO: renamed from: b */
    private final Class f36934b;

    /* JADX INFO: renamed from: c */
    private final Class f36935c;

    /* JADX INFO: renamed from: d */
    private final Object f36936d;

    static {
        JavaType javaType = new JavaType("VOID", 0, Void.class, Void.class, null);
        f36923f = javaType;
        Class cls = Integer.TYPE;
        JavaType javaType2 = new JavaType("INT", 1, cls, Integer.class, 0);
        f36924g = javaType2;
        JavaType javaType3 = new JavaType("LONG", 2, Long.TYPE, Long.class, 0L);
        f36925h = javaType3;
        JavaType javaType4 = new JavaType("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f36926i = javaType4;
        JavaType javaType5 = new JavaType("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f36927j = javaType5;
        JavaType javaType6 = new JavaType("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f36928k = javaType6;
        JavaType javaType7 = new JavaType("STRING", 6, String.class, String.class, "");
        f36929l = javaType7;
        JavaType javaType8 = new JavaType("BYTE_STRING", 7, ByteString.class, ByteString.class, ByteString.f36625c);
        f36930m = javaType8;
        JavaType javaType9 = new JavaType("ENUM", 8, cls, Integer.class, null);
        f36931n = javaType9;
        JavaType javaType10 = new JavaType("MESSAGE", 9, Object.class, Object.class, null);
        f36932o = javaType10;
        f36933p = new JavaType[]{javaType, javaType2, javaType3, javaType4, javaType5, javaType6, javaType7, javaType8, javaType9, javaType10};
    }

    private JavaType(String str, int i3, Class cls, Class cls2, Object obj) {
        super(str, i3);
        this.f36934b = cls;
        this.f36935c = cls2;
        this.f36936d = obj;
    }

    public static JavaType valueOf(String str) {
        return (JavaType) Enum.valueOf(JavaType.class, str);
    }

    public static JavaType[] values() {
        return (JavaType[]) f36933p.clone();
    }

    /* JADX INFO: renamed from: a */
    public Class m29775a() {
        return this.f36935c;
    }
}
