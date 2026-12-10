package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet;

import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\n\u001a\u00020\t2\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0004J\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00028\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00028\u0000¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u000eJ\u0015\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0015¢\u0006\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019¨\u0006\u001a"}, m150671d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNodeIterator;", "E", "", "<init>", "()V", "", "buffer", "", "index", "", "h", "([Ljava/lang/Object;I)V", "", "c", "()Z", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "()Ljava/lang/Object;", "g", "e", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "[Ljava/lang/Object;", "I", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TrieNodeIterator<E> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Object[] buffer = TrieNode.INSTANCE.m16382a().getBuffer();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int index;

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m16383i(TrieNodeIterator trieNodeIterator, Object[] objArr, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        trieNodeIterator.m16391h(objArr, i3);
    }

    /* JADX INFO: renamed from: a */
    public final Object m16384a() {
        CommonFunctionsKt.m16441a(m16387d());
        return this.buffer[this.index];
    }

    /* JADX INFO: renamed from: b */
    public final TrieNode m16385b() {
        CommonFunctionsKt.m16441a(m16388e());
        Object obj = this.buffer[this.index];
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator>");
        return (TrieNode) obj;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m16386c() {
        return this.index < this.buffer.length;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m16387d() {
        return m16386c() && !(this.buffer[this.index] instanceof TrieNode);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m16388e() {
        return m16386c() && (this.buffer[this.index] instanceof TrieNode);
    }

    /* JADX INFO: renamed from: f */
    public final void m16389f() {
        CommonFunctionsKt.m16441a(m16386c());
        this.index++;
    }

    /* JADX INFO: renamed from: g */
    public final Object m16390g() {
        CommonFunctionsKt.m16441a(m16387d());
        Object[] objArr = this.buffer;
        int i3 = this.index;
        this.index = i3 + 1;
        return objArr[i3];
    }

    /* JADX INFO: renamed from: h */
    public final void m16391h(Object[] buffer, int index) {
        this.buffer = buffer;
        this.index = index;
    }
}
