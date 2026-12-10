package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Sa */
/* JADX INFO: loaded from: classes.dex */
class C20303Sa implements InterfaceC21179z8 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC21179z8 f146255a;

    public C20303Sa(@NonNull Context context, @NonNull EnumC19927D8 enumC19927D8, @NonNull InterfaceC21179z8 interfaceC21179z8) {
        this.f146255a = interfaceC21179z8;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21179z8
    /* JADX INFO: renamed from: a */
    public int mo131156a(String str, int i3) {
        return this.f146255a.mo131156a(str, i3);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21179z8
    /* JADX INFO: renamed from: a */
    public long mo131157a(String str, long j3) {
        return this.f146255a.mo131157a(str, j3);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21179z8
    /* JADX INFO: renamed from: a */
    public InterfaceC21179z8 mo131158a(String str, String str2) {
        this.f146255a.mo131158a(str, str2);
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21179z8
    /* JADX INFO: renamed from: a */
    public InterfaceC21179z8 mo131159a(String str, boolean z2) {
        this.f146255a.mo131159a(str, z2);
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21179z8
    @NonNull
    /* JADX INFO: renamed from: a */
    public Set<String> mo131160a() {
        return this.f146255a.mo131160a();
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21179z8
    /* JADX INFO: renamed from: a */
    public boolean mo131162a(@NonNull String str) {
        return this.f146255a.mo131162a(str);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21179z8
    /* JADX INFO: renamed from: b */
    public InterfaceC21179z8 mo131163b(String str) {
        this.f146255a.mo131163b(str);
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21179z8
    /* JADX INFO: renamed from: b */
    public InterfaceC21179z8 mo131164b(String str, int i3) {
        this.f146255a.mo131164b(str, i3);
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21179z8
    /* JADX INFO: renamed from: b */
    public InterfaceC21179z8 mo131165b(String str, long j3) {
        this.f146255a.mo131165b(str, j3);
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21179z8
    @Nullable
    /* JADX INFO: renamed from: b */
    public String mo131166b(String str, String str2) {
        return this.f146255a.mo131166b(str, str2);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21179z8
    /* JADX INFO: renamed from: b */
    public void mo131167b() {
        this.f146255a.mo131167b();
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21179z8
    /* JADX INFO: renamed from: b */
    public boolean mo131168b(String str, boolean z2) {
        return this.f146255a.mo131168b(str, z2);
    }
}
