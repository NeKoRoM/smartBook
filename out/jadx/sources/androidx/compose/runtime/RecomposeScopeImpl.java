package androidx.compose.runtime;

import androidx.collection.MutableObjectIntMap;
import androidx.collection.MutableScatterMap;
import androidx.collection.ScatterSet;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.tooling.RecomposeScopeObserver;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13467f5;
import com.json.C13832nb;
import com.json.mediationsdk.C13748d;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b#\b\u0000\u0018\u0000 62\u00020\u00012\u00020\u0002:\u0001dB\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\f\u001a\u00020\u000b*\u0006\u0012\u0002\b\u00030\u00072\u0018\u0010\n\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0019\u0010\u0006J\u000f\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J)\u0010\u001e\u001a\u00020\u00102\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00100\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001c¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0010¢\u0006\u0004\b#\u0010\u0018J\u0015\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\t¢\u0006\u0004\b%\u0010&J#\u0010'\u001a\u00020\u00102\n\u0010$\u001a\u0006\u0012\u0002\b\u00030\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u000b2\b\u0010)\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b*\u0010&J\r\u0010+\u001a\u00020\u0010¢\u0006\u0004\b+\u0010\u0018J#\u0010.\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u0010\u0018\u00010,2\u0006\u0010 \u001a\u00020\u001c¢\u0006\u0004\b.\u0010/R\u0016\u00100\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010!R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R$\u0010:\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R*\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u001e\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0019\u0010>\u0012\u0004\b?\u0010\u0018R\u0016\u0010A\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010!R\u001e\u0010D\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010CR*\u0010F\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010ER$\u0010K\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR$\u0010N\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8@@BX\u0080\u000e¢\u0006\f\u001a\u0004\bL\u0010H\"\u0004\bM\u0010JR\u0011\u0010P\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bO\u0010HR\u0011\u0010R\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bQ\u0010HR$\u0010U\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bS\u0010H\"\u0004\bT\u0010JR$\u0010X\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bV\u0010H\"\u0004\bW\u0010JR$\u0010[\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bY\u0010H\"\u0004\bZ\u0010JR$\u0010^\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\\\u0010H\"\u0004\b]\u0010JR$\u0010a\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b_\u0010H\"\u0004\b`\u0010JR\u0011\u0010c\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bb\u0010H¨\u0006e"}, m150671d2 = {"Landroidx/compose/runtime/RecomposeScopeImpl;", "Landroidx/compose/runtime/ScopeUpdateScope;", "Landroidx/compose/runtime/RecomposeScope;", "Landroidx/compose/runtime/RecomposeScopeOwner;", "owner", "<init>", "(Landroidx/compose/runtime/RecomposeScopeOwner;)V", "Landroidx/compose/runtime/DerivedState;", "Landroidx/collection/MutableScatterMap;", "", "dependencies", "", "f", "(Landroidx/compose/runtime/DerivedState;Landroidx/collection/MutableScatterMap;)Z", "Landroidx/compose/runtime/Composer;", "composer", "", "g", "(Landroidx/compose/runtime/Composer;)V", "value", "Landroidx/compose/runtime/InvalidationResult;", "s", "(Ljava/lang/Object;)Landroidx/compose/runtime/InvalidationResult;", "x", "()V", "e", "invalidate", "Lkotlin/Function2;", "", "block", "a", "(Lkotlin/jvm/functions/Function2;)V", "token", "I", "(I)V", "z", C13467f5.f100128o, "w", "(Ljava/lang/Object;)Z", "v", "(Landroidx/compose/runtime/DerivedState;Ljava/lang/Object;)V", C13748d.f101437j, "u", "y", "Lkotlin/Function1;", "Landroidx/compose/runtime/Composition;", "h", "(I)Lkotlin/jvm/functions/Function1;", "flags", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/RecomposeScopeOwner;", "Landroidx/compose/runtime/Anchor;", "c", "Landroidx/compose/runtime/Anchor;", "i", "()Landroidx/compose/runtime/Anchor;", "A", "(Landroidx/compose/runtime/Anchor;)V", "anchor", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function2;", "Landroidx/compose/runtime/tooling/RecomposeScopeObserver;", "Landroidx/compose/runtime/tooling/RecomposeScopeObserver;", "getObserver$annotations", "observer", "currentToken", "Landroidx/collection/MutableObjectIntMap;", "Landroidx/collection/MutableObjectIntMap;", "trackedInstances", "Landroidx/collection/MutableScatterMap;", "trackedDependencies", "o", "()Z", "F", "(Z)V", "rereading", TtmlNode.TAG_P, RequestConfiguration.MAX_AD_CONTENT_RATING_G, "skipped", "r", "valid", "j", "canRecompose", CampaignEx.JSON_KEY_AD_Q, "H", "used", CampaignEx.JSON_KEY_AD_K, "B", "defaultsInScope", "l", "C", "defaultsInvalid", C13832nb.f102296q, "E", "requiresRecompose", "m", "D", "forcedRecompose", "t", "isConditional", "Companion", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RecomposeScopeImpl implements ScopeUpdateScope, RecomposeScope {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j */
    public static final int f24878j = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int flags;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private RecomposeScopeOwner owner;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Anchor anchor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Function2 block;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private RecomposeScopeObserver observer;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int currentToken;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private MutableObjectIntMap trackedInstances;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private MutableScatterMap trackedDependencies;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/runtime/RecomposeScopeImpl$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/SlotWriter;", "slots", "", "Landroidx/compose/runtime/Anchor;", "anchors", "Landroidx/compose/runtime/RecomposeScopeOwner;", "newOwner", "", "a", "(Landroidx/compose/runtime/SlotWriter;Ljava/util/List;Landroidx/compose/runtime/RecomposeScopeOwner;)V", "Landroidx/compose/runtime/SlotTable;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/runtime/SlotTable;Ljava/util/List;)Z", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m15430a(SlotWriter slots, List anchors, RecomposeScopeOwner newOwner) {
            if (anchors.isEmpty()) {
                return;
            }
            int size = anchors.size();
            for (int i3 = 0; i3 < size; i3++) {
                Object objM15757b1 = slots.m15757b1((Anchor) anchors.get(i3), 0);
                RecomposeScopeImpl recomposeScopeImpl = objM15757b1 instanceof RecomposeScopeImpl ? (RecomposeScopeImpl) objM15757b1 : null;
                if (recomposeScopeImpl != null) {
                    recomposeScopeImpl.m15410e(newOwner);
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final boolean m15431b(SlotTable slots, List anchors) {
            if (anchors.isEmpty()) {
                return false;
            }
            int size = anchors.size();
            for (int i3 = 0; i3 < size; i3++) {
                Anchor anchor = (Anchor) anchors.get(i3);
                if (slots.m15585B(anchor) && (slots.m15587D(slots.m15590b(anchor), 0) instanceof RecomposeScopeImpl)) {
                    return true;
                }
            }
            return false;
        }
    }

    public RecomposeScopeImpl(RecomposeScopeOwner recomposeScopeOwner) {
        this.owner = recomposeScopeOwner;
    }

    /* JADX INFO: renamed from: F */
    private final void m15395F(boolean z2) {
        if (z2) {
            this.flags |= 32;
        } else {
            this.flags &= -33;
        }
    }

    /* JADX INFO: renamed from: G */
    private final void m15396G(boolean z2) {
        if (z2) {
            this.flags |= 16;
        } else {
            this.flags &= -17;
        }
    }

    /* JADX INFO: renamed from: f */
    private final boolean m15400f(DerivedState derivedState, MutableScatterMap mutableScatterMap) {
        Intrinsics.m151742h(derivedState, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
        SnapshotMutationPolicy snapshotMutationPolicyMo15200d = derivedState.mo15200d();
        if (snapshotMutationPolicyMo15200d == null) {
            snapshotMutationPolicyMo15200d = SnapshotStateKt.m15834q();
        }
        return !snapshotMutationPolicyMo15200d.mo8007a(derivedState.mo15201t().mo15203a(), mutableScatterMap.m2595d(derivedState));
    }

    /* JADX INFO: renamed from: o */
    private final boolean m15401o() {
        return (this.flags & 32) != 0;
    }

    /* JADX INFO: renamed from: A */
    public final void m15402A(Anchor anchor) {
        this.anchor = anchor;
    }

    /* JADX INFO: renamed from: B */
    public final void m15403B(boolean z2) {
        if (z2) {
            this.flags |= 2;
        } else {
            this.flags &= -3;
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m15404C(boolean z2) {
        if (z2) {
            this.flags |= 4;
        } else {
            this.flags &= -5;
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m15405D(boolean z2) {
        if (z2) {
            this.flags |= 64;
        } else {
            this.flags &= -65;
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m15406E(boolean z2) {
        if (z2) {
            this.flags |= 8;
        } else {
            this.flags &= -9;
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m15407H(boolean z2) {
        if (z2) {
            this.flags |= 1;
        } else {
            this.flags &= -2;
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m15408I(int token) {
        this.currentToken = token;
        m15396G(false);
    }

    @Override // androidx.compose.runtime.ScopeUpdateScope
    /* JADX INFO: renamed from: a */
    public void mo15409a(Function2 block) {
        this.block = block;
    }

    /* JADX INFO: renamed from: e */
    public final void m15410e(RecomposeScopeOwner owner) {
        this.owner = owner;
    }

    /* JADX INFO: renamed from: g */
    public final void m15411g(Composer composer) {
        Unit unit;
        Function2 function2 = this.block;
        RecomposeScopeObserver recomposeScopeObserver = this.observer;
        if (recomposeScopeObserver != null && function2 != null) {
            recomposeScopeObserver.m16901c(this);
            try {
                function2.invoke(composer, 1);
                return;
            } finally {
                recomposeScopeObserver.m16899a(this);
            }
        }
        if (function2 != null) {
            function2.invoke(composer, 1);
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            throw new IllegalStateException("Invalid restart scope");
        }
    }

    /* JADX INFO: renamed from: h */
    public final Function1 m15412h(final int token) {
        final MutableObjectIntMap mutableObjectIntMap = this.trackedInstances;
        if (mutableObjectIntMap == null || m15419p()) {
            return null;
        }
        Object[] objArr = mutableObjectIntMap.keys;
        int[] iArr = mutableObjectIntMap.values;
        long[] jArr = mutableObjectIntMap.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length = jArr.length - 2;
        if (length < 0) {
            return null;
        }
        int i3 = 0;
        while (true) {
            long j3 = jArr[i3];
            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i3 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((255 & j3) < 128) {
                        int i6 = (i3 << 3) + i5;
                        Object obj = objArr[i6];
                        if (iArr[i6] != token) {
                            return new Function1<Composition, Unit>() { // from class: androidx.compose.runtime.RecomposeScopeImpl$end$1$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m15432b(Composition composition) {
                                    if (this.f24887g.currentToken != token || !Intrinsics.m151739e(mutableObjectIntMap, this.f24887g.trackedInstances) || !(composition instanceof CompositionImpl)) {
                                        return;
                                    }
                                    MutableObjectIntMap mutableObjectIntMap2 = mutableObjectIntMap;
                                    int i7 = token;
                                    RecomposeScopeImpl recomposeScopeImpl = this.f24887g;
                                    long[] jArr2 = mutableObjectIntMap2.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
                                    int length2 = jArr2.length - 2;
                                    if (length2 < 0) {
                                        return;
                                    }
                                    int i8 = 0;
                                    while (true) {
                                        long j4 = jArr2[i8];
                                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i9 = 8 - ((~(i8 - length2)) >>> 31);
                                            for (int i10 = 0; i10 < i9; i10++) {
                                                if ((255 & j4) < 128) {
                                                    int i11 = (i8 << 3) + i10;
                                                    Object obj2 = mutableObjectIntMap2.keys[i11];
                                                    boolean z2 = mutableObjectIntMap2.values[i11] != i7;
                                                    if (z2) {
                                                        CompositionImpl compositionImpl = (CompositionImpl) composition;
                                                        compositionImpl.m15127L(obj2, recomposeScopeImpl);
                                                        if (obj2 instanceof DerivedState) {
                                                            compositionImpl.m15126K((DerivedState) obj2);
                                                            MutableScatterMap mutableScatterMap = recomposeScopeImpl.trackedDependencies;
                                                            if (mutableScatterMap != null) {
                                                                mutableScatterMap.m2514r(obj2);
                                                            }
                                                        }
                                                    }
                                                    if (z2) {
                                                        mutableObjectIntMap2.m2476q(i11);
                                                    }
                                                }
                                                j4 >>= 8;
                                            }
                                            if (i9 != 8) {
                                                return;
                                            }
                                        }
                                        if (i8 == length2) {
                                            return;
                                        } else {
                                            i8++;
                                        }
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m15432b((Composition) obj2);
                                    return Unit.f175455a;
                                }
                            };
                        }
                    }
                    j3 >>= 8;
                }
                if (i4 != 8) {
                    return null;
                }
            }
            if (i3 == length) {
                return null;
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Anchor getAnchor() {
        return this.anchor;
    }

    @Override // androidx.compose.runtime.RecomposeScope
    public void invalidate() {
        RecomposeScopeOwner recomposeScopeOwner = this.owner;
        if (recomposeScopeOwner != null) {
            recomposeScopeOwner.mo15132g(this, null);
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m15414j() {
        return this.block != null;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m15415k() {
        return (this.flags & 2) != 0;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m15416l() {
        return (this.flags & 4) != 0;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m15417m() {
        return (this.flags & 64) != 0;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m15418n() {
        return (this.flags & 8) != 0;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m15419p() {
        return (this.flags & 16) != 0;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m15420q() {
        return (this.flags & 1) != 0;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m15421r() {
        if (this.owner == null) {
            return false;
        }
        Anchor anchor = this.anchor;
        return anchor != null ? anchor.m14856b() : false;
    }

    /* JADX INFO: renamed from: s */
    public final InvalidationResult m15422s(Object value) {
        InvalidationResult invalidationResultMo15132g;
        RecomposeScopeOwner recomposeScopeOwner = this.owner;
        return (recomposeScopeOwner == null || (invalidationResultMo15132g = recomposeScopeOwner.mo15132g(this, value)) == null) ? InvalidationResult.IGNORED : invalidationResultMo15132g;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m15423t() {
        return this.trackedDependencies != null;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x006e A[LOOP:0: B:18:0x002f->B:32:0x006e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x0071 A[SYNTHETIC] */
    /* JADX INFO: renamed from: u */
    public final boolean m15424u(Object instances) {
        MutableScatterMap mutableScatterMap;
        if (instances == null || (mutableScatterMap = this.trackedDependencies) == null) {
            return true;
        }
        if (instances instanceof DerivedState) {
            return m15400f((DerivedState) instances, mutableScatterMap);
        }
        if (!(instances instanceof ScatterSet)) {
            return true;
        }
        ScatterSet scatterSet = (ScatterSet) instances;
        if (scatterSet.m2618f()) {
            Object[] objArr = scatterSet.elements;
            long[] jArr = scatterSet.metadata;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i3 = 0;
                while (true) {
                    long j3 = jArr[i3];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = 0; i5 < i4; i5++) {
                            if ((255 & j3) < 128) {
                                Object obj = objArr[(i3 << 3) + i5];
                                if (!(obj instanceof DerivedState) || m15400f((DerivedState) obj, mutableScatterMap)) {
                                    return true;
                                }
                            }
                            j3 >>= 8;
                        }
                        if (i4 == 8) {
                            if (i3 != length) {
                                i3++;
                            }
                        }
                    } else if (i3 != length) {
                        i3++;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: v */
    public final void m15425v(DerivedState instance, Object value) {
        MutableScatterMap mutableScatterMap = this.trackedDependencies;
        if (mutableScatterMap == null) {
            mutableScatterMap = new MutableScatterMap(0, 1, null);
            this.trackedDependencies = mutableScatterMap;
        }
        mutableScatterMap.m2516u(instance, value);
    }

    /* JADX INFO: renamed from: w */
    public final boolean m15426w(Object instance) {
        if (m15401o()) {
            return false;
        }
        MutableObjectIntMap mutableObjectIntMap = this.trackedInstances;
        if (mutableObjectIntMap == null) {
            mutableObjectIntMap = new MutableObjectIntMap(0, 1, null);
            this.trackedInstances = mutableObjectIntMap;
        }
        return mutableObjectIntMap.m2475p(instance, this.currentToken, -1) == this.currentToken;
    }

    /* JADX INFO: renamed from: x */
    public final void m15427x() {
        RecomposeScopeOwner recomposeScopeOwner = this.owner;
        if (recomposeScopeOwner != null) {
            recomposeScopeOwner.mo15129b(this);
        }
        this.owner = null;
        this.trackedInstances = null;
        this.trackedDependencies = null;
        RecomposeScopeObserver recomposeScopeObserver = this.observer;
        if (recomposeScopeObserver != null) {
            recomposeScopeObserver.m16900b(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0055 A[LOOP:0: B:10:0x001b->B:23:0x0055, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0058 A[EDGE_INSN: B:31:0x0058->B:24:0x0058 BREAK  A[LOOP:0: B:10:0x001b->B:23:0x0055], SYNTHETIC] */
    /* JADX INFO: renamed from: y */
    public final void m15428y() {
        MutableObjectIntMap mutableObjectIntMap;
        RecomposeScopeOwner recomposeScopeOwner = this.owner;
        if (recomposeScopeOwner == null || (mutableObjectIntMap = this.trackedInstances) == null) {
            return;
        }
        m15395F(true);
        try {
            Object[] objArr = mutableObjectIntMap.keys;
            int[] iArr = mutableObjectIntMap.values;
            long[] jArr = mutableObjectIntMap.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i3 = 0;
                while (true) {
                    long j3 = jArr[i3];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i3 != length) {
                            break;
                            break;
                        }
                        i3++;
                    } else {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = 0; i5 < i4; i5++) {
                            if ((255 & j3) < 128) {
                                int i6 = (i3 << 3) + i5;
                                Object obj = objArr[i6];
                                int i7 = iArr[i6];
                                recomposeScopeOwner.mo15128a(obj);
                            }
                            j3 >>= 8;
                        }
                        if (i4 != 8) {
                            break;
                        } else if (i3 != length) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
            }
        } finally {
            m15395F(false);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m15429z() {
        m15396G(true);
    }
}
