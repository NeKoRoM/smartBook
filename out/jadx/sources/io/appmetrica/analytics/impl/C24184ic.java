package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.AnrListener;
import io.appmetrica.analytics.ExternalAttribution;
import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.plugins.PluginErrorDetails;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ic */
/* JADX INFO: loaded from: classes13.dex */
public final class C24184ic extends C24632zh implements InterfaceC23464Fa {
    @Override // io.appmetrica.analytics.impl.InterfaceC23464Fa
    /* JADX INFO: renamed from: a */
    public final void mo144152a(@Nullable Activity activity) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23464Fa, io.appmetrica.analytics.impl.InterfaceC24445sc
    /* JADX INFO: renamed from: a */
    public final void mo144062a(@Nullable Location location) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23464Fa
    /* JADX INFO: renamed from: a */
    public final void mo144153a(@NonNull AnrListener anrListener) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23464Fa
    /* JADX INFO: renamed from: a */
    public final void mo144154a(@NonNull ExternalAttribution externalAttribution) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23464Fa
    /* JADX INFO: renamed from: a */
    public final void mo144155a(@NonNull C23403Cn c23403Cn) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23464Fa
    /* JADX INFO: renamed from: a */
    public final void mo144156a(@NonNull EnumC24328o enumC24328o) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23464Fa, io.appmetrica.analytics.impl.InterfaceC23340Aa
    /* JADX INFO: renamed from: a */
    public final void mo143935a(@NonNull String str) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23464Fa, io.appmetrica.analytics.impl.InterfaceC24445sc
    /* JADX INFO: renamed from: a */
    public final void mo144064a(String str, String str2) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23464Fa
    /* JADX INFO: renamed from: a */
    public final void mo144157a(@NonNull String str, boolean z2) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23464Fa, io.appmetrica.analytics.impl.InterfaceC24445sc
    /* JADX INFO: renamed from: a */
    public final void mo144065a(boolean z2) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23464Fa
    /* JADX INFO: renamed from: b */
    public final void mo144158b(@Nullable Activity activity) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23464Fa
    /* JADX INFO: renamed from: b */
    public final void mo144159b(@NonNull String str) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23464Fa, io.appmetrica.analytics.impl.InterfaceC23340Aa
    /* JADX INFO: renamed from: b */
    public final void mo143936b(@NonNull String str, @Nullable String str2) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23464Fa, io.appmetrica.analytics.impl.InterfaceC23340Aa
    /* JADX INFO: renamed from: b */
    public final boolean mo143937b() {
        return false;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23464Fa
    /* JADX INFO: renamed from: c */
    public final void mo144160c() {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23464Fa
    /* JADX INFO: renamed from: g */
    public final List<String> mo144161g() {
        return new ArrayList();
    }

    @Override // io.appmetrica.analytics.impl.C24632zh, io.appmetrica.analytics.IModuleReporter
    public final void reportAdRevenue(@NonNull AdRevenue adRevenue, boolean z2) {
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportError(@NonNull PluginErrorDetails pluginErrorDetails, @Nullable String str) {
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportError(@NonNull String str, @Nullable String str2, @Nullable PluginErrorDetails pluginErrorDetails) {
    }

    @Override // io.appmetrica.analytics.impl.C24632zh, io.appmetrica.analytics.IModuleReporter
    public final void reportEvent(@NonNull ModuleEvent moduleEvent) {
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportUnhandledException(@NonNull PluginErrorDetails pluginErrorDetails) {
    }
}
