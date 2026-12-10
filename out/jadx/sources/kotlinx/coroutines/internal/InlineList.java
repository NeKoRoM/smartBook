package kotlinx.coroutines.internal;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0006\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u0004\u0018\u00010\u0002¨\u0006\u0014"}, m150671d2 = {"Lkotlinx/coroutines/internal/InlineList;", "E", "", "holder", "a", "(Ljava/lang/Object;)Ljava/lang/Object;", "element", "e", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@JvmInline
@SourceDebugExtension
public final class InlineList<E> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Object holder;

    /* JADX INFO: renamed from: a */
    public static Object m159427a(Object obj) {
        return obj;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m159428b(Object obj, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 1) != 0) {
            obj = null;
        }
        return m159427a(obj);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m159429c(Object obj, Object obj2) {
        return (obj2 instanceof InlineList) && Intrinsics.m151739e(obj, ((InlineList) obj2).getHolder());
    }

    /* JADX INFO: renamed from: d */
    public static int m159430d(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: e */
    public static final Object m159431e(Object obj, Object obj2) {
        if (obj == null) {
            return m159427a(obj2);
        }
        if (obj instanceof ArrayList) {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
            ((ArrayList) obj).add(obj2);
            return m159427a(obj);
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return m159427a(arrayList);
    }

    /* JADX INFO: renamed from: f */
    public static String m159432f(Object obj) {
        return "InlineList(holder=" + obj + ')';
    }

    public boolean equals(Object other) {
        return m159429c(this.holder, other);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final /* synthetic */ Object getHolder() {
        return this.holder;
    }

    public int hashCode() {
        return m159430d(this.holder);
    }

    public String toString() {
        return m159432f(this.holder);
    }
}
