package com.google.gson.internal.bind;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public final class JsonTreeReader extends JsonReader {

    /* JADX INFO: renamed from: v */
    private static final Reader f92787v = new Reader() { // from class: com.google.gson.internal.bind.JsonTreeReader.1
        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i3, int i4) {
            throw new AssertionError();
        }
    };

    /* JADX INFO: renamed from: w */
    private static final Object f92788w = new Object();

    /* JADX INFO: renamed from: r */
    private Object[] f92789r;

    /* JADX INFO: renamed from: s */
    private int f92790s;

    /* JADX INFO: renamed from: t */
    private String[] f92791t;

    /* JADX INFO: renamed from: u */
    private int[] f92792u;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.JsonTreeReader$2 */
    /* JADX INFO: loaded from: classes14.dex */
    static /* synthetic */ class C123192 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f92793a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f92793a = iArr;
            try {
                iArr[JsonToken.NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f92793a[JsonToken.END_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f92793a[JsonToken.END_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f92793a[JsonToken.END_DOCUMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public JsonTreeReader(JsonElement jsonElement) {
        super(f92787v);
        this.f92789r = new Object[32];
        this.f92790s = 0;
        this.f92791t = new String[32];
        this.f92792u = new int[32];
        m87259L0(jsonElement);
    }

    /* JADX INFO: renamed from: B0 */
    private void m87255B0(JsonToken jsonToken) {
        if (mo87267Y() == jsonToken) {
            return;
        }
        throw new IllegalStateException("Expected " + jsonToken + " but was " + mo87267Y() + m87261r());
    }

    /* JADX INFO: renamed from: F0 */
    private String m87256F0(boolean z2) {
        m87255B0(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m87257G0()).next();
        String str = (String) entry.getKey();
        this.f92791t[this.f92790s - 1] = z2 ? "<skipped>" : str;
        m87259L0(entry.getValue());
        return str;
    }

    /* JADX INFO: renamed from: G0 */
    private Object m87257G0() {
        return this.f92789r[this.f92790s - 1];
    }

    /* JADX INFO: renamed from: H0 */
    private Object m87258H0() {
        Object[] objArr = this.f92789r;
        int i3 = this.f92790s - 1;
        this.f92790s = i3;
        Object obj = objArr[i3];
        objArr[i3] = null;
        return obj;
    }

    /* JADX INFO: renamed from: L0 */
    private void m87259L0(Object obj) {
        int i3 = this.f92790s;
        Object[] objArr = this.f92789r;
        if (i3 == objArr.length) {
            int i4 = i3 * 2;
            this.f92789r = Arrays.copyOf(objArr, i4);
            this.f92792u = Arrays.copyOf(this.f92792u, i4);
            this.f92791t = (String[]) Arrays.copyOf(this.f92791t, i4);
        }
        Object[] objArr2 = this.f92789r;
        int i5 = this.f92790s;
        this.f92790s = i5 + 1;
        objArr2[i5] = obj;
    }

    /* JADX INFO: renamed from: k */
    private String m87260k(boolean z2) {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i3 = 0;
        while (true) {
            int i4 = this.f92790s;
            if (i3 >= i4) {
                return sb.toString();
            }
            Object[] objArr = this.f92789r;
            Object obj = objArr[i3];
            if (obj instanceof JsonArray) {
                i3++;
                if (i3 < i4 && (objArr[i3] instanceof Iterator)) {
                    int i5 = this.f92792u[i3];
                    if (z2 && i5 > 0 && (i3 == i4 - 1 || i3 == i4 - 2)) {
                        i5--;
                    }
                    sb.append('[');
                    sb.append(i5);
                    sb.append(']');
                }
            } else if ((obj instanceof JsonObject) && (i3 = i3 + 1) < i4 && (objArr[i3] instanceof Iterator)) {
                sb.append('.');
                String str = this.f92791t[i3];
                if (str != null) {
                    sb.append(str);
                }
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: r */
    private String m87261r() {
        return " at path " + mo87263F();
    }

    /* JADX INFO: renamed from: D0 */
    JsonElement m87262D0() throws MalformedJsonException {
        JsonToken jsonTokenMo87267Y = mo87267Y();
        if (jsonTokenMo87267Y != JsonToken.NAME && jsonTokenMo87267Y != JsonToken.END_ARRAY && jsonTokenMo87267Y != JsonToken.END_OBJECT && jsonTokenMo87267Y != JsonToken.END_DOCUMENT) {
            JsonElement jsonElement = (JsonElement) m87257G0();
            mo87279w0();
            return jsonElement;
        }
        throw new IllegalStateException("Unexpected " + jsonTokenMo87267Y + " when reading a JsonElement.");
    }

    @Override // com.google.gson.stream.JsonReader
    /* JADX INFO: renamed from: F */
    public String mo87263F() {
        return m87260k(false);
    }

    @Override // com.google.gson.stream.JsonReader
    /* JADX INFO: renamed from: J */
    public void mo87264J() {
        m87255B0(JsonToken.NULL);
        m87258H0();
        int i3 = this.f92790s;
        if (i3 > 0) {
            int[] iArr = this.f92792u;
            int i4 = i3 - 1;
            iArr[i4] = iArr[i4] + 1;
        }
    }

    /* JADX INFO: renamed from: K0 */
    public void m87265K0() {
        m87255B0(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m87257G0()).next();
        m87259L0(entry.getValue());
        m87259L0(new JsonPrimitive((String) entry.getKey()));
    }

    @Override // com.google.gson.stream.JsonReader
    /* JADX INFO: renamed from: Q */
    public String mo87266Q() throws MalformedJsonException {
        JsonToken jsonTokenMo87267Y = mo87267Y();
        JsonToken jsonToken = JsonToken.STRING;
        if (jsonTokenMo87267Y == jsonToken || jsonTokenMo87267Y == JsonToken.NUMBER) {
            String strMo87119h = ((JsonPrimitive) m87258H0()).mo87119h();
            int i3 = this.f92790s;
            if (i3 > 0) {
                int[] iArr = this.f92792u;
                int i4 = i3 - 1;
                iArr[i4] = iArr[i4] + 1;
            }
            return strMo87119h;
        }
        throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenMo87267Y + m87261r());
    }

    @Override // com.google.gson.stream.JsonReader
    /* JADX INFO: renamed from: Y */
    public JsonToken mo87267Y() throws MalformedJsonException {
        if (this.f92790s == 0) {
            return JsonToken.END_DOCUMENT;
        }
        Object objM87257G0 = m87257G0();
        if (objM87257G0 instanceof Iterator) {
            boolean z2 = this.f92789r[this.f92790s - 2] instanceof JsonObject;
            Iterator it = (Iterator) objM87257G0;
            if (!it.hasNext()) {
                return z2 ? JsonToken.END_OBJECT : JsonToken.END_ARRAY;
            }
            if (z2) {
                return JsonToken.NAME;
            }
            m87259L0(it.next());
            return mo87267Y();
        }
        if (objM87257G0 instanceof JsonObject) {
            return JsonToken.BEGIN_OBJECT;
        }
        if (objM87257G0 instanceof JsonArray) {
            return JsonToken.BEGIN_ARRAY;
        }
        if (objM87257G0 instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) objM87257G0;
            if (jsonPrimitive.m87144y()) {
                return JsonToken.STRING;
            }
            if (jsonPrimitive.m87142v()) {
                return JsonToken.BOOLEAN;
            }
            if (jsonPrimitive.m87143x()) {
                return JsonToken.NUMBER;
            }
            throw new AssertionError();
        }
        if (objM87257G0 instanceof JsonNull) {
            return JsonToken.NULL;
        }
        if (objM87257G0 == f92788w) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw new MalformedJsonException("Custom JsonElement subclass " + objM87257G0.getClass().getName() + " is not supported");
    }

    @Override // com.google.gson.stream.JsonReader
    /* JADX INFO: renamed from: b */
    public void mo87268b() {
        m87255B0(JsonToken.BEGIN_ARRAY);
        m87259L0(((JsonArray) m87257G0()).iterator());
        this.f92792u[this.f92790s - 1] = 0;
    }

    @Override // com.google.gson.stream.JsonReader
    /* JADX INFO: renamed from: c */
    public void mo87269c() {
        m87255B0(JsonToken.BEGIN_OBJECT);
        m87259L0(((JsonObject) m87257G0()).entrySet().iterator());
    }

    @Override // com.google.gson.stream.JsonReader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f92789r = new Object[]{f92788w};
        this.f92790s = 1;
    }

    @Override // com.google.gson.stream.JsonReader
    /* JADX INFO: renamed from: h */
    public void mo87270h() {
        m87255B0(JsonToken.END_ARRAY);
        m87258H0();
        m87258H0();
        int i3 = this.f92790s;
        if (i3 > 0) {
            int[] iArr = this.f92792u;
            int i4 = i3 - 1;
            iArr[i4] = iArr[i4] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    /* JADX INFO: renamed from: i */
    public void mo87271i() {
        m87255B0(JsonToken.END_OBJECT);
        this.f92791t[this.f92790s - 1] = null;
        m87258H0();
        m87258H0();
        int i3 = this.f92790s;
        if (i3 > 0) {
            int[] iArr = this.f92792u;
            int i4 = i3 - 1;
            iArr[i4] = iArr[i4] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    /* JADX INFO: renamed from: l */
    public String mo87272l() {
        return m87260k(true);
    }

    @Override // com.google.gson.stream.JsonReader
    /* JADX INFO: renamed from: n */
    public boolean mo87273n() throws MalformedJsonException {
        JsonToken jsonTokenMo87267Y = mo87267Y();
        return (jsonTokenMo87267Y == JsonToken.END_OBJECT || jsonTokenMo87267Y == JsonToken.END_ARRAY || jsonTokenMo87267Y == JsonToken.END_DOCUMENT) ? false : true;
    }

    @Override // com.google.gson.stream.JsonReader
    /* JADX INFO: renamed from: s */
    public boolean mo87274s() {
        m87255B0(JsonToken.BOOLEAN);
        boolean zM87139p = ((JsonPrimitive) m87258H0()).m87139p();
        int i3 = this.f92790s;
        if (i3 > 0) {
            int[] iArr = this.f92792u;
            int i4 = i3 - 1;
            iArr[i4] = iArr[i4] + 1;
        }
        return zM87139p;
    }

    @Override // com.google.gson.stream.JsonReader
    /* JADX INFO: renamed from: t */
    public double mo87275t() throws MalformedJsonException {
        JsonToken jsonTokenMo87267Y = mo87267Y();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (jsonTokenMo87267Y != jsonToken && jsonTokenMo87267Y != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenMo87267Y + m87261r());
        }
        double dM87140s = ((JsonPrimitive) m87257G0()).m87140s();
        if (!m87455p() && (Double.isNaN(dM87140s) || Double.isInfinite(dM87140s))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + dM87140s);
        }
        m87258H0();
        int i3 = this.f92790s;
        if (i3 > 0) {
            int[] iArr = this.f92792u;
            int i4 = i3 - 1;
            iArr[i4] = iArr[i4] + 1;
        }
        return dM87140s;
    }

    @Override // com.google.gson.stream.JsonReader
    public String toString() {
        return JsonTreeReader.class.getSimpleName() + m87261r();
    }

    @Override // com.google.gson.stream.JsonReader
    /* JADX INFO: renamed from: u */
    public int mo87276u() throws MalformedJsonException {
        JsonToken jsonTokenMo87267Y = mo87267Y();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (jsonTokenMo87267Y != jsonToken && jsonTokenMo87267Y != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenMo87267Y + m87261r());
        }
        int iMo87117b = ((JsonPrimitive) m87257G0()).mo87117b();
        m87258H0();
        int i3 = this.f92790s;
        if (i3 > 0) {
            int[] iArr = this.f92792u;
            int i4 = i3 - 1;
            iArr[i4] = iArr[i4] + 1;
        }
        return iMo87117b;
    }

    @Override // com.google.gson.stream.JsonReader
    /* JADX INFO: renamed from: v */
    public long mo87277v() throws MalformedJsonException {
        JsonToken jsonTokenMo87267Y = mo87267Y();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (jsonTokenMo87267Y != jsonToken && jsonTokenMo87267Y != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenMo87267Y + m87261r());
        }
        long jMo87118g = ((JsonPrimitive) m87257G0()).mo87118g();
        m87258H0();
        int i3 = this.f92790s;
        if (i3 > 0) {
            int[] iArr = this.f92792u;
            int i4 = i3 - 1;
            iArr[i4] = iArr[i4] + 1;
        }
        return jMo87118g;
    }

    @Override // com.google.gson.stream.JsonReader
    /* JADX INFO: renamed from: w */
    public String mo87278w() {
        return m87256F0(false);
    }

    @Override // com.google.gson.stream.JsonReader
    /* JADX INFO: renamed from: w0 */
    public void mo87279w0() throws MalformedJsonException {
        int i3 = C123192.f92793a[mo87267Y().ordinal()];
        if (i3 == 1) {
            m87256F0(true);
            return;
        }
        if (i3 == 2) {
            mo87270h();
            return;
        }
        if (i3 == 3) {
            mo87271i();
            return;
        }
        if (i3 != 4) {
            m87258H0();
            int i4 = this.f92790s;
            if (i4 > 0) {
                int[] iArr = this.f92792u;
                int i5 = i4 - 1;
                iArr[i5] = iArr[i5] + 1;
            }
        }
    }
}
