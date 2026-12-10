package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.ser.std.MapSerializer;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class AnyGetterWriter {

    /* JADX INFO: renamed from: a */
    protected final BeanProperty f71177a;

    /* JADX INFO: renamed from: b */
    protected final AnnotatedMember f71178b;

    /* JADX INFO: renamed from: c */
    protected JsonSerializer f71179c;

    /* JADX INFO: renamed from: d */
    protected MapSerializer f71180d;

    public AnyGetterWriter(BeanProperty beanProperty, AnnotatedMember annotatedMember, JsonSerializer jsonSerializer) {
        this.f71178b = annotatedMember;
        this.f71177a = beanProperty;
        this.f71179c = jsonSerializer;
        if (jsonSerializer instanceof MapSerializer) {
            this.f71180d = (MapSerializer) jsonSerializer;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m64922a(SerializationConfig serializationConfig) {
        this.f71178b.m64483i(serializationConfig.m63500F(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
    }

    /* JADX INFO: renamed from: b */
    public void m64923b(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, PropertyFilter propertyFilter) {
        Object objMo64452o = this.f71178b.mo64452o(obj);
        if (objMo64452o == null) {
            return;
        }
        if (!(objMo64452o instanceof Map)) {
            serializerProvider.mo62987r(this.f71177a.getType(), String.format("Value returned by 'any-getter' (%s()) not java.util.Map but %s", this.f71178b.getName(), objMo64452o.getClass().getName()));
        }
        MapSerializer mapSerializer = this.f71180d;
        if (mapSerializer != null) {
            mapSerializer.m65234P(serializerProvider, jsonGenerator, obj, (Map) objMo64452o, propertyFilter, null);
        } else {
            this.f71179c.mo63179f(objMo64452o, jsonGenerator, serializerProvider);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m64924c(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        Object objMo64452o = this.f71178b.mo64452o(obj);
        if (objMo64452o == null) {
            return;
        }
        if (!(objMo64452o instanceof Map)) {
            serializerProvider.mo62987r(this.f71177a.getType(), String.format("Value returned by 'any-getter' %s() not java.util.Map but %s", this.f71178b.getName(), objMo64452o.getClass().getName()));
        }
        MapSerializer mapSerializer = this.f71180d;
        if (mapSerializer != null) {
            mapSerializer.m65239U((Map) objMo64452o, jsonGenerator, serializerProvider);
        } else {
            this.f71179c.mo63179f(objMo64452o, jsonGenerator, serializerProvider);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m64925d(SerializerProvider serializerProvider) {
        JsonSerializer jsonSerializer = this.f71179c;
        if (jsonSerializer instanceof ContextualSerializer) {
            JsonSerializer jsonSerializerM63394l0 = serializerProvider.m63394l0(jsonSerializer, this.f71177a);
            this.f71179c = jsonSerializerM63394l0;
            if (jsonSerializerM63394l0 instanceof MapSerializer) {
                this.f71180d = (MapSerializer) jsonSerializerM63394l0;
            }
        }
    }
}
