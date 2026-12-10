package com.google.gson;

import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/* JADX INFO: loaded from: classes4.dex */
public final class JsonParser {
    /* JADX INFO: renamed from: a */
    public static JsonElement m87133a(JsonReader jsonReader) {
        Strictness strictnessM87454m = jsonReader.m87454m();
        if (strictnessM87454m == Strictness.LEGACY_STRICT) {
            jsonReader.m87453j0(Strictness.LENIENT);
        }
        try {
            try {
                JsonElement jsonElementM87232a = Streams.m87232a(jsonReader);
                jsonReader.m87453j0(strictnessM87454m);
                return jsonElementM87232a;
            } catch (OutOfMemoryError e3) {
                throw new JsonParseException("Failed parsing JSON source: " + jsonReader + " to Json", e3);
            } catch (StackOverflowError e4) {
                throw new JsonParseException("Failed parsing JSON source: " + jsonReader + " to Json", e4);
            }
        } catch (Throwable th) {
            jsonReader.m87453j0(strictnessM87454m);
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public static JsonElement m87134b(Reader reader) {
        try {
            JsonReader jsonReader = new JsonReader(reader);
            JsonElement jsonElementM87133a = m87133a(jsonReader);
            if (!jsonElementM87133a.m87127k() && jsonReader.mo87267Y() != JsonToken.END_DOCUMENT) {
                throw new JsonSyntaxException("Did not consume the entire document.");
            }
            return jsonElementM87133a;
        } catch (MalformedJsonException e3) {
            throw new JsonSyntaxException(e3);
        } catch (IOException e4) {
            throw new JsonIOException(e4);
        } catch (NumberFormatException e5) {
            throw new JsonSyntaxException(e5);
        }
    }

    /* JADX INFO: renamed from: c */
    public static JsonElement m87135c(String str) {
        return m87134b(new StringReader(str));
    }
}
