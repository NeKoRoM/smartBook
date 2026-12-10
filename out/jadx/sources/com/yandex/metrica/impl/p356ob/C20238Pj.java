package com.yandex.metrica.impl.p356ob;

import android.location.Location;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.AppMetricaDeviceIDListener;
import com.yandex.metrica.C19817i;
import com.yandex.metrica.C21199l;
import com.yandex.metrica.DeferredDeeplinkListener;
import com.yandex.metrica.DeferredDeeplinkParametersListener;
import com.yandex.metrica.IIdentifierCallback;
import com.yandex.metrica.YandexMetricaConfig;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Pj */
/* JADX INFO: loaded from: classes10.dex */
public class C20238Pj implements InterfaceC20578d1 {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20578d1
    @NonNull
    /* JADX INFO: renamed from: a */
    public InterfaceC20393W0 mo130965a(@NonNull C19817i c19817i) {
        return new C20163Mj();
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20578d1
    @Nullable
    /* JADX INFO: renamed from: a */
    public String mo130966a() {
        return null;
    }

    @Override // com.yandex.metrica.impl.p356ob.ResultReceiverC20847n0.a
    /* JADX INFO: renamed from: a */
    public void mo130541a(int i3, @NonNull Bundle bundle) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21091w1
    /* JADX INFO: renamed from: a */
    public void mo130658a(@Nullable Location location) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20578d1
    /* JADX INFO: renamed from: a */
    public void mo130967a(@NonNull AppMetricaDeviceIDListener appMetricaDeviceIDListener) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20578d1
    /* JADX INFO: renamed from: a */
    public void mo130968a(DeferredDeeplinkListener deferredDeeplinkListener) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20578d1
    /* JADX INFO: renamed from: a */
    public void mo130969a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20578d1
    /* JADX INFO: renamed from: a */
    public void mo130970a(IIdentifierCallback iIdentifierCallback, @NonNull List<String> list) {
        iIdentifierCallback.onRequestError(IIdentifierCallback.Reason.UNKNOWN);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20578d1
    /* JADX INFO: renamed from: a */
    public void mo130971a(@NonNull YandexMetricaConfig yandexMetricaConfig, @NonNull C21199l c21199l) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21091w1
    /* JADX INFO: renamed from: a */
    public void mo130665a(boolean z2) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20443Y0
    @NonNull
    /* JADX INFO: renamed from: b */
    public InterfaceC20418X0 mo130845b() {
        return new C20188Nj();
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21091w1
    /* JADX INFO: renamed from: b */
    public void mo130668b(boolean z2) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20578d1
    @Nullable
    /* JADX INFO: renamed from: c */
    public String mo130972c() {
        return null;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20578d1
    /* JADX INFO: renamed from: c */
    public void mo130973c(@NonNull C19817i c19817i) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21091w1
    /* JADX INFO: renamed from: c */
    public void mo130560c(String str, String str2) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20578d1
    @Nullable
    /* JADX INFO: renamed from: d */
    public C21010t1 mo130974d() {
        return new C21010t1(new C20113Kj());
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21091w1
    public void setStatisticsSending(boolean z2) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21091w1
    public void setUserProfileID(@Nullable String str) {
    }
}
