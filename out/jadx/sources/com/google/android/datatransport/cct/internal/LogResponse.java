package com.google.android.datatransport.cct.internal;

import android.util.JsonReader;
import android.util.JsonToken;
import com.google.auto.value.AutoValue;
import java.io.IOException;
import java.io.Reader;

/* JADX INFO: loaded from: classes7.dex */
@AutoValue
public abstract class LogResponse {
    /* JADX INFO: renamed from: a */
    static LogResponse m66730a(long j3) {
        return new AutoValue_LogResponse(j3);
    }

    /* JADX INFO: renamed from: b */
    public static LogResponse m66731b(Reader reader) throws IOException {
        JsonReader jsonReader = new JsonReader(reader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    if (jsonReader.peek() == JsonToken.STRING) {
                        LogResponse logResponseM66730a = m66730a(Long.parseLong(jsonReader.nextString()));
                        jsonReader.close();
                        return logResponseM66730a;
                    }
                    LogResponse logResponseM66730a2 = m66730a(jsonReader.nextLong());
                    jsonReader.close();
                    return logResponseM66730a2;
                }
                jsonReader.skipValue();
            }
            throw new IOException("Response is missing nextRequestWaitMillis field.");
        } catch (Throwable th) {
            jsonReader.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract long mo66711c();
}
