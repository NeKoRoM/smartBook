package com.yandex.metrica.impl.p356ob;

import androidx.annotation.Nullable;
import com.yandex.metrica.plugins.IPluginReporter;
import com.yandex.metrica.plugins.PluginErrorDetails;
import com.yandex.metrica.plugins.StackTraceItem;
import java.util.Collection;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zg */
/* JADX INFO: loaded from: classes9.dex */
public class C21187zg implements IPluginReporter {

    /* JADX INFO: renamed from: a */
    private final InterfaceC21060uo<PluginErrorDetails> f149382a = new C20979ro(new C20952qo("Error details"));

    /* JADX INFO: renamed from: b */
    private final InterfaceC21060uo<String> f149383b = new C20979ro(new C20925po("Error identifier"));

    /* JADX INFO: renamed from: c */
    private final InterfaceC21060uo<Collection<StackTraceItem>> f149384c = new C20898oo("Stacktrace");

    /* JADX INFO: renamed from: a */
    public boolean m133529a(@Nullable PluginErrorDetails pluginErrorDetails, @Nullable String str) {
        this.f149382a.mo130566a(pluginErrorDetails);
        return this.f149384c.mo130566a(pluginErrorDetails.getStacktrace()).m132998b();
    }

    @Override // com.yandex.metrica.plugins.IPluginReporter
    public void reportError(@Nullable PluginErrorDetails pluginErrorDetails, @Nullable String str) {
        this.f149382a.mo130566a(pluginErrorDetails);
    }

    @Override // com.yandex.metrica.plugins.IPluginReporter
    public void reportError(@Nullable String str, @Nullable String str2, @Nullable PluginErrorDetails pluginErrorDetails) {
        this.f149383b.mo130566a(str);
    }

    @Override // com.yandex.metrica.plugins.IPluginReporter
    public void reportUnhandledException(@Nullable PluginErrorDetails pluginErrorDetails) {
        this.f149382a.mo130566a(pluginErrorDetails);
    }
}
