package com.kursx.smartbook.shared;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u00062\b\b\u0003\u0010\b\u001a\u00020\u00062\b\b\u0003\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010Jm\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u00112\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u00112\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u00112\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u0011¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u001e\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\"\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR'\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\u00060#j\b\u0012\u0004\u0012\u00020\u0006`$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006*"}, m150671d2 = {"Lcom/kursx/smartbook/shared/SoftKeysPanel;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "bottomShadowId", "topShadowId", "rightShadowId", "", "l", "(Landroid/app/Activity;III)V", "Landroid/view/View;", "rootView", "m", "(Landroid/app/Activity;Landroid/view/View;)V", "Lkotlin/Function1;", "bottomChanged", "topChanged", "rightChanged", "leftChanged", C13832nb.f102296q, "(Landroid/app/Activity;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Integer;", CampaignEx.JSON_KEY_AD_K, "()Ljava/lang/Integer;", "setStatusBarHeight", "(Ljava/lang/Integer;)V", "statusBarHeight", "c", "getNavigationBarHeight", "setNavigationBarHeight", "navigationBarHeight", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/HashSet;", "getNavigationBarHeights", "()Ljava/util/HashSet;", "navigationBarHeights", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SoftKeysPanel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static Integer statusBarHeight;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static Integer navigationBarHeight;

    /* JADX INFO: renamed from: a */
    public static final SoftKeysPanel f117961a = new SoftKeysPanel();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final HashSet navigationBarHeights = new HashSet();

    private SoftKeysPanel() {
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m108463o(SoftKeysPanel softKeysPanel, Activity activity, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            i3 = 0;
        }
        if ((i6 & 4) != 0) {
            i4 = 0;
        }
        if ((i6 & 8) != 0) {
            i5 = 0;
        }
        softKeysPanel.m108476l(activity, i3, i4, i5);
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m108464p(SoftKeysPanel softKeysPanel, Activity activity, Function1 function1, Function1 function2, Function1 function3, Function1 function4, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            function1 = new Function1() { // from class: com.kursx.smartbook.shared.o0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return SoftKeysPanel.m108470v(((Integer) obj2).intValue());
                }
            };
        }
        Function1 function5 = function1;
        if ((i3 & 4) != 0) {
            function2 = new Function1() { // from class: com.kursx.smartbook.shared.p0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return SoftKeysPanel.m108471w(((Integer) obj2).intValue());
                }
            };
        }
        Function1 function6 = function2;
        if ((i3 & 8) != 0) {
            function3 = new Function1() { // from class: com.kursx.smartbook.shared.q0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return SoftKeysPanel.m108472x(((Integer) obj2).intValue());
                }
            };
        }
        Function1 function7 = function3;
        if ((i3 & 16) != 0) {
            function4 = new Function1() { // from class: com.kursx.smartbook.shared.r0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return SoftKeysPanel.m108473y(((Integer) obj2).intValue());
                }
            };
        }
        softKeysPanel.m108478n(activity, function5, function6, function7, function4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final Unit m108465q(Activity activity, int i3, int i4) {
        ViewGroup.LayoutParams layoutParams;
        View viewFindViewById = activity.findViewById(i3);
        if (viewFindViewById != null && (layoutParams = viewFindViewById.getLayoutParams()) != null) {
            layoutParams.height = i4;
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final Unit m108466r(Activity activity, int i3, int i4) {
        ViewGroup.LayoutParams layoutParams;
        View viewFindViewById = activity.findViewById(i3);
        if (viewFindViewById != null && (layoutParams = viewFindViewById.getLayoutParams()) != null) {
            layoutParams.height = i4;
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final Unit m108467s(Activity activity, int i3, int i4) {
        ViewGroup.LayoutParams layoutParams;
        View viewFindViewById = activity.findViewById(i3);
        if (viewFindViewById != null && (layoutParams = viewFindViewById.getLayoutParams()) != null) {
            layoutParams.width = i4;
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final Unit m108468t(View view, int i3) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i3);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final Unit m108469u(View view, int i3) {
        view.setPadding(view.getPaddingLeft(), i3, view.getPaddingRight(), view.getPaddingBottom());
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final Unit m108470v(int i3) {
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final Unit m108471w(int i3) {
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final Unit m108472x(int i3) {
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final Unit m108473y(int i3) {
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static final WindowInsetsCompat m108474z(Function1 function1, Activity activity, Function1 function2, Function1 function3, Function1 function4, View view, WindowInsetsCompat insets) {
        Intrinsics.m151744j(view, "<unused var>");
        Intrinsics.m151744j(insets, "insets");
        int i3 = insets.m28190f(WindowInsetsCompat.Type.m28255g()).f35485b;
        if (i3 > 0) {
            statusBarHeight = Integer.valueOf(i3);
            function1.invoke(Integer.valueOf(i3));
            SystemWindowInsets.f117999a.m108517d(i3);
        }
        Insets insetsM28190f = insets.m28190f(WindowInsetsCompat.Type.m28254f());
        Intrinsics.m151743i(insetsM28190f, "getInsets(...)");
        HashSet hashSet = navigationBarHeights;
        hashSet.add(Integer.valueOf(insetsM28190f.f35487d));
        int iMin = Math.min(((Number) CollectionsKt.m151099M0(hashSet)).intValue(), activity.getResources().getDimensionPixelSize(com.kursx.smartbook.res.R.dimen.f114215a));
        function2.invoke(Integer.valueOf(iMin));
        navigationBarHeight = Integer.valueOf(iMin);
        SystemWindowInsets.f117999a.m108516c(iMin);
        int i4 = insetsM28190f.f35484a;
        if (i4 > 0) {
            function3.invoke(Integer.valueOf(i4));
        }
        int i5 = insetsM28190f.f35486c;
        if (i5 > 0) {
            function4.invoke(Integer.valueOf(i5));
        }
        return insets;
    }

    /* JADX INFO: renamed from: k */
    public final Integer m108475k() {
        return statusBarHeight;
    }

    /* JADX INFO: renamed from: l */
    public final void m108476l(final Activity activity, final int bottomShadowId, final int topShadowId, final int rightShadowId) {
        Intrinsics.m151744j(activity, "activity");
        m108464p(this, activity, new Function1() { // from class: com.kursx.smartbook.shared.i0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SoftKeysPanel.m108465q(activity, bottomShadowId, ((Integer) obj).intValue());
            }
        }, new Function1() { // from class: com.kursx.smartbook.shared.j0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SoftKeysPanel.m108466r(activity, topShadowId, ((Integer) obj).intValue());
            }
        }, new Function1() { // from class: com.kursx.smartbook.shared.k0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SoftKeysPanel.m108467s(activity, rightShadowId, ((Integer) obj).intValue());
            }
        }, null, 16, null);
    }

    /* JADX INFO: renamed from: m */
    public final void m108477m(Activity activity, final View rootView) {
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(rootView, "rootView");
        m108464p(this, activity, new Function1() { // from class: com.kursx.smartbook.shared.l0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SoftKeysPanel.m108468t(rootView, ((Integer) obj).intValue());
            }
        }, new Function1() { // from class: com.kursx.smartbook.shared.m0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SoftKeysPanel.m108469u(rootView, ((Integer) obj).intValue());
            }
        }, null, null, 24, null);
    }

    /* JADX INFO: renamed from: n */
    public final void m108478n(final Activity activity, final Function1 bottomChanged, final Function1 topChanged, final Function1 rightChanged, final Function1 leftChanged) {
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(bottomChanged, "bottomChanged");
        Intrinsics.m151744j(topChanged, "topChanged");
        Intrinsics.m151744j(rightChanged, "rightChanged");
        Intrinsics.m151744j(leftChanged, "leftChanged");
        if (Build.VERSION.SDK_INT < 30) {
            activity.getWindow().setFlags(512, 512);
        } else {
            activity.getWindow().setDecorFitsSystemWindows(false);
        }
        ViewCompat.m27887N0(activity.getWindow().getDecorView(), new OnApplyWindowInsetsListener() { // from class: com.kursx.smartbook.shared.n0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            /* JADX INFO: renamed from: a */
            public final WindowInsetsCompat mo721a(View view, WindowInsetsCompat windowInsetsCompat) {
                return SoftKeysPanel.m108474z(topChanged, activity, bottomChanged, leftChanged, rightChanged, view, windowInsetsCompat);
            }
        });
    }
}
