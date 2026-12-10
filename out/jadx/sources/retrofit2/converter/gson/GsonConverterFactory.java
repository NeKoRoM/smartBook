package retrofit2.converter.gson;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes10.dex */
public final class GsonConverterFactory extends Converter.Factory {

    /* JADX INFO: renamed from: a */
    private final Gson f187828a;

    private GsonConverterFactory(Gson gson) {
        this.f187828a = gson;
    }

    /* JADX INFO: renamed from: a */
    public static GsonConverterFactory m165570a() {
        return m165571b(new Gson());
    }

    /* JADX INFO: renamed from: b */
    public static GsonConverterFactory m165571b(Gson gson) {
        if (gson != null) {
            return new GsonConverterFactory(gson);
        }
        throw new NullPointerException("gson == null");
    }

    @Override // retrofit2.Converter.Factory
    public Converter requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        return new GsonRequestBodyConverter(this.f187828a, this.f187828a.m87084o(TypeToken.m87427b(type)));
    }

    @Override // retrofit2.Converter.Factory
    public Converter responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        return new GsonResponseBodyConverter(this.f187828a, this.f187828a.m87084o(TypeToken.m87427b(type)));
    }
}
