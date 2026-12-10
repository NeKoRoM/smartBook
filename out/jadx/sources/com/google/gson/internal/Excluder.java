package com.google.gson.internal;

import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.Since;
import com.google.gson.annotations.Until;
import com.google.gson.internal.reflect.ReflectionHelper;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class Excluder implements TypeAdapterFactory, Cloneable {

    /* JADX INFO: renamed from: i */
    public static final Excluder f92717i = new Excluder();

    /* JADX INFO: renamed from: f */
    private boolean f92721f;

    /* JADX INFO: renamed from: b */
    private double f92718b = -1.0d;

    /* JADX INFO: renamed from: c */
    private int f92719c = 136;

    /* JADX INFO: renamed from: d */
    private boolean f92720d = true;

    /* JADX INFO: renamed from: g */
    private List f92722g = Collections.emptyList();

    /* JADX INFO: renamed from: h */
    private List f92723h = Collections.emptyList();

    /* JADX INFO: renamed from: e */
    private static boolean m87185e(Class cls) {
        return cls.isMemberClass() && !ReflectionHelper.m87411n(cls);
    }

    /* JADX INFO: renamed from: f */
    private boolean m87186f(Since since) {
        if (since != null) {
            return this.f92718b >= since.value();
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    private boolean m87187h(Until until) {
        if (until != null) {
            return this.f92718b < until.value();
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    private boolean m87188i(Since since, Until until) {
        return m87186f(since) && m87187h(until);
    }

    @Override // com.google.gson.TypeAdapterFactory
    /* JADX INFO: renamed from: a */
    public TypeAdapter mo87154a(final Gson gson, final TypeToken typeToken) {
        Class clsM87431c = typeToken.m87431c();
        final boolean zM87190c = m87190c(clsM87431c, true);
        final boolean zM87190c2 = m87190c(clsM87431c, false);
        if (zM87190c || zM87190c2) {
            return new TypeAdapter<Object>() { // from class: com.google.gson.internal.Excluder.1

                /* JADX INFO: renamed from: a */
                private volatile TypeAdapter f92724a;

                /* JADX INFO: renamed from: e */
                private TypeAdapter m87192e() {
                    TypeAdapter typeAdapter = this.f92724a;
                    if (typeAdapter != null) {
                        return typeAdapter;
                    }
                    TypeAdapter typeAdapterM87086q = gson.m87086q(Excluder.this, typeToken);
                    this.f92724a = typeAdapterM87086q;
                    return typeAdapterM87086q;
                }

                @Override // com.google.gson.TypeAdapter
                /* JADX INFO: renamed from: b */
                public Object mo87095b(JsonReader jsonReader) throws IOException {
                    if (!zM87190c2) {
                        return m87192e().mo87095b(jsonReader);
                    }
                    jsonReader.mo87279w0();
                    return null;
                }

                @Override // com.google.gson.TypeAdapter
                /* JADX INFO: renamed from: d */
                public void mo87096d(JsonWriter jsonWriter, Object obj) throws IOException {
                    if (zM87190c) {
                        jsonWriter.mo87294q();
                    } else {
                        m87192e().mo87096d(jsonWriter, obj);
                    }
                }
            };
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Excluder clone() {
        try {
            return (Excluder) super.clone();
        } catch (CloneNotSupportedException e3) {
            throw new AssertionError(e3);
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m87190c(Class cls, boolean z2) {
        if (this.f92718b != -1.0d && !m87188i((Since) cls.getAnnotation(Since.class), (Until) cls.getAnnotation(Until.class))) {
            return true;
        }
        if (!this.f92720d && m87185e(cls)) {
            return true;
        }
        if (!z2 && !Enum.class.isAssignableFrom(cls) && ReflectionHelper.m87409l(cls)) {
            return true;
        }
        Iterator it = (z2 ? this.f92722g : this.f92723h).iterator();
        while (it.hasNext()) {
            if (((ExclusionStrategy) it.next()).m87058a(cls)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public boolean m87191d(Field field, boolean z2) {
        Expose expose;
        if ((this.f92719c & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.f92718b != -1.0d && !m87188i((Since) field.getAnnotation(Since.class), (Until) field.getAnnotation(Until.class))) || field.isSynthetic()) {
            return true;
        }
        if ((this.f92721f && ((expose = (Expose) field.getAnnotation(Expose.class)) == null || (!z2 ? expose.deserialize() : expose.serialize()))) || m87190c(field.getType(), z2)) {
            return true;
        }
        List list = z2 ? this.f92722g : this.f92723h;
        if (list.isEmpty()) {
            return false;
        }
        FieldAttributes fieldAttributes = new FieldAttributes(field);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((ExclusionStrategy) it.next()).m87059b(fieldAttributes)) {
                return true;
            }
        }
        return false;
    }
}
