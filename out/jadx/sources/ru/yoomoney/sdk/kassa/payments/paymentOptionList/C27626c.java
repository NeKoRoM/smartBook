package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import com.google.protobuf.DescriptorProtos;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.config.InterfaceC27026e;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.c */
/* JADX INFO: loaded from: classes11.dex */
public final class C27626c implements InterfaceC27622b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC27026e f193474a;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.c$a */
    /* JADX INFO: loaded from: classes10.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentOptionList.ConfigUseCaseImpl", m151441f = "ConfigUseCaseImpl.kt", m151442l = {DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER}, m151443m = "loadConfig")
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f193475l;

        /* JADX INFO: renamed from: n */
        public int f193477n;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f193475l = obj;
            this.f193477n |= Integer.MIN_VALUE;
            return C27626c.this.mo167110a(this);
        }
    }

    public C27626c(InterfaceC27026e configRepository) {
        Intrinsics.m151744j(configRepository, "configRepository");
        this.f193474a = configRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.kassa.payments.paymentOptionList.InterfaceC27622b
    /* JADX INFO: renamed from: a */
    public final Object mo167110a(Continuation continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i3 = aVar.f193477n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aVar.f193477n = i3 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f193475l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = aVar.f193477n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            InterfaceC27026e interfaceC27026e = this.f193474a;
            aVar.f193477n = 1;
            if (interfaceC27026e.mo166925a(aVar) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            ((Result) obj).getValue();
        }
        return AbstractC27646h.c.f193536a;
    }
}
