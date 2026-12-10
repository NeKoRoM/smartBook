package p000a;

import java.util.List;
import java.util.Map;
import kotlinx.coroutines.flow.StateFlow;
import spay.sdk.domain.model.Scenarios;
import spay.sdk.domain.model.response.ContentResponse;
import spay.sdk.domain.model.response.OrderScreenDataResponse;

/* JADX INFO: renamed from: a.i1 */
/* JADX INFO: loaded from: classes11.dex */
public interface InterfaceC0087i1 {

    /* JADX INFO: renamed from: a.i1$a */
    /* JADX INFO: loaded from: classes7.dex */
    public enum a {
        /* JADX INFO: Fake field, exist only in values array */
        SESSION_ID,
        /* JADX INFO: Fake field, exist only in values array */
        LIST_OF_CARDS,
        /* JADX INFO: Fake field, exist only in values array */
        BNPL_PLAN,
        ALL_RESPONSES,
        ALL
    }

    /* JADX INFO: renamed from: a */
    C0070g4 mo71a();

    /* JADX INFO: renamed from: a */
    void mo72a(int i3);

    /* JADX INFO: renamed from: a */
    void mo73a(a aVar);

    /* JADX INFO: renamed from: a */
    void mo74a(String str);

    /* JADX INFO: renamed from: a */
    void mo75a(Map map);

    /* JADX INFO: renamed from: a */
    void mo76a(boolean z2);

    /* JADX INFO: renamed from: b */
    C0170q4 mo77b();

    /* JADX INFO: renamed from: b */
    void mo78b(ContentResponse contentResponse);

    /* JADX INFO: renamed from: c */
    void mo79c(C0211u5 c0211u5);

    /* JADX INFO: renamed from: c */
    boolean mo80c();

    /* JADX INFO: renamed from: d */
    Integer mo81d();

    /* JADX INFO: renamed from: d */
    void mo82d(OrderScreenDataResponse orderScreenDataResponse);

    /* JADX INFO: renamed from: e */
    ContentResponse mo83e();

    /* JADX INFO: renamed from: e */
    void mo84e(C0211u5 c0211u5);

    /* JADX INFO: renamed from: f */
    StateFlow mo85f();

    /* JADX INFO: renamed from: f */
    void mo86f(C0070g4 c0070g4);

    /* JADX INFO: renamed from: g */
    List mo87g();

    /* JADX INFO: renamed from: g */
    void mo88g(C0170q4 c0170q4);

    /* JADX INFO: renamed from: h */
    ContentResponse mo89h();

    /* JADX INFO: renamed from: h */
    void mo90h(ContentResponse contentResponse);

    /* JADX INFO: renamed from: i */
    void mo91i(ContentResponse contentResponse);

    /* JADX INFO: renamed from: i */
    boolean mo92i();

    /* JADX INFO: renamed from: j */
    C0211u5 mo93j();

    /* JADX INFO: renamed from: k */
    String mo94k();

    /* JADX INFO: renamed from: l */
    String mo95l();

    /* JADX INFO: renamed from: m */
    StateFlow mo96m();

    /* JADX INFO: renamed from: n */
    ContentResponse mo97n();

    /* JADX INFO: renamed from: o */
    C0211u5 mo98o();

    /* JADX INFO: renamed from: p */
    String mo99p();

    /* JADX INFO: renamed from: q */
    boolean mo100q();

    /* JADX INFO: renamed from: r */
    Scenarios mo101r();
}
