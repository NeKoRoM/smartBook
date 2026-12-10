package com.yandex.div.core.view2.divs;

import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.appcompat.widget.PopupMenu;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.json.C13832nb;
import com.json.C14128u3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.div.core.Div2Logger;
import com.yandex.div.core.DivActionHandler;
import com.yandex.div.core.DivViewFacade;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.view2.AccessibilityDelegateWrapper;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.DivGestureListener;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import com.yandex.div.internal.widget.menu.OverflowMenuWrapper;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivAccessibility;
import com.yandex.div2.DivAction;
import com.yandex.div2.DivAnimation;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0011\u0018\u00002\u00020\u0001:\u0002QRB?\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ[\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0012¢\u0006\u0004\b\u001c\u0010\u001dJ=\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0012¢\u0006\u0004\b\u001e\u0010\u001fJ=\u0010\"\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\n\u001a\u00020\bH\u0012¢\u0006\u0004\b\"\u0010#J5\u0010%\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010$\u001a\u00020\bH\u0012¢\u0006\u0004\b%\u0010&J'\u0010(\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\b2\u0006\u0010$\u001a\u00020\bH\u0012¢\u0006\u0004\b(\u0010)J5\u0010*\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0012¢\u0006\u0004\b*\u0010+J\u0013\u0010-\u001a\u00020,*\u00020,H\u0012¢\u0006\u0004\b-\u0010.Ja\u0010/\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b/\u0010\u001dJ7\u00101\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\b\u0002\u00100\u001a\u00020,H\u0010¢\u0006\u0004\b1\u00102JO\u0010:\u001a\u00020\u001b2\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\u0006\u00107\u001a\u00020,2\u0016\b\u0002\u00109\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u001b\u0018\u000108H\u0010¢\u0006\u0004\b:\u0010;JG\u0010?\u001a\u00020\b2\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\u0006\u0010<\u001a\u00020\u00132\u0006\u00107\u001a\u00020,2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u0002H\u0010¢\u0006\u0004\b?\u0010@JG\u0010A\u001a\u00020\b2\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\u0006\u0010<\u001a\u00020\u00132\u0006\u00107\u001a\u00020,2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u0002H\u0011¢\u0006\u0004\bA\u0010@J-\u0010B\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0010¢\u0006\u0004\bB\u0010CR\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\u0007\u001a\u00020\u00068\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\t\u001a\u00020\b8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\n\u001a\u00020\b8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bL\u0010KR\u0014\u0010\u000b\u001a\u00020\b8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bM\u0010KR \u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b088\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bN\u0010O¨\u0006S"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivActionBinder;", "", "Lcom/yandex/div/core/DivActionHandler;", "actionHandler", "Lcom/yandex/div/core/Div2Logger;", "logger", "Lcom/yandex/div/core/view2/divs/DivActionBeaconSender;", "divActionBeaconSender", "", "longtapActionsPassToChild", "shouldIgnoreActionMenuItems", "accessibilityEnabled", "<init>", "(Lcom/yandex/div/core/DivActionHandler;Lcom/yandex/div/core/Div2Logger;Lcom/yandex/div/core/view2/divs/DivActionBeaconSender;ZZZ)V", "Lcom/yandex/div/core/view2/BindingContext;", "context", "Landroid/view/View;", "target", "", "Lcom/yandex/div2/DivAction;", "actions", "longTapActions", "doubleTapActions", "Lcom/yandex/div2/DivAnimation;", "actionAnimation", "Lcom/yandex/div2/DivAccessibility;", "accessibility", "", "j", "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/yandex/div2/DivAnimation;Lcom/yandex/div2/DivAccessibility;)V", CampaignEx.JSON_KEY_AD_K, "(Landroid/view/View;Ljava/util/List;Ljava/util/List;Lcom/yandex/div2/DivAccessibility;)V", "Lcom/yandex/div/core/view2/DivGestureListener;", "divGestureListener", CampaignEx.JSON_KEY_AD_Q, "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Lcom/yandex/div/core/view2/DivGestureListener;Ljava/util/List;Z)V", "noClickAction", C13832nb.f102296q, "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Ljava/util/List;Z)V", "passLongTapsToChildren", "u", "(Landroid/view/View;ZZ)V", "m", "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Lcom/yandex/div/core/view2/DivGestureListener;Ljava/util/List;)V", "", "F", "(Ljava/lang/String;)Ljava/lang/String;", "l", "actionLogType", "C", "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Ljava/util/List;Ljava/lang/String;)V", "Lcom/yandex/div/core/DivViewFacade;", "divView", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "reason", "Lkotlin/Function1;", "onEachEnabledAction", "A", "(Lcom/yandex/div/core/DivViewFacade;Lcom/yandex/div/json/expressions/ExpressionResolver;Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "action", "actionUid", "viewActionHandler", "w", "(Lcom/yandex/div/core/DivViewFacade;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div2/DivAction;Ljava/lang/String;Ljava/lang/String;Lcom/yandex/div/core/DivActionHandler;)Z", "y", "E", "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Ljava/util/List;)V", "a", "Lcom/yandex/div/core/DivActionHandler;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/core/Div2Logger;", "c", "Lcom/yandex/div/core/view2/divs/DivActionBeaconSender;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "e", "f", "g", "Lkotlin/jvm/functions/Function1;", "passToParentLongClickListener", "LogType", "MenuWrapperListener", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public class DivActionBinder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivActionHandler actionHandler;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Div2Logger logger;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final DivActionBeaconSender divActionBeaconSender;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final boolean longtapActionsPassToChild;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final boolean shouldIgnoreActionMenuItems;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final boolean accessibilityEnabled;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Function1 passToParentLongClickListener;

    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0004\b\u0081\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivActionBinder$LogType;", "", "<init>", "()V", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface LogType {

        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivActionBinder$LogType$Companion;", "", "<init>", "()V", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {

            /* JADX INFO: renamed from: a */
            static final /* synthetic */ Companion f132846a = new Companion();

            private Companion() {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivActionBinder$MenuWrapperListener;", "Lcom/yandex/div/internal/widget/menu/OverflowMenuWrapper$Listener$Simple;", "Lcom/yandex/div/core/view2/BindingContext;", "context", "", "Lcom/yandex/div2/DivAction$MenuItem;", "items", "<init>", "(Lcom/yandex/div/core/view2/divs/DivActionBinder;Lcom/yandex/div/core/view2/BindingContext;Ljava/util/List;)V", "Landroidx/appcompat/widget/PopupMenu;", "popupMenu", "", "a", "(Landroidx/appcompat/widget/PopupMenu;)V", "Lcom/yandex/div/core/view2/BindingContext;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    final class MenuWrapperListener extends OverflowMenuWrapper.Listener.Simple {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final BindingContext context;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final List items;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ DivActionBinder f132849c;

        public MenuWrapperListener(DivActionBinder divActionBinder, BindingContext context, List items) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(items, "items");
            this.f132849c = divActionBinder;
            this.context = context;
            this.items = items;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static final boolean m121446d(final Div2View divView, final DivAction.MenuItem itemData, final ExpressionResolver expressionResolver, final DivActionBinder this$0, final int i3, MenuItem it) {
            Intrinsics.m151744j(divView, "$divView");
            Intrinsics.m151744j(itemData, "$itemData");
            Intrinsics.m151744j(expressionResolver, "$expressionResolver");
            Intrinsics.m151744j(this$0, "this$0");
            Intrinsics.m151744j(it, "it");
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            divView.m120991O(new Function0<Unit>() { // from class: com.yandex.div.core.view2.divs.DivActionBinder$MenuWrapperListener$onMenuCreated$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168491invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168491invoke() {
                    List list = itemData.actions;
                    List list2 = list;
                    List listE = null;
                    if (list2 == null || list2.isEmpty()) {
                        list = null;
                    }
                    if (list == null) {
                        DivAction divAction = itemData.action;
                        if (divAction != null) {
                            listE = CollectionsKt.m151033e(divAction);
                        }
                    } else {
                        listE = list;
                    }
                    List list3 = listE;
                    if (list3 == null || list3.isEmpty()) {
                        KAssert kAssert = KAssert.f135472a;
                        if (Assert.m123228q()) {
                            Assert.m123222k("Menu item does not have any action");
                            return;
                        }
                        return;
                    }
                    List<DivAction> listM121459g = DivActionBinderKt.m121459g(listE, expressionResolver);
                    DivActionBinder divActionBinder = this$0;
                    Div2View div2View = divView;
                    ExpressionResolver expressionResolver2 = expressionResolver;
                    int i4 = i3;
                    DivAction.MenuItem menuItem = itemData;
                    for (DivAction divAction2 : listM121459g) {
                        divActionBinder.logger.mo119958n(div2View, expressionResolver2, i4, (String) menuItem.text.mo124184c(expressionResolver2), divAction2);
                        divActionBinder.divActionBeaconSender.m121411c(divAction2, expressionResolver2);
                        DivActionBinder.m121438z(divActionBinder, div2View, expressionResolver2, divAction2, "menu", null, null, 48, null);
                    }
                    booleanRef.f175962b = true;
                }
            });
            return booleanRef.f175962b;
        }

        @Override // com.yandex.div.internal.widget.menu.OverflowMenuWrapper.Listener.Simple, com.yandex.div.internal.widget.menu.OverflowMenuWrapper.Listener
        /* JADX INFO: renamed from: a */
        public void mo121447a(PopupMenu popupMenu) {
            Intrinsics.m151744j(popupMenu, "popupMenu");
            final Div2View divView = this.context.getDivView();
            final ExpressionResolver expressionResolver = this.context.getExpressionResolver();
            Menu menuM1672b = popupMenu.m1672b();
            Intrinsics.m151743i(menuM1672b, "popupMenu.menu");
            for (final DivAction.MenuItem menuItem : this.items) {
                final int size = menuM1672b.size();
                MenuItem menuItemAdd = menuM1672b.add((CharSequence) menuItem.text.mo124184c(expressionResolver));
                final DivActionBinder divActionBinder = this.f132849c;
                menuItemAdd.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.yandex.div.core.view2.divs.h
                    @Override // android.view.MenuItem.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem2) {
                        return DivActionBinder.MenuWrapperListener.m121446d(divView, menuItem, expressionResolver, divActionBinder, size, menuItem2);
                    }
                });
            }
        }
    }

    public DivActionBinder(DivActionHandler actionHandler, Div2Logger logger, DivActionBeaconSender divActionBeaconSender, boolean z2, boolean z3, boolean z4) {
        Intrinsics.m151744j(actionHandler, "actionHandler");
        Intrinsics.m151744j(logger, "logger");
        Intrinsics.m151744j(divActionBeaconSender, "divActionBeaconSender");
        this.actionHandler = actionHandler;
        this.logger = logger;
        this.divActionBeaconSender = divActionBeaconSender;
        this.longtapActionsPassToChild = z2;
        this.shouldIgnoreActionMenuItems = z3;
        this.accessibilityEnabled = z4;
        this.passToParentLongClickListener = new Function1<View, Boolean>() { // from class: com.yandex.div.core.view2.divs.DivActionBinder$passToParentLongClickListener$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(View view) {
                Intrinsics.m151744j(view, "view");
                boolean zPerformLongClick = false;
                do {
                    ViewParent parent = view.getParent();
                    view = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (view == null || view.getParent() == null) {
                        break;
                    }
                    zPerformLongClick = view.performLongClick();
                } while (!zPerformLongClick);
                return Boolean.valueOf(zPerformLongClick);
            }
        };
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m121413B(DivActionBinder divActionBinder, DivViewFacade divViewFacade, ExpressionResolver expressionResolver, List list, String str, Function1 function1, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleActions");
        }
        if ((i3 & 16) != 0) {
            function1 = null;
        }
        divActionBinder.m121439A(divViewFacade, expressionResolver, list, str, function1);
    }

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ void m121414D(DivActionBinder divActionBinder, BindingContext bindingContext, View view, List list, String str, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleBulkActions");
        }
        if ((i3 & 8) != 0) {
            str = "click";
        }
        divActionBinder.m121440C(bindingContext, view, list, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x0034 A[ORIG_RETURN, RETURN] */
    /* JADX INFO: renamed from: F */
    public String m121415F(String str) {
        switch (str) {
            case "long_click":
                return "long_click";
            case "blur":
                return "blur";
            case "click":
                return "click";
            case "focus":
                return "focus";
            case "double_click":
                return "double_click";
            default:
                return C14128u3.f103862e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m121425j(BindingContext context, View target, List actions, List longTapActions, List doubleTapActions, DivAnimation actionAnimation, DivAccessibility accessibility) {
        boolean zIsClickable = target.isClickable();
        boolean zIsLongClickable = target.isLongClickable();
        DivGestureListener divGestureListener = new DivGestureListener(!longTapActions.isEmpty() || DivActionBinderKt.m121460h(target));
        m121428n(context, target, longTapActions, actions.isEmpty());
        m121427m(context, target, divGestureListener, doubleTapActions);
        m121431q(context, target, divGestureListener, actions, this.shouldIgnoreActionMenuItems);
        BaseDivViewExtensionsKt.m121377m0(target, context, !com.yandex.div.internal.util.CollectionsKt.m123526a(actions, longTapActions, doubleTapActions) ? actionAnimation : null, divGestureListener);
        if (this.accessibilityEnabled) {
            if (DivAccessibility.Mode.MERGE == context.getDivView().m120995Z(target) && context.getDivView().m120998d0(target)) {
                target.setClickable(zIsClickable);
                target.setLongClickable(zIsLongClickable);
            }
            m121426k(target, actions, longTapActions, accessibility);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m121426k(final View target, final List actions, final List longTapActions, final DivAccessibility accessibility) {
        AccessibilityDelegateWrapper accessibilityDelegateWrapper;
        AccessibilityDelegateCompat accessibilityDelegateCompatM27945q = ViewCompat.m27945q(target);
        Function2<View, AccessibilityNodeInfoCompat, Unit> function2 = new Function2<View, AccessibilityNodeInfoCompat, Unit>() { // from class: com.yandex.div.core.view2.divs.DivActionBinder$bindAccessibilityDelegate$action$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final void m121448b(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                if (!actions.isEmpty() && accessibilityNodeInfoCompat != null) {
                    accessibilityNodeInfoCompat.m28358b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36134i);
                }
                if (!longTapActions.isEmpty() && accessibilityNodeInfoCompat != null) {
                    accessibilityNodeInfoCompat.m28358b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36135j);
                }
                if (target instanceof ImageView) {
                    DivAccessibility divAccessibility = accessibility;
                    if ((divAccessibility != null ? divAccessibility.type : null) == DivAccessibility.Type.AUTO || divAccessibility == null) {
                        if (longTapActions.isEmpty() && actions.isEmpty()) {
                            DivAccessibility divAccessibility2 = accessibility;
                            if ((divAccessibility2 != null ? divAccessibility2.description : null) == null) {
                                if (accessibilityNodeInfoCompat == null) {
                                    return;
                                }
                                accessibilityNodeInfoCompat.m28383p0("");
                                return;
                            }
                        }
                        if (accessibilityNodeInfoCompat == null) {
                            return;
                        }
                        accessibilityNodeInfoCompat.m28383p0("android.widget.ImageView");
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m121448b((View) obj, (AccessibilityNodeInfoCompat) obj2);
                return Unit.f175455a;
            }
        };
        if (accessibilityDelegateCompatM27945q instanceof AccessibilityDelegateWrapper) {
            accessibilityDelegateWrapper = (AccessibilityDelegateWrapper) accessibilityDelegateCompatM27945q;
            accessibilityDelegateWrapper.m120913n(function2);
        } else {
            accessibilityDelegateWrapper = new AccessibilityDelegateWrapper(accessibilityDelegateCompatM27945q, null, function2, 2, null);
        }
        ViewCompat.m27958w0(target, accessibilityDelegateWrapper);
    }

    /* JADX INFO: renamed from: m */
    private void m121427m(final BindingContext context, final View target, DivGestureListener divGestureListener, final List actions) {
        Object obj = null;
        if (actions.isEmpty()) {
            divGestureListener.m121059c(null);
            return;
        }
        for (Object obj2 : actions) {
            List list = ((DivAction) obj2).menuItems;
            if (list != null && !list.isEmpty() && !this.shouldIgnoreActionMenuItems) {
                obj = obj2;
                break;
            }
        }
        final DivAction divAction = (DivAction) obj;
        if (divAction == null) {
            divGestureListener.m121059c(new Function0<Unit>() { // from class: com.yandex.div.core.view2.divs.DivActionBinder$bindDoubleTapActions$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168494invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168494invoke() {
                    this.f132877g.m121440C(context, target, actions, "double_click");
                }
            });
            return;
        }
        List list2 = divAction.menuItems;
        if (list2 != null) {
            final OverflowMenuWrapper overflowMenuWrapperM123868e = new OverflowMenuWrapper(target.getContext(), target, context.getDivView()).m123867d(new MenuWrapperListener(this, context, list2)).m123868e(53);
            Intrinsics.m151743i(overflowMenuWrapperM123868e, "OverflowMenuWrapper(\n   …ity.RIGHT or Gravity.TOP)");
            Div2View divView = context.getDivView();
            divView.m120994T();
            divView.m121005r0(new DivActionBinder$prepareMenu$2$1(overflowMenuWrapperM123868e));
            divGestureListener.m121059c(new Function0<Unit>() { // from class: com.yandex.div.core.view2.divs.DivActionBinder$bindDoubleTapActions$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168493invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168493invoke() {
                    this.f132872g.logger.mo119964t(context.getDivView(), context.getExpressionResolver(), target, divAction);
                    this.f132872g.divActionBeaconSender.m121411c(divAction, context.getExpressionResolver());
                    overflowMenuWrapperM123868e.m123866b().onClick(target);
                }
            });
            return;
        }
        KAssert kAssert = KAssert.f135472a;
        if (Assert.m123228q()) {
            Assert.m123222k("Unable to bind empty menu action: " + divAction.logId);
        }
    }

    /* JADX INFO: renamed from: n */
    private void m121428n(final BindingContext context, final View target, final List actions, boolean noClickAction) {
        Object next;
        if (actions.isEmpty()) {
            m121435u(target, this.longtapActionsPassToChild, noClickAction);
            return;
        }
        Iterator it = actions.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            List list = ((DivAction) next).menuItems;
            if (list != null && !list.isEmpty() && !this.shouldIgnoreActionMenuItems) {
                break;
            }
        }
        final DivAction divAction = (DivAction) next;
        if (divAction != null) {
            List list2 = divAction.menuItems;
            if (list2 == null) {
                KAssert kAssert = KAssert.f135472a;
                if (Assert.m123228q()) {
                    Assert.m123222k("Unable to bind empty menu action: " + divAction.logId);
                }
            } else {
                final OverflowMenuWrapper overflowMenuWrapperM123868e = new OverflowMenuWrapper(target.getContext(), target, context.getDivView()).m123867d(new MenuWrapperListener(this, context, list2)).m123868e(53);
                Intrinsics.m151743i(overflowMenuWrapperM123868e, "OverflowMenuWrapper(\n   …ity.RIGHT or Gravity.TOP)");
                Div2View divView = context.getDivView();
                divView.m120994T();
                divView.m121005r0(new DivActionBinder$prepareMenu$2$1(overflowMenuWrapperM123868e));
                target.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.yandex.div.core.view2.divs.e
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        return DivActionBinder.m121430p(this.f133622b, divAction, context, overflowMenuWrapperM123868e, target, actions, view);
                    }
                });
            }
        } else {
            target.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.yandex.div.core.view2.divs.f
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return DivActionBinder.m121429o(this.f133628b, context, target, actions, view);
                }
            });
        }
        if (this.longtapActionsPassToChild) {
            DivActionBinderKt.m121462j(target, null, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final boolean m121429o(DivActionBinder this$0, BindingContext context, View target, List actions, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(context, "$context");
        Intrinsics.m151744j(target, "$target");
        Intrinsics.m151744j(actions, "$actions");
        this$0.m121440C(context, target, actions, "long_click");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final boolean m121430p(DivActionBinder this$0, DivAction divAction, BindingContext context, OverflowMenuWrapper overflowMenuWrapper, View target, List actions, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(context, "$context");
        Intrinsics.m151744j(overflowMenuWrapper, "$overflowMenuWrapper");
        Intrinsics.m151744j(target, "$target");
        Intrinsics.m151744j(actions, "$actions");
        String string = UUID.randomUUID().toString();
        Intrinsics.m151743i(string, "randomUUID().toString()");
        this$0.divActionBeaconSender.m121411c(divAction, context.getExpressionResolver());
        overflowMenuWrapper.m123866b().onClick(target);
        Iterator it = actions.iterator();
        while (it.hasNext()) {
            this$0.logger.mo119946b(context.getDivView(), context.getExpressionResolver(), target, (DivAction) it.next(), string);
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    private void m121431q(final BindingContext context, final View target, DivGestureListener divGestureListener, final List actions, boolean shouldIgnoreActionMenuItems) {
        Object obj = null;
        if (actions.isEmpty()) {
            divGestureListener.m121060d(null);
            target.setOnClickListener(null);
            target.setClickable(false);
            return;
        }
        for (Object obj2 : actions) {
            List list = ((DivAction) obj2).menuItems;
            if (list != null && !list.isEmpty() && !shouldIgnoreActionMenuItems) {
                obj = obj2;
                break;
            }
        }
        final DivAction divAction = (DivAction) obj;
        if (divAction == null) {
            m121434t(divGestureListener, target, new View.OnClickListener() { // from class: com.yandex.div.core.view2.divs.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DivActionBinder.m121433s(context, this, target, actions, view);
                }
            });
            return;
        }
        List list2 = divAction.menuItems;
        if (list2 != null) {
            final OverflowMenuWrapper overflowMenuWrapperM123868e = new OverflowMenuWrapper(target.getContext(), target, context.getDivView()).m123867d(new MenuWrapperListener(this, context, list2)).m123868e(53);
            Intrinsics.m151743i(overflowMenuWrapperM123868e, "OverflowMenuWrapper(\n   …ity.RIGHT or Gravity.TOP)");
            Div2View divView = context.getDivView();
            divView.m120994T();
            divView.m121005r0(new DivActionBinder$prepareMenu$2$1(overflowMenuWrapperM123868e));
            m121434t(divGestureListener, target, new View.OnClickListener() { // from class: com.yandex.div.core.view2.divs.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DivActionBinder.m121432r(context, this, target, divAction, overflowMenuWrapperM123868e, view);
                }
            });
            return;
        }
        KAssert kAssert = KAssert.f135472a;
        if (Assert.m123228q()) {
            Assert.m123222k("Unable to bind empty menu action: " + divAction.logId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final void m121432r(BindingContext context, DivActionBinder this$0, View target, DivAction divAction, OverflowMenuWrapper overflowMenuWrapper, View it) {
        Intrinsics.m151744j(context, "$context");
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(target, "$target");
        Intrinsics.m151744j(overflowMenuWrapper, "$overflowMenuWrapper");
        Intrinsics.m151743i(it, "it");
        BaseDivViewExtensionsKt.m121319E(it, context.getDivView().getInputFocusTracker());
        it.requestFocus();
        this$0.logger.mo119960p(context.getDivView(), context.getExpressionResolver(), target, divAction);
        this$0.divActionBeaconSender.m121411c(divAction, context.getExpressionResolver());
        overflowMenuWrapper.m123866b().onClick(target);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final void m121433s(BindingContext context, DivActionBinder this$0, View target, List actions, View it) {
        Intrinsics.m151744j(context, "$context");
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(target, "$target");
        Intrinsics.m151744j(actions, "$actions");
        Intrinsics.m151743i(it, "it");
        BaseDivViewExtensionsKt.m121319E(it, context.getDivView().getInputFocusTracker());
        it.requestFocus();
        m121414D(this$0, context, target, actions, null, 8, null);
    }

    /* JADX INFO: renamed from: t */
    private static final void m121434t(DivGestureListener divGestureListener, final View view, final View.OnClickListener onClickListener) {
        if (divGestureListener.getOnDoubleTapListener() != null) {
            divGestureListener.m121060d(new Function0<Unit>() { // from class: com.yandex.div.core.view2.divs.DivActionBinder$bindTapActions$setTapListener$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168495invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168495invoke() {
                    onClickListener.onClick(view);
                }
            });
        } else {
            view.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: renamed from: u */
    private void m121435u(View target, boolean passLongTapsToChildren, boolean noClickAction) {
        if (!passLongTapsToChildren || noClickAction) {
            target.setOnLongClickListener(null);
            target.setLongClickable(false);
        } else if (DivActionBinderKt.m121460h(target)) {
            final Function1 function1 = this.passToParentLongClickListener;
            target.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.yandex.div.core.view2.divs.g
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return DivActionBinder.m121436v(function1, view);
                }
            });
            DivActionBinderKt.m121462j(target, null, 1, null);
        } else {
            target.setOnLongClickListener(null);
            target.setLongClickable(false);
            DivActionBinderKt.m121461i(target, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final boolean m121436v(Function1 tmp0, View view) {
        Intrinsics.m151744j(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(view)).booleanValue();
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ boolean m121437x(DivActionBinder divActionBinder, DivViewFacade divViewFacade, ExpressionResolver expressionResolver, DivAction divAction, String str, String str2, DivActionHandler divActionHandler, int i3, Object obj) {
        DivActionHandler actionHandler;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleAction");
        }
        String str3 = (i3 & 16) != 0 ? null : str2;
        if ((i3 & 32) != 0) {
            Div2View div2View = divViewFacade instanceof Div2View ? (Div2View) divViewFacade : null;
            actionHandler = div2View != null ? div2View.getActionHandler() : null;
        } else {
            actionHandler = divActionHandler;
        }
        return divActionBinder.m121443w(divViewFacade, expressionResolver, divAction, str, str3, actionHandler);
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ boolean m121438z(DivActionBinder divActionBinder, DivViewFacade divViewFacade, ExpressionResolver expressionResolver, DivAction divAction, String str, String str2, DivActionHandler divActionHandler, int i3, Object obj) {
        DivActionHandler actionHandler;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleActionWithoutEnableCheck");
        }
        String str3 = (i3 & 16) != 0 ? null : str2;
        if ((i3 & 32) != 0) {
            Div2View div2View = divViewFacade instanceof Div2View ? (Div2View) divViewFacade : null;
            actionHandler = div2View != null ? div2View.getActionHandler() : null;
        } else {
            actionHandler = divActionHandler;
        }
        return divActionBinder.m121444y(divViewFacade, expressionResolver, divAction, str, str3, actionHandler);
    }

    /* JADX INFO: renamed from: A */
    public void m121439A(DivViewFacade divView, ExpressionResolver resolver, List actions, String reason, Function1 onEachEnabledAction) {
        Intrinsics.m151744j(divView, "divView");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(reason, "reason");
        if (actions == null) {
            return;
        }
        for (DivAction divAction : DivActionBinderKt.m121459g(actions, resolver)) {
            m121438z(this, divView, resolver, divAction, reason, null, null, 48, null);
            if (onEachEnabledAction != null) {
                onEachEnabledAction.invoke(divAction);
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public void m121440C(BindingContext context, final View target, final List actions, final String actionLogType) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(target, "target");
        Intrinsics.m151744j(actions, "actions");
        Intrinsics.m151744j(actionLogType, "actionLogType");
        final Div2View divView = context.getDivView();
        final ExpressionResolver expressionResolver = context.getExpressionResolver();
        divView.m120991O(new Function0<Unit>() { // from class: com.yandex.div.core.view2.divs.DivActionBinder$handleBulkActions$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168496invoke();
                return Unit.f175455a;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code duplicated, block: B:26:0x009f  */
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168496invoke() {
                String string = UUID.randomUUID().toString();
                Intrinsics.m151743i(string, "randomUUID().toString()");
                List<DivAction> listM121459g = DivActionBinderKt.m121459g(actions, expressionResolver);
                String str = actionLogType;
                DivActionBinder divActionBinder = this;
                Div2View div2View = divView;
                ExpressionResolver expressionResolver2 = expressionResolver;
                View view = target;
                for (DivAction divAction : listM121459g) {
                    switch (str) {
                        case "long_click":
                            divActionBinder.logger.mo119946b(div2View, expressionResolver2, view, divAction, string);
                            break;
                        case "blur":
                            divActionBinder.logger.mo119963s(div2View, expressionResolver2, view, divAction, false);
                            break;
                        case "click":
                            divActionBinder.logger.mo119966v(div2View, expressionResolver2, view, divAction, string);
                            break;
                        case "focus":
                            divActionBinder.logger.mo119963s(div2View, expressionResolver2, view, divAction, true);
                            break;
                        case "double_click":
                            divActionBinder.logger.mo119957m(div2View, expressionResolver2, view, divAction, string);
                            break;
                        default:
                            Assert.m123222k("Please, add new logType");
                            break;
                    }
                    divActionBinder.divActionBeaconSender.m121411c(divAction, expressionResolver2);
                    DivActionBinder.m121438z(divActionBinder, div2View, expressionResolver2, divAction, divActionBinder.m121415F(str), string, null, 32, null);
                }
            }
        });
    }

    /* JADX INFO: renamed from: E */
    public void m121441E(BindingContext context, View target, List actions) {
        Object next;
        List list;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(target, "target");
        Intrinsics.m151744j(actions, "actions");
        ExpressionResolver expressionResolver = context.getExpressionResolver();
        List listM121459g = DivActionBinderKt.m121459g(actions, expressionResolver);
        Iterator it = listM121459g.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                list = ((DivAction) next).menuItems;
            }
        } while (list == null || list.isEmpty());
        DivAction divAction = (DivAction) next;
        if (divAction == null) {
            m121414D(this, context, target, listM121459g, null, 8, null);
            return;
        }
        List list2 = divAction.menuItems;
        if (list2 == null) {
            KAssert kAssert = KAssert.f135472a;
            if (Assert.m123228q()) {
                Assert.m123222k("Unable to bind empty menu action: " + divAction.logId);
                return;
            }
            return;
        }
        OverflowMenuWrapper overflowMenuWrapperM123868e = new OverflowMenuWrapper(target.getContext(), target, context.getDivView()).m123867d(new MenuWrapperListener(this, context, list2)).m123868e(53);
        Intrinsics.m151743i(overflowMenuWrapperM123868e, "OverflowMenuWrapper(\n   …ity.RIGHT or Gravity.TOP)");
        Div2View divView = context.getDivView();
        divView.m120994T();
        divView.m121005r0(new DivActionBinder$prepareMenu$2$1(overflowMenuWrapperM123868e));
        this.logger.mo119960p(context.getDivView(), expressionResolver, target, divAction);
        this.divActionBeaconSender.m121411c(divAction, expressionResolver);
        overflowMenuWrapperM123868e.m123866b().onClick(target);
    }

    /* JADX INFO: renamed from: l */
    public void m121442l(final BindingContext context, final View target, final List actions, final List longTapActions, final List doubleTapActions, final DivAnimation actionAnimation, final DivAccessibility accessibility) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(target, "target");
        Intrinsics.m151744j(actionAnimation, "actionAnimation");
        final ExpressionResolver expressionResolver = context.getExpressionResolver();
        final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.yandex.div.core.view2.divs.DivActionBinder$bindDivActions$onApply$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168492invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168492invoke() {
                List listM121459g = DivActionBinderKt.m121459g(actions, expressionResolver);
                List listM121459g2 = DivActionBinderKt.m121459g(doubleTapActions, expressionResolver);
                this.m121425j(context, target, listM121459g, DivActionBinderKt.m121459g(longTapActions, expressionResolver), listM121459g2, actionAnimation, accessibility);
            }
        };
        DivActionBinderKt.m121458f(target, actions, expressionResolver, new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivActionBinder$bindDivActions$1$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121449b(Object it) {
                Intrinsics.m151744j(it, "it");
                function0.invoke();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121449b(obj);
                return Unit.f175455a;
            }
        });
        DivActionBinderKt.m121458f(target, longTapActions, expressionResolver, new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivActionBinder$bindDivActions$1$2
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121450b(Object it) {
                Intrinsics.m151744j(it, "it");
                function0.invoke();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121450b(obj);
                return Unit.f175455a;
            }
        });
        DivActionBinderKt.m121458f(target, doubleTapActions, expressionResolver, new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivActionBinder$bindDivActions$1$3
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121451b(Object it) {
                Intrinsics.m151744j(it, "it");
                function0.invoke();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121451b(obj);
                return Unit.f175455a;
            }
        });
        function0.invoke();
    }

    /* JADX INFO: renamed from: w */
    public boolean m121443w(DivViewFacade divView, ExpressionResolver resolver, DivAction action, String reason, String actionUid, DivActionHandler viewActionHandler) {
        Intrinsics.m151744j(divView, "divView");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(action, "action");
        Intrinsics.m151744j(reason, "reason");
        if (((Boolean) action.isEnabled.mo124184c(resolver)).booleanValue()) {
            return m121444y(divView, resolver, action, reason, actionUid, viewActionHandler);
        }
        return false;
    }

    /* JADX INFO: renamed from: y */
    public boolean m121444y(DivViewFacade divView, ExpressionResolver resolver, DivAction action, String reason, String actionUid, DivActionHandler viewActionHandler) {
        Intrinsics.m151744j(divView, "divView");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(action, "action");
        Intrinsics.m151744j(reason, "reason");
        if (!this.actionHandler.getUseActionUid() || actionUid == null) {
            if (viewActionHandler == null || !viewActionHandler.handleActionWithReason(action, divView, resolver, reason)) {
                return this.actionHandler.handleActionWithReason(action, divView, resolver, reason);
            }
            return true;
        }
        if (viewActionHandler == null || !viewActionHandler.handleActionWithReason(action, divView, resolver, actionUid, reason)) {
            return this.actionHandler.handleActionWithReason(action, divView, resolver, actionUid, reason);
        }
        return true;
    }
}
