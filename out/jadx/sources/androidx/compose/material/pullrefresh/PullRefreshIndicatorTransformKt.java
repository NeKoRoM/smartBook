package androidx.compose.material.pullrefresh;

import androidx.compose.animation.core.EasingKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.DrawModifierKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.ClipOp;
import androidx.compose.p005ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.p005ui.graphics.GraphicsLayerScope;
import androidx.compose.p005ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawContext;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/material/pullrefresh/PullRefreshState;", "state", "", "scale", "a", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material/pullrefresh/PullRefreshState;Z)Landroidx/compose/ui/Modifier;", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class PullRefreshIndicatorTransformKt {
    /* JADX INFO: renamed from: a */
    public static final Modifier m10565a(Modifier modifier, final PullRefreshState pullRefreshState, final boolean z2) {
        return GraphicsLayerModifierKt.m17909a(DrawModifierKt.m17140d(modifier, new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorTransformKt$pullRefreshIndicatorTransform$1
            /* JADX INFO: renamed from: b */
            public final void m10566b(ContentDrawScope contentDrawScope) {
                int iM17814b = ClipOp.INSTANCE.m17814b();
                DrawContext drawContext = contentDrawScope.getDrawContext();
                long jMo18439b = drawContext.mo18439b();
                drawContext.mo18442e().mo17556e();
                try {
                    drawContext.getTransform().mo18449a(-3.4028235E38f, 0.0f, Float.MAX_VALUE, Float.MAX_VALUE, iM17814b);
                    contentDrawScope.mo18457J0();
                } finally {
                    drawContext.mo18442e().mo17567p();
                    drawContext.mo18443f(jMo18439b);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m10566b((ContentDrawScope) obj);
                return Unit.f175455a;
            }
        }), new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorTransformKt$pullRefreshIndicatorTransform$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m10567b(GraphicsLayerScope graphicsLayerScope) {
                graphicsLayerScope.mo17925d(pullRefreshState.m10589i() - Size.m17535g(graphicsLayerScope.mo17923b()));
                if (!z2 || pullRefreshState.m10591k()) {
                    return;
                }
                float fMo3339a = EasingKt.m3364f().mo3339a(pullRefreshState.m10589i() / pullRefreshState.m10592l());
                if (fMo3339a < 0.0f) {
                    fMo3339a = 0.0f;
                }
                if (fMo3339a > 1.0f) {
                    fMo3339a = 1.0f;
                }
                graphicsLayerScope.mo17931i(fMo3339a);
                graphicsLayerScope.mo17933k(fMo3339a);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m10567b((GraphicsLayerScope) obj);
                return Unit.f175455a;
            }
        });
    }
}
