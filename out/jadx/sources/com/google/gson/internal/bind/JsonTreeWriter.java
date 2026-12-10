package com.google.gson.internal.bind;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class JsonTreeWriter extends JsonWriter {

    /* JADX INFO: renamed from: t */
    private static final Writer f92794t = new Writer() { // from class: com.google.gson.internal.bind.JsonTreeWriter.1
        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i3, int i4) {
            throw new AssertionError();
        }
    };

    /* JADX INFO: renamed from: u */
    private static final JsonPrimitive f92795u = new JsonPrimitive("closed");

    /* JADX INFO: renamed from: q */
    private final List f92796q;

    /* JADX INFO: renamed from: r */
    private String f92797r;

    /* JADX INFO: renamed from: s */
    private JsonElement f92798s;

    public JsonTreeWriter() {
        super(f92794t);
        this.f92796q = new ArrayList();
        this.f92798s = JsonNull.f92665b;
    }

    /* JADX INFO: renamed from: k0 */
    private JsonElement m87280k0() {
        List list = this.f92796q;
        return (JsonElement) list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: l0 */
    private void m87281l0(JsonElement jsonElement) {
        if (this.f92797r != null) {
            if (!jsonElement.m87127k() || m87469i()) {
                ((JsonObject) m87280k0()).m87130n(this.f92797r, jsonElement);
            }
            this.f92797r = null;
            return;
        }
        if (this.f92796q.isEmpty()) {
            this.f92798s = jsonElement;
            return;
        }
        JsonElement jsonElementM87280k0 = m87280k0();
        if (!(jsonElementM87280k0 instanceof JsonArray)) {
            throw new IllegalStateException();
        }
        ((JsonArray) jsonElementM87280k0).m87120n(jsonElement);
    }

    @Override // com.google.gson.stream.JsonWriter
    /* JADX INFO: renamed from: Q */
    public JsonWriter mo87282Q(double d3) {
        if (m87472l() || !(Double.isNaN(d3) || Double.isInfinite(d3))) {
            m87281l0(new JsonPrimitive(Double.valueOf(d3)));
            return this;
        }
        throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d3);
    }

    @Override // com.google.gson.stream.JsonWriter
    /* JADX INFO: renamed from: W */
    public JsonWriter mo87283W(long j3) {
        m87281l0(new JsonPrimitive(Long.valueOf(j3)));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    /* JADX INFO: renamed from: Y */
    public JsonWriter mo87284Y(Boolean bool) {
        if (bool == null) {
            return mo87294q();
        }
        m87281l0(new JsonPrimitive(bool));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    /* JADX INFO: renamed from: Z */
    public JsonWriter mo87285Z(Number number) {
        if (number == null) {
            return mo87294q();
        }
        if (!m87472l()) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        m87281l0(new JsonPrimitive(number));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    /* JADX INFO: renamed from: b0 */
    public JsonWriter mo87286b0(String str) {
        if (str == null) {
            return mo87294q();
        }
        m87281l0(new JsonPrimitive(str));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    /* JADX INFO: renamed from: c */
    public JsonWriter mo87287c() {
        JsonArray jsonArray = new JsonArray();
        m87281l0(jsonArray);
        this.f92796q.add(jsonArray);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f92796q.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.f92796q.add(f92795u);
    }

    @Override // com.google.gson.stream.JsonWriter
    /* JADX INFO: renamed from: d */
    public JsonWriter mo87288d() {
        JsonObject jsonObject = new JsonObject();
        m87281l0(jsonObject);
        this.f92796q.add(jsonObject);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter, java.io.Flushable
    public void flush() {
    }

    @Override // com.google.gson.stream.JsonWriter
    /* JADX INFO: renamed from: g */
    public JsonWriter mo87289g() {
        if (this.f92796q.isEmpty() || this.f92797r != null) {
            throw new IllegalStateException();
        }
        if (!(m87280k0() instanceof JsonArray)) {
            throw new IllegalStateException();
        }
        List list = this.f92796q;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    /* JADX INFO: renamed from: h */
    public JsonWriter mo87290h() {
        if (this.f92796q.isEmpty() || this.f92797r != null) {
            throw new IllegalStateException();
        }
        if (!(m87280k0() instanceof JsonObject)) {
            throw new IllegalStateException();
        }
        List list = this.f92796q;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    /* JADX INFO: renamed from: h0 */
    public JsonWriter mo87291h0(boolean z2) {
        m87281l0(new JsonPrimitive(Boolean.valueOf(z2)));
        return this;
    }

    /* JADX INFO: renamed from: j0 */
    public JsonElement m87292j0() {
        if (this.f92796q.isEmpty()) {
            return this.f92798s;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f92796q);
    }

    @Override // com.google.gson.stream.JsonWriter
    /* JADX INFO: renamed from: n */
    public JsonWriter mo87293n(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f92796q.isEmpty() || this.f92797r != null) {
            throw new IllegalStateException("Did not expect a name");
        }
        if (!(m87280k0() instanceof JsonObject)) {
            throw new IllegalStateException("Please begin an object before writing a name.");
        }
        this.f92797r = str;
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    /* JADX INFO: renamed from: q */
    public JsonWriter mo87294q() {
        m87281l0(JsonNull.f92665b);
        return this;
    }
}
