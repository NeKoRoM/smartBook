package com.yandex.metrica.impl.p356ob;

import android.app.Activity;
import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.Revenue;
import com.yandex.metrica.ecommerce.ECommerceEvent;
import com.yandex.metrica.plugins.PluginErrorDetails;
import com.yandex.metrica.profile.UserProfile;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Kj */
/* JADX INFO: loaded from: classes3.dex */
public class C20113Kj extends C20163Mj implements InterfaceC20343U0 {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20293S0
    /* JADX INFO: renamed from: a */
    public void mo130549a(int i3, String str, String str2, Map<String, String> map) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20343U0
    /* JADX INFO: renamed from: a */
    public void mo130657a(@Nullable Activity activity) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21091w1
    /* JADX INFO: renamed from: a */
    public void mo130658a(@Nullable Location location) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20343U0
    /* JADX INFO: renamed from: a */
    public void mo130659a(@NonNull InterfaceC20215Ol interfaceC20215Ol, boolean z2) {
        interfaceC20215Ol.onError("Device user is in locked state");
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20343U0
    /* JADX INFO: renamed from: a */
    public void mo130660a(@NonNull C20420X2 c20420x2) {
    }

    @Override // com.yandex.metrica.impl.p356ob.C20163Mj, com.yandex.metrica.impl.p356ob.InterfaceC20522b1
    /* JADX INFO: renamed from: a */
    public void mo130550a(@NonNull C20611e7 c20611e7) {
    }

    @Override // com.yandex.metrica.impl.p356ob.C20163Mj, com.yandex.metrica.impl.p356ob.InterfaceC20522b1
    /* JADX INFO: renamed from: a */
    public void mo130552a(@NonNull C20908p7 c20908p7) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20343U0
    /* JADX INFO: renamed from: a */
    public void mo130661a(@NonNull C21143y.c cVar) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20343U0
    /* JADX INFO: renamed from: a */
    public void mo130662a(@NonNull String str) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20293S0
    /* JADX INFO: renamed from: a */
    public void mo130553a(@NonNull String str, @Nullable String str2) {
    }

    @Override // com.yandex.metrica.impl.p356ob.C20163Mj, com.yandex.metrica.impl.p356ob.InterfaceC20393W0
    /* JADX INFO: renamed from: a */
    public void mo130554a(@NonNull String str, @NonNull JSONObject jSONObject) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20343U0
    /* JADX INFO: renamed from: a */
    public void mo130663a(@NonNull String str, boolean z2) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20761jm
    /* JADX INFO: renamed from: a */
    public void mo130664a(@NonNull JSONObject jSONObject) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21091w1
    /* JADX INFO: renamed from: a */
    public void mo130665a(boolean z2) {
    }

    @Override // com.yandex.metrica.impl.p356ob.C20163Mj, com.yandex.metrica.impl.p356ob.InterfaceC20393W0
    /* JADX INFO: renamed from: b */
    public void mo130556b() {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20343U0
    /* JADX INFO: renamed from: b */
    public void mo130666b(@Nullable Activity activity) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20293S0
    /* JADX INFO: renamed from: b */
    public void mo130558b(@NonNull String str) {
    }

    @Override // com.yandex.metrica.impl.p356ob.C20163Mj, com.yandex.metrica.impl.p356ob.InterfaceC20393W0, com.yandex.metrica.InterfaceC19813g
    /* JADX INFO: renamed from: b */
    public void mo129981b(@Nullable String str, @Nullable String str2) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20761jm
    /* JADX INFO: renamed from: b */
    public void mo130667b(@NonNull JSONObject jSONObject) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21091w1
    /* JADX INFO: renamed from: b */
    public void mo130668b(boolean z2) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20293S0
    /* JADX INFO: renamed from: c */
    public void mo130559c(@Nullable String str) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21091w1
    /* JADX INFO: renamed from: c */
    public void mo130560c(String str, String str2) {
    }

    @Override // com.yandex.metrica.impl.p356ob.C20163Mj, com.yandex.metrica.impl.p356ob.InterfaceC20393W0, com.yandex.metrica.InterfaceC19813g
    /* JADX INFO: renamed from: d */
    public void mo129982d(@NonNull String str, @Nullable String str2) {
    }

    @Override // com.yandex.metrica.impl.p356ob.C20163Mj, com.yandex.metrica.IReporter
    public void pauseSession() {
    }

    @Override // com.yandex.metrica.impl.p356ob.C20163Mj, com.yandex.metrica.IReporter
    public void reportECommerce(@NonNull ECommerceEvent eCommerceEvent) {
    }

    @Override // com.yandex.metrica.plugins.IPluginReporter
    public void reportError(@NonNull PluginErrorDetails pluginErrorDetails, @Nullable String str) {
    }

    @Override // com.yandex.metrica.impl.p356ob.C20163Mj, com.yandex.metrica.IReporter
    public void reportError(@NonNull String str, @Nullable String str2) {
    }

    @Override // com.yandex.metrica.plugins.IPluginReporter
    public void reportError(@NonNull String str, @Nullable String str2, @Nullable PluginErrorDetails pluginErrorDetails) {
    }

    @Override // com.yandex.metrica.impl.p356ob.C20163Mj, com.yandex.metrica.IReporter
    public void reportError(@NonNull String str, @Nullable String str2, @Nullable Throwable th) {
    }

    @Override // com.yandex.metrica.impl.p356ob.C20163Mj, com.yandex.metrica.IReporter
    public void reportError(@NonNull String str, @Nullable Throwable th) {
    }

    @Override // com.yandex.metrica.impl.p356ob.C20163Mj, com.yandex.metrica.IReporter
    public void reportEvent(@NonNull String str) {
    }

    @Override // com.yandex.metrica.impl.p356ob.C20163Mj, com.yandex.metrica.IReporter
    public void reportEvent(@NonNull String str, @Nullable String str2) {
    }

    @Override // com.yandex.metrica.impl.p356ob.C20163Mj, com.yandex.metrica.IReporter
    public void reportEvent(@NonNull String str, @Nullable Map map) {
    }

    @Override // com.yandex.metrica.impl.p356ob.C20163Mj, com.yandex.metrica.IReporter
    public void reportRevenue(@NonNull Revenue revenue) {
    }

    @Override // com.yandex.metrica.plugins.IPluginReporter
    public void reportUnhandledException(@NonNull PluginErrorDetails pluginErrorDetails) {
    }

    @Override // com.yandex.metrica.impl.p356ob.C20163Mj, com.yandex.metrica.IReporter
    public void reportUnhandledException(@NonNull Throwable th) {
    }

    @Override // com.yandex.metrica.impl.p356ob.C20163Mj, com.yandex.metrica.IReporter
    public void reportUserProfile(@NonNull UserProfile userProfile) {
    }

    @Override // com.yandex.metrica.impl.p356ob.C20163Mj, com.yandex.metrica.IReporter
    public void resumeSession() {
    }

    @Override // com.yandex.metrica.impl.p356ob.C20163Mj, com.yandex.metrica.IReporter
    public void sendEventsBuffer() {
    }

    @Override // com.yandex.metrica.impl.p356ob.C20163Mj, com.yandex.metrica.IReporter
    public void setStatisticsSending(boolean z2) {
    }

    @Override // com.yandex.metrica.impl.p356ob.C20163Mj, com.yandex.metrica.IReporter
    public void setUserProfileID(@Nullable String str) {
    }
}
