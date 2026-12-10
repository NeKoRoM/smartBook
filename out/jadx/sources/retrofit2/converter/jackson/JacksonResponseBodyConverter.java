package retrofit2.converter.jackson;

import com.fasterxml.jackson.databind.ObjectReader;
import okhttp3.ResponseBody;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes9.dex */
final class JacksonResponseBodyConverter<T> implements Converter<ResponseBody, T> {

    /* JADX INFO: renamed from: a */
    private final ObjectReader f187837a;

    JacksonResponseBodyConverter(ObjectReader objectReader) {
        this.f187837a = objectReader;
    }

    @Override // retrofit2.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Object convert(ResponseBody responseBody) {
        try {
            return this.f187837a.m63275B(responseBody.charStream());
        } finally {
            responseBody.close();
        }
    }
}
