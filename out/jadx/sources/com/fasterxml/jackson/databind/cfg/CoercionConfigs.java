package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.type.LogicalType;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class CoercionConfigs implements Serializable {

    /* JADX INFO: renamed from: g */
    private static final int f70280g = LogicalType.values().length;

    /* JADX INFO: renamed from: b */
    protected CoercionAction f70281b;

    /* JADX INFO: renamed from: c */
    protected final MutableCoercionConfig f70282c;

    /* JADX INFO: renamed from: d */
    protected MutableCoercionConfig[] f70283d;

    /* JADX INFO: renamed from: f */
    protected Map f70284f;

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.cfg.CoercionConfigs$1 */
    /* JADX INFO: loaded from: classes8.dex */
    static /* synthetic */ class C94851 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f70285a;

        static {
            int[] iArr = new int[CoercionInputShape.values().length];
            f70285a = iArr;
            try {
                iArr[CoercionInputShape.EmptyArray.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70285a[CoercionInputShape.Float.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70285a[CoercionInputShape.Integer.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public CoercionConfigs() {
        this(CoercionAction.TryConvert, new MutableCoercionConfig(), null, null);
    }

    protected CoercionConfigs(CoercionAction coercionAction, MutableCoercionConfig mutableCoercionConfig, MutableCoercionConfig[] mutableCoercionConfigArr, Map map) {
        this.f70282c = mutableCoercionConfig;
        this.f70281b = coercionAction;
        this.f70283d = mutableCoercionConfigArr;
        this.f70284f = map;
    }

    /* JADX INFO: renamed from: a */
    protected boolean m63435a(LogicalType logicalType) {
        return logicalType == LogicalType.Float || logicalType == LogicalType.Integer || logicalType == LogicalType.Boolean || logicalType == LogicalType.DateTime;
    }

    /* JADX INFO: renamed from: b */
    public CoercionAction m63436b(DeserializationConfig deserializationConfig, LogicalType logicalType, Class cls, CoercionInputShape coercionInputShape) {
        MutableCoercionConfig mutableCoercionConfig;
        CoercionAction coercionActionM63433a;
        MutableCoercionConfig mutableCoercionConfig2;
        CoercionAction coercionActionM63433a2;
        Map map = this.f70284f;
        if (map != null && cls != null && (mutableCoercionConfig2 = (MutableCoercionConfig) map.get(cls)) != null && (coercionActionM63433a2 = mutableCoercionConfig2.m63433a(coercionInputShape)) != null) {
            return coercionActionM63433a2;
        }
        MutableCoercionConfig[] mutableCoercionConfigArr = this.f70283d;
        if (mutableCoercionConfigArr != null && logicalType != null && (mutableCoercionConfig = mutableCoercionConfigArr[logicalType.ordinal()]) != null && (coercionActionM63433a = mutableCoercionConfig.m63433a(coercionInputShape)) != null) {
            return coercionActionM63433a;
        }
        CoercionAction coercionActionM63433a3 = this.f70282c.m63433a(coercionInputShape);
        if (coercionActionM63433a3 != null) {
            return coercionActionM63433a3;
        }
        int i3 = C94851.f70285a[coercionInputShape.ordinal()];
        if (i3 == 1) {
            return deserializationConfig.m63007s0(DeserializationFeature.ACCEPT_EMPTY_ARRAY_AS_NULL_OBJECT) ? CoercionAction.AsNull : CoercionAction.Fail;
        }
        if (i3 != 2) {
            if (i3 == 3 && logicalType == LogicalType.Enum && deserializationConfig.m63007s0(DeserializationFeature.FAIL_ON_NUMBERS_FOR_ENUMS)) {
                return CoercionAction.Fail;
            }
        } else if (logicalType == LogicalType.Integer) {
            return deserializationConfig.m63007s0(DeserializationFeature.ACCEPT_FLOAT_AS_INT) ? CoercionAction.TryConvert : CoercionAction.Fail;
        }
        boolean zM63435a = m63435a(logicalType);
        if (zM63435a && !deserializationConfig.m63500F(MapperFeature.ALLOW_COERCION_OF_SCALARS)) {
            return CoercionAction.Fail;
        }
        if (coercionInputShape != CoercionInputShape.EmptyString) {
            return this.f70281b;
        }
        if (zM63435a || deserializationConfig.m63007s0(DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT)) {
            return CoercionAction.AsNull;
        }
        return logicalType == LogicalType.OtherScalar ? CoercionAction.TryConvert : CoercionAction.Fail;
    }

    /* JADX INFO: renamed from: c */
    public CoercionAction m63437c(DeserializationConfig deserializationConfig, LogicalType logicalType, Class cls, CoercionAction coercionAction) {
        Boolean boolM63434b;
        CoercionAction coercionActionM63433a;
        MutableCoercionConfig mutableCoercionConfig;
        MutableCoercionConfig mutableCoercionConfig2;
        Map map = this.f70284f;
        if (map == null || cls == null || (mutableCoercionConfig2 = (MutableCoercionConfig) map.get(cls)) == null) {
            boolM63434b = null;
            coercionActionM63433a = null;
        } else {
            boolM63434b = mutableCoercionConfig2.m63434b();
            coercionActionM63433a = mutableCoercionConfig2.m63433a(CoercionInputShape.EmptyString);
        }
        MutableCoercionConfig[] mutableCoercionConfigArr = this.f70283d;
        if (mutableCoercionConfigArr != null && logicalType != null && (mutableCoercionConfig = mutableCoercionConfigArr[logicalType.ordinal()]) != null) {
            if (boolM63434b == null) {
                boolM63434b = mutableCoercionConfig.m63434b();
            }
            if (coercionActionM63433a == null) {
                coercionActionM63433a = mutableCoercionConfig.m63433a(CoercionInputShape.EmptyString);
            }
        }
        if (boolM63434b == null) {
            boolM63434b = this.f70282c.m63434b();
        }
        if (coercionActionM63433a == null) {
            coercionActionM63433a = this.f70282c.m63433a(CoercionInputShape.EmptyString);
        }
        if (Boolean.FALSE.equals(boolM63434b)) {
            return coercionAction;
        }
        if (coercionActionM63433a != null) {
            return coercionActionM63433a;
        }
        return (m63435a(logicalType) || deserializationConfig.m63007s0(DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT)) ? CoercionAction.AsNull : coercionAction;
    }
}
