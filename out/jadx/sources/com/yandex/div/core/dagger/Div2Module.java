package com.yandex.div.core.dagger;

import android.content.Context;
import android.os.Build;
import android.renderscript.RenderScript;
import android.view.ContextThemeWrapper;
import com.yandex.div.core.DivCustomContainerViewAdapter;
import com.yandex.div.core.DivCustomViewAdapter;
import com.yandex.div.core.DivPreloader;
import com.yandex.div.core.extension.DivExtensionController;
import com.yandex.div.core.font.DivTypefaceProvider;
import com.yandex.div.core.player.DivPlayerPreloader;
import com.yandex.div.core.resources.ContextThemeWrapperWithResourceCache;
import com.yandex.div.core.view2.DivImagePreloader;
import com.yandex.div.internal.viewpool.AdvanceViewPool;
import com.yandex.div.internal.viewpool.PseudoViewPool;
import com.yandex.div.internal.viewpool.ViewCreator;
import com.yandex.div.internal.viewpool.ViewPool;
import com.yandex.div.internal.viewpool.ViewPoolProfiler;
import com.yandex.div.internal.viewpool.optimization.PerformanceDependentSessionProfiler;
import com.yandex.div.internal.widget.tabs.TabTextStyleProvider;
import com.yandex.yatagan.Module;

/* JADX INFO: loaded from: classes13.dex */
@Module
public abstract class Div2Module {
    /* JADX INFO: renamed from: a */
    public static DivPreloader m120200a(DivImagePreloader divImagePreloader, DivCustomViewAdapter divCustomViewAdapter, DivCustomContainerViewAdapter divCustomContainerViewAdapter, DivPlayerPreloader divPlayerPreloader, DivExtensionController divExtensionController) {
        return new DivPreloader(divImagePreloader, divCustomViewAdapter, divCustomContainerViewAdapter, divExtensionController, divPlayerPreloader);
    }

    /* JADX INFO: renamed from: b */
    public static RenderScript m120201b(Context context) {
        return Build.VERSION.SDK_INT < 23 ? RenderScript.create(context) : RenderScript.createMultiContext(context, RenderScript.ContextType.NORMAL, 0, context.getApplicationInfo().targetSdkVersion);
    }

    /* JADX INFO: renamed from: c */
    public static TabTextStyleProvider m120202c(DivTypefaceProvider divTypefaceProvider) {
        return new TabTextStyleProvider(divTypefaceProvider);
    }

    /* JADX INFO: renamed from: d */
    public static Context m120203d(ContextThemeWrapper contextThemeWrapper, int i3, boolean z2) {
        return z2 ? new ContextThemeWrapperWithResourceCache(contextThemeWrapper, i3) : new ContextThemeWrapper(contextThemeWrapper, i3);
    }

    /* JADX INFO: renamed from: e */
    public static ViewPool m120204e(boolean z2, ExternalOptional externalOptional, PerformanceDependentSessionProfiler performanceDependentSessionProfiler, ViewCreator viewCreator) {
        return z2 ? new AdvanceViewPool((ViewPoolProfiler) externalOptional.getOptional().getValue(), performanceDependentSessionProfiler, viewCreator) : new PseudoViewPool();
    }

    /* JADX INFO: renamed from: f */
    public static ExternalOptional m120205f(boolean z2, ViewPoolProfiler.Reporter reporter) {
        return z2 ? ExternalOptional.m120243c(new ViewPoolProfiler(reporter)) : ExternalOptional.m120242a();
    }
}
