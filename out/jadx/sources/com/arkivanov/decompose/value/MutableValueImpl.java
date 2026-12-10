package com.arkivanov.decompose.value;

import com.arkivanov.decompose.Cancellation;
import com.arkivanov.decompose.Lock;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0006\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ#\u0010\f\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\nH\u0002¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000e\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\nH\u0002¢\u0006\u0004\b\u000e\u0010\rJ#\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00028\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR.\u0010\u001f\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\n\u0012\u0004\u0012\u00020\u00180\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR$\u0010 \u001a\u00028\u00002\u0006\u0010 \u001a\u00028\u00008V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010!\"\u0004\b\u0019\u0010\u0006¨\u0006\""}, m150671d2 = {"Lcom/arkivanov/decompose/value/MutableValueImpl;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/decompose/value/MutableValue;", "initialValue", "<init>", "(Ljava/lang/Object;)V", "", CampaignEx.JSON_KEY_AD_K, "()V", "Lkotlin/Function1;", "observer", "m", "(Lkotlin/jvm/functions/Function1;)V", C13832nb.f102296q, "Lcom/arkivanov/decompose/Cancellation;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function1;)Lcom/arkivanov/decompose/Cancellation;", "Lcom/arkivanov/decompose/Lock;", "a", "Lcom/arkivanov/decompose/Lock;", "lock", "Ljava/lang/Object;", "_value", "", "c", "Z", "isEmitting", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/Map;", "observers", "value", "()Ljava/lang/Object;", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
final class MutableValueImpl<T> extends MutableValue<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Lock lock;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Object _value;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean isEmitting;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Map observers;

    public MutableValueImpl(Object initialValue) {
        Intrinsics.m151744j(initialValue, "initialValue");
        this.lock = new Lock();
        this._value = initialValue;
        this.observers = MapsKt.m151206k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public final void m55072k() {
        Object obj;
        Map map;
        while (true) {
            synchronized (this.lock) {
                obj = this._value;
                map = this.observers;
                Unit unit = Unit.f175455a;
            }
            for (Map.Entry entry : map.entrySet()) {
                Function1 function1 = (Function1) entry.getKey();
                if (((Boolean) entry.getValue()).booleanValue()) {
                    function1.invoke(obj);
                }
            }
            synchronized (this.lock) {
                if (obj == this._value) {
                    this.isEmitting = false;
                    return;
                }
                Unit unit2 = Unit.f175455a;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final void m55073l(MutableValueImpl this$0, Function1 observer) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(observer, "$observer");
        this$0.m55075n(observer);
    }

    /* JADX INFO: renamed from: m */
    private final void m55074m(Function1 observer) {
        Object obj;
        synchronized (this.lock) {
            if (this.observers.containsKey(observer)) {
                return;
            }
            this.observers = MapsKt.m151217v(this.observers, TuplesKt.m150704a(observer, Boolean.FALSE));
            Unit unit = Unit.f175455a;
            while (true) {
                synchronized (this.lock) {
                    obj = this._value;
                }
                observer.invoke(obj);
                synchronized (this.lock) {
                    if (!this.observers.containsKey(observer)) {
                        return;
                    }
                    if (obj == this._value) {
                        this.observers = MapsKt.m151217v(this.observers, TuplesKt.m150704a(observer, Boolean.TRUE));
                        return;
                    }
                    Unit unit2 = Unit.f175455a;
                }
            }
        }
    }

    /* JADX INFO: renamed from: n */
    private final void m55075n(Function1 observer) {
        synchronized (this.lock) {
            this.observers = MapsKt.m151212q(this.observers, observer);
            Unit unit = Unit.f175455a;
        }
    }

    @Override // com.arkivanov.decompose.value.Value
    /* JADX INFO: renamed from: a */
    public Object mo55076a() {
        Object obj;
        synchronized (this.lock) {
            obj = this._value;
        }
        return obj;
    }

    @Override // com.arkivanov.decompose.value.Value
    /* JADX INFO: renamed from: b */
    public Cancellation mo55077b(final Function1 observer) {
        Intrinsics.m151744j(observer, "observer");
        m55074m(observer);
        return new Cancellation() { // from class: com.arkivanov.decompose.value.a
            @Override // com.arkivanov.decompose.Cancellation
            public final void cancel() {
                MutableValueImpl.m55073l(this.f61731a, observer);
            }
        };
    }

    @Override // com.arkivanov.decompose.value.MutableValue
    /* JADX INFO: renamed from: c */
    public void mo55063c(Object value) {
        Intrinsics.m151744j(value, "value");
        synchronized (this.lock) {
            Object unused = this._value;
            this._value = value;
            if (this.isEmitting) {
                return;
            }
            this.isEmitting = true;
            Unit unit = Unit.f175455a;
            m55072k();
        }
    }
}
