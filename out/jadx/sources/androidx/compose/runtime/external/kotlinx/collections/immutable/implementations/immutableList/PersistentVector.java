package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import androidx.compose.runtime.PreconditionsKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.ListImplementation;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Arrays;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010*\n\u0002\b\n\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B7\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJE\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012JA\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0016\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0019JI\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ=\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010!J5\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010#JA\u0010%\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u001bH\u0002¢\u0006\u0004\b%\u0010&J?\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u001bH\u0002¢\u0006\u0004\b'\u0010&J\u001f\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010)JA\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b+\u0010,J\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0004\b-\u0010.J%\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0004\b-\u0010/J\u001d\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b0\u00101J)\u00105\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020302H\u0016¢\u0006\u0004\b5\u00106J\u0015\u00108\u001a\b\u0012\u0004\u0012\u00028\u000007H\u0016¢\u0006\u0004\b8\u00109J\u001d\u0010;\u001a\b\u0012\u0004\u0012\u00028\u00000:2\u0006\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b;\u0010<J\u0018\u0010=\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b=\u0010>J%\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0004\b?\u0010/R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010@R\u001c\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010@R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u0010B\u001a\u0004\bC\u0010\u000eR\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010B¨\u0006D"}, m150671d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVector;", "E", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/AbstractPersistentList;", "", "", "root", "tail", "", "size", "rootShift", "<init>", "([Ljava/lang/Object;[Ljava/lang/Object;II)V", "u", "()I", "filledTail", "newTail", "m", "([Ljava/lang/Object;[Ljava/lang/Object;[Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVector;", "shift", C13832nb.f102296q, "([Ljava/lang/Object;I[Ljava/lang/Object;)[Ljava/lang/Object;", "tailIndex", "element", "g", "([Ljava/lang/Object;ILjava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVector;", "index", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/ObjectRef;", "elementCarry", "f", "([Ljava/lang/Object;IILjava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/ObjectRef;)[Ljava/lang/Object;", "rootSize", TtmlNode.TAG_P, "([Ljava/lang/Object;III)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", CampaignEx.JSON_KEY_AD_K, "([Ljava/lang/Object;II)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "tailCarry", "j", "([Ljava/lang/Object;IILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/ObjectRef;)[Ljava/lang/Object;", "o", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)[Ljava/lang/Object;", "e", "w", "([Ljava/lang/Object;IILjava/lang/Object;)[Ljava/lang/Object;", "add", "(Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "(ILjava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "Z0", "(I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "Lkotlin/Function1;", "", "predicate", "z0", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorBuilder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorBuilder;", "", "listIterator", "(I)Ljava/util/ListIterator;", "get", "(I)Ljava/lang/Object;", "set", "[Ljava/lang/Object;", "c", "I", "getSize", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PersistentVector<E> extends AbstractPersistentList<E> implements PersistentList<E> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Object[] root;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Object[] tail;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int size;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int rootShift;

    public PersistentVector(Object[] objArr, Object[] objArr2, int i3, int i4) {
        this.root = objArr;
        this.tail = objArr2;
        this.size = i3;
        this.rootShift = i4;
        if (!(size() > 32)) {
            PreconditionsKt.m15368a("Trie-based persistent vector should have at least 33 elements, got " + size());
        }
        CommonFunctionsKt.m16441a(size() - UtilsKt.m16205d(size()) <= RangesKt.m151907h(objArr2.length, 32));
    }

    /* JADX INFO: renamed from: b */
    private final Object[] m16140b(int index) {
        if (m16149u() <= index) {
            return this.tail;
        }
        Object[] objArr = this.root;
        for (int i3 = this.rootShift; i3 > 0; i3 -= 5) {
            Object[] objArr2 = objArr[UtilsKt.m16202a(index, i3)];
            Intrinsics.m151742h(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr = objArr2;
        }
        return objArr;
    }

    /* JADX INFO: renamed from: f */
    private final Object[] m16141f(Object[] root, int shift, int index, Object element, ObjectRef elementCarry) {
        Object[] objArrCopyOf;
        int iM16202a = UtilsKt.m16202a(index, shift);
        if (shift == 0) {
            if (iM16202a == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(root, 32);
                Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
            }
            ArraysKt.m150878o(root, objArrCopyOf, iM16202a + 1, iM16202a, 31);
            elementCarry.m16139b(root[31]);
            objArrCopyOf[iM16202a] = element;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(root, 32);
        Intrinsics.m151743i(objArrCopyOf2, "copyOf(this, newSize)");
        int i3 = shift - 5;
        Object obj = root[iM16202a];
        String str = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>";
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iM16202a] = m16141f((Object[]) obj, i3, index, element, elementCarry);
        int i4 = iM16202a + 1;
        while (i4 < 32 && objArrCopyOf2[i4] != null) {
            Object obj2 = root[i4];
            Intrinsics.m151742h(obj2, str);
            Object[] objArr = objArrCopyOf2;
            objArr[i4] = m16141f((Object[]) obj2, i3, 0, elementCarry.getValue(), elementCarry);
            i4++;
            objArrCopyOf2 = objArr;
            str = str;
        }
        return objArrCopyOf2;
    }

    /* JADX INFO: renamed from: g */
    private final PersistentVector m16142g(Object[] root, int tailIndex, Object element) {
        int size = size() - m16149u();
        Object[] objArrCopyOf = Arrays.copyOf(this.tail, 32);
        Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
        if (size < 32) {
            ArraysKt.m150878o(this.tail, objArrCopyOf, tailIndex + 1, tailIndex, size);
            objArrCopyOf[tailIndex] = element;
            return new PersistentVector(root, objArrCopyOf, size() + 1, this.rootShift);
        }
        Object[] objArr = this.tail;
        Object obj = objArr[31];
        ArraysKt.m150878o(objArr, objArrCopyOf, tailIndex + 1, tailIndex, size - 1);
        objArrCopyOf[tailIndex] = element;
        return m16145m(root, objArrCopyOf, UtilsKt.m16204c(obj));
    }

    /* JADX INFO: renamed from: j */
    private final Object[] m16143j(Object[] root, int shift, int index, ObjectRef tailCarry) {
        Object[] objArrM16143j;
        int iM16202a = UtilsKt.m16202a(index, shift);
        if (shift == 5) {
            tailCarry.m16139b(root[iM16202a]);
            objArrM16143j = null;
        } else {
            Object obj = root[iM16202a];
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrM16143j = m16143j((Object[]) obj, shift - 5, index, tailCarry);
        }
        if (objArrM16143j == null && iM16202a == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(root, 32);
        Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[iM16202a] = objArrM16143j;
        return objArrCopyOf;
    }

    /* JADX INFO: renamed from: k */
    private final PersistentList m16144k(Object[] root, int rootSize, int shift) {
        if (shift == 0) {
            if (root.length == 33) {
                root = Arrays.copyOf(root, 32);
                Intrinsics.m151743i(root, "copyOf(this, newSize)");
            }
            return new SmallPersistentVector(root);
        }
        ObjectRef objectRef = new ObjectRef(null);
        Object[] objArrM16143j = m16143j(root, shift, rootSize - 1, objectRef);
        Intrinsics.m151741g(objArrM16143j);
        Object value = objectRef.getValue();
        Intrinsics.m151742h(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) value;
        if (objArrM16143j[1] != null) {
            return new PersistentVector(objArrM16143j, objArr, rootSize, shift);
        }
        Object obj = objArrM16143j[0];
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        return new PersistentVector((Object[]) obj, objArr, rootSize, shift - 5);
    }

    /* JADX INFO: renamed from: m */
    private final PersistentVector m16145m(Object[] root, Object[] filledTail, Object[] newTail) {
        int size = size() >> 5;
        int i3 = this.rootShift;
        if (size <= (1 << i3)) {
            return new PersistentVector(m16146n(root, i3, filledTail), newTail, size() + 1, this.rootShift);
        }
        Object[] objArrM16204c = UtilsKt.m16204c(root);
        int i4 = this.rootShift + 5;
        return new PersistentVector(m16146n(objArrM16204c, i4, filledTail), newTail, size() + 1, i4);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0019  */
    /* JADX INFO: renamed from: n */
    private final Object[] m16146n(Object[] root, int shift, Object[] tail) {
        Object[] objArrCopyOf;
        int iM16202a = UtilsKt.m16202a(size() - 1, shift);
        if (root != null) {
            objArrCopyOf = Arrays.copyOf(root, 32);
            Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
            if (objArrCopyOf == null) {
                objArrCopyOf = new Object[32];
            }
        } else {
            objArrCopyOf = new Object[32];
        }
        if (shift == 5) {
            objArrCopyOf[iM16202a] = tail;
        } else {
            objArrCopyOf[iM16202a] = m16146n((Object[]) objArrCopyOf[iM16202a], shift - 5, tail);
        }
        return objArrCopyOf;
    }

    /* JADX INFO: renamed from: o */
    private final Object[] m16147o(Object[] root, int shift, int index, ObjectRef tailCarry) {
        Object[] objArrCopyOf;
        int iM16202a = UtilsKt.m16202a(index, shift);
        if (shift == 0) {
            if (iM16202a == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(root, 32);
                Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
            }
            ArraysKt.m150878o(root, objArrCopyOf, iM16202a, iM16202a + 1, 32);
            objArrCopyOf[31] = tailCarry.getValue();
            tailCarry.m16139b(root[iM16202a]);
            return objArrCopyOf;
        }
        int iM16202a2 = root[31] == null ? UtilsKt.m16202a(m16149u() - 1, shift) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(root, 32);
        Intrinsics.m151743i(objArrCopyOf2, "copyOf(this, newSize)");
        int i3 = shift - 5;
        int i4 = iM16202a + 1;
        if (i4 <= iM16202a2) {
            while (true) {
                Object obj = objArrCopyOf2[iM16202a2];
                Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrCopyOf2[iM16202a2] = m16147o((Object[]) obj, i3, 0, tailCarry);
                if (iM16202a2 == i4) {
                    break;
                }
                iM16202a2--;
            }
        }
        Object obj2 = objArrCopyOf2[iM16202a];
        Intrinsics.m151742h(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iM16202a] = m16147o((Object[]) obj2, i3, index, tailCarry);
        return objArrCopyOf2;
    }

    /* JADX INFO: renamed from: p */
    private final PersistentList m16148p(Object[] root, int rootSize, int shift, int index) {
        int size = size() - rootSize;
        CommonFunctionsKt.m16441a(index < size);
        if (size == 1) {
            return m16144k(root, rootSize, shift);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.tail, 32);
        Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
        int i3 = size - 1;
        if (index < i3) {
            ArraysKt.m150878o(this.tail, objArrCopyOf, index, index + 1, size);
        }
        objArrCopyOf[i3] = null;
        return new PersistentVector(root, objArrCopyOf, (rootSize + size) - 1, shift);
    }

    /* JADX INFO: renamed from: u */
    private final int m16149u() {
        return UtilsKt.m16205d(size());
    }

    /* JADX INFO: renamed from: w */
    private final Object[] m16150w(Object[] root, int shift, int index, Object e3) {
        int iM16202a = UtilsKt.m16202a(index, shift);
        Object[] objArrCopyOf = Arrays.copyOf(root, 32);
        Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
        if (shift == 0) {
            objArrCopyOf[iM16202a] = e3;
        } else {
            Object obj = objArrCopyOf[iM16202a];
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf[iM16202a] = m16150w((Object[]) obj, shift - 5, index, e3);
        }
        return objArrCopyOf;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    /* JADX INFO: renamed from: Z0 */
    public PersistentList mo16116Z0(int index) {
        ListImplementation.m16445a(index, size());
        int iM16149u = m16149u();
        return index >= iM16149u ? m16148p(this.root, iM16149u, this.rootShift, index - iM16149u) : m16148p(m16147o(this.root, this.rootShift, index, new ObjectRef(this.tail[0])), iM16149u, this.rootShift, 0);
    }

    @Override // java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public PersistentList add(int index, Object element) {
        ListImplementation.m16446b(index, size());
        if (index == size()) {
            return add(element);
        }
        int iM16149u = m16149u();
        if (index >= iM16149u) {
            return m16142g(this.root, index - iM16149u, element);
        }
        ObjectRef objectRef = new ObjectRef(null);
        return m16142g(m16141f(this.root, this.rootShift, index, element, objectRef), 0, objectRef.getValue());
    }

    @Override // java.util.Collection, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public PersistentList add(Object element) {
        int size = size() - m16149u();
        if (size >= 32) {
            return m16145m(this.root, this.tail, UtilsKt.m16204c(element));
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.tail, 32);
        Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[size] = element;
        return new PersistentVector(this.root, objArrCopyOf, size() + 1, this.rootShift);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public PersistentVectorBuilder builder() {
        return new PersistentVectorBuilder(this, this.root, this.tail, this.rootShift);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public Object get(int index) {
        ListImplementation.m16445a(index, size());
        return m16140b(index)[index & 31];
    }

    @Override // kotlin.collections.AbstractCollection
    public int getSize() {
        return this.size;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public ListIterator listIterator(int index) {
        ListImplementation.m16446b(index, size());
        return new PersistentVectorIterator(this.root, this.tail, index, size(), (this.rootShift / 5) + 1);
    }

    @Override // kotlin.collections.AbstractList, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public PersistentList set(int index, Object element) {
        ListImplementation.m16445a(index, size());
        if (m16149u() > index) {
            return new PersistentVector(m16150w(this.root, this.rootShift, index, element), this.tail, size(), this.rootShift);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.tail, 32);
        Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[index & 31] = element;
        return new PersistentVector(this.root, objArrCopyOf, size(), this.rootShift);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    /* JADX INFO: renamed from: z0 */
    public PersistentList mo16117z0(Function1 predicate) {
        PersistentVectorBuilder persistentVectorBuilderBuilder = builder();
        persistentVectorBuilderBuilder.m16183P(predicate);
        return persistentVectorBuilderBuilder.build();
    }
}
