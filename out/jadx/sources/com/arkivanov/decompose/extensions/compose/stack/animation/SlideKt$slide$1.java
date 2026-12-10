package com.arkivanov.decompose.extensions.compose.stack.animation;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.p005ui.Modifier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u000b¢\u0006\u0004\b\t\u0010\n"}, m150671d2 = {"", "factor", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/Direction;", "<anonymous parameter 1>", "Lkotlin/Function1;", "Landroidx/compose/ui/Modifier;", "", "Landroidx/compose/runtime/Composable;", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(FLcom/arkivanov/decompose/extensions/compose/stack/animation/Direction;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V"}, m150672k = 3, m150673mv = {1, 9, 0})
final class SlideKt$slide$1 extends Lambda implements Function5<Float, Direction, Function3<? super Modifier, ? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Orientation f61335g;

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f61336a;

        static {
            int[] iArr = new int[Orientation.values().length];
            try {
                iArr[Orientation.Horizontal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Orientation.Vertical.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f61336a = iArr;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m54743b(float f3, Direction anonymous$parameter$1$, Function3 content, Composer composer, int i3) {
        int i4;
        Modifier modifierM54737c;
        Intrinsics.m151744j(anonymous$parameter$1$, "$anonymous$parameter$1$");
        Intrinsics.m151744j(content, "content");
        if ((i3 & 14) == 0) {
            i4 = (composer.mo14939t(f3) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 896) == 0) {
            i4 |= composer.mo14911N(content) ? 256 : 128;
        }
        if ((i4 & 5771) == 1154 && composer.mo14921b()) {
            composer.mo14930k();
            return;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(2131750559, i4, -1, "com.arkivanov.decompose.extensions.compose.stack.animation.slide.<anonymous> (Slide.kt:16)");
        }
        int i5 = WhenMappings.f61336a[this.f61335g.ordinal()];
        if (i5 == 1) {
            modifierM54737c = SlideKt.m54737c(Modifier.INSTANCE, f3);
        } else {
            if (i5 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            modifierM54737c = SlideKt.m54738d(Modifier.INSTANCE, f3);
        }
        content.invoke(modifierM54737c, composer, Integer.valueOf((i4 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    @Override // kotlin.jvm.functions.Function5
    /* JADX INFO: renamed from: w */
    public /* bridge */ /* synthetic */ Object mo15299w(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        m54743b(((Number) obj).floatValue(), (Direction) obj2, (Function3) obj3, (Composer) obj4, ((Number) obj5).intValue());
        return Unit.f175455a;
    }
}
