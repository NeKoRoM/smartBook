package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: classes8.dex */
final class TypeAdapterRuntimeTypeWrapper<T> extends TypeAdapter<T> {

    /* JADX INFO: renamed from: a */
    private final Gson f92853a;

    /* JADX INFO: renamed from: b */
    private final TypeAdapter f92854b;

    /* JADX INFO: renamed from: c */
    private final Type f92855c;

    TypeAdapterRuntimeTypeWrapper(Gson gson, TypeAdapter typeAdapter, Type type) {
        this.f92853a = gson;
        this.f92854b = typeAdapter;
        this.f92855c = type;
    }

    /* JADX INFO: renamed from: e */
    private static Type m87326e(Type type, Object obj) {
        if (obj != null) {
            return ((type instanceof Class) || (type instanceof TypeVariable)) ? obj.getClass() : type;
        }
        return type;
    }

    /* JADX INFO: renamed from: f */
    private static boolean m87327f(TypeAdapter typeAdapter) {
        TypeAdapter typeAdapterMo87108e;
        while ((typeAdapter instanceof SerializationDelegatingTypeAdapter) && (typeAdapterMo87108e = ((SerializationDelegatingTypeAdapter) typeAdapter).mo87108e()) != typeAdapter) {
            typeAdapter = typeAdapterMo87108e;
        }
        return typeAdapter instanceof ReflectiveTypeAdapterFactory.Adapter;
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: b */
    public Object mo87095b(JsonReader jsonReader) {
        return this.f92854b.mo87095b(jsonReader);
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: d */
    public void mo87096d(JsonWriter jsonWriter, Object obj) {
        TypeAdapter typeAdapterM87084o = this.f92854b;
        Type typeM87326e = m87326e(this.f92855c, obj);
        if (typeM87326e != this.f92855c) {
            typeAdapterM87084o = this.f92853a.m87084o(TypeToken.m87427b(typeM87326e));
            if ((typeAdapterM87084o instanceof ReflectiveTypeAdapterFactory.Adapter) && !m87327f(this.f92854b)) {
                typeAdapterM87084o = this.f92854b;
            }
        }
        typeAdapterM87084o.mo87096d(jsonWriter, obj);
    }
}
