package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ah */
/* JADX INFO: loaded from: classes7.dex */
class C19861Ah implements C20257Qd.a {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C19961Eh f144824a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C21161yh f144825b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ C21188zh f144826c;

    C19861Ah(C21188zh c21188zh, C19961Eh c19961Eh, C21161yh c21161yh) {
        this.f144826c = c21188zh;
        this.f144824a = c19961Eh;
        this.f144825b = c21161yh;
    }

    @Override // com.yandex.metrica.impl.p356ob.C20257Qd.a
    /* JADX INFO: renamed from: a */
    public void mo130040a() {
        C21161yh c21161yh = this.f144825b;
        C19961Eh c19961Eh = this.f144824a;
        List<C20036Hh> list = c19961Eh.f145075a;
        String str = c19961Eh.f145076b;
        this.f144826c.f149390f.getClass();
        c21161yh.m133461a(new C19961Eh(list, str, System.currentTimeMillis(), true, false));
    }

    @Override // com.yandex.metrica.impl.p356ob.C20257Qd.a
    /* JADX INFO: renamed from: a */
    public void mo130041a(@NonNull String str, @NonNull byte[] bArr) {
        List<C20036Hh> listM133538a = this.f144826c.f149387c.m133538a(this.f144826c.f149388d.m131856a(bArr, "af9202nao18gswqp"));
        C21161yh c21161yh = this.f144825b;
        this.f144826c.f149390f.getClass();
        c21161yh.m133461a(new C19961Eh(listM133538a, str, System.currentTimeMillis(), true, false));
    }

    @Override // com.yandex.metrica.impl.p356ob.C20257Qd.a
    @Nullable
    /* JADX INFO: renamed from: b */
    public String mo130042b() {
        return this.f144824a.f145076b;
    }

    @Override // com.yandex.metrica.impl.p356ob.C20257Qd.a
    /* JADX INFO: renamed from: c */
    public void mo130043c() {
        this.f144825b.m133460a();
    }
}
