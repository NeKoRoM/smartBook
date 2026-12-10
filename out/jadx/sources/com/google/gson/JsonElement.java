package com.google.gson;

import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes11.dex */
public abstract class JsonElement {
    /* JADX INFO: renamed from: b */
    public int mo87117b() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: d */
    public JsonArray m87123d() {
        if (m87126j()) {
            return (JsonArray) this;
        }
        throw new IllegalStateException("Not a JSON Array: " + this);
    }

    /* JADX INFO: renamed from: e */
    public JsonObject m87124e() {
        if (m87128l()) {
            return (JsonObject) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    /* JADX INFO: renamed from: f */
    public JsonPrimitive m87125f() {
        if (m87129m()) {
            return (JsonPrimitive) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    /* JADX INFO: renamed from: g */
    public long mo87118g() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: h */
    public String mo87119h() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: j */
    public boolean m87126j() {
        return this instanceof JsonArray;
    }

    /* JADX INFO: renamed from: k */
    public boolean m87127k() {
        return this instanceof JsonNull;
    }

    /* JADX INFO: renamed from: l */
    public boolean m87128l() {
        return this instanceof JsonObject;
    }

    /* JADX INFO: renamed from: m */
    public boolean m87129m() {
        return this instanceof JsonPrimitive;
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            JsonWriter jsonWriter = new JsonWriter(stringWriter);
            jsonWriter.m87468J(Strictness.LENIENT);
            Streams.m87233b(this, jsonWriter);
            return stringWriter.toString();
        } catch (IOException e3) {
            throw new AssertionError(e3);
        }
    }
}
