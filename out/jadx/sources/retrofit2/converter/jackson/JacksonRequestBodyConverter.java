package retrofit2.converter.jackson;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectWriter;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes5.dex */
final class JacksonRequestBodyConverter<T> implements Converter<T, RequestBody> {

    /* JADX INFO: renamed from: b */
    private static final MediaType f187835b = MediaType.get("application/json; charset=UTF-8");

    /* JADX INFO: renamed from: a */
    private final ObjectWriter f187836a;

    JacksonRequestBodyConverter(ObjectWriter objectWriter) {
        this.f187836a = objectWriter;
    }

    @Override // retrofit2.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public RequestBody convert(Object obj) throws JsonProcessingException {
        return RequestBody.create(f187835b, this.f187836a.m63310n(obj));
    }
}
