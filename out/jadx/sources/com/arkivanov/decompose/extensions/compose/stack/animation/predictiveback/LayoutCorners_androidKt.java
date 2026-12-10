package com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback;

import android.content.Context;
import android.os.Build;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.layout.LayoutCoordinatesKt;
import androidx.compose.p005ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a2\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u001d\u0010\u0004\u001a\u0019\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00000\u0001¢\u0006\u0002\b\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a)\u0010\u0012\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a$\u0010\u0019\u001a\u00020\u00182\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001f\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006 ²\u0006\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\n@\nX\u008a\u008e\u0002"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "Lkotlin/Function2;", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/LayoutCorners;", "Lkotlin/ExtensionFunctionType;", "block", "h", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/Modifier;", "Landroid/content/Context;", "Landroidx/compose/ui/unit/Density;", "density", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/ScreenInfo;", "g", "(Landroid/content/Context;Landroidx/compose/ui/unit/Density;)Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/ScreenInfo;", "screenInfo", "Landroidx/compose/ui/geometry/Rect;", "positionOnScreen", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "f", "(Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/ScreenInfo;Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/unit/LayoutDirection;)Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/LayoutCorners;", "Landroidx/compose/ui/unit/Dp;", "radius", "", "isFixed", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/LayoutCorner;", "e", "(Landroidx/compose/ui/unit/Dp;Z)Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/LayoutCorner;", "Landroid/view/View;", "rootView", "boundsInRoot", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/view/View;Landroidx/compose/ui/geometry/Rect;)Landroidx/compose/ui/geometry/Rect;", "extensions-compose_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class LayoutCorners_androidKt {

    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f61412a;

        static {
            int[] iArr = new int[LayoutDirection.values().length];
            try {
                iArr[LayoutDirection.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LayoutDirection.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f61412a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Rect m54805d(View view, Rect rect) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        float f3 = iArr[0];
        float f4 = iArr[1];
        return new Rect(rect.m17496o() + f3, rect.m17499r() + f4, f3 + rect.m17497p(), f4 + rect.m17490i());
    }

    /* JADX INFO: renamed from: e */
    private static final LayoutCorner m54806e(C1840Dp c1840Dp, boolean z2) {
        return c1840Dp == null ? new LayoutCorner(0.0f, false, 3, null) : new LayoutCorner(c1840Dp.getValue(), z2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final LayoutCorners m54807f(ScreenInfo screenInfo, Rect rect, LayoutDirection layoutDirection) {
        if (rect == null) {
            return new LayoutCorners(null, null, null, null, 15, null);
        }
        CornerRadii cornerRadii = screenInfo.getCornerRadii();
        int width = screenInfo.getWidth();
        int height = screenInfo.getHeight();
        float f3 = rect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String();
        float top = rect.getTop();
        float f4 = rect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String();
        float bottom = rect.getBottom();
        boolean z2 = false;
        LayoutCorner layoutCornerM54806e = m54806e(cornerRadii.getTopLeft(), f3 <= 0.0f && top <= 0.0f);
        float f5 = width;
        LayoutCorner layoutCornerM54806e2 = m54806e(cornerRadii.getTopRight(), f4 >= f5 && top <= 0.0f);
        LayoutCorner layoutCornerM54806e3 = m54806e(cornerRadii.getBottomRight(), f4 >= f5 && bottom >= ((float) height));
        C1840Dp bottomLeft = cornerRadii.getBottomLeft();
        if (f3 <= 0.0f && bottom >= height) {
            z2 = true;
        }
        LayoutCorner layoutCornerM54806e4 = m54806e(bottomLeft, z2);
        int i3 = WhenMappings.f61412a[layoutDirection.ordinal()];
        if (i3 == 1) {
            return new LayoutCorners(layoutCornerM54806e, layoutCornerM54806e2, layoutCornerM54806e3, layoutCornerM54806e4);
        }
        if (i3 == 2) {
            return new LayoutCorners(layoutCornerM54806e2, layoutCornerM54806e, layoutCornerM54806e4, layoutCornerM54806e3);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final ScreenInfo m54808g(Context context, Density density) {
        WindowManager windowManager;
        WindowMetrics maximumWindowMetrics;
        if (Build.VERSION.SDK_INT < 31 || (windowManager = (WindowManager) context.getSystemService(WindowManager.class)) == null || (maximumWindowMetrics = windowManager.getMaximumWindowMetrics()) == null) {
            return null;
        }
        WindowInsets windowInsets = maximumWindowMetrics.getWindowInsets();
        Intrinsics.m151743i(windowInsets, "getWindowInsets(...)");
        RoundedCorner roundedCorner = windowInsets.getRoundedCorner(0);
        C1840Dp c1840DpM23551d = roundedCorner != null ? C1840Dp.m23551d(density.mo4394w(roundedCorner.getRadius())) : null;
        RoundedCorner roundedCorner2 = windowInsets.getRoundedCorner(1);
        C1840Dp c1840DpM23551d2 = roundedCorner2 != null ? C1840Dp.m23551d(density.mo4394w(roundedCorner2.getRadius())) : null;
        RoundedCorner roundedCorner3 = windowInsets.getRoundedCorner(2);
        C1840Dp c1840DpM23551d3 = roundedCorner3 != null ? C1840Dp.m23551d(density.mo4394w(roundedCorner3.getRadius())) : null;
        RoundedCorner roundedCorner4 = windowInsets.getRoundedCorner(3);
        return new ScreenInfo(new CornerRadii(c1840DpM23551d, c1840DpM23551d2, c1840DpM23551d3, roundedCorner4 != null ? C1840Dp.m23551d(density.mo4394w(roundedCorner4.getRadius())) : null, null), maximumWindowMetrics.getBounds().width(), maximumWindowMetrics.getBounds().height());
    }

    /* JADX INFO: renamed from: h */
    public static final Modifier m54809h(Modifier modifier, final Function2 block) {
        Intrinsics.m151744j(modifier, "<this>");
        Intrinsics.m151744j(block, "block");
        return ComposedModifierKt.m16932c(modifier, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.LayoutCorners_androidKt$withLayoutCorners$1
            {
                super(3);
            }

            /* JADX INFO: renamed from: f */
            private static final Rect m54811f(MutableState mutableState) {
                return (Rect) mutableState.getValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: g */
            public static final void m54812g(MutableState mutableState, Rect rect) {
                mutableState.setValue(rect);
            }

            /* JADX INFO: renamed from: c */
            public final Modifier m54813c(Modifier composed, Composer composer, int i3) {
                Modifier modifier2;
                Intrinsics.m151744j(composed, "$this$composed");
                composer.mo14908K(400376964);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(400376964, i3, -1, "com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.withLayoutCorners.<anonymous> (LayoutCorners.android.kt:26)");
                }
                Context context = (Context) composer.mo14900C(AndroidCompositionLocals_androidKt.m21076g());
                Density density = (Density) composer.mo14900C(CompositionLocalsKt.m21159e());
                composer.mo14908K(397425317);
                boolean zMo14935p = composer.mo14935p(context);
                Object objMo14909L = composer.mo14909L();
                if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = LayoutCorners_androidKt.m54808g(context, density);
                    composer.mo14902E(objMo14909L);
                }
                ScreenInfo screenInfo = (ScreenInfo) objMo14909L;
                composer.mo14919V();
                if (screenInfo != null) {
                    final View view = (View) composer.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
                    LayoutDirection layoutDirection = (LayoutDirection) composer.mo14900C(CompositionLocalsKt.m21165k());
                    composer.mo14908K(397425549);
                    Object objMo14909L2 = composer.mo14909L();
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composer.mo14902E(objMo14909L2);
                    }
                    final MutableState mutableState = (MutableState) objMo14909L2;
                    composer.mo14919V();
                    modifier2 = (Modifier) block.invoke(OnGloballyPositionedModifierKt.m19765a(composed, new Function1<LayoutCoordinates, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.LayoutCorners_androidKt$withLayoutCorners$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m54814b(LayoutCoordinates coords) {
                            Intrinsics.m151744j(coords, "coords");
                            LayoutCorners_androidKt$withLayoutCorners$1.m54812g(mutableState, LayoutCorners_androidKt.m54805d(view, LayoutCoordinatesKt.m19657b(coords)));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m54814b((LayoutCoordinates) obj);
                            return Unit.f175455a;
                        }
                    }), LayoutCorners_androidKt.m54807f(screenInfo, m54811f(mutableState), layoutDirection));
                } else {
                    modifier2 = (Modifier) block.invoke(composed, new LayoutCorners(null, null, null, null, 15, null));
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composer.mo14919V();
                return modifier2;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m54813c((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
            }
        }, 1, null);
    }
}
