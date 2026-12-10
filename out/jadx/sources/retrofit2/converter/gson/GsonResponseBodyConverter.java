package retrofit2.converter.gson;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import okhttp3.ResponseBody;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes4.dex */
final class GsonResponseBodyConverter<T> implements Converter<ResponseBody, T> {

    /* JADX INFO: renamed from: a */
    private final Gson f187832a;

    /* JADX INFO: renamed from: b */
    private final TypeAdapter f187833b;

    GsonResponseBodyConverter(Gson gson, TypeAdapter typeAdapter) {
        this.f187832a = gson;
        this.f187833b = typeAdapter;
    }

    @Override // retrofit2.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Object convert(ResponseBody responseBody) {
        JsonReader jsonReaderM87087s = this.f187832a.m87087s(responseBody.charStream());
        try {
            Object objMo87095b = this.f187833b.mo87095b(jsonReaderM87087s);
            if (jsonReaderM87087s.mo87267Y() != JsonToken.END_DOCUMENT) {
                throw new JsonIOException("JSON document was not fully consumed.");
            }
            responseBody.close();
            return objMo87095b;
        } catch (Throwable th) {
            responseBody.close();
            throw th;
        }
    }
}
