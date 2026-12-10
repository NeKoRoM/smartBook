package androidx.compose.runtime;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Stable
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0017\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\b\u001a\u00028\u0000H ¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\b\u001a\u00028\u0000H\u0086\u0004¢\u0006\u0004\b\u000e\u0010\rJ\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\b\u001a\u00028\u0000H\u0086\u0004¢\u0006\u0004\b\u000f\u0010\rJ3\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\tH\u0010¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Landroidx/compose/runtime/ProvidableCompositionLocal;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/runtime/CompositionLocal;", "Lkotlin/Function0;", "defaultFactory", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/runtime/ProvidedValue;", "value", "Landroidx/compose/runtime/ValueHolder;", "f", "(Landroidx/compose/runtime/ProvidedValue;)Landroidx/compose/runtime/ValueHolder;", "c", "(Ljava/lang/Object;)Landroidx/compose/runtime/ProvidedValue;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "previous", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/runtime/ProvidedValue;Landroidx/compose/runtime/ValueHolder;)Landroidx/compose/runtime/ValueHolder;", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public abstract class ProvidableCompositionLocal<T> extends CompositionLocal<T> {
    public ProvidableCompositionLocal(Function0 function0) {
        super(function0, null);
    }

    /* JADX INFO: renamed from: f */
    private final ValueHolder m15382f(ProvidedValue value) {
        if (!value.getIsDynamic()) {
            if (value.getCompute() != null) {
                return new ComputedValueHolder(value.getCompute());
            }
            return value.getState() != null ? new DynamicValueHolder(value.getState()) : new StaticValueHolder(value.m15388d());
        }
        MutableState state = value.getState();
        if (state == null) {
            Object providedValue = value.getProvidedValue();
            SnapshotMutationPolicy mutationPolicy = value.getMutationPolicy();
            if (mutationPolicy == null) {
                mutationPolicy = SnapshotStateKt.m15834q();
            }
            state = SnapshotStateKt.m15826i(providedValue, mutationPolicy);
        }
        return new DynamicValueHolder(state);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0034 A[PHI: r5
      0x0034: PHI (r5v2 androidx.compose.runtime.ValueHolder) = (r5v5 androidx.compose.runtime.ValueHolder), (r5v6 androidx.compose.runtime.ValueHolder) binds: [B:17:0x0044, B:12:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.compose.runtime.CompositionLocal
    /* JADX INFO: renamed from: b */
    public ValueHolder mo15165b(ProvidedValue value, ValueHolder previous) {
        ValueHolder valueHolder;
        ValueHolder valueHolder2 = null;
        valueHolder2 = null;
        valueHolder2 = null;
        valueHolder2 = null;
        valueHolder2 = null;
        if (previous instanceof DynamicValueHolder) {
            if (value.getIsDynamic()) {
                DynamicValueHolder dynamicValueHolder = (DynamicValueHolder) previous;
                dynamicValueHolder.getState().setValue(value.m15388d());
                valueHolder2 = dynamicValueHolder;
            }
        } else if (previous instanceof StaticValueHolder) {
            if (value.m15394j()) {
                StaticValueHolder staticValueHolder = (StaticValueHolder) previous;
                boolean zM151739e = Intrinsics.m151739e(value.m15388d(), staticValueHolder.getValue());
                valueHolder = staticValueHolder;
                if (zM151739e) {
                    valueHolder2 = valueHolder;
                }
            }
        } else if (previous instanceof ComputedValueHolder) {
            Function1 compute = value.getCompute();
            ComputedValueHolder computedValueHolder = (ComputedValueHolder) previous;
            Function1 function1M15195c = computedValueHolder.getCompute();
            valueHolder = computedValueHolder;
            if (compute == function1M15195c) {
                valueHolder2 = valueHolder;
            }
        }
        return valueHolder2 == null ? m15382f(value) : valueHolder2;
    }

    /* JADX INFO: renamed from: c */
    public abstract ProvidedValue mo15191c(Object value);

    /* JADX INFO: renamed from: d */
    public final ProvidedValue m15383d(Object value) {
        return mo15191c(value);
    }

    /* JADX INFO: renamed from: e */
    public final ProvidedValue m15384e(Object value) {
        return mo15191c(value).m15392h();
    }
}
