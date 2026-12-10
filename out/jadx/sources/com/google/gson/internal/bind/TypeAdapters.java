package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.internal.NumberLimits;
import com.google.gson.internal.TroubleshootingGuide;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.json.C14170v8;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: loaded from: classes2.dex */
public final class TypeAdapters {

    /* JADX INFO: renamed from: A */
    public static final TypeAdapter f92856A;

    /* JADX INFO: renamed from: B */
    public static final TypeAdapter f92857B;

    /* JADX INFO: renamed from: C */
    public static final TypeAdapterFactory f92858C;

    /* JADX INFO: renamed from: D */
    public static final TypeAdapter f92859D;

    /* JADX INFO: renamed from: E */
    public static final TypeAdapterFactory f92860E;

    /* JADX INFO: renamed from: F */
    public static final TypeAdapter f92861F;

    /* JADX INFO: renamed from: G */
    public static final TypeAdapterFactory f92862G;

    /* JADX INFO: renamed from: H */
    public static final TypeAdapter f92863H;

    /* JADX INFO: renamed from: I */
    public static final TypeAdapterFactory f92864I;

    /* JADX INFO: renamed from: J */
    public static final TypeAdapter f92865J;

    /* JADX INFO: renamed from: K */
    public static final TypeAdapterFactory f92866K;

    /* JADX INFO: renamed from: L */
    public static final TypeAdapter f92867L;

    /* JADX INFO: renamed from: M */
    public static final TypeAdapterFactory f92868M;

    /* JADX INFO: renamed from: N */
    public static final TypeAdapter f92869N;

    /* JADX INFO: renamed from: O */
    public static final TypeAdapterFactory f92870O;

    /* JADX INFO: renamed from: P */
    public static final TypeAdapter f92871P;

    /* JADX INFO: renamed from: Q */
    public static final TypeAdapterFactory f92872Q;

    /* JADX INFO: renamed from: R */
    public static final TypeAdapter f92873R;

    /* JADX INFO: renamed from: S */
    public static final TypeAdapterFactory f92874S;

    /* JADX INFO: renamed from: T */
    public static final TypeAdapter f92875T;

    /* JADX INFO: renamed from: U */
    public static final TypeAdapterFactory f92876U;

    /* JADX INFO: renamed from: V */
    public static final TypeAdapter f92877V;

    /* JADX INFO: renamed from: W */
    public static final TypeAdapterFactory f92878W;

    /* JADX INFO: renamed from: X */
    public static final TypeAdapterFactory f92879X;

    /* JADX INFO: renamed from: a */
    public static final TypeAdapter f92880a;

    /* JADX INFO: renamed from: b */
    public static final TypeAdapterFactory f92881b;

    /* JADX INFO: renamed from: c */
    public static final TypeAdapter f92882c;

    /* JADX INFO: renamed from: d */
    public static final TypeAdapterFactory f92883d;

    /* JADX INFO: renamed from: e */
    public static final TypeAdapter f92884e;

    /* JADX INFO: renamed from: f */
    public static final TypeAdapter f92885f;

    /* JADX INFO: renamed from: g */
    public static final TypeAdapterFactory f92886g;

    /* JADX INFO: renamed from: h */
    public static final TypeAdapter f92887h;

    /* JADX INFO: renamed from: i */
    public static final TypeAdapterFactory f92888i;

    /* JADX INFO: renamed from: j */
    public static final TypeAdapter f92889j;

    /* JADX INFO: renamed from: k */
    public static final TypeAdapterFactory f92890k;

    /* JADX INFO: renamed from: l */
    public static final TypeAdapter f92891l;

    /* JADX INFO: renamed from: m */
    public static final TypeAdapterFactory f92892m;

    /* JADX INFO: renamed from: n */
    public static final TypeAdapter f92893n;

    /* JADX INFO: renamed from: o */
    public static final TypeAdapterFactory f92894o;

    /* JADX INFO: renamed from: p */
    public static final TypeAdapter f92895p;

    /* JADX INFO: renamed from: q */
    public static final TypeAdapterFactory f92896q;

    /* JADX INFO: renamed from: r */
    public static final TypeAdapter f92897r;

    /* JADX INFO: renamed from: s */
    public static final TypeAdapterFactory f92898s;

    /* JADX INFO: renamed from: t */
    public static final TypeAdapter f92899t;

    /* JADX INFO: renamed from: u */
    public static final TypeAdapter f92900u;

    /* JADX INFO: renamed from: v */
    public static final TypeAdapter f92901v;

    /* JADX INFO: renamed from: w */
    public static final TypeAdapter f92902w;

    /* JADX INFO: renamed from: x */
    public static final TypeAdapterFactory f92903x;

    /* JADX INFO: renamed from: y */
    public static final TypeAdapter f92904y;

    /* JADX INFO: renamed from: z */
    public static final TypeAdapter f92905z;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$42 */
    /* JADX INFO: loaded from: classes5.dex */
    static /* synthetic */ class C1235742 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f92920a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f92920a = iArr;
            try {
                iArr[JsonToken.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f92920a[JsonToken.STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f92920a[JsonToken.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f92920a[JsonToken.BEGIN_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f92920a[JsonToken.BEGIN_OBJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f92920a[JsonToken.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class EnumTypeAdapter<T extends Enum<T>> extends TypeAdapter<T> {

        /* JADX INFO: renamed from: a */
        private final Map f92921a = new HashMap();

        /* JADX INFO: renamed from: b */
        private final Map f92922b = new HashMap();

        /* JADX INFO: renamed from: c */
        private final Map f92923c = new HashMap();

        public EnumTypeAdapter(final Class cls) {
            try {
                for (Field field : (Field[]) AccessController.doPrivileged(new PrivilegedAction<Field[]>() { // from class: com.google.gson.internal.bind.TypeAdapters.EnumTypeAdapter.1
                    @Override // java.security.PrivilegedAction
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public Field[] run() {
                        Field[] declaredFields = cls.getDeclaredFields();
                        ArrayList arrayList = new ArrayList(declaredFields.length);
                        for (Field field2 : declaredFields) {
                            if (field2.isEnumConstant()) {
                                arrayList.add(field2);
                            }
                        }
                        Field[] fieldArr = (Field[]) arrayList.toArray(new Field[0]);
                        AccessibleObject.setAccessible(fieldArr, true);
                        return fieldArr;
                    }
                })) {
                    Enum r4 = (Enum) field.get(null);
                    String strName = r4.name();
                    String string = r4.toString();
                    SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
                    if (serializedName != null) {
                        strName = serializedName.value();
                        for (String str : serializedName.alternate()) {
                            this.f92921a.put(str, r4);
                        }
                    }
                    this.f92921a.put(strName, r4);
                    this.f92922b.put(string, r4);
                    this.f92923c.put(r4, strName);
                }
            } catch (IllegalAccessException e3) {
                throw new AssertionError(e3);
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Enum mo87095b(JsonReader jsonReader) throws IOException {
            if (jsonReader.mo87267Y() == JsonToken.NULL) {
                jsonReader.mo87264J();
                return null;
            }
            String strMo87266Q = jsonReader.mo87266Q();
            Enum r2 = (Enum) this.f92921a.get(strMo87266Q);
            return r2 == null ? (Enum) this.f92922b.get(strMo87266Q) : r2;
        }

        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo87096d(JsonWriter jsonWriter, Enum r3) throws IOException {
            jsonWriter.mo87286b0(r3 == null ? null : (String) this.f92923c.get(r3));
        }
    }

    static {
        TypeAdapter typeAdapterM87152a = new TypeAdapter<Class>() { // from class: com.google.gson.internal.bind.TypeAdapters.1
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public Class mo87095b(JsonReader jsonReader) {
                throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?\nSee " + TroubleshootingGuide.m87236a("java-lang-class-unsupported"));
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, Class cls) {
                throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?\nSee " + TroubleshootingGuide.m87236a("java-lang-class-unsupported"));
            }
        }.m87152a();
        f92880a = typeAdapterM87152a;
        f92881b = m87329b(Class.class, typeAdapterM87152a);
        TypeAdapter typeAdapterM87152a2 = new TypeAdapter<BitSet>() { // from class: com.google.gson.internal.bind.TypeAdapters.2
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public BitSet mo87095b(JsonReader jsonReader) throws IOException {
                BitSet bitSet = new BitSet();
                jsonReader.mo87268b();
                JsonToken jsonTokenMo87267Y = jsonReader.mo87267Y();
                int i3 = 0;
                while (jsonTokenMo87267Y != JsonToken.END_ARRAY) {
                    int i4 = C1235742.f92920a[jsonTokenMo87267Y.ordinal()];
                    boolean zMo87274s = true;
                    if (i4 == 1 || i4 == 2) {
                        int iMo87276u = jsonReader.mo87276u();
                        if (iMo87276u == 0) {
                            zMo87274s = false;
                        } else if (iMo87276u != 1) {
                            throw new JsonSyntaxException("Invalid bitset value " + iMo87276u + ", expected 0 or 1; at path " + jsonReader.mo87272l());
                        }
                    } else {
                        if (i4 != 3) {
                            throw new JsonSyntaxException("Invalid bitset value type: " + jsonTokenMo87267Y + "; at path " + jsonReader.mo87263F());
                        }
                        zMo87274s = jsonReader.mo87274s();
                    }
                    if (zMo87274s) {
                        bitSet.set(i3);
                    }
                    i3++;
                    jsonTokenMo87267Y = jsonReader.mo87267Y();
                }
                jsonReader.mo87270h();
                return bitSet;
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, BitSet bitSet) throws IOException {
                jsonWriter.mo87287c();
                int length = bitSet.length();
                for (int i3 = 0; i3 < length; i3++) {
                    jsonWriter.mo87283W(bitSet.get(i3) ? 1L : 0L);
                }
                jsonWriter.mo87289g();
            }
        }.m87152a();
        f92882c = typeAdapterM87152a2;
        f92883d = m87329b(BitSet.class, typeAdapterM87152a2);
        TypeAdapter<Boolean> typeAdapter = new TypeAdapter<Boolean>() { // from class: com.google.gson.internal.bind.TypeAdapters.3
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public Boolean mo87095b(JsonReader jsonReader) throws IOException {
                JsonToken jsonTokenMo87267Y = jsonReader.mo87267Y();
                if (jsonTokenMo87267Y != JsonToken.NULL) {
                    return jsonTokenMo87267Y == JsonToken.STRING ? Boolean.valueOf(Boolean.parseBoolean(jsonReader.mo87266Q())) : Boolean.valueOf(jsonReader.mo87274s());
                }
                jsonReader.mo87264J();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, Boolean bool) throws IOException {
                jsonWriter.mo87284Y(bool);
            }
        };
        f92884e = typeAdapter;
        f92885f = new TypeAdapter<Boolean>() { // from class: com.google.gson.internal.bind.TypeAdapters.4
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public Boolean mo87095b(JsonReader jsonReader) throws IOException {
                if (jsonReader.mo87267Y() != JsonToken.NULL) {
                    return Boolean.valueOf(jsonReader.mo87266Q());
                }
                jsonReader.mo87264J();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, Boolean bool) throws IOException {
                jsonWriter.mo87286b0(bool == null ? "null" : bool.toString());
            }
        };
        f92886g = m87330c(Boolean.TYPE, Boolean.class, typeAdapter);
        TypeAdapter<Number> typeAdapter2 = new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.5
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public Number mo87095b(JsonReader jsonReader) throws IOException {
                if (jsonReader.mo87267Y() == JsonToken.NULL) {
                    jsonReader.mo87264J();
                    return null;
                }
                try {
                    int iMo87276u = jsonReader.mo87276u();
                    if (iMo87276u <= 255 && iMo87276u >= -128) {
                        return Byte.valueOf((byte) iMo87276u);
                    }
                    throw new JsonSyntaxException("Lossy conversion from " + iMo87276u + " to byte; at path " + jsonReader.mo87272l());
                } catch (NumberFormatException e3) {
                    throw new JsonSyntaxException(e3);
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, Number number) throws IOException {
                if (number == null) {
                    jsonWriter.mo87294q();
                } else {
                    jsonWriter.mo87283W(number.byteValue());
                }
            }
        };
        f92887h = typeAdapter2;
        f92888i = m87330c(Byte.TYPE, Byte.class, typeAdapter2);
        TypeAdapter<Number> typeAdapter3 = new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.6
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public Number mo87095b(JsonReader jsonReader) throws IOException {
                if (jsonReader.mo87267Y() == JsonToken.NULL) {
                    jsonReader.mo87264J();
                    return null;
                }
                try {
                    int iMo87276u = jsonReader.mo87276u();
                    if (iMo87276u <= 65535 && iMo87276u >= -32768) {
                        return Short.valueOf((short) iMo87276u);
                    }
                    throw new JsonSyntaxException("Lossy conversion from " + iMo87276u + " to short; at path " + jsonReader.mo87272l());
                } catch (NumberFormatException e3) {
                    throw new JsonSyntaxException(e3);
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, Number number) throws IOException {
                if (number == null) {
                    jsonWriter.mo87294q();
                } else {
                    jsonWriter.mo87283W(number.shortValue());
                }
            }
        };
        f92889j = typeAdapter3;
        f92890k = m87330c(Short.TYPE, Short.class, typeAdapter3);
        TypeAdapter<Number> typeAdapter4 = new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.7
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public Number mo87095b(JsonReader jsonReader) throws IOException {
                if (jsonReader.mo87267Y() == JsonToken.NULL) {
                    jsonReader.mo87264J();
                    return null;
                }
                try {
                    return Integer.valueOf(jsonReader.mo87276u());
                } catch (NumberFormatException e3) {
                    throw new JsonSyntaxException(e3);
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, Number number) throws IOException {
                if (number == null) {
                    jsonWriter.mo87294q();
                } else {
                    jsonWriter.mo87283W(number.intValue());
                }
            }
        };
        f92891l = typeAdapter4;
        f92892m = m87330c(Integer.TYPE, Integer.class, typeAdapter4);
        TypeAdapter typeAdapterM87152a3 = new TypeAdapter<AtomicInteger>() { // from class: com.google.gson.internal.bind.TypeAdapters.8
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public AtomicInteger mo87095b(JsonReader jsonReader) {
                try {
                    return new AtomicInteger(jsonReader.mo87276u());
                } catch (NumberFormatException e3) {
                    throw new JsonSyntaxException(e3);
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, AtomicInteger atomicInteger) throws IOException {
                jsonWriter.mo87283W(atomicInteger.get());
            }
        }.m87152a();
        f92893n = typeAdapterM87152a3;
        f92894o = m87329b(AtomicInteger.class, typeAdapterM87152a3);
        TypeAdapter typeAdapterM87152a4 = new TypeAdapter<AtomicBoolean>() { // from class: com.google.gson.internal.bind.TypeAdapters.9
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public AtomicBoolean mo87095b(JsonReader jsonReader) {
                return new AtomicBoolean(jsonReader.mo87274s());
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, AtomicBoolean atomicBoolean) throws IOException {
                jsonWriter.mo87291h0(atomicBoolean.get());
            }
        }.m87152a();
        f92895p = typeAdapterM87152a4;
        f92896q = m87329b(AtomicBoolean.class, typeAdapterM87152a4);
        TypeAdapter typeAdapterM87152a5 = new TypeAdapter<AtomicIntegerArray>() { // from class: com.google.gson.internal.bind.TypeAdapters.10
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public AtomicIntegerArray mo87095b(JsonReader jsonReader) throws IOException {
                ArrayList arrayList = new ArrayList();
                jsonReader.mo87268b();
                while (jsonReader.mo87273n()) {
                    try {
                        arrayList.add(Integer.valueOf(jsonReader.mo87276u()));
                    } catch (NumberFormatException e3) {
                        throw new JsonSyntaxException(e3);
                    }
                }
                jsonReader.mo87270h();
                int size = arrayList.size();
                AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
                for (int i3 = 0; i3 < size; i3++) {
                    atomicIntegerArray.set(i3, ((Integer) arrayList.get(i3)).intValue());
                }
                return atomicIntegerArray;
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, AtomicIntegerArray atomicIntegerArray) throws IOException {
                jsonWriter.mo87287c();
                int length = atomicIntegerArray.length();
                for (int i3 = 0; i3 < length; i3++) {
                    jsonWriter.mo87283W(atomicIntegerArray.get(i3));
                }
                jsonWriter.mo87289g();
            }
        }.m87152a();
        f92897r = typeAdapterM87152a5;
        f92898s = m87329b(AtomicIntegerArray.class, typeAdapterM87152a5);
        f92899t = new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.11
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public Number mo87095b(JsonReader jsonReader) throws IOException {
                if (jsonReader.mo87267Y() == JsonToken.NULL) {
                    jsonReader.mo87264J();
                    return null;
                }
                try {
                    return Long.valueOf(jsonReader.mo87277v());
                } catch (NumberFormatException e3) {
                    throw new JsonSyntaxException(e3);
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, Number number) throws IOException {
                if (number == null) {
                    jsonWriter.mo87294q();
                } else {
                    jsonWriter.mo87283W(number.longValue());
                }
            }
        };
        f92900u = new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.12
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public Number mo87095b(JsonReader jsonReader) throws IOException {
                if (jsonReader.mo87267Y() != JsonToken.NULL) {
                    return Float.valueOf((float) jsonReader.mo87275t());
                }
                jsonReader.mo87264J();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, Number number) throws IOException {
                if (number == null) {
                    jsonWriter.mo87294q();
                    return;
                }
                if (!(number instanceof Float)) {
                    number = Float.valueOf(number.floatValue());
                }
                jsonWriter.mo87285Z(number);
            }
        };
        f92901v = new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.13
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public Number mo87095b(JsonReader jsonReader) throws IOException {
                if (jsonReader.mo87267Y() != JsonToken.NULL) {
                    return Double.valueOf(jsonReader.mo87275t());
                }
                jsonReader.mo87264J();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, Number number) throws IOException {
                if (number == null) {
                    jsonWriter.mo87294q();
                } else {
                    jsonWriter.mo87282Q(number.doubleValue());
                }
            }
        };
        TypeAdapter<Character> typeAdapter5 = new TypeAdapter<Character>() { // from class: com.google.gson.internal.bind.TypeAdapters.14
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public Character mo87095b(JsonReader jsonReader) throws IOException {
                if (jsonReader.mo87267Y() == JsonToken.NULL) {
                    jsonReader.mo87264J();
                    return null;
                }
                String strMo87266Q = jsonReader.mo87266Q();
                if (strMo87266Q.length() == 1) {
                    return Character.valueOf(strMo87266Q.charAt(0));
                }
                throw new JsonSyntaxException("Expecting character, got: " + strMo87266Q + "; at " + jsonReader.mo87272l());
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, Character ch) throws IOException {
                jsonWriter.mo87286b0(ch == null ? null : String.valueOf(ch));
            }
        };
        f92902w = typeAdapter5;
        f92903x = m87330c(Character.TYPE, Character.class, typeAdapter5);
        TypeAdapter<String> typeAdapter6 = new TypeAdapter<String>() { // from class: com.google.gson.internal.bind.TypeAdapters.15
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public String mo87095b(JsonReader jsonReader) throws IOException {
                JsonToken jsonTokenMo87267Y = jsonReader.mo87267Y();
                if (jsonTokenMo87267Y != JsonToken.NULL) {
                    return jsonTokenMo87267Y == JsonToken.BOOLEAN ? Boolean.toString(jsonReader.mo87274s()) : jsonReader.mo87266Q();
                }
                jsonReader.mo87264J();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, String str) throws IOException {
                jsonWriter.mo87286b0(str);
            }
        };
        f92904y = typeAdapter6;
        f92905z = new TypeAdapter<BigDecimal>() { // from class: com.google.gson.internal.bind.TypeAdapters.16
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public BigDecimal mo87095b(JsonReader jsonReader) throws IOException {
                if (jsonReader.mo87267Y() == JsonToken.NULL) {
                    jsonReader.mo87264J();
                    return null;
                }
                String strMo87266Q = jsonReader.mo87266Q();
                try {
                    return NumberLimits.m87217b(strMo87266Q);
                } catch (NumberFormatException e3) {
                    throw new JsonSyntaxException("Failed parsing '" + strMo87266Q + "' as BigDecimal; at path " + jsonReader.mo87272l(), e3);
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, BigDecimal bigDecimal) throws IOException {
                jsonWriter.mo87285Z(bigDecimal);
            }
        };
        f92856A = new TypeAdapter<BigInteger>() { // from class: com.google.gson.internal.bind.TypeAdapters.17
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public BigInteger mo87095b(JsonReader jsonReader) throws IOException {
                if (jsonReader.mo87267Y() == JsonToken.NULL) {
                    jsonReader.mo87264J();
                    return null;
                }
                String strMo87266Q = jsonReader.mo87266Q();
                try {
                    return NumberLimits.m87218c(strMo87266Q);
                } catch (NumberFormatException e3) {
                    throw new JsonSyntaxException("Failed parsing '" + strMo87266Q + "' as BigInteger; at path " + jsonReader.mo87272l(), e3);
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, BigInteger bigInteger) throws IOException {
                jsonWriter.mo87285Z(bigInteger);
            }
        };
        f92857B = new TypeAdapter<LazilyParsedNumber>() { // from class: com.google.gson.internal.bind.TypeAdapters.18
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public LazilyParsedNumber mo87095b(JsonReader jsonReader) throws IOException {
                if (jsonReader.mo87267Y() != JsonToken.NULL) {
                    return new LazilyParsedNumber(jsonReader.mo87266Q());
                }
                jsonReader.mo87264J();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, LazilyParsedNumber lazilyParsedNumber) throws IOException {
                jsonWriter.mo87285Z(lazilyParsedNumber);
            }
        };
        f92858C = m87329b(String.class, typeAdapter6);
        TypeAdapter<StringBuilder> typeAdapter7 = new TypeAdapter<StringBuilder>() { // from class: com.google.gson.internal.bind.TypeAdapters.19
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public StringBuilder mo87095b(JsonReader jsonReader) throws IOException {
                if (jsonReader.mo87267Y() != JsonToken.NULL) {
                    return new StringBuilder(jsonReader.mo87266Q());
                }
                jsonReader.mo87264J();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, StringBuilder sb) throws IOException {
                jsonWriter.mo87286b0(sb == null ? null : sb.toString());
            }
        };
        f92859D = typeAdapter7;
        f92860E = m87329b(StringBuilder.class, typeAdapter7);
        TypeAdapter<StringBuffer> typeAdapter8 = new TypeAdapter<StringBuffer>() { // from class: com.google.gson.internal.bind.TypeAdapters.20
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public StringBuffer mo87095b(JsonReader jsonReader) throws IOException {
                if (jsonReader.mo87267Y() != JsonToken.NULL) {
                    return new StringBuffer(jsonReader.mo87266Q());
                }
                jsonReader.mo87264J();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, StringBuffer stringBuffer) throws IOException {
                jsonWriter.mo87286b0(stringBuffer == null ? null : stringBuffer.toString());
            }
        };
        f92861F = typeAdapter8;
        f92862G = m87329b(StringBuffer.class, typeAdapter8);
        TypeAdapter<URL> typeAdapter9 = new TypeAdapter<URL>() { // from class: com.google.gson.internal.bind.TypeAdapters.21
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public URL mo87095b(JsonReader jsonReader) throws IOException {
                if (jsonReader.mo87267Y() == JsonToken.NULL) {
                    jsonReader.mo87264J();
                    return null;
                }
                String strMo87266Q = jsonReader.mo87266Q();
                if (strMo87266Q.equals("null")) {
                    return null;
                }
                return new URL(strMo87266Q);
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, URL url) throws IOException {
                jsonWriter.mo87286b0(url == null ? null : url.toExternalForm());
            }
        };
        f92863H = typeAdapter9;
        f92864I = m87329b(URL.class, typeAdapter9);
        TypeAdapter<URI> typeAdapter10 = new TypeAdapter<URI>() { // from class: com.google.gson.internal.bind.TypeAdapters.22
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public URI mo87095b(JsonReader jsonReader) throws IOException {
                if (jsonReader.mo87267Y() == JsonToken.NULL) {
                    jsonReader.mo87264J();
                    return null;
                }
                try {
                    String strMo87266Q = jsonReader.mo87266Q();
                    if (strMo87266Q.equals("null")) {
                        return null;
                    }
                    return new URI(strMo87266Q);
                } catch (URISyntaxException e3) {
                    throw new JsonIOException(e3);
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, URI uri) throws IOException {
                jsonWriter.mo87286b0(uri == null ? null : uri.toASCIIString());
            }
        };
        f92865J = typeAdapter10;
        f92866K = m87329b(URI.class, typeAdapter10);
        TypeAdapter<InetAddress> typeAdapter11 = new TypeAdapter<InetAddress>() { // from class: com.google.gson.internal.bind.TypeAdapters.23
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public InetAddress mo87095b(JsonReader jsonReader) throws IOException {
                if (jsonReader.mo87267Y() != JsonToken.NULL) {
                    return InetAddress.getByName(jsonReader.mo87266Q());
                }
                jsonReader.mo87264J();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, InetAddress inetAddress) throws IOException {
                jsonWriter.mo87286b0(inetAddress == null ? null : inetAddress.getHostAddress());
            }
        };
        f92867L = typeAdapter11;
        f92868M = m87332e(InetAddress.class, typeAdapter11);
        TypeAdapter<UUID> typeAdapter12 = new TypeAdapter<UUID>() { // from class: com.google.gson.internal.bind.TypeAdapters.24
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public UUID mo87095b(JsonReader jsonReader) throws IOException {
                if (jsonReader.mo87267Y() == JsonToken.NULL) {
                    jsonReader.mo87264J();
                    return null;
                }
                String strMo87266Q = jsonReader.mo87266Q();
                try {
                    return UUID.fromString(strMo87266Q);
                } catch (IllegalArgumentException e3) {
                    throw new JsonSyntaxException("Failed parsing '" + strMo87266Q + "' as UUID; at path " + jsonReader.mo87272l(), e3);
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, UUID uuid) throws IOException {
                jsonWriter.mo87286b0(uuid == null ? null : uuid.toString());
            }
        };
        f92869N = typeAdapter12;
        f92870O = m87329b(UUID.class, typeAdapter12);
        TypeAdapter typeAdapterM87152a6 = new TypeAdapter<Currency>() { // from class: com.google.gson.internal.bind.TypeAdapters.25
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public Currency mo87095b(JsonReader jsonReader) throws IOException {
                String strMo87266Q = jsonReader.mo87266Q();
                try {
                    return Currency.getInstance(strMo87266Q);
                } catch (IllegalArgumentException e3) {
                    throw new JsonSyntaxException("Failed parsing '" + strMo87266Q + "' as Currency; at path " + jsonReader.mo87272l(), e3);
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, Currency currency) throws IOException {
                jsonWriter.mo87286b0(currency.getCurrencyCode());
            }
        }.m87152a();
        f92871P = typeAdapterM87152a6;
        f92872Q = m87329b(Currency.class, typeAdapterM87152a6);
        TypeAdapter<Calendar> typeAdapter13 = new TypeAdapter<Calendar>() { // from class: com.google.gson.internal.bind.TypeAdapters.26
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public Calendar mo87095b(JsonReader jsonReader) throws IOException {
                if (jsonReader.mo87267Y() == JsonToken.NULL) {
                    jsonReader.mo87264J();
                    return null;
                }
                jsonReader.mo87269c();
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                while (jsonReader.mo87267Y() != JsonToken.END_OBJECT) {
                    String strMo87278w = jsonReader.mo87278w();
                    int iMo87276u = jsonReader.mo87276u();
                    strMo87278w.hashCode();
                    switch (strMo87278w) {
                        case "dayOfMonth":
                            i5 = iMo87276u;
                            break;
                        case "minute":
                            i7 = iMo87276u;
                            break;
                        case "second":
                            i8 = iMo87276u;
                            break;
                        case "year":
                            i3 = iMo87276u;
                            break;
                        case "month":
                            i4 = iMo87276u;
                            break;
                        case "hourOfDay":
                            i6 = iMo87276u;
                            break;
                    }
                }
                jsonReader.mo87271i();
                return new GregorianCalendar(i3, i4, i5, i6, i7, i8);
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, Calendar calendar) throws IOException {
                if (calendar == null) {
                    jsonWriter.mo87294q();
                    return;
                }
                jsonWriter.mo87288d();
                jsonWriter.mo87293n("year");
                jsonWriter.mo87283W(calendar.get(1));
                jsonWriter.mo87293n("month");
                jsonWriter.mo87283W(calendar.get(2));
                jsonWriter.mo87293n("dayOfMonth");
                jsonWriter.mo87283W(calendar.get(5));
                jsonWriter.mo87293n("hourOfDay");
                jsonWriter.mo87283W(calendar.get(11));
                jsonWriter.mo87293n("minute");
                jsonWriter.mo87283W(calendar.get(12));
                jsonWriter.mo87293n("second");
                jsonWriter.mo87283W(calendar.get(13));
                jsonWriter.mo87290h();
            }
        };
        f92873R = typeAdapter13;
        f92874S = m87331d(Calendar.class, GregorianCalendar.class, typeAdapter13);
        TypeAdapter<Locale> typeAdapter14 = new TypeAdapter<Locale>() { // from class: com.google.gson.internal.bind.TypeAdapters.27
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public Locale mo87095b(JsonReader jsonReader) throws IOException {
                if (jsonReader.mo87267Y() == JsonToken.NULL) {
                    jsonReader.mo87264J();
                    return null;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(jsonReader.mo87266Q(), "_");
                String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                if (strNextToken2 == null && strNextToken3 == null) {
                    return new Locale(strNextToken);
                }
                return strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, Locale locale) throws IOException {
                jsonWriter.mo87286b0(locale == null ? null : locale.toString());
            }
        };
        f92875T = typeAdapter14;
        f92876U = m87329b(Locale.class, typeAdapter14);
        TypeAdapter<JsonElement> typeAdapter15 = new TypeAdapter<JsonElement>() { // from class: com.google.gson.internal.bind.TypeAdapters.28
            /* JADX INFO: renamed from: f */
            private JsonElement m87373f(JsonReader jsonReader, JsonToken jsonToken) throws IOException {
                int i3 = C1235742.f92920a[jsonToken.ordinal()];
                if (i3 == 1) {
                    return new JsonPrimitive(new LazilyParsedNumber(jsonReader.mo87266Q()));
                }
                if (i3 == 2) {
                    return new JsonPrimitive(jsonReader.mo87266Q());
                }
                if (i3 == 3) {
                    return new JsonPrimitive(Boolean.valueOf(jsonReader.mo87274s()));
                }
                if (i3 == 6) {
                    jsonReader.mo87264J();
                    return JsonNull.f92665b;
                }
                throw new IllegalStateException("Unexpected token: " + jsonToken);
            }

            /* JADX INFO: renamed from: g */
            private JsonElement m87374g(JsonReader jsonReader, JsonToken jsonToken) throws IOException {
                int i3 = C1235742.f92920a[jsonToken.ordinal()];
                if (i3 == 4) {
                    jsonReader.mo87268b();
                    return new JsonArray();
                }
                if (i3 != 5) {
                    return null;
                }
                jsonReader.mo87269c();
                return new JsonObject();
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public JsonElement mo87095b(JsonReader jsonReader) throws IOException {
                if (jsonReader instanceof JsonTreeReader) {
                    return ((JsonTreeReader) jsonReader).m87262D0();
                }
                JsonToken jsonTokenMo87267Y = jsonReader.mo87267Y();
                JsonElement jsonElementM87374g = m87374g(jsonReader, jsonTokenMo87267Y);
                if (jsonElementM87374g == null) {
                    return m87373f(jsonReader, jsonTokenMo87267Y);
                }
                ArrayDeque arrayDeque = new ArrayDeque();
                while (true) {
                    if (jsonReader.mo87273n()) {
                        String strMo87278w = jsonElementM87374g instanceof JsonObject ? jsonReader.mo87278w() : null;
                        JsonToken jsonTokenMo87267Y2 = jsonReader.mo87267Y();
                        JsonElement jsonElementM87374g2 = m87374g(jsonReader, jsonTokenMo87267Y2);
                        boolean z2 = jsonElementM87374g2 != null;
                        if (jsonElementM87374g2 == null) {
                            jsonElementM87374g2 = m87373f(jsonReader, jsonTokenMo87267Y2);
                        }
                        if (jsonElementM87374g instanceof JsonArray) {
                            ((JsonArray) jsonElementM87374g).m87120n(jsonElementM87374g2);
                        } else {
                            ((JsonObject) jsonElementM87374g).m87130n(strMo87278w, jsonElementM87374g2);
                        }
                        if (z2) {
                            arrayDeque.addLast(jsonElementM87374g);
                            jsonElementM87374g = jsonElementM87374g2;
                        }
                    } else {
                        if (jsonElementM87374g instanceof JsonArray) {
                            jsonReader.mo87270h();
                        } else {
                            jsonReader.mo87271i();
                        }
                        if (arrayDeque.isEmpty()) {
                            return jsonElementM87374g;
                        }
                        jsonElementM87374g = (JsonElement) arrayDeque.removeLast();
                    }
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, JsonElement jsonElement) throws IOException {
                if (jsonElement == null || jsonElement.m87127k()) {
                    jsonWriter.mo87294q();
                    return;
                }
                if (jsonElement.m87129m()) {
                    JsonPrimitive jsonPrimitiveM87125f = jsonElement.m87125f();
                    if (jsonPrimitiveM87125f.m87143x()) {
                        jsonWriter.mo87285Z(jsonPrimitiveM87125f.m87141u());
                        return;
                    } else if (jsonPrimitiveM87125f.m87142v()) {
                        jsonWriter.mo87291h0(jsonPrimitiveM87125f.m87139p());
                        return;
                    } else {
                        jsonWriter.mo87286b0(jsonPrimitiveM87125f.mo87119h());
                        return;
                    }
                }
                if (jsonElement.m87126j()) {
                    jsonWriter.mo87287c();
                    Iterator<JsonElement> it = jsonElement.m87123d().iterator();
                    while (it.hasNext()) {
                        mo87096d(jsonWriter, it.next());
                    }
                    jsonWriter.mo87289g();
                    return;
                }
                if (!jsonElement.m87128l()) {
                    throw new IllegalArgumentException("Couldn't write " + jsonElement.getClass());
                }
                jsonWriter.mo87288d();
                for (Map.Entry entry : jsonElement.m87124e().entrySet()) {
                    jsonWriter.mo87293n((String) entry.getKey());
                    mo87096d(jsonWriter, (JsonElement) entry.getValue());
                }
                jsonWriter.mo87290h();
            }
        };
        f92877V = typeAdapter15;
        f92878W = m87332e(JsonElement.class, typeAdapter15);
        f92879X = new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.TypeAdapters.29
            @Override // com.google.gson.TypeAdapterFactory
            /* JADX INFO: renamed from: a */
            public TypeAdapter mo87154a(Gson gson, TypeToken typeToken) {
                Class clsM87431c = typeToken.m87431c();
                if (!Enum.class.isAssignableFrom(clsM87431c) || clsM87431c == Enum.class) {
                    return null;
                }
                if (!clsM87431c.isEnum()) {
                    clsM87431c = clsM87431c.getSuperclass();
                }
                return new EnumTypeAdapter(clsM87431c);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static TypeAdapterFactory m87328a(final TypeToken typeToken, final TypeAdapter typeAdapter) {
        return new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.TypeAdapters.30
            @Override // com.google.gson.TypeAdapterFactory
            /* JADX INFO: renamed from: a */
            public TypeAdapter mo87154a(Gson gson, TypeToken typeToken2) {
                if (typeToken2.equals(typeToken)) {
                    return typeAdapter;
                }
                return null;
            }
        };
    }

    /* JADX INFO: renamed from: b */
    public static TypeAdapterFactory m87329b(final Class cls, final TypeAdapter typeAdapter) {
        return new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.TypeAdapters.31
            @Override // com.google.gson.TypeAdapterFactory
            /* JADX INFO: renamed from: a */
            public TypeAdapter mo87154a(Gson gson, TypeToken typeToken) {
                if (typeToken.m87431c() == cls) {
                    return typeAdapter;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls.getName() + ",adapter=" + typeAdapter + C14170v8.i.f104248e;
            }
        };
    }

    /* JADX INFO: renamed from: c */
    public static TypeAdapterFactory m87330c(final Class cls, final Class cls2, final TypeAdapter typeAdapter) {
        return new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.TypeAdapters.32
            @Override // com.google.gson.TypeAdapterFactory
            /* JADX INFO: renamed from: a */
            public TypeAdapter mo87154a(Gson gson, TypeToken typeToken) {
                Class clsM87431c = typeToken.m87431c();
                if (clsM87431c == cls || clsM87431c == cls2) {
                    return typeAdapter;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls2.getName() + "+" + cls.getName() + ",adapter=" + typeAdapter + C14170v8.i.f104248e;
            }
        };
    }

    /* JADX INFO: renamed from: d */
    public static TypeAdapterFactory m87331d(final Class cls, final Class cls2, final TypeAdapter typeAdapter) {
        return new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.TypeAdapters.33
            @Override // com.google.gson.TypeAdapterFactory
            /* JADX INFO: renamed from: a */
            public TypeAdapter mo87154a(Gson gson, TypeToken typeToken) {
                Class clsM87431c = typeToken.m87431c();
                if (clsM87431c == cls || clsM87431c == cls2) {
                    return typeAdapter;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls.getName() + "+" + cls2.getName() + ",adapter=" + typeAdapter + C14170v8.i.f104248e;
            }
        };
    }

    /* JADX INFO: renamed from: e */
    public static TypeAdapterFactory m87332e(final Class cls, final TypeAdapter typeAdapter) {
        return new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.TypeAdapters.34
            @Override // com.google.gson.TypeAdapterFactory
            /* JADX INFO: renamed from: a */
            public TypeAdapter mo87154a(Gson gson, TypeToken typeToken) {
                final Class<?> clsM87431c = typeToken.m87431c();
                if (cls.isAssignableFrom(clsM87431c)) {
                    return new TypeAdapter<Object>() { // from class: com.google.gson.internal.bind.TypeAdapters.34.1
                        @Override // com.google.gson.TypeAdapter
                        /* JADX INFO: renamed from: b */
                        public Object mo87095b(JsonReader jsonReader) {
                            Object objMo87095b = typeAdapter.mo87095b(jsonReader);
                            if (objMo87095b == null || clsM87431c.isInstance(objMo87095b)) {
                                return objMo87095b;
                            }
                            throw new JsonSyntaxException("Expected a " + clsM87431c.getName() + " but was " + objMo87095b.getClass().getName() + "; at path " + jsonReader.mo87272l());
                        }

                        @Override // com.google.gson.TypeAdapter
                        /* JADX INFO: renamed from: d */
                        public void mo87096d(JsonWriter jsonWriter, Object obj) {
                            typeAdapter.mo87096d(jsonWriter, obj);
                        }
                    };
                }
                return null;
            }

            public String toString() {
                return "Factory[typeHierarchy=" + cls.getName() + ",adapter=" + typeAdapter + C14170v8.i.f104248e;
            }
        };
    }
}
