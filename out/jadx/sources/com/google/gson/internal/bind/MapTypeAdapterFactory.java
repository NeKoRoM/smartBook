package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.JsonReaderInternalAccess;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.internal.Streams;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class MapTypeAdapterFactory implements TypeAdapterFactory {

    /* JADX INFO: renamed from: b */
    private final ConstructorConstructor f92799b;

    /* JADX INFO: renamed from: c */
    final boolean f92800c;

    /* JADX INFO: loaded from: classes11.dex */
    private final class Adapter<K, V> extends TypeAdapter<Map<K, V>> {

        /* JADX INFO: renamed from: a */
        private final TypeAdapter f92801a;

        /* JADX INFO: renamed from: b */
        private final TypeAdapter f92802b;

        /* JADX INFO: renamed from: c */
        private final ObjectConstructor f92803c;

        public Adapter(Gson gson, Type type, TypeAdapter typeAdapter, Type type2, TypeAdapter typeAdapter2, ObjectConstructor objectConstructor) {
            this.f92801a = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter, type);
            this.f92802b = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter2, type2);
            this.f92803c = objectConstructor;
        }

        /* JADX INFO: renamed from: e */
        private String m87296e(JsonElement jsonElement) {
            if (!jsonElement.m87129m()) {
                if (jsonElement.m87127k()) {
                    return "null";
                }
                throw new AssertionError();
            }
            JsonPrimitive jsonPrimitiveM87125f = jsonElement.m87125f();
            if (jsonPrimitiveM87125f.m87143x()) {
                return String.valueOf(jsonPrimitiveM87125f.m87141u());
            }
            if (jsonPrimitiveM87125f.m87142v()) {
                return Boolean.toString(jsonPrimitiveM87125f.m87139p());
            }
            if (jsonPrimitiveM87125f.m87144y()) {
                return jsonPrimitiveM87125f.mo87119h();
            }
            throw new AssertionError();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map mo87095b(JsonReader jsonReader) throws IOException {
            JsonToken jsonTokenMo87267Y = jsonReader.mo87267Y();
            if (jsonTokenMo87267Y == JsonToken.NULL) {
                jsonReader.mo87264J();
                return null;
            }
            Map map = (Map) this.f92803c.mo87184a();
            if (jsonTokenMo87267Y == JsonToken.BEGIN_ARRAY) {
                jsonReader.mo87268b();
                while (jsonReader.mo87273n()) {
                    jsonReader.mo87268b();
                    Object objMo87095b = this.f92801a.mo87095b(jsonReader);
                    if (map.put(objMo87095b, this.f92802b.mo87095b(jsonReader)) != null) {
                        throw new JsonSyntaxException("duplicate key: " + objMo87095b);
                    }
                    jsonReader.mo87270h();
                }
                jsonReader.mo87270h();
            } else {
                jsonReader.mo87269c();
                while (jsonReader.mo87273n()) {
                    JsonReaderInternalAccess.f92731a.mo87198a(jsonReader);
                    Object objMo87095b2 = this.f92801a.mo87095b(jsonReader);
                    if (map.put(objMo87095b2, this.f92802b.mo87095b(jsonReader)) != null) {
                        throw new JsonSyntaxException("duplicate key: " + objMo87095b2);
                    }
                }
                jsonReader.mo87271i();
            }
            return map;
        }

        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo87096d(JsonWriter jsonWriter, Map map) throws IOException {
            if (map == null) {
                jsonWriter.mo87294q();
                return;
            }
            if (!MapTypeAdapterFactory.this.f92800c) {
                jsonWriter.mo87288d();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    jsonWriter.mo87293n(String.valueOf(entry.getKey()));
                    this.f92802b.mo87096d(jsonWriter, entry.getValue());
                }
                jsonWriter.mo87290h();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i3 = 0;
            boolean z2 = false;
            for (Map.Entry<K, V> entry2 : map.entrySet()) {
                JsonElement jsonElementM87153c = this.f92801a.m87153c(entry2.getKey());
                arrayList.add(jsonElementM87153c);
                arrayList2.add(entry2.getValue());
                z2 |= jsonElementM87153c.m87126j() || jsonElementM87153c.m87128l();
            }
            if (!z2) {
                jsonWriter.mo87288d();
                int size = arrayList.size();
                while (i3 < size) {
                    jsonWriter.mo87293n(m87296e((JsonElement) arrayList.get(i3)));
                    this.f92802b.mo87096d(jsonWriter, arrayList2.get(i3));
                    i3++;
                }
                jsonWriter.mo87290h();
                return;
            }
            jsonWriter.mo87287c();
            int size2 = arrayList.size();
            while (i3 < size2) {
                jsonWriter.mo87287c();
                Streams.m87233b((JsonElement) arrayList.get(i3), jsonWriter);
                this.f92802b.mo87096d(jsonWriter, arrayList2.get(i3));
                jsonWriter.mo87289g();
                i3++;
            }
            jsonWriter.mo87289g();
        }
    }

    public MapTypeAdapterFactory(ConstructorConstructor constructorConstructor, boolean z2) {
        this.f92799b = constructorConstructor;
        this.f92800c = z2;
    }

    /* JADX INFO: renamed from: b */
    private TypeAdapter m87295b(Gson gson, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? TypeAdapters.f92885f : gson.m87084o(TypeToken.m87427b(type));
    }

    @Override // com.google.gson.TypeAdapterFactory
    /* JADX INFO: renamed from: a */
    public TypeAdapter mo87154a(Gson gson, TypeToken typeToken) {
        Type typeM87432d = typeToken.m87432d();
        Class clsM87431c = typeToken.m87431c();
        if (!Map.class.isAssignableFrom(clsM87431c)) {
            return null;
        }
        Type[] typeArrM87165j = C$Gson$Types.m87165j(typeM87432d, clsM87431c);
        return new Adapter(gson, typeArrM87165j[0], m87295b(gson, typeArrM87165j[0]), typeArrM87165j[1], gson.m87084o(TypeToken.m87427b(typeArrM87165j[1])), this.f92799b.m87183b(typeToken));
    }
}
