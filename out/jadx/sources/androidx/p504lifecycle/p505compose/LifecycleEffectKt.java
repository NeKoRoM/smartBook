package androidx.p504lifecycle.p505compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.core.app.NotificationCompat;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleOwner;
import com.json.C13832nb;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.SpreadBuilder;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p420ws.WebSocketProtocol;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a/\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a<\u0010\u0010\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aF\u0010\u0013\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aP\u0010\u0016\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001aJ\u0010\u001a\u001a\u00020\u00052\u0016\u0010\u0019\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\t0\u0018\"\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a2\u0010\u001c\u001a\u00020\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a8\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\f2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a<\u0010#\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u000b¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b#\u0010\u0011\u001aF\u0010$\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u000b¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b$\u0010\u0014\u001aP\u0010%\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u000b¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b%\u0010\u0017\u001aJ\u0010&\u001a\u00020\u00052\u0016\u0010\u0019\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\t0\u0018\"\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u000b¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b&\u0010\u001b\u001a2\u0010'\u001a\u00020\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u000b¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b'\u0010\u001d\u001a8\u0010(\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020!2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u000b¢\u0006\u0002\b\u000eH\u0003¢\u0006\u0004\b(\u0010)¨\u0006+²\u0006\u0012\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\nX\u008a\u0084\u0002"}, m150671d2 = {"Landroidx/lifecycle/Lifecycle$Event;", NotificationCompat.CATEGORY_EVENT, "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function0;", "", "onEvent", "a", "(Landroidx/lifecycle/Lifecycle$Event;Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "", "key1", "Lkotlin/Function1;", "Landroidx/lifecycle/compose/LifecycleStartStopEffectScope;", "Landroidx/lifecycle/compose/LifecycleStopOrDisposeEffectResult;", "Lkotlin/ExtensionFunctionType;", "effects", "j", "(Ljava/lang/Object;Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "key2", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "key3", "l", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "", "keys", "m", "([Ljava/lang/Object;Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "i", "(Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "scope", C13832nb.f102296q, "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/compose/LifecycleStartStopEffectScope;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Landroidx/lifecycle/compose/LifecycleResumePauseEffectScope;", "Landroidx/lifecycle/compose/LifecyclePauseOrDisposeEffectResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "f", "g", "c", "h", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/compose/LifecycleResumePauseEffectScope;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "currentOnEvent", "lifecycle-runtime-compose_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LifecycleEffectKt {
    /* JADX INFO: renamed from: a */
    public static final void m31506a(final Lifecycle.Event event, LifecycleOwner lifecycleOwner, final Function0 function0, Composer composer, final int i3, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(-709389590);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(event) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= ((i4 & 2) == 0 && composerMo14944y.mo14911N(lifecycleOwner)) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(function0) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0 && !composerMo14944y.mo14931l()) {
                composerMo14944y.mo14930k();
                if ((i4 & 2) != 0) {
                    i5 &= -113;
                }
            } else if ((i4 & 2) != 0) {
                lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                i5 &= -113;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-709389590, i5, -1, "androidx.lifecycle.compose.LifecycleEventEffect (LifecycleEffect.kt:57)");
            }
            if (event == Lifecycle.Event.ON_DESTROY) {
                throw new IllegalArgumentException("LifecycleEventEffect cannot be used to listen for Lifecycle.Event.ON_DESTROY, since Compose disposes of the composition before ON_DESTROY observers are invoked.");
            }
            State stateM15832o = SnapshotStateKt.m15832o(function0, composerMo14944y, (i5 >> 6) & 14);
            composerMo14944y.mo14908K(380955345);
            boolean zMo14935p = ((i5 & 14) == 4) | composerMo14944y.mo14935p(stateM15832o) | composerMo14944y.mo14911N(lifecycleOwner);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new LifecycleEffectKt$LifecycleEventEffect$1$1(lifecycleOwner, event, stateM15832o);
                composerMo14944y.mo14902E(objMo14909L);
            }
            composerMo14944y.mo14919V();
            EffectsKt.m15217b(lifecycleOwner, (Function1) objMo14909L, composerMo14944y, (i5 >> 3) & 14);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        final LifecycleOwner lifecycleOwner2 = lifecycleOwner;
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.lifecycle.compose.LifecycleEffectKt$LifecycleEventEffect$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m31526b(Composer composer2, int i6) {
                    LifecycleEffectKt.m31506a(event, lifecycleOwner2, function0, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m31526b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final Function0 m31507b(State state) {
        return (Function0) state.getValue();
    }

    /* JADX INFO: renamed from: c */
    public static final void m31508c(final LifecycleOwner lifecycleOwner, final Function1 function1, Composer composer, final int i3, final int i4) {
        Composer composerMo14944y = composer.mo14944y(-747476210);
        int i5 = i3 & 1;
        if (i5 == 0 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffect$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m31531b(Composer composer2, int i6) {
                        LifecycleEffectKt.m31508c(lifecycleOwner, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m31531b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
                return;
            }
            return;
        }
        composerMo14944y.mo14912O();
        if (i5 != 0 && !composerMo14944y.mo14931l()) {
            composerMo14944y.mo14930k();
            if ((i4 & 1) != 0) {
                i3 &= -15;
            }
        } else if ((i4 & 1) != 0) {
            i3 &= -15;
        }
        composerMo14944y.mo14903F();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-747476210, i3, -1, "androidx.lifecycle.compose.LifecycleResumeEffect (LifecycleEffect.kt:682)");
        }
        throw new IllegalStateException("LifecycleResumeEffect must provide one or more 'key' parameters that define the identity of the LifecycleResumeEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.");
    }

    /* JADX INFO: renamed from: d */
    public static final void m31509d(final Object obj, LifecycleOwner lifecycleOwner, final Function1 function1, Composer composer, final int i3, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(1220373486);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(obj) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= ((i4 & 2) == 0 && composerMo14944y.mo14911N(lifecycleOwner)) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(function1) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0 && !composerMo14944y.mo14931l()) {
                composerMo14944y.mo14930k();
                if ((i4 & 2) != 0) {
                    i5 &= -113;
                }
            } else if ((i4 & 2) != 0) {
                lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                i5 &= -113;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1220373486, i5, -1, "androidx.lifecycle.compose.LifecycleResumeEffect (LifecycleEffect.kt:467)");
            }
            composerMo14944y.mo14908K(1469999915);
            boolean zMo14935p = composerMo14944y.mo14935p(obj) | composerMo14944y.mo14935p(lifecycleOwner);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new LifecycleResumePauseEffectScope(lifecycleOwner.getLifecycle());
                composerMo14944y.mo14902E(objMo14909L);
            }
            composerMo14944y.mo14919V();
            m31513h(lifecycleOwner, (LifecycleResumePauseEffectScope) objMo14909L, function1, composerMo14944y, ((i5 >> 3) & 14) | (i5 & 896));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        final LifecycleOwner lifecycleOwner2 = lifecycleOwner;
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffect$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m31527b(Composer composer2, int i6) {
                    LifecycleEffectKt.m31509d(obj, lifecycleOwner2, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m31527b((Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m31510e(final Object obj, final Object obj2, LifecycleOwner lifecycleOwner, final Function1 function1, Composer composer, final int i3, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(752680142);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(obj) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(obj2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= ((i4 & 4) == 0 && composerMo14944y.mo14911N(lifecycleOwner)) ? 256 : 128;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= composerMo14944y.mo14911N(function1) ? C13781a.f101803n : 1024;
        }
        if ((i5 & 1171) == 1170 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0 && !composerMo14944y.mo14931l()) {
                composerMo14944y.mo14930k();
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                }
            } else if ((i4 & 4) != 0) {
                lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                i5 &= -897;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(752680142, i5, -1, "androidx.lifecycle.compose.LifecycleResumeEffect (LifecycleEffect.kt:530)");
            }
            composerMo14944y.mo14908K(1470098545);
            boolean zMo14935p = composerMo14944y.mo14935p(obj) | composerMo14944y.mo14935p(obj2) | composerMo14944y.mo14935p(lifecycleOwner);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new LifecycleResumePauseEffectScope(lifecycleOwner.getLifecycle());
                composerMo14944y.mo14902E(objMo14909L);
            }
            composerMo14944y.mo14919V();
            m31513h(lifecycleOwner, (LifecycleResumePauseEffectScope) objMo14909L, function1, composerMo14944y, ((i5 >> 6) & 14) | ((i5 >> 3) & 896));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        final LifecycleOwner lifecycleOwner2 = lifecycleOwner;
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffect$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m31528b(Composer composer2, int i6) {
                    LifecycleEffectKt.m31510e(obj, obj2, lifecycleOwner2, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4) {
                    m31528b((Composer) obj3, ((Number) obj4).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m31511f(final Object obj, final Object obj2, final Object obj3, LifecycleOwner lifecycleOwner, final Function1 function1, Composer composer, final int i3, final int i4) {
        int i5;
        LifecycleOwner lifecycleOwner2;
        Composer composerMo14944y = composer.mo14944y(-485941842);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(obj) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(obj2) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(obj3) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                lifecycleOwner2 = lifecycleOwner;
                int i6 = composerMo14944y.mo14911N(lifecycleOwner) ? C13781a.f101803n : 1024;
                i5 |= i6;
            } else {
                lifecycleOwner2 = lifecycleOwner;
            }
            i5 |= i6;
        } else {
            lifecycleOwner2 = lifecycleOwner;
        }
        if ((i4 & 16) != 0) {
            i5 |= 24576;
        } else if ((i3 & 24576) == 0) {
            i5 |= composerMo14944y.mo14911N(function1) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i5 & 9363) == 9362 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0 && !composerMo14944y.mo14931l()) {
                composerMo14944y.mo14930k();
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                }
            } else if ((i4 & 8) != 0) {
                lifecycleOwner2 = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                i5 &= -7169;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-485941842, i5, -1, "androidx.lifecycle.compose.LifecycleResumeEffect (LifecycleEffect.kt:595)");
            }
            composerMo14944y.mo14908K(1470200343);
            boolean zMo14935p = composerMo14944y.mo14935p(obj) | composerMo14944y.mo14935p(obj2) | composerMo14944y.mo14935p(obj3) | composerMo14944y.mo14935p(lifecycleOwner2);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new LifecycleResumePauseEffectScope(lifecycleOwner2.getLifecycle());
                composerMo14944y.mo14902E(objMo14909L);
            }
            composerMo14944y.mo14919V();
            m31513h(lifecycleOwner2, (LifecycleResumePauseEffectScope) objMo14909L, function1, composerMo14944y, ((i5 >> 9) & 14) | ((i5 >> 6) & 896));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final LifecycleOwner lifecycleOwner3 = lifecycleOwner2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffect$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m31529b(Composer composer2, int i7) {
                    LifecycleEffectKt.m31511f(obj, obj2, obj3, lifecycleOwner3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj4, Object obj5) {
                    m31529b((Composer) obj4, ((Number) obj5).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m31512g(final Object[] objArr, LifecycleOwner lifecycleOwner, final Function1 function1, Composer composer, final int i3, final int i4) {
        Composer composerMo14944y = composer.mo14944y(-781756895);
        int i5 = (i3 & 48) == 0 ? (((i4 & 2) == 0 && composerMo14944y.mo14911N(lifecycleOwner)) ? 32 : 16) | i3 : i3;
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(function1) ? 256 : 128;
        }
        composerMo14944y.mo14913P(1470289652, Integer.valueOf(objArr.length));
        for (Object obj : objArr) {
            i5 |= composerMo14944y.mo14911N(obj) ? 4 : 0;
        }
        composerMo14944y.mo14918U();
        if ((i5 & 14) == 0) {
            i5 |= 2;
        }
        if ((i5 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0 && !composerMo14944y.mo14931l()) {
                composerMo14944y.mo14930k();
                if ((i4 & 2) != 0) {
                    i5 &= -113;
                }
            } else if ((i4 & 2) != 0) {
                lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                i5 &= -113;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-781756895, i5, -1, "androidx.lifecycle.compose.LifecycleResumeEffect (LifecycleEffect.kt:656)");
            }
            SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.m151794b(objArr);
            spreadBuilder.m151793a(lifecycleOwner);
            Object[] objArrM151796d = spreadBuilder.m151796d(new Object[spreadBuilder.m151795c()]);
            composerMo14944y.mo14908K(-568225417);
            boolean zMo14935p = false;
            for (Object obj2 : objArrM151796d) {
                zMo14935p |= composerMo14944y.mo14935p(obj2);
            }
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new LifecycleResumePauseEffectScope(lifecycleOwner.getLifecycle());
                composerMo14944y.mo14902E(objMo14909L);
            }
            composerMo14944y.mo14919V();
            m31513h(lifecycleOwner, (LifecycleResumePauseEffectScope) objMo14909L, function1, composerMo14944y, (i5 & 896) | ((i5 >> 3) & 14));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        final LifecycleOwner lifecycleOwner2 = lifecycleOwner;
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffect$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m31530b(Composer composer2, int i6) {
                    Object[] objArr2 = objArr;
                    LifecycleEffectKt.m31512g(Arrays.copyOf(objArr2, objArr2.length), lifecycleOwner2, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4) {
                    m31530b((Composer) obj3, ((Number) obj4).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m31513h(final LifecycleOwner lifecycleOwner, final LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope, final Function1 function1, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(912823238);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14911N(lifecycleOwner) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14911N(lifecycleResumePauseEffectScope) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(function1) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(912823238, i4, -1, "androidx.lifecycle.compose.LifecycleResumeEffectImpl (LifecycleEffect.kt:689)");
            }
            composerMo14944y.mo14908K(657407937);
            boolean zMo14911N = composerMo14944y.mo14911N(lifecycleResumePauseEffectScope) | ((i4 & 896) == 256) | composerMo14944y.mo14911N(lifecycleOwner);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new LifecycleEffectKt$LifecycleResumeEffectImpl$1$1(lifecycleOwner, lifecycleResumePauseEffectScope, function1);
                composerMo14944y.mo14902E(objMo14909L);
            }
            composerMo14944y.mo14919V();
            EffectsKt.m15216a(lifecycleOwner, lifecycleResumePauseEffectScope, (Function1) objMo14909L, composerMo14944y, i4 & WebSocketProtocol.PAYLOAD_SHORT);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffectImpl$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m31535b(Composer composer2, int i5) {
                    LifecycleEffectKt.m31513h(lifecycleOwner, lifecycleResumePauseEffectScope, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m31535b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m31514i(final LifecycleOwner lifecycleOwner, final Function1 function1, Composer composer, final int i3, final int i4) {
        Composer composerMo14944y = composer.mo14944y(-50807951);
        int i5 = i3 & 1;
        if (i5 == 0 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.lifecycle.compose.LifecycleEffectKt$LifecycleStartEffect$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m31540b(Composer composer2, int i6) {
                        LifecycleEffectKt.m31514i(lifecycleOwner, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m31540b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
                return;
            }
            return;
        }
        composerMo14944y.mo14912O();
        if (i5 != 0 && !composerMo14944y.mo14931l()) {
            composerMo14944y.mo14930k();
            if ((i4 & 1) != 0) {
                i3 &= -15;
            }
        } else if ((i4 & 1) != 0) {
            i3 &= -15;
        }
        composerMo14944y.mo14903F();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-50807951, i3, -1, "androidx.lifecycle.compose.LifecycleStartEffect (LifecycleEffect.kt:350)");
        }
        throw new IllegalStateException("LifecycleStartEffect must provide one or more 'key' parameters that define the identity of the LifecycleStartEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.");
    }

    /* JADX INFO: renamed from: j */
    public static final void m31515j(final Object obj, LifecycleOwner lifecycleOwner, final Function1 function1, Composer composer, final int i3, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(-1408314671);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(obj) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= ((i4 & 2) == 0 && composerMo14944y.mo14911N(lifecycleOwner)) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(function1) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0 && !composerMo14944y.mo14931l()) {
                composerMo14944y.mo14930k();
                if ((i4 & 2) != 0) {
                    i5 &= -113;
                }
            } else if ((i4 & 2) != 0) {
                lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                i5 &= -113;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1408314671, i5, -1, "androidx.lifecycle.compose.LifecycleStartEffect (LifecycleEffect.kt:135)");
            }
            composerMo14944y.mo14908K(-1877970380);
            boolean zMo14935p = composerMo14944y.mo14935p(obj) | composerMo14944y.mo14935p(lifecycleOwner);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new LifecycleStartStopEffectScope(lifecycleOwner.getLifecycle());
                composerMo14944y.mo14902E(objMo14909L);
            }
            composerMo14944y.mo14919V();
            m31519n(lifecycleOwner, (LifecycleStartStopEffectScope) objMo14909L, function1, composerMo14944y, ((i5 >> 3) & 14) | (i5 & 896));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        final LifecycleOwner lifecycleOwner2 = lifecycleOwner;
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.lifecycle.compose.LifecycleEffectKt$LifecycleStartEffect$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m31536b(Composer composer2, int i6) {
                    LifecycleEffectKt.m31515j(obj, lifecycleOwner2, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m31536b((Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: k */
    public static final void m31516k(final Object obj, final Object obj2, LifecycleOwner lifecycleOwner, final Function1 function1, Composer composer, final int i3, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(696924721);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(obj) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(obj2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= ((i4 & 4) == 0 && composerMo14944y.mo14911N(lifecycleOwner)) ? 256 : 128;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= composerMo14944y.mo14911N(function1) ? C13781a.f101803n : 1024;
        }
        if ((i5 & 1171) == 1170 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0 && !composerMo14944y.mo14931l()) {
                composerMo14944y.mo14930k();
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                }
            } else if ((i4 & 4) != 0) {
                lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                i5 &= -897;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(696924721, i5, -1, "androidx.lifecycle.compose.LifecycleStartEffect (LifecycleEffect.kt:198)");
            }
            composerMo14944y.mo14908K(-1877873222);
            boolean zMo14935p = composerMo14944y.mo14935p(obj) | composerMo14944y.mo14935p(obj2) | composerMo14944y.mo14935p(lifecycleOwner);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new LifecycleStartStopEffectScope(lifecycleOwner.getLifecycle());
                composerMo14944y.mo14902E(objMo14909L);
            }
            composerMo14944y.mo14919V();
            m31519n(lifecycleOwner, (LifecycleStartStopEffectScope) objMo14909L, function1, composerMo14944y, ((i5 >> 6) & 14) | ((i5 >> 3) & 896));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        final LifecycleOwner lifecycleOwner2 = lifecycleOwner;
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.lifecycle.compose.LifecycleEffectKt$LifecycleStartEffect$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m31537b(Composer composer2, int i6) {
                    LifecycleEffectKt.m31516k(obj, obj2, lifecycleOwner2, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4) {
                    m31537b((Composer) obj3, ((Number) obj4).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: l */
    public static final void m31517l(final Object obj, final Object obj2, final Object obj3, LifecycleOwner lifecycleOwner, final Function1 function1, Composer composer, final int i3, final int i4) {
        int i5;
        LifecycleOwner lifecycleOwner2;
        Composer composerMo14944y = composer.mo14944y(574812561);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(obj) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(obj2) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(obj3) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                lifecycleOwner2 = lifecycleOwner;
                int i6 = composerMo14944y.mo14911N(lifecycleOwner) ? C13781a.f101803n : 1024;
                i5 |= i6;
            } else {
                lifecycleOwner2 = lifecycleOwner;
            }
            i5 |= i6;
        } else {
            lifecycleOwner2 = lifecycleOwner;
        }
        if ((i4 & 16) != 0) {
            i5 |= 24576;
        } else if ((i3 & 24576) == 0) {
            i5 |= composerMo14944y.mo14911N(function1) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i5 & 9363) == 9362 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0 && !composerMo14944y.mo14931l()) {
                composerMo14944y.mo14930k();
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                }
            } else if ((i4 & 8) != 0) {
                lifecycleOwner2 = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                i5 &= -7169;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(574812561, i5, -1, "androidx.lifecycle.compose.LifecycleStartEffect (LifecycleEffect.kt:263)");
            }
            composerMo14944y.mo14908K(-1877772704);
            boolean zMo14935p = composerMo14944y.mo14935p(obj) | composerMo14944y.mo14935p(obj2) | composerMo14944y.mo14935p(obj3) | composerMo14944y.mo14935p(lifecycleOwner2);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new LifecycleStartStopEffectScope(lifecycleOwner2.getLifecycle());
                composerMo14944y.mo14902E(objMo14909L);
            }
            composerMo14944y.mo14919V();
            m31519n(lifecycleOwner2, (LifecycleStartStopEffectScope) objMo14909L, function1, composerMo14944y, ((i5 >> 9) & 14) | ((i5 >> 6) & 896));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final LifecycleOwner lifecycleOwner3 = lifecycleOwner2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.lifecycle.compose.LifecycleEffectKt$LifecycleStartEffect$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m31538b(Composer composer2, int i7) {
                    LifecycleEffectKt.m31517l(obj, obj2, obj3, lifecycleOwner3, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj4, Object obj5) {
                    m31538b((Composer) obj4, ((Number) obj5).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: m */
    public static final void m31518m(final Object[] objArr, LifecycleOwner lifecycleOwner, final Function1 function1, Composer composer, final int i3, final int i4) {
        Composer composerMo14944y = composer.mo14944y(-1510305724);
        int i5 = (i3 & 48) == 0 ? (((i4 & 2) == 0 && composerMo14944y.mo14911N(lifecycleOwner)) ? 32 : 16) | i3 : i3;
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(function1) ? 256 : 128;
        }
        composerMo14944y.mo14913P(-1877684705, Integer.valueOf(objArr.length));
        for (Object obj : objArr) {
            i5 |= composerMo14944y.mo14911N(obj) ? 4 : 0;
        }
        composerMo14944y.mo14918U();
        if ((i5 & 14) == 0) {
            i5 |= 2;
        }
        if ((i5 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0 && !composerMo14944y.mo14931l()) {
                composerMo14944y.mo14930k();
                if ((i4 & 2) != 0) {
                    i5 &= -113;
                }
            } else if ((i4 & 2) != 0) {
                lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                i5 &= -113;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1510305724, i5, -1, "androidx.lifecycle.compose.LifecycleStartEffect (LifecycleEffect.kt:324)");
            }
            SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.m151794b(objArr);
            spreadBuilder.m151793a(lifecycleOwner);
            Object[] objArrM151796d = spreadBuilder.m151796d(new Object[spreadBuilder.m151795c()]);
            composerMo14944y.mo14908K(-568225417);
            boolean zMo14935p = false;
            for (Object obj2 : objArrM151796d) {
                zMo14935p |= composerMo14944y.mo14935p(obj2);
            }
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new LifecycleStartStopEffectScope(lifecycleOwner.getLifecycle());
                composerMo14944y.mo14902E(objMo14909L);
            }
            composerMo14944y.mo14919V();
            m31519n(lifecycleOwner, (LifecycleStartStopEffectScope) objMo14909L, function1, composerMo14944y, (i5 & 896) | ((i5 >> 3) & 14));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        final LifecycleOwner lifecycleOwner2 = lifecycleOwner;
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.lifecycle.compose.LifecycleEffectKt$LifecycleStartEffect$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m31539b(Composer composer2, int i6) {
                    Object[] objArr2 = objArr;
                    LifecycleEffectKt.m31518m(Arrays.copyOf(objArr2, objArr2.length), lifecycleOwner2, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4) {
                    m31539b((Composer) obj3, ((Number) obj4).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final void m31519n(final LifecycleOwner lifecycleOwner, final LifecycleStartStopEffectScope lifecycleStartStopEffectScope, final Function1 function1, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(228371534);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14911N(lifecycleOwner) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14911N(lifecycleStartStopEffectScope) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(function1) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(228371534, i4, -1, "androidx.lifecycle.compose.LifecycleStartEffectImpl (LifecycleEffect.kt:357)");
            }
            composerMo14944y.mo14908K(-1076218333);
            boolean zMo14911N = composerMo14944y.mo14911N(lifecycleStartStopEffectScope) | ((i4 & 896) == 256) | composerMo14944y.mo14911N(lifecycleOwner);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new LifecycleEffectKt$LifecycleStartEffectImpl$1$1(lifecycleOwner, lifecycleStartStopEffectScope, function1);
                composerMo14944y.mo14902E(objMo14909L);
            }
            composerMo14944y.mo14919V();
            EffectsKt.m15216a(lifecycleOwner, lifecycleStartStopEffectScope, (Function1) objMo14909L, composerMo14944y, i4 & WebSocketProtocol.PAYLOAD_SHORT);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.lifecycle.compose.LifecycleEffectKt$LifecycleStartEffectImpl$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m31544b(Composer composer2, int i5) {
                    LifecycleEffectKt.m31519n(lifecycleOwner, lifecycleStartStopEffectScope, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m31544b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
