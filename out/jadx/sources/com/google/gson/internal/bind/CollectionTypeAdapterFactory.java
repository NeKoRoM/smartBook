package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
public final class CollectionTypeAdapterFactory implements TypeAdapterFactory {

    /* JADX INFO: renamed from: b */
    private final ConstructorConstructor f92775b;

    /* JADX INFO: loaded from: classes6.dex */
    private static final class Adapter<E> extends TypeAdapter<Collection<E>> {

        /* JADX INFO: renamed from: a */
        private final TypeAdapter f92776a;

        /* JADX INFO: renamed from: b */
        private final ObjectConstructor f92777b;

        public Adapter(Gson gson, Type type, TypeAdapter typeAdapter, ObjectConstructor objectConstructor) {
            this.f92776a = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter, type);
            this.f92777b = objectConstructor;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Collection mo87095b(JsonReader jsonReader) throws IOException {
            if (jsonReader.mo87267Y() == JsonToken.NULL) {
                jsonReader.mo87264J();
                return null;
            }
            Collection collection = (Collection) this.f92777b.mo87184a();
            jsonReader.mo87268b();
            while (jsonReader.mo87273n()) {
                collection.add(this.f92776a.mo87095b(jsonReader));
            }
            jsonReader.mo87270h();
            return collection;
        }

        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo87096d(JsonWriter jsonWriter, Collection collection) throws IOException {
            if (collection == null) {
                jsonWriter.mo87294q();
                return;
            }
            jsonWriter.mo87287c();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.f92776a.mo87096d(jsonWriter, it.next());
            }
            jsonWriter.mo87289g();
        }
    }

    public CollectionTypeAdapterFactory(ConstructorConstructor constructorConstructor) {
        this.f92775b = constructorConstructor;
    }

    @Override // com.google.gson.TypeAdapterFactory
    /* JADX INFO: renamed from: a */
    public TypeAdapter mo87154a(Gson gson, TypeToken typeToken) {
        Type typeM87432d = typeToken.m87432d();
        Class clsM87431c = typeToken.m87431c();
        if (!Collection.class.isAssignableFrom(clsM87431c)) {
            return null;
        }
        Type typeM87163h = C$Gson$Types.m87163h(typeM87432d, clsM87431c);
        return new Adapter(gson, typeM87163h, gson.m87084o(TypeToken.m87427b(typeM87163h)), this.f92775b.m87183b(typeToken));
    }
}
