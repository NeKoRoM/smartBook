package io.appmetrica.analytics.location.impl;

import android.content.Context;
import android.location.LocationListener;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProvider;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.location.impl.v */
/* JADX INFO: loaded from: classes5.dex */
public final class C24665v implements LastKnownLocationExtractorProvider {

    /* JADX INFO: renamed from: a */
    public final String f166149a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC24662s f166150b;

    /* JADX INFO: renamed from: c */
    public final String f166151c;

    public C24665v(@NotNull String str, @NotNull InterfaceC24662s interfaceC24662s, @NotNull String str2) {
        this.f166149a = str;
        this.f166150b = interfaceC24662s;
        this.f166151c = str2;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProvider
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24664u getExtractor(@NotNull Context context, @NotNull PermissionExtractor permissionExtractor, @NotNull IHandlerExecutor iHandlerExecutor, @NotNull LocationListener locationListener) {
        return new C24664u(context, this.f166150b.mo146015a(permissionExtractor), locationListener, this.f166149a);
    }

    @Override // io.appmetrica.analytics.locationapi.internal.Identifiable
    @NotNull
    public final String getIdentifier() {
        return this.f166151c;
    }
}
