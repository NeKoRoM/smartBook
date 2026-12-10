package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.Revenue;
import com.yandex.metrica.ecommerce.ECommerceEvent;
import com.yandex.metrica.plugins.IPluginReporter;
import com.yandex.metrica.profile.UserProfile;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Mj */
/* JADX INFO: loaded from: classes.dex */
class C20163Mj implements InterfaceC20393W0 {

    /* JADX INFO: renamed from: a */
    private final C20138Lj f145710a = new C20138Lj();

    C20163Mj() {
    }

    /* JADX INFO: renamed from: a */
    public void mo130550a(@NonNull C20611e7 c20611e7) {
    }

    /* JADX INFO: renamed from: a */
    public void mo130552a(@NonNull C20908p7 c20908p7) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20393W0
    /* JADX INFO: renamed from: a */
    public void mo130554a(@NonNull String str, @NonNull JSONObject jSONObject) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20393W0
    /* JADX INFO: renamed from: b */
    public void mo130556b() {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20393W0, com.yandex.metrica.InterfaceC19813g
    /* JADX INFO: renamed from: b */
    public void mo129981b(@Nullable String str, @Nullable String str2) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20393W0, com.yandex.metrica.InterfaceC19813g
    /* JADX INFO: renamed from: d */
    public void mo129982d(@NonNull String str, @Nullable String str2) {
    }

    @Override // com.yandex.metrica.IReporter
    @NonNull
    public IPluginReporter getPluginExtension() {
        return this.f145710a;
    }

    @Override // com.yandex.metrica.IReporter
    public void pauseSession() {
    }

    @Override // com.yandex.metrica.IReporter
    public void reportECommerce(@NonNull ECommerceEvent eCommerceEvent) {
    }

    @Override // com.yandex.metrica.IReporter
    public void reportError(@NonNull String str, @Nullable String str2) {
    }

    @Override // com.yandex.metrica.IReporter
    public void reportError(@NonNull String str, @Nullable String str2, @Nullable Throwable th) {
    }

    @Override // com.yandex.metrica.IReporter
    public void reportError(@NonNull String str, @Nullable Throwable th) {
    }

    @Override // com.yandex.metrica.IReporter
    public void reportEvent(@NonNull String str) {
    }

    @Override // com.yandex.metrica.IReporter
    public void reportEvent(@NonNull String str, @Nullable String str2) {
    }

    @Override // com.yandex.metrica.IReporter
    public void reportEvent(@NonNull String str, @Nullable Map<String, Object> map) {
    }

    @Override // com.yandex.metrica.IReporter
    public void reportRevenue(@NonNull Revenue revenue) {
    }

    @Override // com.yandex.metrica.IReporter
    public void reportUnhandledException(@NonNull Throwable th) {
    }

    @Override // com.yandex.metrica.IReporter
    public void reportUserProfile(@NonNull UserProfile userProfile) {
    }

    @Override // com.yandex.metrica.IReporter
    public void resumeSession() {
    }

    @Override // com.yandex.metrica.IReporter
    public void sendEventsBuffer() {
    }

    @Override // com.yandex.metrica.IReporter
    public void setStatisticsSending(boolean z2) {
    }

    @Override // com.yandex.metrica.IReporter
    public void setUserProfileID(@Nullable String str) {
    }
}
