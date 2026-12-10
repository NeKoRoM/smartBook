package p000a;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: a.x0 */
/* JADX INFO: loaded from: classes8.dex */
public final class C0236x0 implements Converter<ResponseBody, C0116l0> {

    /* JADX INFO: renamed from: a */
    public static final a f1263a = new a();

    /* JADX INFO: renamed from: a.x0$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class a extends Converter.Factory {
        @Override // retrofit2.Converter.Factory
        public final Converter responseBodyConverter(Type type, Annotation[] annotations, Retrofit retrofit) {
            Intrinsics.m151744j(type, "type");
            Intrinsics.m151744j(annotations, "annotations");
            Intrinsics.m151744j(retrofit, "retrofit");
            if (type == C0116l0.class) {
                return new C0236x0();
            }
            return null;
        }
    }

    @Override // retrofit2.Converter
    public final Object convert(Object obj) {
        ResponseBody responseBody = (ResponseBody) obj;
        Intrinsics.m151744j(responseBody, "responseBody");
        Document documentM164089a = Jsoup.m164089a(responseBody.string());
        Intrinsics.m151743i(documentM164089a, "parse(responseBody.string())");
        return new C0116l0(documentM164089a);
    }
}
