package com.yandex.div.core.view2;

import android.content.Context;
import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.util.AccessibilityStateProvider;
import com.yandex.div.core.view2.backbutton.BackHandlingRecyclerView;
import com.yandex.div.core.view2.divs.widgets.DivInputView;
import com.yandex.div.core.view2.divs.widgets.DivSliderView;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivAccessibility;
import com.yandex.div2.DivAction;
import com.yandex.div2.DivBase;
import com.yandex.div2.DivGallery;
import com.yandex.div2.DivImage;
import com.yandex.div2.DivInput;
import com.yandex.div2.DivSelect;
import com.yandex.div2.DivSeparator;
import com.yandex.div2.DivSlider;
import com.yandex.div2.DivTabs;
import com.yandex.div2.DivText;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0005\b\u0011\u0018\u00002\u00020\u0001:\u00018B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\f\u001a\u00020\u000b*\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0012¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0012¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0017\u001a\u00020\u000b*\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0002H\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001a\u001a\u00020\u000b*\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0002H\u0012¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001f\u001a\u00020\u0002*\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001dH\u0012¢\u0006\u0004\b\u001f\u0010 J#\u0010$\u001a\u00020\t*\u00020!2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u001dH\u0012¢\u0006\u0004\b$\u0010%J1\u0010(\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010'\u001a\u00020\"H\u0016¢\u0006\u0004\b(\u0010)J/\u0010*\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\"2\u0006\u0010\n\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b*\u0010+R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0017\u00100R\u0018\u00103\u001a\u00020\u000e*\u00020\"8RX\u0092\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0018\u00107\u001a\u000204*\u00020\u000e8RX\u0092\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00069"}, m150671d2 = {"Lcom/yandex/div/core/view2/DivAccessibilityBinder;", "", "", "enabled", "Lcom/yandex/div/core/util/AccessibilityStateProvider;", "accessibilityStateProvider", "<init>", "(ZLcom/yandex/div/core/util/AccessibilityStateProvider;)V", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "Lcom/yandex/div/core/view2/DivAccessibilityBinder$AccessibilityType;", "type", "", "e", "(Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;Lcom/yandex/div/core/view2/DivAccessibilityBinder$AccessibilityType;)V", "Lcom/yandex/div2/DivAccessibility$Mode;", "parentMode", C14170v8.a.f104004s, "i", "(Lcom/yandex/div2/DivAccessibility$Mode;Lcom/yandex/div2/DivAccessibility$Mode;)Lcom/yandex/div2/DivAccessibility$Mode;", "Landroid/view/View;", "Lcom/yandex/div/core/view2/Div2View;", "divView", "isDescendant", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/View;Lcom/yandex/div2/DivAccessibility$Mode;Lcom/yandex/div/core/view2/Div2View;Z)V", "actionable", CampaignEx.JSON_KEY_AD_K, "(Landroid/view/View;Z)V", "Lcom/yandex/div2/DivImage;", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "j", "(Lcom/yandex/div2/DivImage;Lcom/yandex/div/json/expressions/ExpressionResolver;)Z", "Lcom/yandex/div2/DivAccessibility$Type;", "Lcom/yandex/div2/DivBase;", TtmlNode.TAG_DIV, "l", "(Lcom/yandex/div2/DivAccessibility$Type;Lcom/yandex/div2/DivBase;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div/core/view2/DivAccessibilityBinder$AccessibilityType;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "divBase", "c", "(Landroid/view/View;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div2/DivAccessibility$Mode;Lcom/yandex/div2/DivBase;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/view/View;Lcom/yandex/div2/DivBase;Lcom/yandex/div2/DivAccessibility$Type;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "a", "Z", "f", "()Z", "Lcom/yandex/div/core/util/AccessibilityStateProvider;", "g", "(Lcom/yandex/div2/DivBase;)Lcom/yandex/div2/DivAccessibility$Mode;", "getDefaultAccessibilityMode", "", "h", "(Lcom/yandex/div2/DivAccessibility$Mode;)I", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "AccessibilityType", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public class DivAccessibilityBinder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean enabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AccessibilityStateProvider accessibilityStateProvider;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m150671d2 = {"Lcom/yandex/div/core/view2/DivAccessibilityBinder$AccessibilityType;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "g", "h", "i", "j", CampaignEx.JSON_KEY_AD_K, "l", "m", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    enum AccessibilityType {
        NONE,
        BUTTON,
        EDIT_TEXT,
        HEADER,
        IMAGE,
        LIST,
        SLIDER,
        SELECT,
        TAB_WIDGET,
        PAGER,
        TEXT
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f132579a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f132580b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f132581c;

        static {
            int[] iArr = new int[AccessibilityType.values().length];
            try {
                iArr[AccessibilityType.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AccessibilityType.BUTTON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AccessibilityType.EDIT_TEXT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AccessibilityType.HEADER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AccessibilityType.IMAGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AccessibilityType.LIST.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AccessibilityType.PAGER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AccessibilityType.SLIDER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[AccessibilityType.SELECT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[AccessibilityType.TAB_WIDGET.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[AccessibilityType.TEXT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            f132579a = iArr;
            int[] iArr2 = new int[DivAccessibility.Mode.values().length];
            try {
                iArr2[DivAccessibility.Mode.EXCLUDE.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[DivAccessibility.Mode.MERGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[DivAccessibility.Mode.DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            f132580b = iArr2;
            int[] iArr3 = new int[DivAccessibility.Type.values().length];
            try {
                iArr3[DivAccessibility.Type.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[DivAccessibility.Type.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[DivAccessibility.Type.BUTTON.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[DivAccessibility.Type.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[DivAccessibility.Type.TEXT.ordinal()] = 5;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[DivAccessibility.Type.EDIT_TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr3[DivAccessibility.Type.HEADER.ordinal()] = 7;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr3[DivAccessibility.Type.LIST.ordinal()] = 8;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr3[DivAccessibility.Type.SELECT.ordinal()] = 9;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr3[DivAccessibility.Type.TAB_BAR.ordinal()] = 10;
            } catch (NoSuchFieldError unused24) {
            }
            f132581c = iArr3;
        }
    }

    public DivAccessibilityBinder(boolean z2, AccessibilityStateProvider accessibilityStateProvider) {
        Intrinsics.m151744j(accessibilityStateProvider, "accessibilityStateProvider");
        this.enabled = z2;
        this.accessibilityStateProvider = accessibilityStateProvider;
    }

    /* JADX INFO: renamed from: b */
    private void m121023b(View view, DivAccessibility.Mode mode, Div2View div2View, boolean z2) {
        int i3 = WhenMappings.f132580b[mode.ordinal()];
        if (i3 == 1) {
            view.setImportantForAccessibility(4);
            view.setFocusable(false);
            if (view instanceof DivInputView) {
                ((DivInputView) view).setFocusableInTouchMode(true);
            }
        } else if (i3 == 2) {
            view.setImportantForAccessibility(1);
            if (z2) {
                m121029k(view, false);
            } else {
                view.setFocusable(!(view instanceof DivSliderView));
            }
        } else if (i3 == 3) {
            view.setImportantForAccessibility(0);
            view.setFocusable(!(view instanceof DivSliderView));
        }
        div2View.m121002l0(view, mode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m121024e(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, AccessibilityType accessibilityType) {
        String str = "";
        switch (WhenMappings.f132579a[accessibilityType.ordinal()]) {
            case 1:
            case 6:
                break;
            case 2:
                str = "android.widget.Button";
                break;
            case 3:
                str = "android.widget.EditText";
                break;
            case 4:
            case 11:
                str = "android.widget.TextView";
                break;
            case 5:
                str = "android.widget.ImageView";
                break;
            case 7:
                str = "androidx.viewpager.widget.ViewPager";
                break;
            case 8:
                str = "android.widget.SeekBar";
                break;
            case 9:
                str = "android.widget.Spinner";
                break;
            case 10:
                str = "android.widget.TabWidget";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        accessibilityNodeInfoCompat.m28383p0(str);
        if (AccessibilityType.HEADER == accessibilityType) {
            accessibilityNodeInfoCompat.m28309B0(true);
        }
    }

    /* JADX INFO: renamed from: g */
    private DivAccessibility.Mode m121025g(DivBase divBase) {
        DivSeparator divSeparator;
        List list;
        List list2;
        List list3;
        DivImage divImage;
        List list4;
        List list5;
        List list6;
        if (divBase instanceof DivImage) {
            return (divBase.getAccessibility() == null && ((list4 = (divImage = (DivImage) divBase).doubletapActions) == null || list4.isEmpty()) && (((list5 = divImage.actions) == null || list5.isEmpty()) && ((list6 = divImage.longtapActions) == null || list6.isEmpty()))) ? DivAccessibility.Mode.EXCLUDE : DivAccessibility.Mode.DEFAULT;
        }
        if (divBase instanceof DivSeparator) {
            return (divBase.getAccessibility() == null && ((list = (divSeparator = (DivSeparator) divBase).doubletapActions) == null || list.isEmpty()) && (((list2 = divSeparator.actions) == null || list2.isEmpty()) && ((list3 = divSeparator.longtapActions) == null || list3.isEmpty()))) ? DivAccessibility.Mode.EXCLUDE : DivAccessibility.Mode.DEFAULT;
        }
        return DivAccessibility.Mode.DEFAULT;
    }

    /* JADX INFO: renamed from: h */
    private int m121026h(DivAccessibility.Mode mode) {
        int i3 = WhenMappings.f132580b[mode.ordinal()];
        if (i3 == 1) {
            return 0;
        }
        if (i3 == 2) {
            return 1;
        }
        if (i3 == 3) {
            return 2;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: i */
    private DivAccessibility.Mode m121027i(DivAccessibility.Mode parentMode, DivAccessibility.Mode mode) {
        return m121026h(parentMode) < m121026h(mode) ? parentMode : mode;
    }

    /* JADX INFO: renamed from: j */
    private boolean m121028j(DivImage divImage, ExpressionResolver expressionResolver) {
        Expression expression;
        DivAction divAction = divImage.action;
        if (divAction != null && divAction != null && (expression = divAction.isEnabled) != null && ((Boolean) expression.mo124184c(expressionResolver)).booleanValue()) {
            return true;
        }
        List list = divImage.actions;
        if (list != null && list != null) {
            List list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (((Boolean) ((DivAction) it.next()).isEnabled.mo124184c(expressionResolver)).booleanValue()) {
                        return true;
                    }
                }
            }
        }
        List list3 = divImage.longtapActions;
        if (list3 != null && list3 != null) {
            List list4 = list3;
            if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                Iterator it2 = list4.iterator();
                while (it2.hasNext()) {
                    if (((Boolean) ((DivAction) it2.next()).isEnabled.mo124184c(expressionResolver)).booleanValue()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    private void m121029k(View view, boolean z2) {
        view.setClickable(z2);
        view.setLongClickable(z2);
        view.setFocusable(z2);
    }

    /* JADX INFO: renamed from: l */
    private AccessibilityType m121030l(DivAccessibility.Type type, DivBase divBase, ExpressionResolver expressionResolver) {
        Expression expression;
        switch (WhenMappings.f132581c[type.ordinal()]) {
            case 1:
                DivAccessibility accessibility = divBase.getAccessibility();
                if (((accessibility == null || (expression = accessibility.com.ironsource.v8.a.s java.lang.String) == null) ? null : (DivAccessibility.Mode) expression.mo124184c(expressionResolver)) == DivAccessibility.Mode.EXCLUDE) {
                    return AccessibilityType.NONE;
                }
                if (divBase instanceof DivInput) {
                    return AccessibilityType.EDIT_TEXT;
                }
                if (divBase instanceof DivText) {
                    return AccessibilityType.TEXT;
                }
                if (divBase instanceof DivTabs) {
                    return AccessibilityType.TAB_WIDGET;
                }
                if (divBase instanceof DivSelect) {
                    return AccessibilityType.SELECT;
                }
                if (divBase instanceof DivSlider) {
                    return AccessibilityType.SLIDER;
                }
                if ((divBase instanceof DivImage) && (divBase.getAccessibility() != null || m121028j((DivImage) divBase, expressionResolver))) {
                    return AccessibilityType.IMAGE;
                }
                if (divBase instanceof DivGallery) {
                    DivAccessibility accessibility2 = divBase.getAccessibility();
                    if ((accessibility2 != null ? accessibility2.description : null) != null) {
                        return AccessibilityType.PAGER;
                    }
                }
                return AccessibilityType.NONE;
            case 2:
                return AccessibilityType.NONE;
            case 3:
                return AccessibilityType.BUTTON;
            case 4:
                return AccessibilityType.IMAGE;
            case 5:
                return AccessibilityType.TEXT;
            case 6:
                return AccessibilityType.EDIT_TEXT;
            case 7:
                return AccessibilityType.HEADER;
            case 8:
                return AccessibilityType.LIST;
            case 9:
                return AccessibilityType.SELECT;
            case 10:
                return AccessibilityType.TAB_WIDGET;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m121031c(View view, Div2View divView, DivAccessibility.Mode mode, DivBase divBase) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(divView, "divView");
        Intrinsics.m151744j(divBase, "divBase");
        if (getEnabled()) {
            Object parent = view.getParent();
            View view2 = parent instanceof View ? (View) parent : null;
            DivAccessibility.Mode modeM120995Z = view2 != null ? divView.m120995Z(view2) : null;
            if (modeM120995Z == null) {
                if (mode == null) {
                    mode = m121025g(divBase);
                }
                m121023b(view, mode, divView, false);
            } else {
                if (mode == null) {
                    mode = m121025g(divBase);
                }
                DivAccessibility.Mode modeM121027i = m121027i(modeM120995Z, mode);
                m121023b(view, modeM121027i, divView, modeM120995Z == modeM121027i);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m121032d(View view, DivBase divBase, DivAccessibility.Type type, ExpressionResolver resolver) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(divBase, "divBase");
        Intrinsics.m151744j(type, "type");
        Intrinsics.m151744j(resolver, "resolver");
        AccessibilityStateProvider accessibilityStateProvider = this.accessibilityStateProvider;
        Context context = view.getContext();
        Intrinsics.m151743i(context, "view.context");
        if (accessibilityStateProvider.m120716a(context)) {
            AccessibilityDelegateCompat accessibilityDelegateCompatM27945q = ViewCompat.m27945q(view);
            final AccessibilityType accessibilityTypeM121030l = m121030l(type, divBase, resolver);
            if (accessibilityTypeM121030l == AccessibilityType.LIST && (view instanceof BackHandlingRecyclerView)) {
                accessibilityDelegateCompatM27945q = new AccessibilityListDelegate((BackHandlingRecyclerView) view);
            } else if (accessibilityDelegateCompatM27945q instanceof AccessibilityDelegateWrapper) {
                ((AccessibilityDelegateWrapper) accessibilityDelegateCompatM27945q).m120914o(new Function2<View, AccessibilityNodeInfoCompat, Unit>() { // from class: com.yandex.div.core.view2.DivAccessibilityBinder$bindType$accessibilityDelegate$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m121035b(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                        if (accessibilityNodeInfoCompat != null) {
                            this.f132582g.m121024e(accessibilityNodeInfoCompat, accessibilityTypeM121030l);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m121035b((View) obj, (AccessibilityNodeInfoCompat) obj2);
                        return Unit.f175455a;
                    }
                });
            } else {
                accessibilityDelegateCompatM27945q = new AccessibilityDelegateWrapper(accessibilityDelegateCompatM27945q, new Function2<View, AccessibilityNodeInfoCompat, Unit>() { // from class: com.yandex.div.core.view2.DivAccessibilityBinder$bindType$accessibilityDelegate$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m121036b(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                        if (accessibilityNodeInfoCompat != null) {
                            this.f132584g.m121024e(accessibilityNodeInfoCompat, accessibilityTypeM121030l);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m121036b((View) obj, (AccessibilityNodeInfoCompat) obj2);
                        return Unit.f175455a;
                    }
                }, null, 4, null);
            }
            ViewCompat.m27958w0(view, accessibilityDelegateCompatM27945q);
        }
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public boolean getEnabled() {
        return this.enabled;
    }
}
