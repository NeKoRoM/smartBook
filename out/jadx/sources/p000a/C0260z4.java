package p000a;

import dagger.Module;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.CertificatePinner;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.logging.HttpLoggingInterceptor;
import org.threeten.p424bp.ZonedDateTime;
import org.threeten.p424bp.format.DateTimeFormatter;
import p000a.C0260z4;
import ru.yoomoney.sdk.auth.net.HttpHeaders;
import timber.log.Timber;

/* JADX INFO: renamed from: a.z4 */
/* JADX INFO: loaded from: classes.dex */
@Module
public final class C0260z4 {

    /* JADX INFO: renamed from: a */
    public Pair f1335a = new Pair("", "");

    /* JADX INFO: renamed from: b */
    public static OkHttpClient.Builder m159b(InterfaceC0231w5 sslInteractor, Interceptor interceptor, HttpLoggingInterceptor loggingInterceptor) {
        Intrinsics.m151744j(sslInteractor, "sslInteractor");
        Intrinsics.m151744j(interceptor, "interceptor");
        Intrinsics.m151744j(loggingInterceptor, "loggingInterceptor");
        OkHttpClient.Builder timeout = new OkHttpClient().newBuilder().readTimeout(20000L, TimeUnit.MILLISECONDS);
        X509TrustManager x509TrustManagerMo64a = sslInteractor.mo64a();
        SSLSocketFactory socketFactory = sslInteractor.mo66c().getSocketFactory();
        Intrinsics.m151743i(socketFactory, "socketFactory");
        return timeout.sslSocketFactory(socketFactory, x509TrustManagerMo64a).hostnameVerifier(new HostnameVerifier() { // from class: b.u
            @Override // javax.net.ssl.HostnameVerifier
            public final boolean verify(String str, SSLSession sSLSession) {
                return C0260z4.m162e(str, sSLSession);
            }
        }).addInterceptor(interceptor).addNetworkInterceptor(loggingInterceptor);
    }

    /* JADX INFO: renamed from: c */
    public static OkHttpClient m160c(OkHttpClient.Builder okHttpBuilder) {
        Intrinsics.m151744j(okHttpBuilder, "okHttpBuilder");
        final List listQ = CollectionsKt.m151045q("gate1.spaymentsplus.ru", "cms-res.online.sberbank.ru", "psi.gate1.spaymentsplus.ru", "ift.gate1.spaymentsplus.ru", "test.stat.online.sberbank.ru", "ecomtest.sberbank.ru", "ift.gate2.spaymentsplus.ru", "platichastyami.ru");
        return okHttpBuilder.hostnameVerifier(new HostnameVerifier() { // from class: b.v
            @Override // javax.net.ssl.HostnameVerifier
            public final boolean verify(String str, SSLSession sSLSession) {
                return C0260z4.m163f(listQ, str, sSLSession);
            }
        }).certificatePinner(new CertificatePinner.Builder().add("gate1.spaymentsplus.ru", "sha256/7elmVcrqe5LqpkOcZLcur1PUzJuCB56JAjzUweAxS2E=").add("ift.gate1.spaymentsplus.ru", "sha256/AcoaewjULXO16biY5lTYoeDGuovoBDGKMgwh3fyDjDY=", "sha256/BEeqSxjEi56NsW6RgJKG3Sfv1qULqA0whOuecLqOHco=").add("cms-res.online.sberbank.ru", "sha256/Ei1eHlfkJAM6yEvZMEz/u6geFBk7ZYkeJFMGkTLJZ+c=").add("test.stat.online.sberbank.ru", "sha256/6X/tipg/L8FK8Oc1cjhP4TcNp/U8JnO3GO4yMUhDe8g=").add("ift.gate2.spaymentsplus.ru", "sha256/ilPFlvGVgUY9unTxWhbEXXgAdgENG9LPA3sSylAFQXA=").build()).build();
    }

    /* JADX INFO: renamed from: d */
    public static final Response m161d(C0260z4 this$0, C0055f globalExceptionHandler, Interceptor.Chain chain) throws IOException {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(globalExceptionHandler, "$globalExceptionHandler");
        Intrinsics.m151744j(chain, "chain");
        Request request = chain.request();
        if (((CharSequence) this$0.f1335a.m150681e()).length() > 0) {
            request = request.newBuilder().addHeader("Cookie", (String) this$0.f1335a.m150681e()).addHeader("x-pod-sticky", (String) this$0.f1335a.m150682f()).build();
        }
        Request.Builder builderNewBuilder = request.newBuilder();
        String string = UUID.randomUUID().toString();
        Intrinsics.m151743i(string, "randomUUID().toString()");
        Request.Builder builderAddHeader = builderNewBuilder.addHeader("RqUID", StringsKt.m157963J(string, "-", "", false, 4, null));
        String str = ZonedDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ssXXX"));
        Intrinsics.m151743i(str, "now()\n            .forma…ATE_TIME_FORMAT_PATTERN))");
        Request request2 = builderAddHeader.addHeader("UserTm", str).addHeader(HttpHeaders.ACCEPT_LANGUAGE, "RU").build();
        globalExceptionHandler.getClass();
        Intrinsics.m151744j(chain, "chain");
        Intrinsics.m151744j(request2, "request");
        try {
            Response responseProceed = chain.proceed(request2);
            if (responseProceed.code() == globalExceptionHandler.f375b) {
                C0125m c0125m = globalExceptionHandler.f374a;
                EnumC0095j enumC0095j = EnumC0095j.f517A;
                c0125m.getClass();
                C0125m.m115a(enumC0095j, null);
            }
            Timber.Companion companion = Timber.INSTANCE;
            StringBuilder sb = new StringBuilder("REQUEST TO ");
            Intrinsics.m151744j(responseProceed, "<this>");
            sb.append(responseProceed.request().url().pathSegments().get(responseProceed.request().url().pathSize() - 1));
            sb.append(" : ");
            sb.append(request2);
            companion.mo168040g(sb.toString(), new Object[0]);
            if (responseProceed.headers().get("set-cookie") != null && responseProceed.headers().get("x-pod-sticky") != null) {
                Pair pair = this$0.f1335a;
                String str2 = responseProceed.headers().get("set-cookie");
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = responseProceed.headers().get("x-pod-sticky");
                this$0.f1335a = pair.m150680c(str2, str3 != null ? str3 : "");
            }
            StringBuilder sb2 = new StringBuilder("RESPONSE FROM ");
            Intrinsics.m151744j(responseProceed, "<this>");
            sb2.append(responseProceed.request().url().pathSegments().get(responseProceed.request().url().pathSize() - 1));
            sb2.append(" : ");
            Intrinsics.m151744j(responseProceed, "<this>");
            ResponseBody responseBodyCopy = responseProceed.peekBody(Long.MAX_VALUE);
            Intrinsics.m151744j(responseProceed, "<this>");
            Intrinsics.m151744j(responseBodyCopy, "responseBodyCopy");
            sb2.append(responseProceed + "\n\nHeaders:\n" + responseProceed.headers() + "\n\nBody:\n{" + responseBodyCopy.string() + "\n\n");
            companion.mo168040g(sb2.toString(), new Object[0]);
            return responseProceed;
        } catch (SocketTimeoutException e3) {
            C0125m c0125m2 = globalExceptionHandler.f374a;
            EnumC0095j enumC0095j2 = EnumC0095j.f518B;
            c0125m2.getClass();
            C0125m.m115a(enumC0095j2, null);
            throw e3;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m162e(String str, SSLSession sSLSession) {
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m163f(List trustedHostsList, String str, SSLSession sSLSession) {
        Intrinsics.m151744j(trustedHostsList, "$trustedHostsList");
        return trustedHostsList.contains(str);
    }

    /* JADX INFO: renamed from: a */
    public final Interceptor m164a(final C0055f globalExceptionHandler) {
        Intrinsics.m151744j(globalExceptionHandler, "globalExceptionHandler");
        return new Interceptor() { // from class: b.t
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                return C0260z4.m161d(this.f49652a, globalExceptionHandler, chain);
            }
        };
    }
}
