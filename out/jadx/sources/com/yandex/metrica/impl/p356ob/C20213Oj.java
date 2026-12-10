package com.yandex.metrica.impl.p356ob;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.C21199l;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Oj */
/* JADX INFO: loaded from: classes.dex */
public class C20213Oj implements InterfaceC20550c1 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Handler f145843a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final InterfaceExecutorC21005sn f145844b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final InterfaceExecutorC21005sn f145845c;

    @VisibleForTesting
    public C20213Oj(@NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull Handler handler, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn2, @NonNull C20467Z c20467z) {
        this.f145844b = interfaceExecutorC21005sn;
        this.f145843a = handler;
        this.f145845c = interfaceExecutorC21005sn2;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20550c1
    @NonNull
    /* JADX INFO: renamed from: a */
    public C19893C mo130893a() {
        return new C19893C(this.f145845c);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20550c1
    /* JADX INFO: renamed from: a */
    public void mo130894a(@NonNull C21199l c21199l, @NonNull InterfaceC20443Y0 interfaceC20443Y0) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20550c1
    /* JADX INFO: renamed from: a */
    public void mo130895a(@Nullable Map<String, Object> map) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20550c1
    @NonNull
    /* JADX INFO: renamed from: b */
    public InterfaceExecutorC21005sn mo130896b() {
        return this.f145844b;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20550c1
    @NonNull
    /* JADX INFO: renamed from: c */
    public Handler mo130897c() {
        return this.f145843a;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20550c1
    @NonNull
    /* JADX INFO: renamed from: d */
    public InterfaceC20805lc mo130898d() {
        return new C20643fc();
    }
}
