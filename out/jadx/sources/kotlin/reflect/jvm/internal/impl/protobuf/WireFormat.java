package kotlin.reflect.jvm.internal.impl.protobuf;

/* JADX INFO: loaded from: classes11.dex */
public final class WireFormat {

    /* JADX INFO: renamed from: a */
    static final int f179002a = m156036c(1, 3);

    /* JADX INFO: renamed from: b */
    static final int f179003b = m156036c(1, 4);

    /* JADX INFO: renamed from: c */
    static final int f179004c = m156036c(2, 0);

    /* JADX INFO: renamed from: d */
    static final int f179005d = m156036c(3, 2);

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
    /* JADX INFO: loaded from: classes4.dex */
    public static class FieldType {

        /* JADX INFO: renamed from: d */
        public static final FieldType f179006d;

        /* JADX INFO: renamed from: f */
        public static final FieldType f179007f;

        /* JADX INFO: renamed from: g */
        public static final FieldType f179008g;

        /* JADX INFO: renamed from: h */
        public static final FieldType f179009h;

        /* JADX INFO: renamed from: i */
        public static final FieldType f179010i;

        /* JADX INFO: renamed from: j */
        public static final FieldType f179011j;

        /* JADX INFO: renamed from: k */
        public static final FieldType f179012k;

        /* JADX INFO: renamed from: l */
        public static final FieldType f179013l;

        /* JADX INFO: renamed from: m */
        public static final FieldType f179014m;

        /* JADX INFO: renamed from: n */
        public static final FieldType f179015n;

        /* JADX INFO: renamed from: o */
        public static final FieldType f179016o;

        /* JADX INFO: renamed from: p */
        public static final FieldType f179017p;

        /* JADX INFO: renamed from: q */
        public static final FieldType f179018q;

        /* JADX INFO: renamed from: r */
        public static final FieldType f179019r;

        /* JADX INFO: renamed from: s */
        public static final FieldType f179020s;

        /* JADX INFO: renamed from: t */
        public static final FieldType f179021t;

        /* JADX INFO: renamed from: u */
        public static final FieldType f179022u;

        /* JADX INFO: renamed from: v */
        public static final FieldType f179023v;

        /* JADX INFO: renamed from: w */
        private static final /* synthetic */ FieldType[] f179024w;

        /* JADX INFO: renamed from: b */
        private final JavaType f179025b;

        /* JADX INFO: renamed from: c */
        private final int f179026c;

        static {
            FieldType fieldType = new FieldType("DOUBLE", 0, JavaType.DOUBLE, 1);
            f179006d = fieldType;
            FieldType fieldType2 = new FieldType("FLOAT", 1, JavaType.FLOAT, 5);
            f179007f = fieldType2;
            JavaType javaType = JavaType.LONG;
            FieldType fieldType3 = new FieldType("INT64", 2, javaType, 0);
            f179008g = fieldType3;
            FieldType fieldType4 = new FieldType("UINT64", 3, javaType, 0);
            f179009h = fieldType4;
            JavaType javaType2 = JavaType.INT;
            FieldType fieldType5 = new FieldType("INT32", 4, javaType2, 0);
            f179010i = fieldType5;
            FieldType fieldType6 = new FieldType("FIXED64", 5, javaType, 1);
            f179011j = fieldType6;
            FieldType fieldType7 = new FieldType("FIXED32", 6, javaType2, 5);
            f179012k = fieldType7;
            FieldType fieldType8 = new FieldType("BOOL", 7, JavaType.BOOLEAN, 0);
            f179013l = fieldType8;
            FieldType fieldType9 = new FieldType("STRING", 8, JavaType.STRING, 2) { // from class: kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType.1
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType
                /* JADX INFO: renamed from: c */
                public boolean mo156039c() {
                    return false;
                }
            };
            f179014m = fieldType9;
            JavaType javaType3 = JavaType.MESSAGE;
            FieldType fieldType10 = new FieldType("GROUP", 9, javaType3, 3) { // from class: kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType.2
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType
                /* JADX INFO: renamed from: c */
                public boolean mo156039c() {
                    return false;
                }
            };
            f179015n = fieldType10;
            int i3 = 2;
            FieldType fieldType11 = new FieldType("MESSAGE", 10, javaType3, i3) { // from class: kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType.3
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType
                /* JADX INFO: renamed from: c */
                public boolean mo156039c() {
                    return false;
                }
            };
            f179016o = fieldType11;
            FieldType fieldType12 = new FieldType("BYTES", 11, JavaType.BYTE_STRING, i3) { // from class: kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType.4
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType
                /* JADX INFO: renamed from: c */
                public boolean mo156039c() {
                    return false;
                }
            };
            f179017p = fieldType12;
            FieldType fieldType13 = new FieldType("UINT32", 12, javaType2, 0);
            f179018q = fieldType13;
            FieldType fieldType14 = new FieldType("ENUM", 13, JavaType.ENUM, 0);
            f179019r = fieldType14;
            FieldType fieldType15 = new FieldType("SFIXED32", 14, javaType2, 5);
            f179020s = fieldType15;
            FieldType fieldType16 = new FieldType("SFIXED64", 15, javaType, 1);
            f179021t = fieldType16;
            FieldType fieldType17 = new FieldType("SINT32", 16, javaType2, 0);
            f179022u = fieldType17;
            FieldType fieldType18 = new FieldType("SINT64", 17, javaType, 0);
            f179023v = fieldType18;
            f179024w = new FieldType[]{fieldType, fieldType2, fieldType3, fieldType4, fieldType5, fieldType6, fieldType7, fieldType8, fieldType9, fieldType10, fieldType11, fieldType12, fieldType13, fieldType14, fieldType15, fieldType16, fieldType17, fieldType18};
        }

        private FieldType(String str, int i3, JavaType javaType, int i4) {
            super(str, i3);
            this.f179025b = javaType;
            this.f179026c = i4;
        }

        public static FieldType valueOf(String str) {
            return (FieldType) Enum.valueOf(FieldType.class, str);
        }

        public static FieldType[] values() {
            return (FieldType[]) f179024w.clone();
        }

        /* JADX INFO: renamed from: a */
        public JavaType m156037a() {
            return this.f179025b;
        }

        /* JADX INFO: renamed from: b */
        public int m156038b() {
            return this.f179026c;
        }

        /* JADX INFO: renamed from: c */
        public boolean mo156039c() {
            return true;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public enum JavaType {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(0.0d)),
        BOOLEAN(Boolean.FALSE),
        STRING(""),
        BYTE_STRING(ByteString.f178886b),
        ENUM(null),
        MESSAGE(null);


        /* JADX INFO: renamed from: b */
        private final Object f179037b;

        JavaType(Object obj) {
            this.f179037b = obj;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m156034a(int i3) {
        return i3 >>> 3;
    }

    /* JADX INFO: renamed from: b */
    static int m156035b(int i3) {
        return i3 & 7;
    }

    /* JADX INFO: renamed from: c */
    static int m156036c(int i3, int i4) {
        return (i3 << 3) | i4;
    }
}
