package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.JsonDeserializer;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public class JdkDeserializers {

    /* JADX INFO: renamed from: a */
    private static final HashSet f70647a = new HashSet();

    static {
        Class[] clsArr = {UUID.class, AtomicBoolean.class, AtomicInteger.class, AtomicLong.class, StackTraceElement.class, ByteBuffer.class, Void.class};
        for (int i3 = 0; i3 < 7; i3++) {
            f70647a.add(clsArr[i3].getName());
        }
        for (Class cls : FromStringDeserializer.m64114F0()) {
            f70647a.add(cls.getName());
        }
    }

    /* JADX INFO: renamed from: a */
    public static JsonDeserializer m64124a(Class cls, String str) {
        if (!f70647a.contains(str)) {
            return null;
        }
        FromStringDeserializer fromStringDeserializerM64113E0 = FromStringDeserializer.m64113E0(cls);
        if (fromStringDeserializerM64113E0 != null) {
            return fromStringDeserializerM64113E0;
        }
        if (cls == UUID.class) {
            return new UUIDDeserializer();
        }
        if (cls == StackTraceElement.class) {
            return new StackTraceElementDeserializer();
        }
        if (cls == AtomicBoolean.class) {
            return new AtomicBooleanDeserializer();
        }
        if (cls == AtomicInteger.class) {
            return new AtomicIntegerDeserializer();
        }
        if (cls == AtomicLong.class) {
            return new AtomicLongDeserializer();
        }
        if (cls == ByteBuffer.class) {
            return new ByteBufferDeserializer();
        }
        if (cls == Void.class) {
            return NullifyingDeserializer.f70671g;
        }
        return null;
    }
}
