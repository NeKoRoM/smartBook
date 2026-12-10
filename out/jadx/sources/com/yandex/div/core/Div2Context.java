package com.yandex.div.core;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import androidx.core.view.LayoutInflaterCompat;
import androidx.p504lifecycle.LifecycleOwner;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.DivDataTag;
import com.yandex.div.core.dagger.Div2Component;
import com.yandex.div.core.expression.variables.DivVariableController;
import com.yandex.div.core.expression.variables.GlobalVariableController;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.internal.viewpool.ViewPreCreationProfile;
import com.yandex.div.internal.viewpool.optimization.PerformanceDependentSessionProfiler;
import com.yandex.div.internal.viewpool.optimization.ViewPreCreationProfileRepository;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u0000 H2\u00020\u0001:\u0003HIJB%\b\u0003\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB#\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0003\u0010\r\u001a\u00020\f¢\u0006\u0004\b\b\u0010\u000eB/\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0003\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0012¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u001c\u0010\u001aJ)\u0010!\u001a\u00020\u00182\b\b\u0003\u0010\u001d\u001a\u00020\f2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010#\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b#\u0010%J!\u0010#\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b#\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u001a\u0010\u0005\u001a\u00020\u00048\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b,\u0010-R\u0018\u0010.\u001a\u0004\u0018\u00010\u00108\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00104\u001a\u0002008VX\u0097\u0004¢\u0006\f\u0012\u0004\b3\u0010\u001a\u001a\u0004\b1\u00102R\u0014\u00108\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R$\u0010G\u001a\u00020A2\u0006\u0010B\u001a\u00020A8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bC\u0010D\"\u0004\bE\u0010F¨\u0006K"}, m150671d2 = {"Lcom/yandex/div/core/Div2Context;", "Landroid/content/ContextWrapper;", "Landroid/view/ContextThemeWrapper;", "baseContext", "Lcom/yandex/div/core/dagger/Div2Component;", "div2Component", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "<init>", "(Landroid/view/ContextThemeWrapper;Lcom/yandex/div/core/dagger/Div2Component;Landroidx/lifecycle/LifecycleOwner;)V", "Lcom/yandex/div/core/DivConfiguration;", "configuration", "", "themeId", "(Landroid/view/ContextThemeWrapper;Lcom/yandex/div/core/DivConfiguration;I)V", "(Landroid/view/ContextThemeWrapper;Lcom/yandex/div/core/DivConfiguration;ILandroidx/lifecycle/LifecycleOwner;)V", "Landroid/view/LayoutInflater;", "a", "()Landroid/view/LayoutInflater;", "", "name", "", "getSystemService", "(Ljava/lang/String;)Ljava/lang/Object;", "", "warmUp", "()V", "warmUp2", "resetVisibilityCounters", "flags", "", "Lcom/yandex/div/DivDataTag;", "tags", "reset", "(ILjava/util/List;)V", "childContext", "(Landroid/view/ContextThemeWrapper;)Lcom/yandex/div/core/Div2Context;", "(Landroidx/lifecycle/LifecycleOwner;)Lcom/yandex/div/core/Div2Context;", "(Landroid/view/ContextThemeWrapper;Landroidx/lifecycle/LifecycleOwner;)Lcom/yandex/div/core/Div2Context;", "Landroid/view/ContextThemeWrapper;", "Lcom/yandex/div/core/dagger/Div2Component;", "getDiv2Component$div_release", "()Lcom/yandex/div/core/dagger/Div2Component;", "Landroidx/lifecycle/LifecycleOwner;", "getLifecycleOwner$div_release", "()Landroidx/lifecycle/LifecycleOwner;", "inflater", "Landroid/view/LayoutInflater;", "Lcom/yandex/div/core/expression/variables/GlobalVariableController;", "getGlobalVariableController", "()Lcom/yandex/div/core/expression/variables/GlobalVariableController;", "getGlobalVariableController$annotations", "globalVariableController", "Lcom/yandex/div/core/expression/variables/DivVariableController;", "getDivVariableController", "()Lcom/yandex/div/core/expression/variables/DivVariableController;", "divVariableController", "Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSessionProfiler;", "getPerformanceDependentSessionProfiler", "()Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSessionProfiler;", "performanceDependentSessionProfiler", "Lcom/yandex/div/internal/viewpool/optimization/ViewPreCreationProfileRepository;", "getViewPreCreationProfileRepository", "()Lcom/yandex/div/internal/viewpool/optimization/ViewPreCreationProfileRepository;", "viewPreCreationProfileRepository", "Lcom/yandex/div/internal/viewpool/ViewPreCreationProfile;", "value", "getViewPreCreationProfile", "()Lcom/yandex/div/internal/viewpool/ViewPreCreationProfile;", "setViewPreCreationProfile", "(Lcom/yandex/div/internal/viewpool/ViewPreCreationProfile;)V", "viewPreCreationProfile", "Companion", "Div2InflaterFactory", "ResetFlag", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class Div2Context extends ContextWrapper {
    public static final int RESET_ERROR_COLLECTORS = 2;
    public static final int RESET_EXPRESSION_RUNTIMES = 1;
    private static final int RESET_NONE = 0;
    public static final int RESET_SELECTED_STATES = 4;
    public static final int RESET_VISIBILITY_COUNTERS = 8;

    @NotNull
    private final ContextThemeWrapper baseContext;

    @NotNull
    private final Div2Component div2Component;

    @Nullable
    private LayoutInflater inflater;

    @Nullable
    private final LifecycleOwner lifecycleOwner;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ3\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, m150671d2 = {"Lcom/yandex/div/core/Div2Context$Div2InflaterFactory;", "Landroid/view/LayoutInflater$Factory2;", "Lcom/yandex/div/core/Div2Context;", "div2Context", "<init>", "(Lcom/yandex/div/core/Div2Context;)V", "", "viewClassName", "", "a", "(Ljava/lang/String;)Z", "Landroid/view/View;", "parent", "name", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "onCreateView", "(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;", "(Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/core/Div2Context;", "c", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class Div2InflaterFactory implements LayoutInflater.Factory2 {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Div2Context div2Context;

        public Div2InflaterFactory(Div2Context div2Context) {
            Intrinsics.m151744j(div2Context, "div2Context");
            this.div2Context = div2Context;
        }

        /* JADX INFO: renamed from: a */
        private final boolean m119943a(String viewClassName) {
            return Intrinsics.m151739e("com.yandex.div.core.view2.Div2View", viewClassName) || Intrinsics.m151739e("Div2View", viewClassName);
        }

        @Override // android.view.LayoutInflater.Factory2
        public View onCreateView(View parent, String name, Context context, AttributeSet attrs) {
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(attrs, "attrs");
            return onCreateView(name, context, attrs);
        }

        @Override // android.view.LayoutInflater.Factory
        public View onCreateView(String name, Context context, AttributeSet attrs) {
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(attrs, "attrs");
            if (!m119943a(name)) {
                return null;
            }
            return new Div2View(this.div2Context, attrs, 0, 4, null);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Retention(RetentionPolicy.RUNTIME)
    @Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0086\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, m150671d2 = {"Lcom/yandex/div/core/Div2Context$ResetFlag;", "", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public @interface ResetFlag {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Div2Context(ContextThemeWrapper baseContext, DivConfiguration configuration, int i3) {
        this(baseContext, configuration, i3, null);
        Intrinsics.m151744j(baseContext, "baseContext");
        Intrinsics.m151744j(configuration, "configuration");
    }

    public /* synthetic */ Div2Context(ContextThemeWrapper contextThemeWrapper, DivConfiguration divConfiguration, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextThemeWrapper, divConfiguration, (i4 & 4) != 0 ? com.yandex.div.R.style.f131641e : i3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Div2Context(ContextThemeWrapper baseContext, DivConfiguration configuration, int i3, LifecycleOwner lifecycleOwner) {
        Intrinsics.m151744j(baseContext, "baseContext");
        Intrinsics.m151744j(configuration, "configuration");
        Div2Component div2ComponentBuild = DivKit.INSTANCE.m120025a(baseContext).getComponent().mo120223b().mo120199f(baseContext).mo120196c(configuration).mo120198e(i3).mo120195b(new DivCreationTracker(SystemClock.uptimeMillis())).mo120194a(configuration.m119996r()).mo120197d(configuration.m119993o()).build();
        Intrinsics.m151743i(div2ComponentBuild, "DivKit.getInstance(baseC…ler)\n            .build()");
        this(baseContext, div2ComponentBuild, lifecycleOwner);
    }

    private Div2Context(ContextThemeWrapper contextThemeWrapper, Div2Component div2Component, LifecycleOwner lifecycleOwner) {
        super(contextThemeWrapper);
        this.baseContext = contextThemeWrapper;
        this.div2Component = div2Component;
        this.lifecycleOwner = lifecycleOwner;
        getDiv2Component().mo120171d().m120012b();
    }

    /* JADX INFO: renamed from: a */
    private LayoutInflater m119942a() {
        LayoutInflater layoutInflaterCloneInContext;
        LayoutInflater layoutInflater = this.inflater;
        if (layoutInflater != null) {
            return layoutInflater;
        }
        synchronized (this) {
            layoutInflaterCloneInContext = this.inflater;
            if (layoutInflaterCloneInContext == null) {
                layoutInflaterCloneInContext = LayoutInflater.from(this.baseContext).cloneInContext(this);
                Intrinsics.m151742h(layoutInflaterCloneInContext, "null cannot be cast to non-null type android.view.LayoutInflater");
                LayoutInflaterCompat.m27759a(layoutInflaterCloneInContext, new Div2InflaterFactory(this));
                this.inflater = layoutInflaterCloneInContext;
            }
        }
        return layoutInflaterCloneInContext;
    }

    @Deprecated
    public static /* synthetic */ void getGlobalVariableController$annotations() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void reset$default(Div2Context div2Context, int i3, List list, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reset");
        }
        if ((i4 & 1) != 0) {
            i3 = 0;
        }
        if ((i4 & 2) != 0) {
            list = CollectionsKt.m151042n();
        }
        div2Context.reset(i3, list);
    }

    @NotNull
    public Div2Context childContext(@NotNull ContextThemeWrapper baseContext) {
        Intrinsics.m151744j(baseContext, "baseContext");
        return new Div2Context(baseContext, getDiv2Component(), getLifecycleOwner());
    }

    @NotNull
    public Div2Context childContext(@NotNull ContextThemeWrapper baseContext, @Nullable LifecycleOwner lifecycleOwner) {
        Intrinsics.m151744j(baseContext, "baseContext");
        return new Div2Context(baseContext, getDiv2Component(), lifecycleOwner);
    }

    @NotNull
    public Div2Context childContext(@Nullable LifecycleOwner lifecycleOwner) {
        return new Div2Context(this.baseContext, getDiv2Component(), lifecycleOwner);
    }

    @NotNull
    /* JADX INFO: renamed from: getDiv2Component$div_release, reason: from getter */
    public Div2Component getDiv2Component() {
        return this.div2Component;
    }

    @NotNull
    public DivVariableController getDivVariableController() {
        DivVariableController divVariableControllerMo120192y = getDiv2Component().mo120192y();
        Intrinsics.m151743i(divVariableControllerMo120192y, "div2Component.divVariableController");
        return divVariableControllerMo120192y;
    }

    @NotNull
    public GlobalVariableController getGlobalVariableController() {
        GlobalVariableController globalVariableControllerMo120177j = getDiv2Component().mo120177j();
        Intrinsics.m151743i(globalVariableControllerMo120177j, "div2Component.globalVariableController");
        return globalVariableControllerMo120177j;
    }

    @Nullable
    /* JADX INFO: renamed from: getLifecycleOwner$div_release, reason: from getter */
    public LifecycleOwner getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    @NotNull
    public PerformanceDependentSessionProfiler getPerformanceDependentSessionProfiler() {
        PerformanceDependentSessionProfiler performanceDependentSessionProfilerMo120184q = getDiv2Component().mo120184q();
        Intrinsics.m151743i(performanceDependentSessionProfilerMo120184q, "div2Component.performanceDependentSessionProfiler");
        return performanceDependentSessionProfilerMo120184q;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    @Nullable
    public Object getSystemService(@NotNull String name) {
        Intrinsics.m151744j(name, "name");
        return Intrinsics.m151739e("layout_inflater", name) ? m119942a() : this.baseContext.getSystemService(name);
    }

    @NotNull
    public ViewPreCreationProfile getViewPreCreationProfile() {
        return getDiv2Component().mo120172e().getViewPreCreationProfile();
    }

    @NotNull
    public ViewPreCreationProfileRepository getViewPreCreationProfileRepository() {
        ViewPreCreationProfileRepository viewPreCreationProfileRepositoryMo120187t = getDiv2Component().mo120187t();
        Intrinsics.m151743i(viewPreCreationProfileRepositoryMo120187t, "div2Component.viewPreCreationProfileRepository");
        return viewPreCreationProfileRepositoryMo120187t;
    }

    public void reset(@ResetFlag int flags, @NotNull List<? extends DivDataTag> tags) {
        Intrinsics.m151744j(tags, "tags");
        if ((flags & 1) != 0) {
            getDiv2Component().mo120185r().m120392i(tags);
        }
        if ((flags & 2) != 0) {
            getDiv2Component().mo120168a().m122385c(tags);
        }
        if ((flags & 4) != 0) {
            getDiv2Component().mo120162A().m120565b(tags);
        }
        if ((flags & 8) != 0) {
            getDiv2Component().mo120170c().m121149f(tags);
        }
    }

    @Deprecated
    public void resetVisibilityCounters() {
        reset$default(this, 8, null, 2, null);
    }

    public void setViewPreCreationProfile(@NotNull ViewPreCreationProfile value) {
        Intrinsics.m151744j(value, "value");
        getDiv2Component().mo120172e().m121136f0(value);
    }

    public void warmUp() {
        getDiv2Component().mo120190w();
    }

    @Deprecated
    public void warmUp2() {
        warmUp();
    }
}
