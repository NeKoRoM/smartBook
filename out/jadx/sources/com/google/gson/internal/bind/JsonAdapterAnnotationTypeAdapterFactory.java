package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonSerializer;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.reflect.TypeToken;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes10.dex */
public final class JsonAdapterAnnotationTypeAdapterFactory implements TypeAdapterFactory {

    /* JADX INFO: renamed from: d */
    private static final TypeAdapterFactory f92783d;

    /* JADX INFO: renamed from: f */
    private static final TypeAdapterFactory f92784f;

    /* JADX INFO: renamed from: b */
    private final ConstructorConstructor f92785b;

    /* JADX INFO: renamed from: c */
    private final ConcurrentMap f92786c = new ConcurrentHashMap();

    /* JADX INFO: loaded from: classes12.dex */
    private static class DummyTypeAdapterFactory implements TypeAdapterFactory {
        private DummyTypeAdapterFactory() {
        }

        @Override // com.google.gson.TypeAdapterFactory
        /* JADX INFO: renamed from: a */
        public TypeAdapter mo87154a(Gson gson, TypeToken typeToken) {
            throw new AssertionError("Factory should not be used");
        }
    }

    static {
        f92783d = new DummyTypeAdapterFactory();
        f92784f = new DummyTypeAdapterFactory();
    }

    public JsonAdapterAnnotationTypeAdapterFactory(ConstructorConstructor constructorConstructor) {
        this.f92785b = constructorConstructor;
    }

    /* JADX INFO: renamed from: b */
    private static Object m87250b(ConstructorConstructor constructorConstructor, Class cls) {
        return constructorConstructor.m87183b(TypeToken.m87426a(cls)).mo87184a();
    }

    /* JADX INFO: renamed from: c */
    private static JsonAdapter m87251c(Class cls) {
        return (JsonAdapter) cls.getAnnotation(JsonAdapter.class);
    }

    /* JADX INFO: renamed from: f */
    private TypeAdapterFactory m87252f(Class cls, TypeAdapterFactory typeAdapterFactory) {
        TypeAdapterFactory typeAdapterFactory2 = (TypeAdapterFactory) this.f92786c.putIfAbsent(cls, typeAdapterFactory);
        return typeAdapterFactory2 != null ? typeAdapterFactory2 : typeAdapterFactory;
    }

    @Override // com.google.gson.TypeAdapterFactory
    /* JADX INFO: renamed from: a */
    public TypeAdapter mo87154a(Gson gson, TypeToken typeToken) {
        JsonAdapter jsonAdapterM87251c = m87251c(typeToken.m87431c());
        if (jsonAdapterM87251c == null) {
            return null;
        }
        return m87253d(this.f92785b, gson, typeToken, jsonAdapterM87251c, true);
    }

    /* JADX INFO: renamed from: d */
    TypeAdapter m87253d(ConstructorConstructor constructorConstructor, Gson gson, TypeToken typeToken, JsonAdapter jsonAdapter, boolean z2) {
        TypeAdapter treeTypeAdapter;
        Object objM87250b = m87250b(constructorConstructor, jsonAdapter.value());
        boolean zNullSafe = jsonAdapter.nullSafe();
        if (objM87250b instanceof TypeAdapter) {
            treeTypeAdapter = (TypeAdapter) objM87250b;
        } else if (objM87250b instanceof TypeAdapterFactory) {
            TypeAdapterFactory typeAdapterFactoryM87252f = (TypeAdapterFactory) objM87250b;
            if (z2) {
                typeAdapterFactoryM87252f = m87252f(typeToken.m87431c(), typeAdapterFactoryM87252f);
            }
            treeTypeAdapter = typeAdapterFactoryM87252f.mo87154a(gson, typeToken);
        } else {
            boolean z3 = objM87250b instanceof JsonSerializer;
            if (!z3 && !(objM87250b instanceof JsonDeserializer)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objM87250b.getClass().getName() + " as a @JsonAdapter for " + typeToken.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            treeTypeAdapter = new TreeTypeAdapter(z3 ? (JsonSerializer) objM87250b : null, objM87250b instanceof JsonDeserializer ? (JsonDeserializer) objM87250b : null, gson, typeToken, z2 ? f92783d : f92784f, zNullSafe);
            zNullSafe = false;
        }
        return (treeTypeAdapter == null || !zNullSafe) ? treeTypeAdapter : treeTypeAdapter.m87152a();
    }

    /* JADX INFO: renamed from: e */
    public boolean m87254e(TypeToken typeToken, TypeAdapterFactory typeAdapterFactory) {
        Objects.requireNonNull(typeToken);
        Objects.requireNonNull(typeAdapterFactory);
        if (typeAdapterFactory == f92783d) {
            return true;
        }
        Class clsM87431c = typeToken.m87431c();
        TypeAdapterFactory typeAdapterFactory2 = (TypeAdapterFactory) this.f92786c.get(clsM87431c);
        if (typeAdapterFactory2 != null) {
            return typeAdapterFactory2 == typeAdapterFactory;
        }
        JsonAdapter jsonAdapterM87251c = m87251c(clsM87431c);
        if (jsonAdapterM87251c == null) {
            return false;
        }
        Class clsValue = jsonAdapterM87251c.value();
        return TypeAdapterFactory.class.isAssignableFrom(clsValue) && m87252f(clsM87431c, (TypeAdapterFactory) m87250b(this.f92785b, clsValue)) == typeAdapterFactory;
    }
}
