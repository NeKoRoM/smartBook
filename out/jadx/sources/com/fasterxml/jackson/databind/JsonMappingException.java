package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.Closeable;
import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedList;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes13.dex */
public class JsonMappingException extends DatabindException {

    /* JADX INFO: renamed from: c */
    protected LinkedList f70051c;

    /* JADX INFO: renamed from: d */
    protected transient Closeable f70052d;

    /* JADX INFO: loaded from: classes14.dex */
    public static class Reference implements Serializable {

        /* JADX INFO: renamed from: b */
        protected transient Object f70053b;

        /* JADX INFO: renamed from: c */
        protected String f70054c;

        /* JADX INFO: renamed from: d */
        protected int f70055d;

        /* JADX INFO: renamed from: f */
        protected String f70056f;

        public Reference(Object obj, int i3) {
            this.f70053b = obj;
            this.f70055d = i3;
        }

        public Reference(Object obj, String str) {
            this.f70055d = -1;
            this.f70053b = obj;
            if (str == null) {
                throw new NullPointerException("Cannot pass null fieldName");
            }
            this.f70054c = str;
        }

        /* JADX INFO: renamed from: a */
        public String m63155a() {
            if (this.f70056f == null) {
                StringBuilder sb = new StringBuilder();
                Object obj = this.f70053b;
                if (obj != null) {
                    Class<?> componentType = obj instanceof Class ? (Class) obj : obj.getClass();
                    int i3 = 0;
                    while (componentType.isArray()) {
                        componentType = componentType.getComponentType();
                        i3++;
                    }
                    sb.append(componentType.getName());
                    while (true) {
                        i3--;
                        if (i3 < 0) {
                            break;
                        }
                        sb.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
                    }
                } else {
                    sb.append("UNKNOWN");
                }
                sb.append('[');
                if (this.f70054c != null) {
                    sb.append('\"');
                    sb.append(this.f70054c);
                    sb.append('\"');
                } else {
                    int i4 = this.f70055d;
                    if (i4 >= 0) {
                        sb.append(i4);
                    } else {
                        sb.append('?');
                    }
                }
                sb.append(']');
                this.f70056f = sb.toString();
            }
            return this.f70056f;
        }

        public String toString() {
            return m63155a();
        }
    }

    public JsonMappingException(Closeable closeable, String str) {
        super(str);
        this.f70052d = closeable;
        if (closeable instanceof JsonParser) {
            this.f69461b = ((JsonParser) closeable).mo62035s0();
        }
    }

    public JsonMappingException(Closeable closeable, String str, JsonLocation jsonLocation) {
        super(str, jsonLocation);
        this.f70052d = closeable;
    }

    public JsonMappingException(Closeable closeable, String str, Throwable th) {
        super(str, th);
        this.f70052d = closeable;
        if (th instanceof JacksonException) {
            this.f69461b = ((JacksonException) th).mo61867a();
        } else if (closeable instanceof JsonParser) {
            this.f69461b = ((JsonParser) closeable).mo62035s0();
        }
    }

    /* JADX INFO: renamed from: i */
    public static JsonMappingException m63141i(JsonGenerator jsonGenerator, String str) {
        return new JsonMappingException(jsonGenerator, str, (Throwable) null);
    }

    /* JADX INFO: renamed from: j */
    public static JsonMappingException m63142j(JsonGenerator jsonGenerator, String str, Throwable th) {
        return new JsonMappingException(jsonGenerator, str, th);
    }

    /* JADX INFO: renamed from: k */
    public static JsonMappingException m63143k(JsonParser jsonParser, String str) {
        return new JsonMappingException(jsonParser, str);
    }

    /* JADX INFO: renamed from: m */
    public static JsonMappingException m63144m(JsonParser jsonParser, String str, Throwable th) {
        return new JsonMappingException(jsonParser, str, th);
    }

    /* JADX INFO: renamed from: n */
    public static JsonMappingException m63145n(DeserializationContext deserializationContext, String str) {
        return new JsonMappingException(deserializationContext.m63059Y(), str);
    }

    /* JADX INFO: renamed from: o */
    public static JsonMappingException m63146o(IOException iOException) {
        return new JsonMappingException(null, String.format("Unexpected IOException (of type %s): %s", iOException.getClass().getName(), ClassUtil.m65536o(iOException)));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0043  */
    /* JADX INFO: renamed from: s */
    public static JsonMappingException m63147s(Throwable th, Reference reference) {
        Closeable closeable;
        JsonMappingException jsonMappingException;
        if (th instanceof JsonMappingException) {
            jsonMappingException = (JsonMappingException) th;
        } else {
            String strM65536o = ClassUtil.m65536o(th);
            if (strM65536o == null || strM65536o.isEmpty()) {
                strM65536o = "(was " + th.getClass().getName() + ")";
            }
            if (th instanceof JacksonException) {
                Object objMo61869c = ((JacksonException) th).mo61869c();
                if (objMo61869c instanceof Closeable) {
                    closeable = (Closeable) objMo61869c;
                } else {
                    closeable = null;
                }
            } else {
                closeable = null;
            }
            jsonMappingException = new JsonMappingException(closeable, strM65536o, th);
        }
        jsonMappingException.m63153q(reference);
        return jsonMappingException;
    }

    /* JADX INFO: renamed from: t */
    public static JsonMappingException m63148t(Throwable th, Object obj, int i3) {
        return m63147s(th, new Reference(obj, i3));
    }

    /* JADX INFO: renamed from: u */
    public static JsonMappingException m63149u(Throwable th, Object obj, String str) {
        return m63147s(th, new Reference(obj, str));
    }

    @Override // com.fasterxml.jackson.core.JsonProcessingException, com.fasterxml.jackson.core.JacksonException
    /* JADX INFO: renamed from: c */
    public Object mo61869c() {
        return this.f70052d;
    }

    @Override // com.fasterxml.jackson.databind.DatabindException
    /* JADX INFO: renamed from: e */
    public void mo62990e(Object obj, String str) {
        m63153q(new Reference(obj, str));
    }

    /* JADX INFO: renamed from: f */
    protected void m63150f(StringBuilder sb) {
        LinkedList linkedList = this.f70051c;
        if (linkedList == null) {
            return;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            sb.append(((Reference) it.next()).toString());
            if (it.hasNext()) {
                sb.append("->");
            }
        }
    }

    /* JADX INFO: renamed from: g */
    protected String m63151g() {
        String message = super.getMessage();
        if (this.f70051c == null) {
            return message;
        }
        StringBuilder sb = message == null ? new StringBuilder() : new StringBuilder(message);
        sb.append(" (through reference chain: ");
        StringBuilder sbM63152p = m63152p(sb);
        sbM63152p.append(')');
        return sbM63152p.toString();
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return m63151g();
    }

    @Override // com.fasterxml.jackson.core.JsonProcessingException, java.lang.Throwable
    public String getMessage() {
        return m63151g();
    }

    /* JADX INFO: renamed from: p */
    public StringBuilder m63152p(StringBuilder sb) {
        m63150f(sb);
        return sb;
    }

    /* JADX INFO: renamed from: q */
    public void m63153q(Reference reference) {
        if (this.f70051c == null) {
            this.f70051c = new LinkedList();
        }
        if (this.f70051c.size() < 1000) {
            this.f70051c.addFirst(reference);
        }
    }

    /* JADX INFO: renamed from: r */
    public JsonMappingException m63154r(Throwable th) {
        initCause(th);
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonProcessingException, java.lang.Throwable
    public String toString() {
        return getClass().getName() + ": " + getMessage();
    }
}
