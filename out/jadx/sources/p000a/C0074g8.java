package p000a;

import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;
import spay.sdk.domain.model.response.ContentResponse;
import spay.sdk.domain.model.response.SPayApiError;

/* JADX INFO: renamed from: a.g8 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0074g8 {
    /* JADX INFO: renamed from: a */
    public static final ContentResponse m58a(Response response) {
        C0026c2 c0026c2;
        Intrinsics.m151744j(response, "<this>");
        Object objM165518a = response.m165518a();
        SPayApiError sPayApiErrorMo18a = null;
        InterfaceC0137n1 interfaceC0137n1 = objM165518a instanceof InterfaceC0137n1 ? (InterfaceC0137n1) objM165518a : null;
        Object objMo18a = interfaceC0137n1 != null ? interfaceC0137n1.mo18a() : null;
        ResponseBody responseBodyM165520d = response.m165520d();
        if (responseBodyM165520d != null && (c0026c2 = (C0026c2) new Gson().m87080k(responseBodyM165520d.charStream(), C0026c2.class)) != null) {
            sPayApiErrorMo18a = c0026c2.mo18a();
        }
        return new ContentResponse(objMo18a, sPayApiErrorMo18a, response.m165519b());
    }
}
