package com.google.gson.internal.sql;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.sql.Timestamp;
import java.util.Date;

/* JADX INFO: loaded from: classes9.dex */
class SqlTimestampTypeAdapter extends TypeAdapter<Timestamp> {

    /* JADX INFO: renamed from: b */
    static final TypeAdapterFactory f92936b = new TypeAdapterFactory() { // from class: com.google.gson.internal.sql.SqlTimestampTypeAdapter.1
        @Override // com.google.gson.TypeAdapterFactory
        /* JADX INFO: renamed from: a */
        public TypeAdapter mo87154a(Gson gson, TypeToken typeToken) {
            if (typeToken.m87431c() == Timestamp.class) {
                return new SqlTimestampTypeAdapter(gson.m87085p(Date.class));
            }
            return null;
        }
    };

    /* JADX INFO: renamed from: a */
    private final TypeAdapter f92937a;

    private SqlTimestampTypeAdapter(TypeAdapter typeAdapter) {
        this.f92937a = typeAdapter;
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Timestamp mo87095b(JsonReader jsonReader) {
        Date date = (Date) this.f92937a.mo87095b(jsonReader);
        if (date != null) {
            return new Timestamp(date.getTime());
        }
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void mo87096d(JsonWriter jsonWriter, Timestamp timestamp) {
        this.f92937a.mo87096d(jsonWriter, timestamp);
    }
}
