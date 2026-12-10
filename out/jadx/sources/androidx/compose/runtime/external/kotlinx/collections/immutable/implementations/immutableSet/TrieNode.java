package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet;

import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b*\b\u0000\u0018\u0000 K*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001mB)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005¢\u0006\u0004\b\t\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001b\u001a\u00020\u00032\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ3\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001b\u001a\u00020\u00032\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010 J?\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00028\u00002\u0006\u0010$\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b%\u0010&J5\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00028\u00002\u0006\u0010$\u001a\u00020\u0003H\u0002¢\u0006\u0004\b'\u0010(J=\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00028\u00002\u0006\u0010$\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b)\u0010&JG\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00028\u00002\u0006\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00028\u00002\u0006\u0010$\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b.\u0010/J%\u00101\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u00100\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b1\u00102J-\u00103\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u00100\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b3\u00104J\u001d\u00106\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u00105\u001a\u00020\u0003H\u0002¢\u0006\u0004\b6\u0010\u0014J%\u00107\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u00105\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0004\b9\u0010:J\u001d\u0010;\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0004\b;\u0010<J)\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0015\u001a\u00028\u00002\n\u0010>\u001a\u0006\u0012\u0002\b\u00030=H\u0002¢\u0006\u0004\b?\u0010@J\u001d\u0010A\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0004\bA\u0010<J)\u0010B\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0015\u001a\u00028\u00002\n\u0010>\u001a\u0006\u0012\u0002\b\u00030=H\u0002¢\u0006\u0004\bB\u0010@J3\u0010F\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010E\u001a\u00020D2\u0006\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\bF\u0010GJ/\u0010H\u001a\u0004\u0018\u00010\u00022\f\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010E\u001a\u00020D2\u0006\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\bH\u0010IJ/\u0010J\u001a\u0004\u0018\u00010\u00022\f\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010E\u001a\u00020D2\u0006\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\bJ\u0010IJ\u000f\u0010K\u001a\u00020\u0003H\u0002¢\u0006\u0004\bK\u0010LJ\u001d\u0010M\u001a\u00020\r2\f\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002¢\u0006\u0004\bM\u0010NJ\u0017\u0010O\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0000¢\u0006\u0004\bO\u0010PJ%\u00105\u001a\u00020\r2\u0006\u0010Q\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010$\u001a\u00020\u0003¢\u0006\u0004\b5\u0010RJ=\u0010S\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010$\u001a\u00020\u00032\u0006\u0010E\u001a\u00020D2\n\u0010>\u001a\u0006\u0012\u0002\b\u00030=¢\u0006\u0004\bS\u0010TJ9\u0010U\u001a\u0004\u0018\u00010\u00022\f\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010$\u001a\u00020\u00032\u0006\u0010E\u001a\u00020D2\n\u0010>\u001a\u0006\u0012\u0002\b\u00030=¢\u0006\u0004\bU\u0010VJ9\u0010\u0001\u001a\u0004\u0018\u00010\u00022\f\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010$\u001a\u00020\u00032\u0006\u0010E\u001a\u00020D2\n\u0010>\u001a\u0006\u0012\u0002\b\u00030=¢\u0006\u0004\b\u0001\u0010VJ#\u0010W\u001a\u00020\r2\f\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010$\u001a\u00020\u0003¢\u0006\u0004\bW\u0010XJ+\u0010Y\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010Q\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010$\u001a\u00020\u0003¢\u0006\u0004\bY\u0010ZJ7\u0010[\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010Q\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010$\u001a\u00020\u00032\n\u0010>\u001a\u0006\u0012\u0002\b\u00030=¢\u0006\u0004\b[\u0010\\J+\u0010]\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010Q\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010$\u001a\u00020\u0003¢\u0006\u0004\b]\u0010ZJ7\u0010^\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010Q\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010$\u001a\u00020\u00032\n\u0010>\u001a\u0006\u0012\u0002\b\u00030=¢\u0006\u0004\b^\u0010\\R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010\u0013\u001a\u0004\b`\u0010L\"\u0004\ba\u0010bR*\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010l¨\u0006n"}, m150671d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "E", "", "", "bitmap", "", "buffer", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;", "ownedBy", "<init>", "(I[Ljava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)V", "(I[Ljava/lang/Object;)V", "positionMask", "", "o", "(I)Z", "index", CampaignEx.JSON_KEY_AD_K, "(I)Ljava/lang/Object;", "I", "(I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "element", "c", "(ILjava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "owner", "v", "(ILjava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "nodeIndex", "newNode", "L", "(ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "H", "(ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "elementIndex", "newElementHash", "newElement", "shift", "r", "(IILjava/lang/Object;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "s", "(IILjava/lang/Object;I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "C", "elementHash1", "element1", "elementHash2", "element2", CampaignEx.JSON_KEY_AD_Q, "(ILjava/lang/Object;ILjava/lang/Object;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "cellIndex", "K", "(II)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "F", "(IILandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "i", "h", "A", "(ILandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "f", "(Ljava/lang/Object;)Z", "e", "(Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSetBuilder;", "mutator", "w", "(Ljava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSetBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "g", "y", "otherNode", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/DeltaCounter;", "intersectionSizeRef", "x", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/DeltaCounter;Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "B", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/DeltaCounter;Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Ljava/lang/Object;", "z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()I", "l", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;)Z", TtmlNode.TAG_P, "(I)I", "elementHash", "(ILjava/lang/Object;I)Z", "u", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/DeltaCounter;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSetBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/DeltaCounter;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSetBuilder;)Ljava/lang/Object;", "j", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;I)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ILjava/lang/Object;I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "t", "(ILjava/lang/Object;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSetBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "J", "D", "a", "m", "setBitmap", "(I)V", "[Ljava/lang/Object;", C13832nb.f102296q, "()[Ljava/lang/Object;", "setBuffer", "([Ljava/lang/Object;)V", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;", "getOwnedBy", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;", "setOwnedBy", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)V", "Companion", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TrieNode<E> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e */
    public static final int f25366e = 8;

    /* JADX INFO: renamed from: f */
    private static final TrieNode f25367f = new TrieNode(0, new Object[0]);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int bitmap;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Object[] buffer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private MutabilityOwnership ownedBy;

    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "", "EMPTY", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "a", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final TrieNode m16382a() {
            return TrieNode.f25367f;
        }
    }

    public TrieNode(int i3, Object[] objArr) {
        this(i3, objArr, null);
    }

    public TrieNode(int i3, Object[] objArr, MutabilityOwnership mutabilityOwnership) {
        this.bitmap = i3;
        this.buffer = objArr;
        this.ownedBy = mutabilityOwnership;
    }

    /* JADX INFO: renamed from: A */
    private final TrieNode m16344A(int i3, MutabilityOwnership owner) {
        if (this.ownedBy != owner) {
            return new TrieNode(0, TrieNodeKt.m16396e(this.buffer, i3), owner);
        }
        this.buffer = TrieNodeKt.m16396e(this.buffer, i3);
        return this;
    }

    /* JADX INFO: renamed from: B */
    private final Object m16345B(TrieNode otherNode, DeltaCounter intersectionSizeRef, MutabilityOwnership owner) {
        if (this == otherNode) {
            intersectionSizeRef.m16443b(this.buffer.length);
            return this;
        }
        Object[] objArr = Intrinsics.m151739e(owner, this.ownedBy) ? this.buffer : new Object[Math.min(this.buffer.length, otherNode.buffer.length)];
        Object[] objArr2 = this.buffer;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= objArr2.length) {
                break;
            }
            CommonFunctionsKt.m16441a(i4 <= i3);
            if (otherNode.m16356f(objArr2[i3])) {
                objArr[i4] = objArr2[i3];
                i4++;
                CommonFunctionsKt.m16441a(i4 <= objArr.length);
            }
            i3++;
        }
        intersectionSizeRef.m16443b(i4);
        if (i4 == 0) {
            return f25367f;
        }
        if (i4 == 1) {
            return objArr[0];
        }
        if (i4 == this.buffer.length) {
            return this;
        }
        if (i4 == otherNode.buffer.length) {
            return otherNode;
        }
        if (i4 == objArr.length) {
            return new TrieNode(0, objArr, owner);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, i4);
        Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
        return new TrieNode(0, objArrCopyOf, owner);
    }

    /* JADX INFO: renamed from: C */
    private final TrieNode m16346C(int elementIndex, int newElementHash, Object newElement, int shift, MutabilityOwnership owner) {
        if (this.ownedBy == owner) {
            this.buffer[elementIndex] = m16363r(elementIndex, newElementHash, newElement, shift, owner);
            return this;
        }
        Object[] objArr = this.buffer;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.m151743i(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[elementIndex] = m16363r(elementIndex, newElementHash, newElement, shift, owner);
        return new TrieNode(this.bitmap, objArrCopyOf, owner);
    }

    /* JADX INFO: renamed from: F */
    private final TrieNode m16347F(int cellIndex, int positionMask, MutabilityOwnership owner) {
        if (this.ownedBy != owner) {
            return new TrieNode(positionMask ^ this.bitmap, TrieNodeKt.m16396e(this.buffer, cellIndex), owner);
        }
        this.buffer = TrieNodeKt.m16396e(this.buffer, cellIndex);
        this.bitmap ^= positionMask;
        return this;
    }

    /* JADX INFO: renamed from: H */
    private final TrieNode m16348H(int nodeIndex, TrieNode newNode, MutabilityOwnership owner) {
        Object[] objArr = newNode.buffer;
        Object obj = newNode;
        if (objArr.length == 1) {
            Object obj2 = objArr[0];
            obj = newNode;
            if (!(obj2 instanceof TrieNode)) {
                if (this.buffer.length == 1) {
                    newNode.bitmap = this.bitmap;
                    return newNode;
                }
                obj = obj2;
            }
        }
        if (this.ownedBy == owner) {
            this.buffer[nodeIndex] = obj;
            return this;
        }
        Object[] objArr2 = this.buffer;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
        Intrinsics.m151743i(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[nodeIndex] = obj;
        return new TrieNode(this.bitmap, objArrCopyOf, owner);
    }

    /* JADX INFO: renamed from: I */
    private final TrieNode m16349I(int index) {
        Object obj = this.buffer[index];
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode>");
        return (TrieNode) obj;
    }

    /* JADX INFO: renamed from: K */
    private final TrieNode m16350K(int cellIndex, int positionMask) {
        return new TrieNode(positionMask ^ this.bitmap, TrieNodeKt.m16396e(this.buffer, cellIndex));
    }

    /* JADX INFO: renamed from: L */
    private final TrieNode m16351L(int nodeIndex, TrieNode newNode) {
        Object[] objArr = newNode.buffer;
        Object obj = newNode;
        if (objArr.length == 1) {
            Object obj2 = objArr[0];
            obj = newNode;
            if (!(obj2 instanceof TrieNode)) {
                if (this.buffer.length == 1) {
                    newNode.bitmap = this.bitmap;
                    return newNode;
                }
                obj = obj2;
            }
        }
        Object[] objArr2 = this.buffer;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
        Intrinsics.m151743i(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[nodeIndex] = obj;
        return new TrieNode(this.bitmap, objArrCopyOf);
    }

    /* JADX INFO: renamed from: c */
    private final TrieNode m16353c(int positionMask, Object element) {
        return new TrieNode(positionMask | this.bitmap, TrieNodeKt.m16394c(this.buffer, m16379p(positionMask), element));
    }

    /* JADX INFO: renamed from: d */
    private final int m16354d() {
        if (this.bitmap == 0) {
            return this.buffer.length;
        }
        int iM16354d = 0;
        for (Object obj : this.buffer) {
            iM16354d += obj instanceof TrieNode ? ((TrieNode) obj).m16354d() : 1;
        }
        return iM16354d;
    }

    /* JADX INFO: renamed from: e */
    private final TrieNode m16355e(Object element) {
        return m16356f(element) ? this : new TrieNode(0, TrieNodeKt.m16394c(this.buffer, 0, element));
    }

    /* JADX INFO: renamed from: f */
    private final boolean m16356f(Object element) {
        return ArraysKt.m150978h0(this.buffer, element);
    }

    /* JADX INFO: renamed from: g */
    private final TrieNode m16357g(Object element) {
        int iD0 = ArraysKt.m150928D0(this.buffer, element);
        return iD0 != -1 ? m16358h(iD0) : this;
    }

    /* JADX INFO: renamed from: h */
    private final TrieNode m16358h(int i3) {
        return new TrieNode(0, TrieNodeKt.m16396e(this.buffer, i3));
    }

    /* JADX INFO: renamed from: k */
    private final Object m16359k(int index) {
        return this.buffer[index];
    }

    /* JADX INFO: renamed from: l */
    private final boolean m16360l(TrieNode otherNode) {
        if (this == otherNode) {
            return true;
        }
        if (this.bitmap != otherNode.bitmap) {
            return false;
        }
        int length = this.buffer.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (this.buffer[i3] != otherNode.buffer[i3]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    private final boolean m16361o(int positionMask) {
        return (positionMask & this.bitmap) == 0;
    }

    /* JADX INFO: renamed from: q */
    private final TrieNode m16362q(int elementHash1, Object element1, int elementHash2, Object element2, int shift, MutabilityOwnership owner) {
        if (shift > 30) {
            return new TrieNode(0, new Object[]{element1, element2}, owner);
        }
        int iM16395d = TrieNodeKt.m16395d(elementHash1, shift);
        int iM16395d2 = TrieNodeKt.m16395d(elementHash2, shift);
        if (iM16395d != iM16395d2) {
            return new TrieNode((1 << iM16395d) | (1 << iM16395d2), iM16395d < iM16395d2 ? new Object[]{element1, element2} : new Object[]{element2, element1}, owner);
        }
        return new TrieNode(1 << iM16395d, new Object[]{m16362q(elementHash1, element1, elementHash2, element2, shift + 5, owner)}, owner);
    }

    /* JADX INFO: renamed from: r */
    private final TrieNode m16363r(int elementIndex, int newElementHash, Object newElement, int shift, MutabilityOwnership owner) {
        Object objM16359k = m16359k(elementIndex);
        return m16362q(objM16359k != null ? objM16359k.hashCode() : 0, objM16359k, newElementHash, newElement, shift + 5, owner);
    }

    /* JADX INFO: renamed from: s */
    private final TrieNode m16364s(int elementIndex, int newElementHash, Object newElement, int shift) {
        Object[] objArr = this.buffer;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.m151743i(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[elementIndex] = m16363r(elementIndex, newElementHash, newElement, shift, null);
        return new TrieNode(this.bitmap, objArrCopyOf);
    }

    /* JADX INFO: renamed from: v */
    private final TrieNode m16365v(int positionMask, Object element, MutabilityOwnership owner) {
        int iM16379p = m16379p(positionMask);
        if (this.ownedBy != owner) {
            return new TrieNode(positionMask | this.bitmap, TrieNodeKt.m16394c(this.buffer, iM16379p, element), owner);
        }
        this.buffer = TrieNodeKt.m16394c(this.buffer, iM16379p, element);
        this.bitmap = positionMask | this.bitmap;
        return this;
    }

    /* JADX INFO: renamed from: w */
    private final TrieNode m16366w(Object element, PersistentHashSetBuilder mutator) {
        if (m16356f(element)) {
            return this;
        }
        mutator.m16334k(mutator.size() + 1);
        if (this.ownedBy != mutator.getOwnership()) {
            return new TrieNode(0, TrieNodeKt.m16394c(this.buffer, 0, element), mutator.getOwnership());
        }
        this.buffer = TrieNodeKt.m16394c(this.buffer, 0, element);
        return this;
    }

    /* JADX INFO: renamed from: x */
    private final TrieNode m16367x(TrieNode otherNode, DeltaCounter intersectionSizeRef, MutabilityOwnership owner) {
        if (this == otherNode) {
            intersectionSizeRef.m16443b(this.buffer.length);
            return this;
        }
        Object[] objArr = this.buffer;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + otherNode.buffer.length);
        Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
        Object[] objArr2 = otherNode.buffer;
        int length = this.buffer.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < objArr2.length) {
            CommonFunctionsKt.m16441a(i4 <= i3);
            if (!m16356f(objArr2[i3])) {
                objArrCopyOf[length + i4] = objArr2[i3];
                i4++;
                CommonFunctionsKt.m16441a(length + i4 <= objArrCopyOf.length);
            }
            i3++;
        }
        int length2 = i4 + this.buffer.length;
        intersectionSizeRef.m16443b(objArrCopyOf.length - length2);
        if (length2 == this.buffer.length) {
            return this;
        }
        if (length2 == otherNode.buffer.length) {
            return otherNode;
        }
        if (length2 != objArrCopyOf.length) {
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, length2);
            Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
        }
        if (!Intrinsics.m151739e(this.ownedBy, owner)) {
            return new TrieNode(0, objArrCopyOf, owner);
        }
        this.buffer = objArrCopyOf;
        return this;
    }

    /* JADX INFO: renamed from: y */
    private final TrieNode m16368y(Object element, PersistentHashSetBuilder mutator) {
        int iD0 = ArraysKt.m150928D0(this.buffer, element);
        if (iD0 == -1) {
            return this;
        }
        mutator.m16334k(mutator.size() - 1);
        return m16344A(iD0, mutator.getOwnership());
    }

    /* JADX INFO: renamed from: z */
    private final Object m16369z(TrieNode otherNode, DeltaCounter intersectionSizeRef, MutabilityOwnership owner) {
        if (this == otherNode) {
            intersectionSizeRef.m16443b(this.buffer.length);
            return f25367f;
        }
        Object[] objArr = Intrinsics.m151739e(owner, this.ownedBy) ? this.buffer : new Object[this.buffer.length];
        Object[] objArr2 = this.buffer;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= objArr2.length) {
                break;
            }
            CommonFunctionsKt.m16441a(i4 <= i3);
            if (!otherNode.m16356f(objArr2[i3])) {
                objArr[i4] = objArr2[i3];
                i4++;
                CommonFunctionsKt.m16441a(i4 <= objArr.length);
            }
            i3++;
        }
        intersectionSizeRef.m16443b(this.buffer.length - i4);
        if (i4 == 0) {
            return f25367f;
        }
        if (i4 == 1) {
            return objArr[0];
        }
        if (i4 == this.buffer.length) {
            return this;
        }
        if (i4 == objArr.length) {
            return new TrieNode(0, objArr, owner);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, i4);
        Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
        return new TrieNode(0, objArrCopyOf, owner);
    }

    /* JADX INFO: renamed from: D */
    public final TrieNode m16370D(int elementHash, Object element, int shift, PersistentHashSetBuilder mutator) {
        int iM16395d = 1 << TrieNodeKt.m16395d(elementHash, shift);
        if (m16361o(iM16395d)) {
            return this;
        }
        int iM16379p = m16379p(iM16395d);
        Object obj = this.buffer[iM16379p];
        if (obj instanceof TrieNode) {
            TrieNode trieNodeM16349I = m16349I(iM16379p);
            TrieNode trieNodeM16368y = shift == 30 ? trieNodeM16349I.m16368y(element, mutator) : trieNodeM16349I.m16370D(elementHash, element, shift + 5, mutator);
            return (this.ownedBy == mutator.getOwnership() || trieNodeM16349I != trieNodeM16368y) ? m16348H(iM16379p, trieNodeM16368y, mutator.getOwnership()) : this;
        }
        if (!Intrinsics.m151739e(element, obj)) {
            return this;
        }
        mutator.m16334k(mutator.size() - 1);
        return m16347F(iM16379p, iM16395d, mutator.getOwnership());
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b4  */
    /* JADX INFO: renamed from: E */
    public final Object m16371E(TrieNode otherNode, int shift, DeltaCounter intersectionSizeRef, PersistentHashSetBuilder mutator) {
        TrieNode<E> trieNode;
        int i3;
        if (this == otherNode) {
            intersectionSizeRef.m16443b(m16354d());
            return f25367f;
        }
        if (shift > 30) {
            return m16369z(otherNode, intersectionSizeRef, mutator.getOwnership());
        }
        int i4 = this.bitmap & otherNode.bitmap;
        if (i4 == 0) {
            return this;
        }
        if (Intrinsics.m151739e(this.ownedBy, mutator.getOwnership())) {
            trieNode = this;
        } else {
            int i5 = this.bitmap;
            Object[] objArr = this.buffer;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            Intrinsics.m151743i(objArrCopyOf, "copyOf(this, size)");
            trieNode = new TrieNode<>(i5, objArrCopyOf, mutator.getOwnership());
        }
        int i6 = this.bitmap;
        while (i4 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i4);
            int iM16379p = m16379p(iLowestOneBit);
            int iM16379p2 = otherNode.m16379p(iLowestOneBit);
            Object objM16371E = this.buffer[iM16379p];
            Object obj = otherNode.buffer[iM16379p2];
            boolean z2 = objM16371E instanceof TrieNode;
            boolean z3 = obj instanceof TrieNode;
            if (z2 && z3) {
                Intrinsics.m151742h(objM16371E, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableRemoveAll$lambda$11$lambda$10>");
                Intrinsics.m151742h(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableRemoveAll$lambda$11$lambda$10>");
                objM16371E = ((TrieNode) objM16371E).m16371E((TrieNode) obj, shift + 5, intersectionSizeRef, mutator);
            } else if (z2) {
                Intrinsics.m151742h(objM16371E, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableRemoveAll$lambda$11$lambda$10>");
                TrieNode trieNode2 = (TrieNode) objM16371E;
                int size = mutator.size();
                TrieNode trieNodeM16370D = trieNode2.m16370D(obj != null ? obj.hashCode() : 0, obj, shift + 5, mutator);
                if (size != mutator.size()) {
                    intersectionSizeRef.m16443b(1);
                    Object[] objArr2 = trieNodeM16370D.buffer;
                    if (objArr2.length == 1) {
                        objM16371E = objArr2[0];
                        if (objM16371E instanceof TrieNode) {
                            objM16371E = trieNodeM16370D;
                        }
                    } else {
                        objM16371E = trieNodeM16370D;
                    }
                }
            } else if (z3) {
                Intrinsics.m151742h(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableRemoveAll$lambda$11$lambda$10>");
                if (((TrieNode) obj).m16375i(objM16371E != null ? objM16371E.hashCode() : 0, objM16371E, shift + 5)) {
                    intersectionSizeRef.m16443b(1);
                    objM16371E = f25367f;
                }
            } else if (Intrinsics.m151739e(objM16371E, obj)) {
                intersectionSizeRef.m16443b(1);
                objM16371E = f25367f;
            }
            if (objM16371E == f25367f) {
                i6 ^= iLowestOneBit;
            }
            trieNode.buffer[iM16379p] = objM16371E;
            i4 ^= iLowestOneBit;
        }
        int iBitCount = Integer.bitCount(i6);
        if (i6 == 0) {
            return f25367f;
        }
        if (i6 == this.bitmap) {
            return trieNode.m16360l(this) ? this : trieNode;
        }
        if (iBitCount == 1 && shift != 0) {
            Object obj2 = trieNode.buffer[trieNode.m16379p(i6)];
            return obj2 instanceof TrieNode ? new TrieNode(i6, new Object[]{obj2}, mutator.getOwnership()) : obj2;
        }
        Object[] objArr3 = new Object[iBitCount];
        Object[] objArr4 = trieNode.buffer;
        int i7 = 0;
        int i8 = 0;
        while (i7 < objArr4.length) {
            CommonFunctionsKt.m16441a(i8 <= i7);
            if (objArr4[i7] != INSTANCE.m16382a()) {
                objArr3[i8] = objArr4[i7];
                i3 = 1;
                i8++;
                CommonFunctionsKt.m16441a(i8 <= iBitCount);
            } else {
                i3 = 1;
            }
            i7 += i3;
        }
        return new TrieNode(i6, objArr3, mutator.getOwnership());
    }

    /* JADX INFO: renamed from: G */
    public final Object m16372G(TrieNode otherNode, int shift, DeltaCounter intersectionSizeRef, PersistentHashSetBuilder mutator) {
        TrieNode trieNode;
        if (this == otherNode) {
            intersectionSizeRef.m16443b(m16354d());
            return this;
        }
        if (shift > 30) {
            return m16345B(otherNode, intersectionSizeRef, mutator.getOwnership());
        }
        int i3 = this.bitmap & otherNode.bitmap;
        if (i3 == 0) {
            return f25367f;
        }
        TrieNode<E> trieNode2 = (Intrinsics.m151739e(this.ownedBy, mutator.getOwnership()) && i3 == this.bitmap) ? this : new TrieNode<>(i3, new Object[Integer.bitCount(i3)], mutator.getOwnership());
        int i4 = i3;
        int i5 = 0;
        int i6 = 0;
        while (i4 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i4);
            int iM16379p = m16379p(iLowestOneBit);
            int iM16379p2 = otherNode.m16379p(iLowestOneBit);
            Object objM16372G = this.buffer[iM16379p];
            Object obj = otherNode.buffer[iM16379p2];
            boolean z2 = objM16372G instanceof TrieNode;
            boolean z3 = obj instanceof TrieNode;
            if (z2 && z3) {
                Intrinsics.m151742h(objM16372G, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableRetainAll$lambda$9$lambda$8>");
                Intrinsics.m151742h(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableRetainAll$lambda$9$lambda$8>");
                objM16372G = ((TrieNode) objM16372G).m16372G((TrieNode) obj, shift + 5, intersectionSizeRef, mutator);
            } else if (z2) {
                Intrinsics.m151742h(objM16372G, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableRetainAll$lambda$9$lambda$8>");
                if (((TrieNode) objM16372G).m16375i(obj != null ? obj.hashCode() : 0, obj, shift + 5)) {
                    intersectionSizeRef.m16443b(1);
                    objM16372G = obj;
                } else {
                    objM16372G = f25367f;
                }
            } else if (z3) {
                Intrinsics.m151742h(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableRetainAll$lambda$9$lambda$8>");
                if (((TrieNode) obj).m16375i(objM16372G != null ? objM16372G.hashCode() : 0, objM16372G, shift + 5)) {
                    intersectionSizeRef.m16443b(1);
                } else {
                    objM16372G = f25367f;
                }
            } else if (Intrinsics.m151739e(objM16372G, obj)) {
                intersectionSizeRef.m16443b(1);
            } else {
                objM16372G = f25367f;
            }
            if (objM16372G != f25367f) {
                i5 |= iLowestOneBit;
            }
            trieNode2.buffer[i6] = objM16372G;
            i6++;
            i4 ^= iLowestOneBit;
        }
        int iBitCount = Integer.bitCount(i5);
        if (i5 == 0) {
            return f25367f;
        }
        if (i5 == i3) {
            if (trieNode2.m16360l(this)) {
                return this;
            }
            return trieNode2.m16360l(otherNode) ? otherNode : trieNode2;
        }
        if (iBitCount != 1 || shift == 0) {
            Object[] objArr = new Object[iBitCount];
            Object[] objArr2 = trieNode2.buffer;
            int i7 = 0;
            int i8 = 0;
            while (i7 < objArr2.length) {
                CommonFunctionsKt.m16441a(i8 <= i7);
                if (objArr2[i7] != INSTANCE.m16382a()) {
                    objArr[i8] = objArr2[i7];
                    i8++;
                    CommonFunctionsKt.m16441a(i8 <= iBitCount);
                }
                i7++;
            }
            trieNode = new TrieNode(i5, objArr, mutator.getOwnership());
        } else {
            Object obj2 = trieNode2.buffer[trieNode2.m16379p(i5)];
            if (!(obj2 instanceof TrieNode)) {
                return obj2;
            }
            trieNode = new TrieNode(i5, new Object[]{obj2}, mutator.getOwnership());
        }
        return trieNode;
    }

    /* JADX INFO: renamed from: J */
    public final TrieNode m16373J(int elementHash, Object element, int shift) {
        int iM16395d = 1 << TrieNodeKt.m16395d(elementHash, shift);
        if (m16361o(iM16395d)) {
            return this;
        }
        int iM16379p = m16379p(iM16395d);
        Object obj = this.buffer[iM16379p];
        if (!(obj instanceof TrieNode)) {
            return Intrinsics.m151739e(element, obj) ? m16350K(iM16379p, iM16395d) : this;
        }
        TrieNode trieNodeM16349I = m16349I(iM16379p);
        TrieNode trieNodeM16357g = shift == 30 ? trieNodeM16349I.m16357g(element) : trieNodeM16349I.m16373J(elementHash, element, shift + 5);
        return trieNodeM16349I == trieNodeM16357g ? this : m16351L(iM16379p, trieNodeM16357g);
    }

    /* JADX INFO: renamed from: b */
    public final TrieNode m16374b(int elementHash, Object element, int shift) {
        int iM16395d = 1 << TrieNodeKt.m16395d(elementHash, shift);
        if (m16361o(iM16395d)) {
            return m16353c(iM16395d, element);
        }
        int iM16379p = m16379p(iM16395d);
        Object obj = this.buffer[iM16379p];
        if (!(obj instanceof TrieNode)) {
            return Intrinsics.m151739e(element, obj) ? this : m16364s(iM16379p, elementHash, element, shift);
        }
        TrieNode trieNodeM16349I = m16349I(iM16379p);
        TrieNode trieNodeM16355e = shift == 30 ? trieNodeM16349I.m16355e(element) : trieNodeM16349I.m16374b(elementHash, element, shift + 5);
        return trieNodeM16349I == trieNodeM16355e ? this : m16351L(iM16379p, trieNodeM16355e);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m16375i(int elementHash, Object element, int shift) {
        int iM16395d = 1 << TrieNodeKt.m16395d(elementHash, shift);
        if (m16361o(iM16395d)) {
            return false;
        }
        int iM16379p = m16379p(iM16395d);
        Object obj = this.buffer[iM16379p];
        if (!(obj instanceof TrieNode)) {
            return Intrinsics.m151739e(element, obj);
        }
        TrieNode trieNodeM16349I = m16349I(iM16379p);
        return shift == 30 ? trieNodeM16349I.m16356f(element) : trieNodeM16349I.m16375i(elementHash, element, shift + 5);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m16376j(TrieNode otherNode, int shift) {
        if (this == otherNode) {
            return true;
        }
        if (shift > 30) {
            for (Object obj : otherNode.buffer) {
                if (!ArraysKt.m150978h0(this.buffer, obj)) {
                    return false;
                }
            }
            return true;
        }
        int i3 = this.bitmap;
        int i4 = otherNode.bitmap;
        int i5 = i3 & i4;
        if (i5 != i4) {
            return false;
        }
        while (i5 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i5);
            int iM16379p = m16379p(iLowestOneBit);
            int iM16379p2 = otherNode.m16379p(iLowestOneBit);
            Object obj2 = this.buffer[iM16379p];
            Object obj3 = otherNode.buffer[iM16379p2];
            boolean z2 = obj2 instanceof TrieNode;
            boolean z3 = obj3 instanceof TrieNode;
            if (z2 && z3) {
                Intrinsics.m151742h(obj2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.containsAll$lambda$13>");
                Intrinsics.m151742h(obj3, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.containsAll$lambda$13>");
                if (!((TrieNode) obj2).m16376j((TrieNode) obj3, shift + 5)) {
                    return false;
                }
            } else if (z2) {
                Intrinsics.m151742h(obj2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.containsAll$lambda$13>");
                if (!((TrieNode) obj2).m16375i(obj3 != null ? obj3.hashCode() : 0, obj3, shift + 5)) {
                    return false;
                }
            } else if (z3 || !Intrinsics.m151739e(obj2, obj3)) {
                return false;
            }
            i5 ^= iLowestOneBit;
        }
        return true;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final int getBitmap() {
        return this.bitmap;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Object[] getBuffer() {
        return this.buffer;
    }

    /* JADX INFO: renamed from: p */
    public final int m16379p(int positionMask) {
        return Integer.bitCount((positionMask - 1) & this.bitmap);
    }

    /* JADX INFO: renamed from: t */
    public final TrieNode m16380t(int elementHash, Object element, int shift, PersistentHashSetBuilder mutator) {
        int iM16395d = 1 << TrieNodeKt.m16395d(elementHash, shift);
        if (m16361o(iM16395d)) {
            mutator.m16334k(mutator.size() + 1);
            return m16365v(iM16395d, element, mutator.getOwnership());
        }
        int iM16379p = m16379p(iM16395d);
        Object obj = this.buffer[iM16379p];
        if (obj instanceof TrieNode) {
            TrieNode trieNodeM16349I = m16349I(iM16379p);
            TrieNode trieNodeM16366w = shift == 30 ? trieNodeM16349I.m16366w(element, mutator) : trieNodeM16349I.m16380t(elementHash, element, shift + 5, mutator);
            return trieNodeM16349I == trieNodeM16366w ? this : m16348H(iM16379p, trieNodeM16366w, mutator.getOwnership());
        }
        if (Intrinsics.m151739e(element, obj)) {
            return this;
        }
        mutator.m16334k(mutator.size() + 1);
        return m16346C(iM16379p, elementHash, element, shift, mutator.getOwnership());
    }

    /* JADX INFO: renamed from: u */
    public final TrieNode m16381u(TrieNode otherNode, int shift, DeltaCounter intersectionSizeRef, PersistentHashSetBuilder mutator) {
        Object objM16362q;
        TrieNode trieNodeM16380t;
        if (this == otherNode) {
            intersectionSizeRef.m16444c(intersectionSizeRef.getCount() + m16354d());
            return this;
        }
        if (shift > 30) {
            return m16367x(otherNode, intersectionSizeRef, mutator.getOwnership());
        }
        int i3 = this.bitmap;
        int i4 = otherNode.bitmap | i3;
        TrieNode trieNode = (i4 == i3 && Intrinsics.m151739e(this.ownedBy, mutator.getOwnership())) ? this : new TrieNode(i4, new Object[Integer.bitCount(i4)], mutator.getOwnership());
        int i5 = i4;
        int i6 = 0;
        while (i5 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i5);
            int iM16379p = m16379p(iLowestOneBit);
            int iM16379p2 = otherNode.m16379p(iLowestOneBit);
            Object[] objArr = trieNode.buffer;
            if (m16361o(iLowestOneBit)) {
                objM16362q = otherNode.buffer[iM16379p2];
            } else if (otherNode.m16361o(iLowestOneBit)) {
                objM16362q = this.buffer[iM16379p];
            } else {
                Object obj = this.buffer[iM16379p];
                Object obj2 = otherNode.buffer[iM16379p2];
                boolean z2 = obj instanceof TrieNode;
                boolean z3 = obj2 instanceof TrieNode;
                if (z2 && z3) {
                    Intrinsics.m151742h(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableAddAll$lambda$6>");
                    Intrinsics.m151742h(obj2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableAddAll$lambda$6>");
                    objM16362q = ((TrieNode) obj).m16381u((TrieNode) obj2, shift + 5, intersectionSizeRef, mutator);
                } else {
                    if (z2) {
                        Intrinsics.m151742h(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableAddAll$lambda$6>");
                        TrieNode trieNode2 = (TrieNode) obj;
                        int size = mutator.size();
                        trieNodeM16380t = trieNode2.m16380t(obj2 != null ? obj2.hashCode() : 0, obj2, shift + 5, mutator);
                        if (mutator.size() == size) {
                            intersectionSizeRef.m16444c(intersectionSizeRef.getCount() + 1);
                        }
                        Unit unit = Unit.f175455a;
                    } else {
                        if (z3) {
                            Intrinsics.m151742h(obj2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableAddAll$lambda$6>");
                            TrieNode trieNode3 = (TrieNode) obj2;
                            int size2 = mutator.size();
                            trieNodeM16380t = trieNode3.m16380t(obj != null ? obj.hashCode() : 0, obj, shift + 5, mutator);
                            if (mutator.size() == size2) {
                                intersectionSizeRef.m16444c(intersectionSizeRef.getCount() + 1);
                            }
                            Unit unit2 = Unit.f175455a;
                        } else if (Intrinsics.m151739e(obj, obj2)) {
                            intersectionSizeRef.m16444c(intersectionSizeRef.getCount() + 1);
                            Unit unit3 = Unit.f175455a;
                            objM16362q = obj;
                        } else {
                            objM16362q = m16362q(obj != null ? obj.hashCode() : 0, obj, obj2 != null ? obj2.hashCode() : 0, obj2, shift + 5, mutator.getOwnership());
                        }
                        objArr[i6] = objM16362q;
                        i6++;
                        i5 ^= iLowestOneBit;
                    }
                    objM16362q = trieNodeM16380t;
                }
            }
            objArr[i6] = objM16362q;
            i6++;
            i5 ^= iLowestOneBit;
        }
        if (m16360l(trieNode)) {
            return this;
        }
        return otherNode.m16360l(trieNode) ? otherNode : trieNode;
    }
}
