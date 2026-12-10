package com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.LayoutKt;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MovableContentKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.arkivanov.decompose.Child;
import com.arkivanov.decompose.Ref;
import com.arkivanov.decompose.extensions.compose.stack.animation.EmptyStackAnimationKt;
import com.arkivanov.decompose.extensions.compose.stack.animation.StackAnimation;
import com.arkivanov.decompose.extensions.compose.stack.animation.StackAnimationProvider;
import com.arkivanov.decompose.extensions.compose.stack.animation.StackAnimationProviderKt;
import com.arkivanov.decompose.router.stack.ChildStack;
import com.arkivanov.essenty.backhandler.BackCallback;
import com.arkivanov.essenty.backhandler.BackEvent;
import com.arkivanov.essenty.backhandler.BackHandler;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u0002./J=\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0003¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u0010\u001a\u00028\u0002\"\u0004\b\u0002\u0010\u00032\u0006\u0010\r\u001a\u00020\u00012\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0002\u0012\u0004\u0012\u00028\u00020\u000eH\u0003¢\u0006\u0004\b\u0010\u0010\u0011J`\u0010\u001b\u001a\u00020\u00182\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u001222\u0010\u001a\u001a.\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00180\u000e¢\u0006\u0002\b\u0019H\u0097\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001eR\"\u0010\"\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!Rb\u0010*\u001aP\u0012\u0004\u0012\u00020$\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(%\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020'0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00180\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u00060"}, m150671d2 = {"Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/PredictiveBackAnimation;", "", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/decompose/extensions/compose/stack/animation/StackAnimation;", "Lcom/arkivanov/decompose/router/stack/ChildStack;", "stack", "Lkotlin/Function0;", "", "isGestureEnabled", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/PredictiveBackAnimation$Handler;", "e", "(Lcom/arkivanov/decompose/router/stack/ChildStack;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/PredictiveBackAnimation$Handler;", C14170v8.h.f104159W, "Lkotlin/Function1;", "supplier", "f", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", "Landroidx/compose/ui/Modifier;", "modifier", "Lcom/arkivanov/decompose/Child$Created;", "Lkotlin/ParameterName;", "name", "child", "", "Landroidx/compose/runtime/Composable;", "content", "a", "(Lcom/arkivanov/decompose/router/stack/ChildStack;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "Lcom/arkivanov/essenty/backhandler/BackHandler;", "Lcom/arkivanov/essenty/backhandler/BackHandler;", "backHandler", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/arkivanov/decompose/extensions/compose/stack/animation/StackAnimation;", "animation", "Lkotlin/Function3;", "Lcom/arkivanov/essenty/backhandler/BackEvent;", "exitChild", "enterChild", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/PredictiveBackAnimatable;", "c", "Lkotlin/jvm/functions/Function3;", "selector", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function0;", "onBack", "Handler", "Item", "extensions-compose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
final class PredictiveBackAnimation<C, T> implements StackAnimation<C, T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final BackHandler backHandler;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final StackAnimation animation;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Function3 selector;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Function0 onBack;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u0001*\b\b\u0003\u0010\u0003*\u00020\u00012\u00020\u0004B\u009d\u0001\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012T\u0010\u0016\u001aP\u0012\u0004\u0012\u00020\u000f\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u000e\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\t¢\u0006\u0004\b\u0019\u0010\u001aJ?\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u0005\"\b\b\u0004\u0010\u0002*\u00020\u0001\"\b\b\u0005\u0010\u0003*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u000fH\u0016¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010!\u001a\u00020\u0017H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0017H\u0016¢\u0006\u0004\b#\u0010\"R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010%R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010&R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(Rb\u0010\u0016\u001aP\u0012\u0004\u0012\u00020\u000f\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010&RO\u00105\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030-0,2\u0018\u0010.\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030-0,8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0018\u00108\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010;\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006<"}, m150671d2 = {"Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/PredictiveBackAnimation$Handler;", "", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/essenty/backhandler/BackCallback;", "Lcom/arkivanov/decompose/router/stack/ChildStack;", "stack", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlin/Function0;", "", "isGestureEnabled", "", C14170v8.h.f104159W, "Lkotlin/Function3;", "Lcom/arkivanov/essenty/backhandler/BackEvent;", "Lcom/arkivanov/decompose/Child$Created;", "Lkotlin/ParameterName;", "name", "exitChild", "enterChild", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/PredictiveBackAnimatable;", "selector", "", "onBack", "<init>", "(Lcom/arkivanov/decompose/router/stack/ChildStack;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;)V", CampaignEx.JSON_KEY_AD_Q, "(Lcom/arkivanov/decompose/router/stack/ChildStack;)Lcom/arkivanov/decompose/router/stack/ChildStack;", "backEvent", "h", "(Lcom/arkivanov/essenty/backhandler/BackEvent;)V", "g", "e", "()V", "f", "Lcom/arkivanov/decompose/router/stack/ChildStack;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/jvm/functions/Function0;", "i", "I", "j", "Lkotlin/jvm/functions/Function3;", CampaignEx.JSON_KEY_AD_K, "", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/PredictiveBackAnimation$Item;", "<set-?>", "l", "Landroidx/compose/runtime/MutableState;", "r", "()Ljava/util/List;", "s", "(Ljava/util/List;)V", "items", "m", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/PredictiveBackAnimatable;", "animatable", C13832nb.f102296q, "Lcom/arkivanov/essenty/backhandler/BackEvent;", "initialBackEvent", "extensions-compose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    @SourceDebugExtension
    static final class Handler<C, T> extends BackCallback {

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final ChildStack stack;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final CoroutineScope scope;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private final Function0 isGestureEnabled;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private final int key;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private final Function3 selector;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        private final Function0 onBack;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        private final MutableState items;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        private PredictiveBackAnimatable animatable;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        private BackEvent initialBackEvent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Handler(ChildStack stack, CoroutineScope scope, Function0 isGestureEnabled, int i3, Function3 selector, Function0 onBack) {
            super(false, 0, 3, null);
            Intrinsics.m151744j(stack, "stack");
            Intrinsics.m151744j(scope, "scope");
            Intrinsics.m151744j(isGestureEnabled, "isGestureEnabled");
            Intrinsics.m151744j(selector, "selector");
            Intrinsics.m151744j(onBack, "onBack");
            this.stack = stack;
            this.scope = scope;
            this.isGestureEnabled = isGestureEnabled;
            this.key = i3;
            this.selector = selector;
            this.onBack = onBack;
            this.items = SnapshotStateKt__SnapshotStateKt.m15856e(CollectionsKt.m151033e(new Item(stack, i3, null, 4, null)), null, 2, null);
        }

        /* JADX INFO: renamed from: q */
        private final ChildStack m54848q(ChildStack childStack) {
            return new ChildStack((Child.Created) CollectionsKt.m151093G0(childStack.getBackStack()), CollectionsKt.m151134n0(childStack.getBackStack(), 1));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: s */
        public final void m54849s(List list) {
            this.items.setValue(list);
        }

        @Override // com.arkivanov.essenty.backhandler.BackCallback
        /* JADX INFO: renamed from: e */
        public void mo54850e() {
            if (this.animatable == null) {
                this.onBack.invoke();
            } else {
                BuildersKt__Builders_commonKt.m158294d(this.scope, null, null, new PredictiveBackAnimation$Handler$onBack$1(this, null), 3, null);
            }
        }

        @Override // com.arkivanov.essenty.backhandler.BackCallback
        /* JADX INFO: renamed from: f */
        public void mo54851f() {
            BuildersKt__Builders_commonKt.m158294d(this.scope, null, null, new PredictiveBackAnimation$Handler$onBackCancelled$1(this, null), 3, null);
        }

        @Override // com.arkivanov.essenty.backhandler.BackCallback
        /* JADX INFO: renamed from: g */
        public void mo54852g(BackEvent backEvent) {
            Intrinsics.m151744j(backEvent, "backEvent");
            BackEvent backEvent2 = this.initialBackEvent;
            if (backEvent2 != null && ((Boolean) this.isGestureEnabled.invoke()).booleanValue()) {
                final PredictiveBackAnimatable predictiveBackAnimatable = (PredictiveBackAnimatable) this.selector.invoke(backEvent2, this.stack.getActive(), CollectionsKt.m151093G0(this.stack.getBackStack()));
                this.animatable = predictiveBackAnimatable;
                this.initialBackEvent = null;
                m54849s(CollectionsKt.m151045q(new Item(m54848q(this.stack), this.key + 1, new PropertyReference0Impl(predictiveBackAnimatable) { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimation$Handler$onBackProgressed$1
                    @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                    public Object get() {
                        return ((PredictiveBackAnimatable) this.receiver).mo54770d();
                    }
                }), new Item(this.stack, this.key, new PropertyReference0Impl(predictiveBackAnimatable) { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimation$Handler$onBackProgressed$2
                    @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                    public Object get() {
                        return ((PredictiveBackAnimatable) this.receiver).mo54771e();
                    }
                })));
            }
            BuildersKt__Builders_commonKt.m158294d(this.scope, null, null, new PredictiveBackAnimation$Handler$onBackProgressed$3(this, backEvent, null), 3, null);
        }

        @Override // com.arkivanov.essenty.backhandler.BackCallback
        /* JADX INFO: renamed from: h */
        public void mo54853h(BackEvent backEvent) {
            Intrinsics.m151744j(backEvent, "backEvent");
            this.initialBackEvent = backEvent;
        }

        /* JADX INFO: renamed from: r */
        public final List m54854r() {
            return (List) this.items.getValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u0000*\n\b\u0002\u0010\u0002 \u0001*\u00020\u0001*\n\b\u0003\u0010\u0003 \u0001*\u00020\u00012\u00020\u0001B3\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u0011R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001c\u001a\u0004\b\u001a\u0010\u001d¨\u0006\u001e"}, m150671d2 = {"Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/PredictiveBackAnimation$Item;", "", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/decompose/router/stack/ChildStack;", "stack", "", C14170v8.h.f104159W, "Lkotlin/Function0;", "Landroidx/compose/ui/Modifier;", "modifier", "<init>", "(Lcom/arkivanov/decompose/router/stack/ChildStack;ILkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/arkivanov/decompose/router/stack/ChildStack;", "c", "()Lcom/arkivanov/decompose/router/stack/ChildStack;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "extensions-compose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    static final /* data */ class Item<C, T> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final ChildStack stack;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final int key;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final Function0 modifier;

        public Item(ChildStack stack, int i3, Function0 modifier) {
            Intrinsics.m151744j(stack, "stack");
            Intrinsics.m151744j(modifier, "modifier");
            this.stack = stack;
            this.key = i3;
            this.modifier = modifier;
        }

        public /* synthetic */ Item(ChildStack childStack, int i3, Function0 function0, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(childStack, i3, (i4 & 4) != 0 ? new Function0<Modifier.Companion>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimation.Item.1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Modifier.Companion invoke() {
                    return Modifier.INSTANCE;
                }
            } : function0);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Function0 getModifier() {
            return this.modifier;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final ChildStack getStack() {
            return this.stack;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.m151739e(this.stack, item.stack) && this.key == item.key && Intrinsics.m151739e(this.modifier, item.modifier);
        }

        public int hashCode() {
            return (((this.stack.hashCode() * 31) + this.key) * 31) + this.modifier.hashCode();
        }

        public String toString() {
            return "Item(stack=" + this.stack + ", key=" + this.key + ", modifier=" + this.modifier + ')';
        }
    }

    /* JADX INFO: renamed from: e */
    private final Handler m54840e(final ChildStack childStack, final Function0 function0, Composer composer, int i3) {
        composer.mo14908K(-974149690);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-974149690, i3, -1, "com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimation.rememberHandler (PredictiveBackAnimation.kt:109)");
        }
        composer.mo14913P(-1051539391, childStack);
        composer.mo14908K(773894976);
        composer.mo14908K(-492369756);
        Object objMo14909L = composer.mo14909L();
        if (objMo14909L == Composer.INSTANCE.m14946a()) {
            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composer));
            composer.mo14902E(compositionScopedCoroutineScopeCanceller);
            objMo14909L = compositionScopedCoroutineScopeCanceller;
        }
        composer.mo14919V();
        final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
        composer.mo14919V();
        composer.mo14918U();
        Handler handler = (Handler) m54841f(childStack, new Function1<Handler<C, T>, Handler<C, T>>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimation$rememberHandler$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final PredictiveBackAnimation.Handler invoke(PredictiveBackAnimation.Handler handler2) {
                int i4;
                List listM54854r;
                ChildStack childStack2 = childStack;
                CoroutineScope coroutineScope2 = coroutineScope;
                Function0 function1 = function0;
                if (handler2 == null || (listM54854r = handler2.m54854r()) == null) {
                    i4 = 0;
                } else {
                    Iterator<T> it = listM54854r.iterator();
                    if (!it.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    int key = ((PredictiveBackAnimation.Item) it.next()).getKey();
                    while (it.hasNext()) {
                        int key2 = ((PredictiveBackAnimation.Item) it.next()).getKey();
                        if (key < key2) {
                            key = key2;
                        }
                    }
                    i4 = key;
                }
                return new PredictiveBackAnimation.Handler(childStack2, coroutineScope2, function1, i4, this.selector, this.onBack);
            }
        }, composer, IronSourceError.ERROR_NO_INTERNET_CONNECTION);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14919V();
        return handler;
    }

    /* JADX INFO: renamed from: f */
    private final Object m54841f(Object obj, Function1 function1, Composer composer, int i3) {
        composer.mo14908K(1428286776);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1428286776, i3, -1, "com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimation.rememberWithLatest (PredictiveBackAnimation.kt:125)");
        }
        composer.mo14908K(161848460);
        Object objMo14909L = composer.mo14909L();
        Composer.Companion companion = Composer.INSTANCE;
        if (objMo14909L == companion.m14946a()) {
            objMo14909L = new Ref(null);
            composer.mo14902E(objMo14909L);
        }
        Ref ref = (Ref) objMo14909L;
        composer.mo14919V();
        composer.mo14908K(161848503);
        boolean zMo14935p = composer.mo14935p(obj);
        Object objMo14909L2 = composer.mo14909L();
        if (zMo14935p || objMo14909L2 == companion.m14946a()) {
            objMo14909L2 = function1.invoke(ref.getValue());
            composer.mo14902E(objMo14909L2);
        }
        composer.mo14919V();
        ref.m54627b(objMo14909L2);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14919V();
        return objMo14909L2;
    }

    @Override // com.arkivanov.decompose.extensions.compose.stack.animation.StackAnimation
    /* JADX INFO: renamed from: a */
    public void mo54702a(final ChildStack stack, final Modifier modifier, final Function3 content, Composer composer, final int i3) {
        Intrinsics.m151744j(stack, "stack");
        Intrinsics.m151744j(modifier, "modifier");
        Intrinsics.m151744j(content, "content");
        Composer composerMo14944y = composer.mo14944y(-473326017);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-473326017, i3, -1, "com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimation.invoke (PredictiveBackAnimation.kt:67)");
        }
        composerMo14944y.mo14908K(-194741357);
        Object objMo14909L = composerMo14944y.mo14909L();
        Composer.Companion companion = Composer.INSTANCE;
        if (objMo14909L == companion.m14946a()) {
            objMo14909L = new HashSet();
            composerMo14944y.mo14902E(objMo14909L);
        }
        final HashSet hashSet = (HashSet) objMo14909L;
        composerMo14944y.mo14919V();
        final Handler handlerM54840e = m54840e(stack, new Function0<Boolean>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimation$invoke$handler$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(hashSet.size() == 1);
            }
        }, composerMo14944y, IronSourceError.ERROR_NO_INTERNET_CONNECTION);
        StackAnimationProvider stackAnimationProvider = (StackAnimationProvider) composerMo14944y.mo14900C(StackAnimationProviderKt.m54746a());
        StackAnimation stackAnimationM54721a = this.animation;
        composerMo14944y.mo14908K(-194741136);
        if (stackAnimationM54721a == null) {
            composerMo14944y.mo14908K(-194741123);
            boolean zMo14935p = composerMo14944y.mo14935p(stackAnimationProvider);
            Object objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14935p || objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = stackAnimationProvider.mo54745a();
                composerMo14944y.mo14902E(objMo14909L2);
            }
            stackAnimationM54721a = (StackAnimation) objMo14909L2;
            composerMo14944y.mo14919V();
        }
        composerMo14944y.mo14919V();
        if (stackAnimationM54721a == null) {
            stackAnimationM54721a = EmptyStackAnimationKt.m54721a();
        }
        StackAnimation stackAnimation = stackAnimationM54721a;
        composerMo14944y.mo14908K(-194741002);
        boolean z2 = (((i3 & 896) ^ 384) > 256 && composerMo14944y.mo14935p(content)) || (i3 & 384) == 256;
        Object objMo14909L3 = composerMo14944y.mo14909L();
        if (z2 || objMo14909L3 == companion.m14946a()) {
            objMo14909L3 = MovableContentKt.m15294a(ComposableLambdaKt.m16514c(-1902481022, true, new Function3<Child.Created<? extends C, ? extends T>, Composer, Integer, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimation$invoke$childContent$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final void m54861b(final Child.Created child, Composer composer2, int i4) {
                    Intrinsics.m151744j(child, "child");
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1902481022, i4, -1, "com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimation.invoke.<anonymous>.<anonymous> (PredictiveBackAnimation.kt:76)");
                    }
                    composer2.mo14913P(1794186529, child.getConfiguration());
                    content.invoke(child, composer2, 8);
                    Unit unit = Unit.f175455a;
                    final HashSet hashSet2 = hashSet;
                    EffectsKt.m15217b(unit, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimation$invoke$childContent$1$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope DisposableEffect) {
                            Intrinsics.m151744j(DisposableEffect, "$this$DisposableEffect");
                            hashSet2.add(child.getConfiguration());
                            final HashSet hashSet3 = hashSet2;
                            final Child.Created created = child;
                            return new DisposableEffectResult() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimation$invoke$childContent$1$1$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    hashSet3.remove(created.getConfiguration());
                                }
                            };
                        }
                    }, composer2, 6);
                    composer2.mo14918U();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m54861b((Child.Created) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }));
            composerMo14944y.mo14902E(objMo14909L3);
        }
        Function3 function3 = (Function3) objMo14909L3;
        composerMo14944y.mo14919V();
        composerMo14944y.mo14908K(733328855);
        MeasurePolicy measurePolicyM5082j = BoxKt.m5082j(Alignment.INSTANCE.m16923o(), false, composerMo14944y, 0);
        composerMo14944y.mo14908K(-1323940314);
        int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
        CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
        Function0 function0M19969a = companion2.m19969a();
        Function3 function3M19674c = LayoutKt.m19674c(modifier);
        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
            ComposablesKt.m14893c();
        }
        composerMo14944y.mo14928i();
        if (composerMo14944y.mo14943x()) {
            composerMo14944y.mo14915R(function0M19969a);
        } else {
            composerMo14944y.mo14924e();
        }
        Composer composerM15873a = Updater.m15873a(composerMo14944y);
        Updater.m15877e(composerM15873a, measurePolicyM5082j, companion2.m19971c());
        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
        Function2 function2M19970b = companion2.m19970b();
        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
        }
        function3M19674c.invoke(SkippableUpdater.m15529a(SkippableUpdater.m15530b(composerMo14944y)), composerMo14944y, 0);
        composerMo14944y.mo14908K(2058660585);
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
        composerMo14944y.mo14908K(-194740481);
        for (Item item : handlerM54840e.m54854r()) {
            composerMo14944y.mo14913P(1794186979, Integer.valueOf(item.getKey()));
            stackAnimation.mo54702a(item.getStack(), SizeKt.m5460f(Modifier.INSTANCE, 0.0f, 1, null).mo2732j0((Modifier) item.getModifier().invoke()), function3, composerMo14944y, 8);
            composerMo14944y.mo14918U();
        }
        composerMo14944y.mo14919V();
        composerMo14944y.mo14919V();
        composerMo14944y.mo14926g();
        composerMo14944y.mo14919V();
        composerMo14944y.mo14919V();
        if (!stack.getBackStack().isEmpty()) {
            EffectsKt.m15217b(handlerM54840e, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimation$invoke$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DisposableEffectResult invoke(DisposableEffectScope DisposableEffect) {
                    Intrinsics.m151744j(DisposableEffect, "$this$DisposableEffect");
                    this.f61467g.backHandler.mo54649b(handlerM54840e);
                    final PredictiveBackAnimation predictiveBackAnimation = this.f61467g;
                    final PredictiveBackAnimation.Handler handler = handlerM54840e;
                    return new DisposableEffectResult() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimation$invoke$2$invoke$$inlined$onDispose$1
                        @Override // androidx.compose.runtime.DisposableEffectResult
                        public void dispose() {
                            predictiveBackAnimation.backHandler.mo54651e(handler);
                        }
                    };
                }
            }, composerMo14944y, 8);
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimation$invoke$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m54860b(Composer composer2, int i4) {
                    this.f61471g.mo54702a(stack, modifier, content, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m54860b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
