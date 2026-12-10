package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.ToNumberPolicy;
import com.google.gson.ToNumberStrategy;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: classes14.dex */
public final class NumberTypeAdapter extends TypeAdapter<Number> {

    /* JADX INFO: renamed from: b */
    private static final TypeAdapterFactory f92805b = m87300f(ToNumberPolicy.LAZILY_PARSED_NUMBER);

    /* JADX INFO: renamed from: a */
    private final ToNumberStrategy f92806a;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.NumberTypeAdapter$2 */
    /* JADX INFO: loaded from: classes5.dex */
    static /* synthetic */ class C123222 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f92808a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f92808a = iArr;
            try {
                iArr[JsonToken.NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f92808a[JsonToken.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f92808a[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private NumberTypeAdapter(ToNumberStrategy toNumberStrategy) {
        this.f92806a = toNumberStrategy;
    }

    /* JADX INFO: renamed from: e */
    public static TypeAdapterFactory m87299e(ToNumberStrategy toNumberStrategy) {
        return toNumberStrategy == ToNumberPolicy.LAZILY_PARSED_NUMBER ? f92805b : m87300f(toNumberStrategy);
    }

    /* JADX INFO: renamed from: f */
    private static TypeAdapterFactory m87300f(ToNumberStrategy toNumberStrategy) {
        return new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.NumberTypeAdapter.1
            @Override // com.google.gson.TypeAdapterFactory
            /* JADX INFO: renamed from: a */
            public TypeAdapter mo87154a(Gson gson, TypeToken typeToken) {
                if (typeToken.m87431c() == Number.class) {
                    return NumberTypeAdapter.this;
                }
                return null;
            }
        };
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Number mo87095b(JsonReader jsonReader) throws IOException {
        JsonToken jsonTokenMo87267Y = jsonReader.mo87267Y();
        int i3 = C123222.f92808a[jsonTokenMo87267Y.ordinal()];
        if (i3 == 1) {
            jsonReader.mo87264J();
            return null;
        }
        if (i3 == 2 || i3 == 3) {
            return this.f92806a.mo87148a(jsonReader);
        }
        throw new JsonSyntaxException("Expecting number, got: " + jsonTokenMo87267Y + "; at path " + jsonReader.mo87263F());
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void mo87096d(JsonWriter jsonWriter, Number number) throws IOException {
        jsonWriter.mo87285Z(number);
    }
}
