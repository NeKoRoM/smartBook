package kotlinx.coroutines.flow.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u00060\u0003j\u0002`\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00028\u0000H$¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000b2\u0006\u0010\n\u001a\u00020\tH$¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0011\u0010\u0012R8\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u000b2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u000b8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R$\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001aR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0$8F¢\u0006\u0006\u001a\u0004\b!\u0010%¨\u0006'"}, m150671d2 = {"Lkotlinx/coroutines/flow/internal/AbstractSharedFlow;", "Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;", "S", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "<init>", "()V", "h", "()Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;", "", "size", "", "i", "(I)[Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;", "g", "slot", "", "j", "(Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;)V", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "[Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;", "l", "()[Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;", "slots", "c", "I", CampaignEx.JSON_KEY_AD_K, "()I", "nCollectors", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "nextIndex", "Lkotlinx/coroutines/flow/internal/SubscriptionCountStateFlow;", "f", "Lkotlinx/coroutines/flow/internal/SubscriptionCountStateFlow;", "_subscriptionCount", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "subscriptionCount", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class AbstractSharedFlow<S extends AbstractSharedFlowSlot<?>> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private AbstractSharedFlowSlot[] slots;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int nCollectors;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int nextIndex;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private SubscriptionCountStateFlow _subscriptionCount;

    /* JADX INFO: renamed from: f */
    public final StateFlow m159321f() {
        SubscriptionCountStateFlow subscriptionCountStateFlow;
        synchronized (this) {
            subscriptionCountStateFlow = this._subscriptionCount;
            if (subscriptionCountStateFlow == null) {
                subscriptionCountStateFlow = new SubscriptionCountStateFlow(this.nCollectors);
                this._subscriptionCount = subscriptionCountStateFlow;
            }
        }
        return subscriptionCountStateFlow;
    }

    /* JADX INFO: renamed from: g */
    protected final AbstractSharedFlowSlot m159322g() {
        AbstractSharedFlowSlot abstractSharedFlowSlotMo159280h;
        SubscriptionCountStateFlow subscriptionCountStateFlow;
        synchronized (this) {
            try {
                AbstractSharedFlowSlot[] abstractSharedFlowSlotArrMo159281i = this.slots;
                if (abstractSharedFlowSlotArrMo159281i == null) {
                    abstractSharedFlowSlotArrMo159281i = mo159281i(2);
                    this.slots = abstractSharedFlowSlotArrMo159281i;
                } else if (this.nCollectors >= abstractSharedFlowSlotArrMo159281i.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(abstractSharedFlowSlotArrMo159281i, abstractSharedFlowSlotArrMo159281i.length * 2);
                    Intrinsics.m151743i(objArrCopyOf, "copyOf(...)");
                    this.slots = (AbstractSharedFlowSlot[]) objArrCopyOf;
                    abstractSharedFlowSlotArrMo159281i = (AbstractSharedFlowSlot[]) objArrCopyOf;
                }
                int i3 = this.nextIndex;
                do {
                    abstractSharedFlowSlotMo159280h = abstractSharedFlowSlotArrMo159281i[i3];
                    if (abstractSharedFlowSlotMo159280h == null) {
                        abstractSharedFlowSlotMo159280h = mo159280h();
                        abstractSharedFlowSlotArrMo159281i[i3] = abstractSharedFlowSlotMo159280h;
                    }
                    i3++;
                    if (i3 >= abstractSharedFlowSlotArrMo159281i.length) {
                        i3 = 0;
                    }
                    Intrinsics.m151742h(abstractSharedFlowSlotMo159280h, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                } while (!abstractSharedFlowSlotMo159280h.mo159289a(this));
                this.nextIndex = i3;
                this.nCollectors++;
                subscriptionCountStateFlow = this._subscriptionCount;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (subscriptionCountStateFlow != null) {
            subscriptionCountStateFlow.m159360Y(1);
        }
        return abstractSharedFlowSlotMo159280h;
    }

    /* JADX INFO: renamed from: h */
    protected abstract AbstractSharedFlowSlot mo159280h();

    /* JADX INFO: renamed from: i */
    protected abstract AbstractSharedFlowSlot[] mo159281i(int size);

    /* JADX INFO: renamed from: j */
    protected final void m159323j(AbstractSharedFlowSlot slot) {
        SubscriptionCountStateFlow subscriptionCountStateFlow;
        int i3;
        Continuation[] continuationArrMo159290b;
        synchronized (this) {
            try {
                int i4 = this.nCollectors - 1;
                this.nCollectors = i4;
                subscriptionCountStateFlow = this._subscriptionCount;
                if (i4 == 0) {
                    this.nextIndex = 0;
                }
                Intrinsics.m151742h(slot, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                continuationArrMo159290b = slot.mo159290b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Continuation continuation : continuationArrMo159290b) {
            if (continuation != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m150685b(Unit.f175455a));
            }
        }
        if (subscriptionCountStateFlow != null) {
            subscriptionCountStateFlow.m159360Y(-1);
        }
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    protected final int getNCollectors() {
        return this.nCollectors;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    protected final AbstractSharedFlowSlot[] getSlots() {
        return this.slots;
    }
}
