package androidx.compose.runtime;

import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSetKt;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13467f5;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0086\u0001\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a/\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u0011\u001a\u00020\t*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001b\u0010\u0013\u001a\u00020\t*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0013\u0010\u0012\u001a-\u0010\u0018\u001a\u00020\t*\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a3\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d\"\u0004\b\u0000\u0010\u001a\"\b\b\u0001\u0010\u001b*\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001a\u0010\u001e\u001a!\u0010\"\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\"\u0010#\u001a!\u0010$\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\u0003H\u0002¢\u0006\u0004\b$\u0010#\u001a3\u0010(\u001a\u00020\t*\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\u00032\u0006\u0010&\u001a\u00020%2\b\u0010'\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b(\u0010)\u001a+\u0010,\u001a\u0004\u0018\u00010 *\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u0003H\u0002¢\u0006\u0004\b,\u0010-\u001a#\u0010.\u001a\u0004\u0018\u00010 *\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\u0003H\u0002¢\u0006\u0004\b.\u0010/\u001a)\u00100\u001a\u00020\t*\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u0003H\u0002¢\u0006\u0004\b0\u00101\u001a/\u00102\u001a\b\u0012\u0004\u0012\u00020 0\u001f*\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u0003H\u0002¢\u0006\u0004\b2\u00103\u001a\u0013\u00104\u001a\u00020\u0003*\u00020\u0000H\u0002¢\u0006\u0004\b4\u00105\u001a\u0013\u00106\u001a\u00020\u0000*\u00020\u0003H\u0002¢\u0006\u0004\b6\u00107\u001a#\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160;*\u0002082\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b<\u0010=\u001a#\u0010@\u001a\u00020\u0003*\u00020>2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010?\u001a\u00020\u0003H\u0002¢\u0006\u0004\b@\u0010A\u001a+\u0010E\u001a\u00020\u0003*\u00020>2\u0006\u0010B\u001a\u00020\u00032\u0006\u0010C\u001a\u00020\u00032\u0006\u0010D\u001a\u00020\u0003H\u0002¢\u0006\u0004\bE\u0010F\u001a\u0017\u0010H\u001a\u00020\t2\u0006\u0010G\u001a\u00020\u0000H\u0000¢\u0006\u0004\bH\u0010I\u001a\u0017\u0010L\u001a\u00020K2\u0006\u0010J\u001a\u00020\u0007H\u0000¢\u0006\u0004\bL\u0010M\u001a\u0017\u0010N\u001a\u00020\t2\u0006\u0010J\u001a\u00020\u0007H\u0000¢\u0006\u0004\bN\u0010O\"\u001e\u0010S\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bB\u0010Q\u0012\u0004\bR\u0010\r\" \u0010X\u001a\u00020\u00168\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bC\u0010T\u0012\u0004\bW\u0010\r\u001a\u0004\bU\u0010V\" \u0010\\\u001a\u00020\u00168\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bY\u0010T\u0012\u0004\b[\u0010\r\u001a\u0004\bZ\u0010V\" \u0010`\u001a\u00020\u00168\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b]\u0010T\u0012\u0004\b_\u0010\r\u001a\u0004\b^\u0010V\" \u0010d\u001a\u00020\u00168\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\ba\u0010T\u0012\u0004\bc\u0010\r\u001a\u0004\bb\u0010V\" \u0010h\u001a\u00020\u00168\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\be\u0010T\u0012\u0004\bg\u0010\r\u001a\u0004\bf\u0010V\" \u0010l\u001a\u00020\u00168\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bi\u0010T\u0012\u0004\bk\u0010\r\u001a\u0004\bj\u0010V\"\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00020 0m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010o\"\u0018\u0010s\u001a\u00020\u0000*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bq\u0010r\"\u0018\u0010s\u001a\u00020\u0000*\u00020>8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bt\u0010u\"\u0018\u0010y\u001a\u00020\u0016*\u00020v8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bw\u0010x¨\u0006z"}, m150671d2 = {"", "J", "()Z", "", C14170v8.h.f104159W, "dirty1", "dirty2", "", "info", "", "S", "(IIILjava/lang/String;)V", "R", "()V", "Landroidx/compose/runtime/SlotWriter;", "Landroidx/compose/runtime/RememberManager;", "rememberManager", "M", "(Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V", "u", "group", "index", "", "data", "N", "(Landroidx/compose/runtime/SlotWriter;IILjava/lang/Object;)V", "K", "V", "initialCapacity", "Landroidx/compose/runtime/MutableScatterMultiMap;", "(I)Landroidx/collection/MutableScatterMap;", "", "Landroidx/compose/runtime/Invalidation;", "location", "y", "(Ljava/util/List;I)I", "x", "Landroidx/compose/runtime/RecomposeScopeImpl;", "scope", C13467f5.f100128o, RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Ljava/util/List;ILandroidx/compose/runtime/RecomposeScopeImpl;Ljava/lang/Object;)V", "start", TtmlNode.END, "z", "(Ljava/util/List;II)Landroidx/compose/runtime/Invalidation;", "O", "(Ljava/util/List;I)Landroidx/compose/runtime/Invalidation;", "P", "(Ljava/util/List;II)V", "w", "(Ljava/util/List;II)Ljava/util/List;", TtmlNode.TAG_P, "(Z)I", "o", "(I)Z", "Landroidx/compose/runtime/SlotTable;", "Landroidx/compose/runtime/Anchor;", "anchor", "", CampaignEx.JSON_KEY_AD_Q, "(Landroidx/compose/runtime/SlotTable;Landroidx/compose/runtime/Anchor;)Ljava/util/List;", "Landroidx/compose/runtime/SlotReader;", "root", "v", "(Landroidx/compose/runtime/SlotReader;II)I", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "common", "L", "(Landroidx/compose/runtime/SlotReader;III)I", "value", "Q", "(Z)V", PglCryptUtils.KEY_MESSAGE, "", "t", "(Ljava/lang/String;)Ljava/lang/Void;", "s", "(Ljava/lang/String;)V", "Landroidx/compose/runtime/CompositionTracer;", "Landroidx/compose/runtime/CompositionTracer;", "getCompositionTracer$annotations", "compositionTracer", "Ljava/lang/Object;", "B", "()Ljava/lang/Object;", "getInvocation$annotations", "invocation", "c", "D", "getProvider$annotations", IronSourceConstants.EVENTS_PROVIDER, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "A", "getCompositionLocalMap$annotations", "compositionLocalMap", "e", "getProviderValues", "getProviderValues$annotations", "providerValues", "f", "E", "getProviderMaps$annotations", "providerMaps", "g", "F", "getReference$annotations", "reference", "Ljava/util/Comparator;", "h", "Ljava/util/Comparator;", "InvalidationLocationAscending", "I", "(Landroidx/compose/runtime/SlotWriter;)Z", "isAfterFirstChild", "H", "(Landroidx/compose/runtime/SlotReader;)Z", "Landroidx/compose/runtime/KeyInfo;", "C", "(Landroidx/compose/runtime/KeyInfo;)Ljava/lang/Object;", "joinedKey", "runtime_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ComposerKt {

    /* JADX INFO: renamed from: a */
    private static CompositionTracer f24667a;

    /* JADX INFO: renamed from: b */
    private static final Object f24668b = new OpaqueKey(IronSourceConstants.EVENTS_PROVIDER);

    /* JADX INFO: renamed from: c */
    private static final Object f24669c = new OpaqueKey(IronSourceConstants.EVENTS_PROVIDER);

    /* JADX INFO: renamed from: d */
    private static final Object f24670d = new OpaqueKey("compositionLocalMap");

    /* JADX INFO: renamed from: e */
    private static final Object f24671e = new OpaqueKey("providerValues");

    /* JADX INFO: renamed from: f */
    private static final Object f24672f = new OpaqueKey("providers");

    /* JADX INFO: renamed from: g */
    private static final Object f24673g = new OpaqueKey("reference");

    /* JADX INFO: renamed from: h */
    private static final Comparator f24674h = new Comparator() { // from class: androidx.compose.runtime.b
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComposerKt.m15080b((Invalidation) obj, (Invalidation) obj2);
        }
    };

    /* JADX INFO: renamed from: A */
    public static final Object m15060A() {
        return f24670d;
    }

    /* JADX INFO: renamed from: B */
    public static final Object m15061B() {
        return f24668b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static final Object m15062C(KeyInfo keyInfo) {
        return keyInfo.getObjectKey() != null ? new JoinedKey(Integer.valueOf(keyInfo.getCom.ironsource.v8.h.W java.lang.String()), keyInfo.getObjectKey()) : Integer.valueOf(keyInfo.getCom.ironsource.v8.h.W java.lang.String());
    }

    /* JADX INFO: renamed from: D */
    public static final Object m15063D() {
        return f24669c;
    }

    /* JADX INFO: renamed from: E */
    public static final Object m15064E() {
        return f24672f;
    }

    /* JADX INFO: renamed from: F */
    public static final Object m15065F() {
        return f24673g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final void m15066G(List list, int i3, RecomposeScopeImpl recomposeScopeImpl, Object obj) {
        int iM15103y = m15103y(list, i3);
        if (iM15103y < 0) {
            int i4 = -(iM15103y + 1);
            if (!(obj instanceof DerivedState)) {
                obj = null;
            }
            list.add(i4, new Invalidation(recomposeScopeImpl, i3, obj));
            return;
        }
        Invalidation invalidation = (Invalidation) list.get(iM15103y);
        if (!(obj instanceof DerivedState)) {
            invalidation.m15270e(null);
            return;
        }
        Object objM15266a = invalidation.getCom.ironsource.mediationsdk.d.j java.lang.String();
        if (objM15266a == null) {
            invalidation.m15270e(obj);
        } else if (objM15266a instanceof MutableScatterSet) {
            ((MutableScatterSet) objM15266a).m2535i(obj);
        } else {
            invalidation.m15270e(ScatterSetKt.m2623b(objM15266a, obj));
        }
    }

    /* JADX INFO: renamed from: H */
    public static final boolean m15067H(SlotReader slotReader) {
        return slotReader.getCurrent() > slotReader.getParent() + 1;
    }

    /* JADX INFO: renamed from: I */
    public static final boolean m15068I(SlotWriter slotWriter) {
        return slotWriter.getCurrentGroup() > slotWriter.getParent() + 1;
    }

    /* JADX INFO: renamed from: J */
    public static final boolean m15069J() {
        CompositionTracer compositionTracer = f24667a;
        return compositionTracer != null && compositionTracer.m15188a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final MutableScatterMap m15070K(int i3) {
        return MutableScatterMultiMap.m15331b(new MutableScatterMap(i3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static final int m15071L(SlotReader slotReader, int i3, int i4, int i5) {
        if (i3 == i4) {
            return i3;
        }
        if (i3 == i5 || i4 == i5) {
            return i5;
        }
        if (slotReader.m15551P(i3) == i4) {
            return i4;
        }
        if (slotReader.m15551P(i4) == i3) {
            return i3;
        }
        if (slotReader.m15551P(i3) == slotReader.m15551P(i4)) {
            return slotReader.m15551P(i3);
        }
        int iM15100v = m15100v(slotReader, i3, i5);
        int iM15100v2 = m15100v(slotReader, i4, i5);
        int i6 = iM15100v - iM15100v2;
        for (int i7 = 0; i7 < i6; i7++) {
            i3 = slotReader.m15551P(i3);
        }
        int i8 = iM15100v2 - iM15100v;
        for (int i9 = 0; i9 < i8; i9++) {
            i4 = slotReader.m15551P(i4);
        }
        while (i3 != i4) {
            i3 = slotReader.m15551P(i3);
            i4 = slotReader.m15551P(i4);
        }
        return i3;
    }

    /* JADX INFO: renamed from: M */
    public static final void m15072M(SlotWriter slotWriter, RememberManager rememberManager) {
        int iM15765g0;
        int iM15681Q = slotWriter.m15681Q(slotWriter.groups, slotWriter.m15701j0(slotWriter.getCurrentGroup() + slotWriter.m15774m0(slotWriter.getCurrentGroup())));
        for (int iM15681Q2 = slotWriter.m15681Q(slotWriter.groups, slotWriter.m15701j0(slotWriter.getCurrentGroup())); iM15681Q2 < iM15681Q; iM15681Q2++) {
            Object obj = slotWriter.slots[slotWriter.m15683R(iM15681Q2)];
            int iM15735F = -1;
            if (obj instanceof ComposeNodeLifecycleCallback) {
                rememberManager.mo15151d((ComposeNodeLifecycleCallback) obj, slotWriter.m15765g0() - iM15681Q2, -1, -1);
            }
            if (obj instanceof RememberObserverHolder) {
                int iM15765g1 = slotWriter.m15765g0() - iM15681Q2;
                RememberObserverHolder rememberObserverHolder = (RememberObserverHolder) obj;
                Anchor after = rememberObserverHolder.getAfter();
                if (after == null || !after.m14856b()) {
                    iM15765g0 = -1;
                } else {
                    iM15735F = slotWriter.m15735F(after);
                    iM15765g0 = slotWriter.m15765g0() - slotWriter.m15762e1(iM15735F);
                }
                rememberManager.mo15150c(rememberObserverHolder.getWrapped(), iM15765g1, iM15735F, iM15765g0);
            }
            if (obj instanceof RecomposeScopeImpl) {
                ((RecomposeScopeImpl) obj).m15427x();
            }
        }
        slotWriter.m15741O0();
    }

    /* JADX INFO: renamed from: N */
    private static final void m15073N(SlotWriter slotWriter, int i3, int i4, Object obj) {
        if (obj == slotWriter.m15745U0(i3, i4, Composer.INSTANCE.m14946a())) {
            return;
        }
        m15097s("Slot table is out of sync");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public static final Invalidation m15074O(List list, int i3) {
        int iM15103y = m15103y(list, i3);
        if (iM15103y >= 0) {
            return (Invalidation) list.remove(iM15103y);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static final void m15075P(List list, int i3, int i4) {
        int iM15102x = m15102x(list, i3);
        while (iM15102x < list.size() && ((Invalidation) list.get(iM15102x)).getLocation() < i4) {
            list.remove(iM15102x);
        }
    }

    /* JADX INFO: renamed from: Q */
    public static final void m15076Q(boolean z2) {
        if (z2) {
            return;
        }
        m15097s("Check failed");
    }

    /* JADX INFO: renamed from: R */
    public static final void m15077R() {
        CompositionTracer compositionTracer = f24667a;
        if (compositionTracer != null) {
            compositionTracer.m15190c();
        }
    }

    /* JADX INFO: renamed from: S */
    public static final void m15078S(int i3, int i4, int i5, String str) {
        CompositionTracer compositionTracer = f24667a;
        if (compositionTracer != null) {
            compositionTracer.m15189b(i3, i4, i5, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final int m15080b(Invalidation invalidation, Invalidation invalidation2) {
        return Intrinsics.m151746l(invalidation.getLocation(), invalidation2.getLocation());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final boolean m15093o(int i3) {
        return i3 != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final int m15094p(boolean z2) {
        return z2 ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final List m15095q(SlotTable slotTable, Anchor anchor) {
        ArrayList arrayList = new ArrayList();
        SlotReader slotReaderM15606z = slotTable.m15606z();
        try {
            m15096r(slotReaderM15606z, arrayList, slotTable.m15590b(anchor));
            Unit unit = Unit.f175455a;
            return arrayList;
        } finally {
            slotReaderM15606z.m15560d();
        }
    }

    /* JADX INFO: renamed from: r */
    private static final void m15096r(SlotReader slotReader, List list, int i3) {
        if (slotReader.m15547J(i3)) {
            list.add(slotReader.m15549L(i3));
            return;
        }
        int iM15542E = i3 + 1;
        int iM15542E2 = i3 + slotReader.m15542E(i3);
        while (iM15542E < iM15542E2) {
            m15096r(slotReader, list, iM15542E);
            iM15542E += slotReader.m15542E(iM15542E);
        }
    }

    /* JADX INFO: renamed from: s */
    public static final void m15097s(String str) {
        throw new ComposeRuntimeError("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    /* JADX INFO: renamed from: t */
    public static final Void m15098t(String str) {
        throw new ComposeRuntimeError("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    /* JADX INFO: renamed from: u */
    public static final void m15099u(SlotWriter slotWriter, RememberManager rememberManager) {
        int iM15735F;
        int iM15765g0;
        int currentGroup = slotWriter.getCurrentGroup();
        int currentGroupEnd = slotWriter.getCurrentGroupEnd();
        while (currentGroup < currentGroupEnd) {
            Object objM15732D0 = slotWriter.m15732D0(currentGroup);
            if (objM15732D0 instanceof ComposeNodeLifecycleCallback) {
                rememberManager.mo15149b((ComposeNodeLifecycleCallback) objM15732D0, slotWriter.m15765g0() - slotWriter.m15766g1(currentGroup), -1, -1);
            }
            int iM15692c1 = slotWriter.m15692c1(slotWriter.groups, slotWriter.m15701j0(currentGroup));
            int i3 = currentGroup + 1;
            int iM15681Q = slotWriter.m15681Q(slotWriter.groups, slotWriter.m15701j0(i3));
            for (int i4 = iM15692c1; i4 < iM15681Q; i4++) {
                int i5 = i4 - iM15692c1;
                Object obj = slotWriter.slots[slotWriter.m15683R(i4)];
                if (obj instanceof RememberObserverHolder) {
                    RememberObserverHolder rememberObserverHolder = (RememberObserverHolder) obj;
                    RememberObserver wrapped = rememberObserverHolder.getWrapped();
                    if (!(wrapped instanceof ReusableRememberObserver)) {
                        m15073N(slotWriter, currentGroup, i5, obj);
                        int iM15765g1 = slotWriter.m15765g0() - i5;
                        Anchor after = rememberObserverHolder.getAfter();
                        if (after == null || !after.m14856b()) {
                            iM15735F = -1;
                            iM15765g0 = -1;
                        } else {
                            iM15735F = slotWriter.m15735F(after);
                            iM15765g0 = slotWriter.m15765g0() - slotWriter.m15762e1(iM15735F);
                        }
                        rememberManager.mo15150c(wrapped, iM15765g1, iM15735F, iM15765g0);
                    }
                } else if (obj instanceof RecomposeScopeImpl) {
                    m15073N(slotWriter, currentGroup, i5, obj);
                    ((RecomposeScopeImpl) obj).m15427x();
                }
            }
            currentGroup = i3;
        }
    }

    /* JADX INFO: renamed from: v */
    private static final int m15100v(SlotReader slotReader, int i3, int i4) {
        int i5 = 0;
        while (i3 > 0 && i3 != i4) {
            i3 = slotReader.m15551P(i3);
            i5++;
        }
        return i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final List m15101w(List list, int i3, int i4) {
        ArrayList arrayList = new ArrayList();
        for (int iM15102x = m15102x(list, i3); iM15102x < list.size(); iM15102x++) {
            Invalidation invalidation = (Invalidation) list.get(iM15102x);
            if (invalidation.getLocation() >= i4) {
                break;
            }
            arrayList.add(invalidation);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: x */
    private static final int m15102x(List list, int i3) {
        int iM15103y = m15103y(list, i3);
        return iM15103y < 0 ? -(iM15103y + 1) : iM15103y;
    }

    /* JADX INFO: renamed from: y */
    private static final int m15103y(List list, int i3) {
        int size = list.size() - 1;
        int i4 = 0;
        while (i4 <= size) {
            int i5 = (i4 + size) >>> 1;
            int iM151746l = Intrinsics.m151746l(((Invalidation) list.get(i5)).getLocation(), i3);
            if (iM151746l < 0) {
                i4 = i5 + 1;
            } else {
                if (iM151746l <= 0) {
                    return i5;
                }
                size = i5 - 1;
            }
        }
        return -(i4 + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static final Invalidation m15104z(List list, int i3, int i4) {
        int iM15102x = m15102x(list, i3);
        if (iM15102x >= list.size()) {
            return null;
        }
        Invalidation invalidation = (Invalidation) list.get(iM15102x);
        if (invalidation.getLocation() < i4) {
            return invalidation;
        }
        return null;
    }
}
