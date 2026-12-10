package com.google.gson;

import com.google.gson.internal.bind.JsonTreeWriter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class TypeAdapter<T> {
    /* JADX INFO: renamed from: a */
    public final TypeAdapter m87152a() {
        return new TypeAdapter<T>() { // from class: com.google.gson.TypeAdapter.1
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: b */
            public Object mo87095b(JsonReader jsonReader) throws IOException {
                if (jsonReader.mo87267Y() != JsonToken.NULL) {
                    return TypeAdapter.this.mo87095b(jsonReader);
                }
                jsonReader.mo87264J();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: d */
            public void mo87096d(JsonWriter jsonWriter, Object obj) throws IOException {
                if (obj == null) {
                    jsonWriter.mo87294q();
                } else {
                    TypeAdapter.this.mo87096d(jsonWriter, obj);
                }
            }
        };
    }

    /* JADX INFO: renamed from: b */
    public abstract Object mo87095b(JsonReader jsonReader);

    /* JADX INFO: renamed from: c */
    public final JsonElement m87153c(Object obj) {
        try {
            JsonTreeWriter jsonTreeWriter = new JsonTreeWriter();
            mo87096d(jsonTreeWriter, obj);
            return jsonTreeWriter.m87292j0();
        } catch (IOException e3) {
            throw new JsonIOException(e3);
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo87096d(JsonWriter jsonWriter, Object obj);
}
