package retrofit2.converter.gson;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes3.dex */
final class GsonRequestBodyConverter<T> implements Converter<T, RequestBody> {

    /* JADX INFO: renamed from: c */
    private static final MediaType f187829c = MediaType.get("application/json; charset=UTF-8");

    /* JADX INFO: renamed from: a */
    private final Gson f187830a;

    /* JADX INFO: renamed from: b */
    private final TypeAdapter f187831b;

    GsonRequestBodyConverter(Gson gson, TypeAdapter typeAdapter) {
        this.f187830a = gson;
        this.f187831b = typeAdapter;
    }

    @Override // retrofit2.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public RequestBody convert(Object obj) throws IOException {
        Buffer buffer = new Buffer();
        JsonWriter jsonWriterM87088t = this.f187830a.m87088t(new OutputStreamWriter(buffer.outputStream(), StandardCharsets.UTF_8));
        this.f187831b.mo87096d(jsonWriterM87088t, obj);
        jsonWriterM87088t.close();
        return RequestBody.create(f187829c, buffer.readByteString());
    }
}
