package com.fasterxml.jackson.annotation;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes5.dex */
@JacksonAnnotation
@Target({ElementType.ANNOTATION_TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface JsonFormat {

    /* JADX INFO: loaded from: classes8.dex */
    public enum Feature {
        ACCEPT_SINGLE_VALUE_AS_ARRAY,
        ACCEPT_CASE_INSENSITIVE_PROPERTIES,
        ACCEPT_CASE_INSENSITIVE_VALUES,
        WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS,
        WRITE_DATES_WITH_ZONE_ID,
        WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED,
        WRITE_SORTED_MAP_ENTRIES,
        ADJUST_DATES_TO_CONTEXT_TIME_ZONE
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static class Features {

        /* JADX INFO: renamed from: c */
        private static final Features f69265c = new Features(0, 0);

        /* JADX INFO: renamed from: a */
        private final int f69266a;

        /* JADX INFO: renamed from: b */
        private final int f69267b;

        private Features(int i3, int i4) {
            this.f69266a = i3;
            this.f69267b = i4;
        }

        /* JADX INFO: renamed from: a */
        public static Features m61758a(JsonFormat jsonFormat) {
            return m61759b(jsonFormat.with(), jsonFormat.without());
        }

        /* JADX INFO: renamed from: b */
        public static Features m61759b(Feature[] featureArr, Feature[] featureArr2) {
            int iOrdinal = 0;
            for (Feature feature : featureArr) {
                iOrdinal |= 1 << feature.ordinal();
            }
            int iOrdinal2 = 0;
            for (Feature feature2 : featureArr2) {
                iOrdinal2 |= 1 << feature2.ordinal();
            }
            return new Features(iOrdinal, iOrdinal2);
        }

        /* JADX INFO: renamed from: c */
        public static Features m61760c() {
            return f69265c;
        }

        /* JADX INFO: renamed from: d */
        public Boolean m61761d(Feature feature) {
            int iOrdinal = 1 << feature.ordinal();
            if ((this.f69267b & iOrdinal) != 0) {
                return Boolean.FALSE;
            }
            if ((iOrdinal & this.f69266a) != 0) {
                return Boolean.TRUE;
            }
            return null;
        }

        /* JADX INFO: renamed from: e */
        public Features m61762e(Features features) {
            if (features == null) {
                return this;
            }
            int i3 = features.f69267b;
            int i4 = features.f69266a;
            if (i3 == 0 && i4 == 0) {
                return this;
            }
            int i5 = this.f69266a;
            if (i5 == 0 && this.f69267b == 0) {
                return features;
            }
            int i6 = ((~i3) & i5) | i4;
            int i7 = this.f69267b;
            int i8 = i3 | ((~i4) & i7);
            return (i6 == i5 && i8 == i7) ? this : new Features(i6, i8);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != getClass()) {
                return false;
            }
            Features features = (Features) obj;
            return features.f69266a == this.f69266a && features.f69267b == this.f69267b;
        }

        public int hashCode() {
            return this.f69267b + this.f69266a;
        }

        public String toString() {
            return this == f69265c ? "EMPTY" : String.format("(enabled=0x%x,disabled=0x%x)", Integer.valueOf(this.f69266a), Integer.valueOf(this.f69267b));
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public enum Shape {
        ANY,
        NATURAL,
        SCALAR,
        ARRAY,
        OBJECT,
        NUMBER,
        NUMBER_FLOAT,
        NUMBER_INT,
        STRING,
        BOOLEAN,
        BINARY;

        /* JADX INFO: renamed from: a */
        public boolean m61763a() {
            return this == NUMBER || this == NUMBER_INT || this == NUMBER_FLOAT;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static class Value implements JacksonAnnotationValue<JsonFormat>, Serializable {

        /* JADX INFO: renamed from: j */
        private static final Value f69280j = new Value();

        /* JADX INFO: renamed from: b */
        private final String f69281b;

        /* JADX INFO: renamed from: c */
        private final Shape f69282c;

        /* JADX INFO: renamed from: d */
        private final Locale f69283d;

        /* JADX INFO: renamed from: f */
        private final String f69284f;

        /* JADX INFO: renamed from: g */
        private final Boolean f69285g;

        /* JADX INFO: renamed from: h */
        private final Features f69286h;

        /* JADX INFO: renamed from: i */
        private transient TimeZone f69287i;

        public Value() {
            this("", Shape.ANY, "", "", Features.m61760c(), null);
        }

        public Value(JsonFormat jsonFormat) {
            this(jsonFormat.pattern(), jsonFormat.shape(), jsonFormat.locale(), jsonFormat.timezone(), Features.m61758a(jsonFormat), jsonFormat.lenient().m61840a());
        }

        public Value(String str, Shape shape, String str2, String str3, Features features, Boolean bool) {
            this(str, shape, (str2 == null || str2.length() == 0 || "##default".equals(str2)) ? null : new Locale(str2), (str3 == null || str3.length() == 0 || "##default".equals(str3)) ? null : str3, null, features, bool);
        }

        public Value(String str, Shape shape, Locale locale, String str2, TimeZone timeZone, Features features, Boolean bool) {
            this.f69281b = str == null ? "" : str;
            this.f69282c = shape == null ? Shape.ANY : shape;
            this.f69283d = locale;
            this.f69287i = timeZone;
            this.f69284f = str2;
            this.f69286h = features == null ? Features.m61760c() : features;
            this.f69285g = bool;
        }

        /* JADX INFO: renamed from: a */
        private static boolean m61764a(Object obj, Object obj2) {
            if (obj == null) {
                return obj2 == null;
            }
            if (obj2 == null) {
                return false;
            }
            return obj.equals(obj2);
        }

        /* JADX INFO: renamed from: b */
        public static final Value m61765b() {
            return f69280j;
        }

        /* JADX INFO: renamed from: c */
        public static Value m61766c(boolean z2) {
            return new Value("", null, null, null, null, Features.m61760c(), Boolean.valueOf(z2));
        }

        /* JADX INFO: renamed from: d */
        public static final Value m61767d(JsonFormat jsonFormat) {
            return jsonFormat == null ? f69280j : new Value(jsonFormat);
        }

        /* JADX INFO: renamed from: r */
        public static Value m61768r(Value value, Value value2) {
            return value == null ? value2 : value.m61781t(value2);
        }

        /* JADX INFO: renamed from: e */
        public Boolean m61769e(Feature feature) {
            return this.f69286h.m61761d(feature);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != getClass()) {
                return false;
            }
            Value value = (Value) obj;
            return this.f69282c == value.f69282c && this.f69286h.equals(value.f69286h) && m61764a(this.f69285g, value.f69285g) && m61764a(this.f69284f, value.f69284f) && m61764a(this.f69281b, value.f69281b) && m61764a(this.f69287i, value.f69287i) && m61764a(this.f69283d, value.f69283d);
        }

        /* JADX INFO: renamed from: f */
        public Boolean m61770f() {
            return this.f69285g;
        }

        /* JADX INFO: renamed from: g */
        public Locale m61771g() {
            return this.f69283d;
        }

        public int hashCode() {
            String str = this.f69284f;
            int iHashCode = str == null ? 1 : str.hashCode();
            String str2 = this.f69281b;
            if (str2 != null) {
                iHashCode ^= str2.hashCode();
            }
            int iHashCode2 = iHashCode + this.f69282c.hashCode();
            Boolean bool = this.f69285g;
            if (bool != null) {
                iHashCode2 ^= bool.hashCode();
            }
            Locale locale = this.f69283d;
            if (locale != null) {
                iHashCode2 += locale.hashCode();
            }
            return iHashCode2 ^ this.f69286h.hashCode();
        }

        /* JADX INFO: renamed from: i */
        public String m61772i() {
            return this.f69281b;
        }

        /* JADX INFO: renamed from: j */
        public Shape m61773j() {
            return this.f69282c;
        }

        /* JADX INFO: renamed from: k */
        public TimeZone m61774k() {
            TimeZone timeZone = this.f69287i;
            if (timeZone != null) {
                return timeZone;
            }
            String str = this.f69284f;
            if (str == null) {
                return null;
            }
            TimeZone timeZone2 = TimeZone.getTimeZone(str);
            this.f69287i = timeZone2;
            return timeZone2;
        }

        /* JADX INFO: renamed from: m */
        public boolean m61775m() {
            return this.f69285g != null;
        }

        /* JADX INFO: renamed from: n */
        public boolean m61776n() {
            return this.f69283d != null;
        }

        /* JADX INFO: renamed from: o */
        public boolean m61777o() {
            String str = this.f69281b;
            return str != null && str.length() > 0;
        }

        /* JADX INFO: renamed from: p */
        public boolean m61778p() {
            return this.f69282c != Shape.ANY;
        }

        /* JADX INFO: renamed from: q */
        public boolean m61779q() {
            String str;
            return (this.f69287i == null && ((str = this.f69284f) == null || str.isEmpty())) ? false : true;
        }

        /* JADX INFO: renamed from: s */
        public Value m61780s(Boolean bool) {
            return bool == this.f69285g ? this : new Value(this.f69281b, this.f69282c, this.f69283d, this.f69284f, this.f69287i, this.f69286h, bool);
        }

        /* JADX INFO: renamed from: t */
        public final Value m61781t(Value value) {
            Value value2;
            String str;
            TimeZone timeZone;
            if (value == null || value == (value2 = f69280j) || value == this) {
                return this;
            }
            if (this == value2) {
                return value;
            }
            String str2 = value.f69281b;
            if (str2 == null || str2.isEmpty()) {
                str2 = this.f69281b;
            }
            String str3 = str2;
            Shape shape = value.f69282c;
            if (shape == Shape.ANY) {
                shape = this.f69282c;
            }
            Shape shape2 = shape;
            Locale locale = value.f69283d;
            if (locale == null) {
                locale = this.f69283d;
            }
            Locale locale2 = locale;
            Features features = this.f69286h;
            Features featuresM61762e = features == null ? value.f69286h : features.m61762e(value.f69286h);
            Boolean bool = value.f69285g;
            if (bool == null) {
                bool = this.f69285g;
            }
            Boolean bool2 = bool;
            String str4 = value.f69284f;
            if (str4 == null || str4.isEmpty()) {
                str = this.f69284f;
                timeZone = this.f69287i;
            } else {
                timeZone = value.f69287i;
                str = str4;
            }
            return new Value(str3, shape2, locale2, str, timeZone, featuresM61762e, bool2);
        }

        public String toString() {
            return String.format("JsonFormat.Value(pattern=%s,shape=%s,lenient=%s,locale=%s,timezone=%s,features=%s)", this.f69281b, this.f69282c, this.f69285g, this.f69283d, this.f69284f, this.f69286h);
        }
    }

    OptBoolean lenient() default OptBoolean.DEFAULT;

    String locale() default "##default";

    String pattern() default "";

    Shape shape() default Shape.ANY;

    String timezone() default "##default";

    Feature[] with() default {};

    Feature[] without() default {};
}
