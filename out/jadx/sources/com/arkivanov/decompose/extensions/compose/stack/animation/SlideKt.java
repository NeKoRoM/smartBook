package com.arkivanov.decompose.extensions.compose.stack.animation;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.LayoutModifierKt;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.unit.Constraints;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "", "factor", "c", "(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "extensions-compose_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class SlideKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Modifier m54737c(Modifier modifier, final float f3) {
        return LayoutModifierKt.m19681a(modifier, new Function3<MeasureScope, Measurable, Constraints, MeasureResult>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.SlideKt$offsetXFactor$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX INFO: renamed from: b */
            public final MeasureResult m54739b(MeasureScope layout, Measurable measurable, long j3) {
                Intrinsics.m151744j(layout, "$this$layout");
                Intrinsics.m151744j(measurable, "measurable");
                final Placeable placeableMo19637f0 = measurable.mo19637f0(j3);
                int width = placeableMo19637f0.getWidth();
                int height = placeableMo19637f0.getHeight();
                final float f4 = f3;
                return AbstractC1627e.m19872b(layout, width, height, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.SlideKt$offsetXFactor$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m54740b(Placeable.PlacementScope layout2) {
                        Intrinsics.m151744j(layout2, "$this$layout");
                        Placeable placeable = placeableMo19637f0;
                        Placeable.PlacementScope.m19800m(layout2, placeable, (int) (placeable.getWidth() * f4), 0, 0.0f, 4, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m54740b((Placeable.PlacementScope) obj);
                        return Unit.f175455a;
                    }
                }, 4, null);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m54739b((MeasureScope) obj, (Measurable) obj2, ((Constraints) obj3).getValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Modifier m54738d(Modifier modifier, final float f3) {
        return LayoutModifierKt.m19681a(modifier, new Function3<MeasureScope, Measurable, Constraints, MeasureResult>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.SlideKt$offsetYFactor$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX INFO: renamed from: b */
            public final MeasureResult m54741b(MeasureScope layout, Measurable measurable, long j3) {
                Intrinsics.m151744j(layout, "$this$layout");
                Intrinsics.m151744j(measurable, "measurable");
                final Placeable placeableMo19637f0 = measurable.mo19637f0(j3);
                int width = placeableMo19637f0.getWidth();
                int height = placeableMo19637f0.getHeight();
                final float f4 = f3;
                return AbstractC1627e.m19872b(layout, width, height, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.SlideKt$offsetYFactor$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m54742b(Placeable.PlacementScope layout2) {
                        Intrinsics.m151744j(layout2, "$this$layout");
                        Placeable placeable = placeableMo19637f0;
                        Placeable.PlacementScope.m19800m(layout2, placeable, 0, (int) (placeable.getHeight() * f4), 0.0f, 4, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m54742b((Placeable.PlacementScope) obj);
                        return Unit.f175455a;
                    }
                }, 4, null);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m54741b((MeasureScope) obj, (Measurable) obj2, ((Constraints) obj3).getValue());
            }
        });
    }
}
