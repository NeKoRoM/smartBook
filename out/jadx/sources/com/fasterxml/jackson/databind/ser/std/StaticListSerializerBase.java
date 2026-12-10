package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.ContextualSerializer;
import java.util.Collection;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public abstract class StaticListSerializerBase<T extends Collection<?>> extends StdSerializer<T> implements ContextualSerializer {

    /* JADX INFO: renamed from: d */
    protected final Boolean f71388d;

    protected StaticListSerializerBase(StaticListSerializerBase staticListSerializerBase, Boolean bool) {
        super(staticListSerializerBase);
        this.f71388d = bool;
    }

    protected StaticListSerializerBase(Class cls) {
        super(cls, false);
        this.f71388d = null;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    @Override // com.fasterxml.jackson.databind.ser.ContextualSerializer
    /* JADX INFO: renamed from: b */
    public JsonSerializer mo64376b(SerializerProvider serializerProvider, BeanProperty beanProperty) {
        JsonSerializer jsonSerializerMo63410x0;
        Object objMo62897g;
        if (beanProperty != null) {
            AnnotationIntrospector annotationIntrospectorM63383Z = serializerProvider.m63383Z();
            AnnotatedMember annotatedMemberMo62967a = beanProperty.mo62967a();
            if (annotatedMemberMo62967a == null || (objMo62897g = annotationIntrospectorM63383Z.mo62897g(annotatedMemberMo62967a)) == null) {
                jsonSerializerMo63410x0 = null;
            } else {
                jsonSerializerMo63410x0 = serializerProvider.mo63410x0(annotatedMemberMo62967a, objMo62897g);
            }
        } else {
            jsonSerializerMo63410x0 = null;
        }
        JsonFormat.Value valueM65314r = m65314r(serializerProvider, beanProperty, mo63176c());
        Boolean boolM61769e = valueM65314r != null ? valueM65314r.m61769e(JsonFormat.Feature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED) : null;
        JsonSerializer jsonSerializerM65311o = m65311o(serializerProvider, beanProperty, jsonSerializerMo63410x0);
        if (jsonSerializerM65311o == null) {
            jsonSerializerM65311o = serializerProvider.m63367J(String.class, beanProperty);
        }
        if (m65317u(jsonSerializerM65311o)) {
            return Objects.equals(boolM61769e, this.f71388d) ? this : mo65096x(beanProperty, boolM61769e);
        }
        return new CollectionSerializer(serializerProvider.m62980j(String.class), true, null, jsonSerializerM65311o);
    }

    /* JADX INFO: renamed from: x */
    public abstract JsonSerializer mo65096x(BeanProperty beanProperty, Boolean bool);

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public boolean mo63177d(SerializerProvider serializerProvider, Collection collection) {
        return collection == null || collection.size() == 0;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public abstract void mo63180g(Collection collection, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer);
}
