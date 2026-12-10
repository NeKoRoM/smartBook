package com.yandex.div.core;

import com.yandex.div.core.annotations.PublicApi;
import com.yandex.div.core.downloader.DivDownloader;
import com.yandex.div.core.experiments.Experiment;
import com.yandex.div.core.expression.variables.DivVariableController;
import com.yandex.div.core.expression.variables.GlobalVariableController;
import com.yandex.div.core.extension.DivExtensionHandler;
import com.yandex.div.core.font.DivTypefaceProvider;
import com.yandex.div.core.image.DivImageLoaderWrapper;
import com.yandex.div.core.images.DivImageLoader;
import com.yandex.div.core.player.DivPlayerFactory;
import com.yandex.div.core.player.DivPlayerPreloader;
import com.yandex.div.core.state.DivStateChangeListener;
import com.yandex.div.internal.viewpool.ViewPoolProfiler;
import com.yandex.div.internal.viewpool.ViewPreCreationProfile;
import com.yandex.div.state.DivStateCache;
import com.yandex.div.state.InMemoryDivStateCache;
import com.yandex.yatagan.Module;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
@PublicApi
@Module
public class DivConfiguration {

    /* JADX INFO: renamed from: A */
    private final boolean f131691A;

    /* JADX INFO: renamed from: B */
    private final boolean f131692B;

    /* JADX INFO: renamed from: C */
    private final boolean f131693C;

    /* JADX INFO: renamed from: D */
    private boolean f131694D;

    /* JADX INFO: renamed from: E */
    private boolean f131695E;

    /* JADX INFO: renamed from: F */
    private boolean f131696F;

    /* JADX INFO: renamed from: G */
    private boolean f131697G;

    /* JADX INFO: renamed from: H */
    private boolean f131698H;

    /* JADX INFO: renamed from: I */
    private boolean f131699I;

    /* JADX INFO: renamed from: J */
    private boolean f131700J;

    /* JADX INFO: renamed from: K */
    private float f131701K;

    /* JADX INFO: renamed from: a */
    private final DivImageLoader f131702a;

    /* JADX INFO: renamed from: b */
    private final DivActionHandler f131703b;

    /* JADX INFO: renamed from: c */
    private final Div2Logger f131704c;

    /* JADX INFO: renamed from: d */
    private final DivDataChangeListener f131705d;

    /* JADX INFO: renamed from: e */
    private final DivStateChangeListener f131706e;

    /* JADX INFO: renamed from: f */
    private final DivStateCache f131707f;

    /* JADX INFO: renamed from: g */
    private final Div2ImageStubProvider f131708g;

    /* JADX INFO: renamed from: h */
    private final DivVisibilityChangeListener f131709h;

    /* JADX INFO: renamed from: i */
    private final DivCustomViewFactory f131710i;

    /* JADX INFO: renamed from: j */
    private final DivCustomViewAdapter f131711j;

    /* JADX INFO: renamed from: k */
    private final DivCustomContainerViewAdapter f131712k;

    /* JADX INFO: renamed from: l */
    private final DivPlayerFactory f131713l;

    /* JADX INFO: renamed from: m */
    private DivPlayerPreloader f131714m;

    /* JADX INFO: renamed from: n */
    private final DivTooltipRestrictor f131715n;

    /* JADX INFO: renamed from: o */
    private final List f131716o;

    /* JADX INFO: renamed from: p */
    private final DivDownloader f131717p;

    /* JADX INFO: renamed from: q */
    private final DivTypefaceProvider f131718q;

    /* JADX INFO: renamed from: r */
    private final Map f131719r;

    /* JADX INFO: renamed from: s */
    private final ViewPreCreationProfile f131720s;

    /* JADX INFO: renamed from: t */
    private final ViewPoolProfiler.Reporter f131721t;

    /* JADX INFO: renamed from: u */
    private final GlobalVariableController f131722u;

    /* JADX INFO: renamed from: v */
    private final DivVariableController f131723v;

    /* JADX INFO: renamed from: w */
    private final boolean f131724w;

    /* JADX INFO: renamed from: x */
    private final boolean f131725x;

    /* JADX INFO: renamed from: y */
    private final boolean f131726y;

    /* JADX INFO: renamed from: z */
    private final boolean f131727z;

    /* JADX INFO: loaded from: classes11.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private final DivImageLoader f131739a;

        /* JADX INFO: renamed from: b */
        private DivActionHandler f131740b;

        /* JADX INFO: renamed from: c */
        private Div2Logger f131741c;

        /* JADX INFO: renamed from: d */
        private DivDataChangeListener f131742d;

        /* JADX INFO: renamed from: e */
        private DivStateChangeListener f131743e;

        /* JADX INFO: renamed from: f */
        private DivStateCache f131744f;

        /* JADX INFO: renamed from: g */
        private Div2ImageStubProvider f131745g;

        /* JADX INFO: renamed from: h */
        private DivVisibilityChangeListener f131746h;

        /* JADX INFO: renamed from: i */
        private DivCustomViewFactory f131747i;

        /* JADX INFO: renamed from: j */
        private DivCustomViewAdapter f131748j;

        /* JADX INFO: renamed from: k */
        private DivPlayerFactory f131749k;

        /* JADX INFO: renamed from: l */
        private DivPlayerPreloader f131750l;

        /* JADX INFO: renamed from: m */
        private DivCustomContainerViewAdapter f131751m;

        /* JADX INFO: renamed from: n */
        private DivTooltipRestrictor f131752n;

        /* JADX INFO: renamed from: p */
        private DivDownloader f131754p;

        /* JADX INFO: renamed from: q */
        private DivTypefaceProvider f131755q;

        /* JADX INFO: renamed from: r */
        private Map f131756r;

        /* JADX INFO: renamed from: s */
        private ViewPreCreationProfile f131757s;

        /* JADX INFO: renamed from: t */
        private ViewPoolProfiler.Reporter f131758t;

        /* JADX INFO: renamed from: u */
        private GlobalVariableController f131759u;

        /* JADX INFO: renamed from: v */
        private DivVariableController f131760v;

        /* JADX INFO: renamed from: o */
        private final List f131753o = new ArrayList();

        /* JADX INFO: renamed from: w */
        private boolean f131761w = Experiment.f132000d.getDefaultValue();

        /* JADX INFO: renamed from: x */
        private boolean f131762x = Experiment.f132001f.getDefaultValue();

        /* JADX INFO: renamed from: y */
        private boolean f131763y = Experiment.f132002g.getDefaultValue();

        /* JADX INFO: renamed from: z */
        private boolean f131764z = Experiment.f132003h.getDefaultValue();

        /* JADX INFO: renamed from: A */
        private boolean f131728A = Experiment.f132004i.getDefaultValue();

        /* JADX INFO: renamed from: B */
        private boolean f131729B = Experiment.f132005j.getDefaultValue();

        /* JADX INFO: renamed from: C */
        private boolean f131730C = Experiment.f132006k.getDefaultValue();

        /* JADX INFO: renamed from: D */
        private boolean f131731D = Experiment.f132007l.getDefaultValue();

        /* JADX INFO: renamed from: E */
        private boolean f131732E = Experiment.f132008m.getDefaultValue();

        /* JADX INFO: renamed from: F */
        private boolean f131733F = Experiment.f132009n.getDefaultValue();

        /* JADX INFO: renamed from: G */
        private boolean f131734G = Experiment.f132010o.getDefaultValue();

        /* JADX INFO: renamed from: H */
        private boolean f131735H = Experiment.f132012q.getDefaultValue();

        /* JADX INFO: renamed from: I */
        private boolean f131736I = false;

        /* JADX INFO: renamed from: J */
        private boolean f131737J = Experiment.f132014s.getDefaultValue();

        /* JADX INFO: renamed from: K */
        private float f131738K = 0.0f;

        public Builder(DivImageLoader divImageLoader) {
            this.f131739a = divImageLoader;
        }

        /* JADX INFO: renamed from: a */
        public Builder m120005a(DivActionHandler divActionHandler) {
            this.f131740b = divActionHandler;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public DivConfiguration m120006b() {
            DivTypefaceProvider divTypefaceProvider = this.f131755q;
            if (divTypefaceProvider == null) {
                divTypefaceProvider = DivTypefaceProvider.f132175b;
            }
            DivTypefaceProvider divTypefaceProvider2 = divTypefaceProvider;
            DivImageLoaderWrapper divImageLoaderWrapper = new DivImageLoaderWrapper(this.f131739a);
            DivActionHandler divActionHandler = this.f131740b;
            if (divActionHandler == null) {
                divActionHandler = new DivActionHandler();
            }
            DivActionHandler divActionHandler2 = divActionHandler;
            Div2Logger div2Logger = this.f131741c;
            if (div2Logger == null) {
                div2Logger = Div2Logger.f131690a;
            }
            Div2Logger div2Logger2 = div2Logger;
            DivDataChangeListener divDataChangeListener = this.f131742d;
            if (divDataChangeListener == null) {
                divDataChangeListener = DivDataChangeListener.f131781b;
            }
            DivDataChangeListener divDataChangeListener2 = divDataChangeListener;
            DivStateChangeListener divStateChangeListener = this.f131743e;
            if (divStateChangeListener == null) {
                divStateChangeListener = DivStateChangeListener.f132237b;
            }
            DivStateChangeListener divStateChangeListener2 = divStateChangeListener;
            DivStateCache inMemoryDivStateCache = this.f131744f;
            if (inMemoryDivStateCache == null) {
                inMemoryDivStateCache = new InMemoryDivStateCache();
            }
            DivStateCache divStateCache = inMemoryDivStateCache;
            Div2ImageStubProvider div2ImageStubProvider = this.f131745g;
            if (div2ImageStubProvider == null) {
                div2ImageStubProvider = Div2ImageStubProvider.f131689a;
            }
            Div2ImageStubProvider div2ImageStubProvider2 = div2ImageStubProvider;
            DivVisibilityChangeListener divVisibilityChangeListener = this.f131746h;
            if (divVisibilityChangeListener == null) {
                divVisibilityChangeListener = DivVisibilityChangeListener.f131820a;
            }
            DivVisibilityChangeListener divVisibilityChangeListener2 = divVisibilityChangeListener;
            DivCustomViewFactory divCustomViewFactory = this.f131747i;
            if (divCustomViewFactory == null) {
                divCustomViewFactory = DivCustomViewFactory.f131779a;
            }
            DivCustomViewFactory divCustomViewFactory2 = divCustomViewFactory;
            DivCustomViewAdapter divCustomViewAdapter = this.f131748j;
            if (divCustomViewAdapter == null) {
                divCustomViewAdapter = DivCustomViewAdapter.f131777c;
            }
            DivCustomViewAdapter divCustomViewAdapter2 = divCustomViewAdapter;
            DivCustomContainerViewAdapter divCustomContainerViewAdapter = this.f131751m;
            if (divCustomContainerViewAdapter == null) {
                divCustomContainerViewAdapter = DivCustomContainerViewAdapter.f131774b;
            }
            DivCustomContainerViewAdapter divCustomContainerViewAdapter2 = divCustomContainerViewAdapter;
            DivPlayerFactory divPlayerFactory = this.f131749k;
            if (divPlayerFactory == null) {
                divPlayerFactory = DivPlayerFactory.f132195b;
            }
            DivPlayerFactory divPlayerFactory2 = divPlayerFactory;
            DivPlayerPreloader divPlayerPreloader = this.f131750l;
            if (divPlayerPreloader == null) {
                divPlayerPreloader = DivPlayerPreloader.f132202b;
            }
            DivPlayerPreloader divPlayerPreloader2 = divPlayerPreloader;
            DivTooltipRestrictor divTooltipRestrictor = this.f131752n;
            if (divTooltipRestrictor == null) {
                divTooltipRestrictor = DivTooltipRestrictor.f131818a;
            }
            DivTooltipRestrictor divTooltipRestrictor2 = divTooltipRestrictor;
            List list = this.f131753o;
            DivDownloader divDownloader = this.f131754p;
            if (divDownloader == null) {
                divDownloader = DivDownloader.f131976a;
            }
            DivDownloader divDownloader2 = divDownloader;
            Map map = this.f131756r;
            if (map == null) {
                map = new HashMap();
            }
            Map map2 = map;
            ViewPreCreationProfile viewPreCreationProfile = this.f131757s;
            if (viewPreCreationProfile == null) {
                viewPreCreationProfile = new ViewPreCreationProfile();
            }
            ViewPreCreationProfile viewPreCreationProfile2 = viewPreCreationProfile;
            ViewPoolProfiler.Reporter reporter = this.f131758t;
            if (reporter == null) {
                reporter = ViewPoolProfiler.Reporter.f135776b;
            }
            ViewPoolProfiler.Reporter reporter2 = reporter;
            GlobalVariableController globalVariableController = this.f131759u;
            if (globalVariableController == null) {
                globalVariableController = new GlobalVariableController();
            }
            GlobalVariableController globalVariableController2 = globalVariableController;
            DivVariableController divVariableController = this.f131760v;
            if (divVariableController == null) {
                divVariableController = new DivVariableController();
            }
            return new DivConfiguration(divImageLoaderWrapper, divActionHandler2, div2Logger2, divDataChangeListener2, divStateChangeListener2, divStateCache, div2ImageStubProvider2, divVisibilityChangeListener2, divCustomViewFactory2, divCustomViewAdapter2, divCustomContainerViewAdapter2, divPlayerFactory2, divPlayerPreloader2, divTooltipRestrictor2, list, divDownloader2, divTypefaceProvider2, map2, viewPreCreationProfile2, reporter2, globalVariableController2, divVariableController, this.f131761w, this.f131762x, this.f131763y, this.f131764z, this.f131729B, this.f131728A, this.f131730C, this.f131731D, this.f131732E, this.f131733F, this.f131734G, this.f131735H, this.f131736I, this.f131737J, this.f131738K);
        }

        /* JADX INFO: renamed from: c */
        public Builder m120007c(DivCustomViewAdapter divCustomViewAdapter) {
            this.f131748j = divCustomViewAdapter;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public Builder m120008d(DivExtensionHandler divExtensionHandler) {
            this.f131753o.add(divExtensionHandler);
            return this;
        }

        /* JADX INFO: renamed from: e */
        public Builder m120009e(DivTypefaceProvider divTypefaceProvider) {
            this.f131755q = divTypefaceProvider;
            return this;
        }
    }

    private DivConfiguration(DivImageLoader divImageLoader, DivActionHandler divActionHandler, Div2Logger div2Logger, DivDataChangeListener divDataChangeListener, DivStateChangeListener divStateChangeListener, DivStateCache divStateCache, Div2ImageStubProvider div2ImageStubProvider, DivVisibilityChangeListener divVisibilityChangeListener, DivCustomViewFactory divCustomViewFactory, DivCustomViewAdapter divCustomViewAdapter, DivCustomContainerViewAdapter divCustomContainerViewAdapter, DivPlayerFactory divPlayerFactory, DivPlayerPreloader divPlayerPreloader, DivTooltipRestrictor divTooltipRestrictor, List list, DivDownloader divDownloader, DivTypefaceProvider divTypefaceProvider, Map map, ViewPreCreationProfile viewPreCreationProfile, ViewPoolProfiler.Reporter reporter, GlobalVariableController globalVariableController, DivVariableController divVariableController, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, float f3) {
        this.f131702a = divImageLoader;
        this.f131703b = divActionHandler;
        this.f131704c = div2Logger;
        this.f131705d = divDataChangeListener;
        this.f131706e = divStateChangeListener;
        this.f131707f = divStateCache;
        this.f131708g = div2ImageStubProvider;
        this.f131709h = divVisibilityChangeListener;
        this.f131710i = divCustomViewFactory;
        this.f131711j = divCustomViewAdapter;
        this.f131712k = divCustomContainerViewAdapter;
        this.f131713l = divPlayerFactory;
        this.f131714m = divPlayerPreloader;
        this.f131715n = divTooltipRestrictor;
        this.f131716o = list;
        this.f131717p = divDownloader;
        this.f131718q = divTypefaceProvider;
        this.f131719r = map;
        this.f131721t = reporter;
        this.f131724w = z2;
        this.f131725x = z3;
        this.f131726y = z4;
        this.f131727z = z5;
        this.f131691A = z6;
        this.f131692B = z7;
        this.f131693C = z8;
        this.f131694D = z9;
        this.f131720s = viewPreCreationProfile;
        this.f131695E = z10;
        this.f131696F = z11;
        this.f131697G = z12;
        this.f131698H = z13;
        this.f131699I = z14;
        this.f131700J = z15;
        this.f131722u = globalVariableController;
        this.f131723v = divVariableController;
        this.f131701K = f3;
    }

    /* JADX INFO: renamed from: A */
    public boolean m119968A() {
        return this.f131700J;
    }

    /* JADX INFO: renamed from: B */
    public boolean m119969B() {
        return this.f131727z;
    }

    /* JADX INFO: renamed from: C */
    public boolean m119970C() {
        return this.f131696F;
    }

    /* JADX INFO: renamed from: D */
    public boolean m119971D() {
        return this.f131692B;
    }

    /* JADX INFO: renamed from: E */
    public boolean m119972E() {
        return this.f131726y;
    }

    /* JADX INFO: renamed from: F */
    public boolean m119973F() {
        return this.f131698H;
    }

    /* JADX INFO: renamed from: G */
    public boolean m119974G() {
        return this.f131697G;
    }

    /* JADX INFO: renamed from: H */
    public boolean m119975H() {
        return this.f131724w;
    }

    /* JADX INFO: renamed from: I */
    public boolean m119976I() {
        return this.f131694D;
    }

    /* JADX INFO: renamed from: J */
    public boolean m119977J() {
        return this.f131695E;
    }

    /* JADX INFO: renamed from: K */
    public boolean m119978K() {
        return this.f131725x;
    }

    /* JADX INFO: renamed from: a */
    public DivActionHandler m119979a() {
        return this.f131703b;
    }

    /* JADX INFO: renamed from: b */
    public Map m119980b() {
        return this.f131719r;
    }

    /* JADX INFO: renamed from: c */
    public boolean m119981c() {
        return this.f131691A;
    }

    /* JADX INFO: renamed from: d */
    public Div2ImageStubProvider m119982d() {
        return this.f131708g;
    }

    /* JADX INFO: renamed from: e */
    public Div2Logger m119983e() {
        return this.f131704c;
    }

    /* JADX INFO: renamed from: f */
    public DivCustomContainerViewAdapter m119984f() {
        return this.f131712k;
    }

    /* JADX INFO: renamed from: g */
    public DivCustomViewAdapter m119985g() {
        return this.f131711j;
    }

    /* JADX INFO: renamed from: h */
    public DivCustomViewFactory m119986h() {
        return this.f131710i;
    }

    /* JADX INFO: renamed from: i */
    public DivDataChangeListener m119987i() {
        return this.f131705d;
    }

    /* JADX INFO: renamed from: j */
    public DivDownloader m119988j() {
        return this.f131717p;
    }

    /* JADX INFO: renamed from: k */
    public DivPlayerFactory m119989k() {
        return this.f131713l;
    }

    /* JADX INFO: renamed from: l */
    public DivPlayerPreloader m119990l() {
        return this.f131714m;
    }

    /* JADX INFO: renamed from: m */
    public DivStateCache m119991m() {
        return this.f131707f;
    }

    /* JADX INFO: renamed from: n */
    public DivStateChangeListener m119992n() {
        return this.f131706e;
    }

    /* JADX INFO: renamed from: o */
    public DivVariableController m119993o() {
        return this.f131723v;
    }

    /* JADX INFO: renamed from: p */
    public DivVisibilityChangeListener m119994p() {
        return this.f131709h;
    }

    /* JADX INFO: renamed from: q */
    public List m119995q() {
        return this.f131716o;
    }

    /* JADX INFO: renamed from: r */
    public GlobalVariableController m119996r() {
        return this.f131722u;
    }

    /* JADX INFO: renamed from: s */
    public DivImageLoader m119997s() {
        return this.f131702a;
    }

    /* JADX INFO: renamed from: t */
    public float m119998t() {
        return this.f131701K;
    }

    /* JADX INFO: renamed from: u */
    public DivTooltipRestrictor m119999u() {
        return this.f131715n;
    }

    /* JADX INFO: renamed from: v */
    public DivTypefaceProvider m120000v() {
        return this.f131718q;
    }

    /* JADX INFO: renamed from: w */
    public ViewPoolProfiler.Reporter m120001w() {
        return this.f131721t;
    }

    /* JADX INFO: renamed from: x */
    public ViewPreCreationProfile m120002x() {
        return this.f131720s;
    }

    /* JADX INFO: renamed from: y */
    public boolean m120003y() {
        return this.f131693C;
    }

    /* JADX INFO: renamed from: z */
    public boolean m120004z() {
        return this.f131699I;
    }
}
