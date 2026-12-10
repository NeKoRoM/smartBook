package p000a;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import spay.sdk.domain.model.Scenarios;
import spay.sdk.domain.model.response.ContentResponse;
import spay.sdk.domain.model.response.ListOfCardsResponseBody;
import spay.sdk.domain.model.response.OrderScreenDataResponse;
import spay.sdk.domain.model.response.SessionIdResponseBody;

/* JADX INFO: renamed from: a.s1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C0187s1 implements InterfaceC0087i1 {

    /* JADX INFO: renamed from: a */
    public ContentResponse f1010a;

    /* JADX INFO: renamed from: b */
    public ContentResponse f1011b;

    /* JADX INFO: renamed from: c */
    public ContentResponse f1012c;

    /* JADX INFO: renamed from: d */
    public C0070g4 f1013d;

    /* JADX INFO: renamed from: e */
    public C0170q4 f1014e;

    /* JADX INFO: renamed from: f */
    public C0211u5 f1015f;

    /* JADX INFO: renamed from: g */
    public C0211u5 f1016g;

    /* JADX INFO: renamed from: h */
    public final MutableStateFlow f1017h;

    /* JADX INFO: renamed from: i */
    public final StateFlow f1018i;

    /* JADX INFO: renamed from: j */
    public final MutableStateFlow f1019j;

    /* JADX INFO: renamed from: k */
    public String f1020k;

    /* JADX INFO: renamed from: l */
    public boolean f1021l;

    /* JADX INFO: renamed from: m */
    public Integer f1022m;

    public C0187s1() {
        MutableStateFlow mutableStateFlowM159308a = StateFlowKt.m159308a(null);
        this.f1017h = mutableStateFlowM159308a;
        this.f1018i = FlowKt.m159099c(mutableStateFlowM159308a);
        this.f1019j = StateFlowKt.m159308a(null);
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: a */
    public final C0070g4 mo71a() {
        return this.f1013d;
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: a */
    public final void mo72a(int i3) {
        this.f1022m = Integer.valueOf(i3);
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: a */
    public final void mo73a(InterfaceC0087i1.a type) {
        Intrinsics.m151744j(type, "type");
        int iOrdinal = type.ordinal();
        if (iOrdinal == 0) {
            this.f1010a = null;
            return;
        }
        if (iOrdinal == 1) {
            this.f1011b = null;
            return;
        }
        if (iOrdinal == 2) {
            this.f1012c = null;
            return;
        }
        if (iOrdinal == 3) {
            this.f1010a = null;
            this.f1011b = null;
            this.f1012c = null;
        } else {
            if (iOrdinal != 4) {
                return;
            }
            this.f1010a = null;
            this.f1011b = null;
            this.f1012c = null;
            this.f1013d = null;
            this.f1014e = null;
            this.f1015f = null;
            this.f1016g = null;
        }
        this.f1017h.setValue(null);
        this.f1020k = null;
        this.f1021l = false;
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: a */
    public final void mo74a(String str) {
        this.f1020k = str;
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: a */
    public final void mo75a(Map linksWithTitles) {
        Intrinsics.m151744j(linksWithTitles, "linksWithTitles");
        this.f1019j.setValue(linksWithTitles);
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: a */
    public final void mo76a(boolean z2) {
        this.f1021l = z2;
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: b */
    public final C0170q4 mo77b() {
        return this.f1014e;
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: b */
    public final void mo78b(ContentResponse response) {
        Intrinsics.m151744j(response, "response");
        this.f1010a = response;
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: c */
    public final void mo79c(C0211u5 c0211u5) {
        this.f1016g = c0211u5;
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: c */
    public final boolean mo80c() {
        return this.f1018i.getValue() != null;
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: d */
    public final Integer mo81d() {
        return this.f1022m;
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: d */
    public final void mo82d(OrderScreenDataResponse orderScreenDataResponse) {
        this.f1017h.setValue(orderScreenDataResponse);
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: e */
    public final ContentResponse mo83e() {
        return this.f1010a;
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: e */
    public final void mo84e(C0211u5 c0211u5) {
        this.f1015f = c0211u5;
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: f */
    public final StateFlow mo85f() {
        return this.f1018i;
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: f */
    public final void mo86f(C0070g4 c0070g4) {
        this.f1013d = c0070g4;
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: g */
    public final List mo87g() {
        ListOfCardsResponseBody listOfCardsResponseBody;
        ContentResponse contentResponse = this.f1011b;
        if (contentResponse == null || (listOfCardsResponseBody = (ListOfCardsResponseBody) contentResponse.getContent()) == null) {
            return null;
        }
        return listOfCardsResponseBody.getPaymentToolInfo();
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: g */
    public final void mo88g(C0170q4 c0170q4) {
        this.f1014e = c0170q4;
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: h */
    public final ContentResponse mo89h() {
        return this.f1012c;
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: h */
    public final void mo90h(ContentResponse response) {
        Intrinsics.m151744j(response, "response");
        this.f1011b = response;
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: i */
    public final void mo91i(ContentResponse paymentPlanBnplResponseBodyContentResponse) {
        Intrinsics.m151744j(paymentPlanBnplResponseBodyContentResponse, "paymentPlanBnplResponseBodyContentResponse");
        this.f1012c = paymentPlanBnplResponseBodyContentResponse;
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: i */
    public final boolean mo92i() {
        return !Intrinsics.m151739e(mo94k(), "-1");
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: j */
    public final C0211u5 mo93j() {
        return this.f1016g;
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: k */
    public final String mo94k() {
        SessionIdResponseBody sessionIdResponseBody;
        String sessionId;
        ContentResponse contentResponse = this.f1010a;
        return (contentResponse == null || (sessionIdResponseBody = (SessionIdResponseBody) contentResponse.getContent()) == null || (sessionId = sessionIdResponseBody.getSessionId()) == null) ? "-1" : sessionId;
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: l */
    public final String mo95l() {
        C0070g4 c0070g4 = this.f1013d;
        String str = c0070g4 != null ? c0070g4.f437b : null;
        return str == null ? "" : str;
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: m */
    public final StateFlow mo96m() {
        return FlowKt.m159099c(this.f1019j);
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: n */
    public final ContentResponse mo97n() {
        return this.f1011b;
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: o */
    public final C0211u5 mo98o() {
        return this.f1015f;
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: p */
    public final String mo99p() {
        return this.f1020k;
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: q */
    public final boolean mo100q() {
        return this.f1021l;
    }

    @Override // p000a.InterfaceC0087i1
    /* JADX INFO: renamed from: r */
    public final Scenarios mo101r() {
        return this.f1014e != null ? Scenarios.ManualPayScenario.INSTANCE : Scenarios.AutoPayScenario.INSTANCE;
    }
}
