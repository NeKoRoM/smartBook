package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.PluginErrorDetails;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ti */
/* JADX INFO: loaded from: classes6.dex */
public final class C23807Ti implements InterfaceC23656Na {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f163887a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f163888b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ PluginErrorDetails f163889c;

    public C23807Ti(String str, String str2, PluginErrorDetails pluginErrorDetails) {
        this.f163887a = str;
        this.f163888b = str2;
        this.f163889c = pluginErrorDetails;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23656Na
    /* JADX INFO: renamed from: a */
    public final void mo144201a(InterfaceC23680Oa interfaceC23680Oa) {
        interfaceC23680Oa.getPluginExtension().reportError(this.f163887a, this.f163888b, this.f163889c);
    }
}
