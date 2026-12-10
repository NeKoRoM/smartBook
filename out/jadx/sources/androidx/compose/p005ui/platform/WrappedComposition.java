package androidx.compose.p005ui.platform;

import android.view.View;
import androidx.compose.p005ui.R;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.Composition;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionServices;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.tooling.InspectionTablesKt;
import androidx.core.app.NotificationCompat;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleEventObserver;
import androidx.p504lifecycle.LifecycleOwner;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\bJ\"\u0010\r\u001a\u00020\n2\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R!\u0010)\u001a\r\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, m150671d2 = {"Landroidx/compose/ui/platform/WrappedComposition;", "Landroidx/compose/runtime/Composition;", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroidx/compose/runtime/CompositionServices;", "Landroidx/compose/ui/platform/AndroidComposeView;", "owner", "original", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;Landroidx/compose/runtime/Composition;)V", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "content", "e", "(Lkotlin/jvm/functions/Function2;)V", "dispose", "()V", "Landroidx/lifecycle/LifecycleOwner;", "source", "Landroidx/lifecycle/Lifecycle$Event;", NotificationCompat.CATEGORY_EVENT, "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/platform/AndroidComposeView;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "()Landroidx/compose/ui/platform/AndroidComposeView;", "c", "Landroidx/compose/runtime/Composition;", "F", "()Landroidx/compose/runtime/Composition;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "disposed", "Landroidx/lifecycle/Lifecycle;", "f", "Landroidx/lifecycle/Lifecycle;", "addedToLifecycle", "g", "Lkotlin/jvm/functions/Function2;", "lastContent", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class WrappedComposition implements Composition, LifecycleEventObserver, CompositionServices {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AndroidComposeView owner;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Composition original;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean disposed;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Lifecycle addedToLifecycle;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Function2 lastContent = ComposableSingletons$Wrapper_androidKt.f29022a.m21152a();

    public WrappedComposition(AndroidComposeView androidComposeView, Composition composition) {
        this.owner = androidComposeView;
        this.original = composition;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final Composition getOriginal() {
        return this.original;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final AndroidComposeView getOwner() {
        return this.owner;
    }

    @Override // androidx.compose.runtime.Composition
    public void dispose() {
        if (!this.disposed) {
            this.disposed = true;
            this.owner.getView().setTag(R.id.f25966L, null);
            Lifecycle lifecycle = this.addedToLifecycle;
            if (lifecycle != null) {
                lifecycle.mo31330d(this);
            }
        }
        this.original.dispose();
    }

    @Override // androidx.compose.runtime.Composition
    /* JADX INFO: renamed from: e */
    public void mo15106e(final Function2 content) {
        this.owner.setOnViewTreeOwnersAvailable(new Function1<AndroidComposeView.ViewTreeOwners, Unit>() { // from class: androidx.compose.ui.platform.WrappedComposition$setContent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m21472b(AndroidComposeView.ViewTreeOwners viewTreeOwners) {
                if (this.f29383g.disposed) {
                    return;
                }
                Lifecycle lifecycle = viewTreeOwners.getLifecycleOwner().getLifecycle();
                this.f29383g.lastContent = content;
                if (this.f29383g.addedToLifecycle == null) {
                    this.f29383g.addedToLifecycle = lifecycle;
                    lifecycle.mo31327a(this.f29383g);
                } else if (lifecycle.getState().m31339b(Lifecycle.State.CREATED)) {
                    Composition original = this.f29383g.getOriginal();
                    final WrappedComposition wrappedComposition = this.f29383g;
                    final Function2 function2 = content;
                    original.mo15106e(ComposableLambdaKt.m16514c(-2000640158, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.platform.WrappedComposition$setContent$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m21473b(Composer composer, int i3) {
                            if ((i3 & 3) == 2 && composer.mo14921b()) {
                                composer.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-2000640158, i3, -1, "androidx.compose.ui.platform.WrappedComposition.setContent.<anonymous>.<anonymous> (Wrapper.android.kt:134)");
                            }
                            Object tag = wrappedComposition.getOwner().getTag(R.id.f25965K);
                            Set set = TypeIntrinsics.m151813q(tag) ? (Set) tag : null;
                            if (set == null) {
                                Object parent = wrappedComposition.getOwner().getParent();
                                View view = parent instanceof View ? (View) parent : null;
                                Object tag2 = view != null ? view.getTag(R.id.f25965K) : null;
                                set = TypeIntrinsics.m151813q(tag2) ? (Set) tag2 : null;
                            }
                            if (set != null) {
                                set.add(composer.mo14910M());
                                composer.mo14905H();
                            }
                            AndroidComposeView owner = wrappedComposition.getOwner();
                            boolean zMo14911N = composer.mo14911N(wrappedComposition);
                            WrappedComposition wrappedComposition2 = wrappedComposition;
                            Object objMo14909L = composer.mo14909L();
                            if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new WrappedComposition$setContent$1$1$1$1(wrappedComposition2, null);
                                composer.mo14902E(objMo14909L);
                            }
                            EffectsKt.m15220e(owner, (Function2) objMo14909L, composer, 0);
                            AndroidComposeView owner2 = wrappedComposition.getOwner();
                            boolean zMo14911N2 = composer.mo14911N(wrappedComposition);
                            WrappedComposition wrappedComposition3 = wrappedComposition;
                            Object objMo14909L2 = composer.mo14909L();
                            if (zMo14911N2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                objMo14909L2 = new WrappedComposition$setContent$1$1$2$1(wrappedComposition3, null);
                                composer.mo14902E(objMo14909L2);
                            }
                            EffectsKt.m15220e(owner2, (Function2) objMo14909L2, composer, 0);
                            ProvidedValue providedValueM15383d = InspectionTablesKt.m16897a().m15383d(set);
                            final WrappedComposition wrappedComposition4 = wrappedComposition;
                            final Function2 function3 = function2;
                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1193460702, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.platform.WrappedComposition.setContent.1.1.3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m21474b(Composer composer2, int i4) {
                                    if ((i4 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1193460702, i4, -1, "androidx.compose.ui.platform.WrappedComposition.setContent.<anonymous>.<anonymous>.<anonymous> (Wrapper.android.kt:154)");
                                    }
                                    AndroidCompositionLocals_androidKt.m21070a(wrappedComposition4.getOwner(), function3, composer2, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m21474b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer, 54), composer, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m21473b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m21472b((AndroidComposeView.ViewTreeOwners) obj);
                return Unit.f175455a;
            }
        });
    }

    @Override // androidx.p504lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            dispose();
        } else {
            if (event != Lifecycle.Event.ON_CREATE || this.disposed) {
                return;
            }
            mo15106e(this.lastContent);
        }
    }
}
