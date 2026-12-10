package com.arkivanov.decompose.extensions.compose.stack.animation;

import androidx.compose.animation.AbstractC0536a;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p005ui.layout.LayoutKt;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.StabilityInferred;
import com.arkivanov.decompose.Child;
import com.arkivanov.decompose.router.stack.ChildStack;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\b \u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u0001,J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\b\u0010\tJQ\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e0\r2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J6\u0010\u0015\u001a\u00020\u0014\"\b\b\u0002\u0010\u0002*\u00020\u0001*\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00028\u0002\u0012\u0002\b\u00030\u00120\u00112\u0006\u0010\u0013\u001a\u00028\u0002H\u0082\u0002¢\u0006\u0004\b\u0015\u0010\u0016Je\u0010!\u001a\u00020\u00072\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u001822\u0010 \u001a.\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00070\u001a¢\u0006\u0002\b\u001fH%¢\u0006\u0004\b!\u0010\"J`\u0010$\u001a\u00020\u00072\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n2\u0006\u0010\u0006\u001a\u00020\u000522\u0010 \u001a.\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00070\u001a¢\u0006\u0002\b\u001fH\u0097\u0002¢\u0006\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010&R \u0010+\u001a\u00020(*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006/²\u0006.\u0010-\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n\"\b\b\u0000\u0010\u0002*\u00020\u0001\"\b\b\u0001\u0010\u0003*\u00020\u00018\n@\nX\u008a\u008e\u0002²\u0006:\u0010.\u001a\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e0\r\"\b\b\u0000\u0010\u0002*\u00020\u0001\"\b\b\u0001\u0010\u0003*\u00020\u00018\n@\nX\u008a\u008e\u0002"}, m150671d2 = {"Lcom/arkivanov/decompose/extensions/compose/stack/animation/AbstractStackAnimation;", "", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/decompose/extensions/compose/stack/animation/StackAnimation;", "Landroidx/compose/ui/Modifier;", "modifier", "", "c", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "Lcom/arkivanov/decompose/router/stack/ChildStack;", "newStack", "oldStack", "", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/AbstractStackAnimation$AnimationItem;", "h", "(Lcom/arkivanov/decompose/router/stack/ChildStack;Lcom/arkivanov/decompose/router/stack/ChildStack;)Ljava/util/Map;", "", "Lcom/arkivanov/decompose/Child;", "config", "", "g", "(Ljava/lang/Iterable;Ljava/lang/Object;)Z", "item", "Lkotlin/Function0;", "onFinished", "Lkotlin/Function1;", "Lcom/arkivanov/decompose/Child$Created;", "Lkotlin/ParameterName;", "name", "child", "Landroidx/compose/runtime/Composable;", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/decompose/extensions/compose/stack/animation/AbstractStackAnimation$AnimationItem;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "stack", "a", "(Lcom/arkivanov/decompose/router/stack/ChildStack;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "Z", "disableInputDuringAnimation", "", "i", "(Lcom/arkivanov/decompose/router/stack/ChildStack;)I", "size", "AnimationItem", "currentStack", "items", "extensions-compose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class AbstractStackAnimation<C, T> implements StackAnimation<C, T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean disableInputDuringAnimation;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0084\b\u0018\u0000*\n\b\u0002\u0010\u0002 \u0001*\u00020\u0001*\n\b\u0003\u0010\u0003 \u0001*\u00020\u00012\u00020\u0001BE\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ^\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001f\u001a\u0004\b \u0010!R%\u0010\n\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\"\u0010\u001a¨\u0006#"}, m150671d2 = {"Lcom/arkivanov/decompose/extensions/compose/stack/animation/AbstractStackAnimation$AnimationItem;", "", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/decompose/Child$Created;", "child", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/Direction;", "direction", "", "isInitial", "otherChild", "<init>", "(Lcom/arkivanov/decompose/Child$Created;Lcom/arkivanov/decompose/extensions/compose/stack/animation/Direction;ZLcom/arkivanov/decompose/Child$Created;)V", "a", "(Lcom/arkivanov/decompose/Child$Created;Lcom/arkivanov/decompose/extensions/compose/stack/animation/Direction;ZLcom/arkivanov/decompose/Child$Created;)Lcom/arkivanov/decompose/extensions/compose/stack/animation/AbstractStackAnimation$AnimationItem;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/arkivanov/decompose/Child$Created;", "c", "()Lcom/arkivanov/decompose/Child$Created;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/arkivanov/decompose/extensions/compose/stack/animation/Direction;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/arkivanov/decompose/extensions/compose/stack/animation/Direction;", "Z", "f", "()Z", "e", "extensions-compose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    protected static final /* data */ class AnimationItem<C, T> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Child.Created child;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final Direction direction;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final boolean isInitial;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final Child.Created otherChild;

        public AnimationItem(Child.Created child, Direction direction, boolean z2, Child.Created created) {
            Intrinsics.m151744j(child, "child");
            Intrinsics.m151744j(direction, "direction");
            this.child = child;
            this.direction = direction;
            this.isInitial = z2;
            this.otherChild = created;
        }

        public /* synthetic */ AnimationItem(Child.Created created, Direction direction, boolean z2, Child.Created created2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(created, direction, (i3 & 4) != 0 ? false : z2, (i3 & 8) != 0 ? null : created2);
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ AnimationItem m54704b(AnimationItem animationItem, Child.Created created, Direction direction, boolean z2, Child.Created created2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                created = animationItem.child;
            }
            if ((i3 & 2) != 0) {
                direction = animationItem.direction;
            }
            if ((i3 & 4) != 0) {
                z2 = animationItem.isInitial;
            }
            if ((i3 & 8) != 0) {
                created2 = animationItem.otherChild;
            }
            return animationItem.m54705a(created, direction, z2, created2);
        }

        /* JADX INFO: renamed from: a */
        public final AnimationItem m54705a(Child.Created child, Direction direction, boolean isInitial, Child.Created otherChild) {
            Intrinsics.m151744j(child, "child");
            Intrinsics.m151744j(direction, "direction");
            return new AnimationItem(child, direction, isInitial, otherChild);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Child.Created getChild() {
            return this.child;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final Direction getDirection() {
            return this.direction;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final Child.Created getOtherChild() {
            return this.otherChild;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AnimationItem)) {
                return false;
            }
            AnimationItem animationItem = (AnimationItem) other;
            return Intrinsics.m151739e(this.child, animationItem.child) && this.direction == animationItem.direction && this.isInitial == animationItem.isInitial && Intrinsics.m151739e(this.otherChild, animationItem.otherChild);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getIsInitial() {
            return this.isInitial;
        }

        public int hashCode() {
            int iHashCode = ((((this.child.hashCode() * 31) + this.direction.hashCode()) * 31) + AbstractC0536a.m3176a(this.isInitial)) * 31;
            Child.Created created = this.otherChild;
            return iHashCode + (created == null ? 0 : created.hashCode());
        }

        public String toString() {
            return "AnimationItem(child=" + this.child + ", direction=" + this.direction + ", isInitial=" + this.isInitial + ", otherChild=" + this.otherChild + ')';
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final void m54691c(final Modifier modifier, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(1799878900);
        if ((i3 & 14) == 0) {
            i4 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i4 & 11) == 2 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1799878900, i4, -1, "com.arkivanov.decompose.extensions.compose.stack.animation.AbstractStackAnimation.Overlay (AbstractStackAnimation.kt:62)");
            }
            BoxKt.m5073a(SuspendingPointerInputFilterKt.m19501d(modifier, Unit.f175455a, new AbstractStackAnimation$Overlay$1(null)), composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.AbstractStackAnimation$Overlay$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m54712b(Composer composer2, int i5) {
                    this.f61246g.m54691c(modifier, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m54712b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: g */
    private final boolean m54695g(Iterable iterable, Object obj) {
        Intrinsics.m151744j(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return false;
        }
        Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m151739e(((Child) it.next()).getConfiguration(), obj)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    private final Map m54696h(ChildStack newStack, ChildStack oldStack) {
        List listE = oldStack == null ? CollectionsKt.m151033e(new AnimationItem(newStack.getActive(), Direction.ENTER_FRONT, true, null, 8, null)) : (m54697i(newStack) >= m54697i(oldStack) || !m54695g(oldStack.getBackStack(), newStack.getActive().getConfiguration())) ? CollectionsKt.m151045q(new AnimationItem(oldStack.getActive(), Direction.EXIT_BACK, false, newStack.getActive(), 4, null), new AnimationItem(newStack.getActive(), Direction.ENTER_FRONT, false, oldStack.getActive(), 4, null)) : CollectionsKt.m151045q(new AnimationItem(newStack.getActive(), Direction.ENTER_BACK, false, oldStack.getActive(), 4, null), new AnimationItem(oldStack.getActive(), Direction.EXIT_FRONT, false, newStack.getActive(), 4, null));
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(listE, 10)), 16));
        for (T t2 : listE) {
            linkedHashMap.put(((AnimationItem) t2).getChild().getConfiguration(), t2);
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: i */
    private final int m54697i(ChildStack childStack) {
        return childStack.getItems().size();
    }

    /* JADX INFO: renamed from: j */
    private static final ChildStack m54698j(MutableState mutableState) {
        return (ChildStack) mutableState.getValue();
    }

    /* JADX INFO: renamed from: k */
    private static final void m54699k(MutableState mutableState, ChildStack childStack) {
        mutableState.setValue(childStack);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final Map m54700l(MutableState mutableState) {
        return (Map) mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m54701m(MutableState mutableState, Map map) {
        mutableState.setValue(map);
    }

    @Override // com.arkivanov.decompose.extensions.compose.stack.animation.StackAnimation
    /* JADX INFO: renamed from: a */
    public void mo54702a(final ChildStack stack, final Modifier modifier, final Function3 content, Composer composer, final int i3) {
        Intrinsics.m151744j(stack, "stack");
        Intrinsics.m151744j(modifier, "modifier");
        Intrinsics.m151744j(content, "content");
        Composer composerMo14944y = composer.mo14944y(-902444583);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-902444583, i3, -1, "com.arkivanov.decompose.extensions.compose.stack.animation.AbstractStackAnimation.invoke (AbstractStackAnimation.kt:26)");
        }
        composerMo14944y.mo14908K(1746237517);
        Object objMo14909L = composerMo14944y.mo14909L();
        Composer.Companion companion = Composer.INSTANCE;
        if (objMo14909L == companion.m14946a()) {
            objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(stack, null, 2, null);
            composerMo14944y.mo14902E(objMo14909L);
        }
        MutableState mutableState = (MutableState) objMo14909L;
        composerMo14944y.mo14919V();
        composerMo14944y.mo14908K(1746237573);
        Object objMo14909L2 = composerMo14944y.mo14909L();
        if (objMo14909L2 == companion.m14946a()) {
            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(m54696h(m54698j(mutableState), null), null, 2, null);
            composerMo14944y.mo14902E(objMo14909L2);
        }
        final MutableState mutableState2 = (MutableState) objMo14909L2;
        composerMo14944y.mo14919V();
        if (!Intrinsics.m151739e(stack.getActive().getConfiguration(), m54698j(mutableState).getActive().getConfiguration())) {
            ChildStack childStackM54698j = m54698j(mutableState);
            m54699k(mutableState, stack);
            m54701m(mutableState2, m54696h(m54698j(mutableState), childStackM54698j));
        }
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
        composerMo14944y.mo14908K(-949857620);
        for (Map.Entry entry : m54700l(mutableState2).entrySet()) {
            final Object key = entry.getKey();
            final AnimationItem animationItem = (AnimationItem) entry.getValue();
            composerMo14944y.mo14913P(580010496, key);
            mo54703b(animationItem, new Function0<Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.AbstractStackAnimation$invoke$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168328invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168328invoke() {
                    if (DirectionKt.m54719b(animationItem.getDirection())) {
                        MutableState mutableState3 = mutableState2;
                        AbstractStackAnimation.m54701m(mutableState3, MapsKt.m151212q(AbstractStackAnimation.m54700l(mutableState3), key));
                    } else {
                        MutableState mutableState4 = mutableState2;
                        AbstractStackAnimation.m54701m(mutableState4, MapsKt.m151217v(AbstractStackAnimation.m54700l(mutableState4), TuplesKt.m150704a(key, AbstractStackAnimation.AnimationItem.m54704b(animationItem, null, null, false, null, 7, null))));
                    }
                }
            }, content, composerMo14944y, (i3 & 896) | 8 | (i3 & 7168));
            composerMo14944y.mo14918U();
        }
        composerMo14944y.mo14919V();
        composerMo14944y.mo14908K(1746238694);
        if (this.disableInputDuringAnimation && m54700l(mutableState2).size() > 1) {
            m54691c(boxScopeInstance.mo5090b(Modifier.INSTANCE), composerMo14944y, (i3 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
        }
        composerMo14944y.mo14919V();
        composerMo14944y.mo14919V();
        composerMo14944y.mo14926g();
        composerMo14944y.mo14919V();
        composerMo14944y.mo14919V();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.AbstractStackAnimation$invoke$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m54713b(Composer composer2, int i4) {
                    this.f61252g.mo54702a(stack, modifier, content, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m54713b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    protected abstract void mo54703b(AnimationItem animationItem, Function0 function0, Function3 function3, Composer composer, int i3);
}
