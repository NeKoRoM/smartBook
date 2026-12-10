package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import com.json.mediationsdk.IronSourceSegment;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/fasterxml/jackson/module/kotlin/ValueClassUnboxKeySerializer;", "Lcom/fasterxml/jackson/databind/ser/std/StdSerializer;", "", "<init>", "()V", "value", "Lcom/fasterxml/jackson/core/JsonGenerator;", IronSourceSegment.GENDER, "Lcom/fasterxml/jackson/databind/SerializerProvider;", IronSourceConstants.EVENTS_PROVIDER, "", "f", "(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V", "jackson-module-kotlin"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ValueClassUnboxKeySerializer extends StdSerializer<Object> {

    /* JADX INFO: renamed from: d */
    public static final ValueClassUnboxKeySerializer f71733d = new ValueClassUnboxKeySerializer();

    private ValueClassUnboxKeySerializer() {
        super(Object.class);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: f */
    public void mo63179f(Object value, JsonGenerator gen, SerializerProvider provider) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Intrinsics.m151744j(value, "value");
        Intrinsics.m151744j(gen, "gen");
        Intrinsics.m151744j(provider, "provider");
        Method method = value.getClass().getMethod("unbox-impl", null);
        Object objInvoke = method.invoke(value, null);
        if (objInvoke == null) {
            provider.m63370M(provider.mo62983n().m65427K(method.getGenericReturnType()), null).mo63179f(null, gen, provider);
        } else {
            provider.m63369L(objInvoke.getClass(), null).mo63179f(objInvoke, gen, provider);
        }
    }
}
