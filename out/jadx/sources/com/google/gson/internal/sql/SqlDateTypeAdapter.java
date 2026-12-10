package com.google.gson.internal.sql;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes10.dex */
final class SqlDateTypeAdapter extends TypeAdapter<Date> {

    /* JADX INFO: renamed from: b */
    static final TypeAdapterFactory f92932b = new TypeAdapterFactory() { // from class: com.google.gson.internal.sql.SqlDateTypeAdapter.1
        @Override // com.google.gson.TypeAdapterFactory
        /* JADX INFO: renamed from: a */
        public TypeAdapter mo87154a(Gson gson, TypeToken typeToken) {
            if (typeToken.m87431c() == Date.class) {
                return new SqlDateTypeAdapter();
            }
            return null;
        }
    };

    /* JADX INFO: renamed from: a */
    private final DateFormat f92933a;

    private SqlDateTypeAdapter() {
        this.f92933a = new SimpleDateFormat("MMM d, yyyy");
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Date mo87095b(JsonReader jsonReader) throws IOException {
        Date date;
        if (jsonReader.mo87267Y() == JsonToken.NULL) {
            jsonReader.mo87264J();
            return null;
        }
        String strMo87266Q = jsonReader.mo87266Q();
        synchronized (this) {
            TimeZone timeZone = this.f92933a.getTimeZone();
            try {
                try {
                    date = new Date(this.f92933a.parse(strMo87266Q).getTime());
                    this.f92933a.setTimeZone(timeZone);
                } catch (ParseException e3) {
                    throw new JsonSyntaxException("Failed parsing '" + strMo87266Q + "' as SQL Date; at path " + jsonReader.mo87272l(), e3);
                }
            } catch (Throwable th) {
                this.f92933a.setTimeZone(timeZone);
                throw th;
            }
        }
        return date;
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void mo87096d(JsonWriter jsonWriter, Date date) throws IOException {
        String str;
        if (date == null) {
            jsonWriter.mo87294q();
            return;
        }
        synchronized (this) {
            str = this.f92933a.format((java.util.Date) date);
        }
        jsonWriter.mo87286b0(str);
    }
}
