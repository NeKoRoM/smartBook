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
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes6.dex */
final class SqlTimeTypeAdapter extends TypeAdapter<Time> {

    /* JADX INFO: renamed from: b */
    static final TypeAdapterFactory f92934b = new TypeAdapterFactory() { // from class: com.google.gson.internal.sql.SqlTimeTypeAdapter.1
        @Override // com.google.gson.TypeAdapterFactory
        /* JADX INFO: renamed from: a */
        public TypeAdapter mo87154a(Gson gson, TypeToken typeToken) {
            if (typeToken.m87431c() == Time.class) {
                return new SqlTimeTypeAdapter();
            }
            return null;
        }
    };

    /* JADX INFO: renamed from: a */
    private final DateFormat f92935a;

    private SqlTimeTypeAdapter() {
        this.f92935a = new SimpleDateFormat("hh:mm:ss a");
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Time mo87095b(JsonReader jsonReader) throws IOException {
        Time time;
        if (jsonReader.mo87267Y() == JsonToken.NULL) {
            jsonReader.mo87264J();
            return null;
        }
        String strMo87266Q = jsonReader.mo87266Q();
        synchronized (this) {
            TimeZone timeZone = this.f92935a.getTimeZone();
            try {
                try {
                    time = new Time(this.f92935a.parse(strMo87266Q).getTime());
                    this.f92935a.setTimeZone(timeZone);
                } catch (ParseException e3) {
                    throw new JsonSyntaxException("Failed parsing '" + strMo87266Q + "' as SQL Time; at path " + jsonReader.mo87272l(), e3);
                }
            } catch (Throwable th) {
                this.f92935a.setTimeZone(timeZone);
                throw th;
            }
        }
        return time;
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void mo87096d(JsonWriter jsonWriter, Time time) throws IOException {
        String str;
        if (time == null) {
            jsonWriter.mo87294q();
            return;
        }
        synchronized (this) {
            str = this.f92935a.format((Date) time);
        }
        jsonWriter.mo87286b0(str);
    }
}
