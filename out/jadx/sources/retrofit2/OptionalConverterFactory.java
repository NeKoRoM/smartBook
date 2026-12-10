package retrofit2;

import android.annotation.TargetApi;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import okhttp3.ResponseBody;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: loaded from: classes10.dex */
@TargetApi(24)
@IgnoreJRERequirement
public final class OptionalConverterFactory extends Converter.Factory {

    /* JADX INFO: loaded from: classes2.dex */
    @IgnoreJRERequirement
    static final class OptionalConverter<T> implements Converter<ResponseBody, Optional<T>> {

        /* JADX INFO: renamed from: a */
        private final Converter f187662a;

        OptionalConverter(Converter converter) {
            this.f187662a = converter;
        }

        @Override // retrofit2.Converter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Optional convert(ResponseBody responseBody) {
            return Optional.ofNullable(this.f187662a.convert(responseBody));
        }
    }

    OptionalConverterFactory() {
    }

    @Override // retrofit2.Converter.Factory
    public Converter responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        if (Converter.Factory.getRawType(type) != AbstractC26068i.m165592a()) {
            return null;
        }
        return new OptionalConverter(retrofit.m165532h(Converter.Factory.getParameterUpperBound(0, (ParameterizedType) type), annotationArr));
    }
}
