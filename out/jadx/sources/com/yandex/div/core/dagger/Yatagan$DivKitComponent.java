package com.yandex.div.core.dagger;

import android.content.Context;
import android.renderscript.RenderScript;
import android.view.ContextThemeWrapper;
import com.yandex.android.beacon.SendBeaconConfiguration;
import com.yandex.android.beacon.SendBeaconManager;
import com.yandex.div.core.Div2ImageStubProvider;
import com.yandex.div.core.Div2Logger;
import com.yandex.div.core.DivActionHandler;
import com.yandex.div.core.DivConfiguration;
import com.yandex.div.core.DivCreationTracker;
import com.yandex.div.core.DivCustomContainerChildFactory;
import com.yandex.div.core.DivCustomContainerViewAdapter;
import com.yandex.div.core.DivCustomViewAdapter;
import com.yandex.div.core.DivCustomViewFactory;
import com.yandex.div.core.DivDataChangeListener;
import com.yandex.div.core.DivKitConfiguration;
import com.yandex.div.core.DivPreloader;
import com.yandex.div.core.DivTooltipRestrictor;
import com.yandex.div.core.DivVisibilityChangeListener;
import com.yandex.div.core.actions.DivActionTypedArrayMutationHandler;
import com.yandex.div.core.actions.DivActionTypedClearFocusHandler;
import com.yandex.div.core.actions.DivActionTypedCopyToClipboardHandler;
import com.yandex.div.core.actions.DivActionTypedDictSetValueHandler;
import com.yandex.div.core.actions.DivActionTypedFocusElementHandler;
import com.yandex.div.core.actions.DivActionTypedHandlerCombiner;
import com.yandex.div.core.actions.DivActionTypedSetVariableHandler;
import com.yandex.div.core.downloader.DivDownloader;
import com.yandex.div.core.downloader.DivPatchCache;
import com.yandex.div.core.downloader.DivPatchManager;
import com.yandex.div.core.expression.ExpressionsRuntimeProvider;
import com.yandex.div.core.expression.storedvalues.StoredValuesController;
import com.yandex.div.core.expression.variables.DivVariableController;
import com.yandex.div.core.expression.variables.GlobalVariableController;
import com.yandex.div.core.expression.variables.TwoWayIntegerVariableBinder;
import com.yandex.div.core.expression.variables.TwoWayStringVariableBinder;
import com.yandex.div.core.extension.DivExtensionController;
import com.yandex.div.core.font.DivTypefaceProvider;
import com.yandex.div.core.images.DivImageLoader;
import com.yandex.div.core.player.DivPlayerFactory;
import com.yandex.div.core.player.DivPlayerPreloader;
import com.yandex.div.core.player.DivVideoActionHandler;
import com.yandex.div.core.player.DivVideoViewMapper;
import com.yandex.div.core.state.DivStateChangeListener;
import com.yandex.div.core.state.DivStateManager;
import com.yandex.div.core.state.TemporaryDivStateCache;
import com.yandex.div.core.timer.DivTimerEventDispatcherProvider;
import com.yandex.div.core.tooltip.DivTooltipController;
import com.yandex.div.core.util.AccessibilityStateProvider;
import com.yandex.div.core.view2.Div2Builder;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.DivAccessibilityBinder;
import com.yandex.div.core.view2.DivBinder;
import com.yandex.div.core.view2.DivImagePreloader;
import com.yandex.div.core.view2.DivPlaceholderLoader;
import com.yandex.div.core.view2.DivTransitionBuilder;
import com.yandex.div.core.view2.DivTypefaceResolver;
import com.yandex.div.core.view2.DivValidator;
import com.yandex.div.core.view2.DivViewCreator;
import com.yandex.div.core.view2.DivViewIdProvider;
import com.yandex.div.core.view2.DivVisibilityActionDispatcher;
import com.yandex.div.core.view2.DivVisibilityActionTracker;
import com.yandex.div.core.view2.ReleaseManager;
import com.yandex.div.core.view2.ViewBindingProvider;
import com.yandex.div.core.view2.ViewVisibilityCalculator;
import com.yandex.div.core.view2.divs.DivActionBeaconSender;
import com.yandex.div.core.view2.divs.DivActionBinder;
import com.yandex.div.core.view2.divs.DivBackgroundBinder;
import com.yandex.div.core.view2.divs.DivBaseBinder;
import com.yandex.div.core.view2.divs.DivContainerBinder;
import com.yandex.div.core.view2.divs.DivCustomBinder;
import com.yandex.div.core.view2.divs.DivFocusBinder;
import com.yandex.div.core.view2.divs.DivGifImageBinder;
import com.yandex.div.core.view2.divs.DivGridBinder;
import com.yandex.div.core.view2.divs.DivImageBinder;
import com.yandex.div.core.view2.divs.DivIndicatorBinder;
import com.yandex.div.core.view2.divs.DivInputBinder;
import com.yandex.div.core.view2.divs.DivSelectBinder;
import com.yandex.div.core.view2.divs.DivSeparatorBinder;
import com.yandex.div.core.view2.divs.DivSliderBinder;
import com.yandex.div.core.view2.divs.DivStateBinder;
import com.yandex.div.core.view2.divs.DivTextBinder;
import com.yandex.div.core.view2.divs.DivVideoBinder;
import com.yandex.div.core.view2.divs.gallery.DivGalleryBinder;
import com.yandex.div.core.view2.divs.pager.DivPagerBinder;
import com.yandex.div.core.view2.divs.pager.PagerIndicatorConnector;
import com.yandex.div.core.view2.divs.tabs.DivTabsBinder;
import com.yandex.div.core.view2.divs.widgets.BitmapEffectHelper;
import com.yandex.div.core.view2.divs.widgets.MediaReleaseViewVisitor;
import com.yandex.div.core.view2.divs.widgets.ReleaseViewVisitor;
import com.yandex.div.core.view2.errors.ErrorCollectors;
import com.yandex.div.core.view2.errors.ErrorVisualMonitor;
import com.yandex.div.core.view2.reuse.InputFocusTracker;
import com.yandex.div.core.view2.state.DivJoinedStateSwitcher;
import com.yandex.div.core.view2.state.DivMultipleStateSwitcher;
import com.yandex.div.core.view2.state.DivStateSwitcher;
import com.yandex.div.core.view2.state.DivStateTransitionHolder;
import com.yandex.div.histogram.CpuUsageHistogramReporter;
import com.yandex.div.histogram.DivParsingHistogramReporter;
import com.yandex.div.histogram.HistogramColdTypeChecker;
import com.yandex.div.histogram.HistogramConfiguration;
import com.yandex.div.histogram.HistogramRecordConfiguration;
import com.yandex.div.histogram.HistogramRecorder;
import com.yandex.div.histogram.reporter.HistogramReporter;
import com.yandex.div.histogram.reporter.HistogramReporterDelegate;
import com.yandex.div.internal.viewpool.ViewCreator;
import com.yandex.div.internal.viewpool.ViewPool;
import com.yandex.div.internal.viewpool.ViewPoolProfiler;
import com.yandex.div.internal.viewpool.ViewPreCreationProfile;
import com.yandex.div.internal.viewpool.optimization.PerformanceDependentSessionProfiler;
import com.yandex.div.internal.viewpool.optimization.ViewPreCreationProfileRepository;
import com.yandex.div.internal.widget.tabs.TabTextStyleProvider;
import com.yandex.div.state.DivStateCache;
import com.yandex.div.storage.DivStorageComponent;
import com.yandex.yatagan.Lazy;
import com.yandex.yatagan.internal.Checks;
import com.yandex.yatagan.internal.ThreadAssertions;
import com.yandex.yatagan.internal.YataganGenerated;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
@YataganGenerated
public final class Yatagan$DivKitComponent implements DivKitComponent {

    /* JADX INFO: renamed from: a */
    private volatile Object f131883a;

    /* JADX INFO: renamed from: b */
    private volatile Object f131884b;

    /* JADX INFO: renamed from: c */
    private volatile Object f131885c;

    /* JADX INFO: renamed from: d */
    private volatile Object f131886d;

    /* JADX INFO: renamed from: e */
    private volatile Object f131887e;

    /* JADX INFO: renamed from: f */
    private volatile Object f131888f;

    /* JADX INFO: renamed from: g */
    private volatile Object f131889g;

    /* JADX INFO: renamed from: h */
    final Context f131890h;

    /* JADX INFO: renamed from: i */
    final DivKitConfiguration f131891i;

    /* JADX INFO: loaded from: classes6.dex */
    private static final class ComponentFactoryImpl implements DivKitComponent.Builder {

        /* JADX INFO: renamed from: a */
        private Context f131892a;

        /* JADX INFO: renamed from: b */
        private DivKitConfiguration f131893b;

        private ComponentFactoryImpl() {
        }

        @Override // com.yandex.div.core.dagger.DivKitComponent.Builder
        /* JADX INFO: renamed from: a */
        public DivKitComponent.Builder mo120224a(DivKitConfiguration divKitConfiguration) {
            this.f131893b = divKitConfiguration;
            return this;
        }

        @Override // com.yandex.div.core.dagger.DivKitComponent.Builder
        /* JADX INFO: renamed from: b */
        public DivKitComponent.Builder mo120225b(Context context) {
            this.f131892a = context;
            return this;
        }

        @Override // com.yandex.div.core.dagger.DivKitComponent.Builder
        public DivKitComponent build() {
            return new Yatagan$DivKitComponent(this.f131892a, this.f131893b);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static final class Div2ComponentImpl implements Div2Component {

        /* JADX INFO: renamed from: A */
        private Object f131894A;

        /* JADX INFO: renamed from: B */
        private Object f131895B;

        /* JADX INFO: renamed from: C */
        private Object f131896C;

        /* JADX INFO: renamed from: D */
        private Object f131897D;

        /* JADX INFO: renamed from: E */
        private Object f131898E;

        /* JADX INFO: renamed from: F */
        private Object f131899F;

        /* JADX INFO: renamed from: G */
        private Object f131900G;

        /* JADX INFO: renamed from: H */
        private Object f131901H;

        /* JADX INFO: renamed from: I */
        private Object f131902I;

        /* JADX INFO: renamed from: J */
        private Object f131903J;

        /* JADX INFO: renamed from: K */
        private Object f131904K;

        /* JADX INFO: renamed from: L */
        private Object f131905L;

        /* JADX INFO: renamed from: M */
        final ContextThemeWrapper f131906M;

        /* JADX INFO: renamed from: N */
        final Integer f131907N;

        /* JADX INFO: renamed from: O */
        final DivCreationTracker f131908O;

        /* JADX INFO: renamed from: P */
        final GlobalVariableController f131909P;

        /* JADX INFO: renamed from: Q */
        final DivVariableController f131910Q;

        /* JADX INFO: renamed from: R */
        final DivConfiguration f131911R;

        /* JADX INFO: renamed from: S */
        final Yatagan$DivKitComponent f131912S;

        /* JADX INFO: renamed from: a */
        private Object f131913a;

        /* JADX INFO: renamed from: b */
        private Object f131914b;

        /* JADX INFO: renamed from: c */
        private Object f131915c;

        /* JADX INFO: renamed from: d */
        private Object f131916d;

        /* JADX INFO: renamed from: e */
        private Object f131917e;

        /* JADX INFO: renamed from: f */
        private Object f131918f;

        /* JADX INFO: renamed from: g */
        private Object f131919g;

        /* JADX INFO: renamed from: h */
        private Object f131920h;

        /* JADX INFO: renamed from: i */
        private Object f131921i;

        /* JADX INFO: renamed from: j */
        private Object f131922j;

        /* JADX INFO: renamed from: k */
        private Object f131923k;

        /* JADX INFO: renamed from: l */
        private Object f131924l;

        /* JADX INFO: renamed from: m */
        private Object f131925m;

        /* JADX INFO: renamed from: n */
        private Object f131926n;

        /* JADX INFO: renamed from: o */
        private Object f131927o;

        /* JADX INFO: renamed from: p */
        private Object f131928p;

        /* JADX INFO: renamed from: q */
        private Object f131929q;

        /* JADX INFO: renamed from: r */
        private Object f131930r;

        /* JADX INFO: renamed from: s */
        private Object f131931s;

        /* JADX INFO: renamed from: t */
        private Object f131932t;

        /* JADX INFO: renamed from: u */
        private Object f131933u;

        /* JADX INFO: renamed from: v */
        private Object f131934v;

        /* JADX INFO: renamed from: w */
        private Object f131935w;

        /* JADX INFO: renamed from: x */
        private Object f131936x;

        /* JADX INFO: renamed from: y */
        private Object f131937y;

        /* JADX INFO: renamed from: z */
        private Object f131938z;

        /* JADX INFO: loaded from: classes3.dex */
        private static final class ComponentFactoryImpl implements Div2Component.Builder {

            /* JADX INFO: renamed from: a */
            Yatagan$DivKitComponent f131939a;

            /* JADX INFO: renamed from: b */
            private ContextThemeWrapper f131940b;

            /* JADX INFO: renamed from: c */
            private DivConfiguration f131941c;

            /* JADX INFO: renamed from: d */
            private Integer f131942d;

            /* JADX INFO: renamed from: e */
            private DivCreationTracker f131943e;

            /* JADX INFO: renamed from: f */
            private GlobalVariableController f131944f;

            /* JADX INFO: renamed from: g */
            private DivVariableController f131945g;

            ComponentFactoryImpl(Yatagan$DivKitComponent yatagan$DivKitComponent) {
                this.f131939a = yatagan$DivKitComponent;
            }

            @Override // com.yandex.div.core.dagger.Div2Component.Builder
            /* JADX INFO: renamed from: a */
            public Div2Component.Builder mo120194a(GlobalVariableController globalVariableController) {
                this.f131944f = globalVariableController;
                return this;
            }

            @Override // com.yandex.div.core.dagger.Div2Component.Builder
            /* JADX INFO: renamed from: b */
            public Div2Component.Builder mo120195b(DivCreationTracker divCreationTracker) {
                this.f131943e = divCreationTracker;
                return this;
            }

            @Override // com.yandex.div.core.dagger.Div2Component.Builder
            public Div2Component build() {
                return new Div2ComponentImpl(this.f131939a, this.f131940b, this.f131941c, this.f131942d, this.f131943e, this.f131944f, this.f131945g);
            }

            @Override // com.yandex.div.core.dagger.Div2Component.Builder
            /* JADX INFO: renamed from: c */
            public Div2Component.Builder mo120196c(DivConfiguration divConfiguration) {
                this.f131941c = divConfiguration;
                return this;
            }

            @Override // com.yandex.div.core.dagger.Div2Component.Builder
            /* JADX INFO: renamed from: d */
            public Div2Component.Builder mo120197d(DivVariableController divVariableController) {
                this.f131945g = divVariableController;
                return this;
            }

            @Override // com.yandex.div.core.dagger.Div2Component.Builder
            /* JADX INFO: renamed from: e */
            public Div2Component.Builder mo120198e(int i3) {
                this.f131942d = Integer.valueOf(i3);
                return this;
            }

            @Override // com.yandex.div.core.dagger.Div2Component.Builder
            /* JADX INFO: renamed from: f */
            public Div2Component.Builder mo120199f(ContextThemeWrapper contextThemeWrapper) {
                this.f131940b = contextThemeWrapper;
                return this;
            }
        }

        /* JADX INFO: loaded from: classes5.dex */
        static final class Div2ViewComponentImpl implements Div2ViewComponent {

            /* JADX INFO: renamed from: a */
            private Object f131946a;

            /* JADX INFO: renamed from: b */
            private Object f131947b;

            /* JADX INFO: renamed from: c */
            private Object f131948c;

            /* JADX INFO: renamed from: d */
            private Object f131949d;

            /* JADX INFO: renamed from: e */
            private Object f131950e;

            /* JADX INFO: renamed from: f */
            private Object f131951f;

            /* JADX INFO: renamed from: g */
            private Object f131952g;

            /* JADX INFO: renamed from: h */
            private Object f131953h;

            /* JADX INFO: renamed from: i */
            final Div2View f131954i;

            /* JADX INFO: renamed from: j */
            final Div2ComponentImpl f131955j;

            private static final class CachingProviderImpl implements Lazy {

                /* JADX INFO: renamed from: a */
                private final Div2ViewComponentImpl f131956a;

                /* JADX INFO: renamed from: b */
                private final int f131957b;

                /* JADX INFO: renamed from: c */
                private Object f131958c;

                CachingProviderImpl(Div2ViewComponentImpl div2ViewComponentImpl, int i3) {
                    this.f131956a = div2ViewComponentImpl;
                    this.f131957b = i3;
                }

                @Override // javax.inject.Provider
                public Object get() {
                    Object obj = this.f131958c;
                    if (obj != null) {
                        return obj;
                    }
                    ThreadAssertions.m143686a();
                    Object objM120305s = this.f131956a.m120305s(this.f131957b);
                    this.f131958c = objM120305s;
                    return objM120305s;
                }
            }

            /* JADX INFO: loaded from: classes7.dex */
            private static final class ComponentFactoryImpl implements Div2ViewComponent.Builder {

                /* JADX INFO: renamed from: a */
                Div2ComponentImpl f131959a;

                /* JADX INFO: renamed from: b */
                private Div2View f131960b;

                ComponentFactoryImpl(Div2ComponentImpl div2ComponentImpl) {
                    this.f131959a = div2ComponentImpl;
                }

                @Override // com.yandex.div.core.dagger.Div2ViewComponent.Builder
                /* JADX INFO: renamed from: a */
                public Div2ViewComponent.Builder mo120216a(Div2View div2View) {
                    this.f131960b = div2View;
                    return this;
                }

                @Override // com.yandex.div.core.dagger.Div2ViewComponent.Builder
                public Div2ViewComponent build() {
                    return new Div2ViewComponentImpl(this.f131959a, this.f131960b);
                }
            }

            Div2ViewComponentImpl(Div2ComponentImpl div2ComponentImpl, Div2View div2View) {
                this.f131955j = div2ComponentImpl;
                this.f131954i = (Div2View) Checks.m143683a(div2View);
            }

            @Override // com.yandex.div.core.dagger.Div2ViewComponent
            /* JADX INFO: renamed from: a */
            public ErrorCollectors mo120206a() {
                return this.f131955j.m120282e0();
            }

            @Override // com.yandex.div.core.dagger.Div2ViewComponent
            /* JADX INFO: renamed from: b */
            public DivTransitionBuilder mo120207b() {
                return m120299m();
            }

            @Override // com.yandex.div.core.dagger.Div2ViewComponent
            /* JADX INFO: renamed from: c */
            public DivStateTransitionHolder mo120208c() {
                return m120298l();
            }

            @Override // com.yandex.div.core.dagger.Div2ViewComponent
            /* JADX INFO: renamed from: d */
            public ErrorVisualMonitor mo120209d() {
                return m120300n();
            }

            @Override // com.yandex.div.core.dagger.Div2ViewComponent
            /* JADX INFO: renamed from: e */
            public InputFocusTracker mo120210e() {
                return m120301o();
            }

            @Override // com.yandex.div.core.dagger.Div2ViewComponent
            /* JADX INFO: renamed from: f */
            public DivStateSwitcher mo120211f() {
                return m120297k();
            }

            @Override // com.yandex.div.core.dagger.Div2ViewComponent
            /* JADX INFO: renamed from: g */
            public DivViewIdProvider mo120212g() {
                return this.f131955j.m120279b0();
            }

            @Override // com.yandex.div.core.dagger.Div2ViewComponent
            /* JADX INFO: renamed from: h */
            public ReleaseViewVisitor mo120213h() {
                return m120303q();
            }

            @Override // com.yandex.div.core.dagger.Div2ViewComponent
            /* JADX INFO: renamed from: i */
            public ViewBindingProvider mo120214i() {
                return m120304r();
            }

            @Override // com.yandex.div.core.dagger.Div2ViewComponent
            /* JADX INFO: renamed from: j */
            public MediaReleaseViewVisitor mo120215j() {
                return m120302p();
            }

            /* JADX INFO: renamed from: k */
            DivStateSwitcher m120297k() {
                Object objM143684b = this.f131949d;
                if (objM143684b == null) {
                    ThreadAssertions.m143686a();
                    Div2ViewModule div2ViewModule = Div2ViewModule.f131874a;
                    objM143684b = Checks.m143684b(Div2ViewModule.m120217a(((Boolean) Checks.m143684b(Boolean.valueOf(this.f131955j.f131911R.m119973F()))).booleanValue(), new CachingProviderImpl(this, 0), new CachingProviderImpl(this, 1)));
                    this.f131949d = objM143684b;
                }
                return (DivStateSwitcher) objM143684b;
            }

            /* JADX INFO: renamed from: l */
            DivStateTransitionHolder m120298l() {
                Object divStateTransitionHolder = this.f131950e;
                if (divStateTransitionHolder == null) {
                    ThreadAssertions.m143686a();
                    divStateTransitionHolder = new DivStateTransitionHolder(this.f131954i);
                    this.f131950e = divStateTransitionHolder;
                }
                return (DivStateTransitionHolder) divStateTransitionHolder;
            }

            /* JADX INFO: renamed from: m */
            DivTransitionBuilder m120299m() {
                Object divTransitionBuilder = this.f131946a;
                if (divTransitionBuilder == null) {
                    ThreadAssertions.m143686a();
                    Div2ComponentImpl div2ComponentImpl = this.f131955j;
                    divTransitionBuilder = new DivTransitionBuilder(div2ComponentImpl.f131906M, div2ComponentImpl.m120279b0());
                    this.f131946a = divTransitionBuilder;
                }
                return (DivTransitionBuilder) divTransitionBuilder;
            }

            /* JADX INFO: renamed from: n */
            ErrorVisualMonitor m120300n() {
                Object errorVisualMonitor = this.f131951f;
                if (errorVisualMonitor == null) {
                    ThreadAssertions.m143686a();
                    errorVisualMonitor = new ErrorVisualMonitor(this.f131955j.m120282e0(), this.f131954i, ((Boolean) Checks.m143684b(Boolean.valueOf(this.f131955j.f131911R.m119981c()))).booleanValue(), m120304r());
                    this.f131951f = errorVisualMonitor;
                }
                return (ErrorVisualMonitor) errorVisualMonitor;
            }

            /* JADX INFO: renamed from: o */
            InputFocusTracker m120301o() {
                Object inputFocusTracker = this.f131953h;
                if (inputFocusTracker == null) {
                    ThreadAssertions.m143686a();
                    inputFocusTracker = new InputFocusTracker(this.f131954i);
                    this.f131953h = inputFocusTracker;
                }
                return (InputFocusTracker) inputFocusTracker;
            }

            /* JADX INFO: renamed from: p */
            MediaReleaseViewVisitor m120302p() {
                Object mediaReleaseViewVisitor = this.f131948c;
                if (mediaReleaseViewVisitor == null) {
                    ThreadAssertions.m143686a();
                    mediaReleaseViewVisitor = new MediaReleaseViewVisitor();
                    this.f131948c = mediaReleaseViewVisitor;
                }
                return (MediaReleaseViewVisitor) mediaReleaseViewVisitor;
            }

            /* JADX INFO: renamed from: q */
            ReleaseViewVisitor m120303q() {
                Object releaseViewVisitor = this.f131947b;
                if (releaseViewVisitor == null) {
                    ThreadAssertions.m143686a();
                    releaseViewVisitor = new ReleaseViewVisitor(this.f131954i, (DivCustomViewAdapter) Checks.m143684b(this.f131955j.f131911R.m119985g()), (DivCustomContainerViewAdapter) Checks.m143684b(this.f131955j.f131911R.m119984f()), this.f131955j.m120265N());
                    this.f131947b = releaseViewVisitor;
                }
                return (ReleaseViewVisitor) releaseViewVisitor;
            }

            /* JADX INFO: renamed from: r */
            ViewBindingProvider m120304r() {
                Object viewBindingProvider = this.f131952g;
                if (viewBindingProvider == null) {
                    ThreadAssertions.m143686a();
                    viewBindingProvider = new ViewBindingProvider();
                    this.f131952g = viewBindingProvider;
                }
                return (ViewBindingProvider) viewBindingProvider;
            }

            /* JADX INFO: renamed from: s */
            Object m120305s(int i3) {
                if (i3 == 0) {
                    return new DivJoinedStateSwitcher(this.f131954i, this.f131955j.m120264M());
                }
                if (i3 == 1) {
                    return new DivMultipleStateSwitcher(this.f131954i, this.f131955j.m120264M());
                }
                throw new AssertionError();
            }
        }

        /* JADX INFO: loaded from: classes4.dex */
        static final class ProviderImpl implements Lazy {

            /* JADX INFO: renamed from: a */
            private final Div2ComponentImpl f131961a;

            /* JADX INFO: renamed from: b */
            private final int f131962b;

            ProviderImpl(Div2ComponentImpl div2ComponentImpl, int i3) {
                this.f131961a = div2ComponentImpl;
                this.f131962b = i3;
            }

            @Override // javax.inject.Provider
            public Object get() {
                return this.f131961a.m120296s0(this.f131962b);
            }
        }

        Div2ComponentImpl(Yatagan$DivKitComponent yatagan$DivKitComponent, ContextThemeWrapper contextThemeWrapper, DivConfiguration divConfiguration, Integer num, DivCreationTracker divCreationTracker, GlobalVariableController globalVariableController, DivVariableController divVariableController) {
            this.f131912S = yatagan$DivKitComponent;
            this.f131906M = (ContextThemeWrapper) Checks.m143683a(contextThemeWrapper);
            this.f131911R = (DivConfiguration) Checks.m143683a(divConfiguration);
            this.f131907N = (Integer) Checks.m143683a(num);
            this.f131908O = (DivCreationTracker) Checks.m143683a(divCreationTracker);
            this.f131909P = (GlobalVariableController) Checks.m143683a(globalVariableController);
            this.f131910Q = (DivVariableController) Checks.m143683a(divVariableController);
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: A */
        public DivStateManager mo120162A() {
            return m120271T();
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: B */
        public DivDataChangeListener mo120163B() {
            return (DivDataChangeListener) Checks.m143684b(this.f131911R.m119987i());
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: C */
        public DivPlayerFactory mo120164C() {
            return (DivPlayerFactory) Checks.m143684b(this.f131911R.m119989k());
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: D */
        public boolean mo120165D() {
            return ((Boolean) Checks.m143684b(Boolean.valueOf(this.f131911R.m119968A()))).booleanValue();
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: E */
        public DivBinder mo120166E() {
            return m120264M();
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: F */
        public DivVisibilityActionTracker mo120167F() {
            return m120281d0();
        }

        /* JADX INFO: renamed from: G */
        AccessibilityStateProvider m120258G() {
            Object accessibilityStateProvider = this.f131899F;
            if (accessibilityStateProvider == null) {
                ThreadAssertions.m143686a();
                accessibilityStateProvider = new AccessibilityStateProvider(((Boolean) Checks.m143684b(Boolean.valueOf(this.f131911R.m120003y()))).booleanValue());
                this.f131899F = accessibilityStateProvider;
            }
            return (AccessibilityStateProvider) accessibilityStateProvider;
        }

        /* JADX INFO: renamed from: H */
        BitmapEffectHelper m120259H() {
            Object bitmapEffectHelper = this.f131938z;
            if (bitmapEffectHelper == null) {
                ThreadAssertions.m143686a();
                bitmapEffectHelper = new BitmapEffectHelper(m120289l0());
                this.f131938z = bitmapEffectHelper;
            }
            return (BitmapEffectHelper) bitmapEffectHelper;
        }

        /* JADX INFO: renamed from: I */
        Div2Builder m120260I() {
            Object div2Builder = this.f131917e;
            if (div2Builder == null) {
                ThreadAssertions.m143686a();
                div2Builder = new Div2Builder(m120278a0(), m120264M());
                this.f131917e = div2Builder;
            }
            return (Div2Builder) div2Builder;
        }

        /* JADX INFO: renamed from: J */
        DivActionBeaconSender m120261J() {
            Object divActionBeaconSender = this.f131898E;
            if (divActionBeaconSender == null) {
                ThreadAssertions.m143686a();
                divActionBeaconSender = new DivActionBeaconSender(new ProviderImpl(this.f131912S, 3), ((Boolean) Checks.m143684b(Boolean.valueOf(this.f131911R.m119975H()))).booleanValue(), ((Boolean) Checks.m143684b(Boolean.valueOf(this.f131911R.m119978K()))).booleanValue());
                this.f131898E = divActionBeaconSender;
            }
            return (DivActionBeaconSender) divActionBeaconSender;
        }

        /* JADX INFO: renamed from: K */
        DivActionBinder m120262K() {
            Object divActionBinder = this.f131923k;
            if (divActionBinder == null) {
                ThreadAssertions.m143686a();
                divActionBinder = new DivActionBinder((DivActionHandler) Checks.m143684b(this.f131911R.m119979a()), (Div2Logger) Checks.m143684b(this.f131911R.m119983e()), m120261J(), ((Boolean) Checks.m143684b(Boolean.valueOf(this.f131911R.m119972E()))).booleanValue(), ((Boolean) Checks.m143684b(Boolean.valueOf(this.f131911R.m119969B()))).booleanValue(), ((Boolean) Checks.m143684b(Boolean.valueOf(this.f131911R.m120003y()))).booleanValue());
                this.f131923k = divActionBinder;
            }
            return (DivActionBinder) divActionBinder;
        }

        /* JADX INFO: renamed from: L */
        DivBaseBinder m120263L() {
            Object divBaseBinder = this.f131901H;
            if (divBaseBinder == null) {
                ThreadAssertions.m143686a();
                divBaseBinder = new DivBaseBinder(new DivBackgroundBinder((DivImageLoader) Checks.m143684b(this.f131911R.m119997s())), m120273V(), new DivFocusBinder(m120262K()), new DivAccessibilityBinder(((Boolean) Checks.m143684b(Boolean.valueOf(this.f131911R.m120003y()))).booleanValue(), m120258G()));
                this.f131901H = divBaseBinder;
            }
            return (DivBaseBinder) divBaseBinder;
        }

        /* JADX INFO: renamed from: M */
        DivBinder m120264M() {
            Object divBinder = this.f131916d;
            if (divBinder == null) {
                ThreadAssertions.m143686a();
                divBinder = new DivBinder(m120275X(), new DivTextBinder(m120263L(), m120274W(), (DivImageLoader) Checks.m143684b(this.f131911R.m119997s()), ((Boolean) Checks.m143684b(Boolean.valueOf(this.f131911R.m119971D()))).booleanValue()), new DivContainerBinder(m120263L(), new ProviderImpl(this, 2), m120268Q(), m120267P(), new ProviderImpl(this, 0), m120282e0()), new DivSeparatorBinder(m120263L()), new DivImageBinder(m120263L(), (DivImageLoader) Checks.m143684b(this.f131911R.m119997s()), m120269R(), m120282e0()), new DivGifImageBinder(m120263L(), (DivImageLoader) Checks.m143684b(this.f131911R.m119997s()), m120269R(), m120282e0()), new DivGridBinder(m120263L(), m120268Q(), m120267P(), new ProviderImpl(this, 0), new ProviderImpl(this, 2)), new DivGalleryBinder(m120263L(), m120278a0(), new ProviderImpl(this, 0), m120267P(), ((Float) Checks.m143684b(Float.valueOf(this.f131911R.m119998t()))).floatValue()), new DivPagerBinder(m120263L(), m120278a0(), new ProviderImpl(this, 0), m120267P(), m120262K(), m120286i0(), m120258G()), new DivTabsBinder(m120263L(), m120278a0(), m120294q0(), (TabTextStyleProvider) Checks.m143684b(Div2Module.m120202c((DivTypefaceProvider) Checks.m143684b(this.f131911R.m120000v()))), m120262K(), (Div2Logger) Checks.m143684b(this.f131911R.m119983e()), (DivImageLoader) Checks.m143684b(this.f131911R.m119997s()), m120281d0(), m120267P(), m120285h0()), new DivStateBinder(m120263L(), m120278a0(), new ProviderImpl(this, 0), (DivStateCache) Checks.m143684b(this.f131911R.m119991m()), m120291n0(), m120262K(), m120261J(), m120268Q(), m120267P(), (Div2Logger) Checks.m143684b(this.f131911R.m119983e()), m120281d0(), m120282e0(), m120293p0()), new DivCustomBinder(m120263L(), (DivCustomViewFactory) Checks.m143684b(this.f131911R.m119986h()), (DivCustomViewAdapter) Checks.m143684b(this.f131911R.m119985g()), (DivCustomContainerViewAdapter) Checks.m143684b(this.f131911R.m119984f()), m120265N(), new ProviderImpl(this, 0)), new DivIndicatorBinder(m120263L(), m120286i0()), new DivSliderBinder(m120263L(), (Div2Logger) Checks.m143684b(this.f131911R.m119983e()), (DivTypefaceProvider) Checks.m143684b(this.f131911R.m120000v()), m120292o0(), m120282e0(), ((Float) Checks.m143684b(Float.valueOf(this.f131911R.m119998t()))).floatValue(), ((Boolean) Checks.m143684b(Boolean.valueOf(this.f131911R.m119981c()))).booleanValue()), new DivInputBinder(m120263L(), m120274W(), m120293p0(), m120258G(), m120282e0()), new DivSelectBinder(m120263L(), m120274W(), m120293p0(), m120282e0()), new DivVideoBinder(m120263L(), m120292o0(), m120262K(), m120277Z(), (ExecutorService) Checks.m143684b(this.f131912S.f131891i.getExecutorService())), m120265N(), m120286i0());
                this.f131916d = divBinder;
            }
            return (DivBinder) divBinder;
        }

        /* JADX INFO: renamed from: N */
        DivExtensionController m120265N() {
            Object divExtensionController = this.f131915c;
            if (divExtensionController == null) {
                ThreadAssertions.m143686a();
                divExtensionController = new DivExtensionController((List) Checks.m143684b(this.f131911R.m119995q()));
                this.f131915c = divExtensionController;
            }
            return (DivExtensionController) divExtensionController;
        }

        /* JADX INFO: renamed from: O */
        DivImagePreloader m120266O() {
            Object divImagePreloader = this.f131919g;
            if (divImagePreloader == null) {
                ThreadAssertions.m143686a();
                divImagePreloader = new DivImagePreloader((DivImageLoader) Checks.m143684b(this.f131911R.m119997s()));
                this.f131919g = divImagePreloader;
            }
            return (DivImagePreloader) divImagePreloader;
        }

        /* JADX INFO: renamed from: P */
        DivPatchCache m120267P() {
            Object divPatchCache = this.f131900G;
            if (divPatchCache == null) {
                ThreadAssertions.m143686a();
                divPatchCache = new DivPatchCache();
                this.f131900G = divPatchCache;
            }
            return (DivPatchCache) divPatchCache;
        }

        /* JADX INFO: renamed from: Q */
        DivPatchManager m120268Q() {
            Object divPatchManager = this.f131931s;
            if (divPatchManager == null) {
                ThreadAssertions.m143686a();
                divPatchManager = new DivPatchManager(m120267P(), new ProviderImpl(this, 1));
                this.f131931s = divPatchManager;
            }
            return (DivPatchManager) divPatchManager;
        }

        /* JADX INFO: renamed from: R */
        DivPlaceholderLoader m120269R() {
            Object divPlaceholderLoader = this.f131903J;
            if (divPlaceholderLoader == null) {
                ThreadAssertions.m143686a();
                divPlaceholderLoader = new DivPlaceholderLoader((Div2ImageStubProvider) Checks.m143684b(this.f131911R.m119982d()), (ExecutorService) Checks.m143684b(this.f131912S.f131891i.getExecutorService()));
                this.f131903J = divPlaceholderLoader;
            }
            return (DivPlaceholderLoader) divPlaceholderLoader;
        }

        /* JADX INFO: renamed from: S */
        DivPreloader m120270S() {
            Object objM143684b = this.f131920h;
            if (objM143684b == null) {
                ThreadAssertions.m143686a();
                objM143684b = Checks.m143684b(Div2Module.m120200a(m120266O(), (DivCustomViewAdapter) Checks.m143684b(this.f131911R.m119985g()), (DivCustomContainerViewAdapter) Checks.m143684b(this.f131911R.m119984f()), (DivPlayerPreloader) Checks.m143684b(this.f131911R.m119990l()), m120265N()));
                this.f131920h = objM143684b;
            }
            return (DivPreloader) objM143684b;
        }

        /* JADX INFO: renamed from: T */
        DivStateManager m120271T() {
            Object divStateManager = this.f131929q;
            if (divStateManager == null) {
                ThreadAssertions.m143686a();
                divStateManager = new DivStateManager((DivStateCache) Checks.m143684b(this.f131911R.m119991m()), m120291n0());
                this.f131929q = divStateManager;
            }
            return (DivStateManager) divStateManager;
        }

        /* JADX INFO: renamed from: U */
        DivTimerEventDispatcherProvider m120272U() {
            Object divTimerEventDispatcherProvider = this.f131926n;
            if (divTimerEventDispatcherProvider == null) {
                ThreadAssertions.m143686a();
                divTimerEventDispatcherProvider = new DivTimerEventDispatcherProvider(m120262K(), m120282e0());
                this.f131926n = divTimerEventDispatcherProvider;
            }
            return (DivTimerEventDispatcherProvider) divTimerEventDispatcherProvider;
        }

        /* JADX INFO: renamed from: V */
        DivTooltipController m120273V() {
            Object divTooltipController = this.f131930r;
            if (divTooltipController == null) {
                ThreadAssertions.m143686a();
                divTooltipController = new DivTooltipController(new ProviderImpl(this, 1), (DivTooltipRestrictor) Checks.m143684b(this.f131911R.m119999u()), m120281d0(), m120270S(), m120258G(), m120282e0());
                this.f131930r = divTooltipController;
            }
            return (DivTooltipController) divTooltipController;
        }

        /* JADX INFO: renamed from: W */
        DivTypefaceResolver m120274W() {
            Object divTypefaceResolver = this.f131902I;
            if (divTypefaceResolver == null) {
                ThreadAssertions.m143686a();
                divTypefaceResolver = new DivTypefaceResolver((Map) Checks.m143684b(this.f131911R.m119980b()), (DivTypefaceProvider) Checks.m143684b(this.f131911R.m120000v()));
                this.f131902I = divTypefaceResolver;
            }
            return (DivTypefaceResolver) divTypefaceResolver;
        }

        /* JADX INFO: renamed from: X */
        DivValidator m120275X() {
            Object divValidator = this.f131894A;
            if (divValidator == null) {
                ThreadAssertions.m143686a();
                divValidator = new DivValidator();
                this.f131894A = divValidator;
            }
            return (DivValidator) divValidator;
        }

        /* JADX INFO: renamed from: Y */
        DivVideoActionHandler m120276Y() {
            Object divVideoActionHandler = this.f131927o;
            if (divVideoActionHandler == null) {
                ThreadAssertions.m143686a();
                divVideoActionHandler = new DivVideoActionHandler(m120277Z());
                this.f131927o = divVideoActionHandler;
            }
            return (DivVideoActionHandler) divVideoActionHandler;
        }

        /* JADX INFO: renamed from: Z */
        DivVideoViewMapper m120277Z() {
            Object divVideoViewMapper = this.f131928p;
            if (divVideoViewMapper == null) {
                ThreadAssertions.m143686a();
                divVideoViewMapper = new DivVideoViewMapper();
                this.f131928p = divVideoViewMapper;
            }
            return (DivVideoViewMapper) divVideoViewMapper;
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: a */
        public ErrorCollectors mo120168a() {
            return m120282e0();
        }

        /* JADX INFO: renamed from: a0 */
        DivViewCreator m120278a0() {
            Object divViewCreator = this.f131918f;
            if (divViewCreator == null) {
                ThreadAssertions.m143686a();
                divViewCreator = new DivViewCreator(m120285h0(), m120294q0(), m120275X(), (ViewPreCreationProfile) Checks.m143684b(this.f131911R.m120002x()), m120295r0());
                this.f131918f = divViewCreator;
            }
            return (DivViewCreator) divViewCreator;
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: b */
        public DivVideoActionHandler mo120169b() {
            return m120276Y();
        }

        /* JADX INFO: renamed from: b0 */
        DivViewIdProvider m120279b0() {
            Object divViewIdProvider = this.f131913a;
            if (divViewIdProvider == null) {
                ThreadAssertions.m143686a();
                divViewIdProvider = new DivViewIdProvider();
                this.f131913a = divViewIdProvider;
            }
            return (DivViewIdProvider) divViewIdProvider;
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: c */
        public DivVisibilityActionDispatcher mo120170c() {
            return m120280c0();
        }

        /* JADX INFO: renamed from: c0 */
        DivVisibilityActionDispatcher m120280c0() {
            Object divVisibilityActionDispatcher = this.f131922j;
            if (divVisibilityActionDispatcher == null) {
                ThreadAssertions.m143686a();
                divVisibilityActionDispatcher = new DivVisibilityActionDispatcher((Div2Logger) Checks.m143684b(this.f131911R.m119983e()), (DivVisibilityChangeListener) Checks.m143684b(this.f131911R.m119994p()), (DivActionHandler) Checks.m143684b(this.f131911R.m119979a()), m120261J());
                this.f131922j = divVisibilityActionDispatcher;
            }
            return (DivVisibilityActionDispatcher) divVisibilityActionDispatcher;
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: d */
        public DivCreationTracker mo120171d() {
            return this.f131908O;
        }

        /* JADX INFO: renamed from: d0 */
        DivVisibilityActionTracker m120281d0() {
            Object divVisibilityActionTracker = this.f131921i;
            if (divVisibilityActionTracker == null) {
                ThreadAssertions.m143686a();
                divVisibilityActionTracker = new DivVisibilityActionTracker(new ViewVisibilityCalculator(), m120280c0());
                this.f131921i = divVisibilityActionTracker;
            }
            return (DivVisibilityActionTracker) divVisibilityActionTracker;
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: e */
        public DivViewCreator mo120172e() {
            return m120278a0();
        }

        /* JADX INFO: renamed from: e0 */
        ErrorCollectors m120282e0() {
            Object errorCollectors = this.f131914b;
            if (errorCollectors == null) {
                ThreadAssertions.m143686a();
                errorCollectors = new ErrorCollectors();
                this.f131914b = errorCollectors;
            }
            return (ErrorCollectors) errorCollectors;
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: f */
        public DivStateChangeListener mo120173f() {
            return (DivStateChangeListener) Checks.m143684b(this.f131911R.m119992n());
        }

        /* JADX INFO: renamed from: f0 */
        ExpressionsRuntimeProvider m120283f0() {
            Object expressionsRuntimeProvider = this.f131925m;
            if (expressionsRuntimeProvider == null) {
                ThreadAssertions.m143686a();
                expressionsRuntimeProvider = new ExpressionsRuntimeProvider(this.f131910Q, this.f131909P, m120262K(), m120282e0(), (Div2Logger) Checks.m143684b(this.f131911R.m119983e()), m120290m0());
                this.f131925m = expressionsRuntimeProvider;
            }
            return (ExpressionsRuntimeProvider) expressionsRuntimeProvider;
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: g */
        public Div2Logger mo120174g() {
            return (Div2Logger) Checks.m143684b(this.f131911R.m119983e());
        }

        /* JADX INFO: renamed from: g0 */
        HistogramReporter m120284g0() {
            Object objM143684b = this.f131934v;
            if (objM143684b == null) {
                ThreadAssertions.m143686a();
                objM143684b = Checks.m143684b(DivHistogramsModule.f131875a.m120218a(this.f131912S.m120248c()));
                this.f131934v = objM143684b;
            }
            return (HistogramReporter) objM143684b;
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: h */
        public DivDownloader mo120175h() {
            return (DivDownloader) Checks.m143684b(this.f131911R.m119988j());
        }

        /* JADX INFO: renamed from: h0 */
        Context m120285h0() {
            Object objM143684b = this.f131896C;
            if (objM143684b == null) {
                ThreadAssertions.m143686a();
                objM143684b = Checks.m143684b(Div2Module.m120203d(this.f131906M, this.f131907N.intValue(), ((Boolean) Checks.m143684b(Boolean.valueOf(this.f131911R.m119974G()))).booleanValue()));
                this.f131896C = objM143684b;
            }
            return (Context) objM143684b;
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: i */
        public DivCustomContainerChildFactory mo120176i() {
            return new DivCustomContainerChildFactory();
        }

        /* JADX INFO: renamed from: i0 */
        PagerIndicatorConnector m120286i0() {
            Object pagerIndicatorConnector = this.f131895B;
            if (pagerIndicatorConnector == null) {
                ThreadAssertions.m143686a();
                pagerIndicatorConnector = new PagerIndicatorConnector();
                this.f131895B = pagerIndicatorConnector;
            }
            return (PagerIndicatorConnector) pagerIndicatorConnector;
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: j */
        public GlobalVariableController mo120177j() {
            return this.f131909P;
        }

        /* JADX INFO: renamed from: j0 */
        PerformanceDependentSessionProfiler m120287j0() {
            Object performanceDependentSessionProfiler = this.f131932t;
            if (performanceDependentSessionProfiler == null) {
                ThreadAssertions.m143686a();
                performanceDependentSessionProfiler = new PerformanceDependentSessionProfiler(((Boolean) Checks.m143684b(Boolean.valueOf(this.f131911R.m119970C()))).booleanValue());
                this.f131932t = performanceDependentSessionProfiler;
            }
            return (PerformanceDependentSessionProfiler) performanceDependentSessionProfiler;
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: k */
        public StoredValuesController mo120178k() {
            return m120290m0();
        }

        /* JADX INFO: renamed from: k0 */
        ReleaseManager m120288k0() {
            Object releaseManager = this.f131936x;
            if (releaseManager == null) {
                ThreadAssertions.m143686a();
                releaseManager = new ReleaseManager(m120283f0());
                this.f131936x = releaseManager;
            }
            return (ReleaseManager) releaseManager;
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: l */
        public DivPreloader mo120179l() {
            return m120270S();
        }

        /* JADX INFO: renamed from: l0 */
        RenderScript m120289l0() {
            Object objM143684b = this.f131935w;
            if (objM143684b == null) {
                ThreadAssertions.m143686a();
                objM143684b = Checks.m143684b(Div2Module.m120201b(this.f131906M));
                this.f131935w = objM143684b;
            }
            return (RenderScript) objM143684b;
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: m */
        public HistogramReporter mo120180m() {
            return m120284g0();
        }

        /* JADX INFO: renamed from: m0 */
        StoredValuesController m120290m0() {
            Object storedValuesController = this.f131937y;
            if (storedValuesController == null) {
                ThreadAssertions.m143686a();
                storedValuesController = new StoredValuesController(new ProviderImpl(this.f131912S, 1));
                this.f131937y = storedValuesController;
            }
            return (StoredValuesController) storedValuesController;
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: n */
        public BitmapEffectHelper mo120181n() {
            return m120259H();
        }

        /* JADX INFO: renamed from: n0 */
        TemporaryDivStateCache m120291n0() {
            Object temporaryDivStateCache = this.f131924l;
            if (temporaryDivStateCache == null) {
                ThreadAssertions.m143686a();
                temporaryDivStateCache = new TemporaryDivStateCache();
                this.f131924l = temporaryDivStateCache;
            }
            return (TemporaryDivStateCache) temporaryDivStateCache;
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: o */
        public DivActionTypedHandlerCombiner mo120182o() {
            return this.f131912S.m120249d();
        }

        /* JADX INFO: renamed from: o0 */
        TwoWayIntegerVariableBinder m120292o0() {
            Object twoWayIntegerVariableBinder = this.f131905L;
            if (twoWayIntegerVariableBinder == null) {
                ThreadAssertions.m143686a();
                twoWayIntegerVariableBinder = new TwoWayIntegerVariableBinder(m120282e0(), m120283f0());
                this.f131905L = twoWayIntegerVariableBinder;
            }
            return (TwoWayIntegerVariableBinder) twoWayIntegerVariableBinder;
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: p */
        public DivActionBinder mo120183p() {
            return m120262K();
        }

        /* JADX INFO: renamed from: p0 */
        TwoWayStringVariableBinder m120293p0() {
            Object twoWayStringVariableBinder = this.f131904K;
            if (twoWayStringVariableBinder == null) {
                ThreadAssertions.m143686a();
                twoWayStringVariableBinder = new TwoWayStringVariableBinder(m120282e0(), m120283f0());
                this.f131904K = twoWayStringVariableBinder;
            }
            return (TwoWayStringVariableBinder) twoWayStringVariableBinder;
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: q */
        public PerformanceDependentSessionProfiler mo120184q() {
            return m120287j0();
        }

        /* JADX INFO: renamed from: q0 */
        ViewPool m120294q0() {
            Object objM143684b = this.f131897D;
            if (objM143684b == null) {
                ThreadAssertions.m143686a();
                objM143684b = Checks.m143684b(Div2Module.m120204e(((Boolean) Checks.m143684b(Boolean.valueOf(this.f131911R.m119976I()))).booleanValue(), (ExternalOptional) Checks.m143684b(Div2Module.m120205f(((Boolean) Checks.m143684b(Boolean.valueOf(this.f131911R.m119977J()))).booleanValue(), (ViewPoolProfiler.Reporter) Checks.m143684b(this.f131911R.m120001w()))), m120287j0(), this.f131912S.m120255j()));
                this.f131897D = objM143684b;
            }
            return (ViewPool) objM143684b;
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: r */
        public ExpressionsRuntimeProvider mo120185r() {
            return m120283f0();
        }

        /* JADX INFO: renamed from: r0 */
        ViewPreCreationProfileRepository m120295r0() {
            Object viewPreCreationProfileRepository = this.f131933u;
            if (viewPreCreationProfileRepository == null) {
                ThreadAssertions.m143686a();
                viewPreCreationProfileRepository = new ViewPreCreationProfileRepository(this.f131912S.f131890h, (ViewPreCreationProfile) Checks.m143684b(this.f131911R.m120002x()));
                this.f131933u = viewPreCreationProfileRepository;
            }
            return (ViewPreCreationProfileRepository) viewPreCreationProfileRepository;
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: s */
        public Div2ViewComponent.Builder mo120186s() {
            return new Div2ViewComponentImpl.ComponentFactoryImpl(this);
        }

        /* JADX INFO: renamed from: s0 */
        Object m120296s0(int i3) {
            if (i3 == 0) {
                return m120264M();
            }
            if (i3 == 1) {
                return m120260I();
            }
            if (i3 == 2) {
                return m120278a0();
            }
            throw new AssertionError();
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: t */
        public ViewPreCreationProfileRepository mo120187t() {
            return m120295r0();
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: u */
        public DivTooltipController mo120188u() {
            return m120273V();
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: v */
        public boolean mo120189v() {
            return ((Boolean) Checks.m143684b(Boolean.valueOf(this.f131911R.m120004z()))).booleanValue();
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: w */
        public Div2Builder mo120190w() {
            return m120260I();
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: x */
        public DivTimerEventDispatcherProvider mo120191x() {
            return m120272U();
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: y */
        public DivVariableController mo120192y() {
            return this.f131910Q;
        }

        @Override // com.yandex.div.core.dagger.Div2Component
        /* JADX INFO: renamed from: z */
        public ReleaseManager mo120193z() {
            return m120288k0();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class ProviderImpl implements Lazy {

        /* JADX INFO: renamed from: a */
        private final Yatagan$DivKitComponent f131963a;

        /* JADX INFO: renamed from: b */
        private final int f131964b;

        ProviderImpl(Yatagan$DivKitComponent yatagan$DivKitComponent, int i3) {
            this.f131963a = yatagan$DivKitComponent;
            this.f131964b = i3;
        }

        @Override // javax.inject.Provider
        public Object get() {
            return this.f131963a.m120257l(this.f131964b);
        }
    }

    private static final class UninitializedLock {
        private UninitializedLock() {
        }
    }

    Yatagan$DivKitComponent(Context context, DivKitConfiguration divKitConfiguration) {
        this.f131883a = new UninitializedLock();
        this.f131884b = new UninitializedLock();
        this.f131885c = new UninitializedLock();
        this.f131886d = new UninitializedLock();
        this.f131887e = new UninitializedLock();
        this.f131888f = new UninitializedLock();
        this.f131889g = new UninitializedLock();
        this.f131890h = (Context) Checks.m143683a(context);
        this.f131891i = (DivKitConfiguration) Checks.m143683a(divKitConfiguration);
    }

    public static DivKitComponent.Builder builder() {
        return new ComponentFactoryImpl();
    }

    @Override // com.yandex.div.core.dagger.DivKitComponent
    /* JADX INFO: renamed from: a */
    public HistogramRecordConfiguration mo120222a() {
        return (HistogramRecordConfiguration) Checks.m143684b(this.f131891i.m120031e());
    }

    @Override // com.yandex.div.core.dagger.DivKitComponent
    /* JADX INFO: renamed from: b */
    public Div2Component.Builder mo120223b() {
        return new Div2ComponentImpl.ComponentFactoryImpl(this);
    }

    /* JADX INFO: renamed from: c */
    HistogramReporterDelegate m120248c() {
        return (HistogramReporterDelegate) Checks.m143684b(DivKitHistogramsModule.f131876a.m120233h((HistogramConfiguration) Checks.m143684b(this.f131891i.m120030d()), new ProviderImpl(this, 4), new ProviderImpl(this, 5)));
    }

    /* JADX INFO: renamed from: d */
    DivActionTypedHandlerCombiner m120249d() {
        Object divActionTypedHandlerCombiner;
        Object obj = this.f131883a;
        if (obj instanceof UninitializedLock) {
            synchronized (obj) {
                try {
                    divActionTypedHandlerCombiner = this.f131883a;
                    if (divActionTypedHandlerCombiner instanceof UninitializedLock) {
                        divActionTypedHandlerCombiner = new DivActionTypedHandlerCombiner(m120256k());
                        this.f131883a = divActionTypedHandlerCombiner;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            obj = divActionTypedHandlerCombiner;
        }
        return (DivActionTypedHandlerCombiner) obj;
    }

    /* JADX INFO: renamed from: e */
    DivParsingHistogramReporter m120250e() {
        Object objM143684b;
        Object obj = this.f131888f;
        if (obj instanceof UninitializedLock) {
            synchronized (obj) {
                try {
                    objM143684b = this.f131888f;
                    if (objM143684b instanceof UninitializedLock) {
                        objM143684b = Checks.m143684b(DivKitHistogramsModule.f131876a.m120232f((HistogramConfiguration) Checks.m143684b(this.f131891i.m120030d()), new ProviderImpl(this, 0), new ProviderImpl(this, 2)));
                        this.f131888f = objM143684b;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            obj = objM143684b;
        }
        return (DivParsingHistogramReporter) obj;
    }

    /* JADX INFO: renamed from: f */
    DivStorageComponent m120251f() {
        Object objM143684b;
        Object obj = this.f131884b;
        if (obj instanceof UninitializedLock) {
            synchronized (obj) {
                try {
                    objM143684b = this.f131884b;
                    if (objM143684b instanceof UninitializedLock) {
                        objM143684b = Checks.m143684b(DivStorageModule.f131879a.m120241b((ExternalOptional) Checks.m143684b(this.f131891i.m120029c()), this.f131890h, m120248c(), m120250e()));
                        this.f131884b = objM143684b;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            obj = objM143684b;
        }
        return (DivStorageComponent) obj;
    }

    /* JADX INFO: renamed from: g */
    HistogramColdTypeChecker m120252g() {
        Object histogramColdTypeChecker;
        Object obj = this.f131889g;
        if (obj instanceof UninitializedLock) {
            synchronized (obj) {
                try {
                    histogramColdTypeChecker = this.f131889g;
                    if (histogramColdTypeChecker instanceof UninitializedLock) {
                        histogramColdTypeChecker = new HistogramColdTypeChecker();
                        this.f131889g = histogramColdTypeChecker;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            obj = histogramColdTypeChecker;
        }
        return (HistogramColdTypeChecker) obj;
    }

    /* JADX INFO: renamed from: h */
    HistogramRecorder m120253h() {
        Object objM143684b;
        Object obj = this.f131887e;
        if (obj instanceof UninitializedLock) {
            synchronized (obj) {
                try {
                    objM143684b = this.f131887e;
                    if (objM143684b instanceof UninitializedLock) {
                        objM143684b = Checks.m143684b(this.f131891i.m120032f());
                        this.f131887e = objM143684b;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            obj = objM143684b;
        }
        return (HistogramRecorder) obj;
    }

    /* JADX INFO: renamed from: i */
    SendBeaconManager m120254i() {
        Object objM143684b;
        Object obj = this.f131886d;
        if (obj instanceof UninitializedLock) {
            synchronized (obj) {
                try {
                    objM143684b = this.f131886d;
                    if (objM143684b instanceof UninitializedLock) {
                        DivKitModule divKitModule = DivKitModule.f131878a;
                        objM143684b = Checks.m143684b(DivKitModule.m120237a(this.f131890h, (SendBeaconConfiguration) Checks.m143684b(this.f131891i.m120033g())));
                        this.f131886d = objM143684b;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            obj = objM143684b;
        }
        return (SendBeaconManager) obj;
    }

    /* JADX INFO: renamed from: j */
    ViewCreator m120255j() {
        Object objM143684b;
        Object obj = this.f131885c;
        if (obj instanceof UninitializedLock) {
            synchronized (obj) {
                try {
                    objM143684b = this.f131885c;
                    if (objM143684b instanceof UninitializedLock) {
                        DivKitModule divKitModule = DivKitModule.f131878a;
                        objM143684b = Checks.m143684b(DivKitModule.m120238b((CpuUsageHistogramReporter) Checks.m143684b(this.f131891i.m120027a())));
                        this.f131885c = objM143684b;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            obj = objM143684b;
        }
        return (ViewCreator) obj;
    }

    /* JADX INFO: renamed from: k */
    Set m120256k() {
        HashSet hashSet = new HashSet(6);
        hashSet.add(new DivActionTypedArrayMutationHandler());
        hashSet.add(new DivActionTypedClearFocusHandler());
        hashSet.add(new DivActionTypedCopyToClipboardHandler());
        hashSet.add(new DivActionTypedDictSetValueHandler());
        hashSet.add(new DivActionTypedFocusElementHandler());
        hashSet.add(new DivActionTypedSetVariableHandler());
        return hashSet;
    }

    /* JADX INFO: renamed from: l */
    Object m120257l(int i3) {
        if (i3 == 0) {
            return m120248c();
        }
        if (i3 == 1) {
            return m120251f();
        }
        if (i3 == 2) {
            return Checks.m143684b(this.f131891i.getExecutorService());
        }
        if (i3 == 3) {
            return m120254i();
        }
        if (i3 == 4) {
            return m120253h();
        }
        if (i3 == 5) {
            return m120252g();
        }
        throw new AssertionError();
    }
}
