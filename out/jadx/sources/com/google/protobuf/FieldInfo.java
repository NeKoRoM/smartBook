package com.google.protobuf;

/* JADX INFO: loaded from: classes12.dex */
@CheckReturnValue
final class FieldInfo implements Comparable<FieldInfo> {

    /* JADX INFO: renamed from: b */
    private final java.lang.reflect.Field f93805b;

    /* JADX INFO: renamed from: c */
    private final FieldType f93806c;

    /* JADX INFO: renamed from: d */
    private final Class f93807d;

    /* JADX INFO: renamed from: f */
    private final int f93808f;

    /* JADX INFO: renamed from: g */
    private final java.lang.reflect.Field f93809g;

    /* JADX INFO: renamed from: h */
    private final int f93810h;

    /* JADX INFO: renamed from: i */
    private final boolean f93811i;

    /* JADX INFO: renamed from: j */
    private final boolean f93812j;

    /* JADX INFO: renamed from: k */
    private final OneofInfo f93813k;

    /* JADX INFO: renamed from: l */
    private final java.lang.reflect.Field f93814l;

    /* JADX INFO: renamed from: m */
    private final Class f93815m;

    /* JADX INFO: renamed from: n */
    private final Object f93816n;

    /* JADX INFO: renamed from: o */
    private final Internal.EnumVerifier f93817o;

    /* JADX INFO: renamed from: com.google.protobuf.FieldInfo$1 */
    static /* synthetic */ class C124231 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f93818a;

        static {
            int[] iArr = new int[FieldType.values().length];
            f93818a = iArr;
            try {
                iArr[FieldType.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f93818a[FieldType.GROUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f93818a[FieldType.MESSAGE_LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f93818a[FieldType.GROUP_LIST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static final class Builder {
        private java.lang.reflect.Field cachedSizeField;
        private boolean enforceUtf8;
        private Internal.EnumVerifier enumVerifier;
        private java.lang.reflect.Field field;
        private int fieldNumber;
        private Object mapDefaultEntry;
        private OneofInfo oneof;
        private Class<?> oneofStoredType;
        private java.lang.reflect.Field presenceField;
        private int presenceMask;
        private boolean required;
        private FieldType type;

        private Builder() {
        }

        /* synthetic */ Builder(C124231 c124231) {
            this();
        }

        public FieldInfo build() {
            OneofInfo oneofInfo = this.oneof;
            if (oneofInfo != null) {
                return FieldInfo.m88337i(this.fieldNumber, this.type, oneofInfo, this.oneofStoredType, this.enforceUtf8, this.enumVerifier);
            }
            Object obj = this.mapDefaultEntry;
            if (obj != null) {
                return FieldInfo.m88336h(this.field, this.fieldNumber, obj, this.enumVerifier);
            }
            java.lang.reflect.Field field = this.presenceField;
            if (field != null) {
                return this.required ? FieldInfo.m88335g(this.field, this.fieldNumber, this.type, field, this.presenceMask, this.enforceUtf8, this.enumVerifier) : FieldInfo.m88332c(this.field, this.fieldNumber, this.type, field, this.presenceMask, this.enforceUtf8, this.enumVerifier);
            }
            Internal.EnumVerifier enumVerifier = this.enumVerifier;
            if (enumVerifier != null) {
                java.lang.reflect.Field field2 = this.cachedSizeField;
                return field2 == null ? FieldInfo.m88334e(this.field, this.fieldNumber, this.type, enumVerifier) : FieldInfo.m88339k(this.field, this.fieldNumber, this.type, enumVerifier, field2);
            }
            java.lang.reflect.Field field3 = this.cachedSizeField;
            return field3 == null ? FieldInfo.m88333d(this.field, this.fieldNumber, this.type, this.enforceUtf8) : FieldInfo.m88338j(this.field, this.fieldNumber, this.type, field3);
        }

        public Builder withCachedSizeField(java.lang.reflect.Field field) {
            this.cachedSizeField = field;
            return this;
        }

        public Builder withEnforceUtf8(boolean z2) {
            this.enforceUtf8 = z2;
            return this;
        }

        public Builder withEnumVerifier(Internal.EnumVerifier enumVerifier) {
            this.enumVerifier = enumVerifier;
            return this;
        }

        public Builder withField(java.lang.reflect.Field field) {
            if (this.oneof != null) {
                throw new IllegalStateException("Cannot set field when building a oneof.");
            }
            this.field = field;
            return this;
        }

        public Builder withFieldNumber(int i3) {
            this.fieldNumber = i3;
            return this;
        }

        public Builder withMapDefaultEntry(Object obj) {
            this.mapDefaultEntry = obj;
            return this;
        }

        public Builder withOneof(OneofInfo oneofInfo, Class<?> cls) {
            if (this.field != null || this.presenceField != null) {
                throw new IllegalStateException("Cannot set oneof when field or presenceField have been provided");
            }
            this.oneof = oneofInfo;
            this.oneofStoredType = cls;
            return this;
        }

        public Builder withPresence(java.lang.reflect.Field field, int i3) {
            this.presenceField = (java.lang.reflect.Field) Internal.checkNotNull(field, "presenceField");
            this.presenceMask = i3;
            return this;
        }

        public Builder withRequired(boolean z2) {
            this.required = z2;
            return this;
        }

        public Builder withType(FieldType fieldType) {
            this.type = fieldType;
            return this;
        }
    }

    private FieldInfo(java.lang.reflect.Field field, int i3, FieldType fieldType, Class cls, java.lang.reflect.Field field2, int i4, boolean z2, boolean z3, OneofInfo oneofInfo, Class cls2, Object obj, Internal.EnumVerifier enumVerifier, java.lang.reflect.Field field3) {
        this.f93805b = field;
        this.f93806c = fieldType;
        this.f93807d = cls;
        this.f93808f = i3;
        this.f93809g = field2;
        this.f93810h = i4;
        this.f93811i = z2;
        this.f93812j = z3;
        this.f93813k = oneofInfo;
        this.f93815m = cls2;
        this.f93816n = obj;
        this.f93817o = enumVerifier;
        this.f93814l = field3;
    }

    /* JADX INFO: renamed from: a */
    private static void m88331a(int i3) {
        if (i3 > 0) {
            return;
        }
        throw new IllegalArgumentException("fieldNumber must be positive: " + i3);
    }

    /* JADX INFO: renamed from: c */
    public static FieldInfo m88332c(java.lang.reflect.Field field, int i3, FieldType fieldType, java.lang.reflect.Field field2, int i4, boolean z2, Internal.EnumVerifier enumVerifier) {
        m88331a(i3);
        Internal.checkNotNull(field, "field");
        Internal.checkNotNull(fieldType, "fieldType");
        Internal.checkNotNull(field2, "presenceField");
        if (field2 == null || m88340x(i4)) {
            return new FieldInfo(field, i3, fieldType, null, field2, i4, false, z2, null, null, null, enumVerifier, null);
        }
        throw new IllegalArgumentException("presenceMask must have exactly one bit set: " + i4);
    }

    /* JADX INFO: renamed from: d */
    public static FieldInfo m88333d(java.lang.reflect.Field field, int i3, FieldType fieldType, boolean z2) {
        m88331a(i3);
        Internal.checkNotNull(field, "field");
        Internal.checkNotNull(fieldType, "fieldType");
        if (fieldType == FieldType.MESSAGE_LIST || fieldType == FieldType.GROUP_LIST) {
            throw new IllegalStateException("Shouldn't be called for repeated message fields.");
        }
        return new FieldInfo(field, i3, fieldType, null, null, 0, false, z2, null, null, null, null, null);
    }

    /* JADX INFO: renamed from: e */
    public static FieldInfo m88334e(java.lang.reflect.Field field, int i3, FieldType fieldType, Internal.EnumVerifier enumVerifier) {
        m88331a(i3);
        Internal.checkNotNull(field, "field");
        return new FieldInfo(field, i3, fieldType, null, null, 0, false, false, null, null, null, enumVerifier, null);
    }

    /* JADX INFO: renamed from: g */
    public static FieldInfo m88335g(java.lang.reflect.Field field, int i3, FieldType fieldType, java.lang.reflect.Field field2, int i4, boolean z2, Internal.EnumVerifier enumVerifier) {
        m88331a(i3);
        Internal.checkNotNull(field, "field");
        Internal.checkNotNull(fieldType, "fieldType");
        Internal.checkNotNull(field2, "presenceField");
        if (field2 == null || m88340x(i4)) {
            return new FieldInfo(field, i3, fieldType, null, field2, i4, true, z2, null, null, null, enumVerifier, null);
        }
        throw new IllegalArgumentException("presenceMask must have exactly one bit set: " + i4);
    }

    /* JADX INFO: renamed from: h */
    public static FieldInfo m88336h(java.lang.reflect.Field field, int i3, Object obj, Internal.EnumVerifier enumVerifier) {
        Internal.checkNotNull(obj, "mapDefaultEntry");
        m88331a(i3);
        Internal.checkNotNull(field, "field");
        return new FieldInfo(field, i3, FieldType.MAP, null, null, 0, false, true, null, null, obj, enumVerifier, null);
    }

    /* JADX INFO: renamed from: i */
    public static FieldInfo m88337i(int i3, FieldType fieldType, OneofInfo oneofInfo, Class cls, boolean z2, Internal.EnumVerifier enumVerifier) {
        m88331a(i3);
        Internal.checkNotNull(fieldType, "fieldType");
        Internal.checkNotNull(oneofInfo, "oneof");
        Internal.checkNotNull(cls, "oneofStoredType");
        if (fieldType.isScalar()) {
            return new FieldInfo(null, i3, fieldType, null, null, 0, false, z2, oneofInfo, cls, null, enumVerifier, null);
        }
        throw new IllegalArgumentException("Oneof is only supported for scalar fields. Field " + i3 + " is of type " + fieldType);
    }

    /* JADX INFO: renamed from: j */
    public static FieldInfo m88338j(java.lang.reflect.Field field, int i3, FieldType fieldType, java.lang.reflect.Field field2) {
        m88331a(i3);
        Internal.checkNotNull(field, "field");
        Internal.checkNotNull(fieldType, "fieldType");
        if (fieldType == FieldType.MESSAGE_LIST || fieldType == FieldType.GROUP_LIST) {
            throw new IllegalStateException("Shouldn't be called for repeated message fields.");
        }
        return new FieldInfo(field, i3, fieldType, null, null, 0, false, false, null, null, null, null, field2);
    }

    /* JADX INFO: renamed from: k */
    public static FieldInfo m88339k(java.lang.reflect.Field field, int i3, FieldType fieldType, Internal.EnumVerifier enumVerifier, java.lang.reflect.Field field2) {
        m88331a(i3);
        Internal.checkNotNull(field, "field");
        return new FieldInfo(field, i3, fieldType, null, null, 0, false, false, null, null, null, enumVerifier, field2);
    }

    /* JADX INFO: renamed from: x */
    private static boolean m88340x(int i3) {
        return i3 != 0 && (i3 & (i3 + (-1))) == 0;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(FieldInfo fieldInfo) {
        return this.f93808f - fieldInfo.f93808f;
    }

    /* JADX INFO: renamed from: l */
    public java.lang.reflect.Field m88342l() {
        return this.f93814l;
    }

    /* JADX INFO: renamed from: m */
    public Internal.EnumVerifier m88343m() {
        return this.f93817o;
    }

    /* JADX INFO: renamed from: n */
    public java.lang.reflect.Field m88344n() {
        return this.f93805b;
    }

    /* JADX INFO: renamed from: p */
    public int m88345p() {
        return this.f93808f;
    }

    /* JADX INFO: renamed from: q */
    public Object m88346q() {
        return this.f93816n;
    }

    /* JADX INFO: renamed from: r */
    public Class m88347r() {
        int i3 = C124231.f93818a[this.f93806c.ordinal()];
        if (i3 == 1 || i3 == 2) {
            java.lang.reflect.Field field = this.f93805b;
            return field != null ? field.getType() : this.f93815m;
        }
        if (i3 == 3 || i3 == 4) {
            return this.f93807d;
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public OneofInfo m88348s() {
        return this.f93813k;
    }

    /* JADX INFO: renamed from: t */
    public java.lang.reflect.Field m88349t() {
        return this.f93809g;
    }

    /* JADX INFO: renamed from: u */
    public int m88350u() {
        return this.f93810h;
    }

    /* JADX INFO: renamed from: v */
    public FieldType m88351v() {
        return this.f93806c;
    }

    /* JADX INFO: renamed from: w */
    public boolean m88352w() {
        return this.f93812j;
    }

    /* JADX INFO: renamed from: y */
    public boolean m88353y() {
        return this.f93811i;
    }
}
