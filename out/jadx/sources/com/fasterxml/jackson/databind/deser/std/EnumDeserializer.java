package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.cfg.CoercionAction;
import com.fasterxml.jackson.databind.cfg.CoercionInputShape;
import com.fasterxml.jackson.databind.deser.ContextualDeserializer;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.type.LogicalType;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.CompactStringObjectMap;
import com.fasterxml.jackson.databind.util.EnumResolver;
import java.util.Objects;

/* JADX INFO: loaded from: classes10.dex */
@JacksonStdImpl
public class EnumDeserializer extends StdScalarDeserializer<Object> implements ContextualDeserializer {

    /* JADX INFO: renamed from: g */
    protected Object[] f70620g;

    /* JADX INFO: renamed from: h */
    private final Enum f70621h;

    /* JADX INFO: renamed from: i */
    protected final CompactStringObjectMap f70622i;

    /* JADX INFO: renamed from: j */
    protected CompactStringObjectMap f70623j;

    /* JADX INFO: renamed from: k */
    protected final Boolean f70624k;

    /* JADX INFO: renamed from: l */
    protected final boolean f70625l;

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.deser.std.EnumDeserializer$1 */
    /* JADX INFO: loaded from: classes5.dex */
    static /* synthetic */ class C94921 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f70626a;

        static {
            int[] iArr = new int[CoercionAction.values().length];
            f70626a = iArr;
            try {
                iArr[CoercionAction.AsNull.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70626a[CoercionAction.AsEmpty.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70626a[CoercionAction.TryConvert.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    protected EnumDeserializer(EnumDeserializer enumDeserializer, Boolean bool) {
        super(enumDeserializer);
        this.f70622i = enumDeserializer.f70622i;
        this.f70620g = enumDeserializer.f70620g;
        this.f70621h = enumDeserializer.f70621h;
        this.f70624k = bool;
        this.f70625l = enumDeserializer.f70625l;
    }

    public EnumDeserializer(EnumResolver enumResolver, Boolean bool) {
        super(enumResolver.m65578q());
        this.f70622i = enumResolver.m65575k();
        this.f70620g = enumResolver.m65580s();
        this.f70621h = enumResolver.m65577p();
        this.f70624k = bool;
        this.f70625l = enumResolver.m65581t();
    }

    /* JADX INFO: renamed from: E0 */
    public static JsonDeserializer m64089E0(DeserializationConfig deserializationConfig, Class cls, AnnotatedMethod annotatedMethod, ValueInstantiator valueInstantiator, SettableBeanProperty[] settableBeanPropertyArr) {
        if (deserializationConfig.m63504b()) {
            ClassUtil.m65520g(annotatedMethod.mo64451n(), deserializationConfig.m63500F(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        return new FactoryBasedEnumDeserializer(cls, annotatedMethod, annotatedMethod.mo64459x(0), valueInstantiator, settableBeanPropertyArr);
    }

    /* JADX INFO: renamed from: F0 */
    public static JsonDeserializer m64090F0(DeserializationConfig deserializationConfig, Class cls, AnnotatedMethod annotatedMethod) {
        if (deserializationConfig.m63504b()) {
            ClassUtil.m65520g(annotatedMethod.mo64451n(), deserializationConfig.m63500F(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        return new FactoryBasedEnumDeserializer(cls, annotatedMethod);
    }

    /* JADX INFO: renamed from: y0 */
    private final Object m64091y0(JsonParser jsonParser, DeserializationContext deserializationContext, CompactStringObjectMap compactStringObjectMap, String str) {
        char cCharAt;
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            if (this.f70621h != null && deserializationContext.m63081u0(DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE)) {
                return this.f70621h;
            }
            if (deserializationContext.m63081u0(DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
                return null;
            }
            int i3 = C94921.f70626a[(str.isEmpty() ? m64253d(deserializationContext, m64283v(deserializationContext), handledType(), str, "empty String (\"\")") : m64253d(deserializationContext, m64279t(deserializationContext), handledType(), str, "blank String (all whitespace)")).ordinal()];
            if (i3 == 2 || i3 == 3) {
                return getEmptyValue(deserializationContext);
            }
            return null;
        }
        if (Boolean.TRUE.equals(this.f70624k)) {
            Object objM65562d = compactStringObjectMap.m65562d(strTrim);
            if (objM65562d != null) {
                return objM65562d;
            }
        } else if (!deserializationContext.m63081u0(DeserializationFeature.FAIL_ON_NUMBERS_FOR_ENUMS) && !this.f70625l && (cCharAt = strTrim.charAt(0)) >= '0' && cCharAt <= '9') {
            try {
                int i4 = Integer.parseInt(strTrim);
                if (!deserializationContext.m63083v0(MapperFeature.ALLOW_COERCION_OF_SCALARS)) {
                    return deserializationContext.m63076q0(m64092A0(), strTrim, "value looks like quoted Enum index, but `MapperFeature.ALLOW_COERCION_OF_SCALARS` prevents use", new Object[0]);
                }
                if (i4 >= 0) {
                    Object[] objArr = this.f70620g;
                    if (i4 < objArr.length) {
                        return objArr[i4];
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        if (this.f70621h != null && deserializationContext.m63081u0(DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE)) {
            return this.f70621h;
        }
        if (deserializationContext.m63081u0(DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
            return null;
        }
        return deserializationContext.m63076q0(m64092A0(), strTrim, "not one of the values accepted for Enum class: %s", compactStringObjectMap.m65563f());
    }

    /* JADX INFO: renamed from: A0 */
    protected Class m64092A0() {
        return handledType();
    }

    /* JADX INFO: renamed from: B0 */
    protected Object m64093B0(JsonParser jsonParser, DeserializationContext deserializationContext, int i3) throws InvalidFormatException {
        CoercionAction coercionActionM63025H = deserializationContext.m63025H(logicalType(), handledType(), CoercionInputShape.Integer);
        if (coercionActionM63025H == CoercionAction.Fail) {
            if (deserializationContext.m63081u0(DeserializationFeature.FAIL_ON_NUMBERS_FOR_ENUMS)) {
                return deserializationContext.m63075p0(m64092A0(), Integer.valueOf(i3), "not allowed to deserialize Enum value out of number: disable DeserializationConfig.DeserializationFeature.FAIL_ON_NUMBERS_FOR_ENUMS to allow", new Object[0]);
            }
            m64253d(deserializationContext, coercionActionM63025H, handledType(), Integer.valueOf(i3), "Integer value (" + i3 + ")");
        }
        int i4 = C94921.f70626a[coercionActionM63025H.ordinal()];
        if (i4 == 1) {
            return null;
        }
        if (i4 == 2) {
            return getEmptyValue(deserializationContext);
        }
        if (i3 >= 0) {
            Object[] objArr = this.f70620g;
            if (i3 < objArr.length) {
                return objArr[i3];
            }
        }
        if (this.f70621h != null && deserializationContext.m63081u0(DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE)) {
            return this.f70621h;
        }
        if (deserializationContext.m63081u0(DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
            return null;
        }
        return deserializationContext.m63075p0(m64092A0(), Integer.valueOf(i3), "index value outside legal index range [0..%s]", Integer.valueOf(this.f70620g.length - 1));
    }

    /* JADX INFO: renamed from: C0 */
    protected Object m64094C0(JsonParser jsonParser, DeserializationContext deserializationContext, String str) {
        Object objM65561c;
        CompactStringObjectMap compactStringObjectMapM64095D0 = deserializationContext.m63081u0(DeserializationFeature.READ_ENUMS_USING_TO_STRING) ? m64095D0(deserializationContext) : this.f70622i;
        Object objM65561c2 = compactStringObjectMapM64095D0.m65561c(str);
        if (objM65561c2 != null) {
            return objM65561c2;
        }
        String strTrim = str.trim();
        return (strTrim == str || (objM65561c = compactStringObjectMapM64095D0.m65561c(strTrim)) == null) ? m64091y0(jsonParser, deserializationContext, compactStringObjectMapM64095D0, strTrim) : objM65561c;
    }

    /* JADX INFO: renamed from: D0 */
    protected CompactStringObjectMap m64095D0(DeserializationContext deserializationContext) {
        CompactStringObjectMap compactStringObjectMapM65575k = this.f70623j;
        if (compactStringObjectMapM65575k == null) {
            synchronized (this) {
                compactStringObjectMapM65575k = EnumResolver.m65573n(deserializationContext.mo62982m(), m64092A0()).m65575k();
            }
            this.f70623j = compactStringObjectMapM65575k;
        }
        return compactStringObjectMapM65575k;
    }

    /* JADX INFO: renamed from: G0 */
    public EnumDeserializer m64096G0(Boolean bool) {
        return Objects.equals(this.f70624k, bool) ? this : new EnumDeserializer(this, bool);
    }

    @Override // com.fasterxml.jackson.databind.deser.ContextualDeserializer
    /* JADX INFO: renamed from: a */
    public JsonDeserializer mo63554a(DeserializationContext deserializationContext, BeanProperty beanProperty) {
        Boolean boolM64271n0 = m64271n0(deserializationContext, beanProperty, handledType(), JsonFormat.Feature.ACCEPT_CASE_INSENSITIVE_PROPERTIES);
        if (boolM64271n0 == null) {
            boolM64271n0 = this.f70624k;
        }
        return m64096G0(boolM64271n0);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        if (jsonParser.mo61993L0(JsonToken.VALUE_STRING)) {
            return m64094C0(jsonParser, deserializationContext, jsonParser.mo62018j0());
        }
        if (jsonParser.mo61993L0(JsonToken.VALUE_NUMBER_INT)) {
            return this.f70625l ? m64094C0(jsonParser, deserializationContext, jsonParser.mo62018j0()) : m64093B0(jsonParser, deserializationContext, jsonParser.mo61990J());
        }
        return jsonParser.mo62000X0() ? m64094C0(jsonParser, deserializationContext, deserializationContext.m63021F(jsonParser, this, this.f70716b)) : m64097z0(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object getEmptyValue(DeserializationContext deserializationContext) {
        return this.f70621h;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean isCachable() {
        return true;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public LogicalType logicalType() {
        return LogicalType.Enum;
    }

    /* JADX INFO: renamed from: z0 */
    protected Object m64097z0(JsonParser jsonParser, DeserializationContext deserializationContext) {
        return jsonParser.mo61993L0(JsonToken.START_ARRAY) ? mo63645p(jsonParser, deserializationContext) : deserializationContext.m63069j0(m64092A0(), jsonParser);
    }
}
