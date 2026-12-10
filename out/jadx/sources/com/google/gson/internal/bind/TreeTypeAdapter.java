package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.C$Gson$Preconditions;
import com.google.gson.internal.Streams;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public final class TreeTypeAdapter<T> extends SerializationDelegatingTypeAdapter<T> {

    /* JADX INFO: renamed from: a */
    private final JsonSerializer f92839a;

    /* JADX INFO: renamed from: b */
    private final JsonDeserializer f92840b;

    /* JADX INFO: renamed from: c */
    final Gson f92841c;

    /* JADX INFO: renamed from: d */
    private final TypeToken f92842d;

    /* JADX INFO: renamed from: e */
    private final TypeAdapterFactory f92843e;

    /* JADX INFO: renamed from: f */
    private final GsonContextImpl f92844f;

    /* JADX INFO: renamed from: g */
    private final boolean f92845g;

    /* JADX INFO: renamed from: h */
    private volatile TypeAdapter f92846h;

    /* JADX INFO: loaded from: classes14.dex */
    private final class GsonContextImpl implements JsonSerializationContext, JsonDeserializationContext {
        private GsonContextImpl() {
        }

        @Override // com.google.gson.JsonDeserializationContext
        /* JADX INFO: renamed from: a */
        public Object mo87122a(JsonElement jsonElement, Type type) {
            return TreeTypeAdapter.this.f92841c.m87077h(jsonElement, type);
        }

        @Override // com.google.gson.JsonSerializationContext
        /* JADX INFO: renamed from: b */
        public JsonElement mo87145b(Object obj) {
            return TreeTypeAdapter.this.f92841c.m87074B(obj);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static final class SingleTypeFactory implements TypeAdapterFactory {

        /* JADX INFO: renamed from: b */
        private final TypeToken f92848b;

        /* JADX INFO: renamed from: c */
        private final boolean f92849c;

        /* JADX INFO: renamed from: d */
        private final Class f92850d;

        /* JADX INFO: renamed from: f */
        private final JsonSerializer f92851f;

        /* JADX INFO: renamed from: g */
        private final JsonDeserializer f92852g;

        SingleTypeFactory(Object obj, TypeToken typeToken, boolean z2, Class cls) {
            JsonSerializer jsonSerializer = obj instanceof JsonSerializer ? (JsonSerializer) obj : null;
            this.f92851f = jsonSerializer;
            JsonDeserializer jsonDeserializer = obj instanceof JsonDeserializer ? (JsonDeserializer) obj : null;
            this.f92852g = jsonDeserializer;
            C$Gson$Preconditions.m87155a((jsonSerializer == null && jsonDeserializer == null) ? false : true);
            this.f92848b = typeToken;
            this.f92849c = z2;
            this.f92850d = cls;
        }

        @Override // com.google.gson.TypeAdapterFactory
        /* JADX INFO: renamed from: a */
        public TypeAdapter mo87154a(Gson gson, TypeToken typeToken) {
            boolean zIsAssignableFrom;
            TypeToken typeToken2 = this.f92848b;
            if (typeToken2 != null) {
                zIsAssignableFrom = typeToken2.equals(typeToken) || (this.f92849c && this.f92848b.m87432d() == typeToken.m87431c());
            } else {
                zIsAssignableFrom = this.f92850d.isAssignableFrom(typeToken.m87431c());
            }
            if (zIsAssignableFrom) {
                return new TreeTypeAdapter(this.f92851f, this.f92852g, gson, typeToken, this);
            }
            return null;
        }
    }

    public TreeTypeAdapter(JsonSerializer jsonSerializer, JsonDeserializer jsonDeserializer, Gson gson, TypeToken typeToken, TypeAdapterFactory typeAdapterFactory) {
        this(jsonSerializer, jsonDeserializer, gson, typeToken, typeAdapterFactory, true);
    }

    public TreeTypeAdapter(JsonSerializer jsonSerializer, JsonDeserializer jsonDeserializer, Gson gson, TypeToken typeToken, TypeAdapterFactory typeAdapterFactory, boolean z2) {
        this.f92844f = new GsonContextImpl();
        this.f92839a = jsonSerializer;
        this.f92840b = jsonDeserializer;
        this.f92841c = gson;
        this.f92842d = typeToken;
        this.f92843e = typeAdapterFactory;
        this.f92845g = z2;
    }

    /* JADX INFO: renamed from: f */
    private TypeAdapter m87324f() {
        TypeAdapter typeAdapter = this.f92846h;
        if (typeAdapter != null) {
            return typeAdapter;
        }
        TypeAdapter typeAdapterM87086q = this.f92841c.m87086q(this.f92843e, this.f92842d);
        this.f92846h = typeAdapterM87086q;
        return typeAdapterM87086q;
    }

    /* JADX INFO: renamed from: g */
    public static TypeAdapterFactory m87325g(TypeToken typeToken, Object obj) {
        return new SingleTypeFactory(obj, typeToken, typeToken.m87432d() == typeToken.m87431c(), null);
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: b */
    public Object mo87095b(JsonReader jsonReader) {
        if (this.f92840b == null) {
            return m87324f().mo87095b(jsonReader);
        }
        JsonElement jsonElementM87232a = Streams.m87232a(jsonReader);
        if (this.f92845g && jsonElementM87232a.m87127k()) {
            return null;
        }
        return this.f92840b.deserialize(jsonElementM87232a, this.f92842d.m87432d(), this.f92844f);
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: d */
    public void mo87096d(JsonWriter jsonWriter, Object obj) throws IOException {
        JsonSerializer jsonSerializer = this.f92839a;
        if (jsonSerializer == null) {
            m87324f().mo87096d(jsonWriter, obj);
        } else if (this.f92845g && obj == null) {
            jsonWriter.mo87294q();
        } else {
            Streams.m87233b(jsonSerializer.serialize(obj, this.f92842d.m87432d(), this.f92844f), jsonWriter);
        }
    }

    @Override // com.google.gson.internal.bind.SerializationDelegatingTypeAdapter
    /* JADX INFO: renamed from: e */
    public TypeAdapter mo87108e() {
        return this.f92839a != null ? this : m87324f();
    }
}
