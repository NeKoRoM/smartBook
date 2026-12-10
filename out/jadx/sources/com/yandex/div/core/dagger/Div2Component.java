package com.yandex.div.core.dagger;

import android.view.ContextThemeWrapper;
import com.yandex.div.core.Div2Logger;
import com.yandex.div.core.DivConfiguration;
import com.yandex.div.core.DivCreationTracker;
import com.yandex.div.core.DivCustomContainerChildFactory;
import com.yandex.div.core.DivDataChangeListener;
import com.yandex.div.core.DivPreloader;
import com.yandex.div.core.actions.DivActionTypedHandlerCombiner;
import com.yandex.div.core.downloader.DivDownloader;
import com.yandex.div.core.expression.ExpressionsRuntimeProvider;
import com.yandex.div.core.expression.storedvalues.StoredValuesController;
import com.yandex.div.core.expression.variables.DivVariableController;
import com.yandex.div.core.expression.variables.GlobalVariableController;
import com.yandex.div.core.player.DivPlayerFactory;
import com.yandex.div.core.player.DivVideoActionHandler;
import com.yandex.div.core.state.DivStateChangeListener;
import com.yandex.div.core.state.DivStateManager;
import com.yandex.div.core.timer.DivTimerEventDispatcherProvider;
import com.yandex.div.core.tooltip.DivTooltipController;
import com.yandex.div.core.view2.Div2Builder;
import com.yandex.div.core.view2.DivBinder;
import com.yandex.div.core.view2.DivViewCreator;
import com.yandex.div.core.view2.DivVisibilityActionDispatcher;
import com.yandex.div.core.view2.DivVisibilityActionTracker;
import com.yandex.div.core.view2.ReleaseManager;
import com.yandex.div.core.view2.divs.DivActionBinder;
import com.yandex.div.core.view2.divs.widgets.BitmapEffectHelper;
import com.yandex.div.core.view2.errors.ErrorCollectors;
import com.yandex.div.histogram.reporter.HistogramReporter;
import com.yandex.div.internal.viewpool.optimization.PerformanceDependentSessionProfiler;
import com.yandex.div.internal.viewpool.optimization.ViewPreCreationProfileRepository;
import com.yandex.yatagan.Component;

/* JADX INFO: loaded from: classes14.dex */
@DivScope
@Component
public interface Div2Component {

    /* JADX INFO: loaded from: classes11.dex */
    @Component.Builder
    public interface Builder {
        /* JADX INFO: renamed from: a */
        Builder mo120194a(GlobalVariableController globalVariableController);

        /* JADX INFO: renamed from: b */
        Builder mo120195b(DivCreationTracker divCreationTracker);

        Div2Component build();

        /* JADX INFO: renamed from: c */
        Builder mo120196c(DivConfiguration divConfiguration);

        /* JADX INFO: renamed from: d */
        Builder mo120197d(DivVariableController divVariableController);

        /* JADX INFO: renamed from: e */
        Builder mo120198e(int i3);

        /* JADX INFO: renamed from: f */
        Builder mo120199f(ContextThemeWrapper contextThemeWrapper);
    }

    /* JADX INFO: renamed from: A */
    DivStateManager mo120162A();

    /* JADX INFO: renamed from: B */
    DivDataChangeListener mo120163B();

    /* JADX INFO: renamed from: C */
    DivPlayerFactory mo120164C();

    /* JADX INFO: renamed from: D */
    boolean mo120165D();

    /* JADX INFO: renamed from: E */
    DivBinder mo120166E();

    /* JADX INFO: renamed from: F */
    DivVisibilityActionTracker mo120167F();

    /* JADX INFO: renamed from: a */
    ErrorCollectors mo120168a();

    /* JADX INFO: renamed from: b */
    DivVideoActionHandler mo120169b();

    /* JADX INFO: renamed from: c */
    DivVisibilityActionDispatcher mo120170c();

    /* JADX INFO: renamed from: d */
    DivCreationTracker mo120171d();

    /* JADX INFO: renamed from: e */
    DivViewCreator mo120172e();

    /* JADX INFO: renamed from: f */
    DivStateChangeListener mo120173f();

    /* JADX INFO: renamed from: g */
    Div2Logger mo120174g();

    /* JADX INFO: renamed from: h */
    DivDownloader mo120175h();

    /* JADX INFO: renamed from: i */
    DivCustomContainerChildFactory mo120176i();

    /* JADX INFO: renamed from: j */
    GlobalVariableController mo120177j();

    /* JADX INFO: renamed from: k */
    StoredValuesController mo120178k();

    /* JADX INFO: renamed from: l */
    DivPreloader mo120179l();

    /* JADX INFO: renamed from: m */
    HistogramReporter mo120180m();

    /* JADX INFO: renamed from: n */
    BitmapEffectHelper mo120181n();

    /* JADX INFO: renamed from: o */
    DivActionTypedHandlerCombiner mo120182o();

    /* JADX INFO: renamed from: p */
    DivActionBinder mo120183p();

    /* JADX INFO: renamed from: q */
    PerformanceDependentSessionProfiler mo120184q();

    /* JADX INFO: renamed from: r */
    ExpressionsRuntimeProvider mo120185r();

    /* JADX INFO: renamed from: s */
    Div2ViewComponent.Builder mo120186s();

    /* JADX INFO: renamed from: t */
    ViewPreCreationProfileRepository mo120187t();

    /* JADX INFO: renamed from: u */
    DivTooltipController mo120188u();

    /* JADX INFO: renamed from: v */
    boolean mo120189v();

    /* JADX INFO: renamed from: w */
    Div2Builder mo120190w();

    /* JADX INFO: renamed from: x */
    DivTimerEventDispatcherProvider mo120191x();

    /* JADX INFO: renamed from: y */
    DivVariableController mo120192y();

    /* JADX INFO: renamed from: z */
    ReleaseManager mo120193z();
}
