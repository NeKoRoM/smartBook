package com.yandex.div.core.view2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div.core.view2.divs.widgets.DivCustomWrapper;
import com.yandex.div.core.view2.divs.widgets.DivFrameLayout;
import com.yandex.div.core.view2.divs.widgets.DivGifImageView;
import com.yandex.div.core.view2.divs.widgets.DivGridLayout;
import com.yandex.div.core.view2.divs.widgets.DivImageView;
import com.yandex.div.core.view2.divs.widgets.DivInputView;
import com.yandex.div.core.view2.divs.widgets.DivLineHeightTextView;
import com.yandex.div.core.view2.divs.widgets.DivLinearLayout;
import com.yandex.div.core.view2.divs.widgets.DivPagerIndicatorView;
import com.yandex.div.core.view2.divs.widgets.DivPagerView;
import com.yandex.div.core.view2.divs.widgets.DivRecyclerView;
import com.yandex.div.core.view2.divs.widgets.DivSelectView;
import com.yandex.div.core.view2.divs.widgets.DivSeparatorView;
import com.yandex.div.core.view2.divs.widgets.DivSliderView;
import com.yandex.div.core.view2.divs.widgets.DivStateLayout;
import com.yandex.div.core.view2.divs.widgets.DivTabsLayout;
import com.yandex.div.core.view2.divs.widgets.DivVideoView;
import com.yandex.div.core.view2.divs.widgets.DivWrapLayout;
import com.yandex.div.core.view2.drawable.NoOpDrawable;
import com.yandex.div.internal.core.DivCollectionExtensionsKt;
import com.yandex.div.internal.core.DivItemBuilderResult;
import com.yandex.div.internal.core.DivVisitor;
import com.yandex.div.internal.viewpool.ViewFactory;
import com.yandex.div.internal.viewpool.ViewPool;
import com.yandex.div.internal.viewpool.ViewPreCreationProfile;
import com.yandex.div.internal.viewpool.optimization.ViewPreCreationProfileRepository;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.Div;
import com.yandex.div2.DivContainer;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0011\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001.B3\b\u0007\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0016\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0004\u001a\u00020\u00038\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0006\u001a\u00020\u00058\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\b\u001a\u00020\u00078\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b$\u0010%R*\u0010\n\u001a\u00020\t2\u0006\u0010&\u001a\u00020\t8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006/"}, m150671d2 = {"Lcom/yandex/div/core/view2/DivViewCreator;", "Lcom/yandex/div/internal/core/DivVisitor;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Lcom/yandex/div/internal/viewpool/ViewPool;", "viewPool", "Lcom/yandex/div/core/view2/DivValidator;", "validator", "Lcom/yandex/div/internal/viewpool/ViewPreCreationProfile;", "viewPreCreationProfile", "Lcom/yandex/div/internal/viewpool/optimization/ViewPreCreationProfileRepository;", "repository", "<init>", "(Landroid/content/Context;Lcom/yandex/div/internal/viewpool/ViewPool;Lcom/yandex/div/core/view2/DivValidator;Lcom/yandex/div/internal/viewpool/ViewPreCreationProfile;Lcom/yandex/div/internal/viewpool/optimization/ViewPreCreationProfileRepository;)V", "Lcom/yandex/div2/Div;", TtmlNode.TAG_DIV, "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "L", "(Lcom/yandex/div2/Div;Lcom/yandex/div/json/expressions/ExpressionResolver;)Landroid/view/View;", "data", "M", "Lcom/yandex/div2/Div$Separator;", "i0", "(Lcom/yandex/div2/Div$Separator;Lcom/yandex/div/json/expressions/ExpressionResolver;)Landroid/view/View;", "Lcom/yandex/div2/Div$Container;", "g0", "(Lcom/yandex/div2/Div$Container;Lcom/yandex/div/json/expressions/ExpressionResolver;)Landroid/view/View;", "Lcom/yandex/div2/Div$Grid;", "h0", "(Lcom/yandex/div2/Div$Grid;Lcom/yandex/div/json/expressions/ExpressionResolver;)Landroid/view/View;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/content/Context;", "c", "Lcom/yandex/div/internal/viewpool/ViewPool;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div/core/view2/DivValidator;", "value", "f", "Lcom/yandex/div/internal/viewpool/ViewPreCreationProfile;", "N", "()Lcom/yandex/div/internal/viewpool/ViewPreCreationProfile;", "f0", "(Lcom/yandex/div/internal/viewpool/ViewPreCreationProfile;)V", "g", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public class DivViewCreator extends DivVisitor<View> {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h */
    private static final String[] f132635h = {"DIV2.TEXT_VIEW", "DIV2.IMAGE_VIEW", "DIV2.IMAGE_GIF_VIEW", "DIV2.OVERLAP_CONTAINER_VIEW", "DIV2.LINEAR_CONTAINER_VIEW", "DIV2.WRAP_CONTAINER_VIEW", "DIV2.GRID_VIEW", "DIV2.GALLERY_VIEW", "DIV2.PAGER_VIEW", "DIV2.TAB_VIEW", "DIV2.STATE", "DIV2.CUSTOM", "DIV2.INDICATOR", "DIV2.SLIDER", "DIV2.INPUT", "DIV2.SELECT", "DIV2.VIDEO"};

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ViewPool viewPool;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DivValidator validator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private ViewPreCreationProfile viewPreCreationProfile;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000bR\u0014\u0010\u0013\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000bR\u0014\u0010\u0014\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000bR\u0014\u0010\u0015\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000bR\u0014\u0010\u0016\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u000bR\u0014\u0010\u0017\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u000bR\u0014\u0010\u0018\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u000bR\u0014\u0010\u0019\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u000bR\u0014\u0010\u001a\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u000bR\u0014\u0010\u001b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, m150671d2 = {"Lcom/yandex/div/core/view2/DivViewCreator$Companion;", "", "<init>", "()V", "Lcom/yandex/div2/Div;", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div2/Div;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/lang/String;", "TAG_CUSTOM", "Ljava/lang/String;", "TAG_GALLERY", "TAG_GIF_IMAGE", "TAG_GRID", "TAG_IMAGE", "TAG_INDICATOR", "TAG_INPUT", "TAG_LINEAR_CONTAINER", "TAG_OVERLAP_CONTAINER", "TAG_PAGER", "TAG_SELECT", "TAG_SLIDER", "TAG_STATE", "TAG_TABS", "TAG_TEXT", "TAG_VIDEO", "TAG_WRAP_CONTAINER", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final String m121142b(Div div, ExpressionResolver expressionResolver) {
            if (div instanceof Div.Container) {
                Div.Container container = (Div.Container) div;
                if (BaseDivViewExtensionsKt.m121371j0(container.getValue(), expressionResolver)) {
                    return "DIV2.WRAP_CONTAINER_VIEW";
                }
                return container.getValue().orientation.mo124184c(expressionResolver) == DivContainer.Orientation.OVERLAP ? "DIV2.OVERLAP_CONTAINER_VIEW" : "DIV2.LINEAR_CONTAINER_VIEW";
            }
            if (div instanceof Div.Custom) {
                return "DIV2.CUSTOM";
            }
            if (div instanceof Div.Gallery) {
                return "DIV2.GALLERY_VIEW";
            }
            if (div instanceof Div.GifImage) {
                return "DIV2.IMAGE_GIF_VIEW";
            }
            if (div instanceof Div.Grid) {
                return "DIV2.GRID_VIEW";
            }
            if (div instanceof Div.Image) {
                return "DIV2.IMAGE_VIEW";
            }
            if (div instanceof Div.Indicator) {
                return "DIV2.INDICATOR";
            }
            if (div instanceof Div.Input) {
                return "DIV2.INPUT";
            }
            if (div instanceof Div.Pager) {
                return "DIV2.PAGER_VIEW";
            }
            if (div instanceof Div.Select) {
                return "DIV2.SELECT";
            }
            if (div instanceof Div.Slider) {
                return "DIV2.SLIDER";
            }
            if (div instanceof Div.State) {
                return "DIV2.STATE";
            }
            if (div instanceof Div.Tabs) {
                return "DIV2.TAB_VIEW";
            }
            if (div instanceof Div.Text) {
                return "DIV2.TEXT_VIEW";
            }
            if (div instanceof Div.Video) {
                return "DIV2.VIDEO";
            }
            if (div instanceof Div.Separator) {
                return "";
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public DivViewCreator(Context context, ViewPool viewPool, DivValidator validator, ViewPreCreationProfile viewPreCreationProfile, ViewPreCreationProfileRepository repository) {
        ViewPreCreationProfile viewPreCreationProfile2;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(viewPool, "viewPool");
        Intrinsics.m151744j(validator, "validator");
        Intrinsics.m151744j(viewPreCreationProfile, "viewPreCreationProfile");
        Intrinsics.m151744j(repository, "repository");
        this.context = context;
        this.viewPool = viewPool;
        this.validator = validator;
        String id = viewPreCreationProfile.getId();
        if (id != null && (viewPreCreationProfile2 = (ViewPreCreationProfile) BuildersKt__BuildersKt.m158290b(null, new DivViewCreator$viewPreCreationProfile$1$1(repository, id, null), 1, null)) != null) {
            viewPreCreationProfile = viewPreCreationProfile2;
        }
        this.viewPreCreationProfile = viewPreCreationProfile;
        ViewPreCreationProfile viewPreCreationProfile3 = getViewPreCreationProfile();
        viewPool.mo123569a("DIV2.TEXT_VIEW", new ViewFactory() { // from class: com.yandex.div.core.view2.d
            @Override // com.yandex.div.internal.viewpool.ViewFactory
            /* JADX INFO: renamed from: a */
            public final View mo121310a() {
                return DivViewCreator.m121120Y(this.f132809a);
            }
        }, viewPreCreationProfile3.getText().getCapacity());
        viewPool.mo123569a("DIV2.IMAGE_VIEW", new ViewFactory() { // from class: com.yandex.div.core.view2.s
            @Override // com.yandex.div.internal.viewpool.ViewFactory
            /* JADX INFO: renamed from: a */
            public final View mo121310a() {
                return DivViewCreator.m121121Z(this.f134173a);
            }
        }, viewPreCreationProfile3.getImage().getCapacity());
        viewPool.mo123569a("DIV2.IMAGE_GIF_VIEW", new ViewFactory() { // from class: com.yandex.div.core.view2.t
            @Override // com.yandex.div.internal.viewpool.ViewFactory
            /* JADX INFO: renamed from: a */
            public final View mo121310a() {
                return DivViewCreator.m121122a0(this.f134199a);
            }
        }, viewPreCreationProfile3.getGifImage().getCapacity());
        viewPool.mo123569a("DIV2.OVERLAP_CONTAINER_VIEW", new ViewFactory() { // from class: com.yandex.div.core.view2.e
            @Override // com.yandex.div.internal.viewpool.ViewFactory
            /* JADX INFO: renamed from: a */
            public final View mo121310a() {
                return DivViewCreator.m121123b0(this.f134033a);
            }
        }, viewPreCreationProfile3.getOverlapContainer().getCapacity());
        viewPool.mo123569a("DIV2.LINEAR_CONTAINER_VIEW", new ViewFactory() { // from class: com.yandex.div.core.view2.f
            @Override // com.yandex.div.internal.viewpool.ViewFactory
            /* JADX INFO: renamed from: a */
            public final View mo121310a() {
                return DivViewCreator.m121124c0(this.f134083a);
            }
        }, viewPreCreationProfile3.getLinearContainer().getCapacity());
        viewPool.mo123569a("DIV2.WRAP_CONTAINER_VIEW", new ViewFactory() { // from class: com.yandex.div.core.view2.g
            @Override // com.yandex.div.internal.viewpool.ViewFactory
            /* JADX INFO: renamed from: a */
            public final View mo121310a() {
                return DivViewCreator.m121125d0(this.f134084a);
            }
        }, viewPreCreationProfile3.getWrapContainer().getCapacity());
        viewPool.mo123569a("DIV2.GRID_VIEW", new ViewFactory() { // from class: com.yandex.div.core.view2.h
            @Override // com.yandex.div.internal.viewpool.ViewFactory
            /* JADX INFO: renamed from: a */
            public final View mo121310a() {
                return DivViewCreator.m121126e0(this.f134085a);
            }
        }, viewPreCreationProfile3.getGrid().getCapacity());
        viewPool.mo123569a("DIV2.GALLERY_VIEW", new ViewFactory() { // from class: com.yandex.div.core.view2.i
            @Override // com.yandex.div.internal.viewpool.ViewFactory
            /* JADX INFO: renamed from: a */
            public final View mo121310a() {
                return DivViewCreator.m121110O(this.f134086a);
            }
        }, viewPreCreationProfile3.getGallery().getCapacity());
        viewPool.mo123569a("DIV2.PAGER_VIEW", new ViewFactory() { // from class: com.yandex.div.core.view2.j
            @Override // com.yandex.div.internal.viewpool.ViewFactory
            /* JADX INFO: renamed from: a */
            public final View mo121310a() {
                return DivViewCreator.m121111P(this.f134121a);
            }
        }, viewPreCreationProfile3.getPager().getCapacity());
        viewPool.mo123569a("DIV2.TAB_VIEW", new ViewFactory() { // from class: com.yandex.div.core.view2.k
            @Override // com.yandex.div.internal.viewpool.ViewFactory
            /* JADX INFO: renamed from: a */
            public final View mo121310a() {
                return DivViewCreator.m121112Q(this.f134122a);
            }
        }, viewPreCreationProfile3.getTab().getCapacity());
        viewPool.mo123569a("DIV2.STATE", new ViewFactory() { // from class: com.yandex.div.core.view2.l
            @Override // com.yandex.div.internal.viewpool.ViewFactory
            /* JADX INFO: renamed from: a */
            public final View mo121310a() {
                return DivViewCreator.m121113R(this.f134123a);
            }
        }, viewPreCreationProfile3.getState().getCapacity());
        viewPool.mo123569a("DIV2.CUSTOM", new ViewFactory() { // from class: com.yandex.div.core.view2.m
            @Override // com.yandex.div.internal.viewpool.ViewFactory
            /* JADX INFO: renamed from: a */
            public final View mo121310a() {
                return DivViewCreator.m121114S(this.f134137a);
            }
        }, viewPreCreationProfile3.getCustom().getCapacity());
        viewPool.mo123569a("DIV2.INDICATOR", new ViewFactory() { // from class: com.yandex.div.core.view2.n
            @Override // com.yandex.div.internal.viewpool.ViewFactory
            /* JADX INFO: renamed from: a */
            public final View mo121310a() {
                return DivViewCreator.m121115T(this.f134138a);
            }
        }, viewPreCreationProfile3.getIndicator().getCapacity());
        viewPool.mo123569a("DIV2.SLIDER", new ViewFactory() { // from class: com.yandex.div.core.view2.o
            @Override // com.yandex.div.internal.viewpool.ViewFactory
            /* JADX INFO: renamed from: a */
            public final View mo121310a() {
                return DivViewCreator.m121116U(this.f134139a);
            }
        }, viewPreCreationProfile3.getSlider().getCapacity());
        viewPool.mo123569a("DIV2.INPUT", new ViewFactory() { // from class: com.yandex.div.core.view2.p
            @Override // com.yandex.div.internal.viewpool.ViewFactory
            /* JADX INFO: renamed from: a */
            public final View mo121310a() {
                return DivViewCreator.m121117V(this.f134140a);
            }
        }, viewPreCreationProfile3.getInput().getCapacity());
        viewPool.mo123569a("DIV2.SELECT", new ViewFactory() { // from class: com.yandex.div.core.view2.q
            @Override // com.yandex.div.internal.viewpool.ViewFactory
            /* JADX INFO: renamed from: a */
            public final View mo121310a() {
                return DivViewCreator.m121118W(this.f134141a);
            }
        }, viewPreCreationProfile3.getSelect().getCapacity());
        viewPool.mo123569a("DIV2.VIDEO", new ViewFactory() { // from class: com.yandex.div.core.view2.r
            @Override // com.yandex.div.internal.viewpool.ViewFactory
            /* JADX INFO: renamed from: a */
            public final View mo121310a() {
                return DivViewCreator.m121119X(this.f134142a);
            }
        }, viewPreCreationProfile3.getVideo().getCapacity());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public static final DivRecyclerView m121110O(DivViewCreator this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        return new DivRecyclerView(this$0.context, null, 0, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static final DivPagerView m121111P(DivViewCreator this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        return new DivPagerView(this$0.context, null, 0, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Q */
    public static final DivTabsLayout m121112Q(DivViewCreator this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        return new DivTabsLayout(this$0.context, null, 2, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public static final DivStateLayout m121113R(DivViewCreator this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        return new DivStateLayout(this$0.context, null, 0, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public static final DivCustomWrapper m121114S(DivViewCreator this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        return new DivCustomWrapper(this$0.context, null, 0, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public static final DivPagerIndicatorView m121115T(DivViewCreator this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        return new DivPagerIndicatorView(this$0.context, null, 0, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public static final DivSliderView m121116U(DivViewCreator this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        return new DivSliderView(this$0.context, null, 0, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: V */
    public static final DivInputView m121117V(DivViewCreator this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        return new DivInputView(this$0.context, null, 2, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public static final DivSelectView m121118W(DivViewCreator this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        return new DivSelectView(this$0.context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public static final DivVideoView m121119X(DivViewCreator this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        return new DivVideoView(this$0.context, null, 0, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public static final DivLineHeightTextView m121120Y(DivViewCreator this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        return new DivLineHeightTextView(this$0.context, null, 0, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public static final DivImageView m121121Z(DivViewCreator this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        return new DivImageView(this$0.context, null, 0, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public static final DivGifImageView m121122a0(DivViewCreator this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        return new DivGifImageView(this$0.context, null, 0, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b0 */
    public static final DivFrameLayout m121123b0(DivViewCreator this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        return new DivFrameLayout(this$0.context, null, 0, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public static final DivLinearLayout m121124c0(DivViewCreator this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        return new DivLinearLayout(this$0.context, null, 0, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public static final DivWrapLayout m121125d0(DivViewCreator this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        return new DivWrapLayout(this$0.context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public static final DivGridLayout m121126e0(DivViewCreator this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        return new DivGridLayout(this$0.context, null, 0, 6, null);
    }

    /* JADX INFO: renamed from: L */
    public View m121133L(Div div, ExpressionResolver resolver) {
        Intrinsics.m151744j(div, "div");
        Intrinsics.m151744j(resolver, "resolver");
        if (!this.validator.m121098v(div, resolver)) {
            return new Space(this.context);
        }
        View view = (View) m123287t(div, resolver);
        view.setBackground(NoOpDrawable.f134029a);
        return view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.yandex.div.internal.core.DivVisitor
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public View mo120060a(Div data, ExpressionResolver resolver) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(resolver, "resolver");
        return this.viewPool.mo123570b(INSTANCE.m121142b(data, resolver));
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    public ViewPreCreationProfile getViewPreCreationProfile() {
        return this.viewPreCreationProfile;
    }

    /* JADX INFO: renamed from: f0 */
    public void m121136f0(ViewPreCreationProfile value) {
        Intrinsics.m151744j(value, "value");
        ViewPool viewPool = this.viewPool;
        viewPool.mo123571c("DIV2.TEXT_VIEW", value.getText().getCapacity());
        viewPool.mo123571c("DIV2.IMAGE_VIEW", value.getImage().getCapacity());
        viewPool.mo123571c("DIV2.IMAGE_GIF_VIEW", value.getGifImage().getCapacity());
        viewPool.mo123571c("DIV2.OVERLAP_CONTAINER_VIEW", value.getOverlapContainer().getCapacity());
        viewPool.mo123571c("DIV2.LINEAR_CONTAINER_VIEW", value.getLinearContainer().getCapacity());
        viewPool.mo123571c("DIV2.WRAP_CONTAINER_VIEW", value.getWrapContainer().getCapacity());
        viewPool.mo123571c("DIV2.GRID_VIEW", value.getGrid().getCapacity());
        viewPool.mo123571c("DIV2.GALLERY_VIEW", value.getGallery().getCapacity());
        viewPool.mo123571c("DIV2.PAGER_VIEW", value.getPager().getCapacity());
        viewPool.mo123571c("DIV2.TAB_VIEW", value.getTab().getCapacity());
        viewPool.mo123571c("DIV2.STATE", value.getState().getCapacity());
        viewPool.mo123571c("DIV2.CUSTOM", value.getCustom().getCapacity());
        viewPool.mo123571c("DIV2.INDICATOR", value.getIndicator().getCapacity());
        viewPool.mo123571c("DIV2.SLIDER", value.getSlider().getCapacity());
        viewPool.mo123571c("DIV2.INPUT", value.getInput().getCapacity());
        viewPool.mo123571c("DIV2.SELECT", value.getSelect().getCapacity());
        viewPool.mo123571c("DIV2.VIDEO", value.getVideo().getCapacity());
        this.viewPreCreationProfile = value;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.yandex.div.internal.core.DivVisitor
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public View mo120061b(Div.Container data, ExpressionResolver resolver) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(resolver, "resolver");
        View viewMo120060a = mo120060a(data, resolver);
        Intrinsics.m151742h(viewMo120060a, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewMo120060a;
        for (DivItemBuilderResult divItemBuilderResult : DivCollectionExtensionsKt.m123261c(data.getValue(), resolver)) {
            viewGroup.addView(m121133L(divItemBuilderResult.m123281c(), divItemBuilderResult.m123282d()));
        }
        return viewGroup;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.yandex.div.internal.core.DivVisitor
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public View mo120064h(Div.Grid data, ExpressionResolver resolver) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(resolver, "resolver");
        View viewMo120060a = mo120060a(data, resolver);
        Intrinsics.m151742h(viewMo120060a, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewMo120060a;
        Iterator it = DivCollectionExtensionsKt.m123272n(data.getValue()).iterator();
        while (it.hasNext()) {
            viewGroup.addView(m121133L((Div) it.next(), resolver));
        }
        return viewGroup;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.yandex.div.internal.core.DivVisitor
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public View mo121140n(Div.Separator data, ExpressionResolver resolver) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(resolver, "resolver");
        return new DivSeparatorView(this.context, null, 0, 6, null);
    }
}
