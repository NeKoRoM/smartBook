package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.NullValueProvider;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import com.fasterxml.jackson.databind.util.AccessPattern;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes14.dex */
public abstract class ContainerDeserializerBase<T> extends StdDeserializer<T> implements ValueInstantiator.Gettable {

    /* JADX INFO: renamed from: g */
    protected final JavaType f70609g;

    /* JADX INFO: renamed from: h */
    protected final NullValueProvider f70610h;

    /* JADX INFO: renamed from: i */
    protected final boolean f70611i;

    /* JADX INFO: renamed from: j */
    protected final Boolean f70612j;

    protected ContainerDeserializerBase(JavaType javaType) {
        this(javaType, (NullValueProvider) null, (Boolean) null);
    }

    protected ContainerDeserializerBase(JavaType javaType, NullValueProvider nullValueProvider, Boolean bool) {
        super(javaType);
        this.f70609g = javaType;
        this.f70612j = bool;
        this.f70610h = nullValueProvider;
        this.f70611i = NullsConstantProvider.m63988b(nullValueProvider);
    }

    protected ContainerDeserializerBase(ContainerDeserializerBase containerDeserializerBase) {
        this(containerDeserializerBase, containerDeserializerBase.f70610h, containerDeserializerBase.f70612j);
    }

    protected ContainerDeserializerBase(ContainerDeserializerBase containerDeserializerBase, NullValueProvider nullValueProvider, Boolean bool) {
        super(containerDeserializerBase.f70609g);
        this.f70609g = containerDeserializerBase.f70609g;
        this.f70610h = nullValueProvider;
        this.f70612j = bool;
        this.f70611i = NullsConstantProvider.m63988b(nullValueProvider);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public SettableBeanProperty findBackReference(String str) {
        JsonDeserializer jsonDeserializerMo64072y0 = mo64072y0();
        if (jsonDeserializerMo64072y0 != null) {
            return jsonDeserializerMo64072y0.findBackReference(str);
        }
        throw new IllegalArgumentException(String.format("Cannot handle managed/back reference '%s': type: container deserializer of type %s returned null for 'getContentDeserializer()'", str, getClass().getName()));
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public AccessPattern getEmptyAccessPattern() {
        return AccessPattern.DYNAMIC;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object getEmptyValue(DeserializationContext deserializationContext) throws InvalidDefinitionException {
        ValueInstantiator valueInstantiatorMo63687q0 = mo63687q0();
        if (valueInstantiatorMo63687q0 == null || !valueInstantiatorMo63687q0.mo63880k()) {
            JavaType javaTypeMo63688r0 = mo63688r0();
            deserializationContext.mo62987r(javaTypeMo63688r0, String.format("Cannot create empty instance of %s, no default Creator", javaTypeMo63688r0));
        }
        try {
            return valueInstantiatorMo63687q0.mo63894z(deserializationContext);
        } catch (IOException e3) {
            return ClassUtil.m65521g0(deserializationContext, e3);
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer
    /* JADX INFO: renamed from: r0 */
    public JavaType mo63688r0() {
        return this.f70609g;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Boolean supportsUpdate(DeserializationConfig deserializationConfig) {
        return Boolean.TRUE;
    }

    /* JADX INFO: renamed from: y0 */
    public abstract JsonDeserializer mo64072y0();

    /* JADX INFO: renamed from: z0 */
    protected Object m64076z0(DeserializationContext deserializationContext, Throwable th, Object obj, String str) throws IOException {
        while ((th instanceof InvocationTargetException) && th.getCause() != null) {
            th = th.getCause();
        }
        ClassUtil.m65523h0(th);
        if (deserializationContext != null && !deserializationContext.m63081u0(DeserializationFeature.WRAP_EXCEPTIONS)) {
            ClassUtil.m65527j0(th);
        }
        if (!(th instanceof IOException) || (th instanceof JsonMappingException)) {
            throw JsonMappingException.m63149u(th, obj, (String) ClassUtil.m65506Y(str, "N/A"));
        }
        throw ((IOException) th);
    }
}
