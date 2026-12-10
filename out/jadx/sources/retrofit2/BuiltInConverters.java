package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.Unit;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.http.Streaming;

/* JADX INFO: loaded from: classes13.dex */
final class BuiltInConverters extends Converter.Factory {

    /* JADX INFO: loaded from: classes.dex */
    static final class BufferingResponseBodyConverter implements Converter<ResponseBody, ResponseBody> {

        /* JADX INFO: renamed from: a */
        static final BufferingResponseBodyConverter f187597a = new BufferingResponseBodyConverter();

        BufferingResponseBodyConverter() {
        }

        @Override // retrofit2.Converter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResponseBody convert(ResponseBody responseBody) {
            try {
                return Utils.m165543a(responseBody);
            } finally {
                responseBody.close();
            }
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class RequestBodyConverter implements Converter<RequestBody, RequestBody> {

        /* JADX INFO: renamed from: a */
        static final RequestBodyConverter f187598a = new RequestBodyConverter();

        RequestBodyConverter() {
        }

        @Override // retrofit2.Converter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RequestBody convert(RequestBody requestBody) {
            return requestBody;
        }
    }

    static final class StreamingResponseBodyConverter implements Converter<ResponseBody, ResponseBody> {

        /* JADX INFO: renamed from: a */
        static final StreamingResponseBodyConverter f187599a = new StreamingResponseBodyConverter();

        StreamingResponseBodyConverter() {
        }

        @Override // retrofit2.Converter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResponseBody convert(ResponseBody responseBody) {
            return responseBody;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class ToStringConverter implements Converter<Object, String> {

        /* JADX INFO: renamed from: a */
        static final ToStringConverter f187600a = new ToStringConverter();

        ToStringConverter() {
        }

        @Override // retrofit2.Converter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String convert(Object obj) {
            return obj.toString();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class UnitResponseBodyConverter implements Converter<ResponseBody, Unit> {

        /* JADX INFO: renamed from: a */
        static final UnitResponseBodyConverter f187601a = new UnitResponseBodyConverter();

        UnitResponseBodyConverter() {
        }

        @Override // retrofit2.Converter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit convert(ResponseBody responseBody) {
            responseBody.close();
            return Unit.f175455a;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class VoidResponseBodyConverter implements Converter<ResponseBody, Void> {

        /* JADX INFO: renamed from: a */
        static final VoidResponseBodyConverter f187602a = new VoidResponseBodyConverter();

        VoidResponseBodyConverter() {
        }

        @Override // retrofit2.Converter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void convert(ResponseBody responseBody) {
            responseBody.close();
            return null;
        }
    }

    BuiltInConverters() {
    }

    @Override // retrofit2.Converter.Factory
    public Converter requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        if (RequestBody.class.isAssignableFrom(Utils.m165550h(type))) {
            return RequestBodyConverter.f187598a;
        }
        return null;
    }

    @Override // retrofit2.Converter.Factory
    public Converter responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        if (type == ResponseBody.class) {
            return Utils.m165554l(annotationArr, Streaming.class) ? StreamingResponseBodyConverter.f187599a : BufferingResponseBodyConverter.f187597a;
        }
        if (type == Void.class) {
            return VoidResponseBodyConverter.f187602a;
        }
        if (Utils.m165555m(type)) {
            return UnitResponseBodyConverter.f187601a;
        }
        return null;
    }
}
