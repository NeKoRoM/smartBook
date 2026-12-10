package ru.yoomoney.sdk.kassa.payments.http;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import ru.yoomoney.sdk.kassa.payments.secure.C27728i;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.http.e */
/* JADX INFO: loaded from: classes12.dex */
@SourceDebugExtension
public final class C27275e implements Interceptor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C27728i f192611a;

    public C27275e(C27728i c27728i) {
        this.f192611a = c27728i;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        String strMo167095f;
        Intrinsics.m151744j(chain, "chain");
        C27728i c27728i = this.f192611a;
        String strMo167149c = null;
        String string = c27728i.f193779a.getString("userAuthToken", null);
        String str = string != null ? (String) c27728i.f193781c.invoke(string) : null;
        if (str == null || str.length() == 0 || (strMo167095f = this.f192611a.mo167095f()) == null || strMo167095f.length() == 0) {
            strMo167149c = this.f192611a.mo167149c();
        } else {
            C27728i c27728i2 = this.f192611a;
            String string2 = c27728i2.f193779a.getString("userAuthToken", null);
            if (string2 != null) {
                strMo167149c = (String) c27728i2.f193781c.invoke(string2);
            }
        }
        Request request = chain.request();
        if (strMo167149c != null) {
            request = request.newBuilder().header("Passport-Authorization", strMo167149c).build();
        }
        return chain.proceed(request);
    }
}
