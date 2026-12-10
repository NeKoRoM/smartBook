package androidx.content.preferences;

import androidx.content.preferences.protobuf.AbstractMessageLite;
import androidx.content.preferences.protobuf.GeneratedMessageLite;
import androidx.content.preferences.protobuf.Internal;
import androidx.content.preferences.protobuf.MapEntryLite;
import androidx.content.preferences.protobuf.MapFieldLite;
import androidx.content.preferences.protobuf.MessageLiteOrBuilder;
import androidx.content.preferences.protobuf.Parser;
import androidx.content.preferences.protobuf.WireFormat;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class PreferencesProto {

    /* JADX INFO: renamed from: androidx.datastore.preferences.PreferencesProto$1 */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class C21791 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f36533a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f36533a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36533a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36533a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36533a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f36533a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f36533a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f36533a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static final class PreferenceMap extends GeneratedMessageLite<PreferenceMap, Builder> implements PreferenceMapOrBuilder {
        private static final PreferenceMap DEFAULT_INSTANCE;
        private static volatile Parser<PreferenceMap> PARSER = null;
        public static final int PREFERENCES_FIELD_NUMBER = 1;
        private MapFieldLite<String, Value> preferences_ = MapFieldLite.m29842d();

        /* JADX INFO: loaded from: classes3.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<PreferenceMap, Builder> implements PreferenceMapOrBuilder {
            private Builder() {
                super(PreferenceMap.DEFAULT_INSTANCE);
            }

            /* synthetic */ Builder(C21791 c21791) {
                this();
            }

            /* JADX INFO: renamed from: s */
            public Builder m29035s(String str, Value value) {
                str.getClass();
                value.getClass();
                mo29722n();
                ((PreferenceMap) this.f36873c).m29028E().put(str, value);
                return this;
            }
        }

        /* JADX INFO: loaded from: classes10.dex */
        private static final class PreferencesDefaultEntryHolder {

            /* JADX INFO: renamed from: a */
            static final MapEntryLite f36534a = MapEntryLite.m29835d(WireFormat.FieldType.f37151m, "", WireFormat.FieldType.f37153o, Value.m29052L());
        }

        static {
            PreferenceMap preferenceMap = new PreferenceMap();
            DEFAULT_INSTANCE = preferenceMap;
            GeneratedMessageLite.m29699A(PreferenceMap.class, preferenceMap);
        }

        private PreferenceMap() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: E */
        public Map m29028E() {
            return m29029G();
        }

        /* JADX INFO: renamed from: G */
        private MapFieldLite m29029G() {
            if (!this.preferences_.m29846o()) {
                this.preferences_ = this.preferences_.m29849r();
            }
            return this.preferences_;
        }

        /* JADX INFO: renamed from: H */
        private MapFieldLite m29030H() {
            return this.preferences_;
        }

        /* JADX INFO: renamed from: I */
        public static Builder m29031I() {
            return (Builder) DEFAULT_INSTANCE.m29712l();
        }

        /* JADX INFO: renamed from: J */
        public static PreferenceMap m29032J(InputStream inputStream) {
            return (PreferenceMap) GeneratedMessageLite.m29707y(DEFAULT_INSTANCE, inputStream);
        }

        /* JADX INFO: renamed from: F */
        public Map m29033F() {
            return Collections.unmodifiableMap(m29030H());
        }

        @Override // androidx.content.preferences.protobuf.GeneratedMessageLite
        /* JADX INFO: renamed from: o */
        protected final Object mo29034o(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            C21791 c21791 = null;
            switch (C21791.f36533a[methodToInvoke.ordinal()]) {
                case 1:
                    return new PreferenceMap();
                case 2:
                    return new Builder(c21791);
                case 3:
                    return GeneratedMessageLite.m29706x(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", PreferencesDefaultEntryHolder.f36534a});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PreferenceMap> defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        synchronized (PreferenceMap.class) {
                            try {
                                defaultInstanceBasedParser = PARSER;
                                if (defaultInstanceBasedParser == null) {
                                    defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                    PARSER = defaultInstanceBasedParser;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                            break;
                        }
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public interface PreferenceMapOrBuilder extends MessageLiteOrBuilder {
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static final class StringSet extends GeneratedMessageLite<StringSet, Builder> implements StringSetOrBuilder {
        private static final StringSet DEFAULT_INSTANCE;
        private static volatile Parser<StringSet> PARSER = null;
        public static final int STRINGS_FIELD_NUMBER = 1;
        private Internal.ProtobufList<String> strings_ = GeneratedMessageLite.m29701p();

        /* JADX INFO: loaded from: classes3.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<StringSet, Builder> implements StringSetOrBuilder {
            private Builder() {
                super(StringSet.DEFAULT_INSTANCE);
            }

            /* synthetic */ Builder(C21791 c21791) {
                this();
            }

            /* JADX INFO: renamed from: s */
            public Builder m29043s(Iterable iterable) {
                mo29722n();
                ((StringSet) this.f36873c).m29038E(iterable);
                return this;
            }
        }

        static {
            StringSet stringSet = new StringSet();
            DEFAULT_INSTANCE = stringSet;
            GeneratedMessageLite.m29699A(StringSet.class, stringSet);
        }

        private StringSet() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: E */
        public void m29038E(Iterable iterable) {
            m29039F();
            AbstractMessageLite.m29113b(iterable, this.strings_);
        }

        /* JADX INFO: renamed from: F */
        private void m29039F() {
            if (this.strings_.isModifiable()) {
                return;
            }
            this.strings_ = GeneratedMessageLite.m29705v(this.strings_);
        }

        /* JADX INFO: renamed from: G */
        public static StringSet m29040G() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: I */
        public static Builder m29041I() {
            return (Builder) DEFAULT_INSTANCE.m29712l();
        }

        /* JADX INFO: renamed from: H */
        public List m29042H() {
            return this.strings_;
        }

        @Override // androidx.content.preferences.protobuf.GeneratedMessageLite
        /* JADX INFO: renamed from: o */
        protected final Object mo29034o(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            C21791 c21791 = null;
            switch (C21791.f36533a[methodToInvoke.ordinal()]) {
                case 1:
                    return new StringSet();
                case 2:
                    return new Builder(c21791);
                case 3:
                    return GeneratedMessageLite.m29706x(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<StringSet> defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        synchronized (StringSet.class) {
                            try {
                                defaultInstanceBasedParser = PARSER;
                                if (defaultInstanceBasedParser == null) {
                                    defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                    PARSER = defaultInstanceBasedParser;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                            break;
                        }
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public interface StringSetOrBuilder extends MessageLiteOrBuilder {
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class Value extends GeneratedMessageLite<Value, Builder> implements ValueOrBuilder {
        public static final int BOOLEAN_FIELD_NUMBER = 1;
        private static final Value DEFAULT_INSTANCE;
        public static final int DOUBLE_FIELD_NUMBER = 7;
        public static final int FLOAT_FIELD_NUMBER = 2;
        public static final int INTEGER_FIELD_NUMBER = 3;
        public static final int LONG_FIELD_NUMBER = 4;
        private static volatile Parser<Value> PARSER = null;
        public static final int STRING_FIELD_NUMBER = 5;
        public static final int STRING_SET_FIELD_NUMBER = 6;
        private int bitField0_;
        private int valueCase_ = 0;
        private Object value_;

        /* JADX INFO: loaded from: classes3.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Value, Builder> implements ValueOrBuilder {
            private Builder() {
                super(Value.DEFAULT_INSTANCE);
            }

            /* synthetic */ Builder(C21791 c21791) {
                this();
            }

            /* JADX INFO: renamed from: s */
            public Builder m29069s(boolean z2) {
                mo29722n();
                ((Value) this.f36873c).m29054U(z2);
                return this;
            }

            /* JADX INFO: renamed from: t */
            public Builder m29070t(double d3) {
                mo29722n();
                ((Value) this.f36873c).m29055V(d3);
                return this;
            }

            /* JADX INFO: renamed from: u */
            public Builder m29071u(float f3) {
                mo29722n();
                ((Value) this.f36873c).m29056W(f3);
                return this;
            }

            /* JADX INFO: renamed from: v */
            public Builder m29072v(int i3) {
                mo29722n();
                ((Value) this.f36873c).m29057X(i3);
                return this;
            }

            /* JADX INFO: renamed from: w */
            public Builder m29073w(long j3) {
                mo29722n();
                ((Value) this.f36873c).m29058Y(j3);
                return this;
            }

            /* JADX INFO: renamed from: x */
            public Builder m29074x(String str) {
                mo29722n();
                ((Value) this.f36873c).m29059Z(str);
                return this;
            }

            /* JADX INFO: renamed from: y */
            public Builder m29075y(StringSet.Builder builder) {
                mo29722n();
                ((Value) this.f36873c).m29060a0(builder);
                return this;
            }
        }

        /* JADX INFO: loaded from: classes6.dex */
        public enum ValueCase {
            BOOLEAN(1),
            FLOAT(2),
            INTEGER(3),
            LONG(4),
            STRING(5),
            STRING_SET(6),
            DOUBLE(7),
            VALUE_NOT_SET(0);


            /* JADX INFO: renamed from: b */
            private final int f36544b;

            ValueCase(int i3) {
                this.f36544b = i3;
            }

            /* JADX INFO: renamed from: a */
            public static ValueCase m29076a(int i3) {
                switch (i3) {
                    case 0:
                        return VALUE_NOT_SET;
                    case 1:
                        return BOOLEAN;
                    case 2:
                        return FLOAT;
                    case 3:
                        return INTEGER;
                    case 4:
                        return LONG;
                    case 5:
                        return STRING;
                    case 6:
                        return STRING_SET;
                    case 7:
                        return DOUBLE;
                    default:
                        return null;
                }
            }
        }

        static {
            Value value = new Value();
            DEFAULT_INSTANCE = value;
            GeneratedMessageLite.m29699A(Value.class, value);
        }

        private Value() {
        }

        /* JADX INFO: renamed from: L */
        public static Value m29052L() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: T */
        public static Builder m29053T() {
            return (Builder) DEFAULT_INSTANCE.m29712l();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: U */
        public void m29054U(boolean z2) {
            this.valueCase_ = 1;
            this.value_ = Boolean.valueOf(z2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: V */
        public void m29055V(double d3) {
            this.valueCase_ = 7;
            this.value_ = Double.valueOf(d3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: W */
        public void m29056W(float f3) {
            this.valueCase_ = 2;
            this.value_ = Float.valueOf(f3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: X */
        public void m29057X(int i3) {
            this.valueCase_ = 3;
            this.value_ = Integer.valueOf(i3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: Y */
        public void m29058Y(long j3) {
            this.valueCase_ = 4;
            this.value_ = Long.valueOf(j3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: Z */
        public void m29059Z(String str) {
            str.getClass();
            this.valueCase_ = 5;
            this.value_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a0 */
        public void m29060a0(StringSet.Builder builder) {
            this.value_ = builder.build();
            this.valueCase_ = 6;
        }

        /* JADX INFO: renamed from: K */
        public boolean m29061K() {
            if (this.valueCase_ == 1) {
                return ((Boolean) this.value_).booleanValue();
            }
            return false;
        }

        /* JADX INFO: renamed from: M */
        public double m29062M() {
            if (this.valueCase_ == 7) {
                return ((Double) this.value_).doubleValue();
            }
            return 0.0d;
        }

        /* JADX INFO: renamed from: N */
        public float m29063N() {
            if (this.valueCase_ == 2) {
                return ((Float) this.value_).floatValue();
            }
            return 0.0f;
        }

        /* JADX INFO: renamed from: O */
        public int m29064O() {
            if (this.valueCase_ == 3) {
                return ((Integer) this.value_).intValue();
            }
            return 0;
        }

        /* JADX INFO: renamed from: P */
        public long m29065P() {
            if (this.valueCase_ == 4) {
                return ((Long) this.value_).longValue();
            }
            return 0L;
        }

        /* JADX INFO: renamed from: Q */
        public String m29066Q() {
            return this.valueCase_ == 5 ? (String) this.value_ : "";
        }

        /* JADX INFO: renamed from: R */
        public StringSet m29067R() {
            return this.valueCase_ == 6 ? (StringSet) this.value_ : StringSet.m29040G();
        }

        /* JADX INFO: renamed from: S */
        public ValueCase m29068S() {
            return ValueCase.m29076a(this.valueCase_);
        }

        @Override // androidx.content.preferences.protobuf.GeneratedMessageLite
        /* JADX INFO: renamed from: o */
        protected final Object mo29034o(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            C21791 c21791 = null;
            switch (C21791.f36533a[methodToInvoke.ordinal()]) {
                case 1:
                    return new Value();
                case 2:
                    return new Builder(c21791);
                case 3:
                    return GeneratedMessageLite.m29706x(DEFAULT_INSTANCE, "\u0001\u0007\u0001\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000", new Object[]{"value_", "valueCase_", "bitField0_", StringSet.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Value> defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        synchronized (Value.class) {
                            try {
                                defaultInstanceBasedParser = PARSER;
                                if (defaultInstanceBasedParser == null) {
                                    defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                    PARSER = defaultInstanceBasedParser;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                            break;
                        }
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }

    public interface ValueOrBuilder extends MessageLiteOrBuilder {
    }
}
