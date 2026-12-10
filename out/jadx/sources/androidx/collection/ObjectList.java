package androidx.collection;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\f\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0011\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00028\u00002\b\b\u0001\u0010\u000f\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\u0017\u0010\u0013JY\u0010!\u001a\u00020 2\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u00182\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00182\u0016\b\u0002\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001eH\u0007¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0003H\u0016¢\u0006\u0004\b#\u0010$J\u001a\u0010&\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b&\u0010\nJ\u000f\u0010'\u001a\u00020 H\u0016¢\u0006\u0004\b'\u0010(R$\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020)8\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b\t\u0010*\u0012\u0004\b+\u0010,R\u001c\u00100\u001a\u00020\u00038\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b\r\u0010.\u0012\u0004\b/\u0010,R\u0011\u00102\u001a\u00020\u00038G¢\u0006\u0006\u001a\u0004\b1\u0010$\u0082\u0001\u00013¨\u00064"}, m150671d2 = {"Landroidx/collection/ObjectList;", "E", "", "", "initialCapacity", "<init>", "(I)V", "element", "", "a", "(Ljava/lang/Object;)Z", "", "elements", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Iterable;)Z", "index", "c", "(I)Ljava/lang/Object;", "e", "(Ljava/lang/Object;)I", "f", "()Z", "g", "j", "", "separator", "prefix", "postfix", "limit", "truncated", "Lkotlin/Function1;", "transform", "", "h", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "hashCode", "()I", "other", "equals", "toString", "()Ljava/lang/String;", "", "[Ljava/lang/Object;", "getContent$annotations", "()V", "content", "I", "get_size$annotations", "_size", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "size", "Landroidx/collection/MutableObjectList;", "collection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class ObjectList<E> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Object[] content;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int _size;

    private ObjectList(int i3) {
        this.content = i3 == 0 ? ObjectListKt.f4133a : new Object[i3];
    }

    public /* synthetic */ ObjectList(int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ String m2567i(ObjectList objectList, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i3, CharSequence charSequence4, Function1 function1, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
        }
        if ((i4 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i4 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i4 & 4) == 0 ? charSequence3 : "";
        int i5 = (i4 & 8) != 0 ? -1 : i3;
        if ((i4 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i4 & 32) != 0) {
            function1 = null;
        }
        return objectList.m2575h(charSequence, charSequence5, charSequence6, i5, charSequence7, function1);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m2568a(Object element) {
        return m2572e(element) >= 0;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m2569b(Iterable elements) {
        Intrinsics.m151744j(elements, "elements");
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            if (!m2568a(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final Object m2570c(int index) {
        if (index >= 0 && index < this._size) {
            return this.content[index];
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Index ");
        sb.append(index);
        sb.append(" must be in 0..");
        sb.append(this._size - 1);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int get_size() {
        return this._size;
    }

    /* JADX INFO: renamed from: e */
    public final int m2572e(Object element) {
        int i3 = 0;
        if (element == null) {
            Object[] objArr = this.content;
            int i4 = this._size;
            while (i3 < i4) {
                if (objArr[i3] == null) {
                    return i3;
                }
                i3++;
            }
            return -1;
        }
        Object[] objArr2 = this.content;
        int i5 = this._size;
        while (i3 < i5) {
            if (element.equals(objArr2[i3])) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    public boolean equals(Object other) {
        if (other instanceof ObjectList) {
            ObjectList objectList = (ObjectList) other;
            int i3 = objectList._size;
            int i4 = this._size;
            if (i3 == i4) {
                Object[] objArr = this.content;
                Object[] objArr2 = objectList.content;
                IntRange intRangeU = RangesKt.m151920u(0, i4);
                int first = intRangeU.getFirst();
                int last = intRangeU.getLast();
                if (first > last) {
                    return true;
                }
                while (Intrinsics.m151739e(objArr[first], objArr2[first])) {
                    if (first == last) {
                        return true;
                    }
                    first++;
                }
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m2573f() {
        return this._size == 0;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m2574g() {
        return this._size != 0;
    }

    /* JADX INFO: renamed from: h */
    public final String m2575h(CharSequence separator, CharSequence prefix, CharSequence postfix, int limit, CharSequence truncated, Function1 transform) {
        Intrinsics.m151744j(separator, "separator");
        Intrinsics.m151744j(prefix, "prefix");
        Intrinsics.m151744j(postfix, "postfix");
        Intrinsics.m151744j(truncated, "truncated");
        StringBuilder sb = new StringBuilder();
        sb.append(prefix);
        Object[] objArr = this.content;
        int i3 = this._size;
        for (int i4 = 0; i4 < i3; i4++) {
            Object obj = objArr[i4];
            if (i4 == limit) {
                sb.append(truncated);
                String string = sb.toString();
                Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            if (i4 != 0) {
                sb.append(separator);
            }
            if (transform == null) {
                sb.append(obj);
            } else {
                sb.append((CharSequence) transform.invoke(obj));
            }
        }
        sb.append(postfix);
        String string2 = sb.toString();
        Intrinsics.m151743i(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }

    public int hashCode() {
        Object[] objArr = this.content;
        int i3 = this._size;
        int iHashCode = 0;
        for (int i4 = 0; i4 < i3; i4++) {
            Object obj = objArr[i4];
            iHashCode += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: j */
    public final int m2576j(Object element) {
        if (element == null) {
            Object[] objArr = this.content;
            for (int i3 = this._size - 1; -1 < i3; i3--) {
                if (objArr[i3] == null) {
                    return i3;
                }
            }
        } else {
            Object[] objArr2 = this.content;
            for (int i4 = this._size - 1; -1 < i4; i4--) {
                if (element.equals(objArr2[i4])) {
                    return i4;
                }
            }
        }
        return -1;
    }

    public String toString() {
        return m2567i(this, null, C14170v8.i.f104246d, C14170v8.i.f104248e, 0, null, new Function1<E, CharSequence>() { // from class: androidx.collection.ObjectList.toString.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Object obj) {
                return obj == ObjectList.this ? "(this)" : String.valueOf(obj);
            }
        }, 25, null);
    }
}
