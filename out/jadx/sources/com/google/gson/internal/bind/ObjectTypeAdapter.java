package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.ToNumberPolicy;
import com.google.gson.ToNumberStrategy;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class ObjectTypeAdapter extends TypeAdapter<Object> {

    /* JADX INFO: renamed from: c */
    private static final TypeAdapterFactory f92809c = m87304f(ToNumberPolicy.DOUBLE);

    /* JADX INFO: renamed from: a */
    private final Gson f92810a;

    /* JADX INFO: renamed from: b */
    private final ToNumberStrategy f92811b;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.ObjectTypeAdapter$2 */
    /* JADX INFO: loaded from: classes5.dex */
    static /* synthetic */ class C123242 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f92813a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f92813a = iArr;
            try {
                iArr[JsonToken.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f92813a[JsonToken.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f92813a[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f92813a[JsonToken.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f92813a[JsonToken.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f92813a[JsonToken.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private ObjectTypeAdapter(Gson gson, ToNumberStrategy toNumberStrategy) {
        this.f92810a = gson;
        this.f92811b = toNumberStrategy;
    }

    /* JADX INFO: renamed from: e */
    public static TypeAdapterFactory m87303e(ToNumberStrategy toNumberStrategy) {
        return toNumberStrategy == ToNumberPolicy.DOUBLE ? f92809c : m87304f(toNumberStrategy);
    }

    /* JADX INFO: renamed from: f */
    private static TypeAdapterFactory m87304f(final ToNumberStrategy toNumberStrategy) {
        return new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.ObjectTypeAdapter.1
            @Override // com.google.gson.TypeAdapterFactory
            /* JADX INFO: renamed from: a */
            public TypeAdapter mo87154a(Gson gson, TypeToken typeToken) {
                if (typeToken.m87431c() == Object.class) {
                    return new ObjectTypeAdapter(gson, toNumberStrategy);
                }
                return null;
            }
        };
    }

    /* JADX INFO: renamed from: g */
    private Object m87305g(JsonReader jsonReader, JsonToken jsonToken) throws IOException {
        int i3 = C123242.f92813a[jsonToken.ordinal()];
        if (i3 == 3) {
            return jsonReader.mo87266Q();
        }
        if (i3 == 4) {
            return this.f92811b.mo87148a(jsonReader);
        }
        if (i3 == 5) {
            return Boolean.valueOf(jsonReader.mo87274s());
        }
        if (i3 == 6) {
            jsonReader.mo87264J();
            return null;
        }
        throw new IllegalStateException("Unexpected token: " + jsonToken);
    }

    /* JADX INFO: renamed from: h */
    private Object m87306h(JsonReader jsonReader, JsonToken jsonToken) throws IOException {
        int i3 = C123242.f92813a[jsonToken.ordinal()];
        if (i3 == 1) {
            jsonReader.mo87268b();
            return new ArrayList();
        }
        if (i3 != 2) {
            return null;
        }
        jsonReader.mo87269c();
        return new LinkedTreeMap();
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: b */
    public Object mo87095b(JsonReader jsonReader) throws IOException {
        JsonToken jsonTokenMo87267Y = jsonReader.mo87267Y();
        Object objM87306h = m87306h(jsonReader, jsonTokenMo87267Y);
        if (objM87306h == null) {
            return m87305g(jsonReader, jsonTokenMo87267Y);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (jsonReader.mo87273n()) {
                String strMo87278w = objM87306h instanceof Map ? jsonReader.mo87278w() : null;
                JsonToken jsonTokenMo87267Y2 = jsonReader.mo87267Y();
                Object objM87306h2 = m87306h(jsonReader, jsonTokenMo87267Y2);
                boolean z2 = objM87306h2 != null;
                if (objM87306h2 == null) {
                    objM87306h2 = m87305g(jsonReader, jsonTokenMo87267Y2);
                }
                if (objM87306h instanceof List) {
                    ((List) objM87306h).add(objM87306h2);
                } else {
                    ((Map) objM87306h).put(strMo87278w, objM87306h2);
                }
                if (z2) {
                    arrayDeque.addLast(objM87306h);
                    objM87306h = objM87306h2;
                }
            } else {
                if (objM87306h instanceof List) {
                    jsonReader.mo87270h();
                } else {
                    jsonReader.mo87271i();
                }
                if (arrayDeque.isEmpty()) {
                    return objM87306h;
                }
                objM87306h = arrayDeque.removeLast();
            }
        }
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: d */
    public void mo87096d(JsonWriter jsonWriter, Object obj) throws IOException {
        if (obj == null) {
            jsonWriter.mo87294q();
            return;
        }
        TypeAdapter typeAdapterM87085p = this.f92810a.m87085p(obj.getClass());
        if (!(typeAdapterM87085p instanceof ObjectTypeAdapter)) {
            typeAdapterM87085p.mo87096d(jsonWriter, obj);
        } else {
            jsonWriter.mo87288d();
            jsonWriter.mo87290h();
        }
    }
}
