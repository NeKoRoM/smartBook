package ru.yoomoney.sdk.kassa.payments.api.config;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.HttpException;
import retrofit2.Response;
import ru.yoomoney.sdk.kassa.payments.api.failures.InterfaceC27011a;
import ru.yoomoney.sdk.kassa.payments.model.C27368b;
import ru.yoomoney.sdk.kassa.payments.model.mapper.C27396e;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.api.config.b */
/* JADX INFO: loaded from: classes14.dex */
public final class C27006b implements InterfaceC27011a {

    /* JADX INFO: renamed from: a */
    public final ObjectMapper f191764a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC27011a f191765b;

    public C27006b(ObjectMapper objectMapper, InterfaceC27011a fallbackApiErrorMapper) {
        Intrinsics.m151744j(objectMapper, "objectMapper");
        Intrinsics.m151744j(fallbackApiErrorMapper, "fallbackApiErrorMapper");
        this.f191764a = objectMapper;
        this.f191765b = fallbackApiErrorMapper;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.api.failures.InterfaceC27011a
    /* JADX INFO: renamed from: a */
    public final Exception mo166915a(Response response) {
        Intrinsics.m151744j(response, "response");
        if (response.m165520d() == null) {
            return this.f191765b.mo166915a(response);
        }
        try {
            ObjectMapper objectMapper = this.f191764a;
            ResponseBody responseBodyM165520d = response.m165520d();
            JsonNode jsonNodeM63226K = objectMapper.m63226K(responseBodyM165520d != null ? responseBodyM165520d.string() : null);
            if (jsonNodeM63226K.mo63165p("error") == null) {
                return new HttpException(response);
            }
            Object objMo62077b = this.f191764a.mo62077b(jsonNodeM63226K.mo63165p("error"), InterfaceC27005a.class);
            Intrinsics.m151743i(objMo62077b, "objectMapper.treeToValue…gumentsError::class.java)");
            return new C27368b(C27396e.m167037a((InterfaceC27005a) objMo62077b));
        } catch (Exception e3) {
            return e3;
        }
    }
}
