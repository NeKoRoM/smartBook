package kotlinx.coroutines.internal;

import com.json.C14128u3;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.Segment;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0081@\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0003B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0003HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0011\u0010\u0013\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0018\u001a\u00028\u00008F¢\u0006\f\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015\u0088\u0001\u0004\u0092\u0001\u0004\u0018\u00010\u0003¨\u0006\u0019"}, m150671d2 = {"Lkotlinx/coroutines/internal/SegmentOrClosed;", "Lkotlinx/coroutines/internal/Segment;", "S", "", "value", "a", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "e", "isClosed", "c", "(Ljava/lang/Object;)Lkotlinx/coroutines/internal/Segment;", "getSegment$annotations", "()V", C14128u3.f103866i, "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@JvmInline
public final class SegmentOrClosed<S extends Segment<S>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Object value;

    /* JADX INFO: renamed from: a */
    public static Object m159504a(Object obj) {
        return obj;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m159505b(Object obj, Object obj2) {
        return (obj2 instanceof SegmentOrClosed) && Intrinsics.m151739e(obj, ((SegmentOrClosed) obj2).getValue());
    }

    /* JADX INFO: renamed from: c */
    public static final Segment m159506c(Object obj) {
        if (obj == ConcurrentLinkedListKt.f182220a) {
            throw new IllegalStateException("Does not contain segment");
        }
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
        return (Segment) obj;
    }

    /* JADX INFO: renamed from: d */
    public static int m159507d(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m159508e(Object obj) {
        return obj == ConcurrentLinkedListKt.f182220a;
    }

    /* JADX INFO: renamed from: f */
    public static String m159509f(Object obj) {
        return "SegmentOrClosed(value=" + obj + ')';
    }

    public boolean equals(Object other) {
        return m159505b(this.value, other);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final /* synthetic */ Object getValue() {
        return this.value;
    }

    public int hashCode() {
        return m159507d(this.value);
    }

    public String toString() {
        return m159509f(this.value);
    }
}
