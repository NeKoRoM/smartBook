package retrofit2.converter.scalars;

import okhttp3.MediaType;
import okhttp3.RequestBody;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes2.dex */
final class ScalarRequestBodyConverter<T> implements Converter<T, RequestBody> {

    /* JADX INFO: renamed from: a */
    static final ScalarRequestBodyConverter f187838a = new ScalarRequestBodyConverter();

    /* JADX INFO: renamed from: b */
    private static final MediaType f187839b = MediaType.get("text/plain; charset=UTF-8");

    private ScalarRequestBodyConverter() {
    }

    @Override // retrofit2.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public RequestBody convert(Object obj) {
        return RequestBody.create(f187839b, String.valueOf(obj));
    }
}
