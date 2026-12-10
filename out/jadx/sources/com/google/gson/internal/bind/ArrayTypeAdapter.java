package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes13.dex */
public final class ArrayTypeAdapter<E> extends TypeAdapter<Object> {

    /* JADX INFO: renamed from: c */
    public static final TypeAdapterFactory f92772c = new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.ArrayTypeAdapter.1
        @Override // com.google.gson.TypeAdapterFactory
        /* JADX INFO: renamed from: a */
        public TypeAdapter mo87154a(Gson gson, TypeToken typeToken) {
            Type typeM87432d = typeToken.m87432d();
            if (!(typeM87432d instanceof GenericArrayType) && (!(typeM87432d instanceof Class) || !((Class) typeM87432d).isArray())) {
                return null;
            }
            Type typeM87162g = C$Gson$Types.m87162g(typeM87432d);
            return new ArrayTypeAdapter(gson, gson.m87084o(TypeToken.m87427b(typeM87162g)), C$Gson$Types.m87166k(typeM87162g));
        }
    };

    /* JADX INFO: renamed from: a */
    private final Class f92773a;

    /* JADX INFO: renamed from: b */
    private final TypeAdapter f92774b;

    public ArrayTypeAdapter(Gson gson, TypeAdapter typeAdapter, Class cls) {
        this.f92774b = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter, cls);
        this.f92773a = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: b */
    public Object mo87095b(JsonReader jsonReader) throws IOException {
        if (jsonReader.mo87267Y() == JsonToken.NULL) {
            jsonReader.mo87264J();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        jsonReader.mo87268b();
        while (jsonReader.mo87273n()) {
            arrayList.add(this.f92774b.mo87095b(jsonReader));
        }
        jsonReader.mo87270h();
        int size = arrayList.size();
        if (!this.f92773a.isPrimitive()) {
            return arrayList.toArray((Object[]) Array.newInstance((Class<?>) this.f92773a, size));
        }
        Object objNewInstance = Array.newInstance((Class<?>) this.f92773a, size);
        for (int i3 = 0; i3 < size; i3++) {
            Array.set(objNewInstance, i3, arrayList.get(i3));
        }
        return objNewInstance;
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: d */
    public void mo87096d(JsonWriter jsonWriter, Object obj) throws IOException {
        if (obj == null) {
            jsonWriter.mo87294q();
            return;
        }
        jsonWriter.mo87287c();
        int length = Array.getLength(obj);
        for (int i3 = 0; i3 < length; i3++) {
            this.f92774b.mo87096d(jsonWriter, Array.get(obj, i3));
        }
        jsonWriter.mo87289g();
    }
}
