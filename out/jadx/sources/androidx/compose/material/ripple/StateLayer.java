package androidx.compose.material.ripple;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.foundation.interaction.DragInteraction;
import androidx.compose.foundation.interaction.FocusInteraction;
import androidx.compose.foundation.interaction.HoverInteraction;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.ClipOp;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.drawscope.DrawContext;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import com.google.android.gms.drive.MetadataChangeSet;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0015\u001a\u00020\r*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001cR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006%"}, m150671d2 = {"Landroidx/compose/material/ripple/StateLayer;", "", "", "bounded", "Lkotlin/Function0;", "Landroidx/compose/material/ripple/RippleAlpha;", "rippleAlpha", "<init>", "(ZLkotlin/jvm/functions/Function0;)V", "Landroidx/compose/foundation/interaction/Interaction;", "interaction", "Lkotlinx/coroutines/CoroutineScope;", "scope", "", "c", "(Landroidx/compose/foundation/interaction/Interaction;Lkotlinx/coroutines/CoroutineScope;)V", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", "radius", "Landroidx/compose/ui/graphics/Color;", "color", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FJ)V", "a", "Z", "Lkotlin/jvm/functions/Function0;", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/animation/core/AnimationVector1D;", "Landroidx/compose/animation/core/Animatable;", "animatedAlpha", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/List;", "interactions", "e", "Landroidx/compose/foundation/interaction/Interaction;", "currentInteraction", "material-ripple_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class StateLayer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean bounded;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function0 rippleAlpha;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Animatable animatedAlpha = AnimatableKt.m3200b(0.0f, 0.0f, 2, null);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final List interactions = new ArrayList();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Interaction currentInteraction;

    public StateLayer(boolean z2, Function0 function0) {
        this.bounded = z2;
        this.rippleAlpha = function0;
    }

    /* JADX INFO: renamed from: b */
    public final void m10685b(DrawScope drawScope, float f3, long j3) {
        long j4;
        float fFloatValue = ((Number) this.animatedAlpha.m3192m()).floatValue();
        if (fFloatValue <= 0.0f) {
            return;
        }
        long jM17826l = Color.m17826l(j3, fFloatValue, 0.0f, 0.0f, 0.0f, 14, null);
        if (!this.bounded) {
            DrawScope.CC.m18464f(drawScope, jM17826l, f3, 0L, 0.0f, null, null, 0, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, null);
            return;
        }
        float fM17537i = Size.m17537i(drawScope.mo18415b());
        float fM17535g = Size.m17535g(drawScope.mo18415b());
        int iM17814b = ClipOp.INSTANCE.m17814b();
        DrawContext drawContext = drawScope.getDrawContext();
        long jMo18439b = drawContext.mo18439b();
        drawContext.mo18442e().mo17556e();
        try {
            drawContext.getTransform().mo18449a(0.0f, 0.0f, fM17537i, fM17535g, iM17814b);
            j4 = jMo18439b;
            try {
                DrawScope.CC.m18464f(drawScope, jM17826l, f3, 0L, 0.0f, null, null, 0, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, null);
                drawContext.mo18442e().mo17567p();
                drawContext.mo18443f(j4);
            } catch (Throwable th) {
                th = th;
                drawContext.mo18442e().mo17567p();
                drawContext.mo18443f(j4);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            j4 = jMo18439b;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m10686c(Interaction interaction, CoroutineScope scope) {
        float draggedAlpha;
        boolean z2 = interaction instanceof HoverInteraction.Enter;
        if (z2) {
            this.interactions.add(interaction);
        } else if (interaction instanceof HoverInteraction.Exit) {
            this.interactions.remove(((HoverInteraction.Exit) interaction).getEnter());
        } else if (interaction instanceof FocusInteraction.Focus) {
            this.interactions.add(interaction);
        } else if (interaction instanceof FocusInteraction.Unfocus) {
            this.interactions.remove(((FocusInteraction.Unfocus) interaction).getFocus());
        } else if (interaction instanceof DragInteraction.Start) {
            this.interactions.add(interaction);
        } else if (interaction instanceof DragInteraction.Stop) {
            this.interactions.remove(((DragInteraction.Stop) interaction).getStart());
        } else if (!(interaction instanceof DragInteraction.Cancel)) {
            return;
        } else {
            this.interactions.remove(((DragInteraction.Cancel) interaction).getStart());
        }
        Interaction interaction2 = (Interaction) CollectionsKt.m151095I0(this.interactions);
        if (Intrinsics.m151739e(this.currentInteraction, interaction2)) {
            return;
        }
        if (interaction2 != null) {
            RippleAlpha rippleAlpha = (RippleAlpha) this.rippleAlpha.invoke();
            if (z2) {
                draggedAlpha = rippleAlpha.getHoveredAlpha();
            } else if (interaction instanceof FocusInteraction.Focus) {
                draggedAlpha = rippleAlpha.getFocusedAlpha();
            } else {
                draggedAlpha = interaction instanceof DragInteraction.Start ? rippleAlpha.getDraggedAlpha() : 0.0f;
            }
            BuildersKt__Builders_commonKt.m158294d(scope, null, null, new StateLayer$handleInteraction$1(this, draggedAlpha, RippleKt.m10657d(interaction2), null), 3, null);
        } else {
            BuildersKt__Builders_commonKt.m158294d(scope, null, null, new StateLayer$handleInteraction$2(this, RippleKt.m10658e(this.currentInteraction), null), 3, null);
        }
        this.currentInteraction = interaction2;
    }
}
