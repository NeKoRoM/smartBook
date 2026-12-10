package androidx.compose.runtime;

import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0002\b\u0003\"\u0004\b\u0000\u0010\u00002\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0002\b\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"P", "Lkotlin/Function1;", "", "Landroidx/compose/runtime/Composable;", "content", "a", "(Lkotlin/jvm/functions/Function3;)Lkotlin/jvm/functions/Function3;", "runtime_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class MovableContentKt {
    /* JADX INFO: renamed from: a */
    public static final Function3 m15294a(Function3 function3) {
        final MovableContent movableContent = new MovableContent(function3);
        return ComposableLambdaKt.m16514c(-434707029, true, new Function3<Object, Composer, Integer, Unit>() { // from class: androidx.compose.runtime.MovableContentKt$movableContentOf$2
            {
                super(3);
            }

            /* JADX INFO: renamed from: b */
            public final void m15296b(Object obj, Composer composer, int i3) {
                if ((i3 & 6) == 0) {
                    i3 |= (i3 & 8) == 0 ? composer.mo14935p(obj) : composer.mo14911N(obj) ? 4 : 2;
                }
                if ((i3 & 19) == 18 && composer.mo14921b()) {
                    composer.mo14930k();
                    return;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-434707029, i3, -1, "androidx.compose.runtime.movableContentOf.<anonymous> (MovableContent.kt:64)");
                }
                composer.mo14904G(movableContent, obj);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                m15296b(obj, (Composer) obj2, ((Number) obj3).intValue());
                return Unit.f175455a;
            }
        });
    }
}
