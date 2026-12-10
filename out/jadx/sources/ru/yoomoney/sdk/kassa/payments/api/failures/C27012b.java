package ru.yoomoney.sdk.kassa.payments.api.failures;

import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.HttpException;
import retrofit2.Response;
import ru.yoomoney.sdk.kassa.payments.api.C27002a;
import ru.yoomoney.sdk.kassa.payments.model.C27419w;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.api.failures.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C27012b implements InterfaceC27011a {

    /* JADX INFO: renamed from: a */
    public final ObjectMapper f191766a;

    public C27012b(ObjectMapper objectMapper) {
        Intrinsics.m151744j(objectMapper, "objectMapper");
        this.f191766a = objectMapper;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.api.failures.InterfaceC27011a
    /* JADX INFO: renamed from: a */
    public final Exception mo166915a(Response response) {
        Intrinsics.m151744j(response, "response");
        if (response.m165519b() == 304) {
            return C27419w.f192811b;
        }
        if (response.m165520d() == null) {
            return new HttpException(response);
        }
        try {
            ObjectMapper objectMapper = this.f191766a;
            ResponseBody responseBodyM165520d = response.m165520d();
            C27002a errorResponse = (C27002a) objectMapper.m63231P(responseBodyM165520d != null ? responseBodyM165520d.string() : null, C27002a.class);
            Intrinsics.m151743i(errorResponse, "errorResponse");
            Intrinsics.m151744j(errorResponse, "<this>");
            errorResponse.getClass();
            Intrinsics.m151744j(null, "<this>");
            throw null;
        } catch (Exception e3) {
            return e3;
        }
    }
}
