package retrofit2.converter.jackson;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.android.gms.ads.RequestConfiguration;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u00020\u00060\u0004\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ(\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\r"}, m150671d2 = {"Lretrofit2/converter/jackson/ResultJacksonResponseBodyConverter;", "", "()V", "requestBodyConverter", "Lretrofit2/Converter;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lokhttp3/RequestBody;", "type", "Ljava/lang/reflect/Type;", "mapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "responseBodyConverter", "Lokhttp3/ResponseBody;", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ResultJacksonResponseBodyConverter {

    @NotNull
    public static final ResultJacksonResponseBodyConverter INSTANCE = new ResultJacksonResponseBodyConverter();

    private ResultJacksonResponseBodyConverter() {
    }

    @NotNull
    public final <T> Converter<T, RequestBody> requestBodyConverter(@NotNull Type type, @NotNull ObjectMapper mapper) {
        Intrinsics.m151744j(type, "type");
        Intrinsics.m151744j(mapper, "mapper");
        return new JacksonRequestBodyConverter(mapper.m63248e0(mapper.m63223H().m65427K(type)));
    }

    @NotNull
    public final <T> Converter<ResponseBody, T> responseBodyConverter(@NotNull Type type, @NotNull ObjectMapper mapper) {
        Intrinsics.m151744j(type, "type");
        Intrinsics.m151744j(mapper, "mapper");
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            if (Intrinsics.m151739e(parameterizedType.getRawType(), Result.class)) {
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                Intrinsics.m151743i(actualTypeArguments, "type.actualTypeArguments");
                return new JacksonResponseBodyConverter(mapper.m63232Q(mapper.m63223H().m65427K((Type) ArraysKt.m150996q0(actualTypeArguments))));
            }
        }
        return new JacksonResponseBodyConverter(mapper.m63232Q(mapper.m63223H().m65427K(type)));
    }
}
