package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.InterfaceC19813g;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Kh */
/* JADX INFO: loaded from: classes8.dex */
public class C20111Kh {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20136Lh f145547a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final InterfaceC19813g f145548b;

    public C20111Kh() {
        this(new C20136Lh(), C20211Oh.m130885a());
    }

    @VisibleForTesting
    C20111Kh(@NonNull C20136Lh c20136Lh, @NonNull InterfaceC19813g interfaceC19813g) {
        this.f145547a = c20136Lh;
        this.f145548b = interfaceC19813g;
    }

    /* JADX INFO: renamed from: a */
    public void m130654a(@NonNull C20809lg.e.a aVar) {
        String string;
        InterfaceC19813g interfaceC19813g = this.f145548b;
        this.f145547a.getClass();
        try {
            string = new JSONObject().put("id", aVar.f148167a).toString();
        } catch (Throwable th) {
            string = th.toString();
        }
        interfaceC19813g.mo129981b("provided_request_schedule", string);
    }

    /* JADX INFO: renamed from: a */
    public void m130655a(@NonNull C20809lg.e.b bVar) {
        this.f145548b.mo129981b("provided_request_result", this.f145547a.m130717a(bVar));
    }

    /* JADX INFO: renamed from: b */
    public void m130656b(@NonNull C20809lg.e.a aVar) {
        String string;
        InterfaceC19813g interfaceC19813g = this.f145548b;
        this.f145547a.getClass();
        try {
            string = new JSONObject().put("id", aVar.f148167a).toString();
        } catch (Throwable th) {
            string = th.toString();
        }
        interfaceC19813g.mo129981b("provided_request_send", string);
    }
}
