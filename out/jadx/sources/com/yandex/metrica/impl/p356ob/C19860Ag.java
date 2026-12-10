package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.IReporter;
import com.yandex.metrica.Revenue;
import com.yandex.metrica.ValidationException;
import com.yandex.metrica.ecommerce.ECommerceEvent;
import com.yandex.metrica.plugins.IPluginReporter;
import com.yandex.metrica.profile.UserProfile;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ag */
/* JADX INFO: loaded from: classes13.dex */
public class C19860Ag implements IReporter {

    /* JADX INFO: renamed from: b */
    static final InterfaceC21060uo<String> f144816b = new C20979ro(new C20925po("Event name"));

    /* JADX INFO: renamed from: c */
    static final InterfaceC21060uo<String> f144817c = new C20979ro(new C20925po("Error message"));

    /* JADX INFO: renamed from: d */
    static final InterfaceC21060uo<String> f144818d = new C20979ro(new C20925po("Error identifier"));

    /* JADX INFO: renamed from: e */
    static final InterfaceC21060uo<Throwable> f144819e = new C20979ro(new C20952qo("Unhandled exception"));

    /* JADX INFO: renamed from: f */
    static final InterfaceC21060uo<UserProfile> f144820f = new C20979ro(new C20952qo("User profile"));

    /* JADX INFO: renamed from: g */
    static final InterfaceC21060uo<Revenue> f144821g = new C20979ro(new C20952qo("Revenue"));

    /* JADX INFO: renamed from: h */
    static final InterfaceC21060uo<ECommerceEvent> f144822h = new C20979ro(new C20952qo("ECommerceEvent"));

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C21187zg f144823a;

    public C19860Ag() {
        this(new C21187zg());
    }

    @VisibleForTesting
    C19860Ag(@NonNull C21187zg c21187zg) {
        this.f144823a = c21187zg;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C21187zg m130039a() {
        return this.f144823a;
    }

    @Override // com.yandex.metrica.IReporter
    @NonNull
    public IPluginReporter getPluginExtension() {
        return this.f144823a;
    }

    @Override // com.yandex.metrica.IReporter
    public void pauseSession() {
    }

    @Override // com.yandex.metrica.IReporter
    public void reportECommerce(@NonNull ECommerceEvent eCommerceEvent) {
        ((C20979ro) f144822h).mo130566a(eCommerceEvent);
    }

    @Override // com.yandex.metrica.IReporter
    public void reportError(@NonNull String str, @Nullable String str2) {
        ((C20979ro) f144818d).mo130566a(str);
    }

    @Override // com.yandex.metrica.IReporter
    public void reportError(@NonNull String str, @Nullable String str2, @Nullable Throwable th) {
        ((C20979ro) f144818d).mo130566a(str);
    }

    @Override // com.yandex.metrica.IReporter
    public void reportError(@NonNull String str, @Nullable Throwable th) throws ValidationException {
        ((C20979ro) f144817c).mo130566a(str);
    }

    @Override // com.yandex.metrica.IReporter
    public void reportEvent(@NonNull String str) throws ValidationException {
        ((C20979ro) f144816b).mo130566a(str);
    }

    @Override // com.yandex.metrica.IReporter
    public void reportEvent(@NonNull String str, @Nullable String str2) throws ValidationException {
        ((C20979ro) f144816b).mo130566a(str);
    }

    @Override // com.yandex.metrica.IReporter
    public void reportEvent(@NonNull String str, @Nullable Map<String, Object> map) throws ValidationException {
        ((C20979ro) f144816b).mo130566a(str);
    }

    @Override // com.yandex.metrica.IReporter
    public void reportRevenue(@NonNull Revenue revenue) throws ValidationException {
        ((C20979ro) f144821g).mo130566a(revenue);
    }

    @Override // com.yandex.metrica.IReporter
    public void reportUnhandledException(@NonNull Throwable th) throws ValidationException {
        ((C20979ro) f144819e).mo130566a(th);
    }

    @Override // com.yandex.metrica.IReporter
    public void reportUserProfile(@NonNull UserProfile userProfile) throws ValidationException {
        ((C20979ro) f144820f).mo130566a(userProfile);
    }

    @Override // com.yandex.metrica.IReporter
    public void resumeSession() {
    }

    @Override // com.yandex.metrica.IReporter
    public void setStatisticsSending(boolean z2) {
    }

    @Override // com.yandex.metrica.IReporter
    public void setUserProfileID(@Nullable String str) {
    }
}
