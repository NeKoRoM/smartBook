package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.Revenue;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.plugins.IPluginReporter;
import io.appmetrica.analytics.plugins.PluginErrorDetails;
import io.appmetrica.analytics.profile.UserProfile;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.fj */
/* JADX INFO: loaded from: classes.dex */
public final class C24110fj implements InterfaceC23680Oa, IPluginReporter {

    /* JADX INFO: renamed from: a */
    public final ArrayList f164807a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public volatile C24606yh f164808b;

    @Override // io.appmetrica.analytics.impl.InterfaceC23680Oa, io.appmetrica.analytics.impl.InterfaceC23751Ra
    /* JADX INFO: renamed from: a */
    public final void mo144433a(@NonNull C23644Mm c23644Mm) {
        m145146a(new C23736Qi(c23644Mm));
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m145146a(InterfaceC23656Na interfaceC23656Na) {
        try {
            if (this.f164808b == null) {
                this.f164807a.add(interfaceC23656Na);
            } else {
                interfaceC23656Na.mo144201a(this.f164808b);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23680Oa, io.appmetrica.analytics.impl.InterfaceC23751Ra
    /* JADX INFO: renamed from: a */
    public final void mo144434a(@NonNull C23788T c23788t) {
        m145146a(new C23903Xi(c23788t));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void clearAppEnvironment() {
        m145146a(new C23951Zi());
    }

    @Override // io.appmetrica.analytics.IReporter
    @NonNull
    public final IPluginReporter getPluginExtension() {
        return this;
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void pauseSession() {
        m145146a(new C23568Ji());
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void putAppEnvironmentValue(@NonNull String str, @Nullable String str2) {
        m145146a(new C23927Yi(str, str2));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportAdRevenue(@NonNull AdRevenue adRevenue) {
        m145146a(new C23712Pi(adRevenue));
    }

    @Override // io.appmetrica.analytics.IModuleReporter
    public final void reportAdRevenue(@NonNull AdRevenue adRevenue, boolean z2) {
        m145146a(new C23879Wi(adRevenue, z2));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportECommerce(@NonNull ECommerceEvent eCommerceEvent) {
        m145146a(new C23664Ni(eCommerceEvent));
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportError(@NonNull PluginErrorDetails pluginErrorDetails, @Nullable String str) {
        m145146a(new C23783Si(pluginErrorDetails, str));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportError(@NonNull String str, @Nullable String str2) {
        m145146a(new C23496Gi(str, str2, null));
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportError(@NonNull String str, @Nullable String str2, @Nullable PluginErrorDetails pluginErrorDetails) {
        m145146a(new C23807Ti(str, str2, pluginErrorDetails));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportError(@NonNull String str, @Nullable String str2, @NonNull Throwable th) {
        m145146a(new C23496Gi(str, str2, th));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportError(@NonNull String str, @Nullable Throwable th) {
        m145146a(new C24083ej(str, th));
    }

    @Override // io.appmetrica.analytics.IModuleReporter
    public final void reportEvent(@NonNull ModuleEvent moduleEvent) {
        m145146a(new C23831Ui(moduleEvent));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportEvent(@NonNull String str) {
        m145146a(new C24003bj(str));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportEvent(@NonNull String str, @Nullable String str2) {
        m145146a(new C24030cj(str, str2));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportEvent(@NonNull String str, @Nullable Map<String, Object> map) {
        m145146a(new C24057dj(str, map));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportRevenue(@NonNull Revenue revenue) {
        m145146a(new C23640Mi(revenue));
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportUnhandledException(@NonNull PluginErrorDetails pluginErrorDetails) {
        m145146a(new C23759Ri(pluginErrorDetails));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportUnhandledException(@NonNull Throwable th) {
        m145146a(new C23520Hi(th));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportUserProfile(@NonNull UserProfile userProfile) {
        m145146a(new C23616Li(userProfile));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void resumeSession() {
        m145146a(new C23544Ii());
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void sendEventsBuffer() {
        m145146a(new C23976aj());
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void setDataSendingEnabled(boolean z2) {
        m145146a(new C23688Oi(z2));
    }

    @Override // io.appmetrica.analytics.IModuleReporter
    public final void setSessionExtra(@NonNull String str, @Nullable byte[] bArr) {
        m145146a(new C23855Vi(str, bArr));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void setUserProfileID(@Nullable String str) {
        m145146a(new C23592Ki(str));
    }
}
