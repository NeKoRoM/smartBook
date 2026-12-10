package org.koin.core.parameter;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.koin.core.error.NoParameterFoundException;
import org.koin.core.module.KoinDslMarker;
import org.koin.ext.KClassExtKt;

/* JADX INFO: loaded from: classes13.dex */
@KoinDslMarker
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B%\u0012\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\b2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\r\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\b2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0002¢\u0006\u0004\b\r\u0010\fJ)\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\u0006\u0010\u000f\u001a\u00020\u000e2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0001¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0015\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\b2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0004\b\u0015\u0010\fJ\u000f\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR(\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u001c\u0012\u0004\b\u001f\u0010\u0018\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010 \u001a\u0004\b!\u0010\"R\"\u0010(\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0019\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010)8F¢\u0006\u0006\u001a\u0004\b*\u0010\u001e¨\u0006,"}, m150671d2 = {"Lorg/koin/core/parameter/ParametersHolder;", "", "", "_values", "", "useIndexedValues", "<init>", "(Ljava/util/List;Ljava/lang/Boolean;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/reflect/KClass;", "clazz", "c", "(Lkotlin/reflect/KClass;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "i", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ILkotlin/reflect/KClass;)Ljava/lang/Object;", "value", "a", "(Ljava/lang/Object;)Lorg/koin/core/parameter/ParametersHolder;", "e", "", "g", "()V", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "get_values", "()Ljava/util/List;", "get_values$annotations", "Ljava/lang/Boolean;", "getUseIndexedValues", "()Ljava/lang/Boolean;", "I", "getIndex", "()I", "setIndex", "(I)V", "index", "", "f", "values", "koin-core"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public class ParametersHolder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final List _values;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Boolean useIndexedValues;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int index;

    public ParametersHolder(List _values, Boolean bool) {
        Intrinsics.m151744j(_values, "_values");
        this._values = _values;
        this.useIndexedValues = bool;
    }

    public /* synthetic */ ParametersHolder(List list, Boolean bool, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? new ArrayList() : list, (i3 & 2) != 0 ? null : bool);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001d  */
    /* JADX WARN: Code duplicated, block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    private final Object m165150c(KClass clazz) {
        for (Object obj : this._values) {
            if (clazz.mo151713G(obj)) {
                if (obj != null) {
                    return obj;
                }
                return null;
            }
        }
        obj = null;
        if (obj != null) {
            return obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private final Object m165151d(KClass clazz) {
        Object obj = this._values.get(this.index);
        if (!clazz.mo151713G(obj)) {
            obj = null;
        }
        Object obj2 = obj != null ? obj : null;
        if (obj2 != null) {
            m165155g();
        }
        return obj2;
    }

    /* JADX INFO: renamed from: a */
    public final ParametersHolder m165152a(Object value) {
        Intrinsics.m151744j(value, "value");
        this._values.add(value);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public Object m165153b(int i3, KClass clazz) throws NoParameterFoundException {
        Intrinsics.m151744j(clazz, "clazz");
        if (this._values.size() > i3) {
            return this._values.get(i3);
        }
        throw new NoParameterFoundException("Can't get injected parameter #" + i3 + " from " + this + " for type '" + KClassExtKt.m165208a(clazz) + '\'');
    }

    /* JADX INFO: renamed from: e */
    public Object mo164973e(KClass clazz) {
        Intrinsics.m151744j(clazz, "clazz");
        if (this._values.isEmpty()) {
            return null;
        }
        Boolean bool = this.useIndexedValues;
        if (bool != null) {
            return Intrinsics.m151739e(bool, Boolean.TRUE) ? m165151d(clazz) : m165150c(clazz);
        }
        Object objM165151d = m165151d(clazz);
        return objM165151d == null ? m165150c(clazz) : objM165151d;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final List get_values() {
        return this._values;
    }

    /* JADX INFO: renamed from: g */
    public final void m165155g() {
        if (this.index < CollectionsKt.m151044p(this._values)) {
            this.index++;
        }
    }

    public String toString() {
        return "DefinitionParameters" + CollectionsKt.m151137o1(this._values);
    }
}
