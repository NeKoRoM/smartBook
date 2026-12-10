package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonStreamContext;
import com.fasterxml.jackson.core.JsonToken;
import java.io.Closeable;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public class MappingIterator<T> implements Iterator<T>, Closeable {

    /* JADX INFO: renamed from: k */
    protected static final MappingIterator f70093k = new MappingIterator(null, null, null, null, false, null);

    /* JADX INFO: renamed from: b */
    protected final JavaType f70094b;

    /* JADX INFO: renamed from: c */
    protected final DeserializationContext f70095c;

    /* JADX INFO: renamed from: d */
    protected final JsonDeserializer f70096d;

    /* JADX INFO: renamed from: f */
    protected final JsonParser f70097f;

    /* JADX INFO: renamed from: g */
    protected final JsonStreamContext f70098g;

    /* JADX INFO: renamed from: h */
    protected final Object f70099h;

    /* JADX INFO: renamed from: i */
    protected final boolean f70100i;

    /* JADX INFO: renamed from: j */
    protected int f70101j;

    protected MappingIterator(JavaType javaType, JsonParser jsonParser, DeserializationContext deserializationContext, JsonDeserializer jsonDeserializer, boolean z2, Object obj) {
        this.f70094b = javaType;
        this.f70097f = jsonParser;
        this.f70095c = deserializationContext;
        this.f70096d = jsonDeserializer;
        this.f70100i = z2;
        if (obj == null) {
            this.f70099h = null;
        } else {
            this.f70099h = obj;
        }
        if (jsonParser == null) {
            this.f70098g = null;
            this.f70101j = 0;
            return;
        }
        JsonStreamContext jsonStreamContextMo62006b0 = jsonParser.mo62006b0();
        if (z2 && jsonParser.mo61999W0()) {
            jsonParser.mo62010g();
        } else {
            JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
            if (jsonTokenMo62014i == JsonToken.START_OBJECT || jsonTokenMo62014i == JsonToken.START_ARRAY) {
                jsonStreamContextMo62006b0 = jsonStreamContextMo62006b0.mo62060e();
            }
        }
        this.f70098g = jsonStreamContextMo62006b0;
        this.f70101j = 2;
    }

    /* JADX INFO: renamed from: a */
    protected Object m63187a(IOException iOException) {
        throw new RuntimeException(iOException.getMessage(), iOException);
    }

    /* JADX INFO: renamed from: b */
    protected Object m63188b(JsonMappingException jsonMappingException) {
        throw new RuntimeJsonMappingException(jsonMappingException.getMessage(), jsonMappingException);
    }

    /* JADX INFO: renamed from: c */
    protected void m63189c() {
        JsonParser jsonParser = this.f70097f;
        if (jsonParser.mo62006b0() == this.f70098g) {
            return;
        }
        while (true) {
            JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
            if (jsonTokenMo62019j1 == JsonToken.END_ARRAY || jsonTokenMo62019j1 == JsonToken.END_OBJECT) {
                if (jsonParser.mo62006b0() == this.f70098g) {
                    jsonParser.mo62010g();
                    return;
                }
            } else if (jsonTokenMo62019j1 == JsonToken.START_ARRAY || jsonTokenMo62019j1 == JsonToken.START_OBJECT) {
                jsonParser.mo61985B1();
            } else if (jsonTokenMo62019j1 == null) {
                return;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f70101j != 0) {
            this.f70101j = 0;
            JsonParser jsonParser = this.f70097f;
            if (jsonParser != null) {
                jsonParser.close();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    protected Object m63190d() {
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: e */
    public boolean m63191e() {
        JsonToken jsonTokenMo62019j1;
        int i3 = this.f70101j;
        if (i3 == 0) {
            return false;
        }
        if (i3 == 1) {
            m63189c();
        } else if (i3 != 2) {
            return true;
        }
        JsonParser jsonParser = this.f70097f;
        if (jsonParser == null) {
            return false;
        }
        if (jsonParser.mo62014i() != null || ((jsonTokenMo62019j1 = this.f70097f.mo62019j1()) != null && jsonTokenMo62019j1 != JsonToken.END_ARRAY)) {
            this.f70101j = 3;
            return true;
        }
        this.f70101j = 0;
        if (this.f70100i) {
            this.f70097f.close();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public Object m63192g() {
        Object objDeserialize;
        int i3 = this.f70101j;
        if (i3 == 0) {
            return m63190d();
        }
        int i4 = 2;
        i4 = 1;
        if ((i3 == i4 || i3 == i4) && !m63191e()) {
            return m63190d();
        }
        try {
            Object obj = this.f70099h;
            if (obj == null) {
                objDeserialize = this.f70096d.deserialize(this.f70097f, this.f70095c);
            } else {
                this.f70096d.deserialize(this.f70097f, this.f70095c, obj);
                objDeserialize = this.f70099h;
            }
            return objDeserialize;
        } finally {
            this.f70101j = i4;
            this.f70097f.mo62010g();
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        try {
            return m63191e();
        } catch (JsonMappingException e3) {
            return ((Boolean) m63188b(e3)).booleanValue();
        } catch (IOException e4) {
            return ((Boolean) m63187a(e4)).booleanValue();
        }
    }

    @Override // java.util.Iterator
    public Object next() {
        try {
            return m63192g();
        } catch (JsonMappingException e3) {
            return m63188b(e3);
        } catch (IOException e4) {
            return m63187a(e4);
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
