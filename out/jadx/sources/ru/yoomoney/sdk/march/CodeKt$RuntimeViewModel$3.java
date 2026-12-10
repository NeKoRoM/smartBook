package ru.yoomoney.sdk.march;

import androidx.p504lifecycle.MutableLiveData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
public /* synthetic */ class CodeKt$RuntimeViewModel$3 extends FunctionReferenceImpl implements Function1 {
    CodeKt$RuntimeViewModel$3(Object obj) {
        super(1, obj, MutableLiveData.class, "setValue", "setValue(Ljava/lang/Object;)V", 0);
    }

    /* JADX INFO: renamed from: M */
    public final void m167217M(Object obj) {
        ((MutableLiveData) this.receiver).mo31384o(obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m167217M(obj);
        return Unit.f175455a;
    }
}
