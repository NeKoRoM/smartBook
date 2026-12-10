package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes12.dex */
public final class WireFormat {

    /* JADX INFO: renamed from: a */
    static final int f37138a = m30263c(1, 3);

    /* JADX INFO: renamed from: b */
    static final int f37139b = m30263c(1, 4);

    /* JADX INFO: renamed from: c */
    static final int f37140c = m30263c(2, 0);

    /* JADX INFO: renamed from: d */
    static final int f37141d = m30263c(3, 2);

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.WireFormat$1 */
    /* JADX INFO: loaded from: classes13.dex */
    static /* synthetic */ class C22451 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f37142a;

        static {
            int[] iArr = new int[FieldType.values().length];
            f37142a = iArr;
            try {
                iArr[FieldType.f37143d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37142a[FieldType.f37144f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37142a[FieldType.f37145g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f37142a[FieldType.f37146h.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f37142a[FieldType.f37147i.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f37142a[FieldType.f37148j.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f37142a[FieldType.f37149k.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f37142a[FieldType.f37150l.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f37142a[FieldType.f37154p.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f37142a[FieldType.f37155q.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f37142a[FieldType.f37157s.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f37142a[FieldType.f37158t.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f37142a[FieldType.f37159u.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f37142a[FieldType.f37160v.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f37142a[FieldType.f37151m.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f37142a[FieldType.f37152n.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f37142a[FieldType.f37153o.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f37142a[FieldType.f37156r.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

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
    /* JADX INFO: loaded from: classes5.dex */
    public static class FieldType {

        /* JADX INFO: renamed from: d */
        public static final FieldType f37143d;

        /* JADX INFO: renamed from: f */
        public static final FieldType f37144f;

        /* JADX INFO: renamed from: g */
        public static final FieldType f37145g;

        /* JADX INFO: renamed from: h */
        public static final FieldType f37146h;

        /* JADX INFO: renamed from: i */
        public static final FieldType f37147i;

        /* JADX INFO: renamed from: j */
        public static final FieldType f37148j;

        /* JADX INFO: renamed from: k */
        public static final FieldType f37149k;

        /* JADX INFO: renamed from: l */
        public static final FieldType f37150l;

        /* JADX INFO: renamed from: m */
        public static final FieldType f37151m;

        /* JADX INFO: renamed from: n */
        public static final FieldType f37152n;

        /* JADX INFO: renamed from: o */
        public static final FieldType f37153o;

        /* JADX INFO: renamed from: p */
        public static final FieldType f37154p;

        /* JADX INFO: renamed from: q */
        public static final FieldType f37155q;

        /* JADX INFO: renamed from: r */
        public static final FieldType f37156r;

        /* JADX INFO: renamed from: s */
        public static final FieldType f37157s;

        /* JADX INFO: renamed from: t */
        public static final FieldType f37158t;

        /* JADX INFO: renamed from: u */
        public static final FieldType f37159u;

        /* JADX INFO: renamed from: v */
        public static final FieldType f37160v;

        /* JADX INFO: renamed from: w */
        private static final /* synthetic */ FieldType[] f37161w;

        /* JADX INFO: renamed from: b */
        private final JavaType f37162b;

        /* JADX INFO: renamed from: c */
        private final int f37163c;

        static {
            FieldType fieldType = new FieldType("DOUBLE", 0, JavaType.DOUBLE, 1);
            f37143d = fieldType;
            FieldType fieldType2 = new FieldType("FLOAT", 1, JavaType.FLOAT, 5);
            f37144f = fieldType2;
            JavaType javaType = JavaType.LONG;
            FieldType fieldType3 = new FieldType("INT64", 2, javaType, 0);
            f37145g = fieldType3;
            FieldType fieldType4 = new FieldType("UINT64", 3, javaType, 0);
            f37146h = fieldType4;
            JavaType javaType2 = JavaType.INT;
            FieldType fieldType5 = new FieldType("INT32", 4, javaType2, 0);
            f37147i = fieldType5;
            FieldType fieldType6 = new FieldType("FIXED64", 5, javaType, 1);
            f37148j = fieldType6;
            FieldType fieldType7 = new FieldType("FIXED32", 6, javaType2, 5);
            f37149k = fieldType7;
            FieldType fieldType8 = new FieldType("BOOL", 7, JavaType.BOOLEAN, 0);
            f37150l = fieldType8;
            FieldType fieldType9 = new FieldType("STRING", 8, JavaType.STRING, 2) { // from class: androidx.datastore.preferences.protobuf.WireFormat.FieldType.1
                {
                    C22451 c22451 = null;
                }
            };
            f37151m = fieldType9;
            JavaType javaType3 = JavaType.MESSAGE;
            FieldType fieldType10 = new FieldType("GROUP", 9, javaType3, 3) { // from class: androidx.datastore.preferences.protobuf.WireFormat.FieldType.2
                {
                    C22451 c22451 = null;
                }
            };
            f37152n = fieldType10;
            int i3 = 2;
            FieldType fieldType11 = new FieldType("MESSAGE", 10, javaType3, i3) { // from class: androidx.datastore.preferences.protobuf.WireFormat.FieldType.3
                {
                    C22451 c22451 = null;
                }
            };
            f37153o = fieldType11;
            FieldType fieldType12 = new FieldType("BYTES", 11, JavaType.BYTE_STRING, i3) { // from class: androidx.datastore.preferences.protobuf.WireFormat.FieldType.4
                {
                    C22451 c22451 = null;
                }
            };
            f37154p = fieldType12;
            FieldType fieldType13 = new FieldType("UINT32", 12, javaType2, 0);
            f37155q = fieldType13;
            FieldType fieldType14 = new FieldType("ENUM", 13, JavaType.ENUM, 0);
            f37156r = fieldType14;
            FieldType fieldType15 = new FieldType("SFIXED32", 14, javaType2, 5);
            f37157s = fieldType15;
            FieldType fieldType16 = new FieldType("SFIXED64", 15, javaType, 1);
            f37158t = fieldType16;
            FieldType fieldType17 = new FieldType("SINT32", 16, javaType2, 0);
            f37159u = fieldType17;
            FieldType fieldType18 = new FieldType("SINT64", 17, javaType, 0);
            f37160v = fieldType18;
            f37161w = new FieldType[]{fieldType, fieldType2, fieldType3, fieldType4, fieldType5, fieldType6, fieldType7, fieldType8, fieldType9, fieldType10, fieldType11, fieldType12, fieldType13, fieldType14, fieldType15, fieldType16, fieldType17, fieldType18};
        }

        private FieldType(String str, int i3, JavaType javaType, int i4) {
            super(str, i3);
            this.f37162b = javaType;
            this.f37163c = i4;
        }

        /* synthetic */ FieldType(String str, int i3, JavaType javaType, int i4, C22451 c22451) {
            this(str, i3, javaType, i4);
        }

        public static FieldType valueOf(String str) {
            return (FieldType) Enum.valueOf(FieldType.class, str);
        }

        public static FieldType[] values() {
            return (FieldType[]) f37161w.clone();
        }

        /* JADX INFO: renamed from: a */
        public JavaType m30264a() {
            return this.f37162b;
        }

        /* JADX INFO: renamed from: b */
        public int m30265b() {
            return this.f37163c;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public enum JavaType {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(0.0d)),
        BOOLEAN(Boolean.FALSE),
        STRING(""),
        BYTE_STRING(ByteString.f36625c),
        ENUM(null),
        MESSAGE(null);


        /* JADX INFO: renamed from: b */
        private final Object f37174b;

        JavaType(Object obj) {
            this.f37174b = obj;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    enum Utf8Validation {
        LOOSE { // from class: androidx.datastore.preferences.protobuf.WireFormat.Utf8Validation.1
        },
        STRICT { // from class: androidx.datastore.preferences.protobuf.WireFormat.Utf8Validation.2
        },
        LAZY { // from class: androidx.datastore.preferences.protobuf.WireFormat.Utf8Validation.3
        };

        /* synthetic */ Utf8Validation(C22451 c22451) {
            this();
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m30261a(int i3) {
        return i3 >>> 3;
    }

    /* JADX INFO: renamed from: b */
    public static int m30262b(int i3) {
        return i3 & 7;
    }

    /* JADX INFO: renamed from: c */
    static int m30263c(int i3, int i4) {
        return (i3 << 3) | i4;
    }
}
