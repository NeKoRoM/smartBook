package androidx.compose.foundation;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.semantics.ProgressBarRangeInfo;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u001a5\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "", "value", "Lkotlin/ranges/ClosedFloatingPointRange;", "valueRange", "", "steps", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier;FLkotlin/ranges/ClosedFloatingPointRange;I)Landroidx/compose/ui/Modifier;", "a", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ProgressSemanticsKt {
    /* JADX INFO: renamed from: a */
    public static final Modifier m4197a(Modifier modifier) {
        return SemanticsModifierKt.m21747c(modifier, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ProgressSemanticsKt$progressSemantics$2
            /* JADX INFO: renamed from: b */
            public final void m4201b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                SemanticsPropertiesKt.m21897l0(semanticsPropertyReceiver, ProgressBarRangeInfo.INSTANCE.m21679a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m4201b((SemanticsPropertyReceiver) obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static final Modifier m4198b(Modifier modifier, final float f3, final ClosedFloatingPointRange closedFloatingPointRange, final int i3) {
        return SemanticsModifierKt.m21747c(modifier, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ProgressSemanticsKt$progressSemantics$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m4200b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                SemanticsPropertiesKt.m21897l0(semanticsPropertyReceiver, new ProgressBarRangeInfo(((Number) RangesKt.m151916q(Float.valueOf(f3), closedFloatingPointRange)).floatValue(), closedFloatingPointRange, i3));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m4200b((SemanticsPropertyReceiver) obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Modifier m4199c(Modifier modifier, float f3, ClosedFloatingPointRange closedFloatingPointRange, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            closedFloatingPointRange = RangesKt.m151901b(0.0f, 1.0f);
        }
        if ((i4 & 4) != 0) {
            i3 = 0;
        }
        return m4198b(modifier, f3, closedFloatingPointRange, i3);
    }
}
