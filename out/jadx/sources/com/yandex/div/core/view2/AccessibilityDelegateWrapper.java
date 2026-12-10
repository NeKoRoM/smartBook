package com.yandex.div.core.view2;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.app.NotificationCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012<\b\u0002\u0010\u000b\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0003\u0012<\b\u0002\u0010\f\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0018\u001a\u00020\u00172\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001a\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001a\u0010\u0016J#\u0010\u001b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u0016J#\u0010\u001c\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010 \u001a\u00020\u00172\b\u0010\u0007\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b \u0010!J\u001b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b#\u0010$J+\u0010(\u001a\u00020\u00172\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010%\u001a\u00020\u000f2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b(\u0010)R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+RV\u0010\u000b\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101RV\u0010\f\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010-\u001a\u0004\b2\u0010/\"\u0004\b3\u00101¨\u00064"}, m150671d2 = {"Lcom/yandex/div/core/view2/AccessibilityDelegateWrapper;", "Landroidx/core/view/AccessibilityDelegateCompat;", "originalDelegate", "Lkotlin/Function2;", "Landroid/view/View;", "Lkotlin/ParameterName;", "name", "host", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "info", "", "initializeAccessibilityNodeInfo", "actionsAccessibilityNodeInfo", "<init>", "(Landroidx/core/view/AccessibilityDelegateCompat;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "", "eventType", "l", "(Landroid/view/View;I)V", "Landroid/view/accessibility/AccessibilityEvent;", NotificationCompat.CATEGORY_EVENT, "m", "(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V", "", "a", "(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z", "h", "f", "g", "(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V", "Landroid/view/ViewGroup;", "child", "i", "(Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z", "Landroidx/core/view/accessibility/AccessibilityNodeProviderCompat;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/View;)Landroidx/core/view/accessibility/AccessibilityNodeProviderCompat;", "action", "Landroid/os/Bundle;", "args", "j", "(Landroid/view/View;ILandroid/os/Bundle;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/core/view/AccessibilityDelegateCompat;", "e", "Lkotlin/jvm/functions/Function2;", "getInitializeAccessibilityNodeInfo", "()Lkotlin/jvm/functions/Function2;", "o", "(Lkotlin/jvm/functions/Function2;)V", "getActionsAccessibilityNodeInfo", C13832nb.f102296q, "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class AccessibilityDelegateWrapper extends AccessibilityDelegateCompat {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AccessibilityDelegateCompat originalDelegate;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Function2 initializeAccessibilityNodeInfo;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Function2 actionsAccessibilityNodeInfo;

    public AccessibilityDelegateWrapper(AccessibilityDelegateCompat accessibilityDelegateCompat, Function2 initializeAccessibilityNodeInfo, Function2 actionsAccessibilityNodeInfo) {
        Intrinsics.m151744j(initializeAccessibilityNodeInfo, "initializeAccessibilityNodeInfo");
        Intrinsics.m151744j(actionsAccessibilityNodeInfo, "actionsAccessibilityNodeInfo");
        this.originalDelegate = accessibilityDelegateCompat;
        this.initializeAccessibilityNodeInfo = initializeAccessibilityNodeInfo;
        this.actionsAccessibilityNodeInfo = actionsAccessibilityNodeInfo;
    }

    public /* synthetic */ AccessibilityDelegateWrapper(AccessibilityDelegateCompat accessibilityDelegateCompat, Function2 function2, Function2 function3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(accessibilityDelegateCompat, (i3 & 2) != 0 ? new Function2<View, AccessibilityNodeInfoCompat, Unit>() { // from class: com.yandex.div.core.view2.AccessibilityDelegateWrapper.1
            /* JADX INFO: renamed from: b */
            public final void m120915b(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m120915b((View) obj, (AccessibilityNodeInfoCompat) obj2);
                return Unit.f175455a;
            }
        } : function2, (i3 & 4) != 0 ? new Function2<View, AccessibilityNodeInfoCompat, Unit>() { // from class: com.yandex.div.core.view2.AccessibilityDelegateWrapper.2
            /* JADX INFO: renamed from: b */
            public final void m120916b(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m120916b((View) obj, (AccessibilityNodeInfoCompat) obj2);
                return Unit.f175455a;
            }
        } : function3);
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    /* JADX INFO: renamed from: a */
    public boolean mo27689a(View host, AccessibilityEvent event) {
        AccessibilityDelegateCompat accessibilityDelegateCompat = this.originalDelegate;
        return accessibilityDelegateCompat != null ? accessibilityDelegateCompat.mo27689a(host, event) : super.mo27689a(host, event);
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    /* JADX INFO: renamed from: b */
    public AccessibilityNodeProviderCompat mo21005b(View host) {
        AccessibilityNodeProviderCompat accessibilityNodeProviderCompatMo21005b;
        AccessibilityDelegateCompat accessibilityDelegateCompat = this.originalDelegate;
        return (accessibilityDelegateCompat == null || (accessibilityNodeProviderCompatMo21005b = accessibilityDelegateCompat.mo21005b(host)) == null) ? super.mo21005b(host) : accessibilityNodeProviderCompatMo21005b;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    /* JADX INFO: renamed from: f */
    public void mo27691f(View host, AccessibilityEvent event) {
        Unit unit;
        AccessibilityDelegateCompat accessibilityDelegateCompat = this.originalDelegate;
        if (accessibilityDelegateCompat != null) {
            accessibilityDelegateCompat.mo27691f(host, event);
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            super.mo27691f(host, event);
        }
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    /* JADX INFO: renamed from: g */
    public void mo20895g(View host, AccessibilityNodeInfoCompat info) {
        Unit unit;
        AccessibilityDelegateCompat accessibilityDelegateCompat = this.originalDelegate;
        if (accessibilityDelegateCompat != null) {
            accessibilityDelegateCompat.mo20895g(host, info);
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            super.mo20895g(host, info);
        }
        this.initializeAccessibilityNodeInfo.invoke(host, info);
        this.actionsAccessibilityNodeInfo.invoke(host, info);
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    /* JADX INFO: renamed from: h */
    public void mo27692h(View host, AccessibilityEvent event) {
        Unit unit;
        AccessibilityDelegateCompat accessibilityDelegateCompat = this.originalDelegate;
        if (accessibilityDelegateCompat != null) {
            accessibilityDelegateCompat.mo27692h(host, event);
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            super.mo27692h(host, event);
        }
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    /* JADX INFO: renamed from: i */
    public boolean mo27693i(ViewGroup host, View child, AccessibilityEvent event) {
        AccessibilityDelegateCompat accessibilityDelegateCompat = this.originalDelegate;
        return accessibilityDelegateCompat != null ? accessibilityDelegateCompat.mo27693i(host, child, event) : super.mo27693i(host, child, event);
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    /* JADX INFO: renamed from: j */
    public boolean mo27694j(View host, int action, Bundle args) {
        AccessibilityDelegateCompat accessibilityDelegateCompat = this.originalDelegate;
        return accessibilityDelegateCompat != null ? accessibilityDelegateCompat.mo27694j(host, action, args) : super.mo27694j(host, action, args);
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    /* JADX INFO: renamed from: l */
    public void mo27695l(View host, int eventType) {
        Unit unit;
        AccessibilityDelegateCompat accessibilityDelegateCompat = this.originalDelegate;
        if (accessibilityDelegateCompat != null) {
            accessibilityDelegateCompat.mo27695l(host, eventType);
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            super.mo27695l(host, eventType);
        }
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    /* JADX INFO: renamed from: m */
    public void mo27696m(View host, AccessibilityEvent event) {
        Unit unit;
        AccessibilityDelegateCompat accessibilityDelegateCompat = this.originalDelegate;
        if (accessibilityDelegateCompat != null) {
            accessibilityDelegateCompat.mo27696m(host, event);
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            super.mo27696m(host, event);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m120913n(Function2 function2) {
        Intrinsics.m151744j(function2, "<set-?>");
        this.actionsAccessibilityNodeInfo = function2;
    }

    /* JADX INFO: renamed from: o */
    public final void m120914o(Function2 function2) {
        Intrinsics.m151744j(function2, "<set-?>");
        this.initializeAccessibilityNodeInfo = function2;
    }
}
